<!-- 帮助反馈页面 -->
<template>
	<view>
		<view class="bg-list">
			<view v-for="(item,index) in helpClassifyList" :key="index" :title="item.helpClassifyName"
				class="list-title padding-bottom">
				<view class="flex align-center justify-between" @click.stop="openList(item)">
					<view class="text-title">{{item.helpClassifyName}}</view>
					<view @click.stop="openList(item)">
						<image src="/static/image/feedbackIndex/up.png" style="width: 21rpx;height: 15rpx;"
							v-if="item.parentId==0">
						</image>
						<image src="/static/image/feedbackIndex/dowm.png" style="width: 21rpx;height: 15rpx;" v-else>
						</image>
					</view>
				</view>
				<view v-for="(problemItem,problemIndex) in item.helpWordList" :key="problemIndex" class="list-question"
					hover-class="hover" @click="onClick(problemItem)" v-if="item.parentId==0">
					<view class="text-item">{{problemItem.helpWordTitle}}</view>
					<view class="line" v-if="problemIndex!=item.helpWordList.length-1"></view>
				</view>
			</view>
		</view>
		<view class="bg-box">
			<view class="bg-white-box">
				<image src="/static/image/feedbackIndex/icon-letter.png" class="image"></image>
				<view class="text-feedback" hover-class="hover" @click="Changekefu">联系客服</view>

				<view class="vertical-line"></view>

				<image src="/static/image/feedbackIndex/icon-edit.png" class="image"></image>
				<view class="text-feedback" hover-class="hover" @click="toFeedback">我要反馈</view>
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
		onLoad
	} from '@dcloudio/uni-app';
	const {
		proxy
	} = getCurrentInstance();
	//列表
	const helpClassifyList = reactive([]);
	onLoad(option => {
		getlist();
	});
	const getlist = () => {
		let data = {
			types: 1
		}
		proxy.$http.get('/app/helpWord/selectHelpList', data).then(res => {
			if (res.code == 0) {
				helpClassifyList.splice(0, helpClassifyList.length, ...res.data);
				helpClassifyList.map(item => {
					item.parentId = 1
				})
			}
		})
	};
	//显示/折叠更多
	const openList = (item) => {
		item.parentId == 1 ? item.parentId = 0 : item.parentId = 1;
	};
	//点击跳转详情
	const onClick = (item) => {
		uni.navigateTo({
			url: '/package/helpDetail/helpDetail?title=' + item.helpWordTitle + '&helpWordId=' + item
				.helpWordId,
		})
	};
	const Changekefu = () => {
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
				corpId: uni.getStorageSync('kefuAppId'),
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
	//反馈
	const toFeedback = () => {
		if (uni.getStorageSync('token')) {
			uni.navigateTo({
				url: '/package/feedback/index'
			});
		} else {
			uni.showModal({
				title: '提示',
				content: '您还未登录,请先登录',
				success: function(res) {
					if (res.confirm) {
						console.log('用户点击确定');
						uni.navigateTo({
							url: '/pages/public/login'
						})
					} else if (res.cancel) {
						console.log('用户点击取消');
					}
				}
			})
		}
	};
</script>

<style>
	page {
		background-color: #FFFFFF;
		height: 100%;
	}




	.bg-box {
		background-color: #FFFFFF;
		position: fixed;
		bottom: 0;
		left: 0;
		right: 0;
	}

	.bg-list {
		margin-bottom: 100rpx;
		background-color: #FFFFFF;
		padding: 30rpx
	}

	.bg-white-box {
		background-color: #F7F7F7;
		margin: 30rpx;
		display: flex;
		flex-direction: row;
		justify-content: center;
		align-items: center;
		padding: 10rpx;
		border-radius: 20rpx;
		color: #000;
		font-size: 32rpx;
	}

	.vertical-line {
		height: 20rpx;
		background-color: #cecece;
		width: 2rpx;
		margin-left: 30rpx;
		margin-right: 30rpx;
	}

	.line {
		width: 100%;
		height: 1rpx;
		background-color: #d3d3d3;
	}



	.text-title {
		color: #000;
		font-size: 32rpx;
		font-weight: bold;
	}

	.text-item {
		color: #999999;
		font-size: 28rpx;
		padding: 24rpx 0rpx;
	}

	.list-title {
		margin-bottom: 30rpx;
	}

	.list-question {
		color: #000;
		font-size: 28rpx;
	}

	.hover {
		background-color: #ffffff;
		opacity: 0.6;
	}

	.image {
		width: 40rpx;
		height: 40rpx;
		margin-left: 20rpx;
	}

	.text-feedback {
		padding: 20rpx;
		/* color: #000000; */
	}

	.text-top {
		margin: 30rpx;
		color: #000;
		font-size: 34rpx;
	}
</style>