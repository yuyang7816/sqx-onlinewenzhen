<template>
	<view class="index-content">
		<view style="position: relative;top: 0;">
			<view class="content-div"
				style="position: fixed;width: 100%;height: 104upx;background-color: #01C3C5;z-index: 999999;">
				<view class="icon_header" @tap='goSearch'>
					<image class="header-imgsuo"
						src="https://renwu.xiansqx.com/img/20210813/80dccb59815f4191bbc9fb56a74efe5c.png"
						mode="widthFix">
					</image>
					<input type="text" placeholder="输入关键字或者粘贴宝贝标题" class="icon-headerI" style="width: 100%;" />
				</view>
			</view>
		</view>
		<!-- banner -->
		<view class="red_bg">
			<view>
				<swiper class="swiper-container" :autoplay="true" :interval="4000" :circular="true"
					:indicator-dots="false" style="height: 240upx;">
					<swiper-item class="swiper-wrapper" style="" v-for="(item, index3) in bannerList" :key="index3"
						@tap='toNavList(item.linkUrl,item.title)'>
						<image lazy-load='true' fade-show='true' :src="item.imgUrl" v-if="item"
							style="width: 100%;height: 240upx;overflow: hidden;border-radius: 32upx;"
							mode="scaleToFill"></image>
					</swiper-item>
				</swiper>
			</view>
		</view>
		<!-- #ifdef H5 -->
		<view style="width:100%;height:12upx;"></view>
		<!-- #endif -->
		<!-- #ifndef H5 -->
		<view style="width:100%;height:57upx;"></view>
		<!-- #endif -->
		<!--首页菜单开始-->
		<view class="category" v-if="navlist.length>0">
			<view class="box">
				<swiper class="swiper" duration="300" :style="{ height: categoryHeight }" @change="categoryChange">
					<swiper-item v-for="(nav, index5) in navlist" :key="index5">
						<view class="category-list">
							<view class="icon" v-for="(item,ind) in nav" :key="ind"
								@tap="toNavList(item.url, item.title)">
								<image mode="widthFix" :src="item.image_url" style="height: 90upx;width: 90upx">
								</image>
								<view>{{ item.title }}</view>
							</view>
						</view>
					</swiper-item>
				</swiper>
				<view class="dots">
					<view v-for="(page, pageindex) in navlist" :key="pageindex"
						:class="{ active: pageindex == currentPageindex }"></view>
				</view>
			</view>
		</view>
		<view class="index-views flex align-center justify-between" style="">
			<view class="index-views-item" @tap="goCommondityList('精选好物')">
				<view class="index-views-item-title">
					精选好物
				</view>
				<view class="index-views-item-title2">
					精选畅销品
				</view>
				<view class="index-views-item-img">
					<image :src="jximg1" lazy-load="true"></image>
				</view>
			</view>
			<view class="index-views-item" @tap="goCommondityList('热卖榜单')">
				<view class="index-views-item-title">
					热卖榜单
				</view>
				<view style="color: #F3B398;" class="index-views-item-title2">
					全球惊喜爆款
				</view>
				<view class="index-views-item-img">
					<image :src="rmimg1" lazy-load="true"></image>
				</view>
			</view>
			<view class="index-views-item" @tap="goCommondityList('每日上新')">
				<view class="index-views-item-title">
					每日上新
				</view>
				<view style="color: #5988FA;" class="index-views-item-title2">
					每日活动福利
				</view>
				<view class="index-views-item-img">
					<image :src="newsimg1" lazy-load="true"></image>
				</view>
			</view>
		</view>
		<view class="header-wus" v-if="mrscList.length>0">
			<view @tap="goCommondityList('推荐商品')" class="flex align-center justify-between"
				style="display: flex;margin-bottom: 20upx;">
				<view class="flex align-center" style="color:#333333; font-size: 32upx;font-weight: bold;">
					为你推荐
					<view class="sale">超级折扣价</view>
				</view>

				<view class="fr-jutext" style="text-align: right;color: #999999;">查看更多<text class="cuIcon-right"
						style="margin-left: 2px"></text></view>
			</view>
			<view style="display: flex;align-items: center;justify-content: space-between;" v-if="mrscList.length>0">
				<view v-for="(g, index) in mrscList" :key="index" class="box-float" @tap='goDetail(g.id)'>
					<image lazy-load='true' fade-show='true' style="border-radius: 16upx;width: 200upx;height: 200upx;"
						class="image" :src="g.coverImg" mode="aspectFill"></image>
					<view>
						<view v-if="relation" class="index-conts2"><text
								style="font-size: 30upx;">￥</text>{{ g.memberPrice }}
							<text
								style="font-size: 24upx;color: #999999;text-decoration:line-through;margin-left: 4upx">￥{{g.originalPrice}}</text>
						</view>
						<view v-if='!relation' class="index-conts2">
							<text style="font-size: 30upx;">￥</text>{{ g.price }}
							<text
								style="font-size: 20upx;color: #999999;text-decoration:line-through;margin-left: 4upx;font-weight:400;">￥{{g.originalPrice}}</text>
						</view>
					</view>
				</view>
			</view>
		</view>
		<view v-if="homegoodsList.length>0"
			style="text-align: center;margin-top: 20upx;margin-bottom: 16upx;padding-top: 16upx;">
			<image class="arrow_img" src="../../static/image/my/titleLeft.png"></image>
			<text class="zy_jx_tit">精选好物</text>
			<image class="arrow_img" src="../../static/image/my/titleRight.png"></image>
		</view>
		<!-- #ifdef H5 -->
		<view style="display: flex;flex-wrap: wrap;margin-bottom: 0upx;padding: 20upx;" v-if="homegoodsList.length>0">
		<!-- #endif -->
			<!-- #ifndef H5 -->
			<view style="display: flex;flex-wrap: wrap;margin-bottom: 0upx;padding: 20upx;"
				v-if="homegoodsList.length>0">
			<!-- #endif -->
				<view
					style="width: 100%; background-color: #FFFFFF; border-radius: 20upx;overflow: hidden;box-shadow: rgba(183, 183, 183, 0.3) 1px 1px 10px 1px;margin-bottom: 20upx;display: flex;"
					@tap='goDetail(item.id)' v-for="(item,index) in homegoodsList" :key='index'
					v-if="homegoodsList.length > 0">
					<image :src="item.coverImg" lazy-load="true" style="width: 250upx;height: 250upx;flex-shrink: 0;">
					</image>
					<view style="padding: 16upx 16upx 16upx 20upx;flex: 1;">
						<view style="margin: 5upx 2upx 20upx;">
							<view style="width: 100%;height:  60upx;">
								<text class="limapboxqing2"><text class="indexr"
										style=""><text>自营</text></text>{{ item.title }}</text>
							</view>
						</view>
						<view style="display: flex;flex-direction: column;justify-content: space-between;">
							<view
								style="padding: 0rpx 0;display: flex;justify-content: space-between;margin:50upx 0 12upx;">
								<view style="display: flex;justify-content: space-between;width: 94%;">
									<view
										style="font-size: 38upx;color: #FF2638;font-weight: 700;overflow: hidden;white-space: nowrap;text-overflow: ellipsis;">
										<text style="font-size:20upx;margin-right: 10upx">¥</text>
										{{item.price}}
									</view>
									<view
										style="margin-left:10px;font-size: 24upx;color: #999999;margin-top: 10upx;overflow: hidden;white-space: nowrap;text-overflow: ellipsis;text-align: left;">
										已售{{item.sales}}件</view>
								</view>
							</view>
							<view style="display: flex;align-items: center;font-size: 24upx;color: rgb(153, 153, 153);">
								<image style="height: 30upx;width:30upx;margin-right: 4upx;"
									src="https://renwu.xiansqx.com/img/20210813/78058c9a635e4822853306964fa02d09.png">
								</image>
								<view>官方自营店铺</view>
							</view>
						</view>
					</view>
				</view>
				<!-- 悬浮上拉 -->
				<view class="scroll_top" @tap="topScrollTap" v-bind:class="[scrollTop ? 'active' : '','']"
					style="bottom: 56px;">
					<text class="iconfont icon-shangla"></text>
				</view>
				<!-- 加载更多提示 -->
				<view class="s-col is-col-24" v-if="homegoodsList.length > 0">
					<load-more :loadingType="loadingType" :contentText="contentText"></load-more>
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
		onShow,
		onPageScroll,
		onReachBottom,
		onPullDownRefresh
	} from '@dcloudio/uni-app';
	import loadMore from '@/components/uni-pro/load-more.vue';
	const {
		proxy
	} = getCurrentInstance();
	//banner
	const bannerList = reactive([]);
	const navlist = reactive([]);
	const categoryHeight = ref('300rpx');
	const jximg1 = ref('');
	const rmimg1 = ref('');
	const newsimg1 = ref('');
	const mrscList = reactive([]);
	const homegoodsList = reactive([]); //精选好物
	const loadingType = ref(0);
	const scrollTop = ref(false);
	//分页
	const page = ref(0);
	const size = ref(10);
	const currentPageindex = ref(0);
	const relation_id = ref('');
	const relation = ref(false);
	const contentText = ref({
		contentdown: '上拉显示更多',
		contentrefresh: '正在加载...',
		contentnomore: '没有更多数据了'
	});

	onLoad(option => {
		getBannerList();
		getMenuList();
	});
	onShow(() => {
		relation_id.value = uni.getStorageSync('relation_id');
		if (relation_id.value && relation_id.value !== 'undefined') {
			relation.value = true;
		} else {
			relation.value = false;
		}
		getmrsc();
		getHomeGoods();
	});
	onPageScroll(e => {
		scrollTop.value = e.scrollTop > 200;
	});
	onReachBottom(() => {
		page.value += 1;
		getHomeGoods('');
	});
	onPullDownRefresh(() => {
		page.value = 0;
		getHomeGoods("Refresh");
	});
	//banner
	const getBannerList = () => {
		proxy.$http.getT('/app/advert/list').then(res => {
			if (res.status === 0) {
				bannerList.splice(0, bannerList.length, ...res.data)
			}
		});
	};
	// 传进数组和指定个数，进行拆分
	const chunk = (array, size) => {
		//获取数组的长度，如果你传入的不是数组，那么获取到的就是undefined
		const length = array.length
		//判断不是数组，或者size没有设置，size小于1，就返回空数组
		if (!length || !size || size < 1) {
			return []
		}
		//核心部分
		let index = 0 //用来表示切割元素的范围start
		let resIndex = 0 //用来递增表示输出数组的下标

		//根据length和size算出输出数组的长度，并且创建它。
		let result = new Array(Math.ceil(length / size))
		//进行循环
		while (index < length) {
			//循环过程中设置result[0]和result[1]的值。该值根据array.slice切割得到。
			result[resIndex++] = array.slice(index, (index += size))
		}
		//输出新数组
		return result
	};
	//金刚区列表
	const getMenuList = () => {
		proxy.$http.getT('/app/selfActivity/state?state=1').then(res => {
			if (res.status === 0) {
				if (res.data.length > 0) {
					var datanew = chunk(res.data, 10)
					navlist.splice(0, navlist.length, ...datanew);
					if (res.data.length > 5) {
						categoryHeight.value = "300rpx"
					} else {
						categoryHeight.value = "150rpx"
					}
				}
			}
		});
		proxy.$http.getT('/app/selfActivity/state?state=3').then(res => {
			if (res.status === 0) {
				if (res.data.length > 0) {
					jximg1.value = res.data[0].image_url;
				}
			}
		});
		proxy.$http.getT('/app/selfActivity/state?state=4').then(res => {
			if (res.status === 0) {
				if (res.data.length > 0) {
					rmimg1.value = res.data[0].image_url;
				}
			}
		});
		proxy.$http.getT('/app/selfActivity/state?state=5').then(res => {
			if (res.status === 0) {
				if (res.data.length > 0) {
					newsimg1.value = res.data[0].image_url;
				}
			}
		});
	};
	//推荐
	const getmrsc = () => {
		proxy.$http.getT('/app/goodss/recommend?page=0&size=3&sort=createAt').then(res => {
			if (res.status === 0) {
				mrscList.splice(0, mrscList.length, ...res.data.content);
			}
		});
	};
	// 精选好物
	const getHomeGoods = (type) => {
		loadingType.value = 1;
		let data = {
			page: page.value,
			size: size.value
		}
		proxy.$http.getT('/app/goodss/homeGoods', data).then(res => {
			if (res.status === 0) {
				if (page.value === 0 || res.status) {
					homegoodsList.splice(0, homegoodsList.length);
				}
				let grade = uni.getStorageSync('grade');
				res.data.content.forEach(d => {
					d.sales = d.sales > 10000 ? (d.sales / 10000).toFixed(1) + '万' : d.sales;
					homegoodsList.push(d);
				});
				if (res.data.content.length === size.value) {
					loadingType.value = 0;
				} else {
					loadingType.value = 3;
				}
			} else {
				loadingType.value = 2;
			}
			if (type === "Refresh") {
				uni.stopPullDownRefresh(); // 停止刷新
			}
		});
	};
	//回到顶部
	const topScrollTap = () => {
		uni.pageScrollTo({
			scrollTop: 0,
			duration: 300
		});
	};
	//更新分类指示器
	const categoryChange = (event) => {
		currentPageindex.value = event.detail.current;
	};
	//搜索
	const goSearch = () => {
		uni.navigateTo({
			url: '/my/pages/zysc/index/search'
		});
	};
	const goCommondityList = (name) => {
		uni.navigateTo({
			url: '/my/pages/zysc/index/commodityList?name=' + name
		});
	};
	const goDetail = (id) => {
		uni.navigateTo({
			url: '/my/pages/zysc/index/commoditydetail?ordersId=' + id
		});
	};
	/**
	 * @param {Object} url
	 */
	const toNavList = (url, title) => {
		console.log(url)
		if (uni.getStorageSync('token')) {
			if (url.indexOf('/pages/') !== -1 || url.indexOf('/my/') !== -1 || url.indexOf('/package/') !== -
				1) {
				uni.navigateTo({
					url
				});
			} else {
				//#ifndef H5
				uni.navigateTo({
					url: '/pages/webView/webView?url=' + url
				});
				//#endif
				//#ifdef H5
				if (url.indexOf('http://') !== -1 && url.indexOf('https://') !== -1) {
					window.location.href = url;
				} else {
					window.location.href = 'http://' + url;

				}
				//#endif
			}
		} else {
			this.goLoginInfo();
		}
	};
	//统一登录跳转
	const goLoginInfo = () => {
		uni.setStorageSync('href', '/pages/zysc/index/index')
		uni.navigateTo({
			url: '/pages/public/login'
		})
	};
