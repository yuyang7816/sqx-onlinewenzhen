<template>
	<view style="padding-bottom: 40rpx;">
		<!-- #ifdef H5 -->
		<up-sticky bgColor="#fff" customNavHeight="0">
		<!-- #endif -->
			<!-- #ifndef H5 -->
			<up-sticky bgColor="#fff">
			<!-- #endif -->
				<up-tabs :activeStyle="activeStyle" lineColor="#01C3C5" :list="tabs" :scrollable="false"
					@click="clickTab"></up-tabs>
			</up-sticky>
			<view class="showCoupon flex align-center justify-center">
				<view class="showCoupon-list">
					<view class="showCoupon-list-item" v-for="(item,index) in couponList" :key="index">
						<view class="showCoupon-list-item-title flex align-center justify-between">
							<view class="showCoupon-list-item-title-l" v-if="item.minMoney>0">
								满{{item.minMoney}}减{{item.money}}
							</view>
							<view class="showCoupon-list-item-title-l" v-else>
								无门槛减{{item.money}}
							</view>
							<view class="showCoupon-list-item-title-r">
								¥<text>{{item.money}}</text>
							</view>
						</view>
						<view class="showCoupon-list-item-tool flex align-center justify-between">
							<view v-if="current==0" class="showCoupon-list-item-tool-l">
								{{item.expirationTime}} 到期
							</view>
							<view v-if="current==1" class="showCoupon-list-item-tool-l">
								已使用
							</view>
							<view v-if="current==2" class="showCoupon-list-item-tool-l">
								已失效
							</view>
							<view v-if="current==0" @click="useCoupon()" class="showCoupon-list-item-tool-r">
								立即使用
							</view>
						</view>
					</view>
				</view>
			</view>
			<up-loadmore :status="status" v-if="couponList.length>0" />
			<empty contont="暂无优惠券" v-if="couponList.length == 0" />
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
		onReachBottom,
		onPullDownRefresh
	} from '@dcloudio/uni-app';
	//引入内容为空组件
	import empty from '@/components/empty/empty.vue';
	const {
		proxy
	} = getCurrentInstance();
	//优惠券列表
	const couponList = reactive([]);
	//分页
	const page = ref(1);
	const pages = ref(1);
	const limit = ref(10);
	//加载状态
	const status = ref('loadmore');
	//当前选中的状态
	const current = ref(0);
	const tabs = reactive([{
			name: '可使用',
			id: 0
		},
		{
			name: '已使用',
			id: 1
		},
		{
			name: '已失效',
			id: 2
		}
	]);
	//tabs选中的样式
	const activeStyle = reactive({
		color: '#01C3C5'
	});
	onLoad((options) => {
		getCouponList();
	});
	onPullDownRefresh(() => {
		page.value = 1;
		getCouponList();
	});
	onReachBottom(() => {
		if (page.value < pages.value) {
			page.value++;
			getCouponList();
		}
	});
	//使用优惠券
	const useCoupon = () => {
		uni.switchTab({
			url: '/pages/index/index'
		})
	};
	//切换订单类型
	const clickTab = (e) => {
		current.value = e.index;
		page.value = 1;
		getCouponList();
	};
	//获取优惠券列表
	const getCouponList = () => {
		let data = {
			page: page.value,
			limit: limit.value,
			status: current.value //0:未使用 1:已使用 2:已失效
		}
		proxy.$http.getT('/app/couponUser/getMyCouponList', data).then(res => {
			uni.stopPullDownRefresh();
			if (res.code == 0) {
				pages.value = res.data.pages;
				if (page.value < pages.value) {
					status.value = 'loadmore';
				} else {
					status.value = 'nomore';
				}
				if (page.value === 1) {
					couponList.splice(0, couponList.length, ...res.data.records);
				} else {
					couponList.push(...res.data.records);
				}
			}
		})
	};
</script>

<style lang="scss">
	.showCoupon {
		width: 100%;
		height: auto;

		.showCoupon-list {
			width: 686rpx;
			height: 100%;
			margin-top: 20rpx;

			.showCoupon-list-item {
				margin-bottom: 20rpx;
				background-color: #ffffff;
				padding: 30rpx;
				border-radius: 24rpx;
			}

			.showCoupon-list-item-title-l {
				font-size: 30rpx;
				font-weight: 500;
			}

			.showCoupon-list-item-title-r {
				color: red;

				text {
					font-size: 40rpx;
					font-weight: bold;
				}
			}

			.showCoupon-list-item-tool {
				margin-top: 20rpx;
			}

			.showCoupon-list-item-tool-l {
				color: #999999;
				font-size: 24rpx;
			}

			.showCoupon-list-item-tool-r {
				color: #01C3C5;
				font-size: 24rpx;
				border: 1px solid #01C3C5;
				border-radius: 24rpx;
				padding: 4rpx 20rpx;
			}
		}
	}
</style>