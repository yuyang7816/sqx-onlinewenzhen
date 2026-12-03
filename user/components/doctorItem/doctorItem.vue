/**
* 医生列表组件
*/
<template>
	<view class="doctorItem flex align-center justify-center" @click="goNav(doctorItem.userId,doctorItem.realName)">
		<view class="doctorItem-box">
			<view class="doctorItem-box-info flex align-center justify-between">
				<view class="doctorItem-box-info-l">
					<view class="doctorItem-box-info-l-bor flex align-center justify-center">
						<image :src="doctorItem.realAvatar?doctorItem.realAvatar:'../../static/logo.png'"
							mode="aspectFill"></image>
					</view>
					<view class="doctorItem-box-info-l-online flex align-center justify-center">
						<text></text>
						<!-- 在线 -->
						{{doctorItem.shopState==1?'在线':'离线'}}
					</view>
				</view>
				<view class="doctorItem-box-info-r">
					<view class="doctorItem-box-info-r-title flex align-center">
						<text>
							{{doctorItem.realName?doctorItem.realName:''}}
						</text>
						<up-line direction="col" margin="0 10rpx" color="#DFE6E1" length="22rpx"></up-line>
						<text>
							{{doctorItem.title?doctorItem.title:''}}
						</text>
						<up-line direction="col" margin="0 10rpx" color="#DFE6E1" length="22rpx"></up-line>
						<text>
							{{doctorItem.departmentName?doctorItem.departmentName:''}}
						</text>
					</view>
					<view class="doctorItem-box-info-r-label flex align-center">
						<view class="doctorItem-box-info-r-labels">
							{{doctorItem.hospitalLevel?doctorItem.hospitalLevel:''}}
						</view>
						<view class="doctorItem-box-info-r-labeln">
							{{doctorItem.hospitalName?doctorItem.hospitalName:''}}
						</view>
					</view>
					<view class="doctorItem-box-info-r-rates flex align-center">
						<view class="doctorItem-box-info-r-rates-r flex align-center">
							<image src="/static/image/index/rateIcon.png" mode=""></image>
							{{doctorItem.finalScore?doctorItem.finalScore:5}}分
						</view>
						<up-line direction="col" margin="0 10rpx" color="#DFE6E1" length="22rpx"></up-line>
						<view class="doctorItem-box-info-r-rates-r flex align-center">
							<image src="../../static/image/index/numIcon.png" mode=""></image>
							{{doctorItem.serviceCount?doctorItem.serviceCount:0}}人
						</view>
					</view>
				</view>
			</view>
			<view class="doctorItem-box-txt">
				{{doctorItem.selfIntroduction?doctorItem.selfIntroduction:''}}
			</view>
			<view v-if="isPrice" class="doctorItem-box-price flex align-center justify-between">
				<view class="doctorItem-box-price-num flex align-center">
					<block v-if="doctorItem.minMoney">
						<text>¥</text>{{doctorItem.minMoney}}<text>起</text>
					</block>
					<block v-else>
						面议
					</block>
					<text v-if="isShowTxt">图文</text>
					<up-line v-if="isShowTxt" direction="col" margin="0 10rpx" color="#DFE6E1" length="22rpx"></up-line>
					<text v-if="isShowTxt">电话</text>
				</view>
				<view class="doctorItem-box-price-btn">
					立即咨询
				</view>
			</view>
		</view>
	</view>
</template>

<script setup>
	// 接收一下父组件的传值
	defineProps({
		doctorItem: {
			type: Object,
			default: () => ({})
		},
		isShowTxt: {
			type: Boolean,
			default: false
		},
		//是否显示价格
		isPrice: {
			type: Boolean,
			default: true
		}
	})
	const goNav = (userId, realName) => {
		uni.navigateTo({
			url: '/package/doctor/doctor?name=' + realName + '&riderUserId=' + userId
		})
	}
</script>

<style lang="scss">
	.doctorItem {
		width: 100%;
		height: auto;
		margin-bottom: 20rpx;

		.doctorItem-box {
			width: calc(686rpx - 60rpx);
			height: 100%;
			padding: 40rpx 30rpx;
			border-radius: 24rpx;
			background-color: #ffffff;
		}

		.doctorItem-box-info {
			width: 100%;

			.doctorItem-box-info-l {
				width: 143rpx;
				position: relative;

				.doctorItem-box-info-l-bor {
					width: 143rpx;
					height: 143rpx;
					border: 1px solid #01C3C5;
					border-radius: 50%;

					image {
						width: 140rpx;
						height: 140rpx;
						border-radius: 50%;
					}
				}

				.doctorItem-box-info-l-online {
					width: 80rpx;
					background-color: #01C3C5;
					position: absolute;
					bottom: 0;
					left: 50%;
					transform: translate(-50%, 0);
					font-size: 24rpx;
					color: #ffffff;
					border-radius: 6rpx;

					text {
						width: 8rpx;
						height: 8rpx;
						border-radius: 4rpx;
						background-color: #ffffff;
						margin-right: 4rpx;
					}
				}
			}

			.doctorItem-box-info-r {
				width: calc(100% - 163rpx);

				.doctorItem-box-info-r-title {
					text {
						color: #333333;
						font-size: 28rpx;
					}

					text:nth-of-type(1) {
						font-size: 32rpx;
						font-weight: bold;
						color: #333333;
					}
				}

				.doctorItem-box-info-r-label {
					margin-top: 10rpx;

					.doctorItem-box-info-r-labels {
						background-color: #01C3C5;
						font-size: 26rpx;
						color: #ffffff;
						padding: 2rpx 10rpx;
						border-radius: 8rpx;
					}

					.doctorItem-box-info-r-labeln {
						color: #333333;
						font-size: 28rpx;
						margin-left: 14rpx;
					}
				}

				.doctorItem-box-info-r-rates {
					margin-top: 10rpx;

					.doctorItem-box-info-r-rates-r {
						color: #333333;
						font-size: 26rpx;

						image {
							width: 32rpx;
							height: 32rpx;
							margin-right: 6rpx;
						}
					}
				}
			}
		}

		.doctorItem-box-txt {
			color: #333333;
			font-size: 26rpx;
			margin-top: 30rpx;
			overflow: hidden;
			text-overflow: ellipsis;
			-webkit-line-clamp: 2;
			display: -webkit-box;
			-webkit-box-orient: vertical;

		}

		.doctorItem-box-price {
			margin-top: 20rpx;

			.doctorItem-box-price-num {
				color: #FF0000;
				font-size: 38rpx;
				font-weight: bold;

				text:nth-of-type(1) {
					font-size: 24rpx;
					font-weight: normal;
					padding-top: 10rpx;
				}

				text:nth-of-type(2) {
					font-size: 26rpx;
					font-weight: normal;
					color: #999999;
					padding-top: 6rpx;
				}

				text:nth-of-type(3) {
					font-size: 24rpx;
					font-weight: normal;
					color: #333333;
					margin-left: 24rpx;
				}

				text:nth-of-type(4) {
					font-size: 24rpx;
					font-weight: normal;
					color: #333333;
				}
			}

			.doctorItem-box-price-btn {
				background-color: #01C3C5;
				color: #ffffff;
				font-size: 28rpx;
				padding: 16rpx 40rpx;
				border-radius: 38rpx;
			}
		}
	}
</style>