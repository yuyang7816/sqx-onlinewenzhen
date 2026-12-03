<template>
	<view style="padding-bottom: 40rpx;">
		<!-- 登录信息 -->
		<view class="topInfo flex align-center justify-center">
			<view class="topInfo-box flex align-center justify-between" @click="goNavLogin('/pages/my/userinfo')">
				<view class="topInfo-box-info flex align-center">
					<image :src="avatar?avatar:'../../static/logo.png'" mode="aspectFill"></image>
					<view class="topInfo-box-info-r">
						<view class="topInfo-box-info-r-name">
							{{token?userName:'登录'}}
						</view>
						<view v-if="token" class="topInfo-box-info-r-phone">
							ID:{{invitationCode}}
						</view>
					</view>
				</view>
				<up-icon name="arrow-right" color="#ffffff" size="24"></up-icon>
			</view>
		</view>
		<!-- 顶部统计 -->

		<view class="topNum flex align-center justify-center">
			<view class="topNum-box flex align-center justify-center">
				<view class="topNum-box-top flex align-center justify-between">
					<view class="topNum-box-top-l">
						上线接单
					</view>
					<view class="topNum-box-top-r">
						<up-switch v-model="isUp" activeColor="#01C3C5" @change="asyncChange" asyncChange
							:loading="loading"></up-switch>
					</view>
				</view>
				<view class="topNum-box-bottom flex align-center justify-around">
					<view class="topNum-box-item" @click="goNavLogin('/package/myPatient/myPatient')">
						<view class="topNum-box-item-num">
							{{patientCount}}
						</view>
						<view class="topNum-box-item-num-txt">
							患者总数
						</view>
					</view>
					<view class="topNum-box-item" @click="goNavLogin('/package/evaluate/evaluate')">
						<view class="topNum-box-item-num">
							{{evaluateCount}}
						</view>
						<view class="topNum-box-item-num-txt">
							我的评价
						</view>
					</view>
					<view class="topNum-box-item" @click="goNavLogin('/package/myFance/myFance')">
						<view class="topNum-box-item-num">
							{{followCount}}
						</view>
						<view class="topNum-box-item-num-txt">
							我的粉丝
						</view>
					</view>
				</view>



			</view>
		</view>
		<!-- 会员 -->
		<view class="vipInfo flex align-center justify-center">
			<view class="vipInfo-box flex align-center justify-between" @click="goNavLogin('/package/vip/vip')">
				<view class="vipInfo-box-l flex align-center">
					<image src="../../static/image/my/vipIcon.png" mode=""></image>
					{{isVip?vipExpireTime+'到期':'成为会员，尊享特权'}}
				</view>
				<view class="vipInfo-box-r">
					{{isVip?'立即续费':'立即开通'}}
				</view>
			</view>
		</view>
		<!-- 订单卡片 -->
		<view class="orderCard flex align-center justify-center">
			<view class="orderCard-box">
				<view @click="goNavLogin('/package/money/money')"
					class="orderCard-box-title flex align-center justify-between">
					收入结算
					<up-icon name="arrow-right" color="#999999" size="20"></up-icon>
				</view>
				<view class="orderCard-box-list flex align-center justify-around">
					<view class="orderCard-box-list-item" @click="goNavLogin('/package/money/money')">
						<image src="../../static/image/my/zhye.png" mode=""></image>
						<text>账户余额</text>
					</view>
					<view class="orderCard-box-list-item" @click="goNavLogin('/package/money/income?current=1')">
						<image src="../../static/image/my/wdsr.png" mode=""></image>
						<text>提现记录</text>
					</view>
					<view class="orderCard-box-list-item" @click="goNavLogin('/package/money/income?current=0')">
						<image src="../../static/image/my/symx.png" mode=""></image>
						<text>收益明细</text>
					</view>
				</view>
			</view>
		</view>
		<!-- 入驻 -->
		<view @click="goNavLogin('/package/Settled/Settled')" class="ruzhu flex align-center justify-center">
			<image class="ruzhu-box" src="../../static/image/my/joinDoctor.png" mode=""></image>
			<image class="ruzhu-title" src="../../static/image/my/rzTitleIcon.png" mode="widthFix"></image>
			<view class="ruzhu-btn flex align-center">
				立即认证
				<up-icon name="play-right-fill" color="#FD7402" size="10" style="margin-left: 10rpx;"></up-icon>
			</view>
		</view>
		<!-- 常用工具 -->
		<view class="moreTools flex align-center justify-center">
			<view class="moreTools-box">
				<view class="moreTools-box-title">
					常用工具
				</view>
				<view class="moreTools-box-list flex align-center justify-between flex-wrap">
					<view class="moreTools-box-list-item" @click="selectKeFu">
						<image src="../../static/image/my/kf.png" mode=""></image>
						<text>客服中心</text>
					</view>
					<!-- <view class="moreTools-box-list-item" @click="goNavLogin('/package/team/team')">
						<image src="../../static/image/my/fx.png" mode=""></image>
						<text>我的分销</text>
					</view> -->
					<view class="moreTools-box-list-item" @click="goNavLogin('/pages/my/invitationUser')">
						<image src="../../static/image/my/yq.png" mode=""></image>
						<text>邀请好友</text>
					</view>
					<view @click="goNavLogin('/package/serverPrice/serverPrice')" class="moreTools-box-list-item">
						<image src="../../static/image/my/hz.png" mode=""></image>
						<text>服务设置</text>
					</view>
					<!-- <view class="moreTools-box-list-item" @click="goNavLogin('/package/feedback/index')">
						<image src="../../static/image/my/ts.png" mode=""></image>
						<text>投诉反馈</text>
					</view> -->
					<view class="moreTools-box-list-item" @click="goNavLogin('/package/feedbackIndex/feedbackIndex')">
						<image src="../../static/image/my/bz.png" mode=""></image>
						<text>帮助中心</text>
					</view>
					<view class="moreTools-box-list-item" @click="goNavLogin('/package/feedback/index')">
						<image src="../../static/image/my/fk.png" mode=""></image>
						<text>意见反馈</text>
					</view>
					<view @click="goNavLogin('/package/setting/setting')" class="moreTools-box-list-item">
						<image src="../../static/image/my/setting.png" mode=""></image>
						<text>设置中心</text>
					</view>
					<view style="height: 0;width: 100rpx;" class="moreTools-box-list-item"></view>
					<view style="height: 0;width: 100rpx;" class="moreTools-box-list-item"></view>
				</view>
			</view>
		</view>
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
		onShow
	} from '@dcloudio/uni-app';
	const {
		proxy
	} = getCurrentInstance();
	const token = ref('');
	const userId = ref('');
	const invitationCode = ref(''); //邀请码
	const userName = ref(''); //用户名
	const avatar = ref(''); //头像
	const followCount = ref(0); //我的粉丝
	const evaluateCount = ref(0); //我的评价
	const patientCount = ref(0); //患者数
	//是否是会员
	const isVip = ref(false);
	//会员过期时间
	const vipExpireTime = ref('');
	//是否上线
	const isUp = ref(false);
	//switch是否加在中
	const loading = ref(false);
	onShow(() => {
		if (uni.getStorageSync('token')) {
			token.value = uni.getStorageSync('token');
			invitationCode.value = uni.getStorageSync('invitationCode');
			userName.value = uni.getStorageSync('userName')
			getUserInfo();
			aggregate();
		} else {
			isVip.value = false;
			vipExpireTime.value = '';
			token.value = '';
			invitationCode.value = '';
			userName.value = '';
			avatar.value = '';
			followCount.value = 0; //我的粉丝数
			evaluateCount.value = 0; //我的评价
			patientCount.value = 0; //患者数
		}
	});
	//上线/下线
	const asyncChange = (e) => {
		if (!uni.getStorageSync('token')) {
			uni.navigateTo({
				url: '/pages/public/login'
			})
			return
		}
		uni.showModal({
			title: '提示',
			content: e ? '确定要上线吗' : '确定要下线吗',
			confirmColor: '#01C3C5',
			success: (res) => {
				if (res.confirm) {
					loading.value = true
					proxy.$http.postT('/app/user/upShopState', {}).then(res => {
						if (res.code == 0) {
							getUserInfo();
						} else {
							loading.value = false
							uni.showToast({
								title: res.msg,
								icon: 'none'
							})
						}
					})
				}
			},
		});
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
	//获取信息统计
	const aggregate = () => {
		proxy.$http.getT('/app/indent/getMyStatistics').then(res => {
			if (res.code == 0) {
				followCount.value = res.data.followCount; //我的粉丝数
				evaluateCount.value = res.data.evaluateCount; //我的评价
				patientCount.value = res.data.patientCount; //患者数
			}
		})
	};
	//获取个人信息
	const getUserInfo = () => {
		proxy.$http.getT('/app/user/selectUserById').then(res => {
			if (res.code == 0) {
				invitationCode.value = res.data.invitationCode
				userName.value = res.data.userName
				avatar.value = res.data.avatar
				uni.setStorageSync('avatar', res.data.avatar)
				if (res.data.isVip && res.data.isVip == 1) {
					isVip.value = true
					vipExpireTime.value = res.data.vipExpireTime
				} else {
					isVip.value = false
				}
				if (res.data.shopState === 0) { //下线
					isUp.value = false
				} else { //上线
					isUp.value = true
				}
				loading.value = false
			}
		})
	};
	//跳转（不需要登录）
	const goNav = (url) => {
		uni.navigateTo({
			url: url
		})
	}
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

	}
