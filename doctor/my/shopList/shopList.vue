<template>
	<view style="padding-bottom: 20rpx;">
		<!-- 搜索 -->
		<!-- #ifdef H5 -->
		<up-sticky customNavHeight="0">
		<!-- #endif -->
			<!-- #ifndef H5 -->
			<up-sticky>
			<!-- #endif -->

				<view class="search flex align-center justify-center">
					<view class="search-box">
						<up-search @clear="search" @search="search" placeholder="搜索药品" :showAction="false"
							v-model="shopName"></up-search>
					</view>
				</view>
			</up-sticky>

			<view class="list flex align-center justify-center">
				<view class="list-box">
					<view class="list-box-item flex align-center justify-between" v-for="(item,index) in shopList"
						:key="index">
						<image :src="item.coverImg" mode="aspectFill"></image>
						<view class="list-box-item-right">
							<view class="list-box-item-right-title">
								{{item.title}}
							</view>
							<view class="list-box-item-right-buyReason">
								{{item.buyReason}}
							</view>
							<view class="list-box-item-right-price flex align-center justify-between">
								<view class="list-box-item-right-prices">
									¥{{item.memberPrice}}
								</view>
								<view @click="selectShop(item)">
									<up-icon name="plus-circle-fill" color="#01c3c5" size="28"></up-icon>
								</view>
							</view>
						</view>
					</view>
				</view>
			</view>
			<up-loadmore v-if="shopList.length > 0" :status="status" />
			<empty v-if="shopList.length == 0" />
			<!-- 规格弹窗 -->
			<up-popup :show="showSku" :round="20" @close="closeSku">
				<view class="showSku flex align-center justify-center">
					<view class="showSku-box">
						<view class="showSku-box-info flex align-center justify-between">
							<image :src="shopCoverImg?shopCoverImg:'/static/logo.png'" mode="aspectFill">
							</image>
							<view class="showSku-box-info-r">
								<view class="showSku-box-info-title">
									{{shopInfo.title}}
								</view>
								<view class="showSku-box-info-price flex align-center">
									<text>¥{{shopPrice}}</text>
									<text>库存:{{stock}}</text>
								</view>
								<view class="showSku-box-info-sm">
									请选择产品类型
								</view>

							</view>
						</view>
						<view class="showSku-box-sku" v-for="(item,index) in attrValue" :key="index">
							<view class="showSku-box-sku-title">
								{{item.value}}
							</view>
							<view class="showSku-box-sku-ruls flex align-center flex-wrap">
								<view :class="ite.isSelect?'activeSku':''" @tap='checkState(ite,index,ind)'
									class="showSku-box-sku-ruls-item" v-for="(ite,ind) in item.detail">
									{{ite.name}}
								</view>
							</view>
						</view>
						<view class="showSku-box-number flex align-center justify-between">
							<text>
								数量
							</text>
							<up-number-box :disabled="selectArr.length != attrValue.length" v-model="shopNum"
								@change="shopNumChange"></up-number-box>
						</view>
						<view @click="saveShopInfo()" class="showSku-box-submit flex align-center justify-center">
							确认
						</view>
					</view>
				</view>
			</up-popup>
	</view>
</template>

