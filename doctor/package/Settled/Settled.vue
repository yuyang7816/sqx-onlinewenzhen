<template>
	<view style="padding-bottom: 40rpx;">
		<view class="status flex align-center justify-center" v-if="status == 0 || status == 2">
			<view class="status-box flex align-center justify-center" v-if="status == 0">
				认证审核中
			</view>
			<view class="status-box flex align-center justify-center" style="color: red;" v-if="status == 2">
				认证失败：{{examineRemarks}}
			</view>
		</view>
		<!-- 基本信息 -->
		<up-form labelWidth="140" :labelStyle="labelStyle" labelPosition="left" :model="from" ref="form">
			<view class="userInfo flex align-center justify-center">
				<view class="userInfo-box">
					<view class="userInfo-box-title">
						基本信息
					</view>
					<view class="" style="padding: 0 20rpx;">
						<up-form-item style="margin-top: 20rpx;" class="userInfo-box-item" required label="头像"
							:borderBottom="true">
							<view style="width: 100%;" class="flex align-center justify-end">
								<view class="userInfo-box-item-upimg" @click="upImg(1)">
									<image :src="from.realAvatar?from.realAvatar:'../../static/image/my/upImg.png'"
										mode="aspectFill"></image>
									<text>点击上传</text>
								</view>
							</view>
						</up-form-item>
						<up-form-item class="userInfo-box-item" required label="姓名" :borderBottom="true">
							<up-input inputAlign="right" v-model="from.realName" placeholder="请输入真实姓名"
								border="none"></up-input>
						</up-form-item>
						<up-form-item class="userInfo-box-item" required label="证件号" :borderBottom="true">
							<up-input inputAlign="right" v-model="from.idNumber" placeholder="请输入身份证号"
								border="none"></up-input>
						</up-form-item>
						<up-form-item class="userInfo-box-item" required label="性别" :borderBottom="true">
							<view class="flex align-center justify-end" style="width: 100%;">
								<up-radio-group activeColor="#01C3C5" style="width: fit-content;flex: none;"
									v-model="from.sex" placement="row">
									<up-radio label="男" :name="1">
									</up-radio>
									<up-radio label="女" :name="2">
									</up-radio>
								</up-radio-group>
							</view>
						</up-form-item>
						<up-form-item @click="getTitleList" class="userInfo-box-item" required label="职称"
							:borderBottom="true">
							<up-input readonly inputAlign="right" v-model="from.title" placeholder="请选择职称"
								border="none"></up-input>
							<template #right>
								<up-icon name="arrow-right" color="#808080"></up-icon>
							</template>
						</up-form-item>
						<up-form-item class="userInfo-box-item" required label="医师执业证书编号" :borderBottom="true">
							<up-input inputAlign="right" v-model="from.certificateNumber" placeholder="请输入医师执业证书编号"
								border="none"></up-input>
						</up-form-item>
						<up-form-item @click="showDepartment = true" class="userInfo-box-item" required label="所属科室"
							:borderBottom="true">
							<up-input readonly inputAlign="right" v-model="from.department" placeholder="请选择所属科室"
								border="none"></up-input>
							<template #right>
								<up-icon name="arrow-right" color="#808080"></up-icon>
							</template>
						</up-form-item>
						<up-form-item @click="goNav('/package/city/city')" class="userInfo-box-item" required
							label="所在城市" :borderBottom="true">
							<up-input readonly inputAlign="right" v-model="from.city" placeholder="请选择所在城市"
								border="none"></up-input>
							<template #right>
								<up-icon name="arrow-right" color="#808080"></up-icon>
							</template>
						</up-form-item>
						<up-form-item @click="getHospitalList" class="userInfo-box-item" label="医院"
							:borderBottom="false">
							<up-input readonly inputAlign="right" v-model="from.hospital" placeholder="请选择医院"
								border="none"></up-input>
							<template #right>
								<up-icon name="arrow-right" color="#808080"></up-icon>
							</template>
						</up-form-item>
					</view>

				</view>
			</view>
			<view class="userInfo flex align-center justify-center">
				<view class="userInfo-box">
					<view class="userInfo-box-title">
						个人资料
					</view>
					<view class="userInfo-box-items flex align-center">
						<text>*</text>
						自我介绍
					</view>
					<view class="userInfo-box-txt">
						<up-textarea v-model="from.selfIntroduction" border="none" style="background-color: #FAFAFA;"
							height="100" maxlength="200" count
							placeholder="输入您的个人简介，如学历，工作经验，工作介绍、您所擅长诊治的疾病名称,专业领域等~"></up-textarea>
					</view>
					<view class="userInfo-box-items flex align-center">
						<text>*</text>
						身份证照片
					</view>
					<view class="userInfo-box-imgs flex align-center justify-between">
						<view class="userInfo-box-imgs-i flex justify-center" @click="upImg(2)">
							<image :src="from.idCardFront?from.idCardFront:'../../static/image/my/zm.png'"
								mode="aspectFill"></image>
							<view class="userInfo-box-imgs-i-txt flex align-center justify-center">
								身份证人像面
							</view>
						</view>
						<view class="userInfo-box-imgs-i flex justify-center" @click="upImg(3)">
							<image :src="from.idCardBack?from.idCardBack:'../../static/image/my/fm.png'"
								mode="aspectFill"></image>
							<view class="userInfo-box-imgs-i-txt flex align-center justify-center">
								身份证国徽面
							</view>
						</view>
					</view>
					<view class="userInfo-box-items flex align-center">
						<text>*</text>
						医师执业资格证书
					</view>
					<view class="userInfo-box-zgz flex align-center justify-center" @click="upImg(4)">
						<image class="userInfo-box-zgzs" v-if="from.certificateImage" :src="from.certificateImage"
							mode="aspectFill"></image>
						<image v-if="!from.certificateImage" src="../../static/image/my/came.png"
							style="width: 50rpx;height: 42rpx;" mode="aspectFill"></image>
						<text v-if="!from.certificateImage">上传证书</text>
					</view>
					<view class="userInfo-box-tips">
						图片应清晰展示证书编码,发证时间,执业地点,执业范围。
					</view>
				</view>
			</view>
		</up-form>

		<view v-if="status == -1 || status == 2" class="bottomBtnxy flex align-center justify-center">
			<up-checkbox-group @change="changeXy">
				<up-checkbox shape="circle" activeColor="#01C3C5" v-model:checked="check">
				</up-checkbox>
			</up-checkbox-group>
			<view @click.stop.prevent="check = !check" class="flex align-center">
				我已阅读并同意<text
					@tap.stop.prevent="goNav('/package/setting/xieyi?title=在线问诊平台互联网医院使用协议'+'&type=816')">《在线问诊平台互联网医院使用协议》</text>
			</view>
		</view>
		<view v-if="status == -1 || status == 2" class="bottomBtn flex align-center justify-center">
			<view @click="submitFrom" class="bottomBtn-box flex align-center justify-center">
				{{id?'修改':'提交'}}
			</view>
		</view>
		<!-- 职称选择器 -->
		<up-picker confirmColor="#01C3C5" closeOnClickOverlay @confirm="confirmTitle" @close="cancelTitle"
			@cancel="cancelTitle" :show="showTitle" :columns="columnsTtile"></up-picker>
		<!-- 科室选择器 -->
		<up-picker confirmColor="#01C3C5" :show="showDepartment" ref="uPickerRef" :closeOnClickOverlay="true"
			@cancel="cancelDepartment" :columns="columns" @confirm="confirmDepartment" @change="changeHandler"
			@close="cancelDepartment"></up-picker>
		<!-- 医院选择器 -->
		<up-picker confirmColor="#01C3C5" closeOnClickOverlay @confirm="confirmHospital" @close="cancelHospital"
			@cancel="cancelHospital" :show="showHospital" :columns="columnsHospitalList"></up-picker>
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
	} from '@dcloudio/uni-app'
	const {
		proxy
	} = getCurrentInstance();
	import config from '@/common/config.js';
	const showDepartment = ref(false); //是否显示科室选择器
	const columns = reactive([]);
	const childColumns = reactive([]);
	const from = reactive({
		realAvatar: '', //头像
		realName: '', //名称
		idNumber: '', //身份证
		sex: 1, //性别 1:男 2:女
		title: '', //职称
		certificateNumber: '', //医师执业证书编号
		department: '', //科室
		departmentId: '', //科室id
		city: '', //所在城市
		hospital: '', //医院
		hospitalId: '', //医院id
		selfIntroduction: '', //介绍
		idCardFront: '', //身份证人面像
		idCardBack: '', //身份证国徽面
		certificateImage: '', //执业证书
	});
	//是否显示职称选择器
	const showTitle = ref(false);
	//职称列表
	const columnsTtile = reactive([]);
	const check = ref(false);
	const labelStyle = reactive({
		color: '#808080'
	});
	//科室列表
	const departmentList = reactive([]);
	//是否打开医院选择器
	const showHospital = ref(false);
	//医院列表
	const hospitalList = reactive([]);
	//选择器的医院列表
	const columnsHospitalList = reactive([]);
	//认证状态
	const status = ref(-1);
	//审核备注
	const examineRemarks = ref('');
	//认证id
	const id = ref('');
	const goNav = (url) => {
		uni.navigateTo({
			url: url
		})
	};
	/**
	 * type 1:头像 2:人像面 3:国徽面 4:执业证书
	 * @param {*} type
	 */
	const upImg = (type) => {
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
							if (type == 1) { //头像
								from.realAvatar = url.data
							} else if (type == 2) { //人面像
								from.idCardFront = url.data
							} else if (type == 3) { //国徽面
								from.idCardBack = url.data
							} else { //职业证书
								from.certificateImage = url.data
							}
						} else {
							uni.showToast({
								title: url.msg,
								icon: 'none'
							})
						}

						uni.hideLoading();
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
	onLoad(option => {
		getDepartmentList()
		getMyUserCertification();
	});
	onShow(() => {
		uni.$once('city', cityName => {
			from.city = cityName
		})
	});
	//获取认证信息详情
	const getMyUserCertification = () => {
		proxy.$http.getT('/app/userCertification/getMyUserCertification').then(res => {
			if (res.code == 0) {
				if (!res.data && !res.data.id) {
					return
				}
				status.value = res.data.status;
				examineRemarks.value = res.data.examineRemarks;
				id.value = res.data.id
				from.realAvatar = res.data.realAvatar //头像
				from.realName = res.data.realName //名称
				from.idNumber = res.data.idNumber //身份证
				from.sex = res.data.sex //性别 1:男 2:女
				from.title = res.data.title //职称
				from.certificateNumber = res.data.certificateNumber //医师执业证书编号
				from.department = res.data.departmentName //科室
				from.departmentId = res.data.departmentId //科室id
				if (res.data.hospitalId) {
					from.hospital = res.data.hospitalName //医院
					from.hospitalId = res.data.hospitalId //医院id
				}
				from.city = res.data.city //医院id
				from.selfIntroduction = res.data.selfIntroduction //介绍
				from.idCardFront = res.data.idCardFront //身份证人面像
				from.idCardBack = res.data.idCardBack //身份证国徽面
				from.certificateImage = res.data.certificateImage //执业证书


			} else {
				uni.showToast({
					title: res.msg,
					icon: 'none'
				})
			}
		})
	};
	//选择协议回掉
	const changeXy = (e) => {
		check.value = !check.value;
	};
	//提交认证
	const submitFrom = () => {
		if (!from.realAvatar) {
			uni.showToast({
				title: '请上传头像',
				icon: 'none'
			})
			return
		}
		if (!from.realName) {
			uni.showToast({
				title: '请输入真实姓名',
				icon: 'none'
			})
			return
		}
		if (!from.idNumber) {
			uni.showToast({
				title: '请输入身份证号',
				icon: 'none'
			})
			return
		}
		if (!from.title) {
			uni.showToast({
				title: '请选择职称',
				icon: 'none'
			})
			return
		}
		if (!from.certificateNumber) {
			uni.showToast({
				title: '请输入医师执业证书编号',
				icon: 'none'
			})
			return
		}
		if (!from.departmentId) {
			uni.showToast({
				title: '请选择科室',
				icon: 'none'
			})
			return
		}
		if (!from.city) {
			uni.showToast({
				title: '请选择所在城市',
				icon: 'none'
			})
			return
		}
		if (!from.selfIntroduction) {
			uni.showToast({
				title: '请输入自我介绍',
				icon: 'none'
			})
			return
		}
		if (!from.idCardFront) {
			uni.showToast({
				title: '请上传人面像',
				icon: 'none'
			})
			return
		}
		if (!from.idCardBack) {
			uni.showToast({
				title: '请上传国徽面',
				icon: 'none'
			})
			return
		}
		if (!from.certificateImage) {
			uni.showToast({
				title: '请上传医师执业资格证书',
				icon: 'none'
			})
			return
		}
		if (!check.value) {
			uni.showToast({
				title: '请阅读并同意《在线问诊平台互联网医院使用协议》',
				icon: 'none'
			})
			return
		}
		let data = JSON.parse(JSON.stringify(from))
		if (id.value) {
			data.id = id.value
		}
		proxy.$http.postT('/app/userCertification/saveUserCertification', data).then(res => {
			if (res.code == 0) {
				uni.showToast({
					title: '提交成功',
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
		})

	};
	//选择医院
	const confirmHospital = (e) => {
		console.log(e.indexs[0])
		from.hospitalId = hospitalList[e.indexs[0]].hospitalId;
		from.hospital = hospitalList[e.indexs[0]].hospitalName;
		cancelHospital();
	};
	//关闭医院选择器
	const cancelHospital = () => {
		showHospital.value = false
	};
	//获取医院列表
	const getHospitalList = () => {
		if (!from.city) {
			uni.showToast({
				title: '请选择所在城市',
				icon: 'none'
			})
			return
		}
		let data = {
			city: from.city
		}
		proxy.$http.get('/app/hospital/getHospitalList', data).then(res => {
			if (res.code == 0) {
				if (res.data.records.length > 0) {
					let list = []
					res.data.records.map(item => {
						list.push(item.hospitalName)
					})
					hospitalList.splice(0, hospitalList.length, ...res.data.records)
					columnsHospitalList.splice(0, columnsHospitalList.length, list)
					showHospital.value = true
				} else {
					uni.showToast({
						title: '暂无可选医院',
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
	//选择职称
	const confirmTitle = (e) => {
		from.title = e.value[0]
		cancelTitle();
	};
	//关闭职称选择器
	const cancelTitle = () => {
		showTitle.value = false
	};
	//获取职称选择列表
	const getTitleList = () => {
		let data = {
			type: '职称'
		}
		proxy.$http.get('/app/dict/selectDictList', data).then(res => {
			if (res.code == 0) {
				if (res.data.length > 0) {
					let arr = [];
					res.data.map(item => {
						arr.push(item.value)
					})
					columnsTtile.splice(0, columnsTtile.length, arr)
					console.log(columnsTtile)
					showTitle.value = true
				} else {
					uni.showToast({
						title: '暂无可选职称',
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
	//选择科室
	const confirmDepartment = (e) => {
		console.log(e.indexs[0])
		if (departmentList[e.indexs[0]].departmentsList.length > 0) {
			from.departmentId = departmentList[e.indexs[0]].departmentsList[e.indexs[1]].departmentId;
			from.department = departmentList[e.indexs[0]].departmentsList[e.indexs[1]].departmentName;
		} else { //如果没有子级科室，那么就拿父级科室id
			from.departmentId = departmentList[e.indexs[0]].departmentId;
			from.department = departmentList[e.indexs[0]].departmentName;
		}
		cancelDepartment();
	};
	//获取科室列表
	const getDepartmentList = () => {
		proxy.$http.get('/app/department/getDepartmentList').then(res => {
			if (res.code == 0) {
				// columns
				let arr1 = []
				let arr2 = []
				departmentList.splice(0, departmentList.length, ...res.data)
				res.data.map(item => {
					arr1.push(item.departmentName)
					childColumns.push(item.departmentsList)
				})
				res.data[0].departmentsList.map(ite => {
					arr2.push(ite.departmentName)
				})
				columns[0] = arr1
				columns[1] = arr2
			}
		})
	};
	//关闭科室选择器
	const cancelDepartment = () => {
		showDepartment.value = false
	};
	//切换的时候动态设置二级的值
	const changeHandler = (e) => {
		const {
			columnIndex,
			index,
			indexs,
			picker
		} = e;

		if (columnIndex === 0) {
			// console.log(e)
			let col = childColumns[index];
			let arr = []
			if (col.length > 0) {
				col.map(item => {
					arr.push(item.departmentName)
				})
			} else {
				arr = [columns[0][indexs[0]]]
			}

			columns[1] = arr
			// console.log(arr)
		}
	};
</script>

<style lang="scss">
	.status {
		width: 100%;
		height: auto;
		margin-top: 20rpx;

		.status-box {
			width: 686rpx;
			height: 100%;
			background-color: #ffffff;
			border-radius: 24rpx;
			padding: 20rpx 0;
			color: #01C3C5;
		}
	}

	.userInfo {
		width: 100%;
		height: auto;
		margin-top: 20rpx;

		.userInfo-box {
			width: calc(686rpx - 60rpx);
			height: 100%;
			padding: 30rpx;
			background-color: #ffffff;
			border-radius: 24rpx;
		}

		.userInfo-box-title {
			color: #333333;
			font-size: 32rpx;
			font-weight: bold;
		}

		.userInfo-box-item {
			margin-bottom: 20rpx;

			.userInfo-box-item-upimg {
				display: flex;
				align-items: center;
				justify-content: center;
				flex-direction: column;

				image {
					width: 88rpx;
					height: 88rpx;
					border-radius: 50%;
				}

				text {
					color: #96979B;
					font-size: 24rpx;
				}
			}
		}

		.userInfo-box-items {
			margin-top: 40rpx;
			color: #808080;
			font-size: 28rpx;

			text {
				color: #FF0000;
			}
		}

		.userInfo-box-txt {
			margin-top: 20rpx;
		}

		.userInfo-box-imgs {
			width: 100%;
			margin-top: 30rpx;

			.userInfo-box-imgs-i {
				width: 306rpx;
				height: 280rpx;
				background-color: #FAFAFA;
				border-radius: 12rpx;
				position: relative;

				image {
					width: 240rpx;
					height: 166rpx;
					border-radius: 12rpx;
					margin-top: 34rpx;
				}

				.userInfo-box-imgs-i-txt {
					width: 100%;
					position: absolute;
					left: 0;
					bottom: 0;
					background-color: #01C3C5;
					color: #ffffff;
					border-radius: 0 0 12rpx 12rpx;
					padding: 6rpx 0;
				}
			}
		}

		.userInfo-box-zgz {
			width: 100%;
			height: 200rpx;
			background-color: #FAFAFA;
			border-radius: 18rpx;
			margin-top: 20rpx;
			flex-direction: column;
			font-weight: normal !important;

			.userInfo-box-zgzs {
				width: 100%;
				height: 100%;
				border-radius: 18rpx;
			}

			text {
				color: #D6D6D6;
				font-size: 24rpx;
				margin-top: 10rpx;
			}
		}

		.userInfo-box-tips {
			color: #01C3C5;
			font-size: 24rpx;
			margin-top: 30rpx;
			text-align: center;
		}
	}

	.bottomBtnxy {
		width: 100%;
		color: #999999;
		font-size: 24rpx;
		margin-top: 100rpx;

		text {
			color: #01C3C5;
		}
	}

	.bottomBtn {
		width: 100%;
		height: auto;
		margin-top: 20rpx;

		.bottomBtn-box {
			width: 686rpx;
			height: 88rpx;
			background-color: #01C3C5;
			border-radius: 44rpx;
			color: #ffffff;
			font-size: 28rpx;
			font-weight: bold;
		}
	}
</style>