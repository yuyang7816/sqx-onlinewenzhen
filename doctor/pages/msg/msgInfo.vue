<template>
	<view>
		<!-- 顶部医生卡片信息 -->
		<view class="infoCard flex align-center justify-center">
			<view class="infoCard-box flex align-center justify-between">
				<view class="infoCard-box-info flex align-center">
					<view class="infoCard-box-info-avatar">
						<view class="infoCard-box-info-avatars flex align-center justify-center">
							<image
								:src="orderInfoObj.userInfo && orderInfoObj.userInfo.avatar?orderInfoObj.userInfo.avatar:'../../static/logo.png'"
								mode="aspectFill"></image>
						</view>
						<!-- <view class="infoCard-box-info-avatart flex align-center">
							<view></view>
							在线
						</view> -->
					</view>
					<view class="infoCard-box-info-info">
						<view class="infoCard-box-info-info-title flex align-center justify-between">
							<view style="flex: 1;" class="flex align-center">
								<text>
									{{orderInfoObj.realName?orderInfoObj.realName:'匿名用户'}}
								</text>
								<up-line direction="col" margin="0 10rpx" color="#DFE6E1" length="22rpx"></up-line>
								<text>
									{{orderInfoObj.sex == 1?'男':'女'}}
								</text>
								<up-line direction="col" margin="0 10rpx" color="#DFE6E1" length="22rpx"></up-line>
								<text>
									{{orderInfoObj.age?orderInfoObj.age:0}}岁
								</text>
							</view>
							<view v-if="describeImg.length>0" @click="prewsss()" class="infoCard-box-info-info-prewImg">
								查看图片
							</view>
						</view>
						<view class="infoCard-box-info-info-txt">
							病情描述：{{orderInfoObj.describeRemark?orderInfoObj.describeRemark:'暂无'}}
						</view>
					</view>
				</view>
			</view>
		</view>
		<view class="msgList flex align-center justify-center" :style="{height:msgListHeight+'px'}">
			<view class="msgList-box">
				<scroll-view scroll-y="true" class="msgList-box" :scroll-top="scrollTop" @scroll="scroll">
					<view v-if="orderInfoObj.effectiveTime" class="msgList-box-tips">
						会话持续{{orderInfoObj.effectiveTime}}小时，{{orderInfoObj.effectiveTime}}小时以后将自动关闭服务
					</view>
					<view class="msgList-box-item" v-for="(item,index) in msgList" :key="index">
						<view class="msgList-box-item-time">
							{{item.createTime}}
						</view>
						<view class="msgList-box-item-msg flex" v-if="item.userId != userId">
							<image :src="item.avatar?item.avatar:'/static/logo.png'" mode="aspectFill"></image>
							<!-- 文字消息 -->
							<view v-if="item.messageType === 1" class="msgList-box-item-msg-cont">
								{{item.content}}
							</view>
							<!-- 图片消息 -->
							<view class="msgList-box-item-msg-cont" v-if="item.messageType === 2">
								<image @click="prewImgs(item.content)" style="width: 300rpx;border-radius: 0;margin: 0;"
									:src="item.content" mode="widthFix"></image>
							</view>
						</view>
						<view class="msgList-box-item-msg flex justify-end" v-else>
							<!-- 文字消息 -->
							<view v-if="item.messageType === 1" class="msgList-box-item-msg-cont"
								style="background-color: #01C3C5;border-radius: 12rpx 0rpx 12rpx 12rpx;color: #ffffff;">
								{{item.content}}
							</view>
							<!-- 图片消息 -->
							<view v-if="item.messageType === 2" class="msgList-box-item-msg-cont"
								style="background-color: #01C3C5;border-radius: 12rpx 0rpx 12rpx 12rpx;color: #ffffff;">
								<image @click="prewImgs(item.content)" style="width: 300rpx;border-radius: 0;margin: 0;"
									:src="item.content" mode="widthFix"></image>
							</view>
							<image style="margin: 0;margin-left: 20rpx;"
								:src="item.avatar?item.avatar:'/static/logo.png'" mode="aspectFill">
							</image>
						</view>
					</view>
					<view v-if="getPrescription" class="msgList-box-kcf flex align-center justify-center">
						<view @click="goNav('/pages/msg/openPrescription?indentId='+indentId)"
							class="msgList-box-kcfs flex align-center justify-center">
							开处方
						</view>
					</view>
					<view class="msgList-box-btn flex align-center justify-center">
						<!-- <view v-if="isEndServer == false" @click="isEndServer = !isEndServer"
							class="msgList-box-btns flex align-center justify-center">
							结束服务
						</view> -->
						<view v-if="isEndServer == true" class="msgList-box-btns flex align-center justify-center">
							会话已结束
						</view>
					</view>
					<!-- 处方显示组件 -->
					<prescriptionComp :prescription="prescription" v-if="!getPrescription" />
					<view v-if="isEndServer == true" class="msgList-box-pj">
						<view class="msgList-box-pj-title">
							患者评价
						</view>
						<view class="msgList-box-pj-rate flex align-center">
							<!-- <text style="margin-right: 20rpx;">183****5433</text> -->
							<up-rate :count="5" size="16" activeColor="#01C3C5" inactiveColor="#E2E2E2"
								inactiveIcon="star-fill" v-model="evaluateObj.satisfactionFlag"></up-rate>
							<text style="margin-left: 20rpx;">
								{{evaluateObj.satisfactionFlag == 1?'非常差':(evaluateObj.satisfactionFlag == 2?'差':(evaluateObj.satisfactionFlag == 3?'一般':(evaluateObj.satisfactionFlag == 4?'满意':'非常满意')))}}
							</text>
						</view>
						<view v-if="evaluateObj.evaluateTags" class="msgList-box-pj-list flex align-center flex-wrap">
							<view class="msgList-box-pj-list-i"
								v-for="(item,index) in evaluateObj.evaluateTags.split(',')" :key="index">
								{{item}}
							</view>
						</view>
						<view class="msgList-box-pj-contong" v-if="evaluateObj.evaluateMessage">
							{{evaluateObj.evaluateMessage}}
						</view>
					</view>
				</scroll-view>
			</view>
		</view>
		<!-- 底部按钮 -->
		<view v-if="isEndServer == false" class="sendMsg flex align-center justify-center">
			<view class="sendMsg-box flex align-center justify-between">
				<image src="/static/image/msg/audio.png" mode=""></image>
				<view class="sendMsg-box-inp flex align-center">
					<up-input @confirm="sendMsg()" placeholder="请输入..." border="none" v-model="contont"></up-input>
				</view>
				<image @click="sendImg()" src="/static/image/msg/img.png" mode=""></image>
				<image @click="sendMsg()" src="/static/image/msg/send.png" mode=""></image>
			</view>
		</view>
		<!-- <view v-else class="sendMsg flex align-center justify-center">
			<view class="sendMsg-box" style="height: auto;background-color: #ffffff;">
				<view class="sendMsg-box-btn flex align-center justify-between">
					<view class="sendMsg-box-btn-i flex align-center justify-center">
						删除记录
					</view>
				</view>
			</view>
		</view> -->
	</view>
