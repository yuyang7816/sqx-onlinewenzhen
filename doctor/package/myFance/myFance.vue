<template>
	<view>
		<view class="list flex align-center justify-center" v-for="(item,index) in list" :key="index">
			<view class="list-box flex align-center">
				<image :src="item.userEntity && item.userEntity.avatar?item.userEntity.avatar:'../../static/logo.png'"
					mode=""></image>
				<view class="list-box-info">
					<view class="list-box-info-name">
						{{item.userEntity && item.userEntity.userName?item.userEntity.userName:'匿名用户'}}
					</view>
					<view class="list-box-info-time">
						{{timeFormat(item.createTime, 'yyyy-mm-dd')}}
					</view>
				</view>
			</view>
		</view>
		<up-loadmore :status="status" v-if="list.length > 0" />
		<empty contont="暂无粉丝" v-if="list.length == 0" image="message" />
	</view>
</template>

<script setup>
	import {
		ref,
		reactive,
		getCurrentInstance
	} from 'vue';
	//空内容
	import empty from '@/components/empty/empty.vue';
	import {
		timeFormat
	} from '@/uni_modules/uview-plus';
	import {
		onLoad,
		onPullDownRefresh,
		onReachBottom
	} from '@dcloudio/uni-app';
	const {
		proxy
	} = getCurrentInstance();
	//粉丝列表
	const list = reactive([]);
	//分页
	const page = ref(1);
	const pages = ref(1);
	const limit = ref(10);
	const status = ref('loadmore');
	onLoad(option => {
		getFanceList();
	});
	onPullDownRefresh(() => {
		page.value = 1;
		getFanceList();
	});
	onReachBottom(() => {
		if (page.value < pages.value) {
			page.value += 1;
			status.value = 'loading';
			getFanceList();
		}
	});
	const getFanceList = () => {
		let data = {
			page: page.value,
			limit: limit.value
		}
		proxy.$http.getT('/app/follow/getFansList', data).then(res => {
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
</script>

<style lang="scss">
	.list {
		width: 100%;
		height: auto;
		margin-top: 20rpx;

		.list-box {
			width: calc(686rpx - 60rpx);
			height: 100%;
			background-color: #ffffff;
			border-radius: 24rpx;
			padding: 40rpx 30rpx;

			image {
				width: 88rpx;
				height: 88rpx;
				border-radius: 50%;
				margin-right: 20rpx;
			}

			.list-box-info {

				.list-box-info-name {
					color: #333333;
					font-size: 32rpx;
					font-weight: bold;
				}

				.list-box-info-time {
					color: #999999;
					font-size: 26rpx;
				}
			}
		}
	}
</style>