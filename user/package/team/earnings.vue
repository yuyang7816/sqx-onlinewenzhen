<template>
	<view>
		<view class="box">
			<view class="flex align-center justify-between" style="padding: 50upx 50upx;">
				<view>
					<view class="margin-bottom-sm">总收益</view>
					<view style="font-size: 58upx;">{{teamMoney?teamMoney:'0'}}</view>
				</view>
				<view class="btns1" @click="goTixian">提现</view>
			</view>
		</view>
		<view class="view2"
			style="box-shadow: rgba(183, 183, 183, 0.3) 1px 1px 10px 1px;border-radius: 20upx;margin-bottom: 50upx;padding-bottom: 20rpx;">
			<view style="display: flex;flex-direction: row;padding: 20upx;">
				<view style="width: 15%;text-align: center;">编号</view>
				<view style="width: 20%;text-align: center;">头像</view>
				<view style="width: 45%;text-align: center;">昵称</view>
				<view style="width: 30%;text-align: center;">奖励</view>
			</view>
			<view style="margin-bottom: 20rpx;" class="flex justify-between align-center padding"
				v-for="(item, index) in list" :key="index">
				<view style="width: 15%;text-align: center;">
					<view style="font-size: 28upx;margin-left: 15upx;margin-top: 6upx;">{{ index + 1 }}
					</view>
				</view>
				<view style="width: 20%;" class="flex align-center justify-center">
					<image :src="item.avatar?item.avatar:'../../static/logo.png'" class="round"
						style="width: 50rpx;height: 50rpx;"></image>
				</view>
				<view style="width: 45%;display: flex;flex-direction: row;align-items: center;">
					<view style="font-size: 28upx;width: 90%;overflow: hidden;text-align: center;">
						{{ item.userName?item.userName:'匿名用户' }}
					</view>
				</view>
				<view style="width: 30%;text-align: center;display: flex;justify-content: center;align-items: center;">
					<view style="font-size: 32upx;color: #1789FD;">￥{{ item.amount ? item.amount : 0 }}</view>
				</view>
			</view>
			<empty v-if="list.length == 0" style="padding-bottom: 200rpx;" />
		</view>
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
	import empty from '@/components/empty/empty.vue';
	const {
		proxy
	} = getCurrentInstance();
	//收益列表
	const list = reactive([]);
	//分页
	const page = ref(1);
	const pages = ref(1);
	const limit = ref(20);
	//收益
	const teamMoney = ref(0);
	onLoad(option => {
		getTeamMoney();
		getList();
	});
	onPullDownRefresh(() => {
		page.value = 1;
		getList();
		getTeamMoney()
	})
	onReachBottom(() => {
		if (page.value < pages.value) {
			page.value += 1;
			getList();
		}
	});
	const goTixian = () => {
		uni.navigateTo({
			url: '/package/wallet/wallet'
		})
	};
	//获取列表
	const getList = () => {
		let data = {
			page: page.value,
			limit: limit.value,
			type: 1,
		}
		proxy.$http.getT('/app/user/selectTeamUserList', data).then(res => {
			uni.stopPullDownRefresh()
			if (res.code == 0) {
				pages.value = res.data.totalPage
				if (page.value == 1) {
					list.splice(0, list.length, ...res.data.list)
				} else {
					list.push(...res.data.list)
				}
			}
		});
	};
	//获取统计
	const getTeamMoney = () => {
		proxy.$http.getT('/app/user/selectTeamStatistics').then(res => {
			if (res.code == 0) {
				teamMoney.value = res.data.inviterAmount //我的收益
			}
		});
	};
</script>

<style lang="less">
	page {
		background-color: #FFFFFF;
	}

	.box {
		margin: 30upx;

		background: #01C3C5;
		border-radius: 24upx;
		color: #FFFFFF;
	}

	.btns1 {
		width: 100rpx;
		height: 60rpx;
		display: flex;
		align-items: center;
		justify-content: center;
		background: #ffffff;
		border-radius: 35upx;
		// padding: 16upx 45upx;
		color: #01C3C5;
	}

	.view2 {
		background-color: #FFFFFF;
		width: 93%;
		margin-left: 26upx;
		border-radius: 20upx;
		margin-top: 20upx;
		margin-bottom: 20upx;
	}
</style>