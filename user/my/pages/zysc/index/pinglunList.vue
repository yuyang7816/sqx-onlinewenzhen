<template>
	<view>
		<view style="margin: 20upx 15upx;border-radius: 15upx;background-color: #FFFFFF;">
			<view style="padding: 20rpx 0 0 30rpx;color: #666666;font-size: 24rpx;display: flex;align-items: center;">
				<view>商品好评率</view>
				<!-- #ifdef MP-WEIXIN -->
				<view style="margin-left: 10rpx;">{{count1 > 0 ? count1 : '无'}}</view>
				<uni-rate activeColor="#01C3C5" style="margin-left: 15rpx;margin-top: 30rpx;" :size='14'
					:value="count1" />
				<!-- #endif -->
				<!-- #ifndef MP-WEIXIN -->
				<view style="margin-left: 10rpx;">{{count1 > 0 ? count1 : '无'}}</view>
				<uni-rate activeColor="#01C3C5" style="margin-left: 15rpx;" :size='14' :value="count1" />
				<!-- #endif -->
			</view>
			<view class="tui-tabs" style="margin-left: 10rpx;">
				<view style="display: flex;flex-wrap: wrap;">
					<view v-for="(tab, index) in scoreTypeList" :id="index" :data-current="index" @tap='tabSlect(tab)'>
						<view v-if="CountTypeList.length > 0 && CountTypeList[index].count != 0"
							class="tui-tab-item-title" style="margin:15rpx;"
							:class="{ 'tui-tab-item-title-active': tabIndex == index }">
							{{ tab.name }}({{CountTypeList[index].count}})
						</view>
					</view>
				</view>
			</view>
			<view style="width: 100%;" v-for="(ping,index) in pinglunList" v-if="pinglunList.length > 0">
				<view style="display: flex;padding: 20rpx;">
					<image :src="ping.userHeader ? ping.userHeader : '/static/logo.png'"
						style="width: 80rpx;height: 80rpx;border-radius: 50rpx;"></image>
					<view style="margin-top: 5rpx;margin-left: 10rpx;width: 40%;">
						<view
							style="margin-left: 20rpx;text-overflow: ellipsis;overflow: hidden;white-space: nowrap;font-size: 30rpx;font-weight: bold;">
							{{ping.userName ? ping.userName : '游客'}}
						</view>
						<uni-rate activeColor="#01C3C5" style="margin-left: 15rpx;margin-top: 10rpx;" :size="14"
							:value="ping.score" />
					</view>
					<view style="margin-left: 20rpx;margin-top: 20rpx;color: #666666;">{{ping.createTime}}</view>
				</view>
				<view style="padding: 0rpx 20rpx 0 20rpx;">{{ping.content}}</view>
				<view style="display: flex;padding: 10rpx 0 0 10rpx;flex-wrap: wrap;"
					v-if="ping.img && ping.img.length > 0">
					<view style="margin: 5rpx;" v-for="(item,index) in ping.img">
						<image :src="item" style="width: 210rpx;height: 210rpx;border-radius: 10rpx;"
							@tap='selectPhoto(item)'></image>
					</view>
				</view>
				<view v-if="ping.reply">
					<view style="margin-left: 20rpx;font-size: 26rpx;color: #666666;">商家回复：{{ping.reply}}</view>
				</view>
			</view>
			<!-- 悬浮上拉 -->
			<view class="scroll_top" @tap="topScrollTap" v-bind:class="[scrollTop ? 'active' : '', '']"
				style="bottom: 56px;"><text class="iconfont icon-shangla"></text></view>

			<!-- 加载更多提示 -->
			<view class="s-col is-col-24" v-if="pinglunList.length > 0">
				<load-more :loadingType="loadingType" :contentText="contentText"></load-more>
			</view>

		</view>
		<empty v-if="pinglunList.length == 0" contont="暂无评论" />
	</view>
</template>

