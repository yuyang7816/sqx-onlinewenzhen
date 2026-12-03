<template>
	<view>
		<view class="topTitle flex align-center justify-center">
			<image class="topTitle-bg" src="../static/images/vip/topBg.png" mode=""></image>
			<view class="topTitle-box flex align-center">
				<image src="../static/images/vip/vipTitle.png" mode=""></image>
				<text>开通会员</text>
			</view>
		</view>
		<!-- 价格 -->
		<view class="flex align-center justify-end" style="width: 100%;margin-top: 38rpx;">
			<scroll-view class="scroll-view_H" scroll-x="true">
				<view class="priceInfo" v-for="(item,index) in vipTypeList.value" :key="index">
					<view class="flex align-center justify-center">
						<view class="priceInfo-box">
							<view class="priceInfo-box-title flex align-center justify-center">
								限时特惠
							</view>
							<view class="priceInfo-box-money flex align-center justify-between">
								<view class="priceInfo-box-money-l">
									<text>¥</text>
									<text>{{item.money}}</text>
									<text>{{item.oldMoney}}</text>
								</view>
								<view @click="openVip(item)"
									class="priceInfo-box-money-r flex align-center justify-center">
									立即开通
								</view>
							</view>
							<view class="priceInfo-box-txt">
								有效期{{item.vipMonthCount * 30}}天，会员可享受丰富特权。
							</view>
						</view>
					</view>
				</view>
			</scroll-view>
		</view>
		<!-- 协议 -->
		<view class="xieyi flex align-center justify-center">
			<view class="xieyi-box flex align-center">
				<up-checkbox-group @change="checkedXy = !checkedXy">
					<up-checkbox activeColor="#2F2927" shape="circle" v-model:checked="checkedXy">
					</up-checkbox>
				</up-checkbox-group>
				<view @click.stop.prevent="checkedXy = !checkedXy">
					开通前请阅读<text @tap.stop.prevent="goNav('/package/setting/vipAgreement')">《会员开通协议》</text>
				</view>
			</view>
		</view>
		<!-- 标题 -->
		<view class="title flex align-center justify-center">
			<view class="title-box flex align-center justify-center">
				<view class="title-box-l">

				</view>
				<view class="title-box-t">
					会员特权
				</view>
				<view class="title-box-r">

				</view>
			</view>
		</view>
		<view class="privilegeList flex align-center justify-center">
			<view class="privilegeList-box flex align-center justify-between flex-wrap">
				<view class="privilegeList-box-item flex align-center justify-center"
					v-for="(item,index) in privilegeList" :key="index">
					<image :src="item.icon?item.icon:'/static/logo.png'" mode="aspectFill"></image>
					<text>{{item.name}}</text>
					<text>{{item.remark}}</text>
				</view>
			</view>
		</view>
		<!-- 支付选择弹窗 -->
		<up-popup :show="showPay" @close="closePay" mode="bottom" :round="14" closeable>
			<view class="showPay">
				<view class="showPay-title">
					支付方式
				</view>
				<up-radio-group activeColor="#01C3C5" :size="24" v-model="payAway" placement="row">
					<view class="showPay-contont flex align-center justify-between">
						<view class="showPay-contont-item flex align-center" v-for="(item, index) in payList"
							:key="index">
							<up-radio :name="item.id">
							</up-radio>
							<image @click="selectPay(index)" :src="item.icon" mode="aspectFill"></image>
							<text @click="selectPay(index)" class="showPay-contont-item-txt">{{item.name}}</text>
						</view>
					</view>
				</up-radio-group>
				<view @click="submitOrderPay()" class="showPay-btn flex align-center justify-center">
					确定
				</view>
			</view>
		</up-popup>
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
	} = getCurrentInstance()
	const checkedXy = ref(false);
	const privilegeList = reactive([]);
	const vipTypeList = reactive([]); //会员类型
	//是否显示支付弹窗
	const showPay = ref(false);
	//选择的支付方式
	const payAway = ref(1);
	//支付方式列表
	const payList = reactive([{
		name: '微信支付',
		icon: '/static/image/pay/WeChatPay.png',
		id: 1
	}, {
		name: '支付宝支付',
		icon: '/static/image/pay/AlipayPayment.png',
		id: 2
	}]);
	//选中的会员id
	const vipid = ref('');
	onLoad(option => {
		// #ifdef MP-WEIXIN
		payList.splice(0, payList.length);
		payAway.value = 1;
		let data = [{
			name: '微信支付',
			icon: '/static/image/pay/WeChatPay.png',
			id: 1
		}]
		payList.splice(0, payList.length, ...data)
		// #endif
		// #ifdef H5
		let ua = navigator.userAgent.toLowerCase();
		if (ua.indexOf('micromessenger') !== -1) {
			payList.splice(0, payList.length);
			let arr = [{
				name: '微信支付',
				icon: '/static/image/pay/WeChatPay.png',
				id: 1
			}]
			payList.splice(0, payList.length, ...arr)
			payAway.value = 1
		} else {
			payList.splice(0, payList.length);
			let arr = [{
				name: '支付宝支付',
				icon: '/static/image/pay/AlipayPayment.png',
				id: 2
			}]
			payList.splice(0, payList.length, ...arr)
			payAway.value = 2
		}
		// #endif


		getVipTypeList();
		getVipPrivilegeList();
	});
	const goNav = (url) => {
		uni.navigateTo({
			url: url
		})
	};
	//确认支付会员
	const submitOrderPay = () => {
		let data = {
			id: vipid.value
		}
		if (payAway.value == 1) { //微信支付
			// #ifdef H5
			data.classify = 3
			// #endif
			// #ifdef APP
			data.classify = 1
			// #endif
			// #ifdef MP-WEIXIN
			data.classify = 2
			// #endif
		}
		if (payAway.value == 2) { //支付宝支付
			// #ifdef H5
			data.classify = 5
			// #endif
			// #ifdef APP
			data.classify = 4
			// #endif
		}
		proxy.$http.postT('/app/vipDetails/userBuyVip', data).then(res => {
			if (res.code == 0) {
				if (payAway.value == 1) { //微信支付
					// #ifdef MP-WEIXIN
					uni.requestPayment({
						provider: 'wxpay',
						timeStamp: res.data.timestamp,
						nonceStr: res.data.noncestr,
						package: res.data.package,
						signType: res.data.signType,
						paySign: res.data.sign,
						success: function(suc) {
							console.log('success:' + JSON.stringify(suc));
							uni.hideLoading()
							uni.showToast({
								title: '支付成功',
								icon: 'success'
							})
							setTimeout(() => {
								uni.navigateBack()
							}, 1000)
						},
						fail: function(err) {
							console.log('fail:' + JSON.stringify(err));
							uni.hideLoading()
							uni.showToast({
								title: '支付失败',
								icon: 'none'
							})
						}
					});
					// #endif
					// #ifdef APP
					isCheckPay(res.code, 'wxpay', JSON.stringify(res.data));
					// #endif
					// #ifdef H5
					let ua = navigator.userAgent.toLowerCase();
					if (ua.indexOf('micromessenger') !== -1) {
						callPay(res.data);
					}
					// #endif
				} else { //支付宝支付
					// #ifdef H5
					const div = document.createElement('div')
					div.innerHTML = res.data
					document.body.appendChild(div)
					document.forms[0].submit()
					// #endif
					// #ifdef APP
					isCheckPay(res.code, 'alipay', res.data);
					// #endif
				}
			} else {
				uni.showToast({
					title: res.msg,
					icon: 'none'
				})
			}
		})
	};
	const isCheckPay = (status, name, order) => {
		if (status == 0) {
			setPayment(name, order);
		} else {
			uni.hideLoading();
			uni.showToast({
				title: '支付信息有误',
				icon: 'none'
			});
		}
	};
	const setPayment = (name, order) => {
		console.log('*-*-*')
		uni.requestPayment({
			provider: name,
			orderInfo: order, //微信、支付宝订单数据
			success: function(res) {
				console.log(res)
				uni.hideLoading();
				uni.showLoading({
					title: '支付成功'
				});
				setTimeout(() => {
					uni.navigateBack()
				}, 1000)
			},
			fail: function(err) {
				console.log(err)
				uni.hideLoading();
			},
			complete() {
				uni.hideLoading();
			}
		});
	};
	const callPay = (response) => {
		if (typeof WeixinJSBridge === "undefined") {
			if (document.addEventListener) {
				document.addEventListener('WeixinJSBridgeReady', onBridgeReady(response), false);
			} else if (document.attachEvent) {
				document.attachEvent('WeixinJSBridgeReady', onBridgeReady(response));
				document.attachEvent('onWeixinJSBridgeReady', onBridgeReady(response));
			}
		} else {
			onBridgeReady(response);
		}
	};
	const onBridgeReady = (response) => {
		if (!response.package) {
			return;
		}
		console.log(response, '++++++++')
		WeixinJSBridge.invoke(
			'getBrandWCPayRequest', {
				"appId": response.appid, //公众号名称，由商户传入
				"timeStamp": response.timestamp, //时间戳，自1970年以来的秒数
				"nonceStr": response.noncestr, //随机串
				"package": response.package,
				"signType": response.signType, //微信签名方式：
				"paySign": response.sign //微信签名
			},
			function(res) {
				console.log(res, '/*-/*-/*-')
				if (res.err_msg === "get_brand_wcpay_request:ok") {
					// 使用以上方式判断前端返回,微信团队郑重提示：
					//res.err_msg将在用户支付成功后返回ok，但并不保证它绝对可靠。
					uni.hideLoading();
					uni.showLoading({
						title: '支付成功'
					});
					setTimeout(() => {
						uni.navigateBack()
					}, 1000)
				} else {
					uni.hideLoading();
				}
				WeixinJSBridge.log(response.err_msg);
			}
		);
	}
	//开通会员
	const openVip = (item) => {
		if (!checkedXy.value) {
			uni.showToast({
				title: '请阅读并同意《会员开通协议》',
				icon: 'none'
			})
			return
		}
		vipid.value = item.id;
		showPay.value = true;
	};
	const selectPay = (index) => {
		payAway.value = payList[index].id
	};
	//关闭支付弹窗
	const closePay = () => {
		showPay.value = false
	};
	//获取会员类型
	const getVipTypeList = () => {
		let data = {
			isEnable: 1
		}
		proxy.$http.get('/app/vipDetails/getVipDetailsList', data).then(res => {
			if (res.code == 0) {
				vipTypeList.value = res.data.records
			}
		})
	};
	//回去会员特权
	const getVipPrivilegeList = () => {
		let data = {
			type: 1, //1:用户特权 2:医生特权
		}
		proxy.$http.postJson('/app/vipPrivilege/list', data).then(res => {
			if (res.code == 0) {
				privilegeList.splice(0, privilegeList.length, ...res.data)
			}
		})
	};
