<template>
	<view style="padding-bottom: 40rpx;">
		<!-- 患者信息 -->
		<up-form labelWidth="70" labelPosition="left" :labelStyle="{color:'#808080'}" :borderBottom="true"
			:model="froms" ref="form">
			<view class="fromInfo flex align-center justify-center">
				<view class="fromInfo-box">
					<view class="fromInfo-box-title">
						患者信息
					</view>
					<up-form-item class="fromInfo-box-item" label="姓名" :borderBottom="true">
						<up-input placeholder="请输入患者姓名" v-model="froms.name" border="none"></up-input>
					</up-form-item>
					<up-form-item class="fromInfo-box-item" label="证件号" :borderBottom="true">
						<up-input placeholder="请输入身份证号" type="idcard" v-model="froms.idNumber" border="none"></up-input>
					</up-form-item>
					<up-form-item class="fromInfo-box-item" label="性别" :borderBottom="true">
						<up-radio-group active-color="#01C3C5" v-model="froms.sex" placement="row">
							<up-radio :customStyle="{marginRight: '16rpx'}" label="男" :name="1">
							</up-radio>
							<up-radio label="女" :name="2">
							</up-radio>
						</up-radio-group>
					</up-form-item>
					<up-form-item @click="showAge = true" class="fromInfo-box-item" label="年龄" :borderBottom="false">
						<up-input readonly placeholder="请选择患者年龄" v-model="froms.age" border="none"></up-input>
						<template #right>
							<up-icon color="#808080" name="arrow-right"></up-icon>
						</template>
					</up-form-item>
				</view>
			</view>
			<view class="fromInfo flex align-center justify-center">
				<view class="fromInfo-box">
					<view class="fromInfo-box-title">
						患者情况
					</view>
					<up-form-item class="fromInfo-box-item" label="体重" :borderBottom="true">
						<up-input placeholder="请输入体重（kg）" type="digit" v-model="froms.weight" border="none"></up-input>
					</up-form-item>
					<up-form-item class="fromInfo-box-item" label="血型" :borderBottom="true">
						<up-input placeholder="请输入血型" v-model="froms.bloodType" border="none"></up-input>
					</up-form-item>
					<up-form-item class="fromInfo-box-item" label="过敏史" :borderBottom="true">
						<up-radio-group active-color="#01C3C5" v-model="froms.allergyHistory" placement="row">
							<up-radio :customStyle="{marginRight: '16rpx'}" label="无" :name="0">
							</up-radio>
							<up-radio label="有" :name="1">
							</up-radio>
						</up-radio-group>
					</up-form-item>
					<up-form-item class="fromInfo-box-item" label="肝功能" :borderBottom="true">
						<up-radio-group active-color="#01C3C5" v-model="froms.liverFunction" placement="row">
							<up-radio :customStyle="{marginRight: '16rpx'}" label="正常" :name="1">
							</up-radio>
							<up-radio label="异常" :name="0">
							</up-radio>
						</up-radio-group>
					</up-form-item>
					<up-form-item class="fromInfo-box-item" label="肾功能" :borderBottom="true">
						<up-radio-group active-color="#01C3C5" v-model="froms.renalFunction" placement="row">
							<up-radio :customStyle="{marginRight: '16rpx'}" label="正常" :name="1">
							</up-radio>
							<up-radio label="异常" :name="0">
							</up-radio>
						</up-radio-group>
					</up-form-item>
					<up-form-item class="fromInfo-box-item" label="吸烟史" :borderBottom="true">
						<up-radio-group active-color="#01C3C5" v-model="froms.isSmoke" placement="row">
							<up-radio :customStyle="{marginRight: '16rpx'}" label="无" :name="0">
							</up-radio>
							<up-radio label="有" :name="1">
							</up-radio>
						</up-radio-group>
					</up-form-item>
					<up-form-item class="fromInfo-box-item" label="饮酒史" :borderBottom="true">
						<up-radio-group active-color="#01C3C5" v-model="froms.isDrink" placement="row">
							<up-radio :customStyle="{marginRight: '16rpx'}" label="无" :name="0">
							</up-radio>
							<up-radio label="有" :name="1">
							</up-radio>
						</up-radio-group>
					</up-form-item>
					<up-form-item class="fromInfo-box-item" label="孕育史" :borderBottom="false">
						<up-radio-group active-color="#01C3C5" v-model="froms.isPregnant" placement="row">
							<up-radio :customStyle="{marginRight: '16rpx'}" label="无" :name="0">
							</up-radio>
							<up-radio label="怀孕中" :name="1">
							</up-radio>
							<up-radio label="哺乳中" :name="2">
							</up-radio>
						</up-radio-group>
					</up-form-item>
				</view>
			</view>
		</up-form>
		<view class="submit flex align-center justify-center">
			<view @click="saveBtn" class="submit-box flex align-center justify-center">
				保存
			</view>
		</view>
		<view v-if="infoId" class="submit flex align-center justify-center">
			<view @click="deleteInfo" style="background-color: #999999;"
				class="submit-box flex align-center justify-center">
				删除
			</view>
		</view>
		<!-- 年龄选择 -->
		<up-datetime-picker :minDate="minDate" @change="changeAge" :title="title" :formatter="formatter"
			:hasInput="false" @confirm="confirmAge" confirmColor="#01C3C5" :show="showAge" @cancel="closeAge"
			closeOnClickOverlay @close="closeAge" mode="date"></up-datetime-picker>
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
	} = getCurrentInstance();
	//患者信息
	const froms = reactive({
		name: '', //姓名
		idNumber: '', //证件号
		sex: 1, //性别 1男 2女
		age: '', //年龄
		weight: '', //体重
		bloodType: '', //血型
		allergyHistory: 0, //过敏史 0无 1有
		liverFunction: 0, //肝功能 0异常 1正常
		renalFunction: 0, //肾功能 0异常 1正常
		isSmoke: 0, //吸烟史 0无 1有
		isDrink: 0, //饮酒史 0无 1有
		isPregnant: 0, //孕育史 0无 1怀孕中 2哺乳中
	});
	//设置最小年龄
	const minDate = ref(new Date(1900, 0, 1).getTime());
	//是否显示年龄选择
	const showAge = ref(false)
	//年龄
	const title = ref('请选择年龄');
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
	const infoId = ref('')
	onLoad(option => {
		if (option.infoId) {
			infoId.value = option.infoId
			getInfo()
		}
	});
	//删除患者信息
	const deleteInfo = () => {
		uni.showModal({
			title: '提示',
			content: '确认删除吗？',
			confirmColor: '#01C3C5',
			complete(ret) {
				if (ret.confirm) {
					let data = {
						infoId: infoId.value,
						userId: uni.getStorageSync('userId')
					}
					proxy.$http.postT('/app/suffererInfo/deleteSufferer', data).then(res => {
						if (res.code == 0) {
							uni.showToast({
								title: '已删除'
							})
							setTimeout(() => {
								uni.navigateBack()
							}, 1000)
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
	//获取患者详情
	const getInfo = () => {
		let data = {
			infoId: infoId.value
		}
		proxy.$http.getT('/app/suffererInfo/getSuffererInfo?infoId=1', data).then(res => {
			if (res.code == 0) {
				let dataValue = res.data
				delete dataValue.createTime
				delete dataValue.userId
				Object.assign(froms, dataValue)
			} else {
				uni.showToast({
					title: res.msg,
					icon: 'none'
				})
				setTimeout(() => {
					uni.navigateBack()
				}, 1000)
			}
		})

	};
	//关闭弹窗
	const closeAge = () => {
		showAge.value = false
		title.value = '请选择年龄'
	};
	//确认年龄
	const confirmAge = (e) => {
		froms.age = calculateAge(e.value);
		closeAge();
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
	//保存/修改
	const saveBtn = () => {
		if (!froms.name) {
			uni.showToast({
				title: '请输入姓名',
				icon: 'none'
			})
			return
		}
		if (!froms.idNumber) {
			uni.showToast({
				title: '请输入证件号码',
				icon: 'none'
			})
			return
		}
		if (!froms.age) {
			uni.showToast({
				title: '请选择年龄',
				icon: 'none'
			})
			return
		}
		if (!froms.weight) {
			uni.showToast({
				title: '请输入体重',
				icon: 'none'
			})
			return
		}
		if (!froms.bloodType) {
			uni.showToast({
				title: '请输入血型',
				icon: 'none'
			})
			return
		}
		uni.showModal({
			title: '提示',
			content: '确认保存吗？',
			confirmColor: '#01C3C5',
			complete(ret) {
				if (ret.confirm) {
					let data = JSON.parse(JSON.stringify(froms));
					proxy.$http.postT('/app/suffererInfo/saveSuffererInfo', data).then(res => {
						if (res.code == 0) {
							uni.showToast({
								title: '保存成功',
								icon: 'none'
							})
							setTimeout(() => {
								uni.navigateBack()
							}, 1000)
						} else {
							uni.showToast({
								title: res.msg,
								icon: 'none'
							})
						}
					});
				}
			}
		})
	};
</script>

<style lang="scss">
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
	}

	.submit {
		width: 100%;
		height: auto;
		margin-top: 56rpx;

		.submit-box {
			width: 686rpx;
			height: 88rpx;
			background-color: #01C3C5;
			border-radius: 44rpx;
			color: #FFFFFF;
			font-size: 28rpx;
			font-weight: bold;
		}
	}
</style>