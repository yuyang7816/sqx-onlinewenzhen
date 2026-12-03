<template>
	<div class="nf-page nf-fenxiao-order-page">
		<!-- hero：badge + 标题 + 说明 + 底细条 -->
		<div class="nf-page-hero">
			<span class="nf-page-hero__badge">分销 / 订单</span>
			<h2 class="nf-page-hero__title">分销订单</h2>
			<p class="nf-page-hero__desc">查看与管理分销佣金订单，支持按分销状态、手机号筛选查询</p>
		</div>

		<!-- 筛选白卡 -->
		<div class="nf-filter-card nf-fenxiao-order-filter">
			<div class="nf-filter-card__head">
				<i class="el-icon-search"></i>筛选查询
			</div>
			<div class="nf-fenxiao-order-filter__body">
				<div class="nf-fenxiao-order-filter__fields">
					<div class="nf-fenxiao-order-filter__item">
						<span class="nf-fenxiao-order-filter__label">分销状态：</span>
						<el-select v-model="status" placeholder="请选择分销类型" class="nf-fenxiao-order-filter__select"
							@change="selectTrigger(status)">
							<el-option v-for="item in statusnum" :key="item.value" :label="item.label" :value="item.value">
							</el-option>
						</el-select>
					</div>
					<div class="nf-fenxiao-order-filter__item">
						<span class="nf-fenxiao-order-filter__label">手机号：</span>
						<el-input class="nf-fenxiao-order-filter__input" @keydown.enter.native="select" clearable
							placeholder="请输入手机号" v-model="phone"></el-input>
					</div>
				</div>
				<div class="nf-fenxiao-order-filter__actions">
					<el-button type="primary" size="small" icon="el-icon-search" @click="select">查询</el-button>
					<el-button type="primary" size="small" icon="el-icon-refresh-left" @click="cleans">重置</el-button>
					<el-button type="primary" size="small" icon="el-icon-refresh" @click="refresh">刷新</el-button>
				</div>
			</div>
		</div>

		<!-- tabs 零 margin -->
		<el-tabs v-model="activeName" class="nf-fenxiao-order-tabs">
			<el-tab-pane label="分销订单列表" name="first">
				<!-- 表格白卡 -->
				<div class="nf-table-card">
					<el-table v-loading="tableDataLoading" :data="tableData" stripe>
						<el-table-column prop="id" label="编号">
						</el-table-column>
						<el-table-column prop="userId" label="用户id">
							<template slot-scope="scope">
								<el-button size="mini" class="nf-link-btn" type="primary" @click="updates(scope.row)">
									{{scope.row.userId}}
								</el-button>
							</template>
						</el-table-column>
						<el-table-column prop="phone" label="手机号">
						</el-table-column>
						<el-table-column prop="commissionPrice" label="订单佣金">
						</el-table-column>
						<el-table-column prop="status" label="分销状态">
							<template slot-scope="scope">
								<span v-if="scope.row.status == 1">未到账</span>
								<span v-if="scope.row.status == 2">已到账</span>
							</template>
						</el-table-column>
						<el-table-column prop="detail" label="分销明细">
						</el-table-column>
						<el-table-column prop="createAt" label="创建时间">
						</el-table-column>
					</el-table>
					<div class="nf-table-card__pager">
						<el-pagination @size-change="handleSizeChange" @current-change="handleCurrentChange"
							:page-sizes="[5, 10, 15, 20]" :page-size="size" :current-page="page"
							layout="total,sizes, prev, pager, next" :total="totalnum">
						</el-pagination>
					</div>
				</div>
			</el-tab-pane>
		</el-tabs>
	</div>
</template>

<script>
	export default {
		data() {
			return {
				size: 5,
				page: 1,
				userId: '',
				phone: '',
				totalnum: 0,
				moneyFrom: 0,
				formLabelWidth: '200px',
				activeName: 'first',
				tableDataLoading: false,
				tableData: [],
				status: 0,
				statusnum: [{
					value: 0,
					label: '全部'
				}, {
					value: 1,
					label: '未到账'
				}, {
					value: 2,
					label: '已到账'
				}],
			}
		},
		filters: {
			numFilter(value) {
				let realVal = ''
				if (!isNaN(value) && value !== '') {
					realVal = parseFloat(value).toFixed(2)
				} else {
					realVal = '--'
				}
				return realVal
			}
		},
		methods: {
			handleSizeChange(val) {
				this.size = val;
				this.dataSelect()
			},
			handleCurrentChange(val) {
				this.page = val;
				this.dataSelect()
			},
			// 详情跳转
			updates(row) {
				this.$router.push({
					path: '/userDetail',
					query: {
						userId: row.userId
					}
				})
			},
			selectTrigger() {
				this.size = 5
				this.page = 1
				this.dataSelect()
			},
			//搜索
			select() {
				this.page = 1
				this.size = 5
				this.dataSelect()
			},
			// 重置
			cleans() {
				this.status = 0
				this.phone = ''
				this.dataSelect()
			},
			// 刷新
			refresh() {
				this.dataSelect()
			},
			// 获取订单数据
			dataSelect() {
				let page = this.page - 1
				this.tableDataLoading = true
				this.$http({
					url: this.$http.adornUrl('ordersRelation/list'),
					method: 'get',
					params: this.$http.adornParams({
						'page': page,
						'size': this.size,
						'userId': this.userId,
						'phone': this.phone,
						'status': this.status,
						'moneyFrom': this.moneyFrom
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					let returnData = data.data;
					this.tableData = returnData.content
					this.totalnum = returnData.totalElements
				})
			}
		},
		mounted() {
			this.dataSelect()
		}
	};
</script>

<style scoped>
.nf-fenxiao-order-page {
	overflow-x: hidden;
}

.nf-fenxiao-order-filter__body {
	display: flex;
	align-items: flex-end;
	justify-content: space-between;
	flex-wrap: wrap;
	gap: 12px;
}

.nf-fenxiao-order-filter__fields {
	display: flex;
	flex-wrap: wrap;
	align-items: center;
	gap: 12px 16px;
}

.nf-fenxiao-order-filter__item {
	display: flex;
	align-items: center;
}

.nf-fenxiao-order-filter__label {
	font-size: 13px;
	color: #606266;
	white-space: nowrap;
	margin-right: 8px;
}

.nf-fenxiao-order-filter__select,
.nf-fenxiao-order-filter__input {
	width: 150px;
}

.nf-fenxiao-order-filter__actions {
	display: flex;
	align-items: center;
	gap: 8px;
	flex-shrink: 0;
	flex-wrap: wrap;
}

.nf-fenxiao-order-tabs >>> .el-tabs__header {
	margin-bottom: 0;
}

.nf-table-card__pager {
	display: flex;
	justify-content: center;
	padding-top: 12px;
	margin-top: 4px;
	border-top: 1px solid #E8EAED;
}

.nf-link-btn.el-button--primary {
	background-color: transparent !important;
	border: none !important;
	padding: 0 !important;
	color: #01c3c5;
}

.nf-link-btn.el-button--primary:hover,
.nf-link-btn.el-button--primary:focus {
	color: #019192;
	background-color: transparent !important;
}
</style>
