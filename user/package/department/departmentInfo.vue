<template>
	<view style="padding-bottom: 40rpx;">
		<!-- 顶部搜索 -->
		<view class="topSearch flex align-center justify-center">
			<view class="topSearch-box flex align-center">
				<view @click="goNav('/package/city/city')" class="topSearch-box-city flex align-center">
					{{city}}
					<up-icon name="arrow-down-fill" style="margin-left: 5rpx;" color="#01C3C5" size="10"></up-icon>
				</view>
				<up-line color="#CCCCCC" margin="0 0rpx 0 20rpx" direction="col" length="24rpx"></up-line>
				<up-search @clear="searchDoctor" @search="searchDoctor" placeholder="科室、医生、医院搜索" bgColor="#ffffff"
					style="padding-left: 0;" :showAction="false" v-model="keyword"></up-search>
			</view>
		</view>
		<!-- #ifdef H5 -->
		<up-sticky bgColor="#F5F7FF" customNavHeight="0">
		<!-- #endif -->
			<!-- #ifndef H5 -->
			<up-sticky bgColor="#F5F7FF">
			<!-- #endif -->
				<up-dropdown ref="uDropdownRef" :isBold="true" active-color="#01C3C5">
					<up-dropdown-item @change="changeEvaluate" v-model="comprehensive" title="综合推荐"
						:options="options1"></up-dropdown-item>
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
					<up-dropdown-item @change="changePrice" v-model="price" title="价格"
						:options="options3"></up-dropdown-item>
				</up-dropdown>
			</up-sticky>
			<doctorItem :doctorItem="item" isShowTxt v-for="(item,index) in doctorList" :key="index" />
			<up-loadmore :status="status" v-if="doctorList.length>0" />
			<empty contont="暂无医生" v-if="doctorList.length == 0" />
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
		onPullDownRefresh,
		onReachBottom,
		onShow
	} from '@dcloudio/uni-app'
	// 引入医生列表组件
	import doctorItem from '@/components/doctorItem/doctorItem.vue';
	//引入内容为空组件
	import empty from '@/components/empty/empty.vue';
	const {
		proxy
	} = getCurrentInstance();
	//综合推荐
	const comprehensive = ref('');
	//科室
	const epartment = ref(1);
	//价格
	const price = ref(1);
	const options1 = reactive([{
			label: '综合排序',
			value: '',
		},
		{
			label: '评分优先',
			value: 1,
		},
		{
			label: '距离优先',
			value: 2,
		}
	]);
	const options3 = reactive([{
			label: '从低到高',
			value: 1,
		},
		{
			label: '从高到低',
			value: 2,
		}
	]);
	//医生列表
	const doctorList = reactive([]);
	//加载状态
	const status = ref('loadmore');
	// 分页
	const page = ref(1);
	//总页数
	const pages = ref(1);
	const limit = ref(10);
	//科室id
	const departmentId = ref('');
	//科室名称
	const departmentName = ref('');
	//跳转（不需要登录）
	const goNav = (url) => {
		uni.navigateTo({
			url: url
		})
	};
	//城市
	const city = ref('');
	//经纬度
	const lat = ref('');
	const lng = ref('');
	//科室列表
	const departmentList = reactive([]);
	//子科室列表
	const departmentListChild = reactive([]);
	//一级科室下标
	const departCurr = ref(0);
	//二级科室下标
	const departChildCurr = ref(-1);
	//下拉菜单的实例
	const uDropdownRef = ref(null);
	const keyword = ref('');
	const sortByPrice = ref(1);
	const evaluate = ref('');
	onPullDownRefresh(() => {
		page.value = 1
		getDoctorList();
	});
	onReachBottom(() => {
		if (page.value < pages.value) {
			page.value += 1;
			getDoctorList();
		}
	});
	onShow(() => {
		uni.$once('city', cityName => {
			city.value = cityName
			getDoctorList();
		})
	});
	onLoad(option => {
		getDepartmentList();
		if (option.departmentName) {
			uni.setNavigationBarTitle({
				title: option.departmentName
			})
			departmentName.value = option.departmentName
		}
		if (option.departmentId) {
			departmentId.value = option.departmentId
		}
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
			getDoctorList();
		}
	});
	const searchDoctor = () => {
		page.value = 1;
		getDoctorList();
	};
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
		departmentId.value = departmentListChild.value[departChildCurr.value].departmentId;
		page.value = 1;
		getDoctorList();
		closeDropdown();
	};
	//重置科室
	const resetDepartment = () => {
		departCurr.value = 0;
		departChildCurr.value = -1;
		departmentId.value = '';
		page.value = 1;
		getDoctorList();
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
	//综合筛选
	const changeEvaluate = (e) => {
		page.value = 1
		evaluate.value = e
		getDoctorList();
	};
	//价格排序
	const changePrice = (e) => {
		page.value = 1
		sortByPrice.value = e
		getDoctorList();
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
				getDoctorList();
			} else {
				uni.showToast({
					title: res.msg,
					icon: 'none'
				})
			}
		})
	};
	//获取医生列表
	const getDoctorList = () => {
		let data = {
			page: page.value,
			limit: limit.value,
			departmentId: departmentId.value,
			userId: uni.getStorageSync('userId'),
			city: city.value,
			lat: lat.value,
			lng: lng.value,
			searchValue: keyword.value,
			sortByPrice: sortByPrice.value,
			evaluate: evaluate.value
		}
		proxy.$http.getT('/app/user/getDoctorList', data).then(res => {
			uni.stopPullDownRefresh()
			if (res.code == 0) {
				pages.value = res.data.pages;
				if (page.value < pages.value) {
					status.value = 'loadmore'
				} else {
					status.value = 'nomore'
				}
				if (page.value == 1) {
					doctorList.splice(0, doctorList.length, ...res.data.records)
				} else {
					doctorList.push(...res.data.records)
				}
			}
		})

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