</script>

<style lang="scss">
	.topTitle {
		width: 100%;
		height: 122rpx;
		position: relative;

		.topTitle-bg {
			width: 100%;
			height: 100%;
		}

		.topTitle-box {
			width: 686rpx;
			height: auto;
			position: absolute;
			top: 50%;
			left: 50%;
			transform: translate(-50%, -50%);

			image {
				width: 94rpx;
				height: 30rpx;
			}

			text {
				margin-left: 20rpx;
				font-weight: 800;
				font-size: 38rpx;
				color: #333333;
				background: linear-gradient(-7deg, #FFE59C 0%, #FDF1CB 100%);
				-webkit-background-clip: text;
				-webkit-text-fill-color: transparent;
			}
		}
	}

	.scroll-view_H {
		width: 718rpx;
		// margin-top: 38rpx;
		white-space: nowrap;
	}

	.priceInfo {
		width: 646rpx;
		height: auto;
		display: inline-block;
		margin-right: 20rpx;

		.priceInfo-box {
			width: 646rpx;
			height: 100%;
			background: linear-gradient(128deg, #FFF0CC 0%, #FFE8B6 100%);
			border-radius: 32rpx;
		}

		.priceInfo-box-title {
			width: 176rpx;
			height: 64rpx;
			background-color: #323232;
			border-radius: 32rpx 32rpx 32rpx 0rpx;
			color: #F6E5B7;
			font-size: 32rpx;
			font-weight: bold;
		}

		.priceInfo-box-money {
			padding: 0 40rpx;
			margin-top: 10rpx;

			.priceInfo-box-money-l {
				color: #121514;

				text:nth-of-type(1) {
					font-size: 32rpx;
				}

				text:nth-of-type(2) {
					font-size: 66rpx;
					font-weight: bold;
				}

				text:nth-of-type(3) {
					font-size: 28rpx;
					font-weight: bold;
					color: #BBAE98;
					margin-left: 40rpx;
					text-decoration: line-through;
				}
			}

			.priceInfo-box-money-r {
				width: 208rpx;
				height: 76rpx;
				background: linear-gradient(-57deg, #000000 0%, #2F2927 100%);
				border-radius: 38rpx;
				color: #FED7A2;
				font-size: 30rpx;
				font-weight: bold;
			}
		}

		.priceInfo-box-txt {
			// display: block !important;
			// background-color: red;
			// width: 686rpx;
			// word-break: break-all;
			// overflow: hidden;
			white-space: pre-wrap !important;
			color: #837A68;
			font-size: 26rpx;
			margin-top: 30rpx;
			padding: 0 40rpx;
			padding-bottom: 40rpx;
		}
	}

	.xieyi {
		width: 100%;
		height: auto;
		margin-top: 26rpx;

		.xieyi-box {
			width: 686rpx;
			height: 100%;

			view {
				color: #999999;
				font-size: 26rpx;

				text {
					color: #000000;
				}
			}
		}
	}

	.title {
		width: 100%;
		height: auto;
		margin-top: 50rpx;

		.title-box {
			width: auto;
			height: 100%;
		}

		.title-box-l {
			width: 154rpx;
			height: 2rpx;
			background: linear-gradient(to right, #F5F7FF, #84744E);
		}

		.title-box-r {
			width: 154rpx;
			height: 2rpx;
			background: linear-gradient(to right, #84744E, #F5F7FF);
		}


		.title-box-t {
			color: #A79262;
			font-size: 28rpx;
			font-weight: bold;
			margin: 0 10rpx;
		}
	}

	.privilegeList {
		width: 100%;
		height: auto;
		margin-top: 26rpx;

		.privilegeList-box {
			width: 686rpx;
			height: 100%;
		}

		.privilegeList-box-item {
			width: 333rpx;
			height: 214rpx;
			background: linear-gradient(128deg, #FFF0CC 0%, #FFE8B6 100%);
			border-radius: 24rpx;
			margin-bottom: 20rpx;
			flex-direction: column;

			image {
				width: 80rpx;
				height: 80rpx;
				border-radius: 50%;
			}

			text:nth-of-type(1) {
				color: #333333;
				font-weight: bold;
				font-size: 28rpx;
				margin-top: 10rpx;
			}

			text:nth-of-type(2) {
				color: #837A68;
				font-weight: 500;
				font-size: 24rpx;
				margin-top: 10rpx;
			}
		}
	}

	.showPay {
		width: 100%;
		height: auto;
		padding: 0 50rpx;
		padding-bottom: 40rpx;

		.showPay-title {
			width: fit-content;
			color: #333333;
			font-size: 32rpx;
			font-weight: bold;
			margin-top: 20rpx;
		}

		.showPay-contont {
			width: calc(100% - 100rpx);
			margin-top: 70rpx;
		}

		.showPay-contont-item {
			image {
				width: 56rpx;
				height: 56rpx;
				border-radius: 50%;
				margin-left: 10rpx;
			}

			.showPay-contont-item-txt {
				color: #333333;
				font-size: 30rpx;
				margin-left: 20rpx;
			}
		}

		.showPay-btn {
			width: calc(100% - 100rpx);
			height: 88rpx;
			border-radius: 44rpx;
			background-color: #01C3C5;
			color: #ffffff;
			font-size: 32rpx;
			font-weight: bold;
			margin-top: 70rpx;
		}
	}
</style>