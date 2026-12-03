<template>
	<view style="padding-bottom: 40rpx;">
		<!-- 顶部搜索 -->
		<view class="topSearch flex align-center justify-center">
			<view class="topSearch-box flex align-center">
				<view class="topSearch-box-city flex align-center">
					{{city}}
					<up-icon name="arrow-down-fill" style="margin-left: 5rpx;" color="#01C3C5" size="10"></up-icon>
				</view>
				<up-line color="#CCCCCC" margin="0 0rpx 0 20rpx" direction="col" length="24rpx"></up-line>
				<up-search @clear="getSearch" @search="getSearch" placeholder="输入疾病、科室、医生、医院搜索" bgColor="#ffffff"
					style="padding-left: 0;" :showAction="false" v-model="keyword"></up-search>
			</view>
		</view>
		<!-- 轮播图 -->
		<view class="swipers flex align-center justify-center" v-if="swiperList.length>0">
			<view class="swipers-box">
				<swiper class="swipers-box" :indicator-dots="false" :autoplay="true" :interval="300" :duration="1000">
					<swiper-item class="swipers-box" v-for="(item,index) in swiperList" :key="index">
						<image class="swipers-box" :src="item.imageUrl" mode="aspectFill"></image>
					</swiper-item>
				</swiper>
			</view>
		</view>
		<!-- 筛选 -->
		<!-- #ifdef H5 -->
		<up-sticky bgColor="#ffffff" customNavHeight="0">
		<!-- #endif -->
			<!-- #ifndef H5 -->
			<up-sticky bgColor="#ffffff">
			<!-- #endif -->
				<up-dropdown ref="uDropdownRef" :isBold="true" active-color="#01C3C5">
					<up-dropdown-item readonly title="全部医院"></up-dropdown-item>
					<up-dropdown-item title="科室">
						<view class="epartmentList flex align-center justify-center">
							<view class="epartmentList-box">
								<view v-if="departmentList.value.length>0"
									class="epartmentList-box-list flex align-center justify-between">
									<scroll-view scroll-y="true" style="width: 40%;height: 500rpx;">
										<view @click="selectDepartment(index)"
											:class="departCurr==index?'epartmentList-box-list-itemAc':''"
											class="epartmentList-box-list-item"
											v-for="(item,index) in departmentList.value" :key="index">
											{{item.departmentName}}
										</view>
									</scroll-view>
									<up-line direction="col" color="#01C3C5" length="500rpx"></up-line>
									<scroll-view scroll-y="true" style="width: 55%;height: 500rpx;">
										<view @click="departChildCurr = index"
											:class="departChildCurr==index?'epartmentList-box-list-itemAc':''"
											class="epartmentList-box-list-item flex align-start justify-between"
											v-for="(item,index) in departmentListChild.value" :key="index">
											{{item.departmentName}}
											<up-icon v-if="departChildCurr==index" name="checkbox-mark" color="#01C3C5"
												size="22"></up-icon>
										</view>
									</scroll-view>
								</view>
								<empty style="padding-top: 20rpx;" contont="暂无科室"
									v-if="departmentList.value.length == 0" />

								<view v-if="departmentList.value.length > 0"
									class="epartmentList-btn flex align-center justify-center">
									<view @click="resetDepartment()"
										class="epartmentList-btn-i epartmentList-btn-ire flex align-center justify-center">
										重置
									</view>
									<view @click="confirmDepartment()"
										class="epartmentList-btn-i flex align-center justify-center">
										确认
									</view>
								</view>
							</view>
						</view>
					</up-dropdown-item>
					<up-dropdown-item @change="changeHospitalLevel" v-model="hospitalLevel" title="医院等级"
						:options="options3"></up-dropdown-item>
				</up-dropdown>
			</up-sticky>
			<hospitalItem
				@click="goNav('/package/hospitalList/hospitalInfo?name='+item.hospitalName+'&hospitalId='+item.hospitalId)"
				:info="item" :current="index" v-for="(item,index) in hospitalList" :key="index" />
			<up-loadmore :status="status" v-if="hospitalList.length>0" />
			<empty contont="暂无医院" v-if="hospitalList.length == 0" />
	</view>