</template>

<script setup>
	import config from '../../common/config.js';
	import {
		ref,
		reactive,
		nextTick,
		getCurrentInstance,
		computed
	} from 'vue';
	import {
		onLoad,
		onUnload,
		onShow
	} from '@dcloudio/uni-app';
	import prescriptionComp from '@/components/prescription/prescription.vue'
	const RECONNECT_INTERVAL = 3000; // 延迟3秒后进行重连
	const HEARTBEAT_INTERVAL = 2000; // 每20秒发送一次心跳消息
	const {
		proxy
	} = getCurrentInstance();
	//是否结束服务
	const isEndServer = ref(false)
	//输入文字
	const contont = ref('')
	//中间聊天列表高度
	const msgListHeight = ref(0);
	const scrollTop = ref(0);
	const old = reactive({
		scrollTop: 0
	});
	//聊天列表
	const msgList = reactive([]);
	//订单id
	const indentId = ref('');
	//订单详情
	const orderInfoObj = reactive({});
	//scoket是否链接
	const isOpen = ref(false);
	//心跳定时器
	const socketTimer = ref(null);
	//我的userid
	const userId = ref('');
	//服务评价
	const evaluateObj = reactive({});
	//是否需要继续查询服务状态
	const shouldRecurse = ref(null);
	//使用计算属性判断评价是否为空
	const getEvaluateObj = computed(() => {
		return Object.keys(evaluateObj).length === 0;
	});
	//处方对象
	const prescription = reactive({});
	//判断处方是否为空
	const getPrescription = computed(() => {
		return Object.keys(prescription).length === 0;
	});
	//患者图片
	const describeImg = reactive([]);
	onUnload(() => {
		console.log('关闭了')
		closeScoket();

	});
	onLoad(option => {
		userId.value = uni.getStorageSync('userId')
		getMsgListHeight()
		if (option.indentId) {
			indentId.value = option.indentId;
			getOrderInfo();
			getMsgHistoryList()
			getChatStatus();
			shouldRecurse.value = setInterval(() => {
				getChatStatus();
			}, 3000)

		}
	});
	onShow(() => {
		getInfoByIndentId();
	});
	const prewsss = () => {
		uni.previewImage({
			urls: describeImg,
			indicator: 'number'
		})
	};
	//查询是否开具处方
	const getInfoByIndentId = () => {
		let data = {
			indentId: indentId.value
		}
		proxy.$http.getT('/app/prescription/getInfoByIndentId', data).then(res => {
			if (res.code == 0) {
				if (res.data) {
					Object.assign(prescription, res.data)
				}
			}
		})
	};
	//跳转
	const goNav = (url) => {
		uni.navigateTo({
			url: url
		})
	};
	//页面隐藏的时候关闭scoket，关闭心跳
	const closeScoket = () => {
		if (socketTimer.value) {
			uni.closeSocket()
		}
		isOpen.value = false
		clearInterval(socketTimer.value)
		socketTimer.value = null
		clearInterval(shouldRecurse.value)
		shouldRecurse.value = null
	};
	//查询服务状态
	const getChatStatus = () => {
		let data = {
			chatConversationId: indentId.value
		}
		proxy.$http.getT('/app/chat/getChatStatus', data).then(res => {
			if (res.code == 0) {
				if (res.data === 1) { //进行中
					isEndServer.value = false
					if (!isOpen.value) {
						connect();
					}
				} else { //已结束
					//关闭scoket
					closeScoket();
					isEndServer.value = true
					msgListHeight.value = msgListHeight.value + uni.upx2px(200)
				}

			}
		})
	};
	//预览图片
	const prewImgs = (img) => {
		uni.previewImage({
			urls: [img],
			current: 0
		})
	};
	//发送图片
	const sendImg = () => {
		uni.chooseImage({
			count: 1,
			success(ret) {
				console.log(ret.tempFilePaths[0])
				//上传图片
				uni.uploadFile({
					// url: 'https://zxwz.xianmxkj.com/sqx_fast/alioss/upload',
					url: config.APIHOST + '/alioss/upload',
					filePath: ret.tempFilePaths[0],
					header: {
						token: uni.getStorageSync('token')
					},
					name: 'file',
					success: uploadFileRes => {
						let url = JSON.parse(uploadFileRes.data).data;
						let data = {
							content: url,
							messageType: 2,
							chatConversationId: indentId.value,
							userId: uni.getStorageSync('userId')
						}
						data = JSON.stringify(data);
						uni.sendSocketMessage({
							data: data,
							success(res) {
								setTimeout(() => {
									getMsgHistoryList();
								}, 100);
							},
							fail(err) {
								// console.log(err);
							}
						})
					}
				});
			},
			fail() {
				uni.showToast({
					title: '发送失败请重试',
					icon: 'none'
				})
			}
		})
	};
	//获取聊天记录列表
	const getMsgHistoryList = () => {
		let data = {
			page: 1,
			limit: 9999999,
			chatConversationId: indentId.value,
			userId: uni.getStorageSync('userId')
		}
		proxy.$http.getT('/app/chat/selectChatContent', data).then(res => {
			if (res.code == 0) {
				msgList.splice(0, msgList.length, ...res.data.list.reverse());
				nextTick(() => {
					setTimeout(() => {
						goBottom();
					}, 100)
				})
			}
		})
	};
	// 发送心跳包
	const startHeartbeat = () => {
		// HeartBeat 这里是和后端约定好的值，我们发送给后端，后端再把这个值返给我们
		// 目的就是让后端知道我们一直在
		const heartbeatMsg = 'HeartBeat';
		const sendHeartbeat = () => {
			if (isOpen.value) {
				console.log('发送HeartBeat')
				uni.sendSocketMessage({
					data: heartbeatMsg,
				}).catch(error => {
					console.log('发送心跳消息失败:', error);
					//发送消息失败则进行重新链接
					connect();
				});
			}
		};
		socketTimer.value = setInterval(sendHeartbeat, HEARTBEAT_INTERVAL);
	};
	// 开始重连
	const reconnect = () => {
		if (!isOpen.value) {
			clearTimeout(socketTimer.value);
			socketTimer.value = setTimeout(() => {
				console.log('开始重连...');
				connect();
			}, RECONNECT_INTERVAL);
		}
	};
	//链接scoket
	const connect = () => {
		// 链接scoket
		uni.connectSocket({
			url: config.WSHOST1 + 'chatSocket/' + uni.getStorageSync('userId'),
			data() {
				return {
					msg: 'Hello'
				}
			},
			header: {
				'content-type': 'application/json'
			},
			method: 'GET'
		})
		//连接打开
		uni.onSocketOpen((res) => {
			isOpen.value = true;
			startHeartbeat();
		});
		//连接异常
		uni.onSocketError((err) => {
			//如果连接异常那么把状态设置为false
			isOpen.value = false;
			//并尝试进行重连
			reconnect();
		});
		//连接关闭
		uni.onSocketClose((res) => {
			isOpen.value = false;
		});
		//接收消息
		uni.onSocketMessage((res) => {
			console.log(res, 'scoket接收到的消息')
			if (res.data == 'HeartBeat') { //如果是心跳回推则不进行处理
				return
			}
			let getRes = JSON.parse(res.data)
			//每次接收到消息的时候刷新一下聊天列表
			// that.getChatList()
		})
	};
	//获取订单详情
	const getOrderInfo = () => {
		let data = {
			indentId: indentId.value
		}
		proxy.$http.getT('/app/indent/getIndentInfo', data).then(res => {
			uni.stopPullDownRefresh()
			if (res.code == 0) {
				if (res.data.describeImg) {
					describeImg.splice(0, describeImg.length, ...res.data.describeImg.split(','))
				} else {
					describeImg.splice(0, describeImg.length)
				}
				Object.assign(orderInfoObj, res.data)
				if (res.data.evaluate) {
					Object.assign(evaluateObj, res.data.evaluate);
				}
			}
		})
	};
	//发送消息
	const sendMsg = () => {
		if (!contont.value) {
			uni.showToast({
				title: '请输入内容',
				icon: 'none'
			})
			return
		}
		let data = {
			content: contont.value,
			messageType: 1,
			chatConversationId: indentId.value,
			userId: uni.getStorageSync('userId')
		}
		data = JSON.stringify(data);
		uni.sendSocketMessage({
			data: data,
			success(res) {
				setTimeout(() => {
					getMsgHistoryList();
				}, 100);
			},
			fail(err) {
				// console.log(err);
			}
		})
		contont.value = ''
	};
	//滚动监听
	const scroll = (e) => {
		console.log(e)
		old.scrollTop = e.detail.scrollTop
		console.log(old.scrollTop)
	};
	//滚动到最底部
	const goBottom = () => {
		scrollTop.value = old.scrollTop
		nextTick(function() {
			scrollTop.value = 999999
			console.log(scrollTop.value)
		});
	};
	//获取聊天列表高度
	const getMsgListHeight = () => {
		const screenHeight = uni.getSystemInfoSync().screenHeight
		let pxUpx = uni.upx2px(458)
		// #ifdef H5
		msgListHeight.value = screenHeight - pxUpx;
		// #endif
		// #ifndef H5
		msgListHeight.value = screenHeight - pxUpx - 44;
		// #endif
		goBottom()
	};
