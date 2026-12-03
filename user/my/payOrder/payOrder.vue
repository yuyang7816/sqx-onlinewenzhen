<template>
	<view>
		<!-- 地址 -->
		<view class="address flex align-center justify-center">
			<view @click="selectAddress" class="address-box flex align-center justify-between">
				<view class="address-box-l flex align-center">
					<image src="/static/image/my/addressIcon.png" mode="aspectFill"></image>
					<view v-if="checkEmpty() == false" class="address-box-l-info">
						<view class="address-box-l-info-name">
							<text>{{defaultAddressInfo.consignee}}</text>
							<text>{{defaultAddressInfo.mobile}}</text>
						</view>
						<view class="address-box-l-info-address">
							{{defaultAddressInfo.provinces}}
						</view>
					</view>
					<view v-else class="address-box-l-info">
						<view class="address-box-l-info-address">
							请选择地址
						</view>
					</view>
				</view>
				<up-icon name="arrow-right" color="#333333" size="18"></up-icon>
			</view>
		</view>
		<!-- 商品列表 -->
		<view class="list flex align-center justify-center">
			<view class="list-box">
				<up-checkbox-group v-model="checkboxValue" placement="column" @change="checkboxChange">
					<view class="list-box-item flex align-center justify-between" v-for="(item,index) in shopList"
						:key="index">
						<view class="list-box-item-l flex align-center">
							<up-checkbox activeColor="#01C3C5" :name="index">
							</up-checkbox>
							<image :src="item.coverImg" mode="aspectFill"></image>
						</view>
						<view class="list-box-item-r">
							<view class="list-box-item-r-title">
								{{item.title}}
							</view>
							<view class="list-box-item-r-buyReason">
								{{item.buyReason}}
							</view>
							<view class="list-box-item-r-num">
								数量：{{item.num}}
								<!-- <up-number-box disabledInput button-size="22" v-model="item.num"
									@change="valChange(item)"></up-number-box> -->
							</view>
							<view class="list-box-item-r-price">
								¥{{item.zongPrice}}
							</view>
						</view>
					</view>
				</up-checkbox-group>
			</view>
		</view>
		<!-- 底部按钮 -->
		<view class="submit flex align-center justify-center">
			<view class="submit-box flex align-center justify-between">
				<view class="submit-box-l flex align-center">
					<view class="flex align-center">
						<up-checkbox @change="allChange" usedAlone label="全选" activeColor="#01C3C5"
							v-model:checked="allChecked">
						</up-checkbox>
					</view>
					<view class="submit-box-l-price">
						¥{{computedPrice}}
					</view>
				</view>
				<view class="submit-box-r" @click="goPay">
					立即购买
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
					确定支付
				</view>
			</view>
		</up-popup>
	</view>
</template>

