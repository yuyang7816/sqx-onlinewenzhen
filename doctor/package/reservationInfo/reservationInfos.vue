<template>
	<view>
		<view class="list flex align-center justify-center">
			<view class="list-box">
				<view class="list-box-item">
					<view class="list-box-item-info flex align-center justify-between">
						<image
							:src="orderInfoObj.userInfo && orderInfoObj.userInfo.avatar?orderInfoObj.userInfo.avatar:'../../static/logo.png'"
							mode="aspectFill"></image>
						<view class="list-box-item-info-r">
							<view class="list-box-item-info-r-t flex align-center justify-between">
								<view class="list-box-item-info-r-ts flex align-center">
									<text>
										{{orderInfoObj.realName?orderInfoObj.realName:'匿名用户'}}
									</text>
									<up-line direction="col" margin="0 10rpx" color="#DFE6E1" length="22rpx"></up-line>
									{{orderInfoObj.sex == 1?'男':'女'}}
									<up-line direction="col" margin="0 10rpx" color="#DFE6E1" length="22rpx"></up-line>
									{{orderInfoObj.age?orderInfoObj.age:0}}岁
								</view>

								<view class="list-box-item-info-r-timg">
									<text v-if="orderInfoObj.indentType == 1">
										图文咨询
									</text>
									<text v-if="orderInfoObj.indentType == 2">
										电话咨询
									</text>
									<text v-if="orderInfoObj.indentType == 3">
										语音咨询
									</text>
									<text v-if="orderInfoObj.indentType == 4">
										视频咨询
									</text>
								</view>
							</view>
							<view class="list-box-item-info-r-b">
								病情描述：{{orderInfoObj.describeRemark?orderInfoObj.describeRemark:'暂无'}}
							</view>
						</view>
					</view>
					<view class="list-box-item-time" v-if="orderInfoObj.hopeDateTime">
						预约时间：{{timeFormat(orderInfoObj.hopeDateTime, 'yyyy-mm-dd hh:MM')}}
					</view>
					<!-- <view v-if="item.type!=2" class="list-box-item-tool flex align-center justify-end">
						<view v-if="item.type == 0" class="list-box-item-tool-i">
							修改时间
						</view>
						<view v-if="item.type == 0" class="list-box-item-tool-i list-box-item-tool-is">
							开始咨询
						</view>
						<view v-if="item.type == 1" class="list-box-item-tool-i">
							结束问诊
						</view>
						<view v-if="item.type == 1" class="list-box-item-tool-i list-box-item-tool-is">
							继续咨询
						</view>
					</view> -->
				</view>
			</view>
		</view>
		<view v-if="orderInfoObj.indentStatus == 1 || orderInfoObj.indentStatus == 2"
			class="toolsBox flex align-center justify-center">
			<view class="toolsBox-box flex align-center justify-center">
				<view style="margin-right: 20rpx;" @click="upHopeDataTime()"
					v-if="orderInfoObj.indentStatus == 1 && orderInfoObj.indentType == 2"
					class="toolsBox-box-item toolsBox-box-item-hs flex align-center justify-center">
					修改时间
				</view>
				<view @click="startOrder()" v-if="orderInfoObj.indentStatus == 1"
					class="toolsBox-box-item flex align-center justify-center">
					开始咨询
				</view>
				<!-- <view @click="startOrder()" v-if="orderInfoObj.indentStatus == 1"
					class="toolsBox-box-item flex align-center justify-center">
					开始咨询
				</view> -->
			</view>
		</view>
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
		onPullDownRefresh
	} from '@dcloudio/uni-app';
	const {
		proxy
	} = getCurrentInstance();
	//订单id
	const indentId = ref('');
	//订单详情
	const orderInfoObj = reactive({});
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
	onLoad(option => {
		if (option.indentId) {
			indentId.value = option.indentId;
			getOrderInfo();
		}
	});
	onPullDownRefresh(() => {
		getOrderInfo();
	});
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
							getOrderInfo();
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
	//确认预约时间
	const confirmTime = (e) => {
		hopeDateTime.value = formatTimestamp(e.value)
		closeAge();
		updateHopeDateTime();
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
	//打开修改时间弹窗
	const upHopeDataTime = () => {
		showTime.value = true
	};
	//开始咨询/接单
	const startOrder = () => {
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
							getOrderInfo();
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
	//获取订单详情
	const getOrderInfo = () => {
		let data = {
			indentId: indentId.value
		}
		proxy.$http.getT('/app/indent/getIndentInfo', data).then(res => {
			uni.stopPullDownRefresh()
			if (res.code == 0) {
				Object.assign(orderInfoObj, res.data)
			}
		})
	};
</script>

<style lang="scss">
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

		.list-box-item-time {
			margin-top: 30rpx;
			color: #999999;
			font-size: 26rpx;
		}

		.list-box-item-info {
			image {
				width: 140rpx;
				height: 140rpx;
				border-radius: 50%;
				margin-right: 10rpx;
			}

			.list-box-item-info-r {
				width: calc(100% - 150rpx);

				.list-box-item-info-r-t {
					color: #333333;
					font-size: 28rpx;

					.list-box-item-info-r-ts {
						text {
							font-weight: bold;
						}
					}


					.list-box-item-info-r-timg {
						color: #01C3C5;
						font-size: 26rpx;
						font-weight: normal;
					}
				}

				.list-box-item-info-r-b {
					color: #666666;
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

	.toolsBox {
		width: 100%;
		height: auto;
		margin-top: 30rpx;

		.toolsBox-box {
			width: 686rpx;
			height: 100%;
		}

		.toolsBox-box-item {
			// width: 333rpx;
			flex: 1;
			height: 80rpx;
			border-radius: 44rpx;
			background-color: #01C3C5;
			color: #ffffff;
		}

		.toolsBox-box-item-hs {
			background-color: #EBEBEB !important;
			color: #999999 !important;
		}
	}
</style>