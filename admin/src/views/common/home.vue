<template>
	<div class="nf-page nf-home-page">
		<!-- hero + 筛选白卡 -->
		<div class="nf-home-header">
			<div class="nf-page-hero nf-home-hero">
				<span class="nf-page-hero__badge">数据中心</span>
				<h2 class="nf-page-hero__title">数据概览</h2>
				<p class="nf-page-hero__desc">用户、充值与订单核心指标实时汇总</p>
			</div>
			<div class="nf-filter-card nf-home-filter">
				<div class="nf-filter-card__head">
					<i class="el-icon-date"></i>订单分析筛选
				</div>
				<div class="nf-home-filter__body">
					<el-select v-model="flag" class="nf-home-filter__select" size="small" @change="orderfenxi">
						<el-option v-for="item in flags" :key="item.value" :label="item.label" :value="item.value">
						</el-option>
					</el-select>
					<el-date-picker
						class="nf-home-filter__date"
						v-model="info.stockDate"
						align="right"
						type="date"
						size="small"
						format="yyyy-MM-dd"
						value-format="yyyy-MM-dd"
						placeholder="选择开始时间"
						popper-class="nf-home-date-popper"
						@change="animeOrder">
					</el-date-picker>
				</div>
			</div>
		</div>

		<!-- KPI 分区 · 用户概览 -->
		<section class="nf-kpi-section">
			<h3 class="nf-kpi-section__title">用户概览<small>实时汇总</small></h3>
			<div class="nf-kpi-grid">
				<div class="nf-kpi-card">
					<div class="nf-kpi-card__label">总用户数</div>
					<div class="nf-kpi-card__value">
						<span>{{ tableData.allNum ? tableData.allNum : 0 }}</span>人
					</div>
				</div>
				<div class="nf-kpi-card">
					<div class="nf-kpi-card__label">今日新增</div>
					<div class="nf-kpi-card__value">
						<span>{{ tableData.todayIncrNum ? tableData.todayIncrNum : 0 }}</span>人
					</div>
				</div>
				<div class="nf-kpi-card">
					<div class="nf-kpi-card__label">本月新增</div>
					<div class="nf-kpi-card__value">
						<span>{{ tableData.monthIncrNum ? tableData.monthIncrNum : 0 }}</span>人
					</div>
				</div>
				<div class="nf-kpi-card">
					<div class="nf-kpi-card__label">本年新增</div>
					<div class="nf-kpi-card__value">
						<span>{{ tableData.yearIncrNum ? tableData.yearIncrNum : 0 }}</span>人
					</div>
				</div>
			</div>
		</section>

		<!-- KPI 分区 · 充值概览 -->
		<section class="nf-kpi-section">
			<h3 class="nf-kpi-section__title">充值概览<small>金额单位：元</small></h3>
			<div class="nf-kpi-grid">
				<div class="nf-kpi-card">
					<div class="nf-kpi-card__label">总充值</div>
					<div class="nf-kpi-card__value">
						<span>{{ tableData2.allAmount ? tableData2.allAmount : 0 }}</span>元
					</div>
				</div>
				<div class="nf-kpi-card">
					<div class="nf-kpi-card__label">今日充值</div>
					<div class="nf-kpi-card__value">
						<span>{{ tableData2.todayAmount ? tableData2.todayAmount : 0 }}</span>元
					</div>
				</div>
				<div class="nf-kpi-card">
					<div class="nf-kpi-card__label">本月充值</div>
					<div class="nf-kpi-card__value">
						<span>{{ tableData2.monthAmount ? tableData2.monthAmount : 0 }}</span>元
					</div>
				</div>
				<div class="nf-kpi-card">
					<div class="nf-kpi-card__label">本年充值</div>
					<div class="nf-kpi-card__value">
						<span>{{ tableData2.yearAmount ? tableData2.yearAmount : 0 }}</span>元
					</div>
				</div>
			</div>
		</section>

		<!-- 双列明细 · tabs 零外距 -->
		<div class="nf-table-card nf-home-detail">
			<el-tabs v-model="activeName" @tab-click="handleClick" class="nf-home-tabs">
				<el-tab-pane label="订单统计" name="first">
					<div class="nf-stat-block">
						<h4 class="nf-stat-block__title">订单量</h4>
						<div class="nf-stat-grid">
							<div class="nf-stat-tile">
								<div class="nf-stat-tile__label">总订单</div>
								<div class="nf-stat-tile__value">
									<span>{{ taskStat2.allNum ? taskStat2.allNum : 0 }}</span>单
								</div>
							</div>
							<div class="nf-stat-tile">
								<div class="nf-stat-tile__label">待支付订单</div>
								<div class="nf-stat-tile__value">
									<span>{{ taskStat2.waitPayNum ? taskStat2.waitPayNum : 0 }}</span>单
								</div>
							</div>
							<div class="nf-stat-tile">
								<div class="nf-stat-tile__label">待接单订单</div>
								<div class="nf-stat-tile__value">
									<span>{{ taskStat2.pendingNum ? taskStat2.pendingNum : 0 }}</span>单
								</div>
							</div>
							<div class="nf-stat-tile">
								<div class="nf-stat-tile__label">问诊中订单</div>
								<div class="nf-stat-tile__value">
									<span>{{ taskStat2.underwayNum ? taskStat2.underwayNum : 0 }}</span>单
								</div>
							</div>
							<div class="nf-stat-tile">
								<div class="nf-stat-tile__label">已完成订单</div>
								<div class="nf-stat-tile__value">
									<span>{{ taskStat2.completeNum ? taskStat2.completeNum : 0 }}</span>单
								</div>
							</div>
							<div class="nf-stat-tile">
								<div class="nf-stat-tile__label">已取消订单</div>
								<div class="nf-stat-tile__value">
									<span>{{ taskStat2.cancelNum ? taskStat2.cancelNum : 0 }}</span>单
								</div>
							</div>
						</div>
					</div>
					<div class="nf-stat-block">
						<h4 class="nf-stat-block__title">订单金额<small>单位：元</small></h4>
						<div class="nf-stat-grid">
							<div class="nf-stat-tile">
								<div class="nf-stat-tile__label">总金额</div>
								<div class="nf-stat-tile__value">
									<span>{{ taskStat.allAmount ? taskStat.allAmount : 0 }}</span>元
								</div>
							</div>
							<div class="nf-stat-tile">
								<div class="nf-stat-tile__label">待支付金额</div>
								<div class="nf-stat-tile__value">
									<span>{{ taskStat.waitPayAmount ? taskStat.waitPayAmount : 0 }}</span>元
								</div>
							</div>
							<div class="nf-stat-tile">
								<div class="nf-stat-tile__label">待接单金额</div>
								<div class="nf-stat-tile__value">
									<span>{{ taskStat.pendingAmount ? taskStat.pendingAmount : 0 }}</span>元
								</div>
							</div>
							<div class="nf-stat-tile">
								<div class="nf-stat-tile__label">问诊中金额</div>
								<div class="nf-stat-tile__value">
									<span>{{ taskStat.underwayAmount ? taskStat.underwayAmount : 0 }}</span>元
								</div>
							</div>
							<div class="nf-stat-tile">
								<div class="nf-stat-tile__label">已完成金额</div>
								<div class="nf-stat-tile__value">
									<span>{{ taskStat.completeAmount ? taskStat.completeAmount : 0 }}</span>元
								</div>
							</div>
							<div class="nf-stat-tile">
								<div class="nf-stat-tile__label">已取消金额</div>
								<div class="nf-stat-tile__value">
									<span>{{ taskStat.cancelAmount ? taskStat.cancelAmount : 0 }}</span>元
								</div>
							</div>
						</div>
					</div>
				</el-tab-pane>
				<!-- <el-tab-pane label="订单收入统计" name="orders">
					...
				</el-tab-pane> -->
				<el-tab-pane label="用户分析" name="userF">
					<div class="nf-stat-grid">
						<div class="nf-stat-tile">
							<div class="nf-stat-tile__label">总用户</div>
							<div class="nf-stat-tile__value">
								<span>{{ userStat.allNum ? userStat.allNum : 0 }}</span>人
							</div>
						</div>
						<div class="nf-stat-tile">
							<div class="nf-stat-tile__label">普通用户</div>
							<div class="nf-stat-tile__value">
								<span>{{ userStat.ordinaryUserNum ? userStat.ordinaryUserNum : 0 }}</span>人
							</div>
						</div>
						<div class="nf-stat-tile">
							<div class="nf-stat-tile__label">会员用户</div>
							<div class="nf-stat-tile__value">
								<span>{{ userStat.vipUserNum ? userStat.vipUserNum : 0 }}</span>人
							</div>
						</div>
						<div class="nf-stat-tile">
							<div class="nf-stat-tile__label">H5用户</div>
							<div class="nf-stat-tile__value">
								<span>{{ userStat.h5UserNum ? userStat.h5UserNum : 0 }}</span>人
							</div>
						</div>
						<div class="nf-stat-tile">
							<div class="nf-stat-tile__label">APP用户</div>
							<div class="nf-stat-tile__value">
								<span>{{ userStat.appUserNum ? userStat.appUserNum : 0 }}</span>人
							</div>
						</div>
						<div class="nf-stat-tile">
							<div class="nf-stat-tile__label">小程序用户</div>
							<div class="nf-stat-tile__value">
								<span>{{ userStat.webUserNum ? userStat.webUserNum : 0 }}</span>人
							</div>
						</div>
						<div class="nf-stat-tile">
							<div class="nf-stat-tile__label">医生总用户</div>
							<div class="nf-stat-tile__value">
								<span>{{ userStat.doctorUserNum ? userStat.doctorUserNum : 0 }}</span>人
							</div>
						</div>
					</div>
				</el-tab-pane>
			</el-tabs>
		</div>

		<!-- 双列图表 -->
		<div class="nf-home-charts">
			<div class="nf-chart-card">
				<div class="nf-chart-card__head">
					<span class="nf-chart-card__title">订单折线图</span>
					<el-date-picker
						class="nf-home-chart-date"
						v-model="selectYear"
						:picker-options="pickerOptions"
						type="daterange"
						size="small"
						align="right"
						unlink-panels
						range-separator="至"
						start-placeholder="开始"
						end-placeholder="结束"
						popper-class="nf-home-date-popper"
						@change="selectYears">
					</el-date-picker>
				</div>
				<div id="Chart1" class="Chart1" v-loading="tableDataLoading1"></div>
			</div>
			<div class="nf-chart-card">
				<div class="nf-chart-card__head">
					<span class="nf-chart-card__title">用户增长折线图</span>
					<el-date-picker
						class="nf-home-chart-date"
						v-model="selectDayDate"
						:picker-options="pickerOptions"
						type="daterange"
						size="small"
						align="right"
						unlink-panels
						range-separator="至"
						start-placeholder="开始"
						end-placeholder="结束"
						popper-class="nf-home-date-popper"
						@change="selectTime">
					</el-date-picker>
				</div>
				<div id="Chart2" class="Chart1" v-loading="tableDataLoading2"></div>
			</div>
		</div>
	</div>