<script setup>
	import {
		ref,
		reactive,
		getCurrentInstance,
		nextTick,
		computed
	} from 'vue';
	import {
		onLoad,
		onShow
	} from '@dcloudio/uni-app';
	const {
		proxy
	} = getCurrentInstance();
	//医生id
	const riderUserId = ref('');
	//药品列表id
	const idList = reactive([]);
	//药品列表
	const medicineList = reactive([]);
	const shopList = reactive([]);
	const checkboxValue = reactive([]);
	//是否全选
	const allChecked = ref(false);
	//默认地址
	const defaultAddressInfo = reactive({});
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
	//计算总价
	const computedPrice = computed(() => {
		let price = 0;
		checkboxValue.map(item => {
			if (shopList[item]) {
				price = (Number(shopList[item].zongPrice) + Number(price)).toFixed(2)
			}
		})
		return price;
	});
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
		let target = navigator.userAgent.toLowerCase();
		let isWeixin = (/micromessenger/.test(target)) ? true : false;
		payList.splice(0, payList.length);
		if (isWeixin) {
			payAway.value = 1;
			let data = [{
				name: '微信支付',
				icon: '/static/image/pay/WeChatPay.png',
				id: 1
			}]
			payList.splice(0, payList.length, ...data)
		} else {
			payAway.value = 2;
			let data = [{
				name: '支付宝支付',
				icon: '/static/image/pay/AlipayPayment.png',
				id: 2
			}]
			payList.splice(0, payList.length, ...data)
		}
		// #endif
		getDefaultAddress();
		if (option.infos) {
			let infos = JSON.parse(option.infos)
			riderUserId.value = infos.riderUserId;
			medicineList.splice(0, medicineList.length, ...infos.idList);
			// console.log(medicineList)
			let ids = []
			infos.idList.map(item => {
				if (item.goodsId) {
					ids.push(item.goodsId)
				}
			})
			idList.splice(0, idList.length, ...ids)
			getShopList();
		} else {
			uni.showModal({
				title: '提示',
				content: '药品错误，请重试',
				showCancel: false,
				confirmColor: '#01C3C5',
				confirmText: '确认',
				success() {
					uni.navigateBack()
				}
			})
		}
	});
	onShow(() => {
		uni.$once('EditAddress', info => {
			console.log(info)
			Object.assign(defaultAddressInfo, info)
		})
	});
	//支付
	const submitOrderPay = () => {
		let data = {
			addressId: defaultAddressInfo.id, //地址id
			doctorId: riderUserId.value, //医生id
			amount: computedPrice.value, //总价个
			userId: uni.getStorageSync('userId'), //userid
			selfOrdersList: []
		}
		checkboxValue.map((item, index) => {
			let obj = {
				skuId: shopList[item].guige.skuId, //规格id
				number: shopList[item].num, //商品数量
				goodsId: shopList[item].id,
				price: shopList[item].guige.price
			}
			data.selfOrdersList.push(obj)
		})
		if (payAway.value == 1) { //微信
			// #ifdef H5
			data.tradeType = 4;
			// #endif
			// #ifdef APP
			data.tradeType = 1;
			// #endif
			// #ifdef MP-WEIXIN
			data.tradeType = 3;
			// #endif
			uni.showLoading({
				title: '支付中...'
			})
			proxy.$http.postJson('/app/pay/prescriptionPay', data).then(res => {
				if (res.status == 0) {
					// #ifdef APP
					isCheckPay(res.status, 'wxpay', JSON.stringify(res.data));
					// #endif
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
							uni.redirectTo({
								url: '/my/pages/zysc/my/myList'
							})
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
					// #ifdef H5
					let ua = navigator.userAgent.toLowerCase();
					if (ua.indexOf('micromessenger') !== -1) {
						callPay(res.data);
					}
					// #endif
				} else {
					uni.hideLoading()
					uni.showToast({
						title: res.msg,
						icon: 'none'
					})
				}
			})

		} else { //支付宝
			// #ifdef H5
			data.tradeType = 4;
			// #endif
			// #ifdef APP
			data.tradeType = 1;
			// #endif
			uni.showLoading({
				title: '支付中...'
			})
			proxy.$http.postJson('/app/pay/prescriptionPay', data).then(res => {
				if (res.status == 0) {
					// #ifdef H5
					const div = document.createElement('div')
					div.innerHTML = res.data
					document.body.appendChild(div)
					document.forms[0].submit()
					// #endif
					// #ifdef APP
					isCheckPay(res.status, 'alipay', res.data);
					// #endif
				} else {
					uni.hideLoading()
					uni.showToast({
						title: res.msg,
						icon: 'none'
					})
				}
			})
		}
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
				uni.redirectTo({
					url: '/my/pages/zysc/my/myList'
				})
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
					uni.redirectTo({
						url: '/my/pages/zysc/my/myList'
					})
				} else {
					uni.hideLoading();
				}
				WeixinJSBridge.log(response.err_msg);
			}
		);
	};

	//关闭支付弹窗
	const closePay = () => {
		showPay.value = false
	};
	//去选择地址
	const selectAddress = () => {
		uni.navigateTo({
			url: '/my/pages/zysc/my/myaddress'
		})
	};
	//判断对象是否为空
	const checkEmpty = () => {
		// 使用 Object.keys() 判断对象是否为空
		return Object.keys(defaultAddressInfo).length === 0;
	};
	//获取默认地址
	const getDefaultAddress = () => {
		let data = {
			userId: uni.getStorageSync('userId')
		}
		proxy.$http.getT('/app/address/findDefaultByUserId', data).then(res => {
			if (res.status == 0) {
				if (res.data.id) {
					Object.assign(defaultAddressInfo, res.data)
				}
			}
		})
	};
	//立即购买
	const goPay = () => {
		if (checkEmpty() == true) {
			uni.showToast({
				title: '请选择地址',
				icon: 'none'
			})
			return
		}
		if (checkboxValue.length == 0) {
			uni.showToast({
				title: '请选择药品',
				icon: 'none'
			})
			return
		}
		showPay.value = true;
	};
	//数量改变回掉
	const valChange = async (item) => {
		await nextTick(() => {
			item.zongPrice = item.price * item.num
		})
	};
	const allChange = (e) => {
		if (e) { //全选
			let arr = [];
			shopList.map((item, index) => {
				arr.push(index)
			})
			checkboxValue.splice(0, checkboxValue.length, ...arr)
		} else { //取消全选
			checkboxValue.splice(0, checkboxValue.length)
		}
	};
	//复选框回掉
	const checkboxChange = (e) => {
		checkboxValue.splice(0, checkboxValue.length, ...e)
		if (e.length == shopList.length) {
			allChecked.value = true
		} else {
			allChecked.value = false
		}
	};
	const getShopList = () => {
		let data = {
			idList: idList
		}
		proxy.$http.getT('/app/goodss/findByIdList', data).then(res => {
			if (res.status == 0) {
				// medicineList
				medicineList.map((item, index) => {
					res.data.map((ite, ind) => {
						if (item.goodsId === ite.id) {
							ite.num = item.number;
							ite.zongPrice = ((item.price) * (item.number))
								.toFixed(2);
							ite.skuId = item.skuId;
							ite.guige = item
						}
					})
				})
				// res.data.map((item, index) => {
				// 	item.num = medicineList[index].number;
				// 	item.zongPrice = ((medicineList[index].price) * (medicineList[index].number))
				// 		.toFixed(2);
				// 	item.skuId = medicineList[index].skuId;
				// })
				// console.log(res.data)
				// item.price
				shopList.splice(0, shopList.length, ...res.data)
			}
		})
	};
