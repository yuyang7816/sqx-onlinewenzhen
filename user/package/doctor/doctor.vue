<template>
	<view style="padding-bottom: 180rpx;">
		<!-- 基本信息 -->
		<view class="topInfo flex align-center justify-center">
			<view class="topInfo-box">
				<view class="topInfo-boxs flex align-center justify-between">
					<view class="topInfo-boxs-l">
						<view class="topInfo-boxs-l-title flex align-center">
							{{doctorInfo.realName?doctorInfo.realName:''}}
							<image src="../static/images/doctor/rz.png" mode=""></image>
							<text>已认证</text>
						</view>
						<view class="topInfo-boxs-l-ks flex align-center">
							{{doctorInfo.title?doctorInfo.title:''}}
							<up-line direction="col" margin="0 10rpx" color="#DFE6E1" length="22rpx"></up-line>
							{{doctorInfo.departmentName?doctorInfo.departmentName:''}}
						</view>
						<view class="topInfo-boxs-l-yy flex align-center">
							<view class="topInfo-boxs-l-yy-t">
								{{doctorInfo.hospitalLevel?doctorInfo.hospitalLevel:''}}
							</view>
							<text v-if="doctorInfo.hospitalName">{{doctorInfo.hospitalName}}</text>
						</view>
						<view class="topInfo-boxs-l-num flex align-center">
							评分
							<text>{{doctorInfo.finalScore?doctorInfo.finalScore:5}}</text>
							<up-line direction="col" margin="0 10rpx" color="#DFE6E1" length="22rpx"></up-line>
							接诊量
							<text>{{doctorInfo.serviceCount?doctorInfo.serviceCount:0}}</text>
							<!-- <up-line direction="col" margin="0 10rpx" color="#DFE6E1" length="22rpx"></up-line>
							认可度
							<text>520</text> -->
						</view>
					</view>
					<view class="topInfo-boxs-r">
						<view class="topInfo-boxs-r-avatar">
							<view class="topInfo-boxs-r-avatars flex align-center justify-center">
								<image :src="doctorInfo.realAvatar?doctorInfo.realAvatar:'/static/logo.png'"
									mode="aspectFill"></image>
							</view>
							<view class="topInfo-boxs-r-avatar-txt flex align-center justify-center">
								<view>

								</view>
								{{doctorInfo.shopState === 1?'在线':'离线'}}
							</view>
						</view>
						<view @click="setFollow(doctorInfo.follow)"
							class="topInfo-boxs-r-flowll flex align-center justify-center">
							<image src="../static/images/doctor/guanzhu.png" mode=""></image>
							{{doctorInfo.follow?'已关注':'关注'}}
						</view>
					</view>
				</view>
				<view class="topInfo-box-label flex align-center flex-wrap">
					<view class="topInfo-box-label-item" v-for="(item,index) in evaluateTagList" :key="index">
						{{item}}
					</view>
				</view>
			</view>
		</view>
		<!-- 介绍 -->
		<view class="introduce flex align-center justify-center">
			<view class="introduce-box">
				<view class="introduce-box-title flex align-center justify-between">
					擅长与简介
				</view>
				<view class="introduce-box-txt">
					<up-parse style="font-size: 26rpx;" :content="doctorInfo.selfIntroduction"></up-parse>
				</view>
			</view>
		</view>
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
		<!-- 评价 -->
		<view class="pingjia flex align-center justify-center" v-if="commentList.length>0">
			<view class="pingjia-box">
				<view class="pingjia-box-title flex align-center justify-between">
					患者评价
					<view @click="goNav('/package/doctor/evaluate?riderUserId='+riderUserId)"
						class="pingjia-box-title-r flex align-center">
						全部
						<up-icon name="arrow-right" color="#999999" size="14"></up-icon>
					</view>
				</view>
				<view :style="index == (commentList.length-1)?'border:none;':''" class="pingjia-box-item"
					v-for="(item,index) in commentList" :key="index">
					<view class="pingjia-box-item-info flex align-center">
						<image :src="item.userAvatar?item.userAvatar:'../../static/logo.png'" mode="aspectFill"></image>
						<view class="pingjia-box-item-info-txt">
							<view class="pingjia-box-item-info-txt-name flex align-center">
								{{item.userName?item.userName:'匿名用户'}}
								<image v-if="item.userIsVip === 1" src="../static/images/doctor/vipIcon.png" mode="">
								</image>
							</view>
							<view class="pingjia-box-item-info-txt-rate">
								<up-rate :count="5" activeColor="#01C3C5" inactiveIcon="star-fill"
									inactiveColor="#E2E2E2" v-model="item.satisfactionFlag"></up-rate>
							</view>
						</view>
					</view>
					<view class="pingjia-box-item-contont">
						{{item.evaluateMessage}}
					</view>
					<view class="pingjia-box-item-time flex align-center justify-between">
						<text>问诊类型：{{item.indentType == 1?'图文咨询':(item.indentType==2?'电话咨询':(item.indentType == 3?'语音咨询':'视频咨询'))}}</text>
						<text>{{item.createTime?item.createTime:''}}</text>
					</view>
				</view>
			</view>
		</view>
		<!-- 底部操作按钮 -->
		<view class="bottomTool flex align-center justify-center">
			<view class="bottomTool-box flex align-center justify-between">
				<view @click="sharUrl()" class="bottomTool-box-i flex align-center justify-center">
					<image src="../../static/image/index/share.png" mode=""></image>
					<text>分享</text>
				</view>
				<view @click="goNav('/package/doctor/report?byUserId='+doctorInfo.userId)"
					class="bottomTool-box-i flex align-center justify-center">
					<image src="../../static/image/index/jb.png" mode=""></image>
					<text>举报</text>
				</view>
				<view v-if="classTypeList.length>0"
					@click="goNav('/package/order/order?current='+current+'&riderUserId='+riderUserId)"
					class="bottomTool-box-btn flex align-center justify-center">
					{{classTypeList[current].title}}(¥{{classTypeList[current].money}}元/次)
				</view>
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
	const {
		proxy
	} = getCurrentInstance();
	import {
		onLoad
	} from '@dcloudio/uni-app';
	//当前选择的服务
	const current = ref(0);
	// 服务选择
	const classTypeList = reactive([]);
	//选择服务
	const selectClassType = (index) => {
		current.value = index
	};
	//标签
	const evaluateTagList = reactive([]);
	//评价列表
	const commentList = reactive([]);
	// 跳转
	const goNav = (url) => {
		if (uni.getStorageSync('token')) {
			uni.navigateTo({
				url: url
			})
		} else {
			uni.navigateTo({
				url: '/pages/public/login'
			})
		}

	};
	//医生userId
	const riderUserId = ref('');
	//医生信息
	const doctorInfo = reactive({});
	const tuiguang1 = ref('');
	const invitationCode = ref('');
	const url = ref('');
	onLoad((options) => {
		//如果有分享携带的邀请码则存入缓存
		if (options.inviterCode) {
			uni.setStorageSync('inviterCode', options.inviterCode)
		}
		invitationCode.value = uni.getStorageSync('invitationCode')
		getSharePage();
		if (options.name) {
			uni.setNavigationBarTitle({
				title: options.name + '医生'
			})
		}
		if (options.riderUserId) {
			riderUserId.value = options.riderUserId
			getDoctorInfo()
			getUserEvaluateList();
		}
	});
	//获取分享配置
	const getSharePage = () => {
		proxy.$http.getT('/app/common/type/276').then(res => {
			if (res.code === 0) {
				if (res.data && res.data.value) {
					tuiguang1.value = res.data.value;
				}
			}
		});
		proxy.$http.getT('/app/common/type/19').then(ress => {
			if (ress.code === 0) {
				if (ress.data && ress.data.value) {
					url.value = ress.data.value;
				} else {
					url.value = proxy.$publicYuMing() + '/?invitation=' + invitationCode.value;
				}
			}
		});
	};
	//分享
	const sharUrl = () => {
		// #ifdef H5
		let relationId = invitationCode.value;
		uni.showModal({
			title: '文案推广',
			content: tuiguang1.value + relationId + '\n' + url.value + '/package/doctor/doctor/?riderUserId=' +
				riderUserId.value + '&inviterCode=' + relationId,
			showCancel: true,
			cancelText: '关闭',
			confirmText: '一键复制',
			confirmColor: '#01C3C5',
			success: res => {
				if (res.confirm) {
					uni.setClipboardData({
						data: url.value + '/package/doctor/doctor/?riderUserId=' + riderUserId
							.value + '&inviterCode=' + relationId,
						success: function() {
							console.log('success');
							uni.showToast({
								title: '复制成功',
								icon: 'none'
							})
						}
					});
				}
			}
		});
		// #endif
	};
	//获取医生信息
	const getDoctorInfo = () => {
		let data = {
			userId: uni.getStorageSync('userId'),
			riderUserId: riderUserId.value
		}
		proxy.$http.getT('/app/user/getDoctorInfo', data).then(res => {
			if (res.code == 0) {
				if (res.data.realName) {
					uni.setNavigationBarTitle({
						title: res.data.realName + '医生'
					})
				}
				Object.assign(doctorInfo, res.data)
				classTypeList.splice(0, classTypeList.length, ...res.data.doctorMoneyList)
				if (res.data.evaluateTagList) {
					evaluateTagList.splice(0, evaluateTagList.length, ...res.data.evaluateTagList)
				}
			}
		})
	};
	//获取评价列表
	const getUserEvaluateList = () => {
		let data = {
			page: 1,
			limit: 3,
			riderUserId: riderUserId.value
		}
		proxy.$http.getT('/app/evaluate/getDoctorEvaluateList', data).then(res => {
			if (res.code == 0) {
				commentList.splice(0, commentList.length, ...res.data.records)
			}
		})

	};
	//关注/取消关注
	const setFollow = (follow) => {
		let data = {
			byUserId: riderUserId.value
		}
		proxy.$http.postT('/app/follow/saveFollow', data).then(res => {
			if (res.code == 0) {
				uni.showToast({
					title: follow ? '已取消' : '已关注',
					icon: 'none'
				})
				getDoctorInfo()
			}
		})
	};