<script setup>
	import {
		ref,
		reactive,
		getCurrentInstance,
		nextTick
	} from 'vue';
	import {
		onLoad,
		onPullDownRefresh,
		onReachBottom
	} from '@dcloudio/uni-app';
	import empty from '@/components/empty/empty.vue'
	const {
		proxy
	} = getCurrentInstance();
	//是否显示选择规格弹窗
	const showSku = ref(false);
	const shopName = ref('');
	const page = ref(0);
	const pages = ref(0);
	const size = ref(10);
	const status = ref('loadmore');
	const index = ref(0);
	//商品/药品列表
	const shopList = reactive([]);
	//商品详情
	const shopInfo = reactive({});
	//商品图标(根据规格显示图片)
	const shopCoverImg = ref('');
	//商品价格（根据规格显示价格）
	const shopPrice = ref(0);
	//商品库存（根据规格显示库存）
	const stock = ref(0);
	//商品规格
	const attrValue = reactive([]);
	//选中的规格
	const selectArr = reactive([]);
	//选择的商品数量
	const shopNum = ref(1);
	//商品是但规格还是多规格
	const isSku = ref(false);
	onLoad(option => {
		if (option.name) {
			shopName.value = option.name
		}
		if (option.index) {
			index.value = option.index
		}
		getShopList();
	});
	onPullDownRefresh(() => {
		page.value = 0;
		getShopList();
	});
	onReachBottom(() => {
		if (page.value < pages.value) {
			page.value += 1;
			status.value = 'loading';
			getShopList();
		}
	});
	//选择数量后的回掉
	const shopNumChange = () => {
		nextTick(() => {
			console.log(shopNum.value)
			if (isSku.value) { //多规格
				//先找到选中的商品规格
				shopInfo.sku.map(item => {
					//如果相同就是对应的sku
					if (item.detailJson == selectArr.join(',')) {
						//价格
						shopPrice.value = item.skuPrice * shopNum.value;
					}
				})
			} else { //单规格
				shopPrice.value = shopInfo.sku[0].skuPrice * shopNum.value;
			}
		})
	};
	//确认选择
	const saveShopInfo = () => {
		if (isSku.value) { //多规格
			if (attrValue.length != selectArr.length) {
				uni.showToast({
					title: '请选择正确的规格',
					icon: 'none'
				})
				return
			}
			let skuId = 0;
			let price = 0;
			shopInfo.sku.map(item => {
				//如果相同就是对应的sku
				if (item.detailJson == selectArr.join(',')) {
					skuId = item.id;
					price = item.skuPrice
				}
			})
			let data = {
				goodsId: shopInfo.id, //商品id
				skuId: skuId, //规格id
				number: shopNum.value, //数量
				price: price,
				title: shopInfo.title,
				index: index.value
			}
			uni.$emit('shoInfo', data);
			uni.navigateBack({
				success() {
					closeSku();
				}
			})
			console.log(data)
		} else { //单规格
			let data = {
				goodsId: shopInfo.id, //商品id
				skuId: shopInfo.sku[0].id, //规格id
				number: shopNum.value, //数量
				price: shopInfo.sku[0].skuPrice,
				title: shopInfo.title,
				index: index.value
			}
			uni.$emit('shoInfo', data);
			uni.navigateBack({
				success() {
					closeSku();
				}
			})
		}

	};
	//关闭规格选择弹框
	const closeSku = () => {
		showSku.value = false;
		Object.assign(shopInfo, {});
		//商品图标(根据规格显示图片)
		shopCoverImg.value = 0;
		//商品价格（根据规格显示价格）
		shopPrice.value = 0;
		//商品库存（根据规格显示库存）
		stock.value = 0;
		//商品规格
		attrValue.splice(0, attrValue.length);
		//清空选中的规格
		selectArr.splice(0, selectArr.length);
		//商品数量
		shopNum.value = 1;
		//是否多规格
		isSku.value = false;
	};
	//选择规格
	const checkState = (item, index, ind) => {
		//选择前，先把这一行的规格全部重置
		attrValue[index].detail.map(ite => {
			ite.isSelect = false;
		})
		//然后再选择对应的规格
		item.isSelect = true;
		//选中的规格
		selectArr.splice(0, selectArr.length)
		//判断规格是否全部选完
		attrValue.map((item, index) => {
			item.detail.map((ite, ind) => {
				if (ite.isSelect) {
					selectArr.push(ite.name);
				}
			})
		})
		if (attrValue.length == selectArr.length) {
			//如果选择完了规格，那么就从选择的规格中拿出对应的价格、库存、商品图片
			shopInfo.sku.map(item => {
				//如果相同就是对应的sku
				if (item.detailJson == selectArr.join(',')) {
					//图片
					shopCoverImg.value = item.skuImg;
					//价格
					shopPrice.value = item.skuPrice * shopNum.value;
					//库存
					stock.value = item.stock
				}
			})
		}
	};
	const selectShop = (item) => {
		let data = {
			id: item.id
		}
		proxy.$http.getT('/app/goodss/find', data).then(res => {
			if (res.status == 0) {
				Object.assign(shopInfo, res.data);
				shopCoverImg.value = res.data.coverImg;
				shopPrice.value = res.data.memberPrice;
				if (res.data.attr.length > 0) {
					attrValue.splice(0, attrValue.length);
					res.data.attr[0].attrValue.forEach(d => {
						let detail = [];
						d.detail.split(',').forEach(d => {
							let data = {
								name: '',
								isSelect: false
							}
							data.name = d;
							detail.push(data);
						});
						d.detail = detail;
						attrValue.push(d);
					});
				} else {
					stock.value = res.data.sku[0].stock;
				}
				//多规格
				if (res.data.attr.length > 0) {
					isSku.value = true
				} else { //单规格
					isSku.value = false
				}
				showSku.value = true
			}
		})
	};
	const search = () => {
		page.value = 0;
		getShopList();
	};
	//获取商品/药品列表
	const getShopList = () => {
		let data = {
			page: page.value,
			size: size.value,
			title: shopName.value
		}
		proxy.$http.getT('/app/goodss/userList', data).then(res => {
			uni.stopPullDownRefresh()
			if (res.status == 0) {
				if (res.data.totalPages > 0) {
					pages.value = res.data.totalPages - 1;
				}
				if (page.value < pages.value) {
					status.value = 'loadmore';
				} else {
					status.value = 'nomore';
				}
				if (page.value === 0) {
					shopList.splice(0, shopList.length, ...res.data.content)
				} else {
					shopList.push(...res.data.content)
				}
			}
		})
	};