</script>

<style lang="scss">
	@import '/static/scss/index.scss';
	@import '/static/css/index.css';

	page {
		background: #F5F0F0;
	}

	.index-views {
		padding: 0 20rpx;

		.index-views-item {
			width: 222rpx;
			background-color: #ffffff;
			border-radius: 24rpx;
			padding: 20rpx 0;

			.index-views-item-title {
				width: 100%;
				text-align: center;
				font-size: 28rpx;
				font-weight: bold;
				color: #333333;
			}

			.index-views-item-title2 {
				width: 100%;
				text-align: center;
				font-size: 20rpx;
				font-weight: bold;
				color: #FC5AA5;
			}

			.index-views-item-img {
				display: flex;
				align-items: center;
				justify-content: center;
				margin-top: 20rpx;

				image {
					width: 90rpx;
					height: 105rpx;
				}
			}
		}
	}

	.sale {
		font-size: 20upx;
		padding: 4rpx 20rpx;
		margin-left: 20rpx;
		font-weight: normal;
		text-align: center;
		color: #fff;
		background-color: #01C3C5;
		border-radius: 24rpx 24rpx 24rpx 0;
	}

	.arrow_img {
		width: 78rpx;
		height: 23rpx;

	}

	.zy_jx_tit {

		font-size: 36rpx;
		font-family: YouSheBiaoTiHei;
		font-weight: 400;
		line-height: 32rpx;
		color: #01C3C5;
		margin: 0 10rpx;
	}

	.reverse {
		display: flex;
		justify-content: flex-start;
		align-items: flex-end;
		margin-top: 28rpx;
		font-size: 24rpx;
		font-family: PingFang SC;
		/* font-weight: bold; */
		color: #FFFFFF;
		line-height: 32rpx;
	}

	.reverse>view:nth-child(1) {
		padding: 4rpx 10rpx;
		background: #FF2638;
		border-radius: 5px;
		color: #ffffff;
		margin-right: 20rpx;
		position: relative;
		top: 10rpx;
	}


	.index-conts {
		width: 200upx;
		margin-bottom: 7px;
		overflow: hidden;
		-o-text-overflow: ellipsis;
		text-overflow: ellipsis;
		white-space: nowrap;
		display: block;
	}

	.indexr {
		color: #FFFFFF;
		background: #01C3C5;
		font-size: 22upx;
		padding-left: 12upx;
		display: inline-block;
		padding-right: 13upx;
		border-radius: 8upx;
		margin-right: 8upx;
		padding-top: 4upx;
		padding-bottom: 2upx;
	}

	.index-conts2 {
		font-size: 30upx;
		font-weight: bold;
		position: absolute;
		float: left;
		color: #FF2638;
		width: 80%;
		text-align: left;
	}

	.header-imgsuo {
		width: 37rpx;
		// height: 31rpx;
		margin-right: 10upx;
		align-items: center;
		display: block;
	}

	.limapboxqing2 {

		font-size: 28upx;
		color: #333333;
		overflow: hidden;
		text-overflow: ellipsis;
		display: -webkit-box;
		-webkit-line-clamp: 2;
		-webkit-box-orient: vertical;
	}

	.icon_header {
		width: calc(700rpx - 40rpx);
		display: flex;
		height: 77upx;
		align-items: center;
		line-height: 40upx;
		padding: 0 20upx;
		background-color: #FFFFFF;
		border-radius: 15upx;
		margin-top: 14upx;
		// margin-left: -20upx;
	}

	.swiper-container {
		width: 690upx;
		height: 300upx;
		border-radius: 4upx;
		transform: translateY(0);
		overflow: hidden;
		overflow: hidden !important;
		/* 兼容IOS，否则在swiper组件内的布局都不受border-radius和overflow的约束 */
		transform: translateY(0) !important;

		position: relative;
		/* #ifdef APP-PLUS */
		top: 120upx;
		/* #endif */
		/* #ifdef H5 */
		top: 130upx;
		/* #endif */
		/* #ifdef MP-WEIXIN */
		top: 80upx;
		/* #endif */
		right: 0upx;
		left: 0;
		margin: auto;
	}

	.content-div {

		width: 100%;
		display: flex;
		justify-content: space-around;
		z-index: 999;
	}

	.icon-headerI {
		font-size: 24upx;
		color: #999999;
	}

	.news_title {
		font-weight: bold;
		color: #FF2638;
		margin-right: 32upx;
		margin-left: 32upx;
		width: 12upx;
	}

	.header-wus {
		background-color: #FFFFFF;
		position: relative;
		margin: 27upx 20upx 0upx 20upx;
		border-radius: 10upx;
		padding: 28upx 28upx 50upx;
	}

	.header-wus2 {
		color: #333333;
		font-size: 32upx;
		margin-bottom: 10upx;
		font-weight: bold;
	}

	.header-wus3 {
		color: #333333;
		font-size: 30upx;
		margin-bottom: 10upx;
	}

	.home-bg {
		background: #FF2222;
		height: 350upx;
		border-bottom-right-radius: 32upx;
		border-bottom-left-radius: 32upx;

	}


	.box-float {
		position: relative;
		border-radius: 10upx;
		padding: 6upx 0;
	}


	.icon_search {
		background: #f6f6f6;
		border-radius: 22px;
		height: 69upx;
		line-height: 66upx;
		font-size: 28upx;
		color: #dcdcdc;
		text-align: left;
		text-indent: 17px;
	}

	.index_header {
		background: #FF332F;
		/* #ifdef H5 */
		height: 110upx;
		/* #endif */
		/* #ifdef  APP-PLUS */
		height: 170upx;
		padding-top: 50upx;
		/* #endif */
		/* #ifdef MP-WEIXIN */
		height: 110upx;
		/* #endif */
		background-size: 100%;
		position: fixed;
		z-index: 999;
		width: 100%;
		background: -webkit-linear-gradient(left, #FF2638 0, #FF2638 100%);
		background: -o-linear-gradient(left, #FF2638 0, #FF2638 100%);
		background: -ms-linear-gradient(left, #FF2638 0, #FF2638 100%);
		background: -webkit-gradient(linear, right top, left top, color-stop(0, #FF2638), to(#FF2638));
		background: -o-linear-gradient(right, #FF2638 0, #FF2638 100%);
		background: linear-gradient(to left, #FF2638 0, #FF2638 100%);
	}

	.category {
		width: 100%;
		/* #ifdef APP-PLUS */
		padding: 20upx;
		/* #endif */
		/* #ifndef APP-PLUS */
		padding: 20upx;
		/* #endif */

		.box {
			width: 100%;
			border-radius: 20upx;
			background-color: #ffffff;

			.dots {
				display: flex;
				justify-content: center;
				height: 15upx;
				width: calc(100% - 40rpx);

				view {
					width: 30upx;
					height: 5upx;
					background-color: rgba(0, 0, 0, 0.2);

					&.active {
						background-color: #ff570a;
					}
				}
			}

			.swiper {
				width: 100%;
				padding: 10upx 0;

				.uni-swiper-dot {
					width: 20upx;
				}

				.category-list {
					width: calc(100% - 40rpx);
					height: auto;
					display: flex;
					justify-content: flex-start;
					padding: 10upx 0 0;
					flex-flow: wrap;

					.icon {
						width: 20%;
						display: flex;
						flex-flow: wrap;
						justify-content: center;
						font-size: 22upx;
						color: #666;
						margin-bottom: 20upx;

						image {
							width: 70%;
							height: 13.3vw;
						}

						view {
							width: 100%;
							display: flex;
							justify-content: center;
						}
					}
				}
			}
		}
	}

	.zy_search {
		width: 108rpx;
		height: 74rpx;
		line-height: 74rpx;
		text-align: center;
		background: #01C3C5;
		color: #ffffff;
		border-radius: 16rpx;
		position: relative;
		right: -16rpx;
	}

	.red_bg {
		width: 750rpx;
		/* #ifdef MP-WEIXIN */
		height: 300rpx;
		/* #endif */
		/* #ifndef MP-WEIXIN */
		height: 360rpx;
		/* #endif */
		border-radius: 0 0 34% 34%;
		background-color: #01C3C5;
		padding-top: var(--status-bar-height);

	}
</style>