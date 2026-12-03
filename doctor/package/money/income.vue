<template>
	<view style="padding-bottom: 40rpx;">
		<!-- #ifdef H5 -->
		<up-sticky bgColor="#fff" customNavHeight="0">
		<!-- #endif -->
			<!-- #ifndef H5 -->
			<up-sticky bgColor="#fff">
			<!-- #endif -->
				<view class="tabs flex align-center justify-center">
					<view class="tabs-box">
						<up-tabs :list="tabs" lineColor="#01C3C5" :activeStyle="activeStyle"
							:inactiveStyle="inactiveStyle" :scrollable="false" :current="current"
							@click="selectCur"></up-tabs>
					</view>
				</view>
			</up-sticky>
			<view v-if="current == 0" class="orderList flex align-center justify-center"
				v-for="(item,index) in orderList" :key="index">
				<view class="orderList-box flex align-center justify-between">
					<view class="orderList-box-l flex align-center">
						<image :src="item.userInfo && item.userInfo.avatar?item.userInfo.avatar:'../../static/logo.png'"
							mode="aspectFill"></image>
						<view class="orderList-box-l-info">
							<view v-if="item.suffererInfo" class="orderList-box-l-info-t flex align-center">
								<text>{{item.suffererInfo.name?item.suffererInfo.name:'匿名用户'}}</text>
								<up-line direction="col" margin="0 10rpx" color="#DFE6E1" length="22rpx"></up-line>
								{{item.suffererInfo.sex == 1?'男':'女'}}
								<up-line direction="col" margin="0 10rpx" color="#DFE6E1" length="22rpx"></up-line>
								{{item.suffererInfo.age}}岁
							</view>
							<view class="orderList-box-l-info-b flex align-center">
								<text>电话咨询</text>
								<text>
									{{timeFormat(item.createTime, 'yyyy-mm-dd hh:MM')}}
								</text>
							</view>
						</view>
					</view>
					<view class="orderList-box-r">
						<text>+</text>{{item.money?item.money:0}}
					</view>
				</view>
			</view>
			<view v-if="current == 1" class="orderList flex align-center justify-center"
				v-for="(item,index) in orderList" :key="index">
				<view class="orderList-box flex align-center justify-between">
					<view class="orderList-box-l flex align-center">
						<image v-if="item.classify == 1" src="../../static/image/money/alipay.png"
							style="border-radius: 4rpx;" mode="aspectFill">
						</image>
						<image v-if="item.classify == 2" src="../../static/image/money/wechat.png"
							style="border-radius: 4rpx;" mode="aspectFill">
						</image>
						<view class="orderList-box-l-info">
							<view v-if="item.classify == 1" class="orderList-box-l-info-t flex align-center">
								<text>支付宝提现</text>
							</view>
							<view v-if="item.classify == 2" class="orderList-box-l-info-t flex align-center">
								<text>微信提现</text>
							</view>
							<view class="orderList-box-l-info-b flex align-center">
								<text>{{item.createAt}}</text>
							</view>
						</view>
					</view>
					<view class="orderList-box-rs">
						<view class="orderList-box-rs-money">
							{{item.money}}元
						</view>
						<view v-if="item.state==1" class="orderList-box-rs-status">
							已到账
						</view>
						<view v-if="item.state==0" class="orderList-box-rs-status">
							提现中
						</view>
						<view v-if="item.state==-1" style="color: red;" class="orderList-box-rs-status">
							提现失败
						</view>
					</view>
				</view>
			</view>
			<up-loadmore :status="status" v-if="orderList.length > 0" />
			<empty v-if="orderList.length == 0" contont="暂无记录" />
	</view>
</template>

