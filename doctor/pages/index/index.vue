<template>
	<view>
		<view class="topBg">
			<!-- 医生信息 -->
			<view class="info flex align-center justify-center">
				<view class="info-box flex align-center justify-between"
					@click="goNavLogin('/package/Settled/Settled')">
					<view class="info-boxs flex align-center">
						<image :src="avatar?avatar:'../../static/logo.png'" mode="aspectFill"></image>
						<view class="info-boxs-r">
							<view class="info-boxs-r-name">
								{{token?userName:'登录'}}
							</view>
							<view v-if="token && (jobName || departmentName)" class="info-boxs-r-job flex align-center">
								{{jobName}}
								<up-line direction="col" margin="0 10rpx" color="#ffffff" length="22rpx"></up-line>
								{{departmentName}}
							</view>
							<view v-if="token && !jobName && !departmentName" class="info-boxs-r-job flex align-center">
								去认证
							</view>
						</view>
					</view>
					<up-icon name="arrow-right" color="#FFFFFF" size="14"></up-icon>
				</view>
			</view>
			<!-- 问诊统计 -->
			<view class="statistics flex align-center justify-center">
				<view class="statistics-box" @click="goNavLogin('/package/order/order?status=0')">
					<view class="statistics-box-title">
						问诊
					</view>
					<view class="statistics-box-list flex align-center justify-between">
						<view class="statistics-box-list-item"
							@click.stop.prevent="goNavLogin('/package/order/order?status=1')">
							<view class="statistics-box-list-item-num">{{waitCount}}</view>
							<view class="statistics-box-list-item-txt flex align-center">
								待接诊
								<view class="statistics-box-list-item-txt-icon flex align-center justify-center">
									<up-icon name="arrow-right" color="#666666" size="10"></up-icon>
								</view>
							</view>
						</view>
						<view class="statistics-box-list-item"
							@click.stop.prevent="goNavLogin('/package/order/order?status=2')">
							<view class="statistics-box-list-item-num">{{progress}}</view>
							<view class="statistics-box-list-item-txt flex align-center">
								问诊中
								<view class="statistics-box-list-item-txt-icon flex align-center justify-center">
									<up-icon name="arrow-right" color="#666666" size="10"></up-icon>
								</view>
							</view>
						</view>
						<view class="statistics-box-list-item"
							@click.stop.prevent="goNavLogin('/package/order/order?status=3')">
							<view class="statistics-box-list-item-num">{{complete}}</view>
							<view class="statistics-box-list-item-txt flex align-center">
								已结束
								<view class="statistics-box-list-item-txt-icon flex align-center justify-center">
									<up-icon name="arrow-right" color="#666666" size="10"></up-icon>
								</view>
							</view>
						</view>
					</view>
				</view>
			</view>
		</view>
		<!-- 昨日数据 -->
		<view class="toDayNum flex align-center justify-center">
			<view class="toDayNum-box">
				<view class="toDayNum-box-title">
					昨日数据
				</view>
				<view class="toDayNum-box-info flex align-center justify-between">
					<view class="toDayNum-box-info-item">
						<view class="toDayNum-box-info-item-title">
							在线服务评价
						</view>
						<view class="toDayNum-box-info-item-list flex align-center justify-center">
							<view @click="goNavLogin('/package/evaluate/evaluate?current=1')"
								style="margin-right: 30rpx;" class="toDayNum-box-info-item-list-item">
								<view class="toDayNum-box-info-item-list-item-num">
									{{yesterdayGoodCount}}
								</view>
								<view class="toDayNum-box-info-item-list-item-txt flex align-center">
									好评
									<image src="../../static/image/index/xy.png" mode=""></image>
								</view>
							</view>
							<view @click="goNavLogin('/package/evaluate/evaluate?current=2')"
								class="toDayNum-box-info-item-list-item">
								<view class="toDayNum-box-info-item-list-item-num">
									{{yesterdayBadCount}}
								</view>
								<view class="toDayNum-box-info-item-list-item-txt flex align-center">
									中差评
									<image src="../../static/image/index/xy.png" mode=""></image>
								</view>
							</view>
						</view>
					</view>
					<view class="toDayNum-box-info-item" style="padding: 0;width: 313rpx;">
						<image style="width: 100%;height: 230rpx;" src="../../static/image/index/shouyi.png" mode="">
						</image>
						<view class="toDayNum-box-info-items">
							<view style="color: #EFB554;" class="toDayNum-box-info-item-title">
								收益展示
							</view>
							<view class="toDayNum-box-info-item-list flex align-center justify-between">
								<view class="toDayNum-box-info-item-list-item">
									<view style="color: #EFB554;" class="toDayNum-box-info-item-list-item-num">
										<text style="font-size: 26rpx;">¥</text>{{yesterdayMoney}}
									</view>
									<view class="toDayNum-box-info-item-list-item-txt flex align-center">
										昨日收益
									</view>
								</view>
							</view>
						</view>
					</view>
				</view>
			</view>
		</view>
		<!-- 预约信息 -->
		<!-- <view v-if="hopeInfoList.length>0" class="reservation flex align-center justify-center">
			<view class="reservation-box">
				<view @click="goNavLogin('/package/reservationInfo/reservationInfo')"
					class="reservation-box-title flex align-center justify-between">
					预约信息
					<up-icon name="arrow-right" color="#333333" size="14"></up-icon>
				</view>
				<view class="reservation-box-list flex align-center justify-between">
					<view class="reservation-box-list-item" v-for="(item,index) in hopeInfoList" :key="index">
						<view class="reservation-box-list-item-day">
							{{index == 0?'今天':(index == 1?'明天':'后天')}}
						</view>
						<view class="reservation-box-list-item-time">
							{{timeFormat(item.date, 'mm月dd日')}}
						</view>
						<view class="reservation-box-list-item-num flex align-center justify-center">
							{{item.num}}人预约
						</view>
					</view>
				</view>
				<view v-if="hopeInfoList.length>0 && hopeInfoList[0].num>0" class="reservation-box-txt">
					今日共有<text>{{hopeInfoList[0].num}}</text>位患者
				</view>
			</view>
		</view> -->
		<!-- banner -->
		<view class="banner flex align-center justify-center">
			<view class="banner-box">
				<swiper class="banner-box" :indicator-dots="false" :autoplay="true" :interval="3000" :duration="300">
					<swiper-item @click="goNavSwiper(item.url,item.name,item.describes)" class="banner-box"
						v-for="(item,index) in bannerList" :key="index">
						<image class="banner-box" :src="item.imageUrl" mode="aspectFill"></image>
					</swiper-item>
				</swiper>
			</view>
		</view>
	</view>
