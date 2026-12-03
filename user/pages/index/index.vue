<template>
	<view>
		<!-- 顶部搜索 -->
		<view class="topSearch flex align-center justify-center">
			<view class="topSearch-box flex align-center">
				<view @click="goNav('/package/city/city')" class="topSearch-box-city flex align-center">
					{{city?city:'未知'}}
					<up-icon name="arrow-down-fill" style="margin-left: 5rpx;" color="#01C3C5" size="10"></up-icon>
				</view>
				<up-line color="#CCCCCC" margin="0 10rpx 0 20rpx" direction="col" length="24rpx"></up-line>
				<up-icon name="search" style="margin-left: 5rpx;" color="#999999" size="26"></up-icon>
				<view @click="goNav('/package/search/search')" class="topSearch-box-txt">
					输入疾病、科室、医生、医院搜索
				</view>
			</view>
		</view>
		<!-- 轮播图 -->
		<view v-if="swiperList.length>0" class="swipers flex align-center justify-center">
			<view class="swipers-box">
				<swiper class="swipers-box" :indicator-dots="false" :autoplay="true" :interval="300" :duration="1000">
					<swiper-item class="swipers-box" @click="goNavSwiper(item.url,item.name,item.describes)"
						v-for="(item,index) in swiperList" :key="index">
						<image class="swipers-box" :src="item.imageUrl" mode="aspectFill"></image>
					</swiper-item>
				</swiper>
			</view>
		</view>
		<!-- 小分类 -->
		<view class="classTab flex align-center justify-center">
			<view class="classTab-box flex align-center justify-between">
				<view class="classTab-box-l" @click="goNav('/package/consultation/consultation')">
					<view class="classTab-box-l-t">
						快速问诊
					</view>
					<view class="classTab-box-l-ts">
						智能分科室，30秒快速响应
					</view>
					<view class="classTab-box-l-b flex align-center justify-between">
						<view class="classTab-box-l-b-btn">
							去咨询
						</view>
						<image src="../../static/image/index/kswz.png" mode=""></image>
					</view>
				</view>
				<view class="classTab-box-r flex align-center justify-between">
					<view @click="goNav('/package/hospitalList/hospitalList')"
						class="classTab-box-r-i flex align-center justify-between">
						<view class="classTab-box-r-i-l">
							<view class="classTab-box-r-i-l-t">
								找医院
							</view>
							<view class="classTab-box-r-i-l-ts">
								1300家医院已入驻
							</view>
						</view>
						<image src="../../static/image/index/zyy.png" mode=""></image>
					</view>
					<view @click="goNav('/package/department/department')"
						class="classTab-box-r-i flex align-center justify-between">
						<view class="classTab-box-r-i-l">
							<view class="classTab-box-r-i-l-t">
								找科室
							</view>
							<view class="classTab-box-r-i-l-ts">
								分科问诊更高效
							</view>
						</view>
						<image src="../../static/image/index/zks.png" mode=""></image>
					</view>
				</view>
			</view>
		</view>
		<!-- tabs筛选 -->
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

			<doctorItem :doctorItem="item" v-for="(item,index) in doctorList" :key="index" />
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
		onShow,
		onPullDownRefresh,
		onReachBottom
	} from '@dcloudio/uni-app';
	const {
		proxy
	} = getCurrentInstance();
	// 引入医生列表组件
	import doctorItem from '@/components/doctorItem/doctorItem.vue';
	//引入内容为空组件
	import empty from '@/components/empty/empty.vue';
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
	//轮播图
	const swiperList = ref([]);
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
	// 科室id
	const departmentId = ref('');
	//下拉菜单的实例
	const uDropdownRef = ref(null);
	//分享携带的邀请码
	// const inviterCode = ref('');
	onLoad(option => {
		//如果有分享携带的邀请码则存入缓存
		if (option.inviterCode) {
			uni.setStorageSync('inviterCode', option.inviterCode)
		}
		getSwiper();
		getDepartmentList();
	});
	onShow(() => {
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
			hospital();
		}
		uni.$once('city', cityName => {
			city.value = cityName
			console.log(cityName)
			hospital();
		})
	});
	onPullDownRefresh(() => {
		page.value = 1;
		hospital();
	});
	onReachBottom(() => {
		if (page.value < pages.value) {
			page.value += 1
			status.value = 'loading';
			hospital();
		}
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
		departmentId.value = departmentListChild.value[departChildCurr.value].departmentId;
		page.value = 1;
		hospital();
		closeDropdown();
	};
	//重置科室
	const resetDepartment = () => {
		departCurr.value = 0;
		departChildCurr.value = -1;
		departmentId.value = '';
		page.value = 1;
		hospital();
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
		hospital();
	};
	//价格排序
	const changePrice = (e) => {
		page.value = 1
		hospital();
	};
	//获取医生列表
	const hospital = () => {
		let data = {
			page: page.value,
			limit: limit.value,
			userId: uni.getStorageSync('userId'),
			city: city.value,
			lat: lat.value,
			lng: lng.value,
			evaluate: comprehensive.value, //1:评分优先 2:距离优先 不传：综合排序
			sortByPrice: price.value, //1:从低到高 2:从高到低 不传：默认
			departmentId: departmentId.value
		}
		proxy.$http.getT('/app/user/getDoctorList', data).then(res => {
			uni.stopPullDownRefresh()
			if (res.code == 0) {
				pages.value = res.data.pages;
				if (page.value < pages.value) {
					status.value = 'loadmore';
				} else {
					status.value = 'nomore';
				}
				if (page.value === 1) {
					doctorList.splice(0, doctorList.length, ...res.data.records);
				} else {
					doctorList.push(...res.data.records);
				}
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
				hospital();
			} else {
				uni.showToast({
					title: res.msg,
					icon: 'none'
				})
			}
		})
	};
	//轮播图跳转
	const goNavSwiper = (url, name, describes) => {
		if (uni.getStorageSync('sendMsg')) {
			console.log('授权+1')
			wx.requestSubscribeMessage({
				tmplIds: this.arr,
				success(re) {
					console.log(JSON.stringify(re), 111111111111)
					var datas = JSON.stringify(re);
					if (datas.indexOf("accept") != -1) {
						console.log(re)
					}
				},
				fail: (res) => {
					console.log(res)
				}
			})
		}
		if (describes && describes === '跳转小程序') {
			let appid = url.substring(0, url.indexOf(','))
			let usls = url.substring(url.indexOf(',') + 1)
			uni.navigateToMiniProgram({
				appId: appid,
				path: usls,
				envVersion: 'release',
				success(res) {
					// 打开成功
					console.log(res);
				}
			})
			return;
		}
		// 判断是否是应用内链接
		if (url.indexOf('/pages/') !== -1 || url.indexOf('/package/') !== -1) {
			uni.navigateTo({
				url
			});
		} else if (url.indexOf('http') !== -1) {
			//#ifndef H5
			uni.navigateTo({
				url: '/pages/webView/webView?url=' + url
			})
			//#endif
			//#ifdef H5
			window.location.href = url;
			//#endif
		} else if (url.indexOf('客服') !== -1) {
			selectKeFu()
		}
	};
	//联系客服
	const selectKeFu = () => {
		let SelKeFu = uni.getStorageSync('SelKeFu')
		if (SelKeFu + '' == '1') { //手机号
			uni.makePhoneCall({
				phoneNumber: uni.getStorageSync('kefuPhone')
			});
		} else if (SelKeFu + '' == '2') { //企业微信
			// #ifdef MP-WEIXIN
			wx.openCustomerServiceChat({
				extInfo: {
					url: uni.getStorageSync('kefu')
				},
				corpId: uni.getStorageSync('kefuAppId')
				success(res) {}
			})
			// #endif
			// #ifdef H5
			window.location.href = uni.getStorageSync('kefu')
			// #endif
			// #ifdef APP
			let kefu = uni.getStorageSync('kefu')
			console.log(kefu)
			plus.runtime.openURL(kefu, function(res) {});
			// #endif
		} else { //客服二维码页面
			uni.navigateTo({
				url: '/pages/kefu/kefu'
			})
		}
	};
	//获取轮播图
	const getSwiper = () => {
		let data = {
			classify: 1
		}
		proxy.$http.get('/app/banner/selectBannerList', data).then(res => {
			if (res.code == 0) {
				swiperList.value = res.data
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
		margin-top: 20rpx;

		.swipers-box {
			width: 686rpx;
			height: 100%;
			border-radius: 24rpx;
		}
	}

	.classTab {
		width: 100%;
		height: 290rpx;
		margin-top: 20rpx;

		.classTab-box {
			width: 686rpx;
			height: 100%;
		}

		.classTab-box-l {
			width: 333rpx;
			height: 100%;
			background: linear-gradient(to bottom, rgba(1, 195, 197, 0.2) 15%, #ffffff 40%);
			border-radius: 24rpx;

			.classTab-box-l-t {
				color: #333333;
				font-size: 32rpx;
				font-weight: bold;
				margin: 30rpx 0 0 20rpx;
			}

			.classTab-box-l-ts {
				width: 80%;
				color: #999999;
				font-size: 26rpx;
				margin: 20rpx 0 0 20rpx;
			}

			.classTab-box-l-b {
				padding: 0 20rpx;

				image {
					width: 100rpx;
					height: 105rpx;
					margin-right: 20rpx;
				}
			}

			.classTab-box-l-b-btn {
				background-color: $primaryColor;
				color: #ffffff;
				font-size: 24rpx;
				padding: 10rpx 20rpx;
				border-radius: 30rpx;
			}
		}

		.classTab-box-r {
			width: 333rpx;
			height: 100%;
			flex-direction: column;

			.classTab-box-r-i {
				width: 333rpx;
				height: 136rpx;
				background-color: #ffffff;
				border-radius: 24rpx;
				// padding: 0 20rpx;

				image {
					width: 62rpx;
					height: 62rpx;
					padding-right: 20rpx;
				}
			}

			.classTab-box-r-i-l-t {
				color: #333333;
				font-size: 32rpx;
				font-weight: bold;
				padding-left: 20rpx;
			}

			.classTab-box-r-i-l-ts {
				color: #999999;
				font-size: 26rpx;
				padding-left: 20rpx;
			}
		}
	}
</style>