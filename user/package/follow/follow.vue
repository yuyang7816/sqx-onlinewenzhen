<template>
	<view style="padding: 20rpx 0;">
		<doctorItem :isPrice="false" :doctorItem="item.userCertificationVo" v-for="(item,index) in doctorList"
			:key="index" />
		<up-loadmore :status="status" v-if="doctorList.length>0" />
		<empty contont="暂无医生" v-if="doctorList.length == 0" />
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
	//引入内容为空组件
	import empty from '@/components/empty/empty.vue';
	const {
		proxy
	} = getCurrentInstance();
	//医生列表
	const doctorList = reactive([]);
	//加载状态
	const status = ref('loadmore');
	// 分页
	const page = ref(1);
	//总页数
	const pages = ref(1);
	const limit = ref(10);
	onLoad((option) => {
		getDoctorFollwoList();
	});
	onPullDownRefresh(() => {
		page.value = 1;
		getDoctorFollwoList();
	});
	onReachBottom(() => {
		if (page.value < pages.value) {
			page.value += 1;
			status.value = 'loading';
			getDoctorFollwoList();
		}
	});
	//获取我关注的医生列表
	const getDoctorFollwoList = () => {
		let data = {
			page: page.value,
			limit: limit.value,
		}
		proxy.$http.getT('/app/follow/getFollowList', data).then(res => {
			uni.stopPullDownRefresh()
			if (res.code == 0) {
				pages.value = res.data.pages;
				if (page.value < pages.value) {
					status.value = 'loadmore';
				} else {
					status.value = 'nomore';
				};
				if (page.value == 1) {
					doctorList.splice(0, doctorList.length, ...res.data.records);
				} else {
					doctorList.push(...res.data.records);
				}
			}
		})
	};
</script>

<style lang="scss">

</style>