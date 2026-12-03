<template>
	<view style="padding-bottom: 40rpx;">
		<!-- #ifdef H5 -->
		<up-sticky bgColor="#fff" customNavHeight="0">
		<!-- #endif -->
			<!-- #ifndef H5 -->
			<up-sticky bgColor="#fff">
			<!-- #endif -->
				<view class="tabs">
					<up-tabs :list="tabList" lineColor="#01C3C5" :inactiveStyle="inactiveStyle"
						:activeStyle="activeStyle" :current="current" @click="setTabs"></up-tabs>
				</view>
			</up-sticky>
			<view class="list flex align-center justify-center">
				<view class="list-box">
					<view class="list-box-item" v-for="(item,index) in list" :key="index">
						<view class="list-box-item-info flex align-center justify-between">
							<image :src="item.userAvatar?item.userAvatar:'../../static/logo.png'" mode="aspectFill">
							</image>
							<view class="list-box-item-info-r">
								<view class="list-box-item-info-r-t flex align-center justify-between">
									{{item.realName?item.realName:'匿名用户'}} {{item.sex==1?'男':'女'}}
									{{item.age?item.age:18}}
									<text v-if="item.indentType == 1">
										图文咨询
									</text>
									<text v-if="item.indentType == 2">
										电话咨询
									</text>
									<text v-if="item.indentType == 3">
										语音咨询
									</text>
									<text v-if="item.indentType == 4">
										视频咨询
									</text>
								</view>
								<view class="list-box-item-info-r-b">
									{{item.describeRemark}}
								</view>
								<view style="color: #999999;" v-if="item.indentType == 2 && item.hopeDateTime"
									class="list-box-item-info-r-b">
									预约时间：{{timeFormat(item.hopeDateTime, 'yyyy-mm-dd hh:MM')}}
								</view>
							</view>
						</view>
						<view v-if="item.indentStatus == 1 || item.indentStatus == 2"
							class="list-box-item-tool flex align-center justify-end">
							<view @click="previewImage(item.describeImg)"
								v-if="item.indentType != 1 && item.describeImg" class="list-box-item-tool-i">
								查看图片
							</view>
							<view @click="upHopeDataTime(item)" v-if="item.indentStatus == 1 && item.indentType == 2"
								class="list-box-item-tool-i">
								修改时间
							</view>
							<view @click="startOrder(item)" v-if="item.indentStatus == 1"
								class="list-box-item-tool-i list-box-item-tool-is">
								开始咨询
							</view>
							<view @click="endOrder(item)" v-if="item.indentStatus == 2" class="list-box-item-tool-i">
								结束问诊
							</view>
							<view @click="startMsg(item)" v-if="item.indentStatus == 2 && item.indentType == 1"
								class="list-box-item-tool-i list-box-item-tool-is">
								继续咨询
							</view>
							<view @click="openCf(item)" v-if="!item.prescriptionFlag || item.prescriptionFlag == false"
								class="list-box-item-tool-i list-box-item-tool-is">
								开具处方
							</view>
							<view @click="callPhone(item)" v-if="item.indentStatus == 2 && item.indentType == 2"
								class="list-box-item-tool-i list-box-item-tool-is">
								电话咨询
							</view>
							<view @click="openVoice(item)" v-if="item.indentStatus == 2 && item.indentType == 3"
								class="list-box-item-tool-i list-box-item-tool-is">
								语音咨询
							</view>
							<view @click="openVoice(item)" v-if="item.indentStatus == 2 && item.indentType == 4"
								class="list-box-item-tool-i list-box-item-tool-is">
								视频咨询
							</view>
						</view>
					</view>
				</view>
			</view>
			<up-loadmore :status="status" v-if="list.length > 0" />
			<empty v-if="list.length == 0" contont="暂无患者" />

			<!-- 预约时间选择 -->
			<up-datetime-picker :formatter="formatter" :minDate="minDateTime" :hasInput="false" @confirm="confirmTime"
				confirmColor="#01C3C5" :show="showTime" @cancel="closeAge" closeOnClickOverlay @close="closeAge"
				mode="datetime"></up-datetime-picker>
	</view>
</template>

