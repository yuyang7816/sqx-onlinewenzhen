<template>
	<view class="index-content" style="background: #FFFFFF;">
		<view class="tui-tabs">
			<scroll-view id="tab-bar" scroll-with-animation class="tui-scroll-h" :scroll-x="true"
				:show-scrollbar="false" style="border-bottom: 2upx solid #F8F8F8;">
				<view style="display: flex;">
					<view v-for="(tab, index) in tab" :data-current="index" @tap="tabSelect" :data-id="index">
						<view class="tui-tab-item-title" style="margin-left: 100upx;"
							:class="{ 'tui-tab-item-title-active': index == TabCur }">{{ tab.name }}</view>
					</view>
				</view>
			</scroll-view>
		</view>

		<view style="display: flex;flex-wrap: wrap;margin-top: 80upx;">

			<view
				style="width: 345upx;height: 550upx;background-color: #FFFFFF; border-radius: 20upx;margin-left: 20upx; margin-top: 20upx;box-shadow: rgba(183, 183, 183, 0.3) 1px 1px 10px 1px;"
				@tap='goDetail(item.id)' v-for="(item,index) in couponlist" :key='index' v-if="couponlist.length > 0">
				<image :src="item.coverImg"
					style="width: 345upx;height: 340upx;border-top-left-radius:20upx;border-top-right-radius:20upx;">
				</image>

				<view style="padding: 16upx 2upx 16upx 16upx;">
					<view style="width: 100%;height:  60upx;">
						<text class="limapboxqing2"><text class="indexr"
								style=""><text>自营</text></text>{{ item.title }}</text>
					</view>
				</view>
				<!-- <view v-if="isEnable != '否'">
					<view v-if="item.descrition != ''"
						style="font-size: 26upx;color:#FB2C1C;margin: 6upx 10upx;border:1px solid #FB2C1C;border-radius: 7upx;width: max-content;text-align: center;padding: 1upx 10upx 1upx 10upx;">
						预估返{{item.descrition}}</view>
					<view
						:style=" item.descrition != '' ? 'padding: 0rpx 15rpx;display: flex;margin:10rpx 0' :  'padding: 0rpx 15rpx;display: flex;margin:60rpx 0'">
						<view v-if="relation"
							style="width: 40%;font-size: 38upx;color: #FF2A47;font-weight: 700;overflow: hidden;white-space: nowrap;text-overflow: ellipsis;">
							¥{{item.memberPrice}}</view>
						<view v-if='!relation'
							style="width: 40%;font-size: 38upx;color: #FF2A47;font-weight: 700;overflow: hidden;white-space: nowrap;text-overflow: ellipsis;">
							¥{{item.price}}</view>
						<view
							style="width: 60%;font-size: 24upx;color: #999999;margin-top: 10upx;overflow: hidden;white-space: nowrap;text-overflow: ellipsis;text-align: right;">
							{{item.sales}}人已购买
						</view>
					</view>
				</view> -->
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
			<view class="s-col is-col-24" v-if="couponlist.length > 0">
				<load-more :loadingType="loadingType" :contentText="contentText"></load-more>
			</view>
			<!-- 加载更多提示 -->
			<empty style="width: 100%;" v-if="couponlist.length === 0" des="暂无数据" show="false"></empty>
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
		onPageScroll,
		onReachBottom,
		onPullDownRefresh
	} from '@dcloudio/uni-app';
	const {
		proxy
	} = getCurrentInstance();
	const show = ref(false);
	const relation = ref(false);
	const tab = reactive([{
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
			name: '佣金',
			id: '2',
			status: 'commissionPrice'
		},
		{
			name: '超低价',
			id: '3',
			status: 'price'
		}
	]);
	const status = ref('createAt');
	const TabCur = ref(0);
	const scrollLeft = ref(0);
	const scrollTop = ref(false);
	const couponlist = reactive([]);
	const page = ref(0);
	const size = ref(10);
	const cid = ref(1);
	const isInvitation = ref(0);
	const loadingType = ref(0);
	const isEnable = ref('否');
	const contentText = reactive({
		contentdown: '上拉显示更多',
		contentrefresh: '正在加载...',
		contentnomore: '没有更多数据了'
	});
	onReachBottom(() => {
		page.value += 1;
		getGoodsList('');
	})
	onPullDownRefresh(() => {
		page.value = 0;
		getGoodsList("Refresh");
	});
	onLoad(e => {
		uni.showLoading({
			title: '加载中...'
		});
		let a = uni.getStorageSync('isEnable')
		if (a) {
			isEnable.value = a;
		}
		cid.value = e.cid;
		uni.setNavigationBarTitle({
			title: e.name
		});
		getGoodsList();
	});
	onPageScroll(e => {
		this.scrollTop = e.scrollTop > 200;
	});
	const goDetail = (id) => {
		uni.navigateTo({
			url: '../index/commoditydetail?ordersId=' + id
		});
	};
	const getGoodsList = (type) => {
		loadingType.value = 1;
		proxy.$http.getT('/app/goodss/userList?page=' + page.value + '&size=10' + '&type=' + cid.value +
			'&title=' +
			'&sort=' +
			status.value).then(
			res => {
				if (res.status === 0) {
					if (page.value === 0 || res.status) {
						couponlist.splice(0, couponlist.length);
					}
					let grade = uni.getStorageSync('grade');
					couponlist.splice(0, couponlist.length, ...res.data.content);
					if (res.data.content.length === size.value) {
						loadingType.value = 0;
					} else {
						loadingType.value = 3;
					}
				} else {
					loadingType.value = 2;
				}
				uni.hideLoading();

				if (type === "Refresh") {
					uni.stopPullDownRefresh(); // 停止刷新
				}
			});
	};
	const tabSelect = (e) => {
		TabCur.value = e.currentTarget.dataset.id;
		status.value = tab[TabCur.value].status;
		page.value = 0;
		uni.showLoading({
			title: '加载中...'
		});
		getGoodsList();
		//#ifdef H5
		uni.pageScrollTo({
			scrollTop: 0,
			duration: 300
		});
		//#endif
	};
	const topScrollTap = () => {
		uni.pageScrollTo({
			scrollTop: 0,
			duration: 300
		});
	};
	const navigateBack = () => {
		uni.navigateBack();
	};
</script>

<style lang="less">
	// @import '../../../../static/less/index.less';
	// @import '../../../../static/css/index.css';
	@import '/static/scss/index.scss';
	@import '/static/css/index.css';

	page {
		background: #FFFFFF;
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
		font-size: 22upx;
		padding-left: 12upx;
		display: inline-block;
		padding-right: 13upx;
		border-radius: 8upx;
		margin-right: 8upx;
		padding-top: 4upx;
		line-height: 38upx;
		background-color: #01C3C5;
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