</script>

<style lang="scss">
	.topInfo {
		width: 100%;
		height: auto;
		margin-top: 20rpx;

		.topInfo-box {
			width: calc(686rpx - 40rpx);
			height: 100%;
			background-color: #ffffff;
			border-radius: 24rpx;
			padding: 40rpx 20rpx;
		}

		.topInfo-boxs-l-title {
			color: #1A1A1A;
			font-size: 40rpx;
			font-weight: bold;

			image {
				width: 28rpx;
				height: 34rpx;
				margin-left: 20rpx;
			}

			text {
				color: #E9BD6B;
				font-size: 26rpx;
				font-weight: bold;
				margin-left: 10rpx;
			}
		}

		.topInfo-boxs-l-ks {
			color: #1A1A1A;
			font-size: 28rpx;
			margin-top: 20rpx;
		}

		.topInfo-boxs-l-yy {
			margin-top: 20rpx;

			.topInfo-boxs-l-yy-t {
				background-color: #01C3C5;
				font-size: 26rpx;
				color: #ffffff;
				padding: 2rpx 10rpx;
				border-radius: 8rpx;
			}

			text {
				color: #333333;
				font-size: 28rpx;
				margin-left: 20rpx;
			}
		}

		.topInfo-boxs-l-num {
			color: #999999;
			font-size: 24rpx;
			margin-top: 30rpx;

			text {
				color: #E9BD6B;
				font-size: 36rpx;
				margin-left: 8rpx;
			}
		}

		.topInfo-boxs-r {
			.topInfo-boxs-r-avatar {
				position: relative;
			}

			.topInfo-boxs-r-avatars {
				width: 134rpx;
				height: 134rpx;
				border-radius: 50%;
				border: 1px solid #01C3C5;

				image {
					width: 130rpx;
					height: 130rpx;
					border-radius: 50%;
				}
			}

			.topInfo-boxs-r-avatar-txt {
				background-color: #01C3C5;
				color: #ffffff;
				font-size: 24rpx;
				position: absolute;
				left: 50%;
				bottom: 0;
				transform: translate(-50%, 0);
				border-radius: 6rpx;
				width: 80rpx;

				view {
					width: 8rpx;
					height: 8rpx;
					background-color: #ffffff;
					border-radius: 50%;
				}
			}

			.topInfo-boxs-r-flowll {
				margin-top: 20rpx;
				border: 1px solid #01C3C5;
				color: #01C3C5;
				font-size: 28rpx;
				margin-right: 4rpx;
				border-radius: 28rpx;
				padding: 6rpx;

				image {
					width: 34rpx;
					height: 30rpx;
				}
			}
		}

		.topInfo-box-label {
			margin-top: 14rpx;

			.topInfo-box-label-item {
				background-color: #F5FFFE;
				color: #01C3C5;
				font-size: 26rpx;
				border-radius: 6rpx;
				margin-right: 10rpx;
				margin-top: 10rpx;
				padding: 10rpx 12rpx;
			}
		}
	}

	.introduce {
		width: 100%;
		height: auto;
		margin-top: 20rpx;

		.introduce-box {
			width: calc(686rpx - 60rpx);
			height: 100%;
			background-color: #ffffff;
			border-radius: 24rpx;
			padding: 34rpx 30rpx;
		}

		.introduce-box-title {
			color: #333333;
			font-size: 32rpx;
			font-weight: bold;

			.introduce-box-titler {
				color: #999999;
				font-size: 26rpx;
				font-weight: normal;
			}
		}

		.introduce-box-txt {
			color: #4D4D4D;
			margin-top: 30rpx;
		}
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

	.pingjia {
		width: 100%;
		height: auto;
		margin-top: 20rpx;

		.pingjia-box {
			width: calc(686rpx - 60rpx);
			height: 100%;
			background-color: #ffffff;
			border-radius: 24rpx;
			padding: 30rpx;
		}

		.pingjia-box-title {
			color: #333333;
			font-size: 32rpx;
			font-weight: bold;

			.pingjia-box-title-r {
				color: #999999;
				font-size: 26rpx;
				font-weight: normal;
			}
		}

		.pingjia-box-item {
			margin-top: 40rpx;
			padding-bottom: 30rpx;
			border-bottom: 1px solid #F5F5F5;

			.pingjia-box-item-info {
				image {
					width: 70rpx;
					height: 70rpx;
					border-radius: 50%;
					margin-right: 14rpx;
				}
			}

			.pingjia-box-item-info-txt {
				.pingjia-box-item-info-txt-name {
					color: #333333;
					font-size: 28rpx;
					font-weight: bold;

					image {
						width: 80rpx;
						height: 30rpx;
						margin-left: 16rpx;
						border-radius: 0;
					}
				}

				.pingjia-box-item-info-txt-rate {
					margin-top: 4rpx;
					margin-left: -4rpx;
				}
			}

			.pingjia-box-item-contont {
				color: #333333;
				font-size: 28rpx;
				margin-top: 20rpx;
			}

			.pingjia-box-item-time {
				margin-top: 20rpx;

				text {
					color: #999999;
					font-size: 24rpx;
				}
			}
		}
	}

	.bottomTool {
		width: 100%;
		height: 155rpx;
		background-color: #ffffff;
		position: fixed;
		left: 0;
		bottom: 0;

		.bottomTool-box {
			width: 686rpx;
			height: 88rpx;
		}

		.bottomTool-box-i {
			flex-direction: column;

			image {
				width: 40rpx;
				height: 40rpx;
			}

			text {
				color: #666666;
				font-size: 26rpx;
			}
		}

		.bottomTool-box-btn {
			width: 500rpx;
			height: 88rpx;
			background-color: #01C3C5;
			border-radius: 44rpx;
			color: #ffffff;
			font-size: 30rpx;
			font-weight: bold;
		}
	}
</style>