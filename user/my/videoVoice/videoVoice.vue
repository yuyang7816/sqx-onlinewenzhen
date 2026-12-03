<template>
	<view class="videoContont" :style="{height:screenHeight+'px'}">
		<!-- 发起人 -->
		<block v-if="messageType==20">
			<!-- 我的视频(拨打视频未接通) -->
			<view v-show="isOpenCamera" class="local-video" :class="isJie?'mySmartVideo':''"
				:style="{height:screenHeight+'px'}" id="local-video">
			</view>
			<!-- 对方的视频（拨打视频接通后） -->
			<view class="local-video" :style="{height:screenHeight+'px'}" v-show="isJie == true" id="myLocalVideo">
			</view>
		</block>
		<!-- 顶部信息 -->
		<!-- <view class="topInfo" v-if="isRol == 1 && userType == 2">
			<image class="topInfo-avatar" :src="resumesIdInfo.avatar" mode="aspectFill"></image>
			<view class="topInfo-name">
				{{resumesIdInfo.resumesName}}
			</view>
			<view class="topInfo-time">
				<smhTimer v-if="isJie" ref="timer" @timing="timing" :auto="isJie" />
			</view>
		</view> -->
		<!-- <view class="topInfo" v-if="isRol == 1 && userType == 1">
			<image class="topInfo-avatar" :src="company.companyLogo" mode="aspectFill"></image>
			<view class="topInfo-name">
				{{company.companyName}}
			</view>
			<view class="topInfo-time">
				<smhTimer v-if="isJie" ref="timer" @timing="timing" :auto="isJie" />
			</view>
		</view> -->
		<!-- 接电话的显示 -->
		<view class="topInfo" v-if="isRol == 2">
			<image class="topInfo-avatar" :src="byUserInfo.realAvatar?byUserInfo.realAvatar:'/static/logo.png'"
				mode="aspectFill"></image>
			<view class="topInfo-name">
				{{byUserInfo.realName?byUserInfo.realName:'医生'}}
			</view>
			<view class="topInfo-time" v-if="isRol == 2">
				<smhTimer v-if="isJie" ref="timer" @timing="timing" :auto="isJie" />
				<block v-else>
					邀请你通话...
				</block>
			</view>
		</view>
		<!-- <view class="topInfo" v-if="isRol == 2 && userType == 2">
			<image class="topInfo-avatar" :src="resumesIdInfo.avatar" mode="aspectFill"></image>
			<view class="topInfo-name">
				{{resumesIdInfo.resumesName}}
			</view>
			<view class="topInfo-time" v-if="isRol == 2">
				邀请你通话...
				<smhTimer v-if="isJie" ref="timer" @timing="timing" :auto="isJie" />
			</view>
		</view> -->
		<!-- 未接通 -->
		<block v-if="isJie == false">
			<!-- 发起人 -->
			<view v-if="isRol==1" class="bottomInfo flex align-center justify-center">
				<view class="bottomInfo-item" @click="jieOrGuaCall(4)">
					<image class="bottomInfo-item-img" src="../../static/image/voice/cancel.png" mode=""></image>
					<view class="bottomInfo-item-txt">
						取消
					</view>
				</view>
			</view>
			<!-- 底部操作(语音未接通) 接受人 -->
			<view v-if="isRol==2" class="bottomInfo flex align-center justify-between">
				<view class="bottomInfo-item" @click="jieOrGuaCall(4)">
					<image class="bottomInfo-item-img" src="../../static/image/voice/cancel.png" mode=""></image>
					<view class="bottomInfo-item-txt">
						取消
					</view>
				</view>
				<view class="bottomInfo-item" @click="jieOrGuaCall(2)">
					<image class="bottomInfo-item-img" src="../../static/image/voice/answer.png" mode=""></image>
					<view class="bottomInfo-item-txt">
						接听
					</view>
				</view>
			</view>

		</block>
		<!-- 接通 -->
		<block v-if="isJie">
			<!-- 语音通话 -->
			<view class="bottomInfo flex align-center justify-between" v-if="messageType == 21">
				<view class="bottomInfo-item" @click="setStopLocalAudio()">
					<view class="bottomInfo-item-center">
						<image class="bottomInfo-item-centerI"
							:src="isOpenMicrophone?'../../static/image/voice/openMkf.png':'../../static/image/voice/closeMkf.png'"
							mode="widthFix">
						</image>
					</view>
					<view class="bottomInfo-item-txt">
						{{isOpenMicrophone?'麦克风已开':'麦克风已关'}}
					</view>
				</view>
				<view class="bottomInfo-item" @click="jieOrGuaCall(4)">
					<image class="bottomInfo-item-img" src="../../static/image/voice/cancel.png" mode=""></image>
					<view class="bottomInfo-item-txt">
						挂断
					</view>
				</view>
			</view>
			<!-- 视频 -->
			<view class="bottomInfo flex align-center justify-between flex-wrap" v-if="messageType == 20">
				<view class="bottomInfo-item" @click="setStopLocalAudio()">
					<view class="bottomInfo-item-center">
						<image class="bottomInfo-item-centerI"
							:src="isOpenMicrophone?'../../static/image/voice/openMkf.png':'../../static/image/voice/closeMkf.png'"
							mode="widthFix">
						</image>
					</view>
					<view class="bottomInfo-item-txt">
						{{isOpenMicrophone?'麦克风已开':'麦克风已关'}}
					</view>
				</view>
				<view class="bottomInfo-item">
					<!-- 前置摄像头开启 -->
					<view class="bottomInfo-item-center" v-if="cameraType==1" @click="selectVideoCamera()">
						<image class="bottomInfo-item-centerI" style="width: 70rpx;"
							src="../../static/image/voice/fanzhuan_font.png" mode="widthFix">
						</image>
					</view>
					<!-- 后置摄像头开启 -->
					<view class="bottomInfo-item-center" @click="selectVideoCamera()"
						style="background-color: rgba(27,27,27, 0.4);" v-else>
						<image class="bottomInfo-item-centerI" style="width: 70rpx;"
							src="../../static/image/voice/fanhzuan-back.png" mode="widthFix">
						</image>
					</view>
					<view class="bottomInfo-item-txt">
						翻转摄像头
					</view>
				</view>
				<view class="bottomInfo-item">
					<!-- 摄像头开启 -->
					<view class="bottomInfo-item-center" v-if="isOpenCamera" @click="closeCamera()">
						<image class="bottomInfo-item-centerI" style="width: 70rpx;"
							src="../../static/image/voice/openSxt.png" mode="widthFix">
						</image>
					</view>
					<!-- 摄像头已关 -->
					<view class="bottomInfo-item-center" @click="openCamera()"
						style="background-color: rgba(27,27,27, 0.4);" v-else>
						<image class="bottomInfo-item-centerI" style="width: 70rpx;"
							src="../../static/image/voice/closeSxt.png" mode="widthFix">
						</image>
					</view>
					<view class="bottomInfo-item-txt">
						{{isOpenCamera?'摄像头已开':'摄像头已关'}}
					</view>
				</view>
				<view class="bottomInfo-item" style="height: 0;width: 164rpx;">

				</view>
				<view class="bottomInfo-item" @click="jieOrGuaCall(4)" style="margin-top: 20rpx;">
					<image class="bottomInfo-item-img" src="../../static/image/voice/cancel.png" mode=""></image>
					<view class="bottomInfo-item-txt">
						挂断
					</view>
				</view>
				<view class="bottomInfo-item" style="height: 0;width: 164rpx;">

				</view>
			</view>
		</block>


	</view>
