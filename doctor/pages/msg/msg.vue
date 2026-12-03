<template>
	<view style="padding-bottom: 40rpx;">
		<!-- search -->
		<!-- #ifdef H5 -->
		<up-sticky customNavHeight="0">
		<!-- #endif -->
			<!-- #ifndef H5 -->
			<up-sticky>
			<!-- #endif -->
				<view class="searchs flex align-center justify-center">
					<view class="searchs-box">
						<up-search placeholder="搜索患者姓名、疾病" bgColor="#F5F7FF" borderColor="#D5D5D5" :height="38"
							:showAction="false" v-model="keyword" @clear="searchMsg" @search="searchMsg"></up-search>
					</view>
				</view>
			</up-sticky>

			<!-- 通知 -->
			<view class="listTz flex align-center justify-center">
				<view class="listTz-box flex align-center" @click="goNav('/pages/msg/message')">
					<image src="../../static/image/msg/msg.png" mode=""></image>
					<view class="listTz-box-contont">
						<view class="listTz-box-contont-t">
							通知
						</view>
						<view style="width: 100%;" class="flex align-center justify-between">
							<view class="listTz-box-contont-s" v-if="systemMsg.content">
								{{systemMsg.content}}
							</view>
							<view class="listTz-box-contont-s" v-else>
								暂无通知消息
							</view>
							<view class="" v-if="messageCount>0">
								<up-badge max="99" :value="messageCount"></up-badge>
							</view>
						</view>
					</view>
				</view>
			</view>
			<MsgList @click="goNav('/pages/msg/msgInfo?indentId='+item.chatConversationId)"
				v-for="(item,index) in msgList" :msgInfo="item" :key="index" />
			<up-loadmore :status="status" v-if="msgList.length > 0" />
			<empty contont="暂无消息" v-if="msgList.length == 0" image="message" />
	</view>
</template>

<script setup>
	import {
		ref,
		reactive,
		getCurrentInstance
	} from 'vue'
	// 引入消息列表组件
	import MsgList from '@/components/msg/msgList.vue'
	//空内容
	import empty from '@/components/empty/empty.vue'
	import {
		onLoad,
		onPullDownRefresh,
		onReachBottom,
		onShow,
		onHide
	} from '@dcloudio/uni-app';
	const {
		proxy
	} = getCurrentInstance();
	//搜索关键词
	const keyword = ref('')
	//消息列表
	const msgList = reactive([]);
	const page = ref(1);
	const pages = ref(1);
	const limit = ref(10);
	const status = ref('loadmore');
	const sysmegInter = ref(null);
	const systemMsg = reactive({});
	const messageCount = ref(0);
	onShow(() => {
		if (uni.getStorageSync('token')) {
			messageCount.value = uni.getStorageSync('messageCount')
			page.value = 1;
			getChatList();
			selectMessageByUserIdLimit1();
			sysmegInter.value = setInterval(() => {
				selectMessageByUserIdLimit1();
			}, 1000 * 5)
		}
	});
	//隐藏的时候清除定时器
	onHide(() => {
		clearInterval(sysmegInter.value);
		sysmegInter.value = null;
	});
	onPullDownRefresh(() => {
		if (uni.getStorageSync('token')) {
			page.value = 1
			getChatList();
		} else {
			uni.stopPullDownRefresh();
		}

	});
	onReachBottom(() => {
		if (uni.getStorageSync('token')) {
			if (page.value < pages.value) {
				page.value += 1;
				status.value = 'loading'
				getChatList();
			}
		}

	});
	//获取系统消息通知
	const selectMessageByUserIdLimit1 = () => {
		proxy.$http.getT('/app/message/selectMessageByUserIdLimit1').then(res => {
			if (res.code == 0) {
				if (res.data.list.length > 0) {
					Object.assign(systemMsg, res.data.list[0])
				}

			}
		})
	};
	const searchMsg = () => {
		if (uni.getStorageSync('token')) {
			page.value = 1;
			getChatList();
		} else {
			uni.navigateTo({
				url: '/pages/public/login'
			})
		}
	};
	//获取聊天室列表
	const getChatList = () => {
		let data = {
			page: page.value,
			limit: limit.value,
			userId: uni.getStorageSync('userId'),
			sufferName: keyword.value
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
		if (!uni.getStorageSync('token')) {
			uni.navigateTo({
				url: '/pages/public/login'
			})
			return
		}
		uni.navigateTo({
			url: url
		});
	};
</script>

<style lang="scss">
	.searchs {
		width: 100%;
		height: auto;
		background-color: #ffffff;
		padding: 35rpx 0;

		.searchs-box {
			width: 686rpx;
			height: 100%;
		}
	}

	.listTz {
		width: 100%;
		height: auto;
		margin-top: 20rpx;

		.listTz-box {
			width: calc(686rpx - 60rpx);
			height: 100%;
			background-color: #FFFFFF;
			border-radius: 18rpx;

			padding: 30rpx;

			image {
				width: 88rpx;
				height: 88rpx;
				border-radius: 50%;
				margin-right: 20rpx;
			}

			.listTz-box-contont-t {
				color: #333333;
				font-size: 28rpx;
				font-weight: bold;
			}

			.listTz-box-contont {
				width: calc(100% - 108rpx);
			}

			.listTz-box-contont-s {
				width: 80%;
				color: #999999;
				font-size: 24rpx;
				margin-top: 6rpx;
				overflow: hidden;
				white-space: nowrap;
				text-overflow: ellipsis;
				-o-text-overflow: ellipsis;
			}
		}
	}
</style>