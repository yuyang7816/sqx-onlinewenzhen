<template>
	<view style="padding-bottom: 40rpx;">
		<msg v-for="(item,index) in msgList" :msgInfo="item" :key="index" />
		<up-loadmore :status="status" v-if="msgList.length > 0" />
		<empty contont="暂无患者" v-if="msgList.length == 0" image="message" />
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
	// 引入消息列表组件
	import msg from '@/components/msg/msg.vue'
	//空内容
	import empty from '@/components/empty/empty.vue'
	const {
		proxy
	} = getCurrentInstance();
	const status = ref('loadmore');
	//消息列表
	const msgList = reactive([]);
	//分页
	const page = ref(1);
	//每页条数
	const limit = ref(10);
	//总条数
	const pages = ref(0);
	onLoad(option => {
		getList();
	});
	onPullDownRefresh(() => {
		page.value = 1;
		getList();
	});
	onReachBottom(() => {
		if (page.value < pages.value) {
			page.value += 1;
			getList();
		}
	});
	const getList = () => {
		let data = {
			page: page.value,
			limit: limit.value
		}
		proxy.$http.getT('/app/indent/getPatientList', data).then(res => {
			uni.stopPullDownRefresh()
			if (res.code == 0) {
				pages.value = res.data.pages;
				if (page.value < pages.value) {
					status.value = 'loadmore';
				} else {
					status.value = 'nomore';
				}
				if (page.value == 1) {
					msgList.splice(0, msgList.length, ...res.data.records)
				} else {
					msgList.push(...res.data.records)
				}
			}
		})
	};
	const goNav = (url) => {
		uni.navigateTo({
			url: url
		});
	};
</script>

<style lang="scss">
</style>