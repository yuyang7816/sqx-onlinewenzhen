<template>
	<view class="login flex align-center justify-center">
		<view class="loginTitle flex align-center">
			<view @click="setTabs(0)" class="loginTitle-i" :class="current==0?'active':''">
				密码登录
			</view>
			<up-line direction="col" margin="0 20rpx" color="#D6D6D6" length="26rpx"></up-line>
			<view @click="setTabs(1)" class="loginTitle-i" :class="current==1?'active':''">
				验证码登录
			</view>
		</view>
		<view class="loginInp flex align-center justify-center">
			<view class="loginInp-box">
				<up-input style="height: 64rpx;" v-model="phone" maxlength="11" type="number" border="bottom"
					placeholder="请输入手机号" prefixIcon="/static/image/login/phone.png"></up-input>
			</view>
		</view>
		<view v-if="current == 0" class="loginInp flex align-center justify-center">
			<view class="loginInp-box">
				<up-input style="height: 64rpx;" type="password" v-model="password" border="bottom"
					placeholder="请输入账号密码" prefixIcon="/static/image/login/password.png"></up-input>
			</view>
		</view>
		<view v-if="current == 1" class="loginInp flex align-center justify-center">
			<view class="loginInp-box flex align-center" style="border-bottom: 0.5px solid #dadbde;">
				<up-input style="height: 64rpx;" v-model="code" border="bottom" placeholder="请输入验证码"
					prefixIcon="/static/image/login/password.png"></up-input>
				<view @click="getCode()" :class="timer?'activeCode':''" class="loginInpCode">
					{{text}}
				</view>
			</view>
		</view>
		<view class="loginNo flex align-center justify-center">
			<view @click="goNav('/pages/public/resetPwd')" class="loginNo-box flex align-center justify-end">
				忘记密码?
			</view>
		</view>
		<view class="loginBtn flex align-center justify-center">
			<view @click="login()" class="loginBtn-box flex align-center justify-center">
				登录
			</view>
		</view>
		<!-- 协议 -->
		<view class="loginXy flex align-center justify-center">
			<view class="loginXy-box flex align-center justify-center">
				<up-checkbox activeColor="#01C3C5" shape="circle" label="" name="agree" usedAlone
					v-model:checked="check">
				</up-checkbox>
				<view @click="check = !check" class="flex align-center">
					同意
					<text @click.stop.prevent="goNav('/package/setting/userAgreement')">《用户服务协议》</text>
					及
					<text @click.stop.prevent="goNav('/package/setting/privacyPolicy')">《隐私权政策》</text>
				</view>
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
	//登录类型
	const current = ref(0);
	//手机号
	const phone = ref('');
	//密码
	const password = ref('');
	//是否选择协议
	const check = ref(false);
	//验证码
	const code = ref('');
	//倒计时
	const countDown = ref(60);
	//倒计时定时器
	const timer = ref(null);
	const text = ref('获取验证码')
	//切换登录方式
	const setTabs = (index) => {
		current.value = index;
		//如果有定时器，清除定时器
		if (timer.value) {
			clearInterval(timer.value)
			timer.value = null;
			countDown.value = 60;
			text.value = '获取验证码'
		}
		password.value = ''
	}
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
		proxy.$http.get(`/app/Login/sendMsg/${phone.value}/1`).then(res => {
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
	const login = () => {
		if (!phone.value) {
			uni.showToast({
				title: '请输入手机号',
				icon: 'none'
			});
			return
		};

		if (!validatePhone(phone.value)) {
			uni.showToast({
				title: '请输入正确的手机号',
				icon: 'none'
			});
			return
		};
		//密码登录
		if (current.value == 0) {
			if (!password.value) {
				uni.showToast({
					title: '请输入密码',
					icon: 'none'
				});
				return
			}
		}
		//验证码登录
		if (current.value == 1) {
			if (!code.value) {
				uni.showToast({
					title: '请输入验证码',
					icon: 'none'
				});
				return
			}
		}
		if (!check.value) {
			uni.showToast({
				title: '请阅读并同意《用户服务协议》与《隐私权政策》',
				icon: 'none'
			});
			return
		};
		if (current.value == 0) {
			passwordLogin();
		} else { //验证码登录
			codeLogin();
		}

	};
	//验证码登录
	const codeLogin = () => {
		let data = {
			phone: phone.value,
			msg: code.value,
			openId: uni.getStorageSync('openId'),
			inviterCode: uni.getStorageSync('inviterCode') ? uni.getStorageSync('inviterCode') : ''
		}
		proxy.$http.post('/app/Login/registerCode', data).then(res => {
			if (res.code == 0) {
				uni.setStorageSync('token', res.token);
				uni.setStorageSync('userId', res.user.userId);
				uni.setStorageSync('phone', res.user.phone);
				uni.setStorageSync('userName', res.user.userName);
				uni.setStorageSync('invitationCode', res.user.invitationCode);
				uni.setStorageSync('avatar', res.user.avatar);
				uni.showToast({
					title: '登录成功'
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
	//密码登录
	const passwordLogin = () => {
		let data = {
			password: password.value,
			phone: phone.value,
			openId: uni.getStorageSync('openId')
		}
		proxy.$http.post('/app/Login/loginApp', data).then(res => {
			if (res.code == 0) {
				uni.setStorageSync('token', res.token);
				uni.setStorageSync('userId', res.user.userId);
				uni.setStorageSync('phone', res.user.phone);
				uni.setStorageSync('userName', res.user.userName);
				uni.setStorageSync('invitationCode', res.user.invitationCode);
				uni.setStorageSync('avatar', res.user.avatar);
				uni.showToast({
					title: '登录成功'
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
</script>

<style lang="scss">
	page {
		background-color: #ffffff;

	}

	.activeCode {
		background-color: #999999 !important;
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

	.loginXy {
		width: 100%;
		margin-top: 26rpx;

		.loginXy-box {
			width: 646rpx;
			font-size: 24rpx;
			color: #999999;

			text {
				color: #01C3C5;
			}
		}
	}
</style>