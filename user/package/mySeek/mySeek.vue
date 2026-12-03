<template>
	<view>
		<msgLists @click="goNav('/pages/msg/msgInfo?indentId='+item.chatConversationId)" v-for="(item,index) in msgList"
			:msgInfo="item" :key="index" />
		<empty contont="暂无消息" v-if="msgList.length == 0" image="message" />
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
		onReachBottom,
		onShow
	} from '@dcloudio/uni-app';
	// 引入消息列表组件
	import msgLists from '@/components/msg/msgLists.vue'
	//空内容
	import empty from '@/components/empty/empty.vue'
	const {
		proxy
	} = getCurrentInstance();
	//消息列表
	const msgList = reactive([]);
	const page = ref(1);
	const pages = ref(1);
	const limit = ref(10);
	const status = ref('loadmore');
	onShow(() => {
		if (uni.getStorageSync('token')) {
			page.value = 1;
			getChatList();
		}
	});
	onPullDownRefresh(() => {
		page.value = 1;
		getChatList();
	});
	onReachBottom(() => {
		if (page.value < pages.value) {
			page.value += 1
			getChatList();
		}
	});
	//获取聊天室列表
	const getChatList = () => {
		let data = {
			page: page.value,
			limit: limit.value,
			userId: uni.getStorageSync('userId'),
		}
		proxy.$http.getT('/app/chat/selectChatConversationPage', data).then(res => {
			uni.stopPullDownRefresh()
			if (res.code == 0) {
				pages.value = res.data.totalPage;
				if (page.value < pages.value) {
					status.value = 'loadmore'
				} else {
					status.value = 'nomore'
				}
				if (page.value == 1) {
					msgList.splice(0, msgList.length, ...res.data.list)
				} else {
					msgList.push(...res.data.list)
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