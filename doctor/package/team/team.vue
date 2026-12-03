<template>
	<view class="content">
		<view class="view1"
			style="box-shadow: rgba(183, 183, 183, 0.3) 1px 1px 10px 1px;border-radius: 20upx;margin-bottom: 20upx;">
			<view style="display: flex;">
				<view style="margin: 70upx 0 0 20upx;height: 100upx; width: 300upx; text-align: center;">
					<view style="font-size: 40upx;">{{ teamCount?teamCount:0 }}</view>
					<view style="font-size: 28upx;margin-left: 20upx;">邀请好友（人）</view>
				</view>
				<view style="margin: 70upx 0 0 75upx;height: 100upx; width: 300upx;text-align: center;" @click="goDet">
					<view style="font-size: 40upx;">{{ teamMoney?teamMoney:0 }}</view>
					<view style="font-size: 28upx;">我的收益</view>
				</view>
			</view>
			<view style="margin: 20rpx 30rpx;font-size: 28rpx;color: #01C3C5;" v-if="yijiyongjin">
				*可得邀请好友消费奖励的{{yijiyongjin*100}}%</view>
			<button class="yaoqing_btn" @click="goYao">邀请好友</button>
		</view>
		<view class="view2"
			style="box-shadow: rgba(183, 183, 183, 0.3) 1px 1px 10px 1px;border-radius: 20upx;margin-bottom: 50upx;padding-bottom: 20rpx;">
			<view style="display: flex;flex-direction: row;padding: 20upx;">
				<view style="width: 15%;text-align: center;">编号</view>
				<view style="width: 20%;text-align: center;">头像</view>
				<view style="width: 40%;text-align: center;">昵称</view>
				<view style="width: 35%;text-align: center;">时间</view>
			</view>
			<view class="flex justify-between align-center padding" v-if="list.length > 0" v-for="(item, index) in list"
				:key="index" style="margin-bottom: 16upx;">
				<view style="width: 15%;text-align: center;">
					<view style="font-size: 28upx;margin-left: 15upx;margin-top: 6upx;">{{ index + 1 }}
					</view>
				</view>
				<view style="width: 20%;" class="flex align-center justify-center">
					<image :src="item.avatar?item.avatar:'../../static/logo.png'" class="round"
						style="width: 50rpx;height: 50rpx;"></image>
				</view>
				<view style="width: 40%;display: flex;flex-direction: row;align-items: center;">
					<view style="font-size: 28upx;width: 90%;overflow: hidden;text-align: center;">
						{{ item.userName?item.userName:'匿名用户' }}
					</view>
				</view>
				<view style="width: 35%;text-align: center;">
					<view style="font-size: 28upx;">
						{{ item.createTime.substr(0,10) }}
					</view>
				</view>
			</view>
			<empty v-if="list.length == 0" style="padding-bottom: 200rpx;" />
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
		onPullDownRefresh,
		onReachBottom
	} from '@dcloudio/uni-app';
	import empty from '@/components/empty/empty.vue';
	const {
		proxy
	} = getCurrentInstance();
	const YaoqingShangJin = ref(0);
	const setting = ref(1);
	//邀请列表
	const list = reactive([]);
	//分页
	const page = ref(1);
	const pages = ref(1);
	const limit = ref(20);
	//邀请人数
	const teamCount = ref(0);
	const teamMoney = ref(0);
	//一级
	const yijiyongjin = ref('');
	onLoad(option => {
		getUserInfo();
		getList();
		getTeamMoney()
	});
	onPullDownRefresh(() => {
		page.value = 1;
		getList();
		getTeamMoney()
	})
	onReachBottom(() => {
		if (page.value < pages.value) {
			page.value += 1;
			getList();
		}
	});
	const getUserInfo = () => {
		proxy.$http.get("/app/user/selectUserById").then(res => {
			if (res.code == 0) {
				yijiyongjin.value = res.data.zhiRate ? res.data.zhiRate : 0;
				erjiyongjin.value = res.data.feiRate ? res.data.feiRate : 0;
				uni.setStorageSync('avatar', res.data.avatar)
				uni.setStorageSync('invitationCode', res.data.invitationCode)
				uni.setStorageSync('zhiFuBao', res.data.zhiFuBao)
				uni.setStorageSync('zhiFuBaoName', res.data.zhiFuBaoName)
			}
		});
	};
	//获取列表
	const getList = () => {
		let data = {
			page: page.value,
			limit: limit.value,
			type: 1,
		}
		proxy.$http.getT('/app/user/selectTeamUserList', data).then(res => {
			uni.stopPullDownRefresh()
			if (res.code == 0) {
				pages.value = res.data.totalPage
				if (page.value == 1) {
					list.splice(0, list.length, ...res.data.list)
				} else {
					list.push(...res.data.list)
				}
			}
		});
	};
	//获取统计
	const getTeamMoney = () => {
		proxy.$http.getT('/app/user/selectTeamStatistics').then(res => {
			if (res.code == 0) {
				teamCount.value = res.data.inviterCount //邀请人数
				teamMoney.value = res.data.inviterAmount //我的收益
			}
		});
	};
	//邀请好友
	const goYao = () => {
		uni.navigateTo({
			url: '/pages/my/invitationUser'
		})
	};
	//我的收益
	const goDet = () => {
		uni.navigateTo({
			url: '/package/team/earnings'
		})
	};
	// export default {
	// 	components: {
	// 		empty
	// 	},
	// 	data() {
	// 		return {
	// 			YaoqingShangJin: 0,
	// 			setting: 1,
	// 			list: [],
	// 			page: 1,
	// 			limit: 20,
	// 			type: 1,
	// 			status: 0,
	// 			teamCount: 0,
	// 			teamMoney: 0,
	// 			isFenxiao: '否',
	// 			oneTeamCount: 0,
	// 			twoTeamCount: 0,
	// 			yijiyongjin: '',
	// 			erjiyongjin: '',
	// 			currentTab: 0,
	// 			tabsnva: [{
	// 				loadingType: ''
	// 			}],
	// 			tabList: [{
	// 				state: 'zs',
	// 				text: '一级',
	// 				type: 1,
	// 				number: 0
	// 			}, {
	// 				state: 'fzs',
	// 				text: '二级',
	// 				type: 2,
	// 				number: 0
	// 			}],
	// 		};
	// 	},
	// 	onLoad() {
	// 		uni.showLoading({
	// 			title: '加载中...'
	// 		});
	// 		let YaoqingShangJin = this.$queue.getData('YaoqingShangJin');
	// 		if (YaoqingShangJin && YaoqingShangJin != 0) {
	// 			this.YaoqingShangJin = YaoqingShangJin;
	// 		}
	// 		// this.getSetting();
	// 		this.getUserInfo();
	// 		this.getMoney();
	// 		this.getTeamMoney()
	// 	},
	// 	methods: {
	// 		getUserInfo() {
	// 			this.$Request.get("/app/user/selectUserById").then(res => {
	// 				if (res.code == 0) {
	// 					this.yijiyongjin = res.data.zhiRate ? res.data.zhiRate : 0;
	// 					this.erjiyongjin = res.data.feiRate ? res.data.feiRate : 0;
	// 					uni.setStorageSync('avatar', res.data.avatar)
	// 					uni.setStorageSync('invitationCode', res.data.invitationCode)
	// 					uni.setStorageSync('zhiFuBao', res.data.zhiFuBao)
	// 					uni.setStorageSync('zhiFuBaoName', res.data.zhiFuBaoName)
	// 				}
	// 			});
	// 		},
	// 		getTeamMoney() {
	// 			let data = {
	// 				// type: this.type
	// 			}
	// 			this.$Request.getT('/app/orders/selectTeamStatistics', data).then(res => {
	// 				if (res.code == 0) {
	// 					this.teamCount = res.data.teamCount
	// 					this.teamMoney = res.data.teamMoney
	// 					this.oneTeamCount = res.data.oneTeamCount
	// 					this.twoTeamCount = res.data.twoTeamCount

	// 				}
	// 			});
	// 		},
	// 		getSetting() {
	// 			this.$Request.getT('/common/type/91').then(res => {
	// 				if (res.code == 0) {
	// 					if (res.data && res.data.value) {
	// 						this.setting = res.data.value
	// 					}
	// 				}
	// 			});
	// 		},
	// 		goYao() {
	// 			uni.navigateTo({
	// 				url: '/pages/my/invitationUser'
	// 			});
	// 		},
	// 		changeList(zhishu) {
	// 			this.page = 1
	// 			this.type = zhishu

	// 			this.getMoney()
	// 		},
	// 		changeTab(e) {
	// 			console.log('eeeeeeeee', e)
	// 			this.currentTab = e.target.current;

	// 			if (this.currentTab == 0) {
	// 				this.type = 1
	// 				this.getMoney()
	// 			} else if (this.currentTab == 1) {
	// 				this.type = 2
	// 				this.getMoney()
	// 			}
	// 		},
	// 		getMoney() {
	// 			this.loadingType = 1;
	// 			uni.showLoading({
	// 				title: '加载中...'
	// 			});
	// 			let data = {
	// 				page: this.page,
	// 				limit: this.limit,
	// 				type: this.type,
	// 			}
	// 			this.$Request.getT('/app/orders/selectTeamUserList', data).then(res => {
	// 				if (res.code == 0 && res.data) {
	// 					if (this.page == 1) {
	// 						this.list = res.data.list
	// 					} else {
	// 						this.list = [...this.list, ...res.data.list]
	// 					}
	// 				}
	// 				uni.hideLoading();
	// 			});
	// 		},
	// 		goDet() {
	// 			uni.navigateTo({
	// 				url: '/my/team/earnings'
	// 			})
	// 		}
	// 	},
	// 	onPullDownRefresh: function() {
	// 		this.page = 0;
	// 		this.limit = 0;
	// 		this.list = [];
	// 	},
	// 	onReachBottom() {
	// 		this.page = this.page + 1;
	// 		this.getMoney()

	// 	},
	// };
