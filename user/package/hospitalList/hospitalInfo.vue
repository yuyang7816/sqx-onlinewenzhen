<template>
	<view style="padding-bottom: 40rpx;">
		<!-- 自定义导航栏 -->
		<!-- #ifndef H5 -->
		<up-navbar :title="title" :autoBack="true" :leftIconColor="leftIconColor" :titleStyle="titleStyle"
			:bgColor="bgColor" :placeholder="false">
		</up-navbar>
		<!-- #endif -->
		<!-- 轮播图 -->
		<view class="swipers" v-if="hospitalInfo.hospitalImg.length>0">
			<swiper class="swipers" :indicator-dots="false" :autoplay="true" :interval="300" :duration="1000">
				<swiper-item class="swipers" v-for="(item,index) in hospitalInfo.hospitalImg" :key="index">
					<image class="swipers" :src="item" mode="aspectFill"></image>
				</swiper-item>
			</swiper>
		</view>
		<!-- 简介 -->
		<view class="info flex align-center justify-center">
			<view class="info-box">
				<view class="info-box-title">
					{{title}}
				</view>
				<view class="info-box-labe flex align-center">
					<view class="info-box-labes">
						{{hospitalInfo.hospitalLevel}}
					</view>
					<text v-if="hospitalInfo.goodProportion">
						<!-- 好评率第1 -->
						{{hospitalInfo.goodProportion}}
					</text>
					<text v-if="hospitalInfo.doctorCount && hospitalInfo.doctorCount>0">
						医生:{{hospitalInfo.doctorCount?hospitalInfo.doctorCount:0}}位
					</text>
				</view>
				<view class="info-box-titles">
					医院介绍
				</view>
				<view class="info-box-txt">
					{{hospitalInfo.hospitalDetails?hospitalInfo.hospitalDetails:'暂无'}}
				</view>
			</view>
		</view>
		<!-- tabs筛选 -->
		<!-- #ifdef H5 -->
		<up-sticky bgColor="#F5F7FF" customNavHeight="0">
		<!-- #endif -->
			<!-- #ifndef H5 -->
			<up-sticky bgColor="#F5F7FF">
			<!-- #endif -->
				<up-dropdown ref="uDropdownRef" :isBold="true" active-color="#01C3C5">
					<up-dropdown-item @change="changeEvaluate" v-model="comprehensive" title="综合推荐"
						:options="options1"></up-dropdown-item>
					<up-dropdown-item title="科室">
						<view class="epartmentList flex align-center justify-center">
							<view class="epartmentList-box">
								<view v-if="departmentList.value.length>0"
									class="epartmentList-box-list flex align-center justify-between">
									<scroll-view scroll-y="true" style="width: 40%;height: 500rpx;">
										<view @click="selectDepartment(index)"
											:class="departCurr==index?'epartmentList-box-list-itemAc':''"
											class="epartmentList-box-list-item"
											v-for="(item,index) in departmentList.value" :key="index">
											{{item.departmentName}}
										</view>
									</scroll-view>
									<up-line direction="col" color="#01C3C5" length="500rpx"></up-line>
									<scroll-view scroll-y="true" style="width: 55%;height: 500rpx;">
										<view @click="departChildCurr = index"
											:class="departChildCurr==index?'epartmentList-box-list-itemAc':''"
											class="epartmentList-box-list-item flex align-start justify-between"
											v-for="(item,index) in departmentListChild.value" :key="index">
											{{item.departmentName}}
											<up-icon v-if="departChildCurr==index" name="checkbox-mark" color="#01C3C5"
												size="22"></up-icon>
										</view>
									</scroll-view>
								</view>
								<empty style="padding-top: 20rpx;" contont="暂无科室"
									v-if="departmentList.value.length == 0" />

								<view v-if="departmentList.value.length > 0"
									class="epartmentList-btn flex align-center justify-center">
									<view @click="resetDepartment()"
										class="epartmentList-btn-i epartmentList-btn-ire flex align-center justify-center">
										重置
									</view>
									<view @click="confirmDepartment()"
										class="epartmentList-btn-i flex align-center justify-center">
										确认
									</view>
								</view>
							</view>
						</view>
					</up-dropdown-item>
					<up-dropdown-item @change="changePrice" v-model="price" title="价格"
						:options="options3"></up-dropdown-item>
				</up-dropdown>
			</up-sticky>
			<doctorItem :doctorItem="item" v-for="(item,index) in doctorList" :key="index" />
			<up-loadmore :status="status" v-if="doctorList.length>0" />
			<empty contont="暂无医生" v-if="doctorList.length == 0" />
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
		onPageScroll,
		onPullDownRefresh,
		onReachBottom
	} from '@dcloudio/uni-app';
	// 引入医生列表组件
	import doctorItem from '@/components/doctorItem/doctorItem.vue';
	//引入内容为空组件
	import empty from '@/components/empty/empty.vue';
	const {
		proxy
	} = getCurrentInstance()
	//加载状态
	const status = ref('loadmore');
	// 分页
	const page = ref(1);
	//总页数
	const pages = ref(1);
	const limit = ref(10);
	const title = ref('医院详情')
	const titleStyle = reactive({
		color: '#ffffff'
	})
	//综合推荐
	const comprehensive = ref('');
	//科室
	const epartment = ref(1);
	//价格
	const price = ref(1);
	const options1 = reactive([{
			label: '综合排序',
			value: '',
		},
		{
			label: '评分优先',
			value: 1,
		},
		// {
		// 	label: '距离优先',
		// 	value: 2,
		// }
	]);
	const options3 = reactive([{
			label: '从低到高',
			value: 1,
		},
		{
			label: '从高到低',
			value: 2,
		}
	]);
	const bgColor = ref('transparent'); //导航栏背景颜色
	const leftIconColor = ref('#ffffff'); //导航栏左侧图标颜色
	//医生列表
	const doctorList = reactive([]);
	const hospitalId = ref(''); //医院id
	const hospitalInfo = reactive({}); //医院详情
	//科室列表
	const departmentList = reactive([]);
	//子科室列表
	const departmentListChild = reactive([]);
	//一级科室下标
	const departCurr = ref(0);
	//二级科室下标
	const departChildCurr = ref(-1);
	// 科室id
	const departmentId = ref('');
	//下拉菜单的实例
	const uDropdownRef = ref(null);
	const sortByPrice = ref(1);
	const evaluate = ref('');
	onPageScroll(e => {
		// console.log(e)
		if (e.scrollTop >= 150) {
			bgColor.value = '#ffffff'
			leftIconColor.value = '#333333'
			titleStyle.color = '#333333'
		} else {
			bgColor.value = 'transparent'
			leftIconColor.value = '#ffffff'
			titleStyle.color = '#ffffff'
		}
	})
	onLoad(option => {
		if (option.name) {
			title.value = option.name
			uni.setNavigationBarTitle({
				title: option.name
			})
		}
		if (option.hospitalId) {
			hospitalId.value = option.hospitalId;
			getHospitalInfo();
			getDoctorList();
			getDepartmentList();
		};
	});
	onPullDownRefresh(() => {
		page.value = 1;
		getDoctorList();
	});
	onReachBottom(() => {
		if (page.value < pages.value) {
			page.value += 1
			getDoctorList();
		}
	});
	//关闭筛选菜单
	const closeDropdown = () => {
		uDropdownRef.value.close();
	};
	//科室筛选
	const confirmDepartment = () => {
		if (departChildCurr.value == -1) {
			uni.showToast({
				title: '请选择科室',
				icon: 'none'
			})
			return
		}
		departmentId.value = departmentListChild.value[departChildCurr.value].departmentId;
		page.value = 1;
		getDoctorList();
		closeDropdown();
	};
	//重置科室
	const resetDepartment = () => {
		departCurr.value = 0;
		departChildCurr.value = -1;
		departmentId.value = '';
		page.value = 1;
		getDoctorList();
		closeDropdown();
	};
	//切换科室
	const selectDepartment = (index) => {
		departCurr.value = index;
		departmentListChild.value = [...departmentList.value[index].departmentsList]
		departChildCurr.value = -1;
	};
	//获取科室列表
	// const getDepartmentList = () => {
	// 	let data = {
	// 		hospitalId: hospitalId.value
	// 	}
	// 	proxy.$http.get('/app/department/getDepartmentList', data).then(res => {
	// 		if (res.code == 0) {
	// 			if (res.data.length > 0) {
	// 				departmentList.value = res.data;
	// 				departmentListChild.value = [...res.data[0].departmentsList]
	// 			} else {
	// 				departmentList.value = [];
	// 			}

	// 		}
	// 	})
	// };
	//综合筛选
	const changeEvaluate = (e) => {
		page.value = 1
		evaluate.value = e
		getDoctorList();
	};
	//价格排序
	const changePrice = (e) => {
		page.value = 1
		sortByPrice.value = e
		console.log(e, '22222222')
		getDoctorList();
	};
	//医生列表
	const getDoctorList = () => {
		let data = {
			page: page.value,
			limit: limit.value,
			hospitalId: hospitalId.value,
			userId: uni.getStorageSync('userId'),
			departmentId: departmentId.value,
			sortByPrice: sortByPrice.value,
			evaluate: evaluate.value
		}
		proxy.$http.get('/app/user/getDoctorList', data).then(res => {
			uni.stopPullDownRefresh()
			if (res.code == 0) {
				pages.value = res.data.pages;
				if (page.value < pages.value) {
					status.value = 'loadmore'
				} else {
					status.value = 'nomore'
				}
				if (page.value == 1) {
					doctorList.splice(0, doctorList.length, ...res.data.records)
				} else {
					doctorList.push(...res.data.records)
				}
			}
		})
	};
	//医院详情
	const getHospitalInfo = () => {
		let data = {
			hospitalId: hospitalId.value
		}
		proxy.$http.get('/app/hospital/getHospitalInfo?hospitalId=5', data).then(res => {
			if (res.code == 0) {
				if (res.data.departmentList) {
					departmentList.value = res.data.departmentList;
					departmentListChild.value = [...res.data.departmentList[0].departmentsList]
				}
				if (res.data.hospitalImg) {
					res.data.hospitalImg = res.data.hospitalImg.split(',')
				} else {
					res.data.hospitalImg = []
				}

				Object.assign(hospitalInfo, res.data)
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
</script>

<style lang="scss">
	$primaryColor: #01C3C5;

	.swipers {
		width: 100%;
		height: 500rpx;
	}

	.info {
		width: 100%;
		height: auto;
		position: relative;
		margin-top: -160rpx;

		.info-box {
			width: calc(686rpx - 80rpx);
			height: 100%;
			background-color: #ffffff;
			border-radius: 46rpx;
			padding: 40rpx;
		}

		.info-box-title {
			color: #333333;
			font-size: 34rpx;
			font-weight: bold;
		}

		.info-box-labe {
			margin-top: 20rpx;

			.info-box-labes {
				background-color: #01C3C5;
				color: #ffffff;
				border-radius: 10rpx;
				font-size: 26rpx;
				padding: 4rpx 10rpx;
			}

			text {
				color: #41CBCD;
				font-size: 26rpx;
				margin-left: 24rpx;
			}
		}

		.info-box-titles {
			color: #333333;
			font-size: 30rpx;
			font-weight: bold;
			margin-top: 30rpx;
		}

		.info-box-txt {
			color: #333333;
			font-size: 26rpx;
			margin-top: 16rpx;
		}
	}

	.epartmentList {
		width: 100%;
		height: auto;
		background-color: #ffffff;

		.epartmentList-box {
			width: 686rpx;
			height: 100%;
			padding: 20rpx 0;
		}

		.epartmentList-box-list {
			width: 100%;

			.epartmentList-box-list-itemAc {
				color: #01C3C5 !important;
			}

			.epartmentList-box-list-item {
				padding: 20rpx 0;
			}
		}

		.epartmentList-btn {
			width: 100%;
			margin-top: 30rpx;

			.epartmentList-btn-ire {
				background-color: #999999 !important;
				margin-right: 30rpx;
			}

			.epartmentList-btn-i {
				width: 300rpx;
				height: 80rpx;
				border-radius: 40rpx;
				color: #ffffff;
				background-color: $primaryColor;
			}
		}
	}
</style>