<script setup>
	import {
		timeFormat
	} from '@/uni_modules/uview-plus';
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
	const status = ref('loadmore');
	const current = ref(0);
	const tabs = reactive([{
			name: '订单收入',
			id: 0
		},
		{
			name: '提现记录',
			id: 1
		}
	]);
	const activeStyle = reactive({
		color: '#01C3C5',
		fontSize: '30rpx',
	});
	const inactiveStyle = reactive({
		color: '#666666',
		fontSize: '30rpx'
	});
	const page = ref(1);
	const pages = ref(1);
	const limit = ref(10);
	const orderList = reactive([]);
	onLoad((option) => {
		if (option.current) {
			current.value = Number(option.current)
		}
		switch (current.value) {
			case 0: //收入
				getMyMoney();
				break;
			case 1: //提现
				getPayDetails();
				break;
			default:
				break;
		}
	});
	onPullDownRefresh(() => {
		page.value = 1;
		switch (current.value) {
			case 0: //收入
				getMyMoney();
				break;
			case 1: //提现
				getPayDetails();
				break;
			default:
				break;
		}
	});
	onReachBottom(() => {
		if (page.value < pages.value) {
			page.value += 1
			status.value = 'loading';
			switch (current.value) {
				case 0: //收入
					getMyMoney();
					break;
				case 1: //提现
					getPayDetails();
					break;
				default:
					break;
			}
		}
	});
	//切换类型
	const selectCur = (e) => {
		current.value = e.index
		orderList.splice(0, orderList.length)
		page.value = 1
		switch (current.value) {
			case 0: //收入
				getMyMoney();
				break;
			case 1: //提现
				getPayDetails();
				break;
			default:
				break;
		}
	};
	//获取收入
	const getMyMoney = () => {
		let data = {
			page: page.value,
			limit: limit.value,
			userId: uni.getStorageSync('userId'),
			classify: 2
		}
		proxy.$http.getT('/app/userMoney/queryUserMoneyDetails', data).then(res => {
			if (res.code == 0) {
				pages.value = res.data.pages;
				if (page.value < pages.value) {
					status.value = 'loadmore';
				} else {
					status.value = 'nomore';
				}
				if (page.value == 1) {
					orderList.splice(0, orderList.length, ...res.data.records)
				} else {
					orderList.push(...res.data.records)
				}
			}
		})
	};
	//获取提现记录
	const getPayDetails = () => {
		let data = {
			page: page.value,
			limit: limit.value
		}
		proxy.$http.getT('/app/cash/selectPayDetails', data).then(res => {
			uni.stopPullDownRefresh()
			if (res.code == 0) {
				pages.value = res.data.pages;
				if (page.value < pages.value) {
					status.value = 'loadmore';
				} else {
					status.value = 'nomore';
				}
				if (page.value == 1) {
					orderList.splice(0, orderList.length, ...res.data.records)
				} else {
					orderList.push(...res.data.records)
				}
			}
		})
	};
</script>

<style lang="scss">
	.tabs {
		width: 100%;
		height: auto;
		background-color: #ffffff;
		padding: 20rpx 0;

		.tabs-box {
			width: 686rpx;
			height: 100%;
		}
	}

	.orderList {
		width: 100%;
		height: auto;
		margin-top: 20rpx;

		.orderList-box {
			width: calc(686rpx - 60rpx);
			height: 100%;
			background-color: #ffffff;
			border-radius: 24rpx;
			padding: 30rpx;
		}

		.orderList-box-l {
			image {
				width: 94rpx;
				height: 94rpx;
				border-radius: 50%;
				margin-right: 12rpx;
			}
		}

		.orderList-box-l-info-t {
			color: #333333;
			font-size: 28rpx;

			text {
				font-size: 32rpx;
				font-weight: bold;
			}
		}

		.orderList-box-l-info-b {
			color: #999999;
			font-size: 26rpx;

			text:nth-of-type(2) {
				margin-left: 10rpx;
			}
		}

		.orderList-box-r {
			color: #01C3C5;
			font-size: 40rpx;
			font-weight: 500;

			text {
				font-size: 28rpx;
			}
		}

		.orderList-box-rs {
			text-align: center;

			.orderList-box-rs-money {
				color: #01C3C5;
				font-size: 32rpx;
				font-weight: bold;
			}

			.orderList-box-rs-status {
				color: #999999;
				font-size: 26rpx;
				font-weight: 500;
			}
		}
	}
</style>