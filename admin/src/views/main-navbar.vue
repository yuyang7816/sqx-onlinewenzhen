<template>
	<nav class="site-navbar" :class="'site-navbar--' + navbarLayoutType">
		<div class="site-navbar__header">
			<h1 class="site-navbar__brand">
				<img class="site-navbar__brand-logo" src="~@/assets/img/avatar.png" alt="logo">
				<a class="site-navbar__brand-lg" href="javascript:;">{{ entryName }}</a>
			</h1>
		</div>
		<div class="site-navbar__body clearfix">
			<el-menu class="site-navbar__menu" mode="horizontal">
				<el-menu-item class="site-navbar__switch" index="0" @click="sidebarFold = !sidebarFold">
					<icon-svg name="zhedie"></icon-svg>
				</el-menu-item>
			</el-menu>
			<div class="site-navbar__context">
				<span class="nf-page-badge">{{ contextBadge }}</span>
				<span class="site-navbar__context-title">{{ pageTitle }}</span>
			</div>
			<el-menu class="site-navbar__menu site-navbar__menu--right" mode="horizontal">
				<el-menu-item class="site-navbar__avatar" index="3">
					<el-dropdown :show-timeout="0" placement="bottom">
						<div class="user-pill">
							<img class="user-pill__avatar" src="~@/assets/img/avatar.png" :alt="userName">
							<div class="user-pill__info">
								<span class="user-pill__name">{{ username || userName || '管理员' }}</span>
								<span class="user-pill__role">欢迎您登录</span>
							</div>
							<i class="el-icon-arrow-down user-pill__arrow"></i>
						</div>
						<el-dropdown-menu slot="dropdown">
							<el-dropdown-item @click.native="logoutHandle()">退出</el-dropdown-item>
						</el-dropdown-menu>
					</el-dropdown>
				</el-menu-item>
			</el-menu>
		</div>

		<update-password v-if="updatePassowrdVisible" ref="updatePassowrd"></update-password>
	</nav>
</template>

<script>
	import UpdatePassword from './main-navbar-update-password'
  import { entryName } from '@/utils/httpRequest'
	import {
		clearLoginInfo
	} from '@/utils'
	export default {
		data() {
			return {
				updatePassowrdVisible: false,
				username: '',
				intervalId: 0,
				storeId: 0,
				isshow: false,
				chatNum: '',
				errCount: 0,
				chatNumDzh: 0,
				chatNumYh: 0,
        entryName:'',
			}
		},
		components: {
			UpdatePassword
		},
		computed: {
			navbarLayoutType: {
				get() {
					return this.$store.state.common.navbarLayoutType
				}
			},
			sidebarFold: {
				get() {
					return this.$store.state.common.sidebarFold
				},
				set(val) {
					this.$store.commit('common/updateSidebarFold', val)
				}
			},
			mainTabs: {
				get() {
					return this.$store.state.common.mainTabs
				},
				set(val) {
					this.$store.commit('common/updateMainTabs', val)
				}
			},
			userName: {
				get() {
					return this.$store.state.user.name
				}
			},
			pageTitle() {
				return (this.$route.meta && this.$route.meta.title) || '数据中心'
			},
			contextBadge() {
				const title = this.pageTitle
				if (title === '首页' || title === '数据中心') return '数据中心'
				return '管理'
			}
		},
		methods: {
			updatePasswordHandle() {
				this.updatePassowrdVisible = true
				this.$nextTick(() => {
					this.$refs.updatePassowrd.init()
				})
			},
			logoutHandle() {
				this.$confirm(`确定进行[退出]操作?`, '提示', {
					confirmButtonText: '确定',
					cancelButtonText: '取消',
					type: 'warning'
				}).then(() => {
					this.$cookie.set('token', '')
					this.$cookie.set('userId', '')
					this.$cookie.set('numberDsh', '')
					sessionStorage.clear()
					this.$router.push({
						name: 'login'
					})

				}).catch(() => {})
			},

			userSelect() {
				this.$http({
					url: this.$http.adornUrl(`sys/user/info`),
					method: 'get',
					params: this.$http.adornParams({})
				}).then(({
					data
				}) => {
					let returnData = data.user;
					this.username = returnData.username
				})
			},
			chatSelect() {
				this.$http({
					url: this.$http.adornUrl('chats/count'),
					method: 'get',
					params: this.$http.adornParams({
						'storeId': this.storeId
					})
				}).then(({
					data
				}) => {
					let returnData = data.data;
					this.chatNum = returnData
					if (this.chatNum == 0) {
						this.isshow = false
						this.errCount = 0
					} else {
						if (this.errCount != data.data) {
							this.errCount = data.data
							this.aplayAudio()
							if (document.hidden) {
								var options = {
									body: '您有新的未读消息，请及时处理',
									silent: true
								}
								var notification = new Notification('消息通知', options);
								notification.onclick = function() {
									window.open(window.location.href, '_blank');
								}
								var defaultTitle = document.title;
								if (that.isReceive) {
									return;
								} else {
									that.isReceive = true;
								}
								that.timer = setInterval(function() {
									var title = document.title;
									if (document.hidden && that.isReceive) {
										if (/你有新消息/.test(title) == false) {
											document.title = '【你有新消息】';
										} else {
											document.title = defaultTitle;
										}
									} else {
										that.isReceive = false;
										document.title = defaultTitle;
									}
								}, 500);
							}

						} else {
							this.errCount = data.data
						}
					}
				})
			},
			notification() {
				if (!("Notification" in window)) {
					console.log("浏览器不支持消息通知");
					return;
				}
				Notification.requestPermission(function(permission) {});
			},
			chatSelect2() {
				this.$http({
					url: this.$http.adornUrl('chats/count'),
					method: 'get',
					params: this.$http.adornParams({
						'storeId': this.storeId
					})
				}).then(({
					data
				}) => {
					if (data.data > 0) {
						this.$notify.info({
							title: '消息',
							dangerouslyUseHTMLString: true,
							message: '您有' + data.data + '条未读消息。',
							offset: 80,
							duration: 2500,
							type: "warning"
						});
					}
				})
			},
			aplayAudio() {
				const audio = document.getElementById('audio')
				if (audio) audio.play()
				console.log('语音提示')
			},
			dataSelect() {
				this.$http({
					url: this.$http.adornUrl('userCertification/queryCertification'),
					method: 'get',
					params: this.$http.adornParams({
						'page': 1,
						'limit': 10,
						'orderNum': '',
						'status': 0,
						'name': '',
						'authentication': '',
					})
				}).then(({
					data
				}) => {
					this.$cookie.set('numberDhh', data.data.totalCount)
				})
			},

		},
		mounted() {
      this.entryName = entryName
			this.userSelect()
		},
		created() {
		},
		beforeDestroy() {
			clearInterval(this.chatNum)
		}
	}
</script>
