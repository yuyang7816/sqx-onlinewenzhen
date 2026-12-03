<template>
	<view style="padding-bottom: 160rpx;">
		<view class="list flex align-center justify-center">
			<view class="list-box">
				<view @click="selectInfoBack(item)" class="list-box-item flex align-center justify-between"
					v-for="(item,index) in list" :key="index">
					<view class="list-box-item-l">
						<view class="list-box-item-l-title">
							{{item.name}}
						</view>
						<view class="list-box-item-l-info flex align-center">
							<text>{{item.sex == 1?'男':'女'}}</text>
							<up-line direction="col" margin="0 10rpx" color="#EBEBEB" length="22rpx"></up-line>
							<text>{{item.age}}岁</text>
							<up-line direction="col" margin="0 10rpx" color="#EBEBEB" length="22rpx"></up-line>
							<text>{{maskIdCard(item.idNumber)}}</text>
						</view>
					</view>
					<view @click.stop.prevent="goNav('/package/patient/add?infoId='+item.infoId)"
						class="list-box-item-r">
						<image src="../static/images/patient/editorHz.png" mode=""></image>
					</view>
				</view>
			</view>
		</view>
		<up-loadmore :status="status" v-if="list.length>0" />
		<empty contont="暂无信息" v-if="list.length == 0" />
		<!-- 底部添加按钮 -->
		<view class="bottomBtn flex align-center justify-center">
			<view @click="goNav('/package/patient/add')" class="bottomBtn-box flex align-center justify-center">
				立即添加
			</view>
		</view>
	</view>
</template>

<script setup>
	import {
		ref,
		getCurrentInstance
	} from 'vue';
	import {
		onLoad,
		onShow,
		onPullDownRefresh,
		onReachBottom
	} from '@dcloudio/uni-app';
	const {
		proxy
	} = getCurrentInstance();
	//引入内容为空组件
	import empty from '@/components/empty/empty.vue';
	//信息列表
	const list = ref([]);
	//分页
	const page = ref(1);
	const pages = ref(1);
	const limit = ref(10)
	//加载状态
	const status = ref('loadmore');
	//跳转
	const goNav = (url) => {
		uni.navigateTo({
			url: url
		})
	};
	const maskIdCard = (idCard) => {
		if (typeof idCard !== 'string' || idCard.length !== 18) {
			return idCard;
		}
		return idCard.slice(0, 6) + '****' + idCard.slice(10);
	};
	//下拉刷新
	onPullDownRefresh(() => {
		page.value = 1;
		getList();
	});
	//上拉加载更多
	onReachBottom(() => {
		if (page.value < pages.value) {
			page.value += 1
			status.value = 'loading'
			getList();
		}
	});
	onShow(() => {
		page.value = 1;
		getList();
	});
	//选择信息并返回
	const selectInfoBack = (info) => {
		let patientInfo = info;
		uni.$emit('patientInfo', patientInfo);
		uni.navigateBack()
	};
	//获取列表
	const getList = () => {
		let data = {
			page: page.value,
			limit: limit.value
		}
		proxy.$http.getT('/app/suffererInfo/getSuffererInfoList', data).then(res => {
			uni.stopPullDownRefresh()
			if (res.code == 0) {
				pages.value = res.data.pages
				if (page.value < pages.value) {
					status.value = 'loadmore'
				} else {
					status.value = 'nomore'
				}
				if (page.value == 1) {
					list.value = res.data.records
				} else {
					list.value = [...list.value, ...res.data.records]
				}
			}
		})
	};
</script>

<style lang="scss">
	.list {
		width: 100%;
		height: auto;

		.list-box {
			width: 686rpx;
			height: 100%;
		}

		.list-box-item {
			padding: 30rpx;
			background-color: #ffffff;
			border-radius: 24rpx;
			margin-top: 20rpx;
		}

		.list-box-item-l-title {
			color: #333333;
			font-size: 28rpx;
			font-weight: bold;
		}

		.list-box-item-l-info {
			margin-top: 10rpx;

			text {
				color: #666666;
				font-size: 26rpx;
			}
		}

		.list-box-item-r {
			image {
				width: 28rpx;
				height: 28rpx;
			}
		}
	}

	.bottomBtn {
		width: 100%;
		height: auto;
		position: fixed;
		bottom: 0;
		left: 0;
		padding: 40rpx 0;
		background-color: #F5F7FF;

		.bottomBtn-box {
			width: 686rpx;
			height: 88rpx;
			background-color: #01C3C5;
			border-radius: 44rpx;
			color: #ffffff;
			font-size: 28rpx;
			font-weight: bold;
		}
	}
</style>