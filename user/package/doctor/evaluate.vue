<template>
	<view>
		<view class="pingjia flex align-center justify-center" v-if="commentList.length>0">
			<view class="pingjia-box">
				<view class="pingjia-box-item" v-for="(item,index) in commentList" :key="index">
					<view class="pingjia-box-item-info flex align-center">
						<image :src="item.userAvatar?item.userAvatar:'../../static/logo.png'" mode="aspectFill"></image>
						<view class="pingjia-box-item-info-txt">
							<view class="pingjia-box-item-info-txt-name flex align-center">
								{{item.userName?item.userName:'匿名用户'}}
								<image v-if="item.userIsVip === 1" src="../static/images/doctor/vipIcon.png" mode="">
								</image>
							</view>
							<view class="pingjia-box-item-info-txt-rate">
								<up-rate :count="5" activeColor="#01C3C5" inactiveIcon="star-fill"
									inactiveColor="#E2E2E2" v-model="item.satisfactionFlag"></up-rate>
							</view>
						</view>
					</view>
					<view class="pingjia-box-item-contont">
						{{item.evaluateMessage}}
					</view>
					<view class="pingjia-box-item-time flex align-center justify-between">
						<text>问诊类型：{{item.indentType == 1?'图文咨询':(item.indentType==2?'电话咨询':(item.indentType == 3?'语音咨询':'视频咨询'))}}</text>
						<text>{{item.createTime?item.createTime:''}}</text>
					</view>
				</view>
			</view>
		</view>
		<up-loadmore v-if="commentList.length>0" :status="status" />
		<empty contont="暂无评价" v-if="commentList.length == 0" />
	</view>
</template>

<script setup>
	import {
		ref,
		reactive,
		getCurrentInstance
	} from 'vue';
	import {
		onLoad,
		onPullDownRefresh,
		onReachBottom
	} from '@dcloudio/uni-app';
	import empty from '@/components/empty/empty.vue'
	const {
		proxy
	} = getCurrentInstance();
	const riderUserId = ref(''); //医生userid
	const page = ref(1);
	const pages = ref(1);
	const limit = ref(10);
	const commentList = reactive([]);
	const status = ref('loadmore');
	onLoad((option) => {
		riderUserId.value = option.riderUserId;
		getEvaluate();
	});
	onPullDownRefresh(() => {
		page.value = 1;
		getEvaluate();
	});
	onReachBottom(() => {
		if (page.value < pages.value) {
			page.value += 1;
			status.value = 'loading'
			getEvaluate();
		}
	});
	const getEvaluate = () => {
		let data = {
			page: page.value,
			limit: limit.value,
			riderUserId: riderUserId.value
		}
		proxy.$http.getT('/app/evaluate/getDoctorEvaluateList', data).then(res => {
			uni.stopPullDownRefresh()
			if (res.code == 0) {
				pages.value = res.data.pages;
				if (page.value < pages.value) {
					status.value = 'loadmore';
				} else {
					status.value = 'nomore';
				};
				if (page.value == 1) {
					commentList.splice(0, commentList.length, ...res.data.records);
				} else {
					commentList.push(...res.data.records);
				}
			}
		})
	}
</script>

<style lang="scss">
	.pingjia {
		width: 100%;
		height: auto;
		margin-top: 20rpx;

		.pingjia-box {
			width: 686rpx;
			height: 100%;
		}

		.pingjia-box-item {
			background-color: #ffffff;
			border-radius: 24rpx;
			padding: 30rpx;
			margin-bottom: 20rpx;

			.pingjia-box-item-info {
				image {
					width: 70rpx;
					height: 70rpx;
					border-radius: 50%;
					margin-right: 14rpx;
				}
			}

			.pingjia-box-item-info-txt {
				.pingjia-box-item-info-txt-name {
					color: #333333;
					font-size: 28rpx;
					font-weight: bold;

					image {
						width: 80rpx;
						height: 30rpx;
						margin-left: 16rpx;
						border-radius: 0;
					}
				}

				.pingjia-box-item-info-txt-rate {
					margin-top: 4rpx;
					margin-left: -4rpx;
				}
			}

			.pingjia-box-item-contont {
				color: #333333;
				font-size: 28rpx;
				margin-top: 20rpx;
			}

			.pingjia-box-item-time {
				margin-top: 20rpx;

				text {
					color: #999999;
					font-size: 24rpx;
				}
			}
		}
	}
</style>