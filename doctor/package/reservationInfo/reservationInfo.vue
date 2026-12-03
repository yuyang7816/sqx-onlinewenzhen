<template>
	<view style="padding-bottom: 40rpx;">
		<view class="topBg">
			<view class="reservation flex align-center justify-center">
				<view class="reservation-box">
					<view class="reservation-box-title flex align-center justify-between">
						预约信息
					</view>
					<view class="reservation-box-list flex align-center justify-between">
						<view class="reservation-box-list-item" v-for="(item,index) in hopeInfoList" :key="index">
							<view class="reservation-box-list-item-day">
								{{index===0?'今天':(index===1?'明天':'后天')}}
							</view>
							<view class="reservation-box-list-item-time">
								{{timeFormat(item.date, 'mm月dd日')}}
							</view>
							<view class="reservation-box-list-item-num flex align-center justify-center">
								{{item.num}}人预约
							</view>
						</view>
					</view>
					<view v-if="hopeInfoList.length>0 && hopeInfoList[0].num>0" class="reservation-box-txt">
						今日共有<text>{{hopeInfoList[0].num}}</text>位患者
					</view>
				</view>
			</view>
		</view>
		<view class="titles flex align-center justify-center">
			<view class="titles-box">
				今天预约
				<view class="titles-box-lin"></view>
			</view>
		</view>
		<view class="list flex align-center justify-center"
			@click="goNav('/package/reservationInfo/reservationInfos?indentId='+item.indentId)"
			v-for="(item,index) in list" :key="index">
			<view class="list-box flex align-center justify-between">
				<view class="list-box-l flex align-center">
					<view class="list-box-l-l">
						<view class="list-box-l-l-time">
							{{timeFormat(item.hopeDateTime, 'hh:MM')}}
						</view>
						<!-- <view class="list-box-l-l-min">
							10min
						</view> -->
					</view>
					<up-line direction="col" margin="0 24rpx" color="#CCCCCC" length="68rpx"></up-line>
					<view class="list-box-l-r">
						<view v-if="item.suffererInfo" class="list-box-l-r-info">
							{{item.suffererInfo.name}} {{item.suffererInfo.sex == 1?'男':'女'}} {{item.suffererInfo.age}}岁
						</view>
						<view class="list-box-l-r-txt">
							{{item.describeRemark}}
						</view>
					</view>
				</view>
				<view class="list-box-r flex align-center justify-center">
					查看
				</view>
			</view>
		</view>
		<up-loadmore :status="status" v-if="list.length > 0" />
		<empty v-if="list.length == 0" contont="暂无预约" />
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
		onPullDownRefresh,
		onReachBottom
	} from '@dcloudio/uni-app';
	import {
		timeFormat
	} from '@/uni_modules/uview-plus';
	import empty from '@/components/empty/empty.vue';
	const {
		proxy
	} = getCurrentInstance();
	const list = reactive([]);
	//分页
	const page = ref(1);
	const pages = ref(1);
	const limit = ref(10);
	const status = ref('loadmore');
	//预约信息
	const hopeInfoList = reactive([]);
	onLoad(option => {
		getList();
		getHopeInfo()
	});
	onShow(() => {
		page.value = 1;
		getList();
		getHopeInfo();
	});
	onPullDownRefresh(() => {
		page.value = 1;
		getList();
		getHopeInfo();
	});
	onReachBottom(() => {
		if (page.value < pages.value) {
			status.value = 'loading';
			page.value += 1;
			getList();
		}
	});
	//获取预约信息
	const getHopeInfo = () => {
		proxy.$http.getT('/app/indent/getHopeInfo').then(res => {
			uni.stopPullDownRefresh()
			if (res.code == 0) {
				hopeInfoList.splice(0, hopeInfoList.length, ...res.data)
			}
		})
	};
	//获取今日预约列表
	const getList = () => {
		let data = {
			page: page.value,
			limit: limit.value
		};
		proxy.$http.getT('/app/indent/getTodayIndent', data).then(res => {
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
	const goNav = (url) => {
		uni.navigateTo({
			url
		});
	};
</script>

<style lang="scss">
	.topBg {
		width: 100%;
		background: linear-gradient(0deg, #F5F7FF 0%, #01C3C5 100%);
		padding-top: 50rpx;
	}

	.reservation {
		width: 100%;
		height: aito;

		.reservation-box {
			width: calc(686rpx - 40rpx);
			padding: 30rpx 20rpx;
			background-color: #FFFFFF;
			border-radius: 24rpx;
		}

		.reservation-box-title {
			color: #333333;
			font-size: 32rpx;
			font-weight: bold;
		}

		.reservation-box-list {
			width: 100%;
			margin-top: 20rpx;

			.reservation-box-list-item {
				width: 200rpx;
				height: auto;
				display: flex;
				align-items: center;
				justify-content: center;
				flex-direction: column;
				background-color: #EFFFFF;
				border-radius: 16rpx;
			}

			.reservation-box-list-item-day {
				color: #01AFB1;
				font-size: 28rpx;
				font-weight: bold;
				margin-top: 24rpx;
			}

			.reservation-box-list-item-time {
				color: #01C3C5;
				font-size: 24rpx;
				font-weight: 500;
				margin: 10rpx 0;
			}

			.reservation-box-list-item-num {
				width: 100%;
				background-color: #01C3C5;
				color: #FFFFFF;
				font-size: 26rpx;
				border-radius: 0 0 16rpx 16rpx;
				padding: 4rpx 0;
			}
		}

		.reservation-box-txt {
			width: 100%;
			color: #333333;
			font-size: 26rpx;
			margin-top: 24rpx;
			overflow: hidden;
			white-space: nowrap;
			text-overflow: ellipsis;
			-o-text-overflow: ellipsis;


			text:nth-of-type(1) {
				font-size: 32rpx;
				color: #01C3C5;
			}

			text:nth-of-type(2) {
				color: #01C3C5;
			}
		}
	}

	.titles {
		width: 100%;
		height: auto;
		margin-top: 40rpx;

		.titles-box {
			width: 686rpx;
			height: 100%;
			color: #333333;
			font-size: 30rpx;
			font-weight: bold;
		}

		.titles-box-lin {
			width: 55rpx;
			height: 4rpx;
			background: #01C3C5;
			margin-top: 10rpx;
		}
	}

	.list {
		width: 100%;
		height: auto;
		margin-bottom: 20rpx;
		margin-top: 30rpx;

		.list-box {
			width: calc(686rpx - 60rpx);
			height: 100%;
			background-color: #FFFFFF;
			border-radius: 16rpx;
			padding: 30rpx;
		}

		.list-box-l {
			width: 100%;

			.list-box-l-l {
				text-align: center;
			}

			.list-box-l-l-time {
				color: #333333;
				font-size: 34rpx;
				font-weight: 500;
			}

			.list-box-l-l-min {
				color: #999999;
				font-size: 24rpx;
			}

			.list-box-l-r {
				width: 380rpx;

				.list-box-l-r-info {
					color: #333333;
					font-size: 28rpx;
					font-weight: 500;
				}

				.list-box-l-r-txt {
					color: #999999;
					font-size: 24rpx;
					overflow: hidden;
					white-space: nowrap;
					text-overflow: ellipsis;
					-o-text-overflow: ellipsis;

				}
			}
		}

		.list-box-r {
			width: 100rpx;
			color: #01C3C5;
			font-size: 26rpx;
			background-color: #E8FFFF;
			border-radius: 40rpx;
			padding: 8rpx 0;
		}
	}
</style>