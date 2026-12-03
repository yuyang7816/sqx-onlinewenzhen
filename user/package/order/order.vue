<template>
	<view style="padding-bottom: 360rpx;">
		<!-- 副标题 -->
		<view class="titles flex align-center justify-center">
			<view class="titles-box flex align-center">
				问诊服务
				<image src="../static/images/doctor/bz.png" mode=""></image>
				<text>隐私保护·未接诊超时退·不满意可申诉</text>
			</view>
		</view>
		<!-- 服务选择 -->
		<view class="classType flex align-center justify-center">
			<view class="classType-box flex align-center justify-between flex-wrap">
				<view @click="selectClassType(index)" :class="current == index?'activeClassType':''"
					class="classType-box-item flex justify-center" v-for="(item,index) in classTypeList" :key="index">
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
					<image v-if="current == index" class="classType-box-item-xz"
						src="../static/images/doctor/selected.png" mode=""></image>
					<image v-else class="classType-box-item-xz" src="../static/images/doctor/noSelect.png" mode="">
					</image>
				</view>
			</view>
		</view>
		<!-- 患者信息 -->
		<up-form labelPosition="left" :labelStyle="{color:'#808080'}" :borderBottom="true" :model="myFrom" ref="form">
			<view class="fromInfo flex align-center justify-center">
				<view class="fromInfo-box">
					<view class="fromInfo-box-title">
						患者信息
					</view>
					<up-form-item @click="selectInfo" class="fromInfo-box-item" label="姓名" :borderBottom="true">
						<up-input readonly placeholder="请选择患者" v-model="myFrom.realName" border="none"></up-input>
						<template #right>
							<up-icon color="#808080" name="arrow-right"></up-icon>
						</template>
					</up-form-item>
					<up-form-item @click="selectInfo" class="fromInfo-box-item" label="性别" :borderBottom="true">
						<up-radio-group disabled active-color="#01C3C5" v-model="myFrom.sex" placement="row">
							<up-radio :customStyle="{marginRight: '16rpx'}" label="男" :name="1">
							</up-radio>
							<up-radio label="女" :name="2">
							</up-radio>
						</up-radio-group>
					</up-form-item>
					<!-- @click="showAge = true" -->
					<up-form-item @click="selectInfo" class="fromInfo-box-item" label="年龄" :borderBottom="false">
						<up-input readonly placeholder="请选择患者" v-model="myFrom.age" border="none"></up-input>
						<template #right>
							<up-icon color="#808080" name="arrow-right"></up-icon>
						</template>
					</up-form-item>
				</view>
			</view>
			<view class="fromInfo flex align-center justify-center">
				<view class="fromInfo-box">
					<view class="fromInfo-box-title">
						病情描述
					</view>
					<view class="fromInfo-box-item" style="height: 300rpx;">
						<up-textarea style="background-color: #FAFAFA;height: 140px;" maxlength="200" :height="140"
							border="none" count v-model="myFrom.describeRemark"
							placeholder="请详细描写你的症状，疾病，用药史以及 想要获得的帮助(最少10个字)"></up-textarea>
					</view>
					<view class="fromInfo-box-titles">
						上传历史报告或者患处图片(选填)
					</view>
					<view class="fromInfo-box-titless">
						最多上传5张照片，每张图片不超过10M
					</view>
					<view class="fromInfo-box-upImg flex align-center flex-wrap">
						<view @click="removeImg(index)" v-for="(item,index) in fromImgList" :key="index"
							class="fromInfo-box-upImg-item">
							<image :src="item" mode="aspectFill"></image>
							<view class="fromInfo-box-upImg-item-close">
								<up-icon name="close-circle" color="red" size="20"></up-icon>
							</view>

						</view>
						<view @click="upLoadImg()" v-if="fromImgList.length < 5"
							class="fromInfo-box-upImg-item flex align-center justify-center">
							<up-icon name="plus" color="#333333" size="14"></up-icon>
						</view>
					</view>
				</view>
			</view>
		</up-form>
		<!-- 预约时间 -->
		<!-- <view v-if="current != 0" class="fromInfo flex align-center justify-center">
			<view class="fromInfo-box">
				<view class="fromInfo-box-title">
					预约时间
				</view>
				<view @click="showTime = true" style="background-color: #FAFAFA;border-radius: 12rpx;padding: 20rpx;"
					class="fromInfo-box-item flex align-center">
					<up-input readonly placeholder="请选择预约时间" v-model="myFrom.hopeDateTime" border="none"></up-input>
					<up-icon color="#808080" name="arrow-right"></up-icon>
				</view>

			</view>
		</view> -->
		<!-- 优惠券 -->
		<view class="fromInfo flex align-center justify-center">
			<view class="fromInfo-box flex align-center justify-between">
				<view class="fromInfo-box-title">
					优惠券
				</view>
				<view @click="getMyCouponList" style="border-radius: 12rpx;padding: 20rpx;margin-top: 0;"
					class="fromInfo-box-item flex align-center justify-end">
					<text class="fromInfo-box-item-jianPrice" v-if="myFrom.couponId">
						-¥{{couponMoney}}
					</text>
					<text class="fromInfo-box-item-place" v-else>
						请选择优惠券
					</text>
					<!-- <up-input readonly placeholder="请选择优惠券" v-model="myFrom.hopeDateTime" border="none"></up-input> -->
					<up-icon color="#808080" name="arrow-right"></up-icon>
				</view>

			</view>
		</view>
		<!-- 服务类型 -->
		<!-- <view v-if="current == 1" class="fromInfo flex align-center justify-center">
			<view class="fromInfo-box">
				<view class="fromInfo-box-title">
					服务类型
				</view>
				<view class="fromInfo-box-list flex align-center justify-between flex-wrap">
					<view @click="classTypeCur = index" :class="classTypeCur == index?'fromInfo-box-active':''"
						class="fromInfo-box-list-i flex align-center justify-center"
						v-for="(item,index) in classTypeLists" :key="index">
						<text>¥</text>{{item.price}}/次({{item.time}}分钟)
					</view>
				</view>

			</view>
		</view> -->
		<!-- vip -->
		<view v-if="vipPageInfo.money && isVip == false" class="vipInfo flex align-center justify-center">
			<view class="vipInfo-box">
				<view class="vipInfo-box-title">
					<image src="../static/images/doctor/vipIcon.png" mode=""></image>
				</view>
				<view class="vipInfo-box-titles flex align-center justify-between">
					<view class="vipInfo-box-titles-l">
						开通会员,本单立省{{discountMoney}}元
					</view>
					<view class="vipInfo-box-titles-r flex align-center">
						首月<text>¥</text><text>{{vipPageInfo.money}}</text>

						<up-checkbox-group style="margin-left: 20rpx;" @change="onChangeChecked">
							<up-checkbox shape="circle" activeColor="#01C3C5" v-model:checked="checked">
							</up-checkbox>
						</up-checkbox-group>

					</view>
				</view>
				<view @click="goNav('/package/setting/vipAgreement')" class="vipInfo-box-txt">
					<!-- 连续包月，次月自动续费¥19.9,可随时在个人中心-设置中取消会员自动扣款 -->
					开通前请阅读<text>《会员开通协议》</text>
				</view>
				<!-- <view class="vipInfo-box-xy flex align-center">
					<up-checkbox-group>
						<up-checkbox activeColor="#01C3C5" v-model:checked="checkedXy">
						</up-checkbox>
					</up-checkbox-group>
					<view @click="checkedXy = !checkedXy">
						开通前请阅读<text>《连续订阅服务协议》</text>
					</view>
				</view> -->
				<view class="vipInfo-box-vip flex align-center justify-between">
					<view class="vipInfo-box-vip-item flex align-center justify-center">
						<image src="../../static/image/vip/vip1.png" mode=""></image>
						<text>图文{{memberDiscount * 10}}折</text>
						<text>优惠不限次</text>
					</view>
					<view class="vipInfo-box-vip-item flex align-center justify-center">
						<image src="../../static/image/vip/vip2.png" mode=""></image>
						<text>电话{{memberDiscount * 10}}折</text>
						<text>优惠不限次</text>
					</view>
					<view class="vipInfo-box-vip-item flex align-center justify-center">
						<image src="../../static/image/vip/vip3.png" mode=""></image>
						<text>优惠券</text>
						<text>定期发放</text>
					</view>
					<view class="vipInfo-box-vip-item flex align-center justify-center">
						<image src="../../static/image/vip/vip4.png" mode=""></image>
						<text>健康顾问</text>
						<text>定期掌握</text>
					</view>
				</view>
				<view @click="goNav('/package/vip/vip')" class="vipInfo-box-more flex align-center justify-end">
					查看更多
					<up-icon color="#999999" name="arrow-right" size="14"></up-icon>
				</view>
			</view>
		</view>
		<!-- 底部提交按钮 -->
		<view class="bottomBtn flex align-center justify-center">
			<view class="bottomBtn-box">
				<view class="bottomBtn-box-xy flex align-center">
					<up-checkbox-group @change="setXieyi">
						<up-checkbox shape="circle" activeColor="#01C3C5" v-model:checked="checkedXy2">
						</up-checkbox>
					</up-checkbox-group>

					<view @click="setXieyi" style="width: 90%;" class="flex align-center flex-wrap">
						<!-- <text>《连续订阅服务协议》</text> -->
						我已阅读并同意<text
							@click.stop.prevent="goNav('/package/setting/Informed')">《知情同意书》</text><text>及</text><text
							@click.stop.prevent="goNav('/package/setting/privacyPolicy')">《隐私政策》</text>
					</view>
				</view>
				<view class="bottomBtn-box-price flex align-center justify-between">
					<view class="bottomBtn-box-price-l">
						<view class="bottomBtn-box-price-l-t">
							合计<text>¥</text><text>{{doubleMoney}}</text>
						</view>
						<view class="bottomBtn-box-price-l-b">
							{{isVip || checked?'会员'+memberDiscount * 10+'折,':''}}优惠券减¥{{couponMoney}}
						</view>
					</view>
					<view @click="submitPay()" class="bottomBtn-box-price-r flex align-center justify-center">
						确认支付
					</view>
				</view>
			</view>
		</view>


		<!-- 年龄选择 -->
		<up-datetime-picker :minDate="minDate" @change="changeAge" :title="title" :formatter="formatter"
			:hasInput="false" @confirm="confirmAge" confirmColor="#01C3C5" :show="showAge" @cancel="closeAge"
			closeOnClickOverlay @close="closeAge" mode="date"></up-datetime-picker>
		<!-- 预约时间选择 -->
		<up-datetime-picker :formatter="formatter" :minDate="minDateTime" :hasInput="false" @confirm="confirmTime"
			confirmColor="#01C3C5" :show="showTime" @cancel="closeAge" closeOnClickOverlay @close="closeAge"
			mode="datetime"></up-datetime-picker>
		<!-- 优惠券选择弹窗 -->
		<up-popup :show="showCoupon" @close="closeCoupon" mode="bottom" :round="14" closeable>
			<view class="showCoupon">
				<view class="showCoupon-title">
					优惠券
				</view>
				<view class="showCoupon-close flex align-center justify-end" @click="removeCoupon">
					不使用优惠券
				</view>
				<view class="showCoupon-list">
					<scroll-view scroll-y="true" style="width: 100%;height: 100%;">
						<view class="showCoupon-list-item" v-for="(item,index) in couponList" :key="index">
							<view class="showCoupon-list-item-title flex align-center justify-between">
								<view class="showCoupon-list-item-title-l" v-if="item.minMoney>0">
									满{{item.minMoney}}减{{item.money}}
								</view>
								<view class="showCoupon-list-item-title-l" v-else>
									无门槛减{{item.money}}
								</view>
								<view class="showCoupon-list-item-title-r">
									¥<text>{{item.money}}</text>
								</view>
							</view>
							<view class="showCoupon-list-item-tool flex align-center justify-between">
								<view class="showCoupon-list-item-tool-l">
									{{item.expirationTime}} 到期
								</view>
								<view @click="useCoupon(item)" class="showCoupon-list-item-tool-r">
									立即使用
								</view>
							</view>
						</view>
					</scroll-view>

				</view>
			</view>
		</up-popup>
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
	import config from '@/common/config.js'
	import {
		ref,
		reactive,
		getCurrentInstance,
		computed
	} from 'vue';
	import {
		onLoad,
		onShow
	} from '@dcloudio/uni-app'
	const {
		proxy
	} = getCurrentInstance();
	//当前选择的服务
	const current = ref(0);
	// 服务选择
	const classTypeList = reactive([]);
	//选择服务
	const selectClassType = (index) => {
		current.value = index
	};
	//设置最小年龄
	const minDate = ref(new Date(1900, 0, 1).getTime());
	const minDateTime = ref(new Date().getTime())
	//是否显示年龄选择
	const showAge = ref(false)
	//年龄
	const ageNum = ref('')
	const title = ref('请选择年龄')
	//格式化日期选择
	const formatter = (type, value) => {
		if (type === 'year') {
			return `${value}年`;
		}
		if (type === 'month') {
			return `${value}月`;
		}
		if (type === 'day') {
			return `${value}日`;
		}
		if (type === 'hour') {
			return `${value}时`;
		}
		if (type === 'minute') {
			return `${value}分`;
		}
		// console.log(type, '1111')
		return value;
	};
	// 表单
	const myFrom = reactive({
		realName: '', //姓名
		sex: 1, //性别
		age: '', //年龄
		describeRemark: '', //病情描述
		hopeDateTime: '', //预约时间
		serviceId: '', //服务id
		indentType: '', //订单类型
		couponId: '', //优惠券id
		openVip: 2, //是否开通会员
		suffererInfoId: '', //患者id
	});
	//优惠券价格
	const couponMoney = ref(0);
	//选中的类型
	const classTypeCur = ref(0);
	//服务类型列表
	const classTypeLists = reactive([{
		price: 100,
		time: 15
	}, {
		price: 150,
		time: 20
	}, {
		price: 200,
		time: 30
	}, {
		price: 248,
		time: 45
	}]);
	//图片
	const fromImgList = reactive([]);
	//是否显示预约时间
	const showTime = ref(false)
	//是否选择会员
	const checked = ref(false);
	//是否选择协议
	const checkedXy = ref(false)
	//是否选择协议2
	const checkedXy2 = ref(false)
	const riderUserId = ref(''); //医生id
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
	//优惠券列表
	const couponList = reactive([]);
	//选择的回掉
	const onChangeChecked = (e) => {
		checked.value = !checked.value
	};
	//是否是会员
	const isVip = ref(false);
	//优惠券弹窗是否显示
	const showCoupon = ref(false);
	//是否显示支付弹窗
	const showPay = ref(false);
	//优惠金额
	const discountMoney = ref(0);
	//计算属性计算价格
	const doubleMoney = computed(() => {
		if (classTypeList.length > 0) {
			//计算优惠的价格
			discountMoney.value = (classTypeList[current.value].money - classTypeList[current.value].money *
				memberDiscount.value).toFixed(2);
			if (isVip.value) { //是vip，算一下折扣，不加开通会员的价格
				if (myFrom.couponId) { //判断是否选择了优惠券
					return (classTypeList[current.value].money * memberDiscount.value - couponMoney.value).toFixed(
						2);
				} else {
					return (classTypeList[current.value].money * memberDiscount.value).toFixed(2);
				}
			} else { //不是vip
				if (checked.value) { //选择了会员/已经开通了会员，则需要计算会员的折扣并且加上会员的价格
					if (myFrom.couponId) {
						return (classTypeList[current.value].money * memberDiscount.value + (vipPageInfo.money ?
							vipPageInfo
							.money : 0) - couponMoney.value).toFixed(2);
					} else {
						return (classTypeList[current.value].money * memberDiscount.value + (vipPageInfo.money ?
							vipPageInfo
							.money : 0)).toFixed(2);
					}
				} else {
					if (myFrom.couponId) { //选择了优惠券
						return (classTypeList[current.value].money - couponMoney.value).toFixed(2);
					} else {
						return (classTypeList[current.value].money).toFixed(2);
					}
				}
			}
		} else {
			return 0;
		}
	});
	//计算原始价格
	const doubleOldMoney = computed(() => {
		if (classTypeList.length > 0) {
			return classTypeList[current.value].money
		} else {
			return 0;
		}
	});
	const memberDiscount = ref(1); //会员折扣//默认为1
	const vipPageInfo = reactive({}); //会员信息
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
		getVipDetailsList();
		if (uni.getStorageSync('token')) {
			getIsVip();
		}
		if (uni.getStorageSync('memberDiscount')) {
			memberDiscount.value = Number(uni.getStorageSync('memberDiscount'))
		}
		if (option.current) {
			current.value = option.current
		}
		if (option.riderUserId) {
			riderUserId.value = option.riderUserId
			getDoctorInfo();
		}
	});
	onShow(() => {
		uni.$once('patientInfo', patientInfo => {
			console.log(patientInfo.age)
			myFrom.realName = patientInfo.name;
			myFrom.sex = patientInfo.sex;
			myFrom.age = patientInfo.age;
			myFrom.suffererInfoId = patientInfo.infoId;
		})
	});
	//选择患者
	const selectInfo = () => {
		uni.navigateTo({
			url: '/package/patient/patient'
		})
	};
	//使用优惠券
	const useCoupon = (item) => {
		myFrom.couponId = item.id;
		couponMoney.value = item.money;
		showCoupon.value = false
	};
	//关闭支付弹窗
	const closePay = () => {
		showPay.value = false
	};
	const selectPay = (index) => {
		payAway.value = payList[index].id
	};
	//不使用优惠券
	const removeCoupon = () => {
		myFrom.couponId = '';
		couponMoney.value = 0;
		closeCoupon();
	};
	//关闭优惠券弹框
	const closeCoupon = () => {
		showCoupon.value = false
	};
	//获取订单可用的优惠券
	const getMyCouponList = () => {
		let data = {
			minMoney: doubleOldMoney.value,
			status: 0,
		}
		proxy.$http.getT('/app/couponUser/getMyCouponList', data).then(res => {
			if (res.code == 0) {
				couponList.splice(0, couponList.length, ...res.data.records);
				if (couponList.length > 0) {
					showCoupon.value = true
				} else {
					uni.showToast({
						title: '暂无可用优惠券',
						icon: 'none'
					})
				}
			} else {
				uni.showToast({
					title: res.msg,
					icon: 'none'
				})
			}
		})
	};
	//跳转
	const goNav = (url) => {
		uni.navigateTo({
			url: url
		})
	};
	const getVipDetailsList = () => {
		let data = {
			isEnable: 1
		}
		proxy.$http.get('/app/vipDetails/getVipDetailsList', data).then(res => {
			if (res.code == 0) {
				if (res.data.records && res.data.records.length > 0) {
					let vipList = res.data.records
					//排序（根据vipMonthCount排序）
					vipList.sort((a, b) => a.vipMonthCount - b.vipMonthCount);
					Object.assign(vipPageInfo, vipList[0])
				}
			}
		})
	};
	//获取自己是否是会员
	const getIsVip = () => {
		proxy.$http.getT('/app/user/selectUserById').then(res => {
			if (res.code == 0) {
				if (res.data.isVip == 1) {
					isVip.value = true
					checked.value = false
				} else {
					isVip.value = false
					checked.value = true
				}

			}
		})
	};
	//获取医生信息
	const getDoctorInfo = () => {
		let data = {
			userId: uni.getStorageSync('userId'),
			riderUserId: riderUserId.value
		}
		proxy.$http.getT('/app/user/getDoctorInfo', data).then(res => {
			if (res.code == 0) {
				// Object.assign(doctorInfo, res.data)
				classTypeList.splice(0, classTypeList.length, ...res.data.doctorMoneyList)
			}
		})
	};
	//关闭弹窗
	const closeAge = () => {
		showAge.value = false
		showTime.value = false
		title.value = '请选择年龄'
	};
	//确认年龄
	const confirmAge = (e) => {
		myFrom.age = calculateAge(e.value);
		closeAge();
	};
	//确认预约时间
	const confirmTime = (e) => {
		myFrom.hopeDateTime = formatTimestamp(e.value)
		closeAge();
	};
	//格式化时间
	const formatTimestamp = (timestamp) => {
		const date = new Date(timestamp);
		const year = date.getFullYear();
		const month = String(date.getMonth() + 1).padStart(2, '0');
		const day = String(date.getDate()).padStart(2, '0');
		const hours = String(date.getHours()).padStart(2, '0');
		const minutes = String(date.getMinutes()).padStart(2, '0');

		return `${year}-${month}-${day} ${hours}:${minutes}`;
	};
	//移除指定图片
	const removeImg = (index) => {
		fromImgList.splice(index, 1);
	};
	//上传图片
	const upLoadImg = () => {
		uni.chooseImage({
			count: 5 - fromImgList.length,
			sizeType: ['original', 'compressed'],
			sourceType: ['album', 'camera'],
			success: (res) => {
				uni.showLoading({
					title: '上传中...'
				});
				// fromImgList
				console.log(res.tempFilePaths)
				for (let i = 0; i < res.tempFilePaths.length; i++) {
					uni.uploadFile({
						// url: 'https://zxwz.xianmxkj.com/sqx_fast/alioss/upload',
						url: config.APIHOST + '/alioss/upload',
						filePath: res.tempFilePaths[i],
						header: {
							token: uni.getStorageSync('token')
						},
						name: 'file',
						success: uploadFileRes => {
							let url = JSON.parse(uploadFileRes.data);
							fromImgList.push(url.data);
						},
						fail() {
							uni.hideLoading();
							uni.showToast({
								title: '上传失败，请重试',
								icon: 'none'
							});
						}
					})
				}
				uni.hideLoading();
			}
		});
	};
	const changeAge = (e) => {
		title.value = calculateAge(e.value) + '岁';
	};
	//计算年龄
	const calculateAge = (timestamp) => {
		const birthDate = new Date(timestamp);
		const currentDate = new Date();

		// 获取出生年份、月份、日
		const birthYear = birthDate.getFullYear();
		const birthMonth = birthDate.getMonth();
		const birthDay = birthDate.getDate();

		// 获取当前年份、月份、日
		const currentYear = currentDate.getFullYear();
		const currentMonth = currentDate.getMonth();
		const currentDay = currentDate.getDate();

		let age = currentYear - birthYear;
		if (currentMonth < birthMonth || (currentMonth === birthMonth && currentDay < birthDay)) {
			age--;
		};
		return age;
	};
	//选择/取消选择协议
	const setXieyi = () => {
		checkedXy2.value = !checkedXy2.value
	};
	//确认订单
	const submitPay = () => {
		if (!myFrom.suffererInfoId) {
			uni.showToast({
				title: '请选择患者',
				icon: 'none'
			})
			return
		}
		// if (!myFrom.age) {
		// 	uni.showToast({
		// 		title: '请选择年龄',
		// 		icon: 'none'
		// 	})
		// 	return
		// }
		if (!myFrom.describeRemark) {
			uni.showToast({
				title: '请输入病情描述',
				icon: 'none'
			})
			return
		}
		//如果不是图文服务则判断是否选择预约时间
		// if (current.value != 0) {
		// 	if (!myFrom.hopeDateTime) {
		// 		uni.showToast({
		// 			title: '请选择预约时间',
		// 			icon: 'none'
		// 		})
		// 		return
		// 	}
		// }
		if (!checkedXy2.value) {
			uni.showToast({
				title: '请阅读并同意《知情同意书》和《隐私政策》',
				icon: 'none'
			})
			return
		}
		//打开支付弹窗
		showPay.value = true
	};
	//提交支付订单
	const submitOrderPay = () => {
		let data = {
			riderUserId: riderUserId.value, //医生userid
			indentType: classTypeList[current.value].serviceType, //服务类型
			realName: myFrom.realName, //患者姓名
			sex: myFrom.sex, //患者性别
			age: myFrom.age, //患者年龄
			describeRemark: myFrom.describeRemark, //病情描述
			describeImg: fromImgList.join(','), //图片
			hopeDateTime: myFrom.hopeDateTime ? myFrom.hopeDateTime + ':01' : '', //预约时间
			couponId: myFrom.couponId, //优惠券id
			serviceId: classTypeList[current.value].serviceId, //服务id
			openVip: checked.value ? 1 : 2,
			suffererInfoId: myFrom.suffererInfoId, //患者id
		}
		if (data.openVip == 1) {
			data.vipId = vipPageInfo.id
		}
		uni.showLoading({
			title: '支付中...'
		})
		proxy.$http.postJson('/app/indent/addIndent', data).then(res => {
			if (res.code == 0) {
				payOrder(res.data.indentId)
			} else {
				uni.showToast({
					title: res.msg,
					icon: 'none'
				})
			}
		})
		console.log(data);
	};
	//拉起支付订单
	const payOrder = (indentId) => {
		let data = {
			indentId: indentId,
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
	:deep(.u-checkbox__label-wrap) {
		display: none !important;
	}

	:deep(.u-checkbox__label-wrap) {
		margin-right: 0 !important;
	}

	.titles {
		width: 100%;
		height: auto;
		margin-top: 34rpx;

		.titles-box {
			width: 686rpx;
			height: 100%;
			color: #333333;
			font-size: 32rpx;
			font-weight: bold;

			image {
				width: 22rpx;
				height: 22rpx;
				margin: 0 10rpx;
			}

			text {
				color: #666666;
				font-size: 24rpx;
				font-weight: normal;
			}
		}
	}

	.activeClassType {
		border-color: #6AD5D6 !important;
		background-color: #EFFFFF !important;
	}

	.classType {
		width: 100%;
		height: auto;
		margin-top: 32rpx;

		.classType-box {
			width: 686rpx;
			height: 100%;
		}

		.classType-box-item {
			width: 333rpx;
			// height: 180rpx;
			background-color: #FFFFFF;
			border-radius: 18rpx;
			border: 1px solid #ffffff;
			padding: 30rpx 0;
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
	}

	.fromInfo {
		width: 100%;
		height: auto;
		margin-top: 20rpx;

		.fromInfo-box {
			width: calc(686rpx - 60rpx);
			height: 100%;
			background-color: #ffffff;
			padding: 30rpx;
			border-radius: 24rpx;
		}

		.fromInfo-box-title {
			color: #333333;
			font-size: 32rpx;
			font-weight: bold;
		}

		.fromInfo-box-active {
			background-color: #EFFFFF !important;
			border-color: #6AD5D6 !important;
			color: #6AD5D6 !important;
		}

		.fromInfo-box-list {
			width: 100%;

			.fromInfo-box-list-i {
				width: 303rpx;
				height: 62rpx;
				border-radius: 31rpx;
				background-color: #FAFAFA;
				border: 1px solid #CCCCCC;
				color: #666666;
				font-size: 26rpx;
				margin-top: 24rpx;


				text {
					font-size: 20rpx;
				}
			}
		}

		.fromInfo-box-item {
			margin-top: 20rpx;

			.fromInfo-box-item-jianPrice {
				color: red;
				margin-right: 20rpx;
			}

			.fromInfo-box-item-place {
				color: #999999;
				font-size: 26rpx;
				margin-right: 20rpx;
			}
		}

		.fromInfo-box-titles {
			color: #666666;
			font-size: 30rpx;
			font-weight: bold;
			margin-top: 30rpx;
		}

		.fromInfo-box-titless {
			color: #999999;
			font-size: 26rpx;
		}

		.fromInfo-box-upImg {
			width: 100%;

			.fromInfo-box-upImg-item {
				width: 120rpx;
				height: 120rpx;
				background-color: #FAFAFA;
				border: 1px solid #999999;
				border-radius: 12rpx;
				margin-top: 26rpx;
				margin-right: 26rpx;
				position: relative;

				image {
					width: 100%;
					height: 100%;
					border-radius: 12rpx;
				}

				.fromInfo-box-upImg-item-close {
					position: absolute;
					top: -10rpx;
					right: -10rpx;
				}
			}
		}
	}

	.vipInfo {
		width: 100%;
		height: auto;
		margin-top: 20rpx;

		.vipInfo-box {
			width: calc(686rpx - 60rpx);
			height: 100%;
			background-color: #ffffff;
			border-radius: 24rpx;
			padding: 30rpx;
		}

		.vipInfo-box-title {
			image {
				width: 104rpx;
				height: 40rpx;
			}
		}

		.vipInfo-box-titles {

			.vipInfo-box-titles-l {
				color: #333333;
				font-size: 32rpx;
				font-weight: bold;
			}

			.vipInfo-box-titles-r {
				color: #FF0101;
				font-size: 32rpx;
				font-weight: bold;

				text:nth-of-type(1) {
					font-size: 24rpx;
					font-weight: normal;
					margin-left: 10rpx;
					padding-top: 10rpx;
				}
			}
		}

		.vipInfo-box-txt {
			color: #999999;
			font-size: 26rpx;
			margin-top: 16rpx;
		}

		.vipInfo-box-xy {
			color: #999999;
			font-size: 26rpx;
			margin-top: 30rpx;

			text {
				color: #01C3C5;
			}
		}

		.vipInfo-box-vip {
			margin-top: 60rpx;

			.vipInfo-box-vip-item {
				flex-direction: column;

				image {
					width: 80rpx;
					height: 80rpx;
					border-radius: 50%;
				}

				text:nth-of-type(1) {
					color: #333333;
					font-size: 28rpx;
					font-weight: bold;
					margin-top: 10rpx;
				}

				text:nth-of-type(2) {
					color: #999999;
					font-size: 24rpx;
					margin-top: 10rpx;
				}
			}
		}

		.vipInfo-box-more {
			color: #999999;
			font-size: 24rpx;
			margin-top: 50rpx;
		}
	}

	.bottomBtn {
		width: 100%;
		background-color: #ffffff;
		position: fixed;
		bottom: 0;
		left: 0;
		padding: 50rpx 0;

		.bottomBtn-box {
			width: 686rpx;
			height: auto;

		}

		.bottomBtn-box-xy {
			color: #666666;
			font-size: 24rpx;
			border-bottom: 1px solid #F5F5F5;
			padding-bottom: 30rpx;

			text {
				color: #01C3C5;
			}
		}

		.bottomBtn-box-price {
			margin-top: 30rpx;

			.bottomBtn-box-price-l {
				.bottomBtn-box-price-l-t {
					color: #333333;
					font-size: 32rpx;
					font-weight: bold;

					text:nth-of-type(1) {
						font-size: 24rpx;
						color: #FF0000;
						font-weight: normal;
						margin-left: 10rpx;
					}

					text:nth-of-type(2) {
						font-size: 40rpx;
						color: #FF0000;
						font-weight: bold;
					}
				}

				.bottomBtn-box-price-l-b {
					color: #666666;
					font-size: 26rpx;
				}
			}

			.bottomBtn-box-price-r {
				width: 340rpx;
				height: 88rpx;
				background-color: #01C3C5;
				border-radius: 44rpx;
				color: #ffffff;
				font-size: 28rpx;
				font-weight: bold;
			}
		}
	}

	.showCoupon {
		width: 100%;
		height: auto;
		padding: 0 50rpx;
		padding-bottom: 40rpx;

		.showCoupon-title {
			width: fit-content;
			color: #333333;
			font-size: 32rpx;
			font-weight: bold;
			margin-top: 24rpx;
		}

		.showCoupon-close {
			width: calc(100% - 100rpx);
			margin-top: 20rpx;
			color: #999999;
			font-size: 26rpx;
		}

		.showCoupon-list {
			width: calc(100% - 100rpx);
			height: 500rpx;
			margin-top: 20rpx;

			.showCoupon-list-item {
				margin-bottom: 20rpx;
				background-color: #f5f5f5;
				padding: 30rpx;
				border-radius: 24rpx;
			}

			.showCoupon-list-item-title-l {
				font-size: 30rpx;
				font-weight: 500;
			}

			.showCoupon-list-item-title-r {
				color: red;

				text {
					font-size: 40rpx;
					font-weight: bold;
				}
			}

			.showCoupon-list-item-tool {
				margin-top: 20rpx;
			}

			.showCoupon-list-item-tool-l {
				color: #999999;
				font-size: 24rpx;
			}

			.showCoupon-list-item-tool-r {
				color: #01C3C5;
				font-size: 24rpx;
				border: 1px solid #01C3C5;
				border-radius: 24rpx;
				padding: 4rpx 20rpx;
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