</template>

<script>
	//按需加载echarts
	import * as echarts from 'echarts/core';
	import {
		ToolboxComponent,
		TooltipComponent,
		GridComponent,
		LegendComponent
	} from 'echarts/components';
	import {
		LineChart
	} from 'echarts/charts';
	import {
		UniversalTransition
	} from 'echarts/features';
	import {
		CanvasRenderer
	} from 'echarts/renderers';
	export default {
		data() {
			return {
				limit: 5,
				page: 1,
				tableData: {},
				tableData2:{},
				tableData2: {
					list: [],
					totalCount: 0
				},
				colonelData: [],
				commodityData: [],
				userjfData: [],
				incomeData: [],
				activeName: 'first',
				tableDataLoading: true,
				flag: 1,
				usersumData: {},
				taskStat: {},
				taskStat2:{},
				data: '',
				time: '',
				platform: '',
				type: '',
				balance: -1,
				flag: 1,
				info: {
					stockDate: this.getNowTime(), //日期
				},
				flags: [{
					value: 1,
					label: '按天查询'
				}, {
					value: 2,
					label: '按月查询'
				}, {
					value: 3,
					label: '按年查询'
				}],
				userStat:{},
				tableDataSy:{},
				
				tableDataLoading1: true,
				tableDataLoading2: true,
				orderEcharts: {}, //订单折线图
				increaseEcharts: {}, //用户增长折线图
				selectDayDate: '',
				pickerOptions: {
					onPick: ({
						maxDate,
						minDate
					}) => {
						// 把选择的第一个日期赋值给一个变量。
						this.choiceDate = minDate.getTime()
						// 如何你选择了两个日期了，就把那个变量置空
						if (maxDate) this.choiceDate = ''
					},
					disabledDate: time => {
						// 如何选择了一个日期
						if (this.choiceDate) {
							// 7天的时间戳
							const one = 6 * 24 * 3600 * 1000
							// 当前日期 - one = 7天之前
							const minTime = this.choiceDate - one
							// 当前日期 + one = 7天之后
							const maxTime = this.choiceDate + one
							return (
								time.getTime() < minTime ||
								time.getTime() > maxTime
							)
						} else {
							return false
						}
					}
				},
				bodyStyle: {
					padding: '0'
				},
				selectYear: '',
				qiehuan_type: 1,
				lirunStat: {},
			}
		},
		mounted() {
			// this.colonel()
			this.taskData()
			this._getData() //用户统计
			// this.incomeSelect()//收入
			
			this.getUserOrderEcharts();
			this.getUserIncreaseEcharts()
		},
		methods: {
			// 详情跳转
			updates(row) {
				this.$router.push({
					path: '/userDetail',
					query: {
						userId: row.userId
					}
				})
			},
			updates1(row) {
				this.$router.push({
					path: '/userDetail',
					query: {
						userId: row.userId
					}
				})
			},
			updates2(row) {
				this.$router.push({
					path: '/userDetail',
					query: {
						userId: row.userId2
					}
				})
			},
			handleSizeChange(val) {
				this.limit = val;
				this.colonel();
			},
			handleCurrentChange(val) {
				this.page = val;
				this.colonel();
			},
			// 用户分析选择日期
			animeDat() {
				this._getData()
			},
			// 订单分析选择日期
			animeOrder() {
				this.taskData()
				this.colonel()
				// this.userData()
				// this.colonelSy()
			},
			// 订单分析年月日
			orderfenxi(value) {
				let vanumber = value
				if (vanumber === 1) {
					this.flag = 1
					this.taskData()
					this.colonel()
					// this.userData()
					// this.colonelSy()
				}
				if (vanumber === 2) {
					this.flag = 2
					this.taskData()
					this.colonel()
					// this.userData()
					// this.colonelSy()
				}
				if (vanumber === 3) {
					this.flag = 3
					this.taskData()
					this.colonel()
					// this.userData()
					// this.colonelSy()
				}
			},
			// Tabs点击事件
			handleClick(tab, event) {
				if (tab._props.label == '订单统计') {
					this.taskData()
				}
				if (tab._props.label == '订单收入分析') {
					this.colonel()
				}
				if (tab._props.label == '用户分析') {
					this.userData()
				}
				if (tab._props.label == '收益统计') {
					this.colonelSy()
				}
				
				
			},
			//处理默认选中当前日期
			getNowTime() {
				var now = new Date();
				var year = now.getFullYear(); //得到年份
				var month = now.getMonth(); //得到月份
				var date = now.getDate(); //得到日期
				var hh = now.getHours() < 10 ? "0" + now.getHours() : now.getHours();
				var mm = now.getMinutes() < 10 ? "0" + now.getMinutes() : now.getMinutes();
				var ss = now.getSeconds() < 10 ? "0" + now.getSeconds() : now.getSeconds();
				month = month + 1;
				month = month.toString().padStart(2, "0");
				date = date.toString().padStart(2, "0");
				var defaultDate = `${year}-${month}-${date}`;
				return defaultDate;
				this.$set(this.info, "stockDate", defaultDate);
			},
			// 用户统计
			_getData() {
				this.$http({
					url: this.$http.adornUrl('admin/statistics/userStatistics'),
					method: 'get',
					params: this.$http.adornParams({})
				}).then(({
					data
				}) => {
					if (data.code == 0) {
						let returnData = data.data;
						this.tableData = returnData.userNumVO
						this.tableData2 = returnData.rechargeVO
					}

				})
			},
			// 收入统计
			//  incomeSelect(){
			//  this.$http({
			// url: this.$http.adornUrl('statistical/income'),
			// method: 'get',
			// params: this.$http.adornParams({
			// })
			//  }).then(({data}) => {
			//   if(data.code == 0){
			// 	  let returnData = data.data;
			// 	  this.incomeData = returnData
			//   }
			//  })
			//  },
			//订单统计
			taskData() {
				this.$http({ 
					url: this.$http.adornUrl('admin/statistics/orderStatistics'),
					method: 'get',
					params: this.$http.adornParams({
						'statisticsDate': this.info.stockDate,
						'statisticsType': this.flag,
					})
				}).then(({
					data
				}) => {
					let returnData = data.data;
					this.taskStat = returnData.amountVO
					this.taskStat2 = returnData.orderVO
				})
			},
			// 订单收入分析
			colonel() {
				this.tableDataLoading = true
				this.$http({
					url: this.$http.adornUrl('orders/getPingIncome'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'limit': this.limit,
						'time': this.info.stockDate,
						'flag': this.flag,
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					if (data.code == 0) {
						let returnData = data.data
						this.tableData2 = returnData
					}
				})
			},
			//用户分析（下）
			userData() {
				this.$http({
					url: this.$http.adornUrl('admin/statistics/userTypeStatistics'),
					method: 'get',
					params: this.$http.adornParams({
						'statisticsDate': this.info.stockDate,
						'statisticsType': this.flag,
					})
				}).then(({
					data
				}) => {
					let returnData = data.data;
					this.userStat = returnData
				})
			},
			// 收益统计
			colonelSy() {
				this.tableDataLoading = true
				this.$http({
					url: this.$http.adornUrl('orders/orderStatistics'),
					method: 'get',
					params: this.$http.adornParams({
						'time': this.info.stockDate,
						'flag': this.flag,
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					if (data.code == 0) {
						let returnData = data.data
						this.tableDataSy = returnData
					}
				})
			},
			//订单折线图
			getUserOrderEcharts(startTime, endTime) {
				this.tableDataLoading1 = true
				var times = this.info.stockDate.slice(0,10)
				if (startTime) {
					var startTime = startTime
					var endTime = endTime
				} else {
					var now = Date.parse(new Date())
					var choiceDate = Date.parse(new Date())
					var one = 6 * 24 * 3600 * 1000
					var minTime = choiceDate - one
					var oldD = new Date(minTime)
					var year = oldD.getFullYear();
					var month = oldD.getMonth();
					var date = oldD.getDate();
					month = month + 1;
					month = month.toString().padStart(2, "0");
					date = date.toString().padStart(2, "0");
					var defaultDate = `${year}-${month}-${date}`;
			
					var startTime = defaultDate
					var endTime = times
					this.selectYear = [startTime, endTime]
				}
			
				this.$http({
					url: this.$http.adornUrl('admin/statistics/orderLineChartStatistics'),
					method: 'get',
					params: this.$http.adornParams({
						'startTime': startTime ? startTime : '',
						'endTime': endTime ? endTime : ''
					})
				}).then(({
					data
				}) => {
					if (data && data.code == 0) {
						this.orderEcharts = data.data
						this.setEcharts()
						this.tableDataLoading1 = false
					}
				})
			},
			//用户增长折线图
			getUserIncreaseEcharts(startTime, endTime) {
				this.tableDataLoading2 = true
				var times = this.info.stockDate.slice(0,10)
				console.log('times',times)
				if (startTime) {
					var startTime = startTime
					var endTime = endTime
				} else {
					var now = Date.parse(new Date())
					var choiceDate = Date.parse(new Date())
					var one = 6 * 24 * 3600 * 1000
					var minTime = choiceDate - one
					var oldD = new Date(minTime)
					var year = oldD.getFullYear();
					var month = oldD.getMonth();
					var date = oldD.getDate();
					month = month + 1;
					month = month.toString().padStart(2, "0");
					date = date.toString().padStart(2, "0");
					var defaultDate = `${year}-${month}-${date}`;
			
					var startTime = defaultDate
					var endTime = times
					this.selectDayDate = [startTime, endTime]
				}
				this.$http({
					url: this.$http.adornUrl('admin/statistics/userLineChartStatistics'),
					method: 'get',
					params: this.$http.adornParams({
						'startTime': startTime ? startTime : '',
						'endTime': endTime ? endTime : ''
					})
				}).then(({
					data
				}) => {
					if (data && data.code == 0) {
						this.increaseEcharts = data.data
						this.setEcharts2()
						this.tableDataLoading2 = false
					}
				})
			},
			setEcharts() {
				echarts.use([
					ToolboxComponent,
					TooltipComponent,
					GridComponent,
					LegendComponent,
					LineChart,
					CanvasRenderer,
					UniversalTransition
				]);
			
				var chartDom = document.getElementById('Chart1');
				var myChart = echarts.init(chartDom);
				var option;
			
				option = {
					tooltip: {
						trigger: 'axis'
					},
					legend: {
						data: ['订单总量', '待支付单量', '待服务订单', '问诊中订单', '已取消订单', '已完成订单'],
						top: '5%'
					},
					grid: {
						left: '3%',
						right: '4%',
						bottom: '3%',
						containLabel: true
					},
					toolbox: {
						top: '3%',
						feature: {
							saveAsImage: {},
			
						}
					},
					xAxis: {
						type: 'category',
						boundaryGap: false,
						data: this.orderEcharts.dateList
					},
					yAxis: {
						type: 'value'
					},
					series: [{
							name: '订单总量',
							type: 'line',
							stack: 'Total',
							data: this.orderEcharts.orderNumList
						},
						{
							name: '待支付单量',
							type: 'line',
							stack: 'Total',
							data: this.orderEcharts.waitPayOrderNumList
						},
						{
							name: '待服务订单',
							type: 'line',
							stack: 'Total',
							data: this.orderEcharts.pendingOrderNumList
						},
						{
							name: '问诊中订单',
							type: 'line',
							stack: 'Total',
							data: this.orderEcharts.underwayOrderNumList
						},
						{
							name: '已取消订单',
							type: 'line',
							stack: 'Total',
							data: this.orderEcharts.cancelOrderNumList
						},
						{
							name: '已完成订单',
							type: 'line',
							stack: 'Total',
							data: this.orderEcharts.completedOrderNumList
						},
					]
				};
			
				option && myChart.setOption(option);
			},
			setEcharts2() {
				echarts.use([
					ToolboxComponent,
					TooltipComponent,
					GridComponent,
					LegendComponent,
					LineChart,
					CanvasRenderer,
					UniversalTransition
				]);
				var chartDom = document.getElementById('Chart2');
				var myChart = echarts.init(chartDom);
				var option;
			
				option = {
					tooltip: {
						trigger: 'axis'
					},
					legend: {
						data: ['用户增长量','医生增长量'],
						top: '5%'
					},
					grid: {
						left: '3%',
						right: '4%',
						bottom: '3%',
						containLabel: true
					},
					toolbox: {
						top: '3%',
						feature: {
							saveAsImage: {},
			
						}
					},
					xAxis: {
						type: 'category',
						boundaryGap: false,
						data: this.increaseEcharts.dateList
					},
					yAxis: {
						type: 'value'
					},
					series: [{
						name: '用户增长量',
						type: 'line',
						stack: 'Total',
						data: this.increaseEcharts.userNumList
					},
					 {
					 	name: '医生增长量',
					 	type: 'line',
					 	stack: 'Total',
					 	data: this.increaseEcharts.doctorNumList
					 },]
				};
			
				option && myChart.setOption(option);
			},
			selectYears(e) {
				console.log(e,'`````````',this.info.stockDate)
				if (e == null) {
					this.getUserOrderEcharts()
				} else {
					var now = new Date(e[0]);
					var year = now.getFullYear();
					var month = now.getMonth();
					var date = now.getDate();
					month = month + 1;
					month = month.toString().padStart(2, "0");
					date = date.toString().padStart(2, "0");
					var defaultDate = `${year}-${month}-${date}`;
					
					var now1 = new Date(e[1]);
					var year1 = now1.getFullYear();
					var month1 = now1.getMonth();
					var date1 = now1.getDate();
					month1 = month + 1;
					month1 = month.toString().padStart(2, "0");
					date1 = date1.toString().padStart(2, "0");
					var defaultDate1 = `${year1}-${month1}-${date1}`;
					
					let startTime = defaultDate
					let endTime = defaultDate1
					console.log(startTime,'`````````',endTime)
					this.getUserOrderEcharts(startTime, endTime)
				}
			},
			selectTime(e) {
				console.log(e)
				if (e == null) {
					this.getUserIncreaseEcharts()
				} else {
					var now = new Date(e[0]);
					var year = now.getFullYear();
					var month = now.getMonth();
					var date = now.getDate();
					month = month + 1;
					month = month.toString().padStart(2, "0");
					date = date.toString().padStart(2, "0");
					var defaultDate = `${year}-${month}-${date}`;
					
					var now1 = new Date(e[1]);
					var year1 = now1.getFullYear();
					var month1 = now1.getMonth();
					var date1 = now1.getDate();
					month1 = month + 1;
					month1 = month.toString().padStart(2, "0");
					date1 = date1.toString().padStart(2, "0");
					var defaultDate1 = `${year1}-${month1}-${date1}`;
					
					let startTime = defaultDate
					let endTime = defaultDate1
					
					this.getUserIncreaseEcharts(startTime, endTime)
				}
			},
		}
	}
</script>

<style scoped>
.nf-home-page {
	overflow-x: hidden;
}

/* hero + 筛选并排 */
.nf-home-header {
	display: flex;
	align-items: stretch;
	gap: 12px;
	margin-bottom: 12px;
}

.nf-home-hero {
	flex: 1;
	margin-bottom: 0;
	min-width: 0;
}

.nf-home-filter {
	flex: 0 0 300px;
	margin-bottom: 0;
	display: flex;
	flex-direction: column;
	justify-content: center;
}

.nf-home-filter__body {
	display: flex;
	flex-direction: column;
	gap: 10px;
}

.nf-home-filter__select,
.nf-home-filter__date {
	width: 100% !important;
}

/* 双列明细 */
.nf-home-detail {
	margin-bottom: 12px;
	overflow: hidden;
}

.nf-home-tabs {
	margin-bottom: 0;
}

.nf-home-tabs >>> .el-tabs__header {
	margin-bottom: 0;
}

.nf-home-tabs >>> .el-tabs__nav-wrap::after {
	height: 1px;
	background-color: #E8EAED;
}

.nf-home-tabs >>> .el-tabs__item.is-active {
	color: #01c3c5;
	font-weight: 600;
}

.nf-home-tabs >>> .el-tabs__active-bar {
	background-color: #01c3c5;
}

/* 明细块标题副标 */
.nf-stat-block__title small {
	margin-left: 8px;
	font-size: 12px;
	font-weight: 400;
	color: var(--nf-text-secondary);
}

/* 双列图表 */
.nf-home-charts {
	display: grid;
	grid-template-columns: repeat(2, 1fr);
	gap: 12px;
	margin-bottom: 12px;
}

.nf-chart-card {
	background: #fff;
	border: 1px solid #E8EAED;
	border-radius: 8px;
	padding: 16px;
	box-shadow: 0 1px 4px rgba(0, 0, 0, 0.06);
	min-width: 0;
	overflow: hidden;
}

.nf-chart-card__head {
	display: flex;
	align-items: center;
	justify-content: space-between;
	gap: 12px;
	margin-bottom: 12px;
	min-height: 32px;
}

.nf-chart-card__title {
	font-size: 14px;
	font-weight: 600;
	color: #1A2433;
	flex-shrink: 0;
}

.nf-home-chart-date {
	width: 260px !important;
	max-width: 100%;
	flex-shrink: 1;
}

.nf-home-chart-date >>> .el-range-input {
	font-size: 12px;
}

.Chart1 {
	width: 100%;
	height: 300px;
}

@media (max-width: 1200px) {
	.nf-home-charts {
		grid-template-columns: 1fr;
	}

	.nf-home-chart-date {
		width: 240px !important;
	}
}

@media (max-width: 768px) {
	.nf-home-header {
		flex-direction: column;
	}

	.nf-home-filter {
		flex: 1 1 auto;
	}

	.nf-chart-card__head {
		flex-direction: column;
		align-items: flex-start;
	}

	.nf-home-chart-date {
		width: 100% !important;
	}
}
</style>

<style>
/* 日期面板挂到 body，避免盖住顶栏/侧栏交互区误触 */
.nf-home-date-popper {
	z-index: 2000 !important;
}
</style>
