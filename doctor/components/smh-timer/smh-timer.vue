<template>
	<view class="count_down">
		<text class="tits">{{minutes1}}</text>
		<text class="tits">{{minutes}}</text>
		<text class="tits">:</text>
		<text class="tits">{{second1}}</text>
		<text class="tits">{{second}}</text>
	</view>
</template>

<script setup>
	import {
		ref,
		watch,
		onMounted,
		onUnmounted
	} from 'vue';

	// 定义 props
	const props = defineProps({
		auto: {
			type: Boolean,
			default: true
		}
	});

	// 定义响应式数据
	const Number = ref(0);
	const minutes = ref(0);
	const minutes1 = ref(0);
	const second = ref(0);
	const second1 = ref(0);
	const countDown1 = ref(0);
	const interval = ref(null);

	// 监听 Number 的变化
	watch(Number, (val) => {
		countDown1.value = Number.value;
		countDown(Number.value);
		// 触发自定义事件
		const emit = defineEmits(['timing']);
		emit('timing', Number.value);
	});

	// 组件挂载时执行
	onMounted(() => {
		if (props.auto) {
			interval.value = setInterval(() => {
				Number.value++;
			}, 1000);
		}
	});

	// 组件卸载时清除定时器
	onUnmounted(() => {
		clearInterval(interval.value);
	});

	// 定义方法
	const reset = () => {
		clearInterval(interval.value);
		Number.value = 0;
		minutes.value = 0;
		minutes1.value = 0;
		second.value = 0;
		second1.value = 0;
		countDown1.value = 0;
		interval.value = setInterval(() => {
			Number.value++;
		}, 1000);
	};

	const start = () => {
		interval.value = setInterval(() => {
			Number.value++;
		}, 1000);
	};

	const clear = () => {
		clearInterval(interval.value);
	};

	const countDown = (countDown) => {
		if (countDown > 59) {
			let d = parseInt(countDown / 60);
			let minute = d.toString().split('');
			if (minute.length === 1) {
				minutes.value = minute[0];
				minutes1.value = 0;
			} else {
				minutes1.value = minute[0];
				minutes.value = minute[1];
			}

			let dd = countDown % 60;
			let numbers = dd.toString().split('');
			if (numbers.length === 1) {
				second1.value = 0;
				second.value = numbers[0];
			} else {
				second1.value = numbers[0];
				second.value = numbers[1];
			}
		} else {
			minutes.value = 0;
			minutes1.value = 0;
			let numbers = countDown.toString().split('');
			if (numbers.length === 1) {
				second.value = numbers[0];
				second1.value = 0;
			} else {
				second1.value = numbers[0];
				second.value = numbers[1];
			}
		}
	};
</script>

<style lang="scss" scoped>
	.count_down {
		display: flex;
		align-items: center;
		// margin-bottom: 60rpx;
		flex-direction: row;
		justify-content: center;
		margin-left: 5rpx;



	}

	.tits {
		display: block;
		color: #FFFFFF;
		margin-right: 6rpx;
		font-size: 32rpx;
		// font-weight: bold;
	}

	.maohao {
		padding: 0 10rpx;
		font-size: 30rpx;
		font-weight: bold;
	}
</style>