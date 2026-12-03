<template>
	<view>
		<view class="padding">
			<view class="bg radius text-white padding">
				<view class="text-lg">可提金额</view>
				<view class="flex margin-top-sm">
					<view class="text-xxl">{{money}}元</view>
				</view>
			</view>
			<view class="bg radius text-white padding margin-top">
				<view class="text-lg margin-bottom">提现金额</view>
				<input type="number" placeholder="请输入提现金额" v-model="moneyNum">
			</view>
			<view class="text-center text-grey margin-top">{{placeholder}}</view>
			<view v-if="tipText" class="text-center margin-top" style="color: red;">*{{tipText}}</view>
			<view class="btn" @click="cashMoney">立即提现</view>
		</view>
		<view class="flex justify-around margin-top text-white">
			<view @click="goNav('/package/wallet/zhifubao')">提现账号</view>
			<view @click="goNav('/package/wallet/mymoneydetail')">钱包明细</view>
			<view @click="goNav('/package/wallet/cashList')">提现记录</view>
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
		onLoad,
		onShow
	} from '@dcloudio/uni-app';
	const {
		proxy
	} = getCurrentInstance();
	//可提现金额
	const money = ref(0);
	//提现金额
	const moneyNum = ref('');
	//提现说明
	const placeholder = ref('');
	const tipText = ref('');
	const charge = ref('');
	const minMoney = ref(0);
	const maxMoney = ref(0);
	const ratio = ref(0);
	const zhiFuBao = ref('');
	const zhiFuBaoName = ref('');
	//提现提示
	const sp = ref('');
	onLoad(option => {
		getMoney();
		getCharge();
		getMinMoney();
		getMaxMoney();
		getRatio();
	});
	onShow(() => {
		getUserInfo();
	});
	const getUserInfo = () => {
		proxy.$http.getT("/app/user/selectUserById").then(res => {
			if (res.code == 0) {
				if (res.data.zhiFuBao) {
					zhiFuBao.value = res.data.zhiFuBao;
				}
				if (res.data.zhiFuBaoName) {
					zhiFuBaoName.value = res.data.zhiFuBaoName;
				}
			}
		});
	};
	const goNav = (url) => {
		uni.navigateTo({
			url: url
		})
	};
	//获取可提现余额
	const getMoney = () => {
		proxy.$http.get('/app/common/type/327').then(res => {
			if (res.code == 0) {
				tipText.value = res.data.value
			}
		});
		// proxy.$http.get("/app/userMoney/selectMyMoney").then(res => {
		// 	if (res.code == 0 && res.data) {
		// 		console.log(res.data.money)
		// 		money.value = res.data.money
		// 	}
		// });
		proxy.$http.getT('/app/user/selectTeamStatistics').then(res => {
			if (res.code == 0) {
				money.value = res.data.inviterAmount //我的收益
			}
		});
	};
	// 提现手续费
	const getCharge = () => {
		proxy.$http.get("/app/common/type/152").then(res => {
			if (res.code == 0) {
				charge.value = res.data.value
				placeholder.value = '服务费:' + charge.value * 100 + '%' + ',最低提现:' +
					minMoney.value * 1 + ',最高提现:' + maxMoney.value * 1
			}
		});
	};
	// 最低提现额度
	const getMinMoney = () => {
		proxy.$http.get("/app/common/type/112").then(res => {
			if (res.code == 0) {
				minMoney.value = res.data.value
				placeholder.value = '服务费:' + charge.value * 100 + '%' + ',最低提现:' +
					minMoney.value * 1 + ',最高提现:' + maxMoney.value * 1
			}
		});
	};
	// 最高提现额度
	const getMaxMoney = () => {
		proxy.$http.get("/app/common/type/153").then(res => {
			if (res.code == 0) {
				maxMoney.value = res.data.value
				placeholder.value = '服务费:' + charge.value * 100 + '%' + ',最低提现:' +
					minMoney.value * 1 + ',最高提现:' + maxMoney.value * 1
			}
		});
	};
	// 金元比例
	const getRatio = () => {
		proxy.$http.get("/app/common/type/154").then(res => {
			if (res.code == 0) {
				ratio.value = res.data.value
				placeholder.value = '服务费:' + charge.value * 100 + '%' + ',最低提现:' +
					minMoney.value * 1 + ',最高提现:' + maxMoney.value * 1
			}
		});
	};
	//提现
	const cashMoney = () => {
		if (!moneyNum.value) {
			uni.showToast({
				icon: 'none',
				title: '请输入提现金额'
			})
			return
		}
		if (moneyNum.value > money.value * 1) {
			uni.showToast({
				icon: 'none',
				title: '您的余额不足'
			})
			return
		}


		if (!zhiFuBao.value || !zhiFuBaoName.value) {
			uni.navigateTo({
				url: '/package/wallet/zhifubao'
			})
			return
		}
		sp.value = (moneyNum.value * charge.value).toFixed(2)
		uni.showModal({
			title: '提示',
			content: '本次提现' + moneyNum.value + '元，服务费' + sp.value + '元，是否确认提现？',
			success: function(res) {
				if (res.confirm) {
					proxy.$http.get("/app/cash/cashMoney", {
						money: moneyNum.value
					}).then(res => {
						if (res.code == 0) {
							uni.showToast({
								icon: 'none',
								title: res.msg
							})
							moneyNum.value = ''
						} else {
							uni.showToast({
								icon: 'none',
								title: res.msg
							})
						}
						getMoney();
					});
				} else if (res.cancel) {
					console.log('用户点击取消');
				}
			}
		});
	};
</script>

<style>
	.bg {
		background-color: #FFFFFF;
	}

	.btn {
		width: 100%;
		height: 88upx;
		background: #01C3C5;
		border-radius: 44upx;
		text-align: center;
		line-height: 88upx;
		margin-top: 40upx;
		font-size: 28upx;
		color: #FFF;
	}
</style>