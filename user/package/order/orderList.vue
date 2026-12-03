<template>
	<view style="padding-bottom: 40rpx;">
		<!-- #ifdef H5 -->
		<up-sticky bgColor="#F5F7FF" customNavHeight="0">
		<!-- #endif -->
			<!-- #ifndef H5 -->
			<up-sticky bgColor="#F5F7FF">
			<!-- #endif -->
				<view class="filter">
					<up-dropdown active-color="#01C3C5" nactive-color="#666666">
						<up-dropdown-item @change="changeStatus" v-model="status" :title="title"
							:options="options1"></up-dropdown-item>
						<up-dropdown-item @change="changeIdent" v-model="userStatus" :title="titleUser"
							:options="options2"></up-dropdown-item>
					</up-dropdown>
				</view>
			</up-sticky>
			<orderItem :info="item" @handleClick="handleClick" v-for="(item,index) in orderList" :key="index" />
			<up-loadmore :status="loding" v-if="orderList.length>0" />
			<empty contont="暂无医生" v-if="orderList.length == 0" />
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
					<view @click="payOrder()" class="showPay-btn flex align-center justify-center">
						确定
					</view>
				</view>
			</up-popup>
			<!-- 查看处方弹窗 -->
			<up-popup :show="showPres" @close="closePres" mode="center" :round="14">
				<!-- 处方显示组件 -->
				<view class="showPres">
					<prescriptionComp @goPayInfo="goPayInfo" style="margin-top: 0;" :prescription="prescription" />
				</view>

			</up-popup>
	</view>
</template>

