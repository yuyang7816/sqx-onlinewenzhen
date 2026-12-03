<template>
	<view style="padding-bottom: 40rpx;">
		<view class="topBg flex align-center justify-center">
			<view class="topBg-box">
				<view class="topBg-box-title flex align-center">
					根据您的描述 为您匹配到
					<text>
						【{{departmentName}}】
					</text>
				</view>
				<view class="topBg-box-titls">
					自动为您匹配以下医生
				</view>
			</view>
		</view>
		<doctorItem :doctorItem="item" v-for="(item,index) in doctorList" :key="index" />
		<up-loadmore :status="status" v-if="doctorList.length>0" />
		<empty contont="暂无推荐医生" v-if="doctorList.length == 0" />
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
		onPullDownRefresh,
		onReachBottom
	} from '@dcloudio/uni-app';
	// 引入医生列表组件
	import doctorItem from '@/components/doctorItem/doctorItem.vue';
	import empty from '@/components/empty/empty.vue';
	const {
		proxy
	} = getCurrentInstance();
	const page = ref(1);
	const pages = ref(1);
	const limit = ref(10);
	//加载状态
	const status = ref('loadmore');
	//医生列表
	const doctorList = reactive([]);
	//科室id
	const departmentId = ref('');
	//科室名称
	const departmentName = ref('');
	onLoad(option => {
		if (option.departmentName) {
			departmentName.value = option.departmentName
		}
		if (option.departmentId) {
			departmentId.value = option.departmentId
			getDoctorList();
		}
	});
	onPullDownRefresh(() => {
		page.value = 1
		getDoctorList();
	});
	onReachBottom(() => {
		if (page.value < pages.value) {
			page.value += 1
			getDoctorList();
		}
	});
	//获取医生列表
	const getDoctorList = () => {
		let data = {
			page: page.value,
			limit: limit.value,
			departmentId: departmentId.value
		}
		proxy.$http.getT('/app/user/getDoctorList', data).then(res => {
			uni.stopPullDownRefresh()
			if (res.code == 0) {
				pages.value = res.data.pages;
				if (page.value < pages.value) {
					status.value = 'loadmore';
				} else {
					status.value = 'nomore';
				}
				if (page.value == 1) {
					doctorList.splice(0, doctorList.length, ...res.data.records)
				} else {
					doctorList.push(...res.data.records)
				}
			}
		})
	};
</script>

<style lang="scss">
	.topBg {
		width: 100%;
		height: 240rpx;
		background-color: #01C3C5;
		margin-bottom: 20rpx;

		.topBg-box {
			width: calc(686rpx - 60rpx);
			height: auto;
			background: linear-gradient(to bottom, #88c3c4 0%, #ffffff 30%);
			border-radius: 18rpx;
			padding: 40rpx 30rpx;
		}

		.topBg-box-title {
			color: #333333;
			font-size: 28rpx;
			font-weight: bold;

			text {
				color: #01C3C5;
				font-size: 32rpx;
			}
		}

		.topBg-box-titls {
			color: #666666;
			font-size: 26rpx;
			margin-top: 20rpx;
		}
	}
</style>