</script>

<style lang="scss">
	.infoCard {
		width: 100%;
		height: 218rpx;
		background-color: #ffffff;

		.infoCard-box {
			width: 686rpx;
			height: auto;
		}

		.infoCard-box-info {
			width: 100%;

			.infoCard-box-info-avatar {
				position: relative;
			}

			.infoCard-box-info-avatars {
				width: 142rpx;
				height: 142rpx;
				border-radius: 50%;

				image {
					width: 100%;
					height: 100%;
					border-radius: 50%;
				}
			}

			.infoCard-box-info-avatart {
				background-color: #01C3C5;
				position: absolute;
				color: #ffffff;
				font-size: 24rpx;
				bottom: -10rpx;
				left: 50%;
				transform: translate(-50%, 0);
				padding: 0 8rpx;
				border-radius: 6rpx;

				view {
					width: 8rpx;
					height: 8rpx;
					border-radius: 50%;
					background-color: #ffffff;
				}
			}
		}

		.infoCard-box-info-info {
			margin-left: 16rpx;
			width: calc(100% - 158rpx);

			.infoCard-box-info-info-title {
				color: #333333;
				font-size: 28rpx;

				text:nth-of-type(1) {
					color: #333333;
					font-size: 32rpx;
					font-weight: bold;
				}
			}

			.infoCard-box-info-info-prewImg {
				border: 1px solid #01C3C5;
				color: #01C3C5;
				font-size: 26rpx;
				padding: 4rpx 14rpx;
				border-radius: 40rpx;
			}

			.infoCard-box-info-info-txt {
				color: #333333;
				font-size: 26rpx;
				margin-top: 10rpx;
				overflow: hidden;
				text-overflow: ellipsis;
				-webkit-line-clamp: 2;
				display: -webkit-box;
				-webkit-box-orient: vertical;

			}
		}
	}

	.msgList {
		width: 100%;
		margin-top: 20rpx;

		.msgList-box {
			width: 686rpx;
			height: 100%;
		}

		.msgList-box-tips {
			width: 100%;
			color: #01C3C5;
			font-size: 26rpx;
			text-align: center;
		}

		.msgList-box-item {
			width: 100%;
			margin-top: 50rpx;

			.msgList-box-item-time {
				text-align: center;
				color: #999999;
				font-size: 24rpx;
			}

			.msgList-box-item-msg {
				margin-top: 20rpx;

				image {
					width: 88rpx;
					height: 88rpx;
					border-radius: 50%;
					margin-right: 20rpx;
				}

				.msgList-box-item-msg-cont {
					max-width: 410rpx;
					background-color: #FFFFFF;
					border-radius: 0rpx 12rpx 12rpx 12rpx;
					padding: 30rpx;
					color: #333333;
					font-size: 28rpx;
					word-break: break-all;
				}
			}
		}

		.msgList-box-kcf {
			width: 100%;
			margin-top: 40rpx;

			.msgList-box-kcfs {
				width: 236rpx;
				height: 80rpx;
				background-color: #01C3C5;
				color: #ffffff;
				border-radius: 40rpx;
			}
		}

		.msgList-box-btn {
			width: 100%;
			margin-top: 50rpx;

			.msgList-box-btns {
				color: #01C3C5;
				font-size: 28rpx;
			}
		}

		.msgList-box-pj {
			width: 100%;
			background-color: #ffffff;
			border-radius: 18rpx;
			margin-top: 50rpx;
			padding: 30rpx;

			.msgList-box-pj-title {
				color: #333333;
				font-size: 28rpx;
				font-weight: bold;
			}

			.msgList-box-pj-rate {
				margin-top: 20rpx;

				text:nth-of-type(1) {
					color: #333333;
					font-size: 28rpx;
					font-weight: 500;
				}

				text:nth-of-type(2) {
					color: #01C3C5;
					font-size: 28rpx;
					font-weight: 500;
				}
			}

			.msgList-box-pj-list {
				width: 100%;

				.msgList-box-pj-list-i {
					padding: 20rpx 30rpx;
					background-color: #F5F6F9;
					border-radius: 44rpx;
					color: #0C0C0C;
					font-size: 26rpx;
					margin-top: 30rpx;
					margin-right: 30rpx;
				}
			}

			.msgList-box-pj-contong {
				margin-top: 20rpx;
				color: #0C0C0C;
				font-size: 26rpx;
				word-break: break-all;
			}
		}
	}



	.sendMsg {
		width: 100%;
		height: 200rpx;
		position: fixed;
		bottom: 0;
		left: 0;
		background-color: #ffffff;

		.sendMsg-box {
			width: calc(686rpx - 60rpx);
			height: 116rpx;
			background-color: #F5F5F5;
			border-radius: 58rpx;
			padding: 0 30rpx;

			image {
				width: 56rpx;
				height: 56rpx;
			}

			.sendMsg-box-inp {
				width: 400rpx;
				height: 70rpx;
			}

			image:nth-of-type(3) {
				width: 70rpx;
				height: 70rpx;
			}

			.sendMsg-box-btn {
				width: 100%;
				margin-top: 20rpx;
			}

			.sendMsg-box-btn-i {
				width: 100%;
				height: 80rpx;
				border-radius: 40rpx;
				background-color: #EBEBEB;
				color: #999999;
				font-weight: bold;
				font-size: 28rpx;
			}

			.sendMsg-box-btn-is {
				background-color: #01C3C5;
				color: #ffffff;
			}
		}
	}
</style>