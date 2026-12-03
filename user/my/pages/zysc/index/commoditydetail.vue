<template>
	<view class="s-page-wrapper" v-if="showPage">
		<view class="index-goods" v-if="loadGoods">
			<view class="swiper">
				<swiper class="swiper-container" :autoplay="true" :interval="4000" :circular="true"
					:indicator-dots="true" indicator-active-color="#01C3C5" indicator-color="#cccccc">
					<block v-for="(item, index) in imageView" :key="index">
						<swiper-item class="swiper-wrapper">
							<image :src="item" mode="aspectFill" style="height: 100%;" class="is-response"
								lazy-load="true" @tap="selectPhoto(imageView,index)"></image>
						</swiper-item>
					</block>
				</swiper>
			</view>
			<view class="goods_info" style="padding-top: 6px;padding-bottom: 16upx">
				<view class="coupon-price s-row">
					<view class="price" style="width: 70%">
						<text style="font-size: 24upx;margin-left: 4upx;">特惠价</text>
						<text style="font-size: 34upx">￥</text>
						<text style="font-weight: 700;">{{ ordersMoney }}</text>
						<text
							style="font-size: 24upx;color: grey;text-decoration:line-through;margin-left: 8px">￥{{ ordersList.originalPrice }}</text>
					</view>
				</view>
				<view style="padding: 16upx 16upx 16upx 16upx;display: flex;">
					<view style="width:90%;">
						<text
							style="color: #FFFFFF;background: #01C3C5;font-size: 24upx;padding-left: 12upx;padding-right: 12upx;border-radius: 16upx;margin-right: 8upx;padding-top: 4upx;padding-bottom: 4upx;">
							<text>自营</text>
						</text>
						<text style="font-weight: bold;font-size: 32upx;">
							<text @longpress="copyTitle">{{ ordersList.title }}</text>
						</text>
					</view>
				</view>
				<view style="width:100%;height: 170upx;background-color:#F2F2F2;" v-if="brandName">
					<view
						style="float: right;height: 140upx;width:100%;background-color:#FFFFFF;float: right; line-height: 68upx;margin-top: 16upx;margin-bottom:16upx;">
						<view style="display: flex;">
							<view style="margin-right:60upx ;margin-left: 20upx;">品牌</view>
							<view style="font-weight: bold;">{{brandName}}</view>
						</view>
						<view style="display: flex;align-items: center;">
							<view style="margin-right:60upx ;margin-left: 20upx;">店铺</view>
							<image style="height: 40upx;width:40upx;margin-right: 4upx;"
								src="/static/image/my/shopIcon.png">
							</image>
							<view style="font-weight: bold;">官方自营店铺</view>
						</view>
					</view>
				</view>

				<view style="width:100%;height: 98upx;background-color:#F2F2F2;" v-if="brandName === ''">
					<view
						style="height: 68upx;width:100%;background-color:#FFFFFF;line-height: 68upx;margin-top: 16upx;margin-bottom:16upx;display: flex;align-items: center;">
						<view style="margin-right:60upx ;margin-left: 20upx;">店铺</view>
						<image style="height: 40upx;width:40upx;" src="/static/image/my/shopIcon.png">
						</image>
						<view style="font-weight: bold;">官方自营店铺</view>
					</view>
				</view>

				<view style="width: 100%;padding:20upx 0rpx;">
					<view class="flex align-center justify-between" style="padding: 0 20rpx;">
						<view class="goods-info-title" style="color:#333333;text-align: center;">
							必买理由
						</view>
						<view class="volume" style="font-size: 28upx;color:#333333;"><text
								style="color:#01C3C5;font-weight: bold;">{{ ordersList.sales }}人付款</text></view>
					</view>

					<view class="coupon-price s-row"></view>
					<view class="goods_reco"
						style="display: flex;margin-top: 20upx;background-color: #F2F2F2;width: 96%;margin:20upx auto 0;position: relative;border-radius: 8upx;">
						<image src="https://renwu.xiansqx.com/img/20210813/679085c656ed463f948940bf4f7d173e.png"
							style="width:14upx;height:12upx;display: block;position: absolute;top:-12upx;left:34upx">
						</image>
						<view class="goods_desc" style="padding-bottom: 16upx;padding-top:20upx;" @click="TklmaskShow">
							<text>{{ ordersList.buyReason }}</text>
						</view>
					</view>
				</view>
			</view>

			<view style="margin: 20upx 0upx;border-radius: 15upx;background-color: #FFFFFF;"
				v-if="pinglunList.length > 0">
				<view style="padding:20upx;">
					<view style="display: flex;justify-content: space-between;">
						<view class="goods-info-title"
							style="color: #333;font-weight: bold;width: 78%;text-align: left;float:left;">
							宝贝评论({{totalElements}})</view>
						<view style="color: #999999;" @tap="goPingLunList()">查看更多</view>
						<image src="https://renwu.xiansqx.com/img/20210813/c6fbb650f8cd4e81bf93d8a64d9b3b8a.png"
							style="width: 15rpx;height: 26rpx;margin-top: 8rpx;"></image>
					</view>

					<view style="display: flex;padding: 20rpx;align-items: center;justify-content: space-between;">
						<view class="flex align-center">
							<image :src="pinglunList[0].userHeader ? pinglunList[0].userHeader : '/static/logo.png'"
								style="width: 80rpx;height: 80rpx;border-radius: 50rpx;"></image>
							<view style="margin-top: 5rpx;margin-left: 10rpx;">
								<view
									style="margin-left: 20rpx;text-overflow: ellipsis;overflow: hidden;white-space: nowrap;font-size: 30rpx;font-weight: bold;">
									{{pinglunList[0].userName ? pinglunList[0].userName : '游客'}}
								</view>
								<uni-rate style="margin-left: 15rpx;margin-top: 10rpx;" activeColor="#01C3C5" :size="14"
									:value="pinglunList[0].score" />
							</view>
						</view>

						<view style="color: #666666;">{{pinglunList[0].createTime}}
						</view>
					</view>
					<!-- #ifdef MP-WEIXIN -->
					<view style="padding: 0 20rpx 0 20rpx;">{{pinglunList[0].content}}</view>
					<view style="display: flex;padding: 10rpx 0 0 10rpx;flex-wrap: wrap;"
						v-if="pinglunList[0].img && pinglunList[0].img.length > 0">
						<view style="margin: 5rpx;" v-for="(item,index) in pinglunList[0].img">
							<image :src="item" mode="aspectFill" lazy-load="true"
								style="width: 210rpx;height: 210rpx;border-radius: 10rpx;"
								@click='selectPhoto(pinglunList[0].img,index)'>
							</image>
						</view>
					</view>
					<!-- #endif -->
					<!-- #ifndef MP-WEIXIN -->
					<view style="padding: 20rpx 20rpx 0 20rpx;">{{pinglunList[0].content}}</view>
					<view style="display: flex;padding: 10rpx 0 0 10rpx;flex-wrap: wrap;"
						v-if="pinglunList[0].img && pinglunList[0].img.length > 0">
						<view style="margin: 5rpx;" v-for="(item,index) in pinglunList[0].img">
							<image :src="item" mode="aspectFill" lazy-load="true"
								style="width: 210rpx;height: 210rpx;border-radius: 10rpx;"
								@tap='selectPhoto(pinglunList[0].img,index)'>
							</image>
						</view>
					</view>
					<!-- #endif -->
				</view>
			</view>


			<view class="goods_reco" style="margin-top: 20rpx;border-radius: 15upx;" v-if="ordersList.descrition">
				<view class="goods-info-title" style="color: #333;font-weight: bold;">宝贝详情</view>
				<view class="imglist" style="padding: 20rpx;">
					<up-parse :content="ordersList.descrition"></up-parse>
				</view>
			</view>

			<!-- 购买按钮 -->
			<view class="goods_shop_cart">
				<view class="cent" style="display: flex">
					<view style="text-align: center;width: 14%;margin-top: 4px;margin-bottom: 4px;display: flex">
						<view style="width: 100%;text-align: center;">
							<view class="iconfont icon-shouye" @click="goBackUp()"></view>
							<view style="font-size: 12px">首页</view>
						</view>
					</view>
					<view style="width: 84%;display: flex;color: white">
						<view class="getTbk"
							style="border-radius: 32upx;width: 100%;background:#01C3C5; text-align: center;padding-top: 8px;margin: 4px"
							@tap="openPopus()">立即购买</view>
					</view>
				</view>
			</view>
			<view class="navBarButtonBox">
				<!-- 顶部右侧菜单 -->
				<view v-if="navBarButton" class="goods_shop_cart_bg navBarButton" @tap="showShopCartBg('nav')"
					@touchmove.stop.prevent="moveHandleStop"></view>
				<!-- #ifdef H5 -->
				<view style="margin-top: 66upx;" class="h_newlit" v-bind:class="[navBarButton ? 'active' : '', '']">
				<!-- #endif -->
					<!-- #ifndef H5 -->
					<view style="margin-top: 66upx;" class="h_newlit" v-bind:class="[navBarButton ? 'active' : '', '']">

						<!-- #endif -->
						<view class="em">
							<view style="font-size: 14px" @tap="navBarButtontO('home')">
								<text class="iconfont icon-shouye"></text>
								返回首页
							</view>
							<view style="font-size: 14px" @tap="navBarButtontO('like')">
								<text class="iconfont icon-shoucang"></text>
								个人中心
							</view>
						</view>
					</view>
				</view>
			</view>
			<!-- 淘口令分享 -->
			<simpleModal ref="simpleModalTkl" @maskClose="TklmaskClose">
				<view class="buy-box-title">复制分享文案</view>
				<view class="buy-box-center">
					<view class="code-cent">
						<div class="cente-text">
							<div>
								<view class="textarea">
									{{ ordersList.title }}
									<br />
									【在售价】{{ ordersMoney }}元
									<br />
									【下单链接】{{ erweima }}
									<br />
									【必买理由】{{ ordersList.buyReason }}
									<br />
								</view>
							</div>
						</div>
					</view>
					<view class="buy-btn-copy" v-bind:class="[copyTklStatus ? 'active' : '', '']" @tap="copyTklWenAns">
						{{ copyTklStatus ? '已复制到剪切板' : '一键复制' }}
					</view>
				</view>
			</simpleModal>
			<!-- 淘口令分享 -->
			<view class="" v-if="!loadGoods">
				<view class="s-page">
					<view class="is-100vh is-flex is-column is-justify-center is-align-center ">
						<image src="https://renwu.xiansqx.com/img/20210809/adaf23d6b79247ac96644d13a55418f1.gif"
							style="width:75px;height: 75px;" class="is-response" mode="widthFix"></image>
					</view>
				</view>
			</view>
			<tki-qrcode ref="qrcode" :val="erweima" :size="200" background="#fff" foreground="#000" pdground="#000"
				:onval="true" :loadMake="true" @result="qrR" :show="false"></tki-qrcode>
			<!-- #ifdef MP-WEIXIN -->
			<view class="cu-modal" :class="modalName == 'Image' ? 'show' : ''" @tap="hideModal">
				<view class="cu-dialog" v-if="ordersList && XCXErweima && haibaoShow" @tap="hideModal">
					<view class="bg-img">
						<wm-poster @success="posterSuccess" :imgSrc="imageView[0]" :QrSrc="XCXErweima"
							:Title="ordersList.title" :PriceTxt="ordersList.memberPrice"
							:OriginalTxt="ordersList.originalPrice" :LineType="false"></wm-poster>
					</view>
				</view>
			</view>
			<!-- #endif -->
			<!-- #ifndef MP-WEIXIN -->
			<view class="cu-modal" :class="modalName == 'Image' ? 'show' : ''" @tap="hideModal">
				<view class="cu-dialog" v-if="ordersList && erweimapath && haibaoShow" @tap="hideModal">
					<view class="bg-img">
						<wm-poster @success="posterSuccess" :imgSrc="imageView[0]" :QrSrc="erweimapath"
							:Title="ordersList.title" :PriceTxt="ordersList.memberPrice"
							:OriginalTxt="ordersList.originalPrice" :LineType="false"></wm-poster>
					</view>
				</view>
			</view>
			<!-- #endif -->
			<uni-popup ref="popusshare" type="bottom">
				<view
					style="width: 100%;height: max-content;background: #FFFFFF;border-top-left-radius: 20upx;border-top-right-radius: 20upx;padding: 40upx;">
					<view style="display: flex;flex-wrap: wrap;flex-wrap: wrap;">
						<view style="width: 50%;text-align: center;" v-for='(item,index) in bottomData' :key='index'
							@tap='goShare(index)'>
							<button v-if="index === 0" style="text-align:center;background: #FFFFFF;" open-type='share'>
								<image :src="item.icon" style="width: 80rpx;height: 80rpx;"></image>
								<view style="color: #000000;">{{item.text}}</view>
							</button>
							<view v-if="index != 0">
								<image :src="item.icon" style="width: 80rpx;height: 80rpx;"></image>
								<view style="color: #000000;margin-top: 38rpx;">{{item.text}}</view>
							</view>
						</view>
					</view>
				</view>
			</uni-popup>
			<uni-popup ref="popus" type="bottom">
				<view
					style="width: calc(100% - 80rpx);height: max-content;background: #FFFFFF;border-top-left-radius: 20upx;border-top-right-radius: 20upx;padding: 40upx;">
					<view style="display: flex;">
						<image :src="attrValuecoverImg" style="width: 150upx;height: 150upx;"></image>
						<view style="margin-top: 70upx;margin-left: 20upx;">
							<view style="display: flex;">
								<view style="font-size: 28upx;color: #FF4733;">¥ {{numberMoney}}</view>
								<view v-if="Maxnumber != -1"
									style="margin-left: 20upx;font-size: 24upx;color: #333333;">库存：{{Maxnumber}}
								</view>
							</view>
							<view style="font-size: 28upx;color: #333333;margin-top: 10upx;">请选择产品类型</view>
						</view>
					</view>
					<view v-for="(item,index) in attrValue" :key='index'>
						<view style="margin-top: 50upx;font-size: 32upx;color: #000000;">{{item.value}}</view>
						<view style="display: flex;flex-wrap: wrap;flex-wrap: wrap;">
							<view style="display: flex;flex-wrap: wrap;" v-for="(de,ind) in item.detail"
								@tap='checkState(de,index,ind)'>
								<view
									:style="item.goodsId == index && item.attrId == ind && de.state != ''?
								'width: 150rpx; height: 50rpx;background: #F2F2F2;text-align: center;border-radius: 50rpx;line-height: 50rpx;margin: 20rpx 0rpx 0rpx 10rpx;background:#01C3C5;color:#ffffff;'
								: 'width: 150rpx; height: 50rpx;background: #F2F2F2;text-align: center;border-radius: 50rpx;line-height: 50rpx;margin: 20rpx 0rpx 0rpx 10rpx;'">
									{{de.name}}
								</view>
							</view>
						</view>
					</view>
					<view style="display: flex;" v-if='ordersList.isExpress === 1'>
						<view style="margin-top: 50upx;font-size: 32upx;color: #000000;width: 80%;">数量</view>
						<view
							style="width:200upx;height: 60upx;display: flex;margin-top: 30upx;border-radius: 5upx;border:1px solid #E6E6E6">
							<view class="flex align-center justify-center"
								style="border-right:1px solid #E6E6E6;width: 70upx;color: #999999;" @click="jian">-
							</view>
							<view class="flex align-center justify-center"
								style="width: 80upx;text-align: center;font-size: 24upx;color: #333333;">
								{{numbers}}
							</view>
							<view class="flex align-center justify-center"
								style="border-left:1px solid #E6E6E6;width: 70upx;color: #999999;" @click="jia">+</view>
						</view>
					</view>
					<button style="background: #01C3C5;color: #FFFFFF;margin-top: 50upx;"
						@tap="shopCartShare('quan')">{{ShopCartOrMoney}}</button>
				</view>
			</uni-popup>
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
		onPullDownRefresh,
		onNavigationBarButtonTap,
		onShareAppMessage
	} from '@dcloudio/uni-app';
	const {
		proxy
	} = getCurrentInstance();
	import simpleModal from '@/components/simple-pro/customModal.vue';
	import tkiQrcode from "@/components/tki-qrcode/tki-qrcode.vue";
	import wmPoster from '@/components/wm-poster/wm-poster.vue'
	const showPage = ref(false);
	const loadGoods = ref(true);
	const userByinvitationId = ref('');
	const ordersId = ref('');
	const shareMessage = ref('');
	const XCXErweima = ref('');
	const erweima = ref('');
	const imageView = reactive([]);
	const ordersList = reactive({});
	const ordersMoney = ref(0);
	const numberMoney = ref(0);
	const attrValue = reactive([]);
	const checkStateList = reactive([]);
	const attrValuecoverImg = ref('');
	const brandName = ref('');
	const pinglunList = reactive([]);
	const totalElements = ref('');
	const simpleModalTkl = ref(null);
	const copyTklStatus = ref(false);
	const checkString = ref('');
	const CheckattrValue = ref(false);
	const numberMoney1 = ref(0);
	const numbers = ref(0);
	const skuId = ref('');
	const popus = ref(null);
	const Maxnumber = ref(0);
	const ShopCartOrMoney = ref('');
	const popusshare = ref(null);
	const haibaoImg = ref(null);
	const haibaoShow = ref(false);
	const modalName = ref('');
	const bottomData = reactive([{
			text: '分享好友',
			icon: 'https://renwu.xiansqx.com/img/20210820/cb30c10ab8a84502b0d6f96d732d1651.png',
			name: 'wx'
		},
		{
			text: '生成海报',
			icon: 'https://renwu.xiansqx.com/img/20210820/b07ada1c21ce4d76b93c9e937a03911c.png',
			name: 'more'
		}
	]);
	const relation_id = ref('');
	const member = ref(0);
	const scrollTop = ref(false);
	const navBarButton = ref(false);
	const erweimapath = ref('');

	onPageScroll(e => {
		scrollTop.value = e.scrollTop > 200;
	})
	onNavigationBarButtonTap(() => {
		navBarButton.value = !navBarButton.value;
	});
	onShareAppMessage(res => {
		return {
			path: shareMessage.value, //这是为了传参   onload(data){let id=data.id;} 
			title: '在售价' + ordersMoney.value + '   ' + ordersList.title,
			imageUrl: imageView[0]
		}
	});
	onShow(() => {
		copyTklStatus.value = false;
		member.value = uni.getStorageSync('member') ? uni.getStorageSync('member') : 1;

		let relation_id = uni.getStorageSync('relation_id');
		if (relation_id) {
			relation_id.value = relation_id;
		}
	});
	onLoad(e => {
		uni.showLoading({
			title: '加载中...'
		})
		if (e.ordersId) {
			let InvitationUser = uni.getStorageSync('userByinvitationId');
			if (e.userByinvitationId) {
				userByinvitationId.value = e.userByinvitationId;
			} else if (InvitationUser) {
				userByinvitationId.value = InvitationUser;
				uni.removeStorageSync('userByinvitationId')
			}
			ordersId.value = e.ordersId;
			getCommondityList(e.ordersId);
		}
		// #ifdef MP-WEIXIN
		if (e.scene) {
			const scene = decodeURIComponent(e.scene);
			var ordersId = '';
			var userByinvitationId = '';
			var className = '';
			userByinvitationId.value = '';
			let ss = scene.split(',');
			for (var i = 0; i < ss.length; i++) {
				console.log(ss[i])
				if (i === 0) {
					ordersId.value = ss[i];
				} else if (i === 1) {
					userByinvitationId.value = ss[i];
					uni.setStorageSync('userByinvitationId', ss[i])
				}
			}
			getCommondityList(ordersId.value);
		}
		wx.getSetting({
			success(res) {
				if (!res.authSetting['scope.writePhotosAlbum']) {
					wx.authorize({
						scope: 'scope.writePhotosAlbum',
						success() {
							console.log('授权成功');
						}
					});
				}
			}
		});
		shareMessage.value = '/my/pages/zysc/index/commoditydetail?ordersId=' + ordersId.value;
		XCXErweima.value = proxy.$publicYuMing() +
			'/sqx_fast/user/getImg?page=my/pages/zysc/index/commoditydetail&scene=' + ordersId.value +
			'&width=200'
		// #endif

		//#ifdef H5
		if (window.location.href.indexOf('&relation_id=') !== -1) {
			let relation = window.location.href.split('&relation_id=')[1].split('&')[0];
			uni.setStorageSync('relation', relation)
		}
		//#endif
		let relation_id = uni.getStorageSync('relation_id');
		erweima.value = proxy.$publicYuMing() + '/my/pages/zysc/index/commoditydetail?ordersId=' + e
			.ordersId;
		getPingLunList();
	});
	const hideModal = () => {
		modalName.value = null;
	};
	const qrR = (path) => {
		erweimapath.value = path;
	};
	const posterSuccess = (haibaoImg) => {
		haibaoImg.value = haibaoImg;
		modalName.value = 'Image';
	};
	const jia = () => {
		if (CheckattrValue.value) {
			let number = numbers.value + 1
			if (number <= Maxnumber.value) {
				numbers.value = number
				numberMoney.value = parseFloat(numberMoney1.value * number).toFixed(2);
			} else {
				uni.showToast({
					title: '商品只能买这么多了',
					icon: 'none'
				})
			}
		} else {
			uni.showToast({
				title: '请先选择正确的商品规格',
				icon: 'none'
			})
		}
	};
	const jian = () => {
		if (CheckattrValue.value) {
			if (numbers.value != 1) {
				let number = numbers.value - 1
				numbers.value = number
				numberMoney.value = parseFloat(numberMoney.value - numberMoney1.value).toFixed(2);
			}
		} else {
			uni.showToast({
				title: '请先选择正确的商品规格',
				icon: 'none'
			})
		}
	};
	const goPingLunList = () => {
		uni.navigateTo({
			url: './pinglunList?id=' + ordersId.value
		});
	};
	const getCommondityList = (id) => {
		uni.showLoading({
			title: '加载中...'
		});
		proxy.$http.getT('/app/goodss/find?id=' + id).then(res => {
			if (res.status === 0) {
				ordersMoney.value = res.data.memberPrice;
				numberMoney.value = res.data.memberPrice;
				Object.assign(ordersList, res.data)
				if (res.data.attr.length > 0) {
					attrValue.splice(0, attrValue.length);
					res.data.attr[0].attrValue.forEach(d => {
						let data = {
							name: ''
						}
						checkStateList.push(data);
						let detail = [];
						d.detail.split(',').forEach(d => {
							let data = {
								name: '',
								state: ''
							}
							data.name = d;
							detail.push(data);
						});
						d.detail = detail;
						d.attrId = '';
						d.goodsId = '';
						attrValue.push(d);
					});
				}
				// console.log("this.attrValue____:" + this.attrValue)
				attrValuecoverImg.value = res.data.coverImg;
				imageView.splice(0, imageView.length, ...res.data.img.split(','));
				if (res.data.brand) {
					brandName.value = res.data.brand.brandName;
				}
				loadGoods.value = true;
			}
			uni.hideLoading();
			showPage.value = true;
		});
	};
	const getPingLunList = () => {
		proxy.$http.getT('/app/selfGoodsComment/list?page=0&size=1&scoreType=0&goodsId=' + ordersId.value).then(
			res => {
				if (res.status === 0) {
					res.data.content.forEach(d => {
						if (d.img) {
							let img = d.img.split(',');
							d.img = img;
						}
						pinglunList.splice(0, pinglunList.length, ...res.data.content)
					});
					totalElements.value = res.data.totalElements;
				}
			});
	};
	/**
	 * 返回
	 */
	const goBackUp = () => {
		uni.switchTab({
			url: '/pages/shop/shop'
		})
	};
	//预览评论图片
	const selectPhoto = (imgs, index) => {
		uni.previewImage({
			urls: imgs,
			current: index
		})
	};
	const copyTitle = () => {
		uni.setClipboardData({
			data: ordersList.title,
			success: r => {
				uni.showToast({
					title: '复制成功',
					icon: 'none'
				})
			}
		});
	};
	const TklmaskClose = (e) => {
		simpleModalTkl.value.hide();
		copyTklStatus.value = false;
	};
	const copyTklWenAns = () => {
		uni.setClipboardData({
			data: ordersList.title +
				'\n【在售价】' +
				ordersMoney.value +
				'元\n【必买理由】' +
				ordersList.buyReason +
				'\n下单链接：' +
				erweima.value,
			success: r => {
				uni.showToast({
					title: '复制成功',
					icon: 'none'
				})
				copyTklStatus.value = true;
			}
		});
	};
	const TklmaskShow = (e) => {
		simpleModalTkl.value.show({
			showConfirmButton: false
		});
	};
	const navBarButtontO = (type) => {
		if (type === 'home') {
			uni.switchTab({
				url: '/pages/shop/shop'
			});
		} else if (type === 'like') {
			uni.switchTab({
				url: '/pages/my/index'
			});
		}
	};
	const openPopus = () => {
		if (uni.getStorageSync('token')) {
			ShopCartOrMoney.value = '立即购买';
			if (ordersList.attr.length === 0) {
				shopCartShare('quan');
			} else {
				popus.value.open();
			}
		} else {
			loginS();
		}
	};
	const shopCartShare = (type) => {
		uni.setStorageSync('href', '/my/pages/zysc/index/commonditydetail?ordersId=' + ordersId.value)
		if (uni.getStorageSync('token')) {
			if (ordersList.attr.length > 0) {
				if (checkString.value == '' || !CheckattrValue.value) {
					uni.showToast({
						title: '请选择正确的商品规格',
						icon: 'none'
					})
					return;
				}
				uni.navigateTo({
					url: '../member/order?id=' + ordersId.value + '&userByinvitationId=' +
						userByinvitationId.value +
						'&numberMoney=' + numberMoney1.value + '&checkString=' + checkString.value +
						'&number=' + numbers.value +
						'&money=' + numberMoney.value + '&skuId=' + skuId.value +
						'&attrValuecoverImg=' + attrValuecoverImg.value
				});
			} else {
				if (ordersList.sku.length > 0 && ordersList.sku[0].stock < 1) {
					uni.showToast({
						title: '库存不足，请稍后在来购买吧！',
						icon: 'none'
					})
					return;
				}
				var money = '';
				var stock = '';
				if (ordersList.sku && ordersList.sku.length > 0) {
					money = ordersList.sku[0].memberPrice;
					stock = ordersList.sku[0].stock;
				} else {
					money = ordersList.memberPrice;
					stock = 1;
				}
				uni.navigateTo({
					url: '../member/order?id=' + ordersId.value + '&userByinvitationId=' +
						userByinvitationId.value + '&money=' +
						money + '&maxNumber=' + stock

				});
			}
		} else {
			loginS();
		}
	};
	const loginS = () => {
		uni.setStorageSync('href', '/my/pages/zysc/index/index')
		uni.navigateTo({
			url: '/pages/public/login'
		});
	};
	const checkState = (item, index, ind) => {
		numbers.value = 1;
		attrValue[index].detail.forEach(d => {
			d.state = '';
		})
		checkStateList[index].name = item.name;
		attrValue[index].goodsId = index;
		attrValue[index].attrId = ind;
		attrValue[index].detail[ind].state = '123';
		checkString.value = '';
		checkStateList.forEach(d => {
			if (d.name) {
				if (checkString.value) {
					checkString.value = checkString.value + ',' + d.name;
				} else {
					checkString.value = d.name;
				}

			}
		});
		for (var i = 0; i < ordersList.sku.length; i++) {
			let d = ordersList.sku[i];
			if (d.detailJson == checkString.value) {
				if (d.stock > 0) {
					numberMoney.value = d.skuPrice;
					numberMoney1.value = d.skuPrice;
					Maxnumber.value = d.stock;
					skuId.value = d.id;
					attrValuecoverImg.value = d.skuImg ? d.skuImg : this.ordersList.coverImg;
					CheckattrValue.value = true;
				} else {
					Maxnumber.value = 0;
					CheckattrValue.value = false;
					uni.showToast({
						title: '库存不足请选择其他的类型',
						icon: 'none'
					})
				}
				break
			} else {
				CheckattrValue.value = false;
			}
		}
	};
	const goShare = (index) => {
		popusshare.value.close();
		//0,分享好友	1，生成海报
		if (index === 1) {
			showModal();
		}
	};
	const showModal = () => {
		if (!haibaoImg.value) {
			haibaoShow.value = true;
			uni.showLoading({
				title: '海报生成中...'
			})
		} else {
			modalName.value = 'Image';
		}
	};
