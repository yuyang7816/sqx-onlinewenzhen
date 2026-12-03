<template>
	<view>
		<view class="tui-tabs">
			<scroll-view id="tab-bar" scroll-with-animation class="tui-scroll-h" :scroll-x="true"
				:show-scrollbar="false" style="border-bottom: 2upx solid #F8F8F8;">
				<view style="display: flex;">
					<view v-for="(tab, index) in tabBars" :id="tab.id" :data-current="index" @tap='tabSlect(tab)'>
						<view class="tui-tab-item-title" style="margin-left: 130upx;"
							:class="{ 'tui-tab-item-title-active': tabIndex == tab.id }">{{ tab.name }}</view>
					</view>
				</view>
			</scroll-view>
		</view>
		<view style="display: flex;flex-wrap: wrap;margin-top: 80upx;">
			<view
				style="width: 345upx;height: 550upx;background-color: #FFFFFF; border-radius: 20upx;margin:20upx 0 0upx 20upx; padding-bottom: 10upx; box-shadow: rgba(183, 183, 183, 0.3) 1px 1px 10px 1px;"
				@tap='goDetail(item.id)' v-for="(item,index) in list" :key='index' v-if="list.length > 0">
				<image :src="item.coverImg" lazy-load="true"
					style="width: 345upx;height: 340upx;border-top-left-radius:20upx;border-top-right-radius:20upx;">
				</image>

				<view style="padding: 16upx 2upx 16upx 16upx;">
					<view style="width: 100%;height:  60upx;">

						<text class="limapboxqing2"><text class="indexr"
								style=""><text>自营</text></text>{{ item.title }}</text>
					</view>
				</view>
				<view>
					<view style="padding: 0rpx 15rpx;display: flex;margin:60rpx 0">
						<view
							style="width: 40%;font-size: 38upx;color: #FF2A47;font-weight: 700;overflow: hidden;white-space: nowrap;text-overflow: ellipsis;">
							¥{{item.price}}</view>
						<view
							style="width: 60%;font-size: 24upx;color: #999999;margin-top: 10upx;overflow: hidden;white-space: nowrap;text-overflow: ellipsis;text-align: right;">
							{{item.sales}}人已购买
						</view>
					</view>
				</view>
			</view>
			<!-- 悬浮上拉 -->
			<view class="scroll_top" @tap="topScrollTap" v-bind:class="[scrollTop ? 'active' : '','']"
				style="bottom: 56px;">
				<text class="iconfont icon-shangla"></text>
			</view>

			<!-- 加载更多提示 -->
			<view class="s-col is-col-24" v-if="list.length > 0">
				<load-more :loadingType="loadingType" :contentText="contentText"></load-more>
			</view>
			<!-- 加载更多提示 -->
			<!-- <empty v-if="list.length === 0" des="暂无数据" show="false"></empty> -->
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
	const {
		proxy
	} = getCurrentInstance();
	const tabIndex = ref('0');
	const tabStatus = ref('createAt');
	const list = reactive([]);
	//综合createAt 销量sales 佣金比例commissionPrice 超低价price
	const tabBars = reactive([{
			name: '综合',
			id: '0',
			status: 'createAt'
		},
		{
			name: '销量',
			id: '1',
			status: 'sales'
		},
		{
			name: '超低价',
			id: '2',
			status: 'price'
		}
	]);
	const page = ref(0);
	const size = ref(10);
	const loadingType = ref(0);
	const type = ref(1);
	const barTitleName = ref('');
	const scrollTop = ref(false);
	const contentText = reactive({
		contentdown: '上拉显示更多',
		contentrefresh: '正在加载...',
		contentnomore: '没有更多数据了'
	});
	onLoad(d => {
		if (d.name) {
			barTitleName.value = d.name;
			uni.setNavigationBarTitle({
				title: d.name
			})
			if (d.name === '精选好物') {
				getSelectGoods('', tabStatus.value);
			} else if (d.name === '热卖榜单') {
				getSellingList('', tabStatus.value);
			} else if (d.name === '每日上新') {
				getNews('', tabStatus.value);
			} else if (d.name === '推荐商品') {
				getmrsc('', tabStatus.value);
			}
		}
	});
	onPageScroll(e => {
		scrollTop.value = e.scrollTop > 200;
	})
	onReachBottom(() => {
		page.value += 1;
		getList1('', tabStatus.value);
	})
	onPullDownRefresh(() => {
		page.value = 0;
		getList1('Refresh', tabStatus.value);
	})
	const getmrsc = (type, sort) => {
		loadingType.value = 1;
		uni.showLoading({
			title: '加载中...'
		});
		let data = {
			page: page.value,
			size: size.value,
			sort: sort
		}
		proxy.$http.getT('/app/goodss/recommend', data).then(res => {
			if (res.status === 0) {
				if (page.value === 0 || res.status) {
					list.splice(0, list.length)
				}
				res.data.content.forEach(d => {
					d.sales = d.sales > 10000 ? (d.sales / 10000).toFixed(1) + '万' : d.sales;
					list.push(d);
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
	const getNews = (type, sort) => {
		loadingType.value = 1;
		uni.showLoading({
			title: '加载中...'
		});
		let data = {
			page: page.value,
			size: size.value,
			sort: sort
		}
		proxy.$http.getT('/app/goodss/news', data).then(res => {
			if (res.status === 0) {
				if (page.value === 0 || res.status) {
					list.splice(0, list.length)
				}
				res.data.content.forEach(d => {
					list.push(d);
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
	const getSelectGoods = (type, sort) => {
		loadingType.value = 1;
		uni.showLoading({
			title: '加载中...'
		});
		let data = {
			page: page.value,
			size: size.value,
			sort: sort
		}
		proxy.$http.getT('/app/goodss/selectGoods', data).then(res => {
			if (res.status === 0) {
				if (page.value === 0 || res.status) {
					list.splice(0, list.length)
				}
				res.data.content.forEach(d => {
					list.push(d);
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
	const getSellingList = (type, sort) => {
		loadingType.value = 1;
		uni.showLoading({
			title: '加载中...'
		});
		let data = {
			page: page.value,
			size: size.value,
			sort: sort
		}
		proxy.$http.getT('/app/goodss/selling', data).then(res => {
			if (res.status === 0) {
				if (page.value === 0 || res.status) {
					list.splice(0, list.length)
				}
				res.data.content.forEach(d => {
					list.push(d);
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
	const getList = () => {
		let data = {
			page: page.value,
			size: size.value,
			status: 1
		}
		proxy.$http.getT('/app/goodss/list', data).then(res => {
			if (res.status === 0) {
				if (page.value === 0 || res.status) {
					list.splice(0, list.length)
				}
				res.data.content.forEach(d => {
					list.push(d);
				});
			}
		});
	};
	const goDetail = (id) => {
		uni.navigateTo({
			url: './commoditydetail?ordersId=' + id
		});
	};
	const tabSlect = (item) => {
		switchTab(item.id);
	};
	const switchTab = (index) => {
		page.value = 0;
		tabIndex.value = index;
		tabStatus.value = tabBars[index].status;
		list.splice(0, list.length)
		getList1('switch', tabStatus.value);
	};
	const topScrollTap = () => {
		uni.pageScrollTo({
			scrollTop: 0,
			duration: 300
		});
	};
	const getList1 = (type, sort) => {
		if (barTitleName.value === '精选好物') {
			getSelectGoods(type, sort);
		} else if (barTitleName.value === '热卖榜单') {
			getSellingList(type, sort);
		} else if (barTitleName.value === '每日上新') {
			getNews(type, sort);
		} else if (barTitleName.value === '推荐商品') {
			getmrsc('', tabStatus.value);
		}
		uni.stopPullDownRefresh();
	};
</script>

<style lang="scss" scoped>
	@import '/static/scss/index.scss';
	@import '/static/css/index.css';

	page {
		background: #F8F8F8;
	}

	.limapboxqing2 {

		font-size: 28upx;
		color: #333333;
		overflow: hidden;
		text-overflow: ellipsis;
		display: -webkit-box;
		-webkit-line-clamp: 2;
		-webkit-box-orient: vertical;
	}

	.indexr {
		color: #FFFFFF;
		background: #01C3C5;
		font-size: 22upx;
		padding-left: 12upx;
		display: inline-block;
		padding-right: 13upx;
		border-radius: 8upx;
		margin-right: 8upx;
		padding-top: 4upx;
		padding-bottom: 2upx;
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
		// flex-wrap: nowrap;
		// padding-left: 34rpx;
		// padding-right: 34rpx;
	}

	.tui-tab-item-title {
		color: #555;
		font-size: 30rpx;
		height: 80rpx;
		line-height: 80rpx;
		flex-wrap: nowrap;
		/* #ifndef APP-PLUS */
		white-space: nowrap;
		/* #endif */
	}

	.tui-tab-item-title-active {
		color: #01C3C5;
		font-size: 32upx;
		font-weight: bold;
		border-bottom-width: 6upx;
		text-align: center;
	}
</style>