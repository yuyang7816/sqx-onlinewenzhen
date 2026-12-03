<template>
	<view>
		<view class="classType flex align-center justify-center">
			<view class="classType-box">
				<view class="classType-box-item flex align-center justify-between" v-for="(item,index) in serverList"
					:key="index">
					<view class="flex align-center">
						<view class="classType-box-item-l">
							<image :src="item.img" mode="aspectFill"></image>
						</view>
						<view class="classType-box-item-r">
							<view class="classType-box-item-r-title">
								{{item.title}}
							</view>
							<view class="classType-box-item-r-txt">
								{{item.remark}}
							</view>
							<view class="classType-box-item-r-price">
								<text>¥</text>{{item.money}}
								<text>元/次</text>
							</view>
						</view>
					</view>
					<view @click="upServerPrice(item)" class="classType-box-item-btn">
						修改价格
					</view>
				</view>
			</view>
		</view>
		<empty v-if="serverList.length == 0" contont="暂无服务" />
		<!-- 修改价格弹窗 -->
		<up-modal @cancel="closeServer" @confirm="confirmServer" :asyncClose="true" confirmColor="#01C3C5"
			showCancelButton :show="showPrice" title="修改服务价格">
			<view class="" style="padding: 40rpx 0 0rpx 0;width: 100%;">
				<up-input style="height: 70rpx;" placeholder="请输入服务价格" type="number" border="surround"
					v-model="serverPrice"></up-input>
			</view>

		</up-modal>
	</view>
</template>

<script setup>
	import empty from '@/components/empty/empty'
	import {
		ref,
		reactive,
		getCurrentInstance
	} from 'vue';
	import {
		onLoad,
		onPullDownRefresh,
	} from '@dcloudio/uni-app';
	const {
		proxy
	} = getCurrentInstance();
	//服务列表
	const serverList = reactive([]);
	//修改价格弹窗
	const showPrice = ref(false);
	//服务价格
	const serverPrice = ref('');
	//服务id
	const serviceId = ref('');
	onLoad(option => {
		getServerList();
	});
	onPullDownRefresh(() => {
		getServerList();
	});
	//获取服务列表
	const getServerList = () => {
		proxy.$http.getT('/app/doctorMoney/getDoctorMoneyList').then(res => {
			uni.stopPullDownRefresh()
			if (res.code == 0) {
				serverList.splice(0, serverList.length, ...res.data.records);
			}
		})
	};
	//关闭弹窗
	const closeServer = () => {
		showPrice.value = false;
		serverPrice.value = '';
		serviceId.value = '';
	};
	//打开修改价格弹窗
	const upServerPrice = (item) => {
		serverPrice.value = item.money;
		serviceId.value = item.serviceId;
		showPrice.value = true
	};
	//确认修改
	const confirmServer = () => {
		if (!serverPrice.value) {
			uni.showToast({
				title: '请输入要修改的服务价格',
				icon: 'none'
			})
			return;
		}
		let data = {
			money: serverPrice.value,
			serviceId: serviceId.value
		}
		proxy.$http.postT('/app/doctorMoney/saveDoctorMoney', data).then(res => {
			if (res.code == 0) {
				uni.showToast({
					title: '已修改'
				})
				getServerList();
				closeServer();
			} else {
				uni.showToast({
					title: res.msg,
					icon: 'none'
				})
			}
		})
	};
</script>

<style lang="scss">
	.classType {
		width: 100%;
		height: auto;
		margin-top: 32rpx;

		.classType-box {
			width: 686rpx;
			height: 100%;
		}

		.classType-box-item {
			// width: 100%;
			// height: 180rpx;
			background-color: #FFFFFF;
			border-radius: 18rpx;
			border: 1px solid #ffffff;
			padding: 30rpx;
			position: relative;
			margin-bottom: 14rpx;
		}

		.classType-box-item-xz {
			position: absolute;
			top: -1px;
			right: -1px;
			width: 53rpx;
			height: 35rpx;
		}

		.classType-box-item-l {
			margin-right: 20rpx;

			image {
				width: 80rpx;
				height: 80rpx;
				border-radius: 50%;
			}
		}

		.classType-box-item-r {

			.classType-box-item-r-title {
				color: #333333;
				font-size: 30rpx;
				font-weight: bold;
			}

			.classType-box-item-r-txt {
				color: #999999;
				font-size: 24rpx;
			}

			.classType-box-item-r-price {
				color: #333333;
				font-size: 30rpx;
				font-weight: bold;
				margin-top: 10rpx;

				text:nth-of-type(1) {
					font-size: 24rpx;
					font-weight: normal;
				}

				text:nth-of-type(2) {
					font-size: 24rpx;
					color: #999999;
					font-weight: normal;
				}
			}
		}

		.classType-box-item-btn {
			background-color: #01C3C5;
			color: #ffffff;
			padding: 10rpx 20rpx;
			border-radius: 44rpx;
			font-size: 24rpx;
		}
	}
</style>