</template>

<script setup>
	import {
		ref,
		reactive,
		getCurrentInstance
	} from 'vue';
	import {
		onLoad,
		onReachBottom,
		onPullDownRefresh
	} from '@dcloudio/uni-app';
	const {
		proxy
	} = getCurrentInstance();
	// 引入医生列表组件
	import hospitalItem from '../components/hospitalItem/hospitalItem.vue';
	//引入内容为空组件
	import empty from '@/components/empty/empty.vue';
	//科室
	const epartment = ref(1);
	const options2 = reactive([{
			label: '综合排序',
			value: 1,
		},
		{
			label: '距离优先',
			value: 2,
		},
		{
			label: '评分优先',
			value: 3,
		}
	]);
	//医院等级
	const hospitalLevel = ref('');
	const options3 = reactive([{
		label: '全部等级',
		value: '',
	}]);
	//医院列表
	const hospitalList = ref([]);
	//加载状态
	const status = ref('loadmore');
	// 分页
	const page = ref(1);
	//总页数
	const pages = ref(1);
	const limit = ref(10);
	//搜索关键词
	const keyword = ref('');
	//城市
	const city = ref('');
	const lat = ref('');
	const lng = ref('');
	//轮播图
	const swiperList = ref([]);
	//科室列表
	const departmentList = reactive([]);
	//子科室列表
	const departmentListChild = reactive([]);
	//一级科室下标
	const departCurr = ref(0);
	//二级科室下标
	const departChildCurr = ref(-1);
	// 科室名称
	const departmentName = ref('');
	const departmentId = ref('');
	//下拉菜单的实例
	const uDropdownRef = ref(null);
	//上拉加载更多
	onReachBottom(() => {
		if (page.value < pages.value) {
			page.value += 1
			status.value = 'loading'
			getHospitalList()
		}
	});
	//下拉刷新
	onPullDownRefresh(() => {
		page.value = 1
		getHospitalList()
	});
	onLoad(option => {
		//如果没有城市/经纬度，则重新获取
		if (!uni.getStorageSync('city') || !uni.getStorageSync('lat') || !uni.getStorageSync('lng')) {
			uni.getLocation({
				type: 'wgs84',
				success(ret) {
					console.log(ret)
					lat.value = ret.latitude;
					lng.value = ret.longitude;
					selectCity(lat.value, lng.value);
				},
				fail() {

				}
			})
		} else {
			lat.value = uni.getStorageSync('lat');
			lng.value = uni.getStorageSync('lng');
			city.value = uni.getStorageSync('city');
		}
		getHospitalList();
		getSwiper();
		getHospitalLevel();
		getDepartmentList();
	});
	//关闭筛选菜单
	const closeDropdown = () => {
		uDropdownRef.value.close();
	};
	//科室筛选
	const confirmDepartment = () => {
		if (departChildCurr.value == -1) {
			uni.showToast({
				title: '请选择科室',
				icon: 'none'
			})
			return
		}
		departmentName.value = departmentListChild.value[departChildCurr.value].departmentName;
		departmentId.value = departmentListChild.value[departChildCurr.value].departmentId;
		page.value = 1;
		getHospitalList();
		closeDropdown();
	};
	//重置科室
	const resetDepartment = () => {
		departCurr.value = 0;
		departChildCurr.value = -1;
		departmentName.value = '';
		departmentId.value = '';
		page.value = 1;
		getHospitalList();
		closeDropdown();
	};
	//切换科室
	const selectDepartment = (index) => {
		departCurr.value = index;
		departmentListChild.value = [...departmentList.value[index].departmentsList]
		departChildCurr.value = -1;
	};
	//获取科室列表
	const getDepartmentList = () => {
		proxy.$http.get('/app/department/getDepartmentList').then(res => {
			if (res.code == 0) {
				if (res.data.length > 0) {
					departmentList.value = res.data;
					departmentListChild.value = [...res.data[0].departmentsList]
				} else {
					departmentList.value = [];
				}

			}
		})
	};
	//选择医院等级
	const changeHospitalLevel = (e) => {
		console.log(e)
		console.log(hospitalLevel.value)
		page.value = 1
		getHospitalList();
	};
	//获取医院等级列表
	const getHospitalLevel = () => {
		let data = {
			type: '医院等级'
		}
		proxy.$http.get('/app/dict/selectDictList', data).then(res => {
			if (res.code == 0) {
				res.data.map(item => {
					item.label = item.value
				})
				options3.push(...res.data)
			}
		})
	};
	//获取轮播图
	const getSwiper = () => {
		let data = {
			classify: 7
		}
		proxy.$http.get('/app/banner/selectBannerList', data).then(res => {
			if (res.code == 0) {
				swiperList.value = res.data
			}
		})
	};
	//根据经纬度获取城市
	const selectCity = (lat, lng) => {
		let data = {
			lat: lat,
			lng: lng
		}
		proxy.$http.get('/app/Login/selectCity', data).then(res => {
			if (res.code == 0) {
				city.value = res.data.city;
				uni.setStorageSync('city', city.value);
				uni.setStorageSync('lat', lat);
				uni.setStorageSync('lng', lng);
			} else {
				uni.showToast({
					title: res.msg,
					icon: 'none'
				})
			}
		})
	};
	//搜索
	const getSearch = () => {
		page.value = 1
		getHospitalList()
	};
	//获取医院列表
	const getHospitalList = () => {
		let data = {
			page: page.value,
			limit: limit.value,
			search: keyword.value,
			city: city.value,
			hospitalLevel: hospitalLevel.value,
			departmentId: departmentId.value
		}
		proxy.$http.get('/app/hospital/getHospitalListByDepartmentId', data).then(res => {
			uni.stopPullDownRefresh()
			if (res.code == 0) {
				pages.value = res.data.pages;
				if (page.value < pages.value) {
					status.value = 'loadmore'
				} else {
					status.value = 'nomore'
				}
				if (page.value == 1) {
					hospitalList.value = res.data.records
				} else {
					hospitalList.value = [...hospitalList.value, ...res.data.records]
				}
			}
		})
	};
	//跳转（不需要登录）
	const goNav = (url) => {
		uni.navigateTo({
			url: url
		})
	};
	//跳转（需要登录）
	const goNavLogin = (url) => {
		if (uni.getStorageSync('token')) {
			uni.navigateTo({
				url: url
			})
		} else {
			uni.navigateTo({
				url: '/pages/public/login'
			})
		}
	};
