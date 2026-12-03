<template>
	<view>
		<view class="helpTitle">{{ resultData.helpWordTitle }}</view>
		<view class="helpCon">
			<up-parse :content="content"></up-parse>
		</view>
	</view>
</template>

<script setup>
	import {
		ref,
		reactive,
		getCurrentInstance
	} from 'vue';
	import {
		onLoad
	} from '@dcloudio/uni-app';
	const {
		proxy
	} = getCurrentInstance();
	const resultData = reactive({});
	const content = ref('');
	const helpWordId = ref('');
	onLoad(option => {

		uni.setNavigationBarTitle({
			title: option.title
		});
		if (option.helpWordId) {
			helpWordId.value = option.helpWordId
			getContent()
		}
	});
	const getContent = () => {
		let data = {
			helpWordId: helpWordId.value,
		}
		proxy.$http.get("/app/helpWord/selectHelpWordDetails", data).then(res => {
			if (res.code == 0) {
				Object.assign(resultData, res.data)
				content.value = res.data.helpWordContent;
			} else {
				uni.showToast({
					title: res.msg,
					icon: 'none'
				})
			}
		});
	}
</script>

<style>
	page {
		background-color: #FFFFFF;
	}

	.helpTitle {
		font-size: 40rpx;
		font-weight: bold;
		margin: 50rpx 30rpx 30rpx;
		color: #000;
	}

	.helpCon {
		font-size: 30rpx;
		margin: 30rpx 30rpx 50rpx;
		color: #000;
		line-height: 2em;
	}
</style>