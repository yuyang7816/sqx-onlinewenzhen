<template>
	<view class="login flex align-center justify-center">
		<view class="logo flex align-center justify-center">
			<image src="/static/logo.png" mode=""></image>
		</view>
		<view class="loginInp flex align-center justify-center">
			<view class="loginInp-box">
				<up-input style="height: 64rpx;" v-model="phone" maxlength="11" type="number" border="bottom"
					placeholder="请输入手机号" prefixIcon="/static/image/login/phone.png"></up-input>
			</view>
		</view>
		<view class="loginInp flex align-center justify-center">
			<view class="loginInp-box flex align-center" style="border-bottom: 0.5px solid #dadbde;">
				<up-input style="height: 64rpx;" v-model="code" border="bottom" placeholder="请输入验证码"
					prefixIcon="/static/image/login/password.png"></up-input>
				<view @click="getCode()" :class="timer?'activeCode':''" class="loginInpCode">
					{{text}}
				</view>
			</view>
		</view>
		<view class="loginInp flex align-center justify-center">
			<view class="loginInp-box">
				<up-input style="height: 64rpx;" type="password" v-model="password" border="bottom" placeholder="请输入新密码"
					prefixIcon="/static/image/login/password.png"></up-input>
			</view>
		</view>
		<view class="loginBtn flex align-center justify-center">
			<view @click="rustPwd()" class="loginBtn-box flex align-center justify-center">
				重置密码
			</view>
		</view>
	</view>
</template>

<script setup>
	import {
		ref,
		getCurrentInstance
	} from 'vue';
	const {
		proxy
	} = getCurrentInstance();
	//手机号
	const phone = ref('');
	//密码
	const password = ref('');
	//验证码
	const code = ref('');
	//倒计时
	const countDown = ref(60);
	//倒计时定时器
	const timer = ref(null);
	const text = ref('获取验证码')
	//跳转
	const goNav = (url) => {
		uni.navigateTo({
			url: url
		})
	}
	//获取验证码
	const getCode = () => {
		if (timer.value) {
			return
		}
		if (phone.value == '') {
			uni.showToast({
				title: '请输入手机号',
				icon: 'none'
			})
			return
		}
		proxy.$http.get(`/app/Login/sendMsg/${phone.value}/forget`).then(res => {
			if (res.code == 0) {
				uni.showToast({
					title: '验证码已发送',
					icon: 'none'
				})
				timer.value = setInterval(() => {
					countDown.value--;
					if (countDown.value == 0) {
						clearInterval(timer.value)
						timer.value = null;
						countDown.value = 60;
						text.value = '获取验证码'
					} else {
						text.value = countDown.value + 's后重新获取'
					}
				}, 1000)
			} else {
				uni.showToast({
					title: res.msg,
					icon: 'none'
				})
			}
		})

	}
	//登录
	const validatePhone = (phone) => {
		// 中国手机号码正则表达式
		const regex = /^1[3-9]\d{9}$/;
		return regex.test(phone);
	};
	//重置密码
	const rustPwd = () => {
		if (!phone.value) {
			uni.showToast({
				title: '请输入手机号',
				icon: 'none'
			})
			return
		}
		if (!validatePhone(phone.value)) {
			uni.showToast({
				title: '请输入正确的手机号',
				icon: 'none'
			});
			return
		};
		if (!code.value) {
			uni.showToast({
				title: '请输入验证码',
				icon: 'none'
			});
			return
		}
		if (!password.value) {
			uni.showToast({
				title: '请输入密码',
				icon: 'none'
			});
			return
		}
		let data = {
			phone: phone.value,
			msg: code.value,
			pwd: password.value
		}
		uni.showLoading({
			title: '重置中...'
		})
		proxy.$http.post('/app/Login/forgetPwd', data).then(res => {
			if (res.code == 0) {
				uni.hideLoading();
				uni.showToast({
					title: '已重置，请重新登录',
					icon: 'none'
				})
				setTimeout(() => {
					uni.navigateBack()
				}, 1000)
			} else {
				uni.hideLoading()
				uni.showToast({
					title: res.msg,
					icon: 'none'
				})
			}
		})
	};
</script>

<style lang="scss">
	page {
		background-color: #ffffff;

	}

	.activeCode {
		background-color: #999999 !important;
	}

	.logo {
		width: 100%;

		image {
			width: 150rpx;
			height: 150rpx;
			border-radius: 50%;
		}
	}

	.login {
		width: 100%;
		height: 100vh;
		flex-direction: column;
	}

	.loginTitle {
		width: calc(100% - 60rpx);
		padding: 0 30rpx;

		.loginTitle-i {
			color: #999999;
			font-size: 32rpx;
		}
	}

	.active {
		color: #333333 !important;
		font-weight: bold;
	}

	.loginInp {
		width: 100%;
		height: auto;
		margin-top: 70rpx;

		.loginInp-box {
			width: 686rpx;
		}

		.loginInpCode {
			background-color: #01C3C5;
			color: #ffffff;
			padding: 8rpx 20rpx;
			border-radius: 24rpx;
			font-size: 24rpx;

		}
	}

	.loginNo {
		width: 100%;
		height: auto;
		margin-top: 26rpx;

		.loginNo-box {
			width: 686rpx;
			color: #999999;
			font-size: 26rpx;
		}
	}

	.loginBtn {
		width: 100%;
		height: auto;
		margin-top: 200rpx;

		.loginBtn-box {
			width: 646rpx;
			height: 92rpx;
			background-color: #01C3C5;
			border-radius: 46rpx;
			color: #FFFFFF;
			font-size: 30rpx;
			font-weight: bold;
		}
	}
</style>