</template>

<script setup>
	import TRTC from 'trtc-sdk-v5';
	import {
		BasicBeauty
	} from 'trtc-sdk-v5/plugins/video-effect/basic-beauty';
	import smhTimer from '@/components/smh-timer/smh-timer.vue';
	import {
		ref,
		reactive,
		getCurrentInstance,
		watch,
		markRaw
	} from 'vue';
	import {
		onLoad,
		onUnload,
		onBackPress
	} from '@dcloudio/uni-app';
	const {
		proxy
	} = getCurrentInstance();
	//trtcSdkAppId
	const sdkAppId = ref(parseInt(uni.getStorageSync('sdkAppId')));
	const byUserId = ref('');
	const chatContentId = ref('');
	const isRol = ref(1); //1:发起人 2：接受人
	const messageType = ref('21'); //类型 20:视频通话 21:语音通话
	const chatConversationId = ref('');
	const screenHeight = ref(''); //屏幕高度
	const videoStatusInter = ref(null); //获取通话状态定时器
	const videoStatus = ref(1); //通话状态 1:未接通 2:接通 4:挂断
	const isJie = ref(false); //是否接通 true:接通 false:未接通
	const trtc = markRaw(TRTC.create()); //trtc单例对象
	const isOpenMicrophone = ref(true); //是否打开麦克风
	const isOpenCamera = ref(true); //摄像头是否开启
	const isRemoterAvailable = ref(false); //是否拉取到别人的视频流
	const cameraType = ref(1); //默认使用前置摄像头
	//对方的用户信息
	const byUserInfo = reactive({});
	// 使用watch监听videoStatus的变化
	watch(videoStatus, (newValue) => {
		// 通话中
		if (newValue === 2) {
			console.log('开始拉取视频');
			// 接通后开启音频
			startLocalAudio();
			isJie.value = true;
		} else if (newValue === 4) { // 如果等于4，那么就是挂断电话
			console.log(newValue, '走这里了4444444');
			exitRoom();
		}
	});
	onLoad(option => {
		//获取手机系统状态栏高度
		let systemInfo = uni.getSystemInfoSync();
		screenHeight.value = systemInfo.screenHeight - systemInfo.statusBarHeight;
		//定时获取通话状态
		getVideoStatus();
		if (option.byUserId) {
			byUserId.value = option.byUserId
			getByUserInfo();
		}
		if (option.isRol) {
			isRol.value = option.isRol
		}
		if (option.messageType) {
			messageType.value = option.messageType
		}
		if (option.chatConversationId) {
			chatConversationId.value = option.chatConversationId
		}
		if (option.chatContentId) {
			chatContentId.value = option.chatContentId
			//获取getUserSig 开始进房操作
			getUserSig();
		}
		onRemoteVideoAvailable();
		getRemoteUserExit();
		addRefreshListener();
	});
	onUnload(e => {
		console.log(e, '页面卸载')
		clearInterval(videoStatusInter.value)
		videoStatusInter.value = null
		unloadRoom();
	});
	onBackPress(e => {
		if (e.from != 'navigateBack') { //如果不是挂断也走挂断操作
			jieOrGuaCall(5);
		}
	});
	//获取对方的用户信息
	const getByUserInfo = () => {
		let data = {
			userId: byUserId.value
		}
		proxy.$http.getT('/app/user/getUserAndDoctorInfo', data).then(res => {
			if (res.code == 0) {
				Object.assign(byUserInfo, res.data.userCertification)
			}
		})
	};
	//关闭/开启摄像头
	const setStopLocalAudio = async () => {
		if (isOpenMicrophone.value) { //如果开启则静音
			await trtc.updateLocalAudio({
				mute: true
			})
			isOpenMicrophone.value = false
		} else {
			await trtc.updateLocalAudio({
				mute: false
			})
			isOpenMicrophone.value = true
		}
	};
	//翻转摄像头
	const selectVideoCamera = async () => {
		if (cameraType.value == 2) { //切换至前置摄像头
			await trtc.updateLocalVideo({
				option: {
					useFrontCamera: true
				}
			});
			cameraType.value = 1
		} else { //切换至后置摄像头
			await trtc.updateLocalVideo({
				option: {
					useFrontCamera: false
				}
			});
			cameraType.value = 2
		}
	};
	//打开摄像头
	const openCamera = async () => {
		// 打开摄像头
		await trtc.updateLocalVideo({
			mute: false
		});
		isOpenCamera.value = true
	};
	//关闭摄像头
	const closeCamera = async () => {
		// 关闭摄像头，在关闭摄像头后，摄像头预览画面会变成黑屏，您可以在此时显示业务侧自身的 UI 遮罩。
		await trtc.updateLocalVideo({
			mute: true
		});
		isOpenCamera.value = false
	};
	//监听页面是否刷新了
	const addRefreshListener = () => {
		// 监听页面显示的事件，可以用来判断是否刷新了页面
		window.addEventListener('pageshow', (event) => {
			console.log(event, '页面刷新了')
			// alert('页面刷新了')
			jieOrGuaCall(5);
			// 页面刷新了直接挂断电话
		});
	};
	//对方退房（挂断）
	const getRemoteUserExit = () => {
		//监听对方是否退房
		trtc.on(TRTC.EVENT.REMOTE_USER_EXIT, event => {
			// 如果对方退房了则是对方挂断了了,自己也走退房
			exitRoom()
		});
	};
	//创建trtc单例并监听视频流
	const onRemoteVideoAvailable = () => {
		trtc.on(TRTC.EVENT.REMOTE_VIDEO_AVAILABLE, ({
			userId,
			streamType
		}) => {
			isRemoterAvailable.value = true
			// 为了播放视频画面，您需在 DOM 中放置一个 HTMLElement，可以是一个 div 标签，假设其 id 为 `${userId}_${streamType}`
			const view = 'myLocalVideo';
			trtc.startRemoteVideo({
				userId,
				streamType,
				view
			});
			console.log('已拉取到别人的视频流')
			//已拉取到别人的视频流

		});
	};
	//接电话或拒绝
	const jieOrGuaCall = (type) => {
		let data = {
			videoStatus: type,
			chatContentId: chatContentId.value,
		}
		proxy.$http.post('/app/chat/updateChatContent', data).then(res => {
			if (res.code == 0) {
				if (type == 4 || type == 5) {
					exitRoom();
				} else if (type == 2) { //接通（接受人）
					isJie.value = true
					if (messageType.value == 20) { //视频通话时开启摄像头
						setTimeout(() => {
							openCameraAndAudio()
						}, 500)
					}
				}
			} else {
				uni.showToast({
					title: res.msg,
					icon: 'none'
				})
			}
		})
	};
	//退房并销毁trtc
	const unloadRoom = async () => {
		await trtc.exitRoom();
		// 退房成功后，若后续无需使用 trtc 实例，则可以调用 trtc.destroy 方法销毁实例，及时释放相关资源。销毁后的 trtc 实例无法继续使用，需要重新创建新的实例。
		trtc.destroy();
	};
	//退房
	const exitRoom = async () => {
		let pages = getCurrentPages();
		let hasPrevPage = pages.length > 1;
		if (hasPrevPage) {
			// 有上一页
			//直接返回
			uni.navigateBack()
			uni.setStorageSync('isDial', false)
		} else {
			// 没有上一页
			//返回首页
			uni.switchTab({
				url: '/pages/index/index'
			})
			uni.setStorageSync('isDial', false)
		}
	};
	//开启麦克风
	const startLocalAudio = async () => {
		//开启麦克风
		await trtc.startLocalAudio();
		isOpenMicrophone.value = true
	};
	//获取sign
	const getUserSig = () => {
		proxy.$http.getT('/app/chat/selectSign').then(res => {
			if (res.code == 0) {
				//进房
				setEnterRoom(res.data);
			} else {
				uni.showToast({
					title: res.msg,
					icon: 'none'
				})
			}
		})
	};
	//h5进房
	const setEnterRoom = async (userSig) => {
		try {
			let data = {
				strRoomId: chatContentId.value.toString(),
				scene: 'rtc', //rtc实时通话模式 live在线直播模式
				sdkAppId: sdkAppId.value,
				userId: uni.getStorageSync('userId') + '',
				userSig: userSig,
				role: 'anchor', //anchor:“主播”角色，可以推流和拉流。 audience:“观众”角色，只能拉流观看，无法推流。
				autoReceiveAudio: true, //自动接收音频
			}
			await trtc.enterRoom(data);
			if (messageType.value == 20) { //视频通话时开启摄像头
				// if (this.isRol == 1) { //是发起人则直接打开摄像头
				// 	this.openCameraAndAudio()
				// }
				openCameraAndAudio();

			}
			console.log('进房成功');
		} catch (error) {
			console.error('进房失败 ' + error);
		}
	};
	const openCameraAndAudio = async () => {
		//开启摄像头
		const view = 'local-video';
		await trtc.startLocalVideo({
			view
		});
		// 设置基础美颜效果
		await trtc.startPlugin('BasicBeauty', {
			beauty: 0.5, // 美颜
			brightness: 0.5, // 明亮
			ruddy: 0.5, // 红润
		});
		//摄像头状态设置为开启
		isOpenCamera.value = true
	};
	//定时器获取接电话的状态
	const getVideoStatus = () => {
		videoStatus.value = uni.getStorageSync('videoStatus')
		videoStatusInter.value = setInterval(() => {
			videoStatus.value = uni.getStorageSync('videoStatus')
		}, 1000)
	}
