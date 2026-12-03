<template>
	<view>
		<view class="topBg flex align-end justify-center"></view>
		<view class="titleInfo flex align-center justify-center">
			<view class="titleInfo-box">
				<view class="titleInfo-box-title">
					优选资深医生 {{getTimeMin}}分钟接诊
				</view>
				<view class="titleInfo-box-titles">
					已服务超{{serverUserNum}}用户
				</view>
				<view class="titleInfo-box-lc flex align-center justify-center">
					<view class="titleInfo-box-lc-item flex align-center">
						<image src="../static/images/consultation/ms.png" mode=""></image>
						<text>描述症状</text>
					</view>
					<up-icon style="margin: 0 10rpx;" name="arrow-right" color="#5D5E5E" size="18"></up-icon>
					<view class="titleInfo-box-lc-item flex align-center">
						<image src="../static/images/consultation/pp.png" mode=""></image>
						<text>匹配医生</text>
					</view>
					<up-icon style="margin: 0 10rpx;" name="arrow-right" color="#5D5E5E" size="18"></up-icon>
					<view class="titleInfo-box-lc-item flex align-center">
						<image src="../static/images/consultation/xs.png" mode=""></image>
						<text>线上就诊</text>
					</view>
				</view>
			</view>
		</view>
		<view class="msgList flex align-center justify-center" :style="{height:msgListHeight+'px'}">
			<view class="msgList-box">
				<scroll-view scroll-y="true" :scroll-top="scrollTop" class="msgList-box" @scroll="scroll">
					<view class="msgList-box-item" v-for="(item,index) in msgList" :key="index">
						<!-- 对方的消息 -->
						<view class="msgList-box-items flex" v-if="item.type == 1">
							<image class="msgList-box-items-avatar" :src="item.avatar" mode="aspectFill"></image>
							<view class="msgList-box-items-r">
								<view class="msgList-box-items-r-name">
									{{item.name}}
								</view>
								<view class="msgList-box-items-r-contont">
									{{item.content}}
									<text
										@click="goNav('/package/consultation/consultationList?departmentId='+departmentId+'&departmentName='+departmentName)"
										v-if="msgList.length==5" style="color: #01C3C5;">点击查看</text>
								</view>
								<view v-if="item.tips" class="msgList-box-items-r-tips">
									{{item.tips}}
								</view>
							</view>
						</view>
						<!-- 自己发的消息 -->
						<view class="msgList-box-items flex justify-end" v-else>
							<view class="msgList-box-items-r" style="margin: 0 20rpx 0 0;">
								<view class="msgList-box-items-r-contont"
									style="border-radius: 12rpx 0rpx 12rpx 12rpx;background-color: #01C3C5;color: #ffffff;">
									{{item.content}}
								</view>
							</view>
							<image class="msgList-box-items-avatar" :src="item.avatar" mode="aspectFill"></image>
						</view>
					</view>
				</scroll-view>
			</view>
		</view>
		<view v-if="isShowInp" class="sendMsg flex align-center justify-center">
			<view class="sendMsg-box flex align-center justify-between">
				<!-- <image class="sendMsg-box-audio" src="../../static/image/msg/audio.png" mode=""></image> -->
				<view class="sendMsg-box-inp flex align-center">
					<up-input @confirm="sendMsg()" placeholder="请输入内容" border="none" v-model="contont"></up-input>
				</view>
				<!-- <image class="sendMsg-box-img" src="../../static/image/msg/img.png" mode=""></image> -->
				<image @click="sendMsg()" class="sendMsg-box-send" src="../../static/image/msg/send.png" mode="">
				</image>
			</view>
		</view>
		<!-- <view v-if="!isShowInp" class="sendMsg flex align-center justify-center">
			<view class="sendMsg-box flex align-center justify-between" style="background-color: #ffffff;padding: 0;">
				<view class="sendMsg-box-i" @click="goNav('/package/consultation/consultationList')">
					暂时没有
				</view>
				<view class="sendMsg-box-i sendMsg-box-ia">
					上传图片
				</view>
			</view>
		</view> -->
	</view>
