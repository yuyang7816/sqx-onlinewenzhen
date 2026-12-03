<template>
	<view class="content">
		<!-- #ifdef H5 -->
		<up-sticky customNavHeight="0">
		<!-- #endif -->
			<!-- #ifndef H5 -->
			<up-sticky>
			<!-- #endif -->
				<view class="navbar">
					<view v-for="(item, index) in tabList" :key="index" class="flex-sub" @click="tabClicks(item.state)">
						<view class="nav-item" :class="{ current: tabFromIndex === item.state }">{{ item.text }}</view>
					</view>
				</view>
			</up-sticky>

			<view style="margin-top: 20upx;">
				<view v-for="(item, index) in list" :key="index" class="item" @click="goDet(item.content)">
					<view class="flex justify-between"
						style="font-size: 30upx;width: 100%;overflow: hidden;text-overflow: ellipsis;white-space:nowrap">
						<view>{{ item.title }}</view>
						<view v-if="item.isSee == 0"
							style="height: 32rpx;width: 32rpx;border-radius: 100rpx;background-color: red;color: #FFF;text-align: center;">
						</view>
					</view>
					<view style="color: #999999;font-size: 28upx;margin-top: 10upx;">{{ item.content }}</view>

					<view style="margin-top: 10upx;color: #999999;font-size: 28upx;text-align: right;">
						{{ item.createAt }}
					</view>
					<view v-if="list.length-1!=index"
						style="width: 100%;height: 1rpx;background: #f5f5f5;margin-top: 30upx;"></view>

				</view>
			</view>
			<!-- <view v-if="list.length === 0" style="background: #1c1b20;text-align: center;padding-top: 140upx;color: #FFFFFF;">暂无消息</view> -->
			<empty v-if="list.length === 0" content="暂无消息" show="false"></empty>
	</view>
</template>

<script setup>
	import empty from '@/components/empty/empty.vue';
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
	const {
		proxy
	} = getCurrentInstance();
	const tabList = reactive([{
			state: 5,
			text: '用户消息',
			totalElements: 0
		},
		{
			state: 4,
			text: '订单消息',
			totalElements: 0
		}
	]);
	const tabFromIndex = ref(5);
	const list = reactive([]);
	// 分页
	const page = ref(1);
	const pages = ref(1);
	const limit = ref(10);
	onLoad((option) => {
		getMsgList();
	});
	onPullDownRefresh(() => {
		page.value = 1;
		getMsgList();
	});
	onReachBottom(() => {
		if (page.vlaue < pages.value) {
			page.value += 1;
			getMsgList();
		}
	});
	//获取消息列表
	const getMsgList = () => {
		let data = {
			page: page.value,
			limit: limit.value,
			state: tabFromIndex.value
		}
		proxy.$http.getT('/app/message/selectMessageByUserId', data).then(res => {
			uni.stopPullDownRefresh()
			if (res.code == 0) {
				pages.value = res.data.totalPage;
				if (page.value == 1) {
					list.splice(0, list.length, ...res.data.list)
				} else {
					list.push(...res.data.list)
				}
			}
		})

	};
	//切换类型
	const tabClicks = (state) => {
		tabFromIndex.value = state;
		page.value = 1;
		getMsgList();
	};
</script>

<style lang="scss">
	.navbar {
		display: flex;
		height: 88rpx;
		padding: 0 10rpx;
		// background: #1E1F31;
		// box-shadow: 0 1px 5px rgba(0, 0, 0, 0.06);
		color: #000000;
		position: relative;
		background: #FFFFFF;

		.nav-item {

			display: flex;
			justify-content: center;
			align-items: center;
			height: 100%;
			font-size: 15px;
			// color: #FFFFFF;
			position: relative;

			&.current {
				color: #11C5C7;

				// &:after {
				// 	content: '';
				// 	position: absolute;
				// 	left: 50%;
				// 	bottom: 0;
				// 	transform: translateX(-50%);
				// 	width: 44px;
				// 	height: 0;
				// 	border-bottom: 2px solid #557EFD;
				// }
			}
		}
	}

	.item {
		background: #FFFFFF;
		padding: 16rpx;
		margin: 16rpx;
		font-size: 28rpx;
		// box-shadow: 7px 9px 34px rgba(0, 0, 0, 0.1);
		border-radius: 16upx;
	}
</style>