<script setup>
	import {
		getCurrentInstance
	} from 'vue';
	const {
		proxy
	} = getCurrentInstance();
	import {
		onLaunch,
		onShow,
		onHide
	} from '@dcloudio/uni-app';

	onLaunch(() => {

		setInterval(() => {
			if (uni.getStorageSync('token')) {
				// #ifdef APP || H5
				proxy.$http.getT('/app/chat/selectUserChatVideo').then(res => {
					if (res.code == 0 && res.data) {
						// videoStatus 状态  1是发起 2是通话中 3是已取消 4是已拒绝 5是已结束  不过他只会返回1和2
						if (res.data.videoStatus) {
							console.log(res.data)
							uni.setStorageSync('videoStatus', res.data.videoStatus)
							uni.setStorageSync('messageType', res.data.messageType) //4视频通话 5语音通话
							if (res.data.videoStatus == 1 || res.data.videoStatus == 2) {
								console.log(uni.getStorageSync('isDial'))
								if (!uni.getStorageSync('isDial')) {
									uni.setStorageSync('isDial',
										true) //跳转通话页面  做标识  true 已跳转 false 未跳转
									uni.navigateTo({
										url: '/my/videoVoice/videoVoice?byUserId=' +
											res.data.userId +
											'&chatContentId=' + res.data.chatContentId +
											'&isRol=2&messageType=' + res.data
											.messageType + '&chatConversationId=' + res
											.data.chatConversationId
									})
								}
							}
						}
					} else {
						uni.setStorageSync('videoStatus', 4)
					}
				})
				// #endif
				//定时获取未读消息数
				proxy.$http.getT('/app/chat/selectChatCount?userId=' + uni.getStorageSync('userId')).then(
					res => {
						if (res.code == 0) {
							if (res.data.messageCount > 0 || res.data.chatCount > 0) {
								uni.setStorageSync('messageCount', res.data.messageCount)
								let pages = getCurrentPages();
								let currentPage = pages[pages.length - 1];
								if (currentPage.route == 'pages/index/index' || currentPage.route ==
									'pages/msg/msg' || currentPage.route == 'pages/my/my') {
									uni.setTabBarBadge({
										index: 2,
										text: (Number(res.data.messageCount) + Number(res.data
											.chatCount)).toString()
									})
								}
							} else {

								uni.removeStorageSync('messageCount')
								let pages = getCurrentPages();
								let currentPage = pages[pages.length - 1];
								if (currentPage.route == 'pages/index/index' || currentPage.route ==
									'pages/msg/msg' || currentPage.route == 'pages/my/my') {
									uni.removeTabBarBadge({
										index: 2
									})
								}


							}
						}
					})
			}
		}, 5000)
		console.log('onLaunch')
		//会员折扣 350
		proxy.$http.get('/app/common/type/350').then(res => {
			if (res.code == 0 && res.data.value) {
				uni.setStorageSync('memberDiscount', res.data.value)
			}
		})
		//预计接诊时间（分钟）  357
		proxy.$http.get('/app/common/type/357').then(res => {
			if (res.code == 0 && res.data.value) {
				uni.setStorageSync('getTimeMin', res.data.value)
			}
		})
		//服务用户 358
		proxy.$http.get('/app/common/type/358').then(res => {
			if (res.code == 0 && res.data.value) {
				uni.setStorageSync('serverUserNum', res.data.value)
			}
		})
		//企业微信客服链接
		proxy.$http.get('/app/common/type/274').then(res => {
			if (res.code == 0 && res.data.value) {
				uni.setStorageSync('kefu', res.data.value)
			}
		})
		//企业微信客服appid
		proxy.$http.get('/app/common/type/275').then(res => {
			if (res.code == 0 && res.data.value) {
				uni.setStorageSync('kefuAppId', res.data.value)
			}
		})
		//客服类型  328
		proxy.$http.get('/app/common/type/328').then(res => {
			if (res.code == 0 && res.data.value) {
				uni.setStorageSync('SelKeFu', res.data.value)
			}
		})
		//客服电话  329
		proxy.$http.get('/app/common/type/329').then(res => {
			if (res.code == 0 && res.data.value) {
				uni.setStorageSync('kefuPhone', res.data.value)
			}
		})
		//腾讯云实时语音SDKAppID
		proxy.$http.get('/app/common/type/814').then(res => {
			if (res.code == 0 && res.data.value) {
				uni.setStorageSync('sdkAppId', res.data.value)
			}
		})
	});
	onShow(() => {
		console.log('onShow')
	});
	onHide(() => {
		console.log('onHide')
	});
</script>

<style lang="scss">
	/*每个页面公共css */
	//uview-plus公共样式
	@import "@/uni_modules/uview-plus/index.scss";
	//自定义公共样式
	@import "@/static/css/main.css";
	@import '@/static/css/common.css';
	@import '@/static/css/simplepro.css';

	page {
		background-color: #F5F7FF !important;
	}
</style>