</template>

<script setup>
	import {
		timeFormat
	} from '@/uni_modules/uview-plus';
	import {
		ref,
		getCurrentInstance,
		reactive,
	} from 'vue';
	import {
		onLoad,
		onShow
	} from '@dcloudio/uni-app';
	const {
		proxy
	} = getCurrentInstance();
	const token = ref('');
	//头像
	const avatar = ref('');
	//姓名
	const userName = ref('');
	//职位名称
	const jobName = ref('');
	//科室
	const departmentName = ref('');
	//是否认证
	const isAuthentication = ref(false);
	//昨日中差评数
	const yesterdayBadCount = ref(0);
	//昨日好评数
	const yesterdayGoodCount = ref(0);
	//昨日收益
	const yesterdayMoney = ref(0);
	//问诊完成数
	const complete = ref(0);
	//问诊中数
	const progress = ref(0);
	//待接单
	const waitCount = ref(0);
	//底部轮播图
	const bannerList = reactive([]);
	//预约信息列表
	const hopeInfoList = reactive([]);
	onLoad(option => {
		//如果有分享携带的邀请码则存入缓存
		if (option.inviterCode) {
			uni.setStorageSync('inviterCode', option.inviterCode)
		}
	});
	onShow(() => {
		getBannerList();
		if (uni.getStorageSync('token')) {
			token.value = uni.getStorageSync('token');
			getInfo();
			getTodayData();
			getYesterdayData();
			getHopeInfo();
		} else {
			isAuthentication.value = false
			avatar.value = ''
			userName.value = ''
			jobName.value = ''
			departmentName.value = ''
			token.value = ''
			//昨日中差评数
			yesterdayBadCount.value = 0;
			//昨日好评数
			yesterdayGoodCount.value = 0;
			//昨日收益
			yesterdayMoney.value = 0;
			//问诊完成数
			complete.value = 0;
			//问诊中数
			progress.value = 0;
			//待接单
			waitCount.value = 0;
			hopeInfoList.splice(0, hopeInfoList.length);
		}
	});
	//获取预约信息
	const getHopeInfo = () => {
		proxy.$http.getT('/app/indent/getHopeInfo').then(res => {
			if (res.code == 0) {
				hopeInfoList.splice(0, hopeInfoList.length, ...res.data)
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
	//获取底部轮播图
	const getBannerList = () => {
		// bannerList
		proxy.$http.get('/app/banner/selectBannerList?classify=11').then(res => {
			if (res.code == 0) {
				bannerList.splice(0, bannerList.length, ...res.data)
			}
		})
	};
	//获取今日问诊数据
	const getTodayData = () => {
		proxy.$http.getT('/app/indent/getTodayIndentCount').then(res => {
			if (res.code == 0) {
				//问诊完成数
				complete.value = res.data.complete;
				//问诊中数
				progress.value = res.data.progress;
				//待接单
				waitCount.value = res.data.waitCount;
			}
		})
	};
	//获取昨日数据
	const getYesterdayData = () => {
		proxy.$http.getT('/app/indent/yesterdayData').then(res => {
			if (res.code == 0) {
				//昨日中差评数
				yesterdayBadCount.value = res.data.badCount;
				//昨日好评数
				yesterdayGoodCount.value = res.data.goodCount;
				//昨日收益
				yesterdayMoney.value = res.data.money;
			}
		});
	};
	//获取认证信息
	const getInfo = () => {
		proxy.$http.getT('/app/userCertification/getMyUserCertification').then(res => {
			if (res.code == 0) {
				if (res.data && res.data.id) { //有认证信息
					isAuthentication.value = true
					avatar.value = res.data.realAvatar
					userName.value = res.data.realName
					jobName.value = res.data.title
					departmentName.value = res.data.departmentName
				} else { //没有认证信息
					isAuthentication.value = false;
					getUserInfo();
				}
			}
		})
	};
	//获取个人信息
	const getUserInfo = () => {
		proxy.$http.getT('/app/user/selectUserById').then(res => {
			if (res.code == 0) {
				avatar.value = res.data.avatar
				userName.value = res.data.userName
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
	.topBg {
		width: 100%;
		background: linear-gradient(to bottom, #01C3C5, #F5F7FF);
	}

	.info {
		width: 100%;
		height: auto;
		padding-top: 20rpx;

		.info-box {
			width: 686rpx;
			height: 100%;
		}

		.info-boxs {
			image {
				width: 130rpx;
				height: 130rpx;
				border-radius: 50%;
				margin-right: 10rpx;
			}

			.info-boxs-r-name {
				color: #FFFFFF;
				font-size: 32rpx;
				font-weight: bold;
			}

			.info-boxs-r-job {
				color: #FFFFFF;
				font-size: 28rpx;
			}
		}
	}

	.statistics {
		width: 100%;
		height: auto;
		margin-top: 50rpx;

		.statistics-box {
			width: calc(686rpx - 40rpx);
			height: 100%;
			background-color: #FFFFFF;
			border-radius: 24rpx;
			padding: 30rpx 20rpx;
		}

		.statistics-box-title {
			color: #333333;
			font-size: 32rpx;
			font-weight: bold;
		}

		.statistics-box-list {
			width: calc(100% - 40rpx);
			margin-top: 35rpx;
			padding: 0 20rpx;

			.statistics-box-list-item {
				display: flex;
				align-items: center;
				justify-content: center;
				flex-direction: column;
			}

			.statistics-box-list-item-num {
				color: #01C3C5;
				font-size: 50rpx;
				font-weight: bold;
			}

			.statistics-box-list-item-txt {
				color: #666666;
				font-size: 26rpx;

				.statistics-box-list-item-txt-icon {
					background-color: #F0F0F0;
					border-radius: 50%;
					margin-left: 10rpx;
					width: 26rpx;
					height: 26rpx;
					font-weight: bold;
				}
			}
		}
	}

	.toDayNum {
		width: 100%;
		height: auto;
		margin-top: 20rpx;

		.toDayNum-box {
			width: calc(686rpx - 40rpx);
			height: 100%;
			background-color: #FFFFFF;
			border-radius: 24rpx;
			padding: 30rpx 20rpx;
		}

		.toDayNum-box-title {
			color: #333333;
			font-size: 32rpx;
			font-weight: bold;
		}

		.toDayNum-box-info {
			width: 100%;
			margin-top: 25rpx
		}

		.toDayNum-box-info-item {
			width: calc(313rpx - 40rpx);
			height: 230rpx;
			padding: 0 20rpx;
			background: linear-gradient(-90deg, #E3F6FD 0%, #D2F9FF 100%);
			border-radius: 24rpx;
			position: relative;

			.toDayNum-box-info-items {
				position: absolute;
				top: 0;
				left: 0;
				width: 313rpx;
				height: 230rpx;
				padding: 0 20rpx;
			}

			.toDayNum-box-info-item-title {
				color: #26B0D6;
				font-size: 32rpx;
				font-weight: 500;
				margin-top: 30rpx;
			}

			.toDayNum-box-info-item-list {
				width: 100%;
				margin-top: 44rpx;
			}

			.toDayNum-box-info-item-list-item {
				display: flex;
				align-items: center;
				justify-content: center;
				flex-direction: column;
			}

			.toDayNum-box-info-item-list-item-num {
				color: #13B1DD;
				font-size: 40rpx;
				font-weight: bold;
			}

			.toDayNum-box-info-item-list-item-txt {
				color: #666666;
				font-size: 26rpx;

				image {
					width: 26rpx;
					height: 26rpx;
					margin-left: 6rpx;
				}
			}
		}
	}

	.reservation {
		width: 100%;
		height: aito;
		margin-top: 20rpx;

		.reservation-box {
			width: calc(686rpx - 40rpx);
			padding: 30rpx 20rpx;
			background-color: #FFFFFF;
			border-radius: 24rpx;
		}

		.reservation-box-title {
			color: #333333;
			font-size: 32rpx;
			font-weight: bold;
		}

		.reservation-box-list {
			width: 100%;
			margin-top: 20rpx;

			.reservation-box-list-item {
				width: 200rpx;
				height: auto;
				display: flex;
				align-items: center;
				justify-content: center;
				flex-direction: column;
				background-color: #EFFFFF;
				border-radius: 16rpx;
			}

			.reservation-box-list-item-day {
				color: #01AFB1;
				font-size: 28rpx;
				font-weight: bold;
				margin-top: 24rpx;
			}

			.reservation-box-list-item-time {
				color: #01C3C5;
				font-size: 24rpx;
				font-weight: 500;
				margin: 10rpx 0;
			}

			.reservation-box-list-item-num {
				width: 100%;
				background-color: #01C3C5;
				color: #FFFFFF;
				font-size: 26rpx;
				border-radius: 0 0 16rpx 16rpx;
				padding: 4rpx 0;
			}
		}

		.reservation-box-txt {
			width: 100%;
			color: #333333;
			font-size: 26rpx;
			margin-top: 24rpx;
			overflow: hidden;
			white-space: nowrap;
			text-overflow: ellipsis;
			-o-text-overflow: ellipsis;


			text:nth-of-type(1) {
				font-size: 32rpx;
				color: #01C3C5;
			}

			text:nth-of-type(2) {
				color: #01C3C5;
			}
		}
	}

	.banner {
		width: 100%;
		height: 172rpx;
		margin-top: 25rpx;

		.banner-box {
			width: 686rpx;
			height: 100%;
			border-radius: 24rpx;
		}
	}
</style>