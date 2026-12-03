<template>
	<view style="padding-bottom: 40rpx;">
		<!-- #ifdef H5 -->
		<up-sticky bgColor="#F5F7FF" customNavHeight="0">
		<!-- #endif -->
			<!-- #ifndef H5 -->
			<up-sticky bgColor="#F5F7FF">
			<!-- #endif -->
				<view class="tabs flex align-center justify-center">
					<view class="tabs-box flex align-center justify-between">
						<view @click="selectCurr(index)" :class="current == index?'tabActive':''"
							class="tabs-box-item flex align-center justify-center" v-for="(item,index) in tabList"
							:key="index">
							{{item.name}}
						</view>
						<view @click="isShowFilter = !isShowFilter"
							class="tabs-box-item flex align-center justify-center">
							筛选
							<up-icon style="margin-left: 10rpx;" name="arrow-down" color="#999999" size="16"></up-icon>
						</view>
					</view>
				</view>
			</up-sticky>
			<view class="dropFilter" v-if="isShowFilter">
				<view @click="selectFilter(index)" :style="{border:index==(filterList.length - 1)?'none':''}"
					:class="filterCurr == index?'dropFilter-itemActive':''"
					class="dropFilter-item flex align-center justify-between" v-for="(item,index) in filterList"
					:key="index">
					{{item.name}}
					<up-icon v-if="filterCurr == index" name="checkmark" color="#01C3C5" size="24"></up-icon>
				</view>
			</view>
			<up-overlay zIndex="888" :show="isShowFilter" @click="isShowFilter = false"></up-overlay>

			<!-- 评价列表 -->
			<view class="list flex align-center justify-center" v-for="(item,index) in list" :key="index">
				<view class="list-box">
					<view class="list-box-info flex align-center justify-between">
						<view class="list-box-info-l flex align-center">
							<image :src="item.userAvatar?item.userAvatar:'../../static/logo.png'" mode=""></image>
							<view class="list-box-info-l-t">
								<view class="list-box-info-l-t-name flex align-center">
									{{item.userName?item.userName:'匿名用户'}}
									<image v-if="item.userIsVip == 1" src="../../static/image/vip/vipIcon.png"
										mode="widthFix"></image>
								</view>
								<view class="list-box-info-l-t-rate">
									<up-rate readonly gutter="0" active-color="#01C3C5" inactiveIcon="star-fill"
										inactive-color="#CCCCCC" :count="5" v-model="item.satisfactionFlag"></up-rate>
								</view>
							</view>
						</view>
						<view class="list-box-info-r">
							{{timeFormat(item.createTime, 'yyyy-mm-dd')}}
						</view>
					</view>
					<view class="list-box-txt">
						{{item.evaluateMessage}}
					</view>
					<view class="list-box-status" v-if="item.indentType == 2">
						问诊类型：电话咨询
					</view>
					<view class="list-box-status" v-else-if="item.indentType == 3">
						问诊类型：语音咨询
					</view>
					<view class="list-box-status" v-else-if="item.indentType == 4">
						问诊类型：视频咨询
					</view>
					<view class="list-box-status" v-else>
						问诊类型：图文咨询
					</view>
				</view>
			</view>
			<up-loadmore :status="status" v-if="list.length > 0" />
			<empty v-if="list.length == 0" />
	</view>
</template>

<script setup>
	import {
		ref,
		reactive,
		getCurrentInstance
	} from 'vue';
	import empty from '@/components/empty/empty.vue';
	import {
		onLoad,
		onPullDownRefresh,
		onReachBottom
	} from '@dcloudio/uni-app';
	import {
		timeFormat
	} from '@/uni_modules/uview-plus';
	const {
		proxy
	} = getCurrentInstance();
	const status = ref('loadmore');
	const current = ref(0);
	const isShowFilter = ref(false);
	const tabList = reactive([{
			name: '全部',
			status: ''
		},
		{
			name: '好评',
			status: 1
		},
		{
			name: '中/差评',
			status: 2
		}
	]);
	const filterCurr = ref(0);
	const filterList = reactive([{
			name: '全部',
			status: ''
		},
		{
			name: '一周内',
			status: 'week'
		},
		{
			name: '一个月内',
			status: 'month'
		},
		{
			name: '三个月内',
			status: 'threeMonth'
		},
		{
			name: '半年内',
			status: 'halfYear'
		},
		{
			name: '一年内',
			status: 'year'
		}
	])
	//评论列表
	const list = reactive([]);
	//分页
	const page = ref(1);
	const pages = ref(1);
	const limit = ref(10);
	onLoad(option => {
		if (option.current) {
			current.value = Number(option.current);
		}
		getList();
	});
	onPullDownRefresh(() => {
		page.value = 1
		getList();
	});
	onReachBottom(() => {
		if (page.value < pages.value) {
			page.value += 1
			status.value = 'loading'
			getList();
		}
	});
	const getList = () => {
		let data = {
			page: page.value,
			limit: limit.value,
			satisfactionFlagScreen: current.value == 0 ? '' : (current.value == 1 ? '4,5' : '1,2,3'),
			timeScreen: filterList[filterCurr.value].status, //时间筛选
		}
		proxy.$http.getT('/app/evaluate/getDoctorEvaluateList', data).then(res => {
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
	//切换状态
	const selectCurr = (index) => {
		current.value = index;
		page.value = 1
		getList();
	};
	//切换筛选
	const selectFilter = (index) => {
		filterCurr.value = index;
		isShowFilter.value = false;
		page.value = 1
		getList();
	};
</script>

<style lang="scss">
	.dropFilter {
		width: 100%;
		height: auto;
		background-color: #ffffff;
		position: fixed;
		left: 0;
		top: 60px;
		z-index: 999;

		.dropFilter-item {
			padding: 20rpx 50rpx;
			margin-bottom: 10rpx;
			color: #666666;
			font-size: 28rpx;
			border-bottom: 1px solid #F5F5F5;
		}

		.dropFilter-itemActive {
			color: #01C3C5 !important;
		}
	}

	.tabActive {
		border-color: #01C3C5 !important;
		background-color: #E7FFFF !important;
		color: #01C3C5 !important;
	}

	.tabs {
		width: 100%;
		height: auto;
		padding: 30rpx 0;

		.tabs-box {
			width: 686rpx;
			height: 100%;
		}

		.tabs-box-item {
			width: 150rpx;
			height: auto;
			padding: 10rpx 0;
			color: #999999;
			font-size: 30rpx;
			border: 1px solid #F5F7FF;
			border-radius: 40rpx;
		}
	}

	.list {
		width: 100%;
		height: auto;

		.list-box {
			width: calc(686rpx - 80rpx);
			height: 100%;
			padding: 30rpx 40rpx;
			background-color: #ffffff;
			border-radius: 18rpx;
			margin-bottom: 20rpx;
		}

		.list-box-info {
			width: 100%;
		}

		.list-box-info-l {
			image {
				width: 70rpx;
				height: 70rpx;
				border-radius: 50%;
				margin-right: 14rpx;
			}
		}

		.list-box-info-l-t-name {
			color: #333333;
			font-size: 28rpx;
			font-weight: bold;

			image {
				width: 80rpx;
				margin-left: 16rpx;
				border-radius: 0;
			}
		}

		.list-box-info-r {
			color: #999999;
			font-size: 24rpx;
		}

		.list-box-txt {
			color: #333333;
			font-size: 28rpx;
			margin-top: 20rpx;
		}

		.list-box-status {
			margin-top: 20rpx;
			color: #999999;
			font-size: 24rpx;
		}
	}
</style>