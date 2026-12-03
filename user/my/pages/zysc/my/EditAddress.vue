<template>
	<view>
		<!-- #ifdef MP-WEIXIN -->
		<view style="margin-top: 20upx;background-color: #FFFFFF;height: max-content;padding: 20upx 20upx 20upx 35upx;">
			<input type="text" placeholder="收货人" style="height: 80upx;color: #000000;font-size: 30upx;"
				v-model="consignee" />
			<input type="number" placeholder="手机号码" maxlength="11"
				style="height: 80upx;margin-top: 20upx;color: #000000;font-size: 30upx;" v-model="mobile" />
			<view style="height: 1upx;margin-top: 50upx;"></view>
			<pickerAddress style="padding-bottom: 20upx;color: #000000;font-size: 30upx;height: 30upx;"
				@change="change">{{provinces}}</pickerAddress>
			<input type="text" v-model="detail" placeholder="详情地址:如道路，门牌号，小区，楼栋号，单元室等"
				style="height: 80upx;margin-top: 30upx;color: #000000;font-size: 30upx;" />
		</view>
		<view style="height: 100upx;background:#FFFFFF;display: flex;margin-top: 30upx;">
			<view style="font-size: 30upx;color: #333333;text-align: left;padding: 30upx;width: 70%;">设为默认地址</view>
			<switch type="switch" :checked='isDefault === 1 ? true : false' @change="switch1Change"
				style="padding: 20upx;transform:scale(0.9)" />
		</view>
		<!-- #endif -->
		<!-- #ifndef MP-WEIXIN -->
		<view style="margin-top: 20upx;background-color: #FFFFFF;height: 420upx;padding: 20upx;">
			<input type="text" placeholder="收货人" maxlength="5" style="height: 80upx;color: #000000;font-size: 30upx;"
				v-model="consignee" />
			<view style="height: 1upx;background: #E5E5E5;"></view>
			<input type="number" placeholder="手机号码" maxlength="11"
				style="height: 80upx;margin-top: 30upx;color: #000000;font-size: 30upx;" v-model="mobile" />
			<view style="height: 1upx;background: #E5E5E5;"></view>
			<pickerAddress style="padding-top: 50upx;padding-bottom: 20upx;color: #000000;font-size: 30upx;"
				@change="change">{{provinces}}</pickerAddress>
			<view style="height: 1upx;background: #E5E5E5;"></view>
			<input type="text" v-model="detail" placeholder="详情地址:如道路，门牌号，小区，楼栋号，单元室等"
				style="height: 80upx;margin-top: 20upx;color: #000000;font-size: 30upx;" />
		</view>
		<view style="height: 100upx;background:#FFFFFF;display: flex;margin-top: 30upx;">
			<view style="font-size: 30upx;color: #333333;text-align: left;padding: 30upx;width: 70%;">设为默认地址</view>
			<switch color="#01C3C5" type="switch" :checked='isDefault === 1 ? true : false' @change="switch1Change"
				style="padding: 20upx;transform:scale(0.9)" />
		</view>
		<!-- #endif -->

		<button
			style="width: 85%;height: 90rpx;background: #01C3C5;font-size: 32rpx;color: #FFFFFF;margin-top: 40rpx;border-radius: 50rpx;line-height: 100rpx;"
			@tap='setEditAddress'>保存</button>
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
		onShow,
		onPageScroll
	} from '@dcloudio/uni-app';
	const {
		proxy
	} = getCurrentInstance();
	import pickerAddress from '@/components/wangding-pickerAddress/wangding-pickerAddress.vue';
	const provinces = ref('选择地址');
	const consignee = ref('');
	const mobile = ref('');
	const detail = ref('');
	const createAt = ref('');
	const isDefault = ref(0);
	const ids = ref(0);
	onLoad(d => {
		if (d.id) {
			uni.setNavigationBarTitle({
				title: '编辑地址'
			});
			getAddressList(d.id);
		} else {
			uni.setNavigationBarTitle({
				title: '添加地址'
			});
		}
	});
	const change = (data) => {
		provinces.value = data.data.join('')
	};
	const getAddressList = (id) => {
		uni.showLoading({
			title: '加载中...'
		});
		proxy.$http.getT('/app/address/find?id=' + id).then(res => {
			if (res.status === 0) {
				consignee.value = res.data.consignee;
				mobile.value = res.data.mobile;
				detail.value = res.data.detail;
				isDefault.value = res.data.isDefault;
				ids.value = res.data.id;
				createAt.value = res.data.createAt;
				provinces.value = res.data.provinces;
			}
			uni.hideLoading();
		});
	};
	const setEditAddress = () => {
		let data = {
			consignee: consignee.value,
			detail: detail.value,
			id: ids.value,
			isDefault: isDefault.value,
			mobile: mobile.value,
			createAt: createAt.value,
			userId: uni.getStorageSync('userId'),
			provinces: provinces.value
		}
		if (consignee.value != undefined && consignee.value != '') {} else {
			uni.showToast({
				icon: 'none',
				title: '收货人不能为空'
			});
			return;
		}
		if (!checkMobile(mobile.value)) {
			uni.showToast({
				icon: 'none',
				title: '请输入正确的电话信息'
			});
			return;
		}
		if (provinces.value == '选择地址') {
			uni.showToast({
				icon: 'none',
				title: '请选择地址信息'
			});
			return;
		}
		if (detail.value != undefined && detail.value != '') {} else {
			uni.showToast({
				icon: 'none',
				title: '地址信息不能为空'
			});
			return;
		}
		proxy.$http.postJson('/app/address/save', data).then(res => {
			if (res.status === 0) {
				uni.showToast({
					title: '修改成功!',
					icon: 'none'
				})
				uni.navigateBack();
			} else {
				uni.showToast({
					title: res.msg,
					icon: 'none'
				})
			}
		});
	};
	//校验手机格式
	const checkMobile = (mobile) => {
		return RegExp(/^1[34578]\d{9}$/).test(mobile);
	};
	const switch1Change = (e) => {
		isDefault.value = e.detail.value == true ? 1 : 0;
	};
</script>

<style scoped>
	page {
		background: #F2F2F2;
	}
</style>