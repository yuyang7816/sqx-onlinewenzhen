<template>
	<view>
		<view class="froms flex align-center justify-center">
			<view class="froms-box">
				<view class="froms-box-item fromBorder flex align-center justify-between">
					<view class="froms-box-item-l">
						患者姓名
					</view>
					<view class="froms-box-item-r" v-if="orderInfoObj.suffererInfo">
						{{orderInfoObj.suffererInfo.name}}
					</view>
				</view>
				<view class="froms-box-item flex align-center justify-between">
					<view class="froms-box-item-l">
						年龄
					</view>
					<view class="froms-box-item-r" v-if="orderInfoObj.suffererInfo">
						{{orderInfoObj.suffererInfo.age}}
					</view>
				</view>
			</view>
		</view>
		<view class="froms flex align-center justify-center">
			<view class="froms-box">
				<view class="froms-box-item">
					<view class="froms-box-item-l">
						诊断
					</view>
					<view class="froms-box-item-r" style="margin-top: 20rpx;">
						<up-textarea style="background-color: #f5f5f5;border-radius: 16rpx;" height="100"
							v-model="remark" placeholder="请输入诊断内容" border="none"></up-textarea>
					</view>
				</view>
			</view>
		</view>
		<view class="froms flex align-center justify-center" v-for="(item,index) in prescriptionMedicineList"
			:key="index">
			<view class="froms-box">
				<view class="froms-boxss">
					<view class="froms-box-items fromBorder">
						<view class="froms-box-items-t flex align-center justify-between">
							<view class="froms-box-items-t-name">
								选择药品
							</view>
							<view v-if="index == prescriptionMedicineList.length - 1" @click="addPres()"
								class="froms-box-items-t-add">
								<up-icon name="plus-circle-fill" color="#01C3C5" size="24"></up-icon>
							</view>
							<view v-else @click="deletePres(index)" class="froms-box-items-t-add">
								<up-icon name="close-circle-fill" color="red" size="24"></up-icon>
							</view>
						</view>
						<view class="froms-box-items-b flex align-center justify-between">
							<up-input placeholder="请输入药品名称" border="none" v-model="item.name"></up-input>
							<view @click="selectMedicine(item.name,index)"
								class="froms-box-items-b-add flex align-center">
								选择药品
								<up-icon name="arrow-right" color="#01C3C5" size="14"></up-icon>
							</view>
						</view>
					</view>
					<view class="froms-box-items">
						<view class="froms-box-items-t flex align-center justify-between">
							<view class="froms-box-items-t-name">
								口服给药
							</view>
						</view>
						<view class="froms-box-items-b flex align-center justify-between">
							<up-input placeholder="请输入服药剂量(例如:餐后，每日3次，每次2粒)" border="none"
								v-model="item.medicineUsage"></up-input>
						</view>
					</view>
				</view>
			</view>
		</view>
		<view class="submitBtn flex align-center justify-center">
			<view @click="submit()" class="submitBtn-box flex align-center justify-center">
				开处方
			</view>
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
	const orderInfoObj = reactive({});
	const indentId = ref('');
	const remark = ref('');
	//药品数组
	const prescriptionMedicineList = reactive([{
		name: '',
		medicineUsage: '',
		selfOrders: {
			skuId: '', //规格id
			number: 1, //数量
			goodsId: '', //商品id
			price: 0, //规格价格
		}, //商品id
	}]);
	onShow(() => {
		//获取商品页选择的商品
		uni.$once('shoInfo', shoInfo => {
			prescriptionMedicineList[shoInfo.index].name = shoInfo.title;
			prescriptionMedicineList[shoInfo.index].selfOrders.skuId = shoInfo.skuId;
			prescriptionMedicineList[shoInfo.index].selfOrders.number = shoInfo.number;
			prescriptionMedicineList[shoInfo.index].selfOrders.goodsId = shoInfo.goodsId;
			prescriptionMedicineList[shoInfo.index].selfOrders.price = shoInfo.price;
		})
	});
	onLoad(option => {
		if (option.indentId) {
			indentId.value = option.indentId;
			getOrderInfo();
		}
	});
	//去选择药品
	const selectMedicine = (name, index) => {
		uni.navigateTo({
			url: '/my/shopList/shopList?name=' + name + '&index=' + index
		})
	};
	//提交处方
	const submit = () => {
		if (!remark.value) {
			uni.showToast({
				title: '请输入诊断内容',
				icon: 'none'
			})
			return
		}
		if (!prescriptionMedicineList[prescriptionMedicineList.length - 1].name) {
			uni.showToast({
				title: '请先填写药品名称',
				icon: 'none'
			});
			return
		}
		if (!prescriptionMedicineList[prescriptionMedicineList.length - 1].medicineUsage) {
			uni.showToast({
				title: '请先填写药品使用说明',
				icon: 'none'
			});
			return
		}
		let data = {
			indentId: indentId.value,
			remark: remark.value,
			prescriptionMedicineList: prescriptionMedicineList
		}
		proxy.$http.postJson('/app/prescription/save', data).then(res => {
			if (res.code == 0) {
				uni.showToast({
					title: '已开具处方',
					icon: 'none'
				})
				uni.navigateBack()
			} else {
				uni.showToast({
					title: res.msg,
					icon: 'none'
				})
			}
		})
	};
	//删除药品
	const deletePres = (index) => {
		prescriptionMedicineList.splice(index, 1)
	};
	//添加药品
	const addPres = () => {
		if (!prescriptionMedicineList[prescriptionMedicineList.length - 1].name) {
			uni.showToast({
				title: '请先填写药品名称',
				icon: 'none'
			});
			return
		}
		if (!prescriptionMedicineList[prescriptionMedicineList.length - 1].medicineUsage) {
			uni.showToast({
				title: '请先填写药品使用说明',
				icon: 'none'
			});
			return
		}
		prescriptionMedicineList.push({
			name: '',
			medicineUsage: '',
			selfOrders: {
				skuId: '', //规格id
				number: 1, //数量
				goodsId: '', //商品id
				price: 0, //规格价格
			}, //商品id
		})
	};
	//获取订单详情
	const getOrderInfo = () => {
		let data = {
			indentId: indentId.value
		}
		proxy.$http.getT('/app/indent/getIndentInfo', data).then(res => {
			if (res.code == 0) {
				Object.assign(orderInfoObj, res.data)
			}
		})
	};
</script>

<style lang="scss">
	.fromBorder {
		border-bottom: 1px solid #F2F2F2;
	}

	.froms {
		width: 100%;
		height: auto;
		margin-top: 20rpx;

		.froms-box {
			width: calc(686rpx - 40rpx);
			height: 100%;
			border-radius: 16rpx;
			background-color: #ffffff;
			padding: 0 20rpx;
		}

		.froms-box-item {
			padding: 40rpx 10rpx;
			color: #333333;

			.froms-box-item-l {
				font-weight: bold;
			}

			.froms-box-item-r {
				font-weight: 500;
			}
		}

		.froms-boxss {
			padding: 20rpx 0;
		}

		.froms-box-items {
			padding: 20rpx 10rpx;

			.froms-box-items-t-name {
				color: #333333;
				font-weight: bold;
			}

			.froms-box-items-b {
				margin-top: 20rpx;

				.froms-box-items-b-add {
					color: #01C3C5;
					font-size: 24rpx;
				}
			}
		}
	}

	.submitBtn {
		width: 100%;
		height: auto;
		margin-top: 20rpx;

		.submitBtn-box {
			width: 686rpx;
			height: 88rpx;
			border-radius: 16rpx;
			background-color: #01C3C5;
			color: #ffffff;
		}
	}
</style>