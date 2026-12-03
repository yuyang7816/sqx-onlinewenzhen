<template>
	<view class="myTask">
		<view class="tui-tabs">
			<scroll-view id="tab-bar" scroll-with-animation class="tui-scroll-h" :scroll-x="true"
				:show-scrollbar="false" style="border-bottom: 2upx solid #F8F8F8;">
				<view style="display: flex;">
					<view v-for="(tab, index) in tabBars" :id="tab.id" :data-current="index" @tap='tabSlect(tab)'>
						<view class="tui-tab-item-title"
							style="margin-left: 50upx;margin-right: 15upx;background: #FFFFFF;"
							:class="{ 'tui-tab-item-title-active': tabIndex == tab.id }">
							{{ tab.name }}{{tab.count != 0 ? '('+tab.count+')' : ''}}
						</view>
					</view>
				</view>
			</scroll-view>
		</view>
		<!-- #ifdef H5 -->
		<view style="margin-top: 100upx;">
		<!-- #endif -->
			<!-- #ifndef H5 -->
			<view style="margin-top: 20upx;padding-top: 60rpx;">
			<!-- #endif -->
				<view
					style="border-radius: 20upx;background: #FFFFFF;width: 710upx;height: max-content;margin: 20upx 20upx 20upx 20upx;"
					v-for="(item,index) in newsList" :key='index'>
					<view
						style="display: flex;align-items: center;justify-content: space-between;padding: 20rpx 30rpx;">
						<view style="text-align: left;color: #000;font-size: 28upx;">
							{{item.createAt}}
						</view>
						<view style="text-align: right;color: #01C3C5;font-size: 28upx;">
							{{item.status}}
						</view>
					</view>
					<view style="display: flex;padding: 20upx 30upx;width: calc(100% - 60rpx);"
						@tap='goOrderDetail(item.id)'>
						<image :src="item.img" style="width: 30%;height: 190upx;"></image>
						<view style="margin-left: 20upx;">
							<view
								style="font-size: 30upx;color: #333333;height: 80upx;overflow: hidden;text-overflow: ellipsis;display: -webkit-box;-webkit-box-orient: vertical;-webkit-line-clamp: 2;">
								{{item.title}}
							</view>
							<view style="display: flex;height: 50upx;margin-top: 70upx;">
								<view style="display: flex;">
									<view
										style="font-size: 26upx;color: #333333;padding-bottom:10rpx;text-align: left;">
										{{item.status=='待付款'?'应付款':'实付款'}}: ¥{{item.payMoney}}
									</view>
								</view>
								<view v-if="item.relationList && item.relationList.length > 0"
									style="font-size: 26upx;color: #909399;padding-bottom:10rpx;text-align: right;">
									佣金:
									¥{{item.relationList[0].commissionPrice}}</view>
							</view>
						</view>
					</view>
					<view v-if="item.relationList && item.relationList.length > 1"
						style="margin-left: 35%;font-size: 26upx;color: #909399;">
						直属【{{item.relationList[1].userName}}】佣金:
						￥{{item.relationList[1].commissionPrice}}</view>
					<view v-if="item.relationList && item.relationList.length > 2"
						style="margin-left: 35%;font-size: 26upx;color: #909399;margin-top: 10rpx;margin-bottom: 20rpx;">
						非直属【{{item.relationList[2].userName}}】佣金:
						￥{{item.relationList[2].commissionPrice}}</view>
					<view style="height: 1upx;margin-left: 20upx;margin-right: 20upx;background: #E6E6E6;"></view>
					<view style="overflow: hidden;">
						<view style="display: flex;text-align: center;width: max-content;float: right;">
							<view v-if="item.status == '已发货'" class='view_button'
								style="color: #01C3C5;border: 3upx solid #01C3C5;" @tap='goconfirm(item)'>确认收货</view>
							<view v-if="item.status == '已退款' || item.status == '已收货' || item.status == '已取消'"
								class='view_button' @tap='deleteOder(item.id)'>删除订单</view>
							<view v-if="item.status == '待发货'" class='view_button' @tap='goRemind(item)'>提醒发货</view>
							<view v-if="item.status == '待付款'" class='view_button' @tap='gocancle(item)'>取消订单</view>
							<view v-if="item.status == '待付款'" class='view_button'
								style="color: #01C3C5;border: 3upx solid #01C3C5;" @tap='goPay(item)'>去支付</view>
						</view>
					</view>
				</view>
				<!-- 悬浮上拉 -->
				<view class="scroll_top" @tap="topScrollTap" v-bind:class="[scrollTop ? 'active' : '', '']"
					style="bottom: 56px;"><text class="iconfont icon-shangla"></text></view>
				<!-- 加载更多提示 -->
				<view class="s-col is-col-24" v-if="newsList.length > 0">
					<load-more :loadingType="loadingType" :contentText="contentText"></load-more>
				</view>
				<empty style="margin-top:160upx;" v-if="newsList.length === 0" contont="暂无订单"></empty>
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
		onShow,
		onPageScroll,
		onReachBottom,
		onPullDownRefresh
	} from '@dcloudio/uni-app';
	import loadMore from '@/components/uni-pro/load-more.vue';
	import empty from '@/components/empty/empty.vue';
	const {
		proxy
	} = getCurrentInstance();
	//0全部 1待支付 2已支付 3已完成 4已取消
	const tabIndex = ref('0');
	const tabBars = reactive([{
			name: '全部',
			count: 0,
			id: '0'
		},
		{
			name: '待付款',
			count: 0,
			id: '1'
		},
		{
			name: '待发货',
			count: 0,
			id: '2'
		},
		{
			name: '待收货',
			count: 0,
			id: '3'
		},
		{
			name: '已收货',
			count: 0,
			id: '4'
		},
		{
			name: '已取消',
			count: 0,
			id: '5'
		},
		{
			name: '退款中',
			count: 0,
			id: '6'
		},
		{
			name: '已退款',
			count: 0,
			id: '7'
		},
		{
			name: '拒绝退款',
			count: 0,
			id: '8'
		}
	]);
	const page = ref(0);
	const state = ref(0);
	const isExpress = ref(0);
	const size = ref(10);
	const newsList = reactive([]);
	const loadingType = ref(0);
	const type = ref(1);
	const scrollTop = ref(false);
	const contentText = reactive({
		contentdown: '上拉显示更多',
		contentrefresh: '正在加载...',
		contentnomore: '没有更多数据了'
	});
	onShow(() => {
		if (uni.getStorageSync('token')) {
			getSelectOrderList('', tabIndex.value);
		}
	});
	onPageScroll(e => {
		scrollTop.value = e.scrollTop > 200;
	});
	onReachBottom(() => {
		page.value += 1;
		getSelectOrderList('', tabIndex.value);
	});
	onPullDownRefresh(() => {
		page.value = 0;
		getSelectOrderList('Refresh', tabIndex.value);
	});
	const getDingDanCount = () => {
		proxy.$http.getT('/app/selfOrders/count?userId=' + uni.getStorageSync('userId')).then(res => {
			if (res.status === 0) {
				tabBars[1].count = res.data.count1;
				tabBars[2].count = res.data.count2;
				tabBars[3].count = res.data.count3;
				tabBars[4].count = res.data.count4;
				tabBars[5].count = res.data.count5;
				tabBars[6].count = res.data.count6;
				tabBars[7].count = res.data.count7;
				tabBars[8].count = res.data.count8;
			}
		});
	};
	const goRemind = (item) => {
		proxy.$http.getT('/app/selfOrders/remind?ordersId=' + item.id).then(res => {
			if (res.status === 0) {
				uni.showToast({
					title: '已提醒商家及时发货，请注意查收',
					icon: 'none'
				})
			} else {
				uni.showToast({
					title: res.msg,
					icon: 'none'
				})
			}
		});
	};
	const gocancle = (list) => {
		uni.showModal({
			title: '温馨提示',
			content: '确定要取消此订单吗？',
			showCancel: true,
			cancelText: '取消',
			confirmText: '确认',
			success: res => {
				if (res.confirm) {
					proxy.$http.getT('/app/selfOrders/cancel?id=' + list.id).then(res => {
						if (res.status === 0) {
							page.value = 0;
							getSelectOrderList('', tabIndex.value);
						} else {
							uni.showToast({
								title: res.msg,
								icon: 'none'
							})
						}
					});
				}
			}
		});
	};
	const goconfirm = (list) => {
		uni.showModal({
			title: '温馨提示',
			content: '确定收到货物了吗？',
			showCancel: true,
			cancelText: '取消',
			confirmText: '确认',
			success: res => {
				if (res.confirm) {
					proxy.$http.getT('/app/selfOrders/confirm?id=' + list.id).then(res => {
						if (res.status === 0) {
							page.value = 0;
							getSelectOrderList('', tabIndex.value);
						} else {
							uni.showToast({
								title: res.msg,
								icon: 'none'
							})
						}
					});
				}
			}
		});
	};
	const goPay = (list) => {
		uni.setStorageSync('href', '/my/pages/my/myList')
		uni.navigateTo({
			url: '../my/payment?money=' + list.payMoney + '&title=' + list.title + '&img=' + list.img +
				'&id=' + list.id
		});
	};
	const goOrderDetail = (id) => {
		uni.navigateTo({
			url: '../member/orderdetail?id=' + id
		});
	};
	const deleteOder = (id) => {
		uni.showModal({
			title: '温馨提示',
			content: '确定要删除此订单吗？',
			showCancel: true,
			cancelText: '取消',
			confirmText: '确认',
			success: res => {
				if (res.confirm) {
					proxy.$http.getT('/app/selfOrders/delete?id=' + id).then(res => {
						if (res.status === 0) {
							page.value = 0;
							getSelectOrderList('', tabIndex.value);
						} else {
							uni.showToast({
								title: res.msg,
								icon: 'none'
							})
						}
					});
				}
			}
		});
	};
	const getSelectOrderList = (type, status) => {
		getDingDanCount();
		loadingType.value = 1;
		uni.showLoading({
			title: '加载中...'
		});
		let data = {
			page: page.value,
			size: size.value,
			userId: uni.getStorageSync('userId'),
			status: status
		}
		proxy.$http.getT('/app/selfOrders/findMyList', data).then(res => {
			if (res.status === 0) {
				if (page.value === 0 || res.status) {
					newsList.splice(0, newsList.length)
				}
				res.data.content.forEach(d => {
					if (d.status === 1) {
						d.status = '待付款'
					} else if (d.status === 2) {
						d.status = '待发货'
					} else if (d.status === 3) {
						d.status = '已发货'
					} else if (d.status === 4) {
						d.status = '已收货'
					} else if (d.status === 5) {
						d.status = '已取消'
					} else if (d.status === 6) {
						d.status = '退款中'
					} else if (d.status === 7) {
						d.status = '已退款'
					} else if (d.status === 8) {
						d.status = '拒绝退款'
					} else if (d.status === 10) {
						d.status = '已评价'
					}
					newsList.push(d);
				});

				if (res.data.content.length === size.value) {
					loadingType.value = 0;
				} else {
					loadingType.value = 3;
				}
			} else {
				loadingType.value = 2;
			}
			uni.hideLoading();
			if (type === 'Refresh') {
				uni.stopPullDownRefresh(); // 停止刷新
			}
		});
	};
	const tabSlect = (item) => {
		switchTab(item.id);
	};
	const switchTab = (index) => {
		page.value = 0;
		tabIndex.value = index;
		newsList.splice(0, newsList.length)
		getSelectOrderList('switch', tabIndex.value);
	};
	const topScrollTap = () => {
		uni.pageScrollTo({
			scrollTop: 0,
			duration: 300
		});
	};
