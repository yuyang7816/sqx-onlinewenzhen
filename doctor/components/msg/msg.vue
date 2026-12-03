<template>
	<view class="msgItem flex align-center justify-center">
		<view class="msgItem-box flex justify-between">
			<image :src="msgInfo.userInfo && msgInfo.userInfo.avatar?msgInfo.userInfo.avatar:'../../static/logo.png'"
				mode="aspectFill"></image>
			<view class="msgItem-box-info">
				<view class="msgItem-box-info-title flex align-center justify-between">
					<view v-if="msgInfo.suffererInfo" class="msgItem-box-info-title-l flex align-center">
						<text>{{msgInfo.suffererInfo.name}} {{msgInfo.suffererInfo.sex == 1?'男':'女'}}
							{{msgInfo.suffererInfo.age}}岁</text>
					</view>
					<view v-if="!msgInfo.evaluate" class="msgItem-box-info-title-s">
						待评价
					</view>
					<block v-else>
						<text v-if="msgInfo.evaluate.satisfactionFlag == 4">
							满意
						</text>
						<text v-if="msgInfo.evaluate.satisfactionFlag == 1 || msgInfo.evaluate.satisfactionFlag == 2"
							style="color: #FF0000;">
							不满意
						</text>
						<text v-if="msgInfo.evaluate.satisfactionFlag == 5">
							很满意
						</text>
					</block>
				</view>
				<view class="msgItem-box-info-time flex align-center">
					{{msgInfo.createTime}}
					<up-line direction="col" margin="0 10rpx" color="#DFE6E1" length="22rpx"></up-line>
					{{msgInfo.indentType == 1?'图文咨询':(msgInfo.indentType==2?'电话咨询':(msgInfo.indentType==3?'语音咨询':'视频咨询'))}}
				</view>
				<view class="msgItem-box-info-txt" v-if="msgInfo.describeRemark">
					{{msgInfo.describeRemark}}
				</view>
			</view>
		</view>
	</view>
</template>

<script setup>
	defineProps({
		msgInfo: {
			type: Object,
			default: () => {}
		}
	})
</script>

<style lang="scss">
	.msgItem {
		width: 100%;
		height: auto;

		.msgItem-box {
			width: calc(686rpx - 60rpx);
			height: 100%;
			background-color: #ffffff;
			border-radius: 18rpx;
			margin-top: 20rpx;
			padding: 30rpx;

			image {
				width: 88rpx;
				height: 88rpx;
				border-radius: 50%;
				margin-right: 10rpx;
			}

			.msgItem-box-info {
				width: calc(100% - 100rpx);

			}

			.msgItem-box-info-title {
				text {
					color: #11C5C7;
					font-size: 26rpx;

				}

				.msgItem-box-info-title-s {
					color: #1C90DD;
					font-size: 24rpx;
				}

				.msgItem-box-info-title-l {
					font-size: 28rpx;

					text:nth-of-type(1) {
						color: #333333;
						font-weight: bold;
						font-size: 32rpx;
					}

					text:nth-of-type(2) {
						color: #01C3C5;
						margin-left: 20rpx;
					}
				}
			}

			.msgItem-box-info-time {
				color: #999999;
				font-size: 24rpx;
			}

			.msgItem-box-info-txt {
				color: #333333;
				font-size: 26rpx;
				overflow: hidden;
				white-space: nowrap;
				text-overflow: ellipsis;
				-o-text-overflow: ellipsis;

			}
		}
	}
</style>