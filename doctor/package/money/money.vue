<template>
	<view>
		<view class="topBg">
			<!-- 累计总收入 -->
			<view class="totalIncome flex align-center justify-center">
				<view class="totalIncome-box">
					<view class="totalIncome-boxs ">
						<text>您在平台累计收入</text>
						<text>¥</text>
						<text>{{formatMoney(accAmount)}}</text>
					</view>
				</view>
			</view>
			<!-- 统计卡片 -->
			<view class="numCard flex align-center justify-center">
				<view class="numCard-box">
					<view class="numCard-box-title">
						账户余额（元）
					</view>
					<view class="numCard-box-money">
						{{formatMoney(currAmount)}}
					</view>
					<view class="numCard-box-num flex align-center justify-between">
						<view class="numCard-box-num-i">
							<text>提现中(元）</text>
							<text>{{formatMoney(withdrawingAmount)}}</text>
						</view>
						<view class="numCard-box-num-i">
							<text>已提现(元）</text>
							<text>{{formatMoney(withdrawedAmount)}}</text>
						</view>
					</view>
					<view @click="goNav('/package/money/Withdrawal')"
						class="numCard-box-btn flex align-center justify-center">
						立即提现
					</view>
					<view class="numCard-box-titles">
						温馨提示：
					</view>
					<view class="numCard-box-txt">
						提现将收取{{serverMoney}}%的服务费，最低提现{{minMoney}}元，最高提现{{maxMoney}}元
					</view>
				</view>
			</view>
		</view>
		<!-- 底部选项 -->
		<view class="tools flex align-center justify-center">
			<view class="tools-box">
				<view @click="goNav('/package/money/income?current=0')"
					class="tools-box-item flex align-center justify-between">
					<view class="tools-box-item-l flex align-center">
						<image src="../../static/image/money/mx.png" mode=""></image>
						收益明细
					</view>
					<up-icon name="arrow-right" color="#CCCCCC" size="20"></up-icon>
				</view>
				<view @click="goNav('/package/money/zhifubao')" style="margin-top: 70rpx;"
					class="tools-box-item flex align-center justify-between">
					<view class="tools-box-item-l flex align-center">
						<image src="../../static/image/money/zh.png" mode=""></image>
						提现账号
					</view>
					<up-icon name="arrow-right" color="#CCCCCC" size="20"></up-icon>
				</view>
				<view @click="goNav('/package/money/income?current=1')" style="margin-top: 70rpx;"
					class="tools-box-item flex align-center justify-between">
					<view class="tools-box-item-l flex align-center">
						<image src="../../static/image/money/tx.png" mode=""></image>
						提现记录
					</view>
					<up-icon name="arrow-right" color="#CCCCCC" size="20"></up-icon>
				</view>
			</view>
		</view>
	</view>
</template>

<script setup>
	import {
		ref,
		getCurrentInstance,
	} from 'vue';
	import {
		onLoad,
		onShow
	} from '@dcloudio/uni-app';
	const {
		proxy
	} = getCurrentInstance();
	//服务费
	const serverMoney = ref(0);
	//最小提现金额
	const minMoney = ref(0);
	//最大提现金额
	const maxMoney = ref(0);
	//累计金额
	const accAmount = ref(0);
	//可提现金额
	const currAmount = ref(0);
	//提现中
	const withdrawingAmount = ref(0);
	//已提现
	const withdrawedAmount = ref(0);
	onLoad(option => {
		getMoneyPage();
	});
	onShow(() => {
		getMoneyCash()
	});
	//格式化金额
	const formatMoney = (value) => {
		if (typeof value === 'number') {
			return value.toFixed(2);
		} else {
			return value;
		}
	};
	//获取金额统计
	const getMoneyCash = () => {
		let data = {
			userId: uni.getStorageSync('userId')
		}
		proxy.$http.getT('/app/cash/sumCash', data).then(res => {
			if (res.code == 0) {
				//累计金额
				accAmount.value = res.data.accAmount;
				//可提现金额
				currAmount.value = res.data.currAmount;
				//提现中
				withdrawingAmount.value = res.data.withdrawingAmount;
				//已提现
				withdrawedAmount.value = res.data.withdrawedAmount;
			}
		})
	};
	//获取提现配置
	const getMoneyPage = () => {
		//提现手续费
		proxy.$http.get('/app/common/type/152').then(res => {
			if (res.code == 0) {
				if (res.data.value) {
					serverMoney.value = res.data.value * 100;
				}
			}
		})
		//最低提现金额
		proxy.$http.get('/app/common/type/112').then(res => {
			if (res.code == 0) {
				if (res.data.value) {
					minMoney.value = res.data.value;
				}
			}
		})
		//最大提现金额
		proxy.$http.get('/app/common/type/153').then(res => {
			if (res.code == 0) {
				if (res.data.value) {
					maxMoney.value = res.data.value;
				}
			}
		})
	};
	//跳转
	const goNav = (url) => {
		uni.navigateTo({
			url: url
		})
	};
</script>

<style lang="scss">
	.topBg {
		width: 100%;
		background: linear-gradient(0deg, #F5F7FF 0%, #01C3C5 100%);
		padding-top: 30rpx;
	}

	.totalIncome {
		width: 100%;
		height: auto;

		.totalIncome-box {
			width: 686rpx;
			height: 100%;
		}

		.totalIncome-boxs {
			width: fit-content;
			padding: 30rpx;
			background-color: #ffffff;
			border-radius: 50rpx 50rpx 50rpx 0;

			text:nth-of-type(1) {
				color: #333333;
				font-size: 28rpx;
				font-weight: bold;

			}

			text:nth-of-type(2) {
				color: #FF1E1E;
				font-size: 24rpx;
				margin-left: 8rpx;
			}

			text:nth-of-type(3) {
				color: #FF1E1E;
				font-size: 40rpx;
				font-weight: 800;
			}
		}
	}

	.numCard {
		width: 100%;
		height: auto;
		margin-top: 25rpx;

		.numCard-box {
			width: calc(686rpx - 60rpx);
			height: 100%;
			padding: 50rpx 30rpx;
			background: linear-gradient(0deg, #FFFFFF 0%, rgba(255, 255, 255, 0.6) 100%);
			border-radius: 24rpx;
			display: flex;
			align-items: center;
			justify-content: center;
			flex-direction: column;
		}

		.numCard-box-title {
			color: #999999;
			font-size: 30rpx;
			font-weight: 500;
		}

		.numCard-box-money {
			color: #2E2E32;
			font-size: 55rpx;
			font-weight: 800;
			margin-top: 30rpx;
		}

		.numCard-box-num {
			width: calc(520rpx - 40rpx);
			padding: 0 20rpx;
			margin-top: 80rpx;

			.numCard-box-num-i {
				display: flex;
				align-items: center;
				justify-content: center;
				flex-direction: column;


				text:nth-of-type(1) {
					color: #999999;
					font-size: 26rpx;
					font-weight: 500;
				}

				text:nth-of-type(2) {
					color: #2E2E32;
					font-size: 40rpx;
					font-weight: 500;
				}
			}
		}

		.numCard-box-btn {
			width: 520rpx;
			height: 88rpx;
			background-color: #01C3C5;
			border-radius: 44rpx;
			color: #ffffff;
			font-size: 26rpx;
			font-weight: bold;
			margin-top: 75rpx;
		}

		.numCard-box-titles {
			color: #999999;
			font-size: 24rpx;
			width: 100%;
			margin-top: 58rpx;
		}

		.numCard-box-txt {
			color: #999999;
			font-size: 24rpx;
			margin-top: 18rpx;
		}
	}

	.tools {
		width: 100%;
		height: 100%;
		margin-top: 25rpx;

		.tools-box {
			width: calc(686rpx - 60rpx);
			height: auto;
			padding: 40rpx 30rpx;
			background-color: #ffffff;
			border-radius: 24rpx;
		}

		.tools-box-item {
			.tools-box-item-l {
				color: #333333;
				font-size: 32rpx;

				image {
					width: 50rpx;
					height: 50rpx;
					margin-right: 32rpx;
				}
			}
		}
	}
</style>