</template>

<script setup>
	import {
		ref,
		reactive,
		nextTick,
		getCurrentInstance
	} from 'vue';
	import {
		onLoad
	} from '@dcloudio/uni-app';
	const {
		proxy
	} = getCurrentInstance();
	//中间聊天列表高度
	const msgListHeight = ref(0);
	//聊天列表
	const msgList = reactive([]);
	//发送的消息
	const contont = ref('');
	const scrollTop = ref(0);
	const old = reactive({
		scrollTop: 0
	});
	//显示输入框还是选择按钮 true:显示输入框 false:显示选择按钮
	const isShowInp = ref(true);
	//预计接诊时间
	const getTimeMin = ref(0);
	//服务人数
	const serverUserNum = ref(0);
	//匹配的科室id
	const departmentId = ref('');
	//匹配的科室名称
	const departmentName = ref('');
	onLoad(option => {
		if (uni.getStorageSync('getTimeMin')) {
			getTimeMin.value = Number(uni.getStorageSync('getTimeMin'))
		}
		if (uni.getStorageSync('serverUserNum')) {
			serverUserNum.value = uni.getStorageSync('serverUserNum')
		}
		getMsgListHeight()
		msgListPage(1);
	});
	//获取机器人聊天列表
	const msgListPage = (page) => {
		let data = {
			page: page,
			limit: 1
		}
		proxy.$http.postJson('/app/diagnose/question/page', data).then(res => {
			if (res.code == 0) {
				let msgItem = {
					type: 1,
					name: '医生助手',
					avatar: '../static/images/consultation/yszs.png',
					content: res.data.records[0].question,
					tips: res.data.records[0].sample,
				};
				msgList.push(msgItem);
				goBottom();
			}
		})
	};
	//获取聊天列表高度
	function getMsgListHeight() {
		const screenHeight = uni.getSystemInfoSync().screenHeight
		let pxUpx = uni.upx2px(485)
		// #ifdef H5
		msgListHeight.value = screenHeight - pxUpx;
		// #endif
		// #ifndef H5
		msgListHeight.value = screenHeight - pxUpx - 44;
		// #endif
		goBottom()
	};

	function scroll(e) {
		old.scrollTop = e.detail.scrollTop
	};
	//滚动到最底部
	function goBottom() {
		scrollTop.value = old.scrollTop
		nextTick(function() {
			scrollTop.value = 999999
			// console.log(scrollTop.value)
		});
	};

	function sendMsg() {
		if (!contont.value) {
			uni.showToast({
				title: '请输入内容',
				icon: 'none'
			})
			return
		}
		let msgData = {
			type: 2,
			name: '',
			avatar: uni.getStorageSync('avatar') ? uni.getStorageSync('avatar') : '/static/logo.png',
			content: contont.value,
		}
		msgList.push(msgData)
		contont.value = ''
		const count = msgList.filter(item => item.type === 1).length;
		console.log(count)
		if (msgList.length == 4) {
			//症状说完了把输入框隐藏
			isShowInp.value = false
			// 先提交表单再显示查看按钮
			let data = {
				userId: uni.getStorageSync('userId'),
				symptom: msgList[1].content, //症状
				patientInfo: msgList[3].content //患者信息
			}

			proxy.$http.postJson('/app/diagnose/record/save', data).then(res => {
				if (res.code == 0) {
					//匹配到科室了
					if (res.data.departmentId) {
						departmentId.value = res.data.departmentId;
						departmentName.value = res.data.departmentName;
						let msgItem = {
							type: 1,
							name: '医生助手',
							avatar: '../static/images/consultation/yszs.png',
							content: '根据您的描述，已为您匹配最合适的医生',
							tips: '',
						};
						msgList.push(msgItem);
						goBottom();
					} else { //没有匹配到科室，则重置状态
						uni.showToast({
							title: '没有匹配到科室，请重新输入症状',
							icon: 'none'
						})
						//重置聊天状态
						msgList.length = 0
						msgListPage(1);
						//显示发送消息
						isShowInp.value = true
					}

				}
			})
		}
		goBottom();
		if (count == 1) { //机器人只发了一条消息
			msgListPage(2);
		}
	};

	function goNav(url) {
		uni.navigateTo({
			url: url
		})
	};