</script>

<style lang="scss">
	.activeSku {
		background-color: #01c3c5 !important;
		color: #ffffff !important;
	}

	.showSku {
		width: 100%;
		height: auto;
		padding: 40rpx 0;

		.showSku-box {
			width: 686rpx;
			height: 100%;
		}

		.showSku-box-info {
			width: 100%;

			image {
				width: 150rpx;
				height: 150rpx;
				border-radius: 16rpx;
			}

			.showSku-box-info-r {
				width: calc(100% - 170rpx);

				.showSku-box-info-title {
					font-size: 30rpx;
					font-weight: bold;
				}

				.showSku-box-info-price {
					margin-top: 10rpx;

					text:nth-of-type(1) {
						color: red;
						font-size: 30rpx;
						font-weight: bold;
					}

					text:nth-of-type(2) {
						margin-left: 20rpx;
						font-size: 24rpx;
					}
				}

				.showSku-box-info-sm {
					margin-top: 10rpx;
				}

			}


		}

		.showSku-box-sku {
			margin-top: 20rpx;

			.showSku-box-sku-title {
				font-size: 32rpx;
				font-weight: bold;
				color: #333333;
			}

			.showSku-box-sku-ruls-item {
				background-color: #f2f2f2;
				color: #333333;
				font-size: 26rpx;
				padding: 6rpx 40rpx;
				border-radius: 20rpx;
				margin: 20rpx 0;
				margin-right: 20rpx;

			}
		}

		.showSku-box-number {
			margin-top: 10rpx;

			text:nth-of-type(1) {
				font-size: 32rpx;
				font-weight: bold;
				color: #333333;
			}
		}

		.showSku-box-submit {
			width: 100%;
			height: 70rpx;
			border-radius: 16rpx;
			background-color: #01c3c5;
			color: #ffffff;
			margin-top: 30rpx;
		}
	}

	.search {
		width: 100%;
		height: auto;
		background-color: #ffffff;
		padding: 20rpx 0;

		.search-box {
			width: 686rpx;
			height: 100%;

		}
	}

	.list {
		width: 100%;
		height: auto;
		margin-top: 20rpx;

		.list-box {
			width: 686rpx;
			height: 100%;
		}

		.list-box-item {
			width: calc(100% - 40rpx);
			height: auto;
			background-color: #ffffff;
			margin-bottom: 20rpx;
			padding: 20rpx;
			border-radius: 16rpx;

			image {
				width: 200rpx;
				height: 200rpx;
				border-radius: 16rpx;
			}

			.list-box-item-right {
				width: calc(100% - 220rpx);
				height: auto;
			}

			.list-box-item-right-title {
				color: #333333;
				font-size: 30rpx;
				font-weight: bold;
			}

			.list-box-item-right-buyReason {
				color: #999999;
				font-size: 26rpx;
				margin-top: 20rpx;
			}

			.list-box-item-right-price {
				margin-top: 20rpx;
			}

			.list-box-item-right-prices {
				color: red;
				font-size: 30rpx;
				font-weight: bold;
			}
		}
	}
</style>