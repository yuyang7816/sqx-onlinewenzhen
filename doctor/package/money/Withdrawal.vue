<template>
	<view>
		<!-- 提现类型 -->
		<view class="moneyType flex align-center justify-center">
			<view @click="showType = true" class="moneyType-box flex align-center justify-between">
				<view class="moneyType-box-l flex align-center">
					提现至：
					<view v-if="moneyCur == 2" class="moneyType-box-ls flex align-center">
						<image src="../../static/image/money/wechat.png" mode="aspectFill"></image>
						微信提现
					</view>
					<view v-if="moneyCur == 1" class="moneyType-box-ls flex align-center">
						<image src="../../static/image/money/alipay.png" mode="aspectFill"></image>
						支付宝提现
					</view>
				</view>
				<up-icon name="arrow-right" color="#333333" size="18"></up-icon>
			</view>
		</view>
		<!-- 提现 -->
		<view class="money flex align-center justify-center">
			<view class="money-box">
				<view class="money-box-title">
					请输入提现金额
				</view>
				<view class="money-box-money flex align-center">
					<text>¥</text>
					<up-input fontSize="20px" placeholder="请输入提现金额" border="none" v-model="money"></up-input>
				</view>
				<view class="money-box-tips flex align-center justify-between">
					<view class="money-box-tips-l flex align-center">
						账户余额:
						<text>{{formatMoney(currAmount)}}</text>
						<text>元</text>
					</view>
					<view class="money-box-tips-r" @click="allTx()">
						全部提现
					</view>
				</view>
			</view>
		</view>
		<view class="tools flex align-center justify-center">
			<view class="tools-box flex align-center justify-around">
				<view @click="goNav('/package/money/zhifubao')" class="tools-box-item flex align-center">
					提现账号
					<up-icon name="arrow-right" style="margin-left: 4rpx;" color="#999999" size="14"></up-icon>
				</view>
				<view @click="showWxImg = true" class="tools-box-item flex align-center">
					微信收款码
					<up-icon name="arrow-right" style="margin-left: 4rpx;" color="#999999" size="14"></up-icon>
				</view>
			</view>
		</view>
		<view class="submit flex align-center justify-center">
			<view @click="cashMoney()" class="submit-box flex align-center justify-center">
				确认提现
			</view>
		</view>

		<up-popup :show="showType" @close="close" mode="bottom" closeable round="24">
			<view class="showType-title">
				提现类型
			</view>
			<up-radio-group style="width: 100%;" v-model="moneyCur">
				<view class="showType-list">
					<view @click="moneyCur = item.id" class="showType-list-item flex align-center justify-between"
						v-for="(item,index) in moneyType" :key="index">
						<view class="showType-list-item-l flex align-center">
							<image :src="item.icon" mode="aspectFill"></image>
							{{item.name}}
						</view>
						<up-radio activeColor="#01C3C5" size="20" :name="item.id"></up-radio>
					</view>
				</view>
			</up-radio-group>
			<view class="showType-btn flex align-center justify-center">
				<view @click="close()" class="showType-btns flex align-center justify-center">
					确认
				</view>
			</view>
		</up-popup>
		<!-- 微信提现码 -->
		<up-popup :show="showWxImg" @close="closeWxImg" mode="bottom" closeable round="24">
			<view class="showWxImg-title">
				微信提现码
			</view>
			<view class="showWxImg-img flex align-center justify-center">
				<image @click="upLoudImg" :src="wxImg?wxImg:'/package/static/images/money/erweima.png'" mode="widthFix">
				</image>
			</view>
		</up-popup>
	</view>
</template>