<script setup>
	import {
		timeFormat
	} from '@/uni_modules/uview-plus';
	import {
		ref,
		reactive,
		getCurrentInstance
	} from 'vue';
	import {
		onLoad,
		onShow
	} from '@dcloudio/uni-app';
	import empty from '@/components/empty/empty.vue';
	const {
		proxy
	} = getCurrentInstance();
	const activeStyle = reactive({
		color: '#01C3C5',
		fontSize: '30rpx'
	});
	const inactiveStyle = reactive({
		color: '#999999',
		fontSize: '28rpx'
	})
	const current = ref(0);
	const tabList = reactive([{
			name: '全部',
			id: ''
		}, {
			name: '待接诊',
			id: 1
		},
		{
			name: '问诊中',
			id: 2
		},
		{
			name: '已结束',
			id: 3
		}
	]);
	const status = ref('loadmore');
	const page = ref(1);
	const pages = ref(1);
	const limit = ref(10);
	//订单列表
	const list = reactive([]);
	//是否显示修改时间弹窗
	const showTime = ref(false);
	//格式化日期选择
	const formatter = (type, value) => {
		if (type === 'year') {
			return `${value}年`;
		}
		if (type === 'month') {
			return `${value}月`;
		}
		if (type === 'day') {
			return `${value}日`;
		}
		if (type === 'hour') {
			return `${value}时`;
		}
		if (type === 'minute') {
			return `${value}分`;
		}
		// console.log(type, '1111')
		return value;
	};
	//最小时间选择
	const minDateTime = ref(new Date().getTime())
	//要修改的预约时间
	const hopeDateTime = ref('');
	//要修改的咨询订单
	const indentId = ref('');
	const isVideo = ref(false);
	onLoad((option) => {
		if (option.status) {
			current.value = Number(option.status)
		}
		getOrderList();
	});
	onShow(() => {
		page.value = 1;
		getOrderList();
	});
	//预览图片
	const previewImage = (item) => {
		let arr = item.split(',')
		uni.previewImage({
			urls: arr,
			indicator: 'number'
		})
	};
	//语音/视频咨询
	const openVoice = (item) => {
		if (isVideo.value) {
			return
		}
		isVideo.value = true
		let data = {
			focusedUserId: item.userId, //对方的userId
			userId: uni.getStorageSync('userId'), //我的userId
		}
		//21:语音 20:视频
		if (item.indentType == 3) { //语音
			data.messageType = 21;
		} else { //视频
			data.messageType = 20;
		}
		proxy.$http.postJson('/app/chat/insertChatConversationByChatVideo', data).then(res => {
			if (res.code == 0) {
				//isRol 1:发起人 2:收到人
				uni.navigateTo({
					url: '/my/videoVoice/videoVoice?byUserId=' + item.userId +
						'&chatContentId=' + res.data.chatContentId +
						'&isRol=1&messageType=' + data.messageType + '&chatConversationId=' + res
						.data
						.chatConversationId + '&indentId=' + item.indentId,
					success() {
						uni.setStorageSync('isDial', true)
						uni.setStorageSync('videoStatus', 1)
						isVideo.value = false
					}
				})
			} else {
				isVideo.value = false
				uni.showToast({
					title: res.msg,
					icon: 'none'
				})
			}
		})
	};
	//去开具处方
	const openCf = (item) => {
		uni.navigateTo({
			url: '/pages/msg/openPrescription?indentId=' + item.indentId
		})
	};
	//聊天咨询
	const startMsg = (item) => {
		//创建聊天室
		let data = {
			chatConversationId: item.indentId,
			userId: uni.getStorageSync('userId'),
			focusedUserId: item.userId
		}
		proxy.$http.postJson('/app/chat/insertChatConversation', data).then(res => {
			if (res.code == 0) {
				uni.navigateTo({
					url: '/pages/msg/msgInfo?indentId=' + item.indentId
				})
			}
		})

	};
	//结束问诊（结束订单）
	const endOrder = (item) => {
		uni.showModal({
			title: '提示',
			content: '确认结束问诊吗？',
			confirmColor: '#01C3C5',
			complete(ret) {
				if (ret.confirm) {
					let data = {
						indentId: item.indentId
					}
					proxy.$http.postT('/app/indent/finishIndent', data).then(res => {
						if (res.code == 0) {
							uni.showToast({
								title: '已结束',
								icon: 'none'
							})
							page.value = 1;
							getOrderList();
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
	//拨打电话
	const callPhone = (item) => {
		uni.showModal({
			title: '提示',
			content: '确认拨打患者电话吗？',
			confirmColor: '#01C3C5',
			complete(ret) {
				if (ret.confirm) {
					//通过indentId获取患者电话号码
					let data = {
						// indentId: item.indentId
						userId: item.userId
					}
					proxy.$http.getT('/app/user/selectUserByIds', data).then(res => {
						if (res.code == 0) {
							if (res.data.phone) {
								uni.makePhoneCall({
									phoneNumber: res.data.phone
								})
							} else {
								uni.showToast({
									title: '拨打失败请重试',
									icon: 'none'
								})
							}

						} else {
							uni.showToast({
								title: res.msg,
								icon: 'none'
							})
						}
					})
					// proxy.$http.getT('/app/bindingPhone/getDoctorPhone', data).then(res => {
					// 	if (res.code == 0) {
					// 		uni.makePhoneCall({
					// 			phoneNumber: res.data
					// 		})
					// 	} else {
					// 		uni.showToast({
					// 			title: res.msg,
					// 			icon: 'none'
					// 		})
					// 	}
					// })
				}
			}
		})


	};
	//开始咨询/接单
	const startOrder = (item) => {
		indentId.value = item.indentId
		uni.showModal({
			title: '提示',
			content: '确认开始咨询?',
			confirmColor: '#01C3C5',
			complete(ret) {
				if (ret.confirm) {
					let data = {
						indentId: indentId.value
					}
					proxy.$http.postT('/app/indent/startIndent', data).then(res => {
						if (res.code == 0) {
							uni.showToast({
								title: '接单成功',
								icon: 'none'
							});
							page.value = 1;
							getOrderList();
							indentId.value = '';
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
	//格式化时间
	const formatTimestamp = (timestamp) => {
		const date = new Date(timestamp);
		const year = date.getFullYear();
		const month = String(date.getMonth() + 1).padStart(2, '0');
		const day = String(date.getDate()).padStart(2, '0');
		const hours = String(date.getHours()).padStart(2, '0');
		const minutes = String(date.getMinutes()).padStart(2, '0');

		return `${year}-${month}-${day} ${hours}:${minutes}`;
	};
	//关闭弹窗
	const closeAge = () => {
		showTime.value = false;
	};
	//确认预约时间
	const confirmTime = (e) => {
		hopeDateTime.value = formatTimestamp(e.value)
		closeAge();
		updateHopeDateTime();
	};
	//打开修改时间弹窗
	const upHopeDataTime = (item) => {
		indentId.value = item.indentId;
		showTime.value = true
	};
	//调取接口修改预约时间
	const updateHopeDateTime = () => {
		uni.showModal({
			title: '提示',
			content: '确认修改预约时间',
			confirmColor: '#01C3C5',
			complete(ret) {
				if (ret.confirm) {
					let data = {
						indentId: indentId.value,
						hopeDateTime: hopeDateTime.value + ':00'
					}
					proxy.$http.getT('/app/indent/updateHopeDateTime', data).then(res => {
						if (res.code == 0) {
							uni.showToast({
								title: '已修改',
								icon: 'none'
							})
							page.value = 1;
							getOrderList();
							closeAge();
							indentId.value = '';
							hopeDateTime.value = '';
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
	//获取订单列表
	const getOrderList = () => {
		let data = {
			page: page.value,
			limit: limit.value,
			indentStatus: tabList[current.value].id,
			// userId: uni.getStorageSync('userId'),
		}
		proxy.$http.getT('/app/indent/getRiderIndentList', data).then(res => {
			uni.stopPullDownRefresh()
			if (res.code == 0) {
				pages.value = res.data.pages;
				if (page.value < pages.value) {
					status.value = 'loadmore';
				} else {
					status.value = 'nomore';
				}
				if (page.value == 1) {
					list.splice(0, list.length, ...res.data.records)
				} else {
					list.push(...res.data.records)
				}
			}
		})
	};
	const setTabs = (e) => {
		console.log(e)
		current.value = e.index;
		page.value = 1;
		getOrderList();
	};
</script>

<style lang="scss">
	.tabs {
		width: 100%;
		height: auto;
		background-color: #ffffff;
		padding: 16rpx 0;
	}

	.list {
		width: 100%;
		height: auto;

		.list-box {
			width: 686rpx;
			height: 100%;
		}

		.list-box-item {
			width: calc(686rpx - 60rpx);
			height: 100%;
			padding: 40rpx 30rpx;
			background-color: #ffffff;
			border-radius: 18rpx;
			margin-top: 20rpx;
		}

		.list-box-item-info {
			image {
				width: 120rpx;
				height: 120rpx;
				border-radius: 50%;
				margin-right: 10rpx;
			}

			.list-box-item-info-r {
				width: calc(100% - 130rpx);

				.list-box-item-info-r-t {
					color: #333333;
					font-size: 28rpx;
					font-weight: bold;

					text {
						color: #01C3C5;
						font-size: 26rpx;
						font-weight: bold;
					}
				}

				.list-box-item-info-r-b {
					color: #333333;
					font-size: 26rpx;
					margin-top: 10rpx;
					overflow: hidden;
					white-space: nowrap;
					text-overflow: ellipsis;
					-o-text-overflow: ellipsis;

				}
			}
		}

		.list-box-item-tool {
			width: 100%;
			padding-top: 30rpx;
			border-top: 1px solid #F0F0F0;
			margin-top: 30rpx;

			.list-box-item-tool-i {
				width: 180rpx;
				height: 70rpx;
				border-radius: 36rpx;
				background-color: #EBEBEB;
				color: #999999;
				font-size: 28rpx;
				display: flex;
				align-items: center;
				justify-content: center;
				margin-left: 20rpx;
			}

			.list-box-item-tool-is {
				background-color: #01C3C5 !important;
				color: #ffffff !important;
			}
		}
	}
</style>