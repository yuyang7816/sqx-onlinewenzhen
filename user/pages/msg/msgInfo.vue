<template>
	<view>
		<!-- 顶部医生卡片信息 -->
		<view class="infoCard flex align-center justify-center">
			<view class="infoCard-box flex align-center justify-between">
				<view @click="goNavInfo()" class="infoCard-box-info flex align-center">
					<view class="infoCard-box-info-avatar">
						<view class="infoCard-box-info-avatars flex align-center justify-center">
							<image :src="orderInfoObj.realAvatar?orderInfoObj.realAvatar:'/static/logo.png'"
								mode="aspectFill"></image>
						</view>
						<view class="infoCard-box-info-avatart flex align-center">
							<view></view>
							{{orderInfoObj.shopState==1?'在线':'离线'}}
						</view>
					</view>
					<view class="infoCard-box-info-info">
						<view class="infoCard-box-info-info-title flex align-center">
							<text>
								{{orderInfoObj.doctorName?orderInfoObj.doctorName:'匿名'}}
							</text>
							<up-line direction="col" margin="0 10rpx" color="#DFE6E1" length="22rpx"></up-line>
							<text v-if="orderInfoObj.doctorTitle">
								{{orderInfoObj.doctorTitle}}
							</text>
							<up-line direction="col" margin="0 10rpx" color="#DFE6E1" length="22rpx"></up-line>
							<text>
								{{orderInfoObj.departmentName?orderInfoObj.departmentName:''}}
							</text>
						</view>
						<view class="infoCard-box-info-info-yy flex align-center">
							<view class="infoCard-box-info-info-yydj">
								{{orderInfoObj.hospitalLevel}}
							</view>
							<text v-if="orderInfoObj.hospitalName">{{orderInfoObj.hospitalName}}</text>
						</view>
						<view class="infoCard-box-info-info-num flex align-center">
							<image src="/static/image/index/rateIcon.png" mode=""></image>
							{{orderInfoObj.finalScore?orderInfoObj.finalScore:'5.0'}}分
							<up-line direction="col" margin="0 10rpx" color="#DFE6E1" length="22rpx"></up-line>
							<image src="/static/image/index/numIcon.png" mode=""></image>
							{{orderInfoObj.serviceCount?orderInfoObj.serviceCount:0}}人
						</view>
					</view>
				</view>
				<view @click.stop.prevent="setFollow()" class="infoCard-box-status flex align-center justify-center">
					<image src="/static/image/msg/guanzhu.png" mode=""></image>
					{{orderInfoObj.follow?'已关注':'关注'}}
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
							<image :src="item.avatar" mode="aspectFill"></image>
							<!-- 文字消息 -->
							<view class="msgList-box-item-msg-cont" v-if="item.messageType === 1">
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
							<image style="margin: 0;margin-left: 20rpx;" :src="item.avatar" mode="aspectFill">
							</image>
						</view>
					</view>
					<view class="msgList-box-btn flex align-center justify-center">
						<!-- @click="isEndServer = !isEndServer" -->
						<view @click="endServer()" v-if="isEndServer == false"
							class="msgList-box-btns flex align-center justify-center">
							结束服务
						</view>
						<view @click="isEvaluate = true" v-if="isEndServer == true && getEvaluateObj"
							class="msgList-box-btns flex align-center justify-center">
							评价服务
						</view>
					</view>
					<!-- 处方显示组件 -->
					<prescriptionComp @goPayInfo="goPayInfo" :prescription="prescription" v-if="!getPrescription" />
					<view v-if="isEndServer == true && getEvaluateObj == false" class="msgList-box-pj">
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
					<up-input @confirm="sendMsg()" placeholder="请向医生描述:我的症状+多久了" border="none"
						v-model="contont"></up-input>
				</view>
				<image @click="sendImg()" src="/static/image/msg/img.png" mode=""></image>
				<image @click="sendMsg()" src="/static/image/msg/send.png" mode=""></image>
			</view>
		</view>
		<view v-else class="sendMsg flex align-center justify-center">
			<view class="sendMsg-box" style="height: auto;background-color: #ffffff;">
				<view class="sendMsg-box-title">
					会话已结束
				</view>
				<view class="sendMsg-box-btn flex align-center justify-between">
					<view @click="deleteChatMsg()" class="sendMsg-box-btn-i flex align-center justify-center">
						删除记录
					</view>
					<view @click="goNavInfo()"
						class="sendMsg-box-btn-i sendMsg-box-btn-is flex align-center justify-center">
						再次咨询
					</view>
				</view>
			</view>
		</view>
		<evaluate :indentNumber="indentNumber" @close="close" v-if="isEvaluate" :show="isEvaluate" />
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
	} from '@dcloudio/uni-app'
	import evaluate from '@/components/evaluate/evaluate.vue';
	import prescriptionComp from '@/components/prescription/prescription.vue';
	const RECONNECT_INTERVAL = 3000; // 延迟3秒后进行重连
	const HEARTBEAT_INTERVAL = 2000; // 每20秒发送一次心跳消息
	const {
		proxy
	} = getCurrentInstance();
	//是否显示评价组件
	const isEvaluate = ref(false)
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
	//消息列表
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
	//订单号
	const indentNumber = ref('');
	//处方对象
	const prescription = reactive({});
	//判断处方是否为空
	const getPrescription = computed(() => {
		return Object.keys(prescription).length === 0;
	});
	onLoad(option => {
		userId.value = uni.getStorageSync('userId');
		getMsgListHeight()
		if (option.indentId) {
			indentId.value = option.indentId
			getOrderInfo();
			getChatStatus();
			getMsgHistoryList();
		}
	});
	onUnload(() => {
		console.log('关闭了')
		//页面隐藏的时候关闭scoket，关闭心跳
		closeScoket();
	});
	//使用计算属性判断评价是否为空
	const getEvaluateObj = computed(() => {
		return Object.keys(evaluateObj).length === 0;
	});
	onShow(() => {
		getInfoByIndentId();
	});
	// const goPayInfo = (data) => {
	// 	if (data.prescriptionMedicineList.length > 0) {
	// 		uni.navigateTo({
	// 			url: '/my/pages/zysc/index/search?keyword=' + data.prescriptionMedicineList[0].name
	// 		})
	// 	} else {
	// 		uni.showToast({
	// 			title: '暂无药品',
	// 			icon: 'none'
	// 		})
	// 	}

	// };
	const goPayInfo = (info) => {
		let idList = []
		info.prescriptionMedicineList.map(item => {
			// idList.push(item.goodsId)
			let data = {}
			Object.assign(data, item.goodsInfo);
			idList.push(data)
		})
		let infos = {
			riderUserId: info.riderUserId,
			idList: idList
		}
		uni.navigateTo({
			url: '/my/payOrder/payOrder?infos=' + JSON.stringify(infos)
		})
		// console.log(infos)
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
	//页面隐藏的时候关闭scoket，关闭心跳
	const closeScoket = () => {
		if (socketTimer.value) {
			uni.closeSocket()
		}
		isOpen.value = false
		clearInterval(socketTimer.value)
		socketTimer.value = null
	};
	//关注/取消关注
	const setFollow = () => {
		let data = {
			byUserId: orderInfoObj.riderUserId
		}
		proxy.$http.postT('/app/follow/saveFollow', data).then(res => {
			if (res.code == 0) {
				uni.showToast({
					title: orderInfoObj.follow ? '已取消' : '已关注',
					icon: 'none'
				})
				getOrderInfo();
			}
		})
	};
	//去医生详情页
	const goNavInfo = () => {
		uni.redirectTo({
			url: '/package/doctor/doctor?name=' + orderInfoObj.doctorName + '&riderUserId=' + orderInfoObj
				.riderUserId
		})
	};
	//删除咨询记录
	const deleteChatMsg = () => {
		uni.showModal({
			title: '提示',
			content: '确认删除咨询记录吗？',
			confirmColor: '#01C3C5',
			complete(ret) {
				if (ret.confirm) {
					let data = {
						chatConversationId: indentId.value
					}
					proxy.$http.getT('/app/chat/delete', data).then(res => {
						if (res.code == 0) {
							uni.showToast({
								title: '已删除',
								icon: 'none'
							})
							uni.navigateBack();
						} else {
							uni.showToast({
								title: res.msg,
								icon: 'none'
							})
						}
					})
				}
			}
		})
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
					connect();
				} else { //已结束
					isEndServer.value = true
					//关闭scoket
					closeScoket();
				}
			}
		})
	};
	//结束服务
	const endServer = () => {
		uni.showModal({
			title: '提示',
			content: '结束服务后将无法继续咨询，确认结束服务吗？',
			confirmColor: '#01C3C5',
			complete(ret) {
				if (ret.confirm) {
					let data = {
						indentId: indentId.value
					}
					proxy.$http.postT('/app/indent/finishIndent', data).then(res => {
						if (res.code == 0) {
							uni.showToast({
								title: '已结束',
								icon: 'none'
							})
							getChatStatus();
						} else {
							uni.showToast({
								title: res.msg,
								icon: 'none'
							})
						}
					})
				}
			}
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
	//预览图片
	const prewImgs = (img) => {
		uni.previewImage({
			urls: [img],
			current: 0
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
	//获取订单详情
	const getOrderInfo = () => {
		let data = {
			indentId: indentId.value
		}
		proxy.$http.getT('/app/indent/getIndentInfo', data).then(res => {
			uni.stopPullDownRefresh()
			if (res.code == 0) {
				indentNumber.value = res.data.indentNumber;
				Object.assign(orderInfoObj, res.data);
				if (res.data.evaluate) {
					Object.assign(evaluateObj, res.data.evaluate);
				}
			}
		})
	};
	//关闭评价弹窗
	const close = (res) => {
		isEvaluate.value = res
		//获取一下评论详情
		getOrderInfo();
	};
	//发送消息
	function sendMsg() {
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

	function scroll(e) {
		old.scrollTop = e.detail.scrollTop
	};
	//滚动到最底部
	function goBottom() {
		scrollTop.value = old.scrollTop
		nextTick(function() {
			scrollTop.value = 999999
			console.log(scrollTop.value)
		});
	};
	//获取聊天列表高度
	function getMsgListHeight() {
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
			.infoCard-box-info-avatar {
				position: relative;
			}

			.infoCard-box-info-avatars {
				width: 142rpx;
				height: 142rpx;
				border-radius: 50%;
				border: 1px solid #01C3C5;

				image {
					width: 138rpx;
					height: 138rpx;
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

			.infoCard-box-info-info-title {
				color: #333333;
				font-size: 28rpx;

				text:nth-of-type(1) {
					color: #333333;
					font-size: 32rpx;
					font-weight: bold;
				}
			}

			.infoCard-box-info-info-yy {
				margin-top: 10rpx;

				.infoCard-box-info-info-yydj {
					background-color: #01C3C5;
					color: #ffffff;
					font-size: 26rpx;
					border-radius: 8rpx;
					padding: 2rpx 10rpx;
				}

				text {
					color: #333333;
					font-size: 28rpx;
					margin-left: 14rpx;
				}
			}

			.infoCard-box-info-info-num {
				color: #333333;
				font-size: 26rpx;
				margin-top: 10rpx;

				image {
					width: 30rpx;
					height: 30rpx;
					margin-right: 6rpx;
				}
			}
		}

		.infoCard-box-status {
			border: 1px solid #01C3C5;
			color: #01C3C5;
			border-radius: 40rpx;
			padding: 10rpx 20rpx;
			font-size: 28rpx;

			image {
				width: 34rpx;
				height: 34rpx;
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
					font-size: 30rpx;
					word-break: break-all;
				}
			}
		}

		.msgList-box-btn {
			width: 100%;
			margin-top: 50rpx;

			.msgList-box-btns {
				width: 220rpx;
				height: 80rpx;
				border-radius: 40rpx;
				border: 1px solid #CCCCCC;
				color: #333333;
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
				width: calc(100% - 60rpx);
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

			.sendMsg-box-title {
				color: #333333;
				font-size: 28rpx;
				font-weight: bold;
			}

			.sendMsg-box-btn {
				width: 100%;
				margin-top: 20rpx;
			}

			.sendMsg-box-btn-i {
				width: 300rpx;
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