<script setup>
	import config from '../../common/config.js'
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
	const showType = ref(false)
	const moneyCur = ref(1); //1:支付宝 2:微信
	const moneyType = reactive([{
			name: '支付宝提现',
			icon: '../../static/image/money/alipay.png',
			id: 1
		},
		{
			name: '微信提现',
			icon: '../../static/image/money/wechat.png',
			id: 2
		}
	]);
	//提现金额
	const money = ref('');
	//是否显示提现码弹窗
	const showWxImg = ref(false);
	const wxImg = ref(''); //微信提现二维码
	//支付宝账号
	const zhiFuBao = ref('');
	//支付宝名称
	const zhiFuBaoName = ref('');
	//可提现金额
	const currAmount = ref(0);
	//提现手续费
	const serverMoney = ref(0);
	//最小提现金额
	const minMoney = ref(0);
	//最大提现金额
	const maxMoney = ref(0);
	onShow(() => {
		getUserInfo();
		getMoneyCash();
		getMoneyPage();
	});
	//确认提现
	const cashMoney = () => {
		if (!money.value) {
			uni.showToast({
				title: '请输入提现金额',
				icon: 'none'
			})
			return
		}
		if (Number(money.value) <= 0) {
			uni.showToast({
				title: '提现金额必须大于0',
				icon: 'none'
			})
			return
		}
		if (Number(money.value) > Number(currAmount.value)) {
			uni.showToast({
				title: '可提现金额不足',
				icon: 'none'
			})
			return
		}
		if (Number(money.value) < Number(minMoney.value)) {
			uni.showToast({
				title: '最小提现金额为' + minMoney.value,
				icon: 'none'
			})
			return
		}
		if (Number(money.value) > Number(maxMoney.value)) {
			uni.showToast({
				title: '最大提现金额为' + maxMoney.value,
				icon: 'none'
			})
			return
		}
		if (moneyCur.value == 1) { //支付宝提现
			if (!zhiFuBao.value || !zhiFuBaoName.value) {
				uni.showModal({
					title: '提示',
					content: '支付宝提现，需要先绑定提现账号!',
					confirmColor: '#01C3C5',
					confirmText: '去绑定',
					complete(ret) {
						if (ret.confirm) {
							uni.navigateTo({
								url: '/package/money/zhifubao'
							})
						}
					}
				})
				return
			}
		}
		if (moneyCur.value == 2) { //微信提现
			if (!wxImg.value) {
				showWxImg.value = true
				return
			}
		}
		uni.showModal({
			title: '提示',
			content: '提现金额为' + money.value + '元，手续费为' + (money.value * serverMoney.value) + '元，实际扣除金额为' + (
				Number(money.value) + (money.value * serverMoney.value)) + '元，是否确认提现？',
			confirmColor: '#01C3C5',
			confirmText: '确认提现',
			success(ret) {
				if (ret.confirm) {
					let data = {
						money: money.value,
						classify: moneyCur.value
					}
					uni.showLoading({
						title: '提现中...'
					})
					proxy.$http.getT('/app/cash/doctorCashMoney', data).then(res => {
						if (res.code == 0) {
							uni.hideLoading()
							uni.showToast({
								title: '已提交提现申请',
								icon: 'none'
							})
							getMoneyCash();
						} else {
							uni.hideLoading()
							uni.showToast({
								title: res.msg,
								icon: 'none'
							})
						}
					})
				}
			}
		})

	};
	//获取提现配置
	const getMoneyPage = () => {
		//提现手续费
		proxy.$http.get('/app/common/type/152').then(res => {
			if (res.code == 0) {
				if (res.data.value) {
					serverMoney.value = res.data.value;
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
	//全部提现
	const allTx = () => {
		money.value = currAmount.value;
	};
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
				//可提现金额
				currAmount.value = res.data.currAmount;
			}
		})
	};
	const upLoudImg = () => {
		uni.chooseImage({
			count: 1,
			success(ret) {
				uni.showLoading({
					title: '上传中...'
				});
				uni.uploadFile({
					// url: 'https://peizhen.xianmaxiong.com/sqx_fast/alioss/upload', //真实的接口地址
					url: config.APIHOST + '/alioss/upload',
					filePath: ret.tempFilePaths[0],
					header: {
						token: uni.getStorageSync('token')
					},
					name: 'file',
					success: uploadFileRes => {
						let url = JSON.parse(uploadFileRes.data);
						console.log(url)
						if (url.code == 0) {
							// wxImg.value = url.data
							setWxImg(url.data);
						} else {
							uni.hideLoading();
							uni.showToast({
								title: url.msg,
								icon: 'none'
							})
						}
					},
					fail() {
						uni.hideLoading()
						uni.showToast({
							title: '上传失败，请重试',
							icon: 'none'
						})
					}
				});
			},
			fail() {
				uni.showToast({
					title: '上传失败，请重试',
					icon: 'none'
				})
			}
		})
	};
	//更新微信收款码
	const setWxImg = (wxImg) => {
		let data = {
			wxImg: wxImg
		}
		proxy.$http.postJson('/app/user/updateUser', data).then(res => {
			if (res.code === 0) {
				uni.hideLoading();
				getUserInfo();
				uni.showToast({
					title: '已更新',
					icon: 'none',
					complete() {
						setTimeout(function() {
							closeWxImg();
						}, 1000)
					}
				})
			} else {
				uni.hideLoading();
				uni.showToast({
					title: res.msg,
					icon: 'none'
				})
			}
		});
	};
	//获取账号与提现码信息
	const getUserInfo = () => {
		proxy.$http.getT('/app/user/selectUserById').then(res => {
			if (res.code == 0) {
				if (res.data.zhiFuBao) {
					zhiFuBao.value = res.data.zhiFuBao
				}
				if (res.data.zhiFuBaoName) {
					zhiFuBaoName.value = res.data.zhiFuBaoName
				}
				if (res.data.wxImg) {
					wxImg.value = res.data.wxImg
				}
			}
		})
	};
	const close = () => {
		showType.value = false
	};
	const goNav = (url) => {
		uni.navigateTo({
			url: url
		})
	};
	//关闭微信提现码
	const closeWxImg = () => {
		showWxImg.value = false
	};
</script>

<style lang="scss">
	.moneyType {
		width: 100%;
		height: 116rpx;
		margin-top: 20rpx;
		background-color: #ffffff;

		.moneyType-box {
			width: 686rpx;
			height: auto;
		}

		.moneyType-box-l {
			color: #333333;
			font-size: 28rpx;
			font-weight: bold;
		}

		.moneyType-box-ls {
			color: #333333;
			font-size: 28rpx;
			font-weight: bold;
			margin-left: 20rpx;

			image {
				width: 40rpx;
				height: 40rpx;
				border-radius: 8rpx;
				margin-right: 12rpx;
			}
		}
	}

	.money {
		width: 100%;
		height: auto;
		background-color: #ffffff;
		margin-top: 20rpx;

		.money-box {
			width: calc(686rpx - 60rpx);
			height: 100%;
			padding: 40rpx 30rpx;
		}

		.money-box-title {
			color: #333333;
			font-size: 28rpx;
			font-weight: bold;
			margin-top: 40rpx;
		}

		.money-box-money {
			margin-top: 58rpx;
			padding-bottom: 24rpx;
			border-bottom: 1px solid #E6E6E6;

			text {
				font-size: 28rpx;
				color: #333333;
				font-weight: bold;
				margin-right: 20rpx;
			}
		}

		.money-box-tips {
			margin-top: 20rpx;

			.money-box-tips-l {
				color: #666666;
				font-size: 26rpx;

				text:nth-of-type(1) {
					color: #01C3C5;
					font-size: 34rpx;
					padding-bottom: 4rpx;
					padding-left: 10rpx;
				}

				text:nth-of-type(2) {
					color: #01C3C5;
				}
			}

			.money-box-tips-r {
				color: #01C3C5;
				border: 1px solid #01C3C5;
				border-radius: 40rpx;
				font-size: 24rpx;
				padding: 10rpx 30rpx;
			}
		}
	}

	.submit {
		width: 100%;
		height: auto;
		margin-top: 58rpx;

		.submit-box {
			width: 686rpx;
			height: 80rpx;
			border-radius: 40rpx;
			background-color: #01C3C5;
			color: #ffffff;
			font-size: 28rpx;
			font-weight: bold;
		}
	}

	.tools {
		width: 100%;
		margin-top: 20rpx;

		.tools-box {
			width: 686rpx;
		}

		.tools-box-item {
			color: #999999;
		}
	}

	.showType-title {
		width: 100%;
		text-align: center;
		color: #333333;
		font-size: 30rpx;
		margin-top: 30rpx;
		font-weight: bold;
	}

	.showType-list {
		width: 100%;
		padding: 40rpx 30rpx 20rpx 30rpx;

		.showType-list-item {
			width: 100%;
			margin-bottom: 30rpx;

			.showType-list-item-l {
				font-size: 28rpx;
				color: #333333;
				font-weight: bold;

				image {
					width: 70rpx;
					height: 70rpx;
					border-radius: 8rpx;
					margin-right: 20rpx;
				}
			}
		}
	}

	.showType-btn {
		width: 100%;
		padding-bottom: 60rpx;

		.showType-btns {
			width: 686rpx;
			height: 80rpx;
			background-color: #01C3C5;
			border-radius: 40rpx;
			color: #ffffff;
			font-weight: bold;
			font-size: 28rpx;
		}
	}

	.showWxImg-title {
		width: 100%;
		text-align: center;
		color: #333333;
		font-size: 30rpx;
		margin-top: 30rpx;
		font-weight: bold;
	}

	.showWxImg-img {
		width: 100%;
		height: auto;
		padding: 40rpx 0;

		image {
			width: 500rpx;
		}
	}
</style>