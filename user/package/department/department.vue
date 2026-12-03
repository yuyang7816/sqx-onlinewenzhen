<template>
	<view style="padding-bottom: 40rpx;">
		<!-- 顶部搜索 -->
		<!-- <view class="topSearch flex align-center justify-center">
			<view class="topSearch-box flex align-center">
				<view class="topSearch-box-city flex align-center">
					西安
					<up-icon name="arrow-down-fill" style="margin-left: 5rpx;" color="#01C3C5" size="10"></up-icon>
				</view>
				<up-line color="#CCCCCC" margin="0 0rpx 0 20rpx" direction="col" length="24rpx"></up-line>
				<up-search placeholder="输入疾病、科室、医生、医院搜索" bgColor="#ffffff" style="padding-left: 0;" :showAction="false"
					v-model="keyword"></up-search>
			</view>
		</view> -->
		<!-- 轮播图 -->
		<view v-if="swiperList.length>0" class="swipers flex align-center justify-center">
			<view class="swipers-box">
				<swiper class="swipers-box" :indicator-dots="false" :autoplay="true" :interval="300" :duration="1000">
					<swiper-item class="swipers-box" v-for="(item,index) in swiperList" :key="index">
						<image class="swipers-box" :src="item.imageUrl" mode="aspectFill"></image>
					</swiper-item>
				</swiper>
			</view>
		</view>
		<view class="title flex align-center justify-center">
			<view class="title-box">
				常见科室
			</view>
		</view>
		<!-- 常见科室列表 -->
		<view class="grids">
			<up-grid :border="false" col="4">
				<up-grid-item
					@click="goNav('/package/department/departmentInfo?departmentName='+listItem.departmentName+'&departmentId='+listItem.departmentId)"
					class="grids-item" v-for="(listItem,listIndex) in list" :key="listIndex">
					<up-icon :name="listItem.img?listItem.img:'/static/logo.png'" :size="26"></up-icon>
					<text class="grid-text">{{listItem.departmentName}}</text>
				</up-grid-item>
			</up-grid>
		</view>
		<!-- tabs -->
		<!-- #ifdef H5 -->
		<up-sticky bgColor="#F5F7FF" customNavHeight="0">
		<!-- #endif -->
			<!-- #ifndef H5 -->
			<up-sticky bgColor="#F5F7FF">
			<!-- #endif -->
				<view v-if="tabList.length>0" class="tabs flex align-center justify-center">
					<view class="tabs-box">
						<up-tabs lineColor="#01C3C5" :activeStyle="activeStyle" :inactiveStyle="inactiveStyle"
							:current="current" :list="tabList" keyName="departmentName" :scrollable="true"
							@click="selectTabs"></up-tabs>
					</view>
				</view>
			</up-sticky>
			<!-- 底部科室列表 -->
			<view class="list flex align-center justify-center">
				<view class="list-box flex justify-between flex-wrap">
					<view
						@click="goNav('/package/department/departmentInfo?departmentName='+item.departmentName+'&departmentId='+item.departmentId)"
						class="list-box-item" v-for="(item,index) in departmentList" :key="index">
						<view class="list-box-item-title">
							{{item.departmentName}}
						</view>
						<view class="list-box-item-txt">
							{{item.remark?item.remark:'暂无'}}
							<!-- 失眠、头晕、头痛、中风、癫痫 -->
						</view>
					</view>
				</view>
			</view>
			<empty v-if="departmentList.length == 0" contont="暂无科室" />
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
	import empty from '@/components/empty/empty.vue'
	const {
		proxy
	} = getCurrentInstance();
	//搜索关键词
	const keyword = ref('');
	const list = reactive([]);
	const current = ref(0)
	const tabList = reactive([]);
	//未选中的样式
	const inactiveStyle = reactive({
		color: '#333333',
		fontSize: '28rpx'
	})
	// 选中的样式
	const activeStyle = reactive({
		color: '#333333',
		fontSize: '32rpx',
		fontWeight: 'bold'
	})
	// 底部科室列表
	const departmentList = ref([]);
	//轮播图
	const swiperList = ref([]);
	onLoad(option => {
		commonDepartmentList();
		getDepartmentList()
		getSwiper()
	});
	//获取常用科室
	const commonDepartmentList = () => {
		let data = {
			familiar: 1
		}
		proxy.$http.get('/app/department/getDepartmentList', data).then(res => {
			if (res.code == 0) {
				list.splice(0, list.length, ...res.data)
			}
		})
	};
	//获取轮播图
	const getSwiper = () => {
		let data = {
			classify: 8
		}
		proxy.$http.get('/app/banner/selectBannerList', data).then(res => {
			if (res.code == 0) {
				swiperList.value = res.data
			}
		})
	};
	//获取科室列表
	const getDepartmentList = () => {
		let data = {
			departmentName: ''
		}
		proxy.$http.get('/app/department/getDepartmentList', data).then(res => {
			if (res.code == 0) {
				Object.assign(tabList, res.data)
				departmentList.value = [res.data[0], ...res.data[0].departmentsList]
				// Object.assign(departmentList, res.data[0].departmentsList)
			}
		})
	};
	//跳转
	const goNav = (url) => {
		uni.navigateTo({
			url: url
		})
	};
	const selectTabs = (e) => {
		console.log(e.index)
		current.value = e.index
		departmentList.value = [tabList[current.value], ...tabList[current.value].departmentsList]
		// departmentList.value = tabList[current.value].departmentsList
	};
</script>

<style lang="scss">
	//定义全局主题色变量
	$primaryColor: #01C3C5;

	.topSearch {
		width: 100%;
		height: auto;
		padding: 30rpx 0;
		background-color: #ffffff;

		.topSearch-box {
			width: 686rpx;
			height: 80rpx;
			border: 1px solid $primaryColor;
			border-radius: 40rpx;
		}

		.topSearch-box-city {
			width: fit-content;
			padding-left: 30rpx;
			color: $primaryColor;
			font-size: 26rpx;
		}

		.topSearch-box-txt {
			color: #999999;
			font-size: 26rpx;
		}
	}

	.swipers {
		width: 100%;
		height: 172rpx;
		margin-top: 30rpx;

		.swipers-box {
			width: 686rpx;
			height: 100%;
			border-radius: 24rpx;
		}
	}

	.title {
		width: 100%;
		height: auto;
		margin-top: 40rpx;

		.title-box {
			width: 686rpx;
			height: 100%;
			color: #333333;
			font-size: 32rpx;
			font-weight: bold;
		}
	}

	.grids {
		width: 100%;

		.grids-item {
			margin-top: 50rpx;
		}

		.grid-text {
			margin-top: 10rpx;
			color: #333333;
			font-size: 28rpx;
		}
	}

	.tabs {
		width: 100%;
		height: auto;
		margin-top: 40rpx;

		.tabs-box {
			width: 686rpx;
			height: 100%;
		}
	}

	.list {
		width: 100%;
		height: auto;
		margin-top: 20rpx;

		.list-box {
			width: 686rpx;
			height: 100%;
		}

		.list-box-item {
			width: 333rpx;
			height: auto;
			background-color: #ffffff;
			border-radius: 24rpx;
			margin-top: 20rpx;
			padding: 30rpx 0;
		}

		.list-box-item-title {
			color: #333333;
			font-size: 28rpx;
			font-weight: bold;
			border-left: 6rpx solid #01C3C5;
			padding: 0 30rpx;
		}

		.list-box-item-txt {
			margin-top: 16rpx;
			padding: 0 30rpx;
			color: #999999;
			font-size: 26rpx;
		}
	}
</style>