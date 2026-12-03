<template>
	<div class="nf-page nf-integraldetail-page">
		<!-- hero：badge + 标题 + 说明 + 底细条 -->
		<div class="nf-page-hero">
			<span class="nf-page-hero__badge">积分 / 推送</span>
			<h2 class="nf-page-hero__title">活动详情</h2>
			<p class="nf-page-hero__desc">查看积分推送活动的参与用户明细，包含昵称、活动信息与创建时间</p>
		</div>

		<!-- 筛选白卡：页面操作 -->
		<div class="nf-filter-card nf-integraldetail-toolbar-card">
			<div class="nf-filter-card__head">
				<i class="el-icon-back"></i>页面操作
			</div>
			<div class="nf-integraldetail-toolbar">
				<a href="#" class="nf-integraldetail-back" @click.prevent="prev">
					<icon-svg name="jiantou" class="nf-integraldetail-back__icon"></icon-svg>
					返回列表
				</a>
				<span class="nf-integraldetail-toolbar__tip">从积分推送列表进入，查看当前活动的参与明细</span>
			</div>
		</div>

		<!-- tabs 零 margin -->
		<el-tabs v-model="activeName" class="nf-integraldetail-tabs">
			<el-tab-pane label="参与明细" name="first">
				<!-- 表格白卡 -->
				<div class="nf-table-card">
					<el-table v-loading="tableDataLoading" :data="tableData.list" stripe>
						<el-table-column prop="nickName" label="昵称" width="150">
							<template slot-scope="scope">
								<span class="nf-integraldetail-nick">{{scope.row.nickName ? scope.row.nickName : '未绑定'}}</span>
							</template>
						</el-table-column>
						<el-table-column prop="integralName" label="活动名称" width="150">
						</el-table-column>
						<el-table-column prop="describes" label="活动描述">
						</el-table-column>
						<el-table-column prop="money" label="活动金额">
						</el-table-column>
						<el-table-column prop="createTime" label="创建时间" width="160">
						</el-table-column>
					</el-table>
					<div class="nf-table-card__pager">
						<el-pagination @size-change="handleSizeChange" @current-change="handleCurrentChange"
							:page-sizes="[10, 15, 20, 25]" :page-size="limit" :current-page="page"
							layout="total,sizes, prev, pager, next,jumper" :total="tableData.totalCount">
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
				activeName: 'first',
				limit: 10,
				page: 1,
				tableDataLoading: true,
				tableData: []
			}
		},
		methods: {
			// 返回上一级
			prev() {
				this.$router.back()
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
			handleSizeChange(val) {
				this.limit = val
				this.dataSelect()
			},
			handleCurrentChange(val) {
				this.page = val
				this.dataSelect()
			},
			// 获取数据列表
			dataSelect() {
				let sendMoneyId = this.$route.query.sendMoneyId
				this.tableDataLoading = true
				this.$http({
					url: this.$http.adornUrl('integral/selectSendMoneyDetailsList'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'limit': this.limit,
						'sendMoneyId': sendMoneyId,
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					let returnData = data.data
					this.tableData = returnData
				})
			}
		},
		mounted() {
			this.dataSelect()
		}
	}
</script>

<style scoped>
.nf-integraldetail-page {
	overflow-x: hidden;
}

.nf-integraldetail-toolbar {
	display: flex;
	align-items: center;
	justify-content: space-between;
	flex-wrap: wrap;
	gap: 12px;
}

.nf-integraldetail-back {
	display: inline-flex;
	align-items: center;
	gap: 4px;
	font-size: 14px;
	color: #01c3c5;
	text-decoration: none;
}

.nf-integraldetail-back:hover {
	color: #019192;
}

.nf-integraldetail-back__icon {
	width: 1.2em;
	height: 1.2em;
}

.nf-integraldetail-toolbar__tip {
	font-size: 13px;
	color: #909399;
}

.nf-integraldetail-tabs >>> .el-tabs__header {
	margin-bottom: 0;
}

.nf-integraldetail-nick {
	color: #01c3c5;
	cursor: pointer;
}

.nf-table-card__pager {
	display: flex;
	justify-content: center;
	padding-top: 12px;
	margin-top: 4px;
	border-top: 1px solid #E8EAED;
}
</style>