<script setup>
	import loadMore from '@/components/uni-pro/load-more.vue';
	import empty from '@/components/empty/empty.vue'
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
	const {
		proxy
	} = getCurrentInstance();
	const page = ref(0);
	const size = ref(10);
	const loadingType = ref(0);
	const scrollTop = ref(false);
	const tabIndex = ref(0);
	const count1 = ref(0);
	const CountTypeList = reactive([]);
	const scoreTypeList = reactive([{
			index: '0',
			name: '全部'
		},
		{
			index: '1',
			name: '好评'
		},
		{
			index: '2',
			name: '中评'
		},
		{
			index: '3',
			name: '差评'
		}
	]);
	const contentText = reactive({
		contentdown: '上拉显示更多',
		contentrefresh: '正在加载...',
		contentnomore: '没有更多数据了'
	});
	const ordersId = ref('');
	const pinglunList = reactive([]);
	onLoad(d => {
		if (d.id) {
			ordersId.value = d.id;
			getPingLunList('');
			getCount(d.id);
		}
	});
	const tabSlect = (item) => {
		tabIndex.value = item.index;
		page.value = 0;
		getPingLunList('');
	};
	const selectPhoto = (item) => {
		let imgsArray = [];
		imgsArray[0] = item;
		uni.previewImage({
			current: 0,
			urls: imgsArray
		});
	};
	const getCount = (id) => {
		proxy.$http.getT('/app/selfGoodsComment/count?goodsId=' + id).then(res => {
			if (res.status === 0) {
				count1.value = res.data.count1;
				let data = {};
				data.count = res.data.count;
				CountTypeList.push(data);
				let data1 = {};
				data1.count = res.data.count2;
				CountTypeList.push(data1);
				let data2 = {};
				data2.count = res.data.count3;
				CountTypeList.push(data2);
				let data3 = {};
				data3.count = res.data.count4;
				CountTypeList.push(data3);
			}
		});
	};
	const getPingLunList = (type) => {
		loadingType.value = 1;
		uni.showLoading({
			title: '加载中...'
		});
		let data = {
			scoreType: tabIndex.value,
			page: page.value,
			size: size.value,
			goodsId: ordersId.value
		}
		proxy.$http.getT('/app/selfGoodsComment/list', data).then(res => {
			if (res.status === 0) {
				if (page.value === 0 || res.status) {
					pinglunList.splice(0, pinglunList.length)
				}
				res.data.content.forEach(d => {
					if (d.img) {
						let img = d.img.split(',');
						d.img = img;
					}
					pinglunList.splice(0, pinglunList.length, ...res.data.content)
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
	const topScrollTap = () => {
		uni.pageScrollTo({
			scrollTop: 0,
			duration: 300
		});
	};
	onPageScroll(e => {
		scrollTop.value = e.scrollTop > 200;
	});
	onReachBottom(() => {
		page.value += 1;
		getPingLunList('');
	})
	onPullDownRefresh(() => {
		page.value = 0;
		getPingLunList('Refresh');
	})
</script>


<style>
	@import '/static/css/index.css';

	page {
		background: #F2F2F2;
	}

	.tui-tabs {
		flex: 1;
		flex-direction: column;
		overflow: hidden;
		background-color: #FFFFFF;
		/* #ifdef MP-ALIPAY || MP-BAIDU */
		height: 100vh;
		/* #endif */
	}


	.tui-tab-item {
		/* #ifndef APP-PLUS */
		display: flex;
		/* #endif */
		/* flex-wrap: nowrap; */
		/* padding-left: 34rpx; */
		/* padding-right: 34rpx; */
	}

	.tui-tab-item-title {
		color: #333333;
		font-size: 28rpx;
		line-height: 48rpx;
		border-radius: 50rpx;
		background: #F2F2F2;
		width: max-content;
		padding: 0 20rpx 0 20rpx;
		text-align: center;
		height: 50rpx;
	}

	.tui-tab-item-title-active {
		color: #FFFFFF;
		background: #01C3C5;
		font-size: 28upx;
		border-bottom-width: 6upx;
		text-align: center;
	}
</style>