</script>

<style lang="scss">
	.topBg {
		width: 100%;
		height: 250rpx;
		background-color: #01C3C5;
	}

	.titleInfo {
		width: 100%;
		height: 262rpx;
		position: relative;
		margin-top: -205rpx;

		.titleInfo-box {
			width: calc(686rpx - 60rpx);
			height: 100%;
			background: linear-gradient(to bottom, rgba(255, 255, 255, 0.8) 0%, #ffffff 30%);
			border-radius: 18rpx;
			padding: 0 30rpx;
			display: flex;
			align-items: start;
			justify-content: center;
			flex-direction: column;
		}

		.titleInfo-box-title {
			color: #333333;
			font-size: 40rpx;
			font-weight: 800;
		}

		.titleInfo-box-titles {
			color: #01C3C5;
			font-size: 26rpx;
			margin-top: 10rpx;
		}

		.titleInfo-box-lc {
			background-color: #F4FFFF;
			box-shadow: 0rpx 2rpx 6rpx 0rpx rgba(126, 126, 126, 0.08);
			margin-top: 30rpx;
			padding: 10rpx 0rpx;

			.titleInfo-box-lc-item {
				image {
					width: 42rpx;
					height: 42rpx;
					margin-right: 10rpx;
				}

				text {
					color: #333333;
					font-size: 28rpx;
					font-weight: bold;
				}
			}
		}
	}

	.msgList {
		margin-top: 40rpx;

		.msgList-box {
			width: 686rpx;
			height: 100%;
		}

		.msgList-box-item {
			width: 100%;
		}

		.msgList-box-items {
			margin-bottom: 40rpx;

			.msgList-box-items-avatar {
				width: 80rpx;
				height: 80rpx;
				border-radius: 50%;
			}

			.msgList-box-items-r {
				margin-left: 18rpx;
				max-width: calc(686rpx - 88rpx);

				.msgList-box-items-r-name {
					color: #666666;
					font-size: 26rpx;
					font-weight: 500;
				}

				.msgList-box-items-r-contont {
					background-color: #ffffff;
					padding: 30rpx;
					border-radius: 0rpx 12rpx 12rpx 12rpx;
					margin-top: 10rpx;
					word-break: break-all;
				}

				.msgList-box-items-r-tips {
					color: #999999;
					font-size: 28rpx;
					padding: 30rpx;
					background-color: #FFFFFF;
					border-radius: 12rpx;
					margin-top: 20rpx;
				}
			}
		}
	}


	.sendMsg {
		width: 100%;
		height: 100rpx;
		background-color: #ffffff;
		position: fixed;
		left: 0;
		bottom: 0;

		.sendMsg-box {
			width: 686rpx;
			height: 78rpx;
			background-color: #F5F5F5;
			border-radius: 40rpx;
			padding: 0 20rpx;

			.sendMsg-box-audio {
				width: 48rpx;
				height: 48rpx;
				border-radius: 50%;
			}

			.sendMsg-box-inp {
				width: calc(100% - 88rpx);
				height: 48rpx;
			}

			.sendMsg-box-img {
				width: 48rpx;
				height: 48rpx;
			}

			.sendMsg-box-send {
				width: 75rpx;
				height: 75rpx;
				border-radius: 50%;
			}
		}

		.sendMsg-box-i {
			width: 323rpx;
			height: 70rpx;
			border-radius: 40rpx;
			border: 1px solid #27C7C9;
			color: #01C3C5;
			font-size: 28rpx;
			display: flex;
			align-items: center;
			justify-content: center;
		}

		.sendMsg-box-ia {
			background-color: #27C7C9;
			color: #ffffff !important;
		}
	}
</style>