</script>

<style scoped>
	@import '/static/css/index.css';

	page {
		background: #f8f8f8;
	}

	.view_button {
		margin-bottom: 10upx;
		padding-left: 20upx;
		float: right;
		margin-right: 20upx;
		line-height: 46upx;
		font-size: 24upx;
		color: #333333;
		width: 150upx;
		height: 45upx;
		box-shadow: rgba(183, 183, 183, 0.3) 1px 1px 10px 1px;
		border-radius: 100upx;
		border: 1upx solid #bababa;
	}

	.swiper-container {
		min-height: 100vw;
	}

	.hideCanvasView {
		position: relative;
	}

	.hideCanvas {
		position: fixed;
		top: -99999 upx;
		left: -99999 upx;
		z-index: -99999;
	}

	.flex_row_c_c {
		display: flex;
		flex-direction: row;
		justify-content: center;
		align-items: center;
	}

	.modalView {
		width: 100%;
		height: 100%;
		position: fixed;
		top: 0;
		left: 0;
		right: 0;
		bottom: 0;
		opacity: 0;
		outline: 0;
		transform: scale(3);
		perspective: 2500 upx;
		background: rgba(0, 0, 0, 0.6);
		transition: all 0.3s ease-in-out;
		pointer-events: none;
		backface-visibility: hidden;
		z-index: 999;
	}

	.modalView.show {
		opacity: 1;
		transform: scale(1);
		pointer-events: auto;
	}

	.flex_column {
		display: flex;
		flex-direction: column;
	}

	.backgroundColor-white {
		background-color: white;
	}

	.border_radius_10px {
		border-radius: 10px;
	}

	.padding1vh {
		padding: 1vh;
	}

	.posterImage {
		width: 60vw;
	}

	.flex_row {
		display: flex;
		flex-direction: row;
	}

	.marginTop2vh {
		margin-top: 2vh;
	}

	.shareInfos {
		color: #FF2638;
	}

	.shareInfo::after {
		border: none;
	}

	button {
		font-size: 14px;
	}

	#shareit {
		-webkit-user-select: none;
		position: fixed;
		width: 100%;
		height: 2000px;
		background: rgba(0, 0, 0, 0.85);
		text-align: center;
		top: 0;
		left: 0;
		z-index: 999;
	}

	#shareit img {
		max-width: 100%;
	}

	.arrow {
		width: 100px;
		height: 150px;
		position: absolute;
		right: 5%;
		top: 1%;
	}


	.b-btn {
		right: 10px;
		top: 16px;
		width: 80px;
		text-align: center;
		font-size: 14px;
		padding: 4px 1px 4px 6px;
		color: #FCDFB8;
		z-index: 1;
	}

	#follow {
		width: 100%;
		height: 50px;
		line-height: 50px;
		text-align: center;
		text-decoration: none;
		font-size: 18px;
		color: white;
		float: left;
		margin-top: 160px;
	}

	#follow1 {
		width: 100%;
		height: 50px;
		line-height: 50px;
		text-align: center;
		text-decoration: none;
		font-size: 18px;
		color: white;
		float: left;
		margin-top: 170px;
	}

	button::after {
		border: none;
	}

	.swiper-wrapper {
		width: 100%;
	}

	/* 星星 */
	@font-face {
		font-family: uniicons;
		font-weight: normal;
		font-style: normal;
		src: url('https://img-cdn-qiniu.dcloud.net.cn/fonts/uni.ttf') format('truetype');
	}

	.ping-view2 {
		font-size: 24upx;
		color: #999999;
		margin-top: 20upx;
	}

	.feedback-star {
		font-family: uniicons;
		margin-left: 18upx;
		color: #999999;
	}

	.feedback-star-view {
		margin-left: 0upx;
		margin-top: -2upx;
	}

	.feedback-star:after {
		content: '\e408';
	}

	.feedback-star.active {
		color: #FF440C;
	}

	.feedback-star.active:after {
		content: '\e438';
	}

	/* 星星 */
</style>