</script>

<style lang="scss">
	//定义全局主题色变量
	$primaryColor: #01C3C5;

	.topSearch {
		width: 100%;
		height: auto;
		padding: 30rpx 0;
		background-color: #ffffff;

		.topSearch-box {
			width: 686rpx;
			height: 80rpx;
			border: 1px solid $primaryColor;
			border-radius: 40rpx;
		}

		.topSearch-box-city {
			width: fit-content;
			padding-left: 30rpx;
			color: $primaryColor;
			font-size: 26rpx;
		}

		.topSearch-box-txt {
			color: #999999;
			font-size: 26rpx;
		}
	}

	.swipers {
		width: 100%;
		height: 172rpx;
		padding: 20rpx 0;
		background-color: #ffffff;

		.swipers-box {
			width: 686rpx;
			height: 100%;
			border-radius: 24rpx;
		}
	}

	.epartmentList {
		width: 100%;
		height: auto;
		background-color: #ffffff;

		.epartmentList-box {
			width: 686rpx;
			height: 100%;
			padding: 20rpx 0;
		}

		.epartmentList-box-list {
			width: 100%;

			.epartmentList-box-list-itemAc {
				color: #01C3C5 !important;
			}

			.epartmentList-box-list-item {
				padding: 20rpx 0;
			}
		}

		.epartmentList-btn {
			width: 100%;
			margin-top: 30rpx;

			.epartmentList-btn-ire {
				background-color: #999999 !important;
				margin-right: 30rpx;
			}

			.epartmentList-btn-i {
				width: 300rpx;
				height: 80rpx;
				border-radius: 40rpx;
				color: #ffffff;
				background-color: $primaryColor;
			}
		}
	}
</style>