</script>

<style lang="scss">
	.videoContont {
		background-image: radial-gradient(circle at center, #00DD9A 10%, #0D0D0D 100%);
		position: relative;
	}

	.mySmartVideo {
		width: 200rpx !important;
		height: 300rpx !important;
		border-radius: 24rpx !important;
		position: fixed !important;
		top: 100rpx !important;
		right: 30rpx !important;
		z-index: 9999 !important;
	}

	.local-video {
		width: 100%;
	}

	.topInfo {
		width: 100%;
		height: auto;
		position: absolute;
		top: 230rpx;
		display: flex;
		flex-direction: column;
		align-items: center;
		justify-content: center;

		.topInfo-avatar {
			width: 170rpx;
			height: 170rpx;
			border-radius: 24rpx;
		}

		.topInfo-name {
			color: #FFFFFF;
			font-size: 44rpx;
			font-weight: 500;
			margin-top: 20rpx;
		}

		.topInfo-time {
			color: #FFFFFF;
			font-size: 28rpx;
			font-weight: 500;
			margin-top: 20rpx;
		}
	}

	.bottomInfo {
		width: calc(100% - 100rpx);
		height: auto;
		position: absolute;
		bottom: 180rpx;
		left: 0;
		padding: 0 50rpx;

		.bottomInfo-item {
			display: flex;
			flex-direction: column;
			align-items: center;
			justify-content: center;
		}

		.bottomInfo-item-center {
			width: 164rpx;
			height: 164rpx;
			border-radius: 50%;
			background-color: #FFFFFF;
			display: flex;
			align-items: center;
			justify-content: center;

			.bottomInfo-item-centerI {
				width: 64rpx;
				height: 64rpx;
			}
		}


		.bottomInfo-item-img {
			width: 164rpx;
			height: 164rpx;
			border-radius: 50%;
		}

		.bottomInfo-item-txt {
			color: #FFFFFF;
			font-size: 28rpx;
			font-weight: 500;
			margin-top: 12rpx;
		}
	}
</style>