<script setup>
	import {
		ref,
		reactive,
		computed,
		getCurrentInstance
	} from 'vue';
	import {
		onLoad,
		onPullDownRefresh,
		onReachBottom
	} from '@dcloudio/uni-app'
	import orderItem from '../components/orderItem/orderItem.vue';
	//引入内容为空组件
	import empty from '@/components/empty/empty.vue';
	import prescriptionComp from '@/components/prescription/prescription.vue';
	const {
		proxy
	} = getCurrentInstance();
	const status = ref(-1);
	const options1 = reactive([{
		label: '全部',
		value: -1,
	}, {
		label: '待支付',
		value: 0,
	}, {
		label: '待接诊',
		value: 1,
	}, {
		label: '问诊中',
		value: 2,
	}, {
		label: '已完成',
		value: 3,
	}, {
		label: '已取消',
		value: 4,
	}]);
	//计算属性问订单状态
	const title = computed(() => {
		let indexs = options1.findIndex(item => item.value === status.value)
		console.log(status.value)
		console.log(indexs)
		if (indexs != -1) {
			return options1[indexs].label;
		} else {
			return options1[0].label;
		}
	});
	const userStatus = ref('');
	const options2 = reactive([{
		label: '全部问诊人',
		value: '',
	}]);
	const titleUser = computed(() => {
		let indexs = options2.findIndex(item => item.value === userStatus.value)
		if (indexs != -1) {
			return options2[indexs].label;
		} else {
			return options2[0].label;
		}
	});
	// 订单列表
	const orderList = reactive([]);
	//分页
	const page = ref(1);
	const pages = ref(1);
	const limit = ref(10)
	//加载状态
	const loding = ref('loadmore');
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
	const indentId = ref('');
	const showPres = ref(false);
	//处方信息
	const prescription = reactive({});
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
		if (option.status) {
			status.value = Number(option.status)
		}
		getOrderList();
		getIndentInfoList()
	});
	onPullDownRefresh(() => {
		page.value = 1;
		getOrderList();
	});
	onReachBottom(() => {
		if (page.value < pages.value) {
			page.value += 1
			status.value = 'loading'
			getOrderList();
		}
	});
	const goPayInfo = (info) => {
		closePres();
		let idList = []
		info.prescriptionMedicineList.map(item => {
			// idList.push(item.goodsId)
			let data = {}
			Object.assign(data, item.goodsInfo);
			idList.push(data)
		})
		let infos = {
			riderUserId: info.riderUserId,
			idList: idList
		}
		uni.navigateTo({
			url: '/my/payOrder/payOrder?infos=' + JSON.stringify(infos)
		})
		// console.log(infos)
	};
	const closePres = () => {
		showPres.value = false;
		indentId.value = '';
	};
	//查询是否开具处方
	const getInfoByIndentId = (riderUserId) => {
		let data = {
			indentId: indentId.value
		}
		proxy.$http.getT('/app/prescription/getInfoByIndentId', data).then(res => {
			if (res.code == 0) {
				if (res.data) {
					let info = res.data;
					if (info.prescriptionMedicineList.length > 0) {
						info.prescriptionMedicineList.map(item => {
							item.goodsInfo = JSON.parse(item.goodsInfo)
						})
					}
					console.log(info)
					info.riderUserId = riderUserId
					Object.assign(prescription, info)
					showPres.value = true;
				}
			}
		})
	};
	//提交支付订单
	const payOrder = () => {
		let data = {
			indentId: indentId.value,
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
			proxy.$http.postT('/app/wxPay/payOrder', data).then(res => {
				if (res.code == 0) {
					// #ifdef APP
					isCheckPay(res.code, 'wxpay', JSON.stringify(res.data));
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
					uni.hideLoading();
					uni.showToast({
						title: res.msg,
						icon: 'none'
					})
				}
			})
		} else { //支付宝支付
			// #ifdef H5
			data.classify = 5
			// #endif
			// #ifdef APP
			data.classify = 4
			// #endif
			proxy.$http.postT('/app/aliPay/payOrder', data).then(res => {
				if (res.code == 0) {
					// #ifdef H5
					const div = document.createElement('div')
					div.innerHTML = res.data
					document.body.appendChild(div)
					document.forms[0].submit()
					// #endif
					// #ifdef APP
					isCheckPay(res.code, 'alipay', res.data);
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
	//选择支付方式
	const selectPay = (index) => {
		payAway.value = payList[index].id
	};
	//关闭支付弹窗
	const closePay = () => {
		showPay.value = false
	};
	//获取患者列表
	const getIndentInfoList = () => {
		proxy.$http.getT('/app/suffererInfo/getSuffererInfoList').then(res => {
			if (res.code == 0) {
				let list = res.data.records
				if (list.length > 0) {
					list.map(item => {
						item.value = item.infoId
						item.label = item.name + '   ' + (item.sex == 1 ? '男' : '女') + '   ' + item
							.age + '岁'
					})
					options2.push(...list)
				}
			}
		})
	};
	/**
	 * @description 点击订单操作按钮
	 * @params type 1取消订单 2立即支付 3结束问诊 4继续问诊
	 */
	const handleClick = (type, item) => {
		switch (type) {
			case 1: //取消订单
				closeOrder(item.indentId)
				break;
			case 2: //立即支付
				indentId.value = item.indentId
				showPay.value = true
				break;
			case 3: //结束问诊
				break;
			case 4: //继续问诊
				//创建聊天室
				let data = {
					chatConversationId: item.indentId,
					userId: uni.getStorageSync('userId'),
					focusedUserId: item.riderUserId
				}
				proxy.$http.postJson('/app/chat/insertChatConversation', data).then(res => {
					if (res.code == 0) {
						uni.navigateTo({
							url: '/pages/msg/msgInfo?indentId=' + item.indentId
						})
					}
				})
				break;
			case 5: //查看处方
				indentId.value = item.indentId;
				getInfoByIndentId(item.riderUserId);
				break;
			default:
				break;
		}
	};
	//取消订单
	const closeOrder = (indentId) => {
		uni.showModal({
			title: '提示',
			content: '确认取消订单吗？',
			confirmText: '确认',
			confirmColor: '#01C3C5',
			complete(ret) {
				if (ret.confirm) {
					let data = {
						indentId: indentId
					}
					proxy.$http.postT('/app/indent/cancelIndent', data).then(res => {
						if (res.code == 0) {
							uni.showToast({
								title: '已取消',
								icon: 'none'
							})
							page.value = 1;
							getOrderList();
						} else {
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
	//根据问诊人筛选
	const changeIdent = (e) => {
		userStatus.value = e;
		page.value = 1;
		getOrderList();
	};
	//切换订单状态
	const changeStatus = (e) => {
		console.log(e)
		status.value = e;
		page.value = 1;
		getOrderList();
		console.log(status.value)
	};
	const getOrderList = () => {
		let data = {
			page: page.value,
			limit: limit.value,
			indentStatus: status.value === -1 ? '' : status.value, //订单状态 0待支付 1待接单 2问诊中 3已完成 4已取消
			suffererInfoId: userStatus.value, //患者信息id
		}
		proxy.$http.getT('/app/indent/getMyIndentList', data).then(res => {
			uni.stopPullDownRefresh()
			if (res.code == 0) {
				pages.value = res.data.pages;
				if (page.value >= pages.value) {
					loding.value = 'nomore';
				} else {
					loding.value = 'loadmore';
				}
				if (page.value == 1) {
					orderList.splice(0, orderList.length, ...res.data.records)
				} else {
					orderList.push(...res.data.records);
				}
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
				} else {
					uni.hideLoading();
				}
				WeixinJSBridge.log(response.err_msg);
			}
		);
	}
</script>

<style lang="scss">
	.filter {
		width: 100%;
		background-color: #ffffff;
		padding: 14rpx 0;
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

	.showPres {
		width: 686rpx;
	}
</style>