</script>

<style lang="scss">
	// @import '../../static/css/index.css';

	.view1 {
		background-color: #FFFFFF;
		width: 93%;
		// height: 300upx;
		margin-left: 26upx;
		border-radius: 20upx;
		margin-top: 20upx;
		padding-bottom: 32upx;
	}

	.view2 {
		background-color: #FFFFFF;
		width: 93%;
		// height: 100%;
		border-top-left-radius: 20upx;
		border-top-right-radius: 20upx;

		margin-left: 26upx;
		margin-top: 20upx;

	}

	.navbar {
		display: flex;
		height: 40px;
		border-radius: 20upx;
		box-shadow: 0 1px 5px rgba(0, 0, 0, .06);
		position: relative;
		z-index: 10;
		margin: 0 24rpx;
		border-radius: 20rpx;
		overflow: hidden;

		.nav-item {
			flex: 1;
			display: flex;
			justify-content: center;
			align-items: center;
			height: 100%;
			font-size: 15px;

			position: relative;

			&.current {

				background-color: #557EFD;
				color: #FFFFFF;

				&:after {
					content: '';
					position: absolute;
					left: 50%;
					bottom: 0;
					transform: translateX(-50%);
					width: 44px;
					height: 0;
					// border-bottom: 2px solid $base-color;
				}
			}
		}
	}

	.yaoqing_btn {
		// width: 80%;

		line-height: 80upx;
		margin-top: 30upx;
		height: 85upx;
		color: #FFFFFF;
		background: #01C3C5;
		margin-left: 32upx;
		margin-right: 32upx;

		background-size: 100%;
	}
</style>