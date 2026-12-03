<template>
	<view>
		<up-index-list activeColor="#01C3C5" :index-list="indexList">
			<template v-for="(item, index) in itemArr">
				<!-- #ifdef APP-NVUE -->
				<up-index-anchor :text="indexList[index]"></up-index-anchor>
				<!-- #endif -->
				<up-index-item>
					<!-- #ifndef APP-NVUE -->
					<up-index-anchor :text="indexList[index]"></up-index-anchor>
					<!-- #endif -->
					<view class="list-cell" @click="selectCity(cell.name)" v-for="(cell, index) in item">
						{{cell.name}}
					</view>
				</up-index-item>
			</template>
		</up-index-list>
	</view>
</template>

<script setup>
	import {
		ref,
		getCurrentInstance,
		reactive
	} from 'vue';
	import {
		onLoad
	} from '@dcloudio/uni-app';
	const {
		proxy
	} = getCurrentInstance()
	//字母索引列表
	const indexList = reactive([]);
	//城市列表
	const itemArr = reactive([]);
	onLoad(option => {
		getCityList();
	});
	const selectCity = (cityName) => {
		console.log(cityName)
		uni.setStorageSync('city', cityName)
		uni.$emit('city', cityName)
		uni.navigateBack()
	};
	//获取城市列表
	const getCityList = () => {
		proxy.$http.get('/app/division/listCityByInitials').then(res => {
			if (res.code == 0) {
				let indexArr = [];
				let cityArr = []
				res.data.map(item => {
					indexArr.push(item.initials)
					cityArr.push(item.administrativeDivisionList)
				});
				indexList.splice(0, indexList.length, ...indexArr);
				itemArr.splice(0, itemArr.length, ...cityArr)
			}
		})
	};
</script>

<style>
	.list-cell {
		display: flex;
		box-sizing: border-box;
		width: 100%;
		padding: 10px 24rpx;
		overflow: hidden;
		color: #323233;
		font-size: 14px;
		line-height: 24px;
		background-color: #ffffff;
	}
</style>