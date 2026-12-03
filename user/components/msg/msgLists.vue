<template>
	<view class="msgItem flex align-center justify-center">
		<view class="msgItem-box flex justify-between">
			<image :src="msgInfo.indent?msgInfo.indent.realAvatar:'../../static/logo.png'" mode="aspectFill">
			</image>
			<view class="msgItem-box-info">
				<view class="msgItem-box-info-title flex align-center justify-between">
					<view class="msgItem-box-info-title-l flex align-center">
						<text>{{msgInfo.indent && msgInfo.indent.doctorName?msgInfo.indent.doctorName:'匿名用户'}}</text>
						<text>
							{{msgInfo.indent.indentType == 1?'图文咨询':(msgInfo.indent.indentType==2?'电话咨询':(msgInfo.indent.indentType==3?'语音咨询':'视频咨询'))}}
						</text>
					</view>
					<view v-if="!msgInfo.evaluate" class="msgItem-box-info-title-s">
						待评价
					</view>
					<block v-else>
						<text v-if="msgInfo.evaluate.satisfactionFlag == 1" style="color: #FF0000;">
							非常差
						</text>
						<text v-if="msgInfo.evaluate.satisfactionFlag == 2" style="color: #FF0000;">
							差
						</text>
						<text v-if="msgInfo.evaluate.satisfactionFlag == 3" style="color: #FF0000;">
							3
						</text>
						<text v-if="msgInfo.evaluate.satisfactionFlag == 4">
							满意
						</text>
						<text v-if="msgInfo.evaluate.satisfactionFlag == 5">
							非常满意
						</text>
					</block>
				</view>
				<view class="msgItem-box-info-time flex align-center">
					{{timeFormat(msgInfo.indent.createTime, 'yyyy-mm-dd')}}
					<up-line direction="col" margin="0 10rpx" color="#DFE6E1" length="22rpx"></up-line>
					{{msgInfo.indent.departmentName}}
				</view>
				<block v-if="msgInfo.content">
					<view class="flex align-center justify-between">
						<view class="msgItem-box-info-txt" v-if="msgInfo.messageType === 1">
							{{msgInfo.content}}
						</view>
						<view class="msgItem-box-info-txt" v-if="msgInfo.messageType === 2">
							[图片]
						</view>
						<view class="msgItem-box-info-deg" v-if="msgInfo.contentCount && msgInfo.contentCount>0">
							<up-badge max="99" :value="msgInfo.contentCount"></up-badge>
						</view>
					</view>

				</block>
				<view class="msgItem-box-info-txt" v-else>
					暂无消息
				</view>
			</view>
		</view>
	</view>
</template>

<script setup>
	import {
		timeFormat
	} from '@/uni_modules/uview-plus';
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
					color: #22C7C9;
					font-size: 24rpx;
					border: 1px solid #22C7C9;
					border-radius: 30rpx;
					padding: 6rpx 20rpx;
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
				width: calc(100% - 70rpx);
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