</script>

<style lang="scss">
	.topInfo {
		width: 100%;
		height: auto;
		background-color: #01C3C5;

		.topInfo-box {
			width: 686rpx;
			height: 100%;
			padding-bottom: 140rpx;
			padding-top: 20rpx;
		}

		.topInfo-box-info {
			image {
				width: 130rpx;
				height: 130rpx;
				border-radius: 50%;
				margin-right: 16rpx;
			}

			.topInfo-box-info-r {
				color: #ffffff;

				.topInfo-box-info-r-name {
					font-size: 30rpx;
					font-weight: bold;
				}

				.topInfo-box-info-r-phone {
					font-size: 24rpx;
				}
			}
		}
	}

	.topNum {
		width: 100%;
		height: auto;
		position: relative;
		margin-top: -100rpx;

		.topNum-box {
			width: 686rpx;
			padding: 30rpx 0;
			// height: 184rpx;
			background-color: #ffffff;
			border-radius: 24rpx;
			flex-direction: column;

			.topNum-box-top {
				width: calc(100% - 60rpx);
				padding: 0 30rpx;

				.topNum-box-top-l {
					font-weight: bold;
				}
			}

			.topNum-box-bottom {
				width: 100%;
				margin-top: 30rpx;
			}
		}

		.topNum-box-item {
			text-align: center;

			.topNum-box-item-num {
				color: #333333;
				font-size: 38rpx;
				font-weight: bold;
			}

			.topNum-box-item-num-txt {
				color: #999999;
				font-size: 26rpx;
			}
		}
	}

	.vipInfo {
		width: 100%;
		height: 84rpx;
		margin-top: 20rpx;

		.vipInfo-box {
			width: 686rpx;
			height: 100%;
			background: linear-gradient(-20deg, #FFE8AA 0%, #FCEDBF 100%);
			border-radius: 16rpx;
		}

		.vipInfo-box-l {
			color: #574C2F;
			font-size: 30rpx;
			padding-left: 30rpx;

			image {
				width: 56rpx;
				height: 50rpx;
				margin-right: 10rpx;
			}
		}

		.vipInfo-box-r {
			margin-right: 30rpx;
			color: #FED7A2;
			font-size: 22rpx;
			background: linear-gradient(-57deg, #000000 0%, #2F2927 100%);
			border-radius: 23rpx;
			padding: 8rpx 16rpx;
		}
	}

	.orderCard {
		width: 100%;
		height: 270rpx;
		margin-top: 20rpx;

		.orderCard-box {
			width: 686rpx;
			height: 100%;
			background-color: #ffffff;
			border-radius: 24rpx;
		}

		.orderCard-box-title {
			padding: 0 30rpx;
			margin-top: 56rpx;
			color: #1A1A1A;
			font-size: 32rpx;
			font-weight: bold;
		}

		.orderCard-box-list {
			margin-top: 36rpx;

			.orderCard-box-list-item {
				display: flex;
				align-items: center;
				justify-content: center;
				flex-direction: column;

				image {
					width: 58rpx;
					height: 58rpx;
				}

				text {
					color: #333333;
					font-size: 28rpx;
				}
			}
		}
	}

	.ruzhu {
		width: 100%;
		height: 180rpx;
		margin-top: 20rpx;
		position: relative;

		.ruzhu-box {
			width: 686rpx;
			height: 100%;
			border-radius: 24rpx;
		}

		.ruzhu-title {
			width: 340rpx;
			position: absolute;
			top: 40rpx;
			left: 60rpx;
		}

		.ruzhu-btn {
			position: absolute;
			top: 96rpx;
			left: 60rpx;
			background-color: #ffffff;
			padding: 8rpx 20rpx;
			border-radius: 40rpx;
			color: #FD7402;
			font-size: 24rpx;
			font-weight: bold;
		}
	}

	.moreTools {
		width: 100%;
		height: auto;
		margin-top: 20rpx;

		.moreTools-box {
			width: 686rpx;
			height: 100%;
			background-color: #ffffff;
			border-radius: 24rpx;
		}

		.moreTools-box-title {
			color: #1A1A1A;
			font-size: 32rpx;
			font-weight: bold;
			padding: 30rpx;
			border-bottom: 1px solid #E6E6E6;
		}

		.moreTools-box-list {
			padding: 20rpx 0;

			.moreTools-box-list-item {
				display: flex;
				align-items: center;
				justify-content: center;
				flex-direction: column;
				margin: 24rpx 30rpx;

				image {
					width: 46rpx;
					height: 46rpx;
				}

				text {
					color: #333333;
					font-size: 24rpx;
					margin-top: 6rpx;
				}
			}
		}
	}
</style>