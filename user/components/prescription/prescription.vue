/**
* 处方显示组件
*/
<template>
	<view class="prescription">
		<view class="prescription-title flex align-center justify-between">
			<view class="prescription-title-l">
				电子处方
			</view>
			<view @click="prewPdf" class="prescription-title-r flex align-center">
				详情
				<up-icon name="arrow-right" color="#01C3C5" size="13"></up-icon>
			</view>
		</view>
		<view class="prescription-remark">
			患者：{{prescription.sufferName}}（{{prescription.sufferSex==1?'男':'女'}} {{prescription.sufferAge+'岁'}}）
		</view>
		<view class="prescription-remark" style="margin-top: 20rpx;margin-bottom: 30rpx;">
			诊断：{{prescription.remark}}
		</view>
		<!-- 药品 -->
		<view class="prescription-yao" v-for="(item,index) in prescription.prescriptionMedicineList" :key="index">
			<view class="prescription-yao-top">
				{{item.name}} x {{item.goodsInfo.number}}
			</view>
			<view class="prescription-yao-btn">
				{{item.medicineUsage}}
			</view>
		</view>
		<view @click="goPayOrder(prescription)" class="prescription-save flex align-center justify-center">
			购买药品
		</view>
	</view>
</template>

<script setup>
	import {
		defineEmits
	} from 'vue';
	const {
		prescription
	} = defineProps({
		//处方信息
		prescription: {
			type: Object,
			default: () => {}
		}
	});
	// 定义可以触发的事件
	const emits = defineEmits(['goPayInfo']);
	//去购买
	const goPayOrder = (info) => {
		emits('goPayInfo', info)
	};
	//查看pdf处方
	const prewPdf = () => {
		// #ifdef H5
		window.location.href = prescription.prescriptionPdf;
		// #endif
		// #ifdef APP || MP-WEIXIN
		uni.downloadFile({
			url: prescription.prescriptionPdf,
			success: function(res) {
				var filePath = res.tempFilePath;
				uni.openDocument({
					filePath: filePath,
					showMenu: true,
					success: function(res) {
						console.log('打开文档成功');
					}
				});
			}
		});
		// #endif
	};
</script>

<style lang="scss">
	.prescription {
		width: calc(100% - 60rpx);
		height: auto;
		background: linear-gradient(to bottom, #ddffff 0%, #ffffff 50%);
		border-radius: 24rpx;
		padding: 30rpx;
		margin-top: 40rpx;
	}

	.prescription-title {
		width: 100%;

		.prescription-title-l {
			color: #333333;
			font-weight: bold;
		}

		.prescription-title-r {
			color: #01C3C5;
			font-size: 26rpx;
		}
	}

	.prescription-remark {
		margin-top: 40rpx;
		color: #8e8e8e;
	}

	.prescription-yao {
		margin-top: 20rpx;

		.prescription-yao-top {
			color: #333333;
			font-weight: bold;
		}

		.prescription-yao-btn {
			color: #8e8e8e;
			font-size: 26rpx;
			margin-top: 10rpx;
		}
	}

	.prescription-save {
		width: 100%;
		height: 70rpx;
		background-color: #01C3C5;
		margin-top: 30rpx;
		border-radius: 16rpx;
		color: #ffffff;
	}
</style>