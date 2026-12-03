<template>
	<view>
		<view class="order flex align-center justify-center">
			<view class="order-box">
				<view class="order-box-info flex align-center">
					<image :src="info.realAvatar?info.realAvatar:'../../../static/logo.png'" mode=""></image>
					<view class="order-box-infos">
						<view class="order-box-infos-name flex align-center justify-between">
							<view>
								<text>{{info.doctorName}}</text>
								<text v-if="info.indentType == 1">图文咨询</text>
								<text v-if="info.indentType == 2">电话咨询</text>
								<text v-if="info.indentType == 3">语音咨询</text>
								<text v-if="info.indentType == 4">视频咨询</text>
							</view>
							<view class="order-box-infos-name-status" v-if="info.indentStatus===0" style="color: red;">
								待支付
							</view>
							<view class="order-box-infos-name-status" v-if="info.indentStatus===1">
								待接诊
							</view>
							<view class="order-box-infos-name-status" v-if="info.indentStatus===2">
								问诊中
							</view>
							<view class="order-box-infos-name-status" v-if="info.indentStatus===3">
								已完成
							</view>
							<view class="order-box-infos-name-status" v-if="info.indentStatus===4"
								style="color: #999999;">
								已取消
							</view>
						</view>
						<view class="order-box-infos-yy flex align-center">
							<text v-if="info.hospitalName">{{info.hospitalName}}</text>
							<up-line v-if="info.hospitalName" direction="col" margin="0 10rpx" color="#DFE6E1"
								length="22rpx"></up-line>
							<text>{{info.departmentName?info.departmentName:''}}</text>
						</view>
					</view>
				</view>
				<view class="order-box-item flex align-start justify-between">
					<view class="order-box-item-l">
						病情描述：
					</view>
					<view class="order-box-item-r">
						{{info.describeRemark}}
					</view>
				</view>
				<view v-if="info.suffererInfo" class="order-box-item flex align-start justify-between">
					<view class="order-box-item-l">
						患者信息：
					</view>
					<view class="order-box-item-r">
						{{info.suffererInfo.name}} {{info.suffererInfo.age}}岁 {{info.suffererInfo.sex==1?'男':'女'}}
					</view>
				</view>
				<view class="order-box-item flex align-start justify-between">
					<view class="order-box-item-l">
						订单费用：
					</view>
					<view class="order-box-item-r" style="color: #FF0000;">
						<text style="font-size: 22rpx;">¥</text>
						<text style="font-size: 28rpx;">{{info.indentMoney}}</text>
					</view>
				</view>
				<view v-if="info.indentType == 2 && info.hopeDateTime"
					class="order-box-item flex align-start justify-between">
					<view class="order-box-item-l">
						预约时间：
					</view>
					<view class="order-box-item-r">
						{{info.hopeDateTime}}
					</view>
				</view>
				<view class="order-box-item flex align-start justify-between">
					<view class="order-box-item-l">
						下单时间：
					</view>
					<view class="order-box-item-r">
						{{info.createTime}}
					</view>
				</view>
				<view class="order-box-btn flex align-center justify-end">
					<view @click="clickitem(1,info)" class="order-box-btn-i"
						v-if="info.indentStatus===0 || info.indentStatus===1">
						取消订单
					</view>
					<view @click="clickitem(2,info)" class="order-box-btn-i order-box-btn-is"
						v-if="info.indentStatus===0">
						立即支付
					</view>
					<!-- <view @click="clickitem(3,info)" v-if="info.indentStatus===2" class="order-box-btn-i">
						结束问诊
					</view> -->
					<view @click="clickitem(4,info)" v-if="info.indentStatus===2 && info.indentType == 1"
						class="order-box-btn-i order-box-btn-is">
						继续问诊
					</view>
					<view @click="clickitem(5,info)" v-if="info.prescriptionFlag == true"
						class="order-box-btn-i order-box-btn-is">
						查看处方
					</view>
				</view>
			</view>
		</view>
	</view>
</template>

<script setup>
	import {
		defineEmits
	} from 'vue';
	defineProps({
		info: {
			type: Object,
			default: () => ({})
		}
	});
	// 定义自定义事件
	const emits = defineEmits(['handleClick'])
	/**
	 * @description 点击订单
	 * @params type 1取消订单 2立即支付 3结束问诊 4继续问诊 5查看处方
	 */
	const clickitem = (type, item) => {
		emits('handleClick', type, item);
	};
</script>

<style lang="scss">
	.order {
		width: 100%;
		height: auto;
		margin-top: 20rpx;

		.order-box {
			width: calc(686rpx - 60rpx);
			height: 100%;
			background-color: #ffffff;
			border-radius: 24rpx;
			padding: 30rpx;
		}

		.order-box-info {
			image {
				width: 88rpx;
				height: 88rpx;
				border-radius: 50%;
				margin-right: 10rpx;
			}
		}

		.order-box-infos-name {
			width: calc(686rpx - 88rpx - 10rpx - 60rpx);

			text:nth-of-type(1) {
				color: #333333;
				font-size: 32rpx;
				font-weight: bold;
			}

			text:nth-of-type(2) {
				color: #01C3C5;
				font-size: 28rpx;
				margin-left: 20rpx;
			}

			.order-box-infos-name-status {
				color: #01C3C5;
				font-size: 28rpx;
			}
		}

		.order-box-infos-yy {
			margin-top: 10rpx;

			text {
				color: #333333;
				font-size: 26rpx;
			}
		}

		.order-box-item {
			font-size: 28rpx;
			margin-top: 38rpx;

			.order-box-item-l {
				width: 180rpx;
				color: #1A1A1A;

			}

			.order-box-item-r {
				width: calc(100% - 140rpx);
				color: #666666;
			}
		}

		.order-box-btn {
			margin-top: 60rpx;

			.order-box-btn-i {
				width: 150rpx;
				height: 58rpx;
				border: 1px solid #999999;
				border-radius: 30rpx;
				color: #333333;
				font-size: 26rpx;
				margin-left: 24rpx;
				display: flex;
				align-items: center;
				justify-content: center;
			}

			.order-box-btn-is {
				background-color: #01C3C5;
				border-color: #01C3C5 !important;
				color: #ffffff !important;
			}
		}
	}
</style>