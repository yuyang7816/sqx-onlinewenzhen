<template>
	<view class="hospitalItem flex align-center justify-center">
		<view class="hospitalItem-box flex align-center justify-between">
			<view class="hospitalItem-box-l flex align-center justify-center">
				<image v-if="current == 0" src="../../static/images/hospital/one.png" mode=""></image>
				<image v-else-if="current == 1" src="../../static/images/hospital/tow.png" mode=""></image>
				<image v-else-if="current == 2" src="../../static/images/hospital/three.png" mode=""></image>
				<view v-else class="hospitalItem-box-l-t">
					{{current+1}}
				</view>
			</view>
			<view class="hospitalItem-box-r">
				<view class="hospitalItem-box-r-title">
					{{info.hospitalName}}
				</view>
				<view class="hospitalItem-box-r-label flex align-center">
					<view class="hospitalItem-box-r-label-type">
						{{info.hospitalLevel}}
					</view>
					<text v-if="info.goodProportion">
						<!-- 好评率第2 -->
						{{info.goodProportion}}
					</text>
					<text>
						医生:{{info.doctorCount?info.doctorCount:0}}位
					</text>
				</view>
				<view class="hospitalItem-box-r-ss flex align-center">
					<text>
						{{info.hospitalNature}}
					</text>
					<up-line direction="col" margin="0 10rpx" color="#DFE6E1" length="22rpx"></up-line>
					<text>
						{{info.hospitalType}}
					</text>
				</view>
			</view>
		</view>
	</view>
</template>

<script setup>
	defineProps({
		info: {
			type: Object,
			default: () => ({})
		},
		current: {
			type: Number,
			default: 0
		}
	});
</script>

<style lang="scss">
	.hospitalItem {
		width: 100%;
		height: auto;
		margin-top: 20rpx;

		.hospitalItem-box {
			width: calc(686rpx - 60rpx);
			height: 100%;
			background-color: #ffffff;
			border-radius: 24rpx;
			padding: 30rpx;
		}

		.hospitalItem-box-l {
			width: 85rpx;

			image {
				width: 64rpx;
				height: 85rpx;
			}

			.hospitalItem-box-l-t {
				color: #808080;
				font-size: 40rpx;
				font-weight: 500;
			}
		}

		.hospitalItem-box-r {
			width: calc(100% - 85rpx - 20rpx);

			.hospitalItem-box-r-title {
				color: #333333;
				font-size: 34rpx;
				font-weight: bold;
			}

			.hospitalItem-box-r-label {
				margin-top: 10rpx;

				.hospitalItem-box-r-label-type {
					background-color: #01C3C5;
					color: #ffffff;
					font-size: 26rpx;
					padding: 2rpx 10rpx;
					border-radius: 8rpx;
				}

				text {
					color: #41CBCD;
					font-size: 26rpx;
					margin-left: 24rpx;
				}
			}

			.hospitalItem-box-r-ss {
				color: #333333;
				font-size: 26rpx;
				margin-top: 10rpx;
			}
		}
	}
</style>