</script>

<style lang="scss">
	.address {
		width: 100%;
		height: auto;
		margin-top: 20rpx;

		.address-box {
			width: calc(686rpx - 40rpx);
			height: 100%;
			background-color: #ffffff;
			border-radius: 16rpx;
			padding: 20rpx;
		}

		.address-box-l {
			image {
				width: 60rpx;
				height: 60rpx;
				border-radius: 50%;
			}

			.address-box-l-info {
				width: 500rpx;
				margin-left: 20rpx;

			}

			.address-box-l-info-name {
				text:nth-of-type(1) {
					font-size: 32rpx;
					color: #333333;
					font-weight: bold;
				}

				text:nth-of-type(2) {
					color: #999999;
					font-size: 28rpx;
					margin-left: 20rpx;
				}
			}

			.address-box-l-info-address {
				font-size: 30rpx;
				color: #333333;
			}
		}
	}

	.list {
		width: 100%;
		height: auto;

		.list-box {
			width: 686rpx;
			height: 100%;
		}

		.list-box-item {
			width: calc(100% - 40rpx);
			height: auto;
			padding: 20rpx;
			background-color: #ffffff;
			border-radius: 16rpx;
			margin-top: 20rpx;

			image {
				width: 180rpx;
				height: 180rpx;
				border-radius: 16rpx;
				margin-left: 10rpx;
			}

			.list-box-item-r {
				width: calc(100% - 190rpx - 20rpx - 50rpx);
				height: auto;

				.list-box-item-r-title {
					font-weight: bold;
					font-size: 26rpx;
				}

				.list-box-item-r-buyReason {
					color: #999999;
					font-size: 24rpx;
					margin-top: 10rpx;
				}

				.list-box-item-r-num {
					margin-top: 10rpx;
				}

				.list-box-item-r-price {
					margin-top: 10rpx;
					color: red;
					font-weight: bold;
					font-size: 26rpx;
				}
			}
		}
	}

	.submit {
		width: 100%;
		height: 100rpx;
		background-color: #ffffff;
		position: fixed;
		bottom: 0;
		left: 0;
		z-index: 100;

		.submit-box {
			width: 686rpx;
			height: auto;
		}

		.submit-box-l-price {
			margin-left: 20rpx;
			color: red;
			font-weight: bold;
			font-size: 32rpx;
		}

		.submit-box-r {
			background: #01C3C5;
			color: #ffffff;
			padding: 14rpx 100rpx;
			border-radius: 40rpx;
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