</script>


<style lang="less" scoped>
	@import '/static/scss/index.scss';
	@import '/static/css/index.css';

	page {
		background: #F2F2F2;
	}

	.view_button {
		margin: 15upx 20upx 10upx 30upx;
		line-height: 55upx;
		font-size: 24upx;
		color: #333333;
		width: 150upx;
		height: 55upx;
		border-radius: 100upx;
		border: 3upx solid #bababa;
	}

	.tui-tabs {
		flex: 1;
		flex-direction: column;
		overflow: hidden;
		background-color: #fafafa;
		/* #ifdef MP-ALIPAY || MP-BAIDU */
		height: 100vh;
		/* #endif */
	}

	.tui-scroll-h {
		width: 750rpx;
		height: 80rpx;
		background-color: #ffffff;
		flex-direction: row;
		/* #ifndef APP-PLUS */
		white-space: nowrap;
		/* #endif */
		position: fixed;
		top: 0;
		left: 0;
		z-index: 999;
	}

	.tui-line-h {
		/* #ifdef APP-PLUS */
		height: 1rpx;
		background-color: #cccccc;
		/* #endif */
		position: relative;
	}

	/* #ifndef APP-PLUS*/
	.tui-line-h::after {
		content: '';
		position: absolute;
		border-bottom: 1rpx solid #cccccc;
		-webkit-transform: scaleY(0.5);
		transform: scaleY(0.5);
		bottom: 0;
		right: 0;
		left: 0;
	}

	/* #endif */

	.tui-tab-item {
		/* #ifndef APP-PLUS */
		display: flex;
		/* #endif */
	}

	.tui-tab-item-title {
		color: #555;
		font-size: 30rpx;
		/* #ifdef APP-PLUS */
		height: 80rpx;
		/* #endif */
		/* #ifndef APP-PLUS */
		height: 82rpx;
		/* #endif */
		line-height: 80rpx;
		flex-wrap: nowrap;
		white-space: nowrap;
	}

	.tui-tab-item-title-active {
		color: #01C3C5;
		font-size: 32upx;
		font-weight: bold;
		border-bottom-width: 6upx;
		text-align: center;
	}
</style>