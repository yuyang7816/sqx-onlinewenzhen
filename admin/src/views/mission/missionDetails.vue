<template>
	<div class="nf-page nf-missiondetails-page">
		<!-- hero：badge + 标题 + 说明 + 底细条 -->
		<div class="nf-page-hero">
			<span class="nf-page-hero__badge">服务 / 派单</span>
			<h2 class="nf-page-hero__title">派单详情</h2>
			<p class="nf-page-hero__desc">查看派单基础信息、状态与接单记录，支持查看接单人提交内容与审核状态</p>
		</div>

		<!-- 操作白卡 -->
		<div class="nf-filter-card nf-missiondetails-toolbar-card">
			<div class="nf-filter-card__head">
				<i class="el-icon-back"></i>页面操作
			</div>
			<div class="nf-missiondetails-toolbar">
				<a href="#" class="nf-missiondetails-back" @click.prevent="prev">
					<icon-svg name="jiantou" class="nf-missiondetails-back__icon"></icon-svg>
					返回列表
				</a>
				<span class="nf-missiondetails-toolbar__tip">从服务列表进入，查看当前派单的完整信息与接单明细</span>
			</div>
		</div>

		<!-- 派单信息白卡 · 双列明细格 -->
		<div class="nf-filter-card nf-missiondetails-info-card">
			<div class="nf-filter-card__head">
				<i class="el-icon-document"></i>派单信息
			</div>
			<div class="nf-missiondetails-info-table-wrap">
				<table class="nf-missiondetails-info-table">
					<tbody>
						<tr>
							<th>用户名称</th>
							<td>{{tableData.nickName}}</td>
							<th>标题</th>
							<td>{{tableData.title}}</td>
							<th class="nf-missiondetails-info-table__label--wide">服务要求</th>
							<td class="border-rt">{{tableData.content}}</td>
						</tr>
						<tr>
							<th>验证信息</th>
							<td>{{tableData.verifyContent}}</td>
							<th>打开内容</th>
							<td class="nf-missiondetails-info-table__cell--wide">{{tableData.openContent}}</td>
							<th>编号</th>
							<td class="border-rt">{{tableData.id}}</td>
						</tr>
						<tr>
							<th>数量</th>
							<td>{{tableData.taskNum}}</td>
							<th>接单数量</th>
							<td>{{tableData.endNum}}</td>
							<th>发布时间</th>
							<td class="border-rt">{{tableData.createTime}}</td>
						</tr>
						<tr>
							<th>截至时间</th>
							<td>{{tableData.endTime}} </td>
							<th>审核时间（按分）</th>
							<td>{{tableData.auditTime}}</td>
							<th>服务限时（按分）</th>
							<td class="border-rt">{{tableData.restrictTime}}</td>
						</tr>
						<tr>
							<th>状态</th>
							<td>
								<span v-if="tableData.state == 0">待审核</span>
								<span v-else-if="tableData.state == 1" class="nf-status-brand">进行中</span>
								<span v-else-if="tableData.state == 2">已结束</span>
								<span v-else-if="tableData.state == 3">已拒绝</span>
								<span v-else-if="tableData.state == 4">已结算</span>
							</td>
							<th>打开方式</th>
							<td>
								<span v-if="tableData.openType== 1">链接打开</span>
								<span v-if="tableData.openType== 2">口令打开</span>
								<span v-if="tableData.openType== 3">扫码打开</span>
							</td>
							<th>打开app分类</th>
							<td class="border-rt">{{tableData.openApp}}</td>
						</tr>
						<tr>
							<th class="border-bt">验证信息</th>
							<td class="border-bt">{{tableData.verifyContent}}</td>
							<th class="border-bt">价格(原价)</th>
							<td class="border-bt">{{tableData.taskOriginalPrice}}</td>
						</tr>
					</tbody>
				</table>
			</div>
		</div>

		<!-- 表格白卡 · 接单记录 -->
		<div class="nf-table-card">
			<div class="nf-missiondetails-section-head">
				<i class="el-icon-s-order"></i>接单记录
			</div>
			<el-table
				v-loading="tableDataLoading"
				:data="taskData.list"
				stripe>
				<el-table-column
				fixed
				prop="id"
				label="接单id">
				</el-table-column>
				<el-table-column
				prop="nickName"
				label="接单人名称"
				width="150">
				</el-table-column>
				 <el-table-column
				 prop="content"
				 label="提交内容"
				 width="150">
				 <template slot-scope="scope">
				   <span>{{scope.row.content}}</span>
				 </template>
				 </el-table-column>
				<el-table-column
				prop="money"
				label="价格(接单时收取的价格)"
				width="180">
				</el-table-column>
				<el-table-column
				prop="zhiMoney"
				label="直属收益">
				</el-table-column>
				<el-table-column
				prop="feiMoney"
				label="非直属收益"
				width="150">
				</el-table-column>
				<el-table-column
				prop="pingMoney"
				label="平台收益">
				</el-table-column>
				<el-table-column
				prop="auditContent"
				label="拒绝原因"
				width="160">
				</el-table-column>
				<el-table-column
				prop="category"
				label="拒绝类型"
				width="160">
				</el-table-column>
				<el-table-column
				prop="createTime"
				label="创建时间"
				width="160">
				</el-table-column>
				<el-table-column
				prop="auditTime"
				label="审核时间"
				width="160">
				</el-table-column>
				<el-table-column
				 fixed='right'
				prop="state"
				label="状态"
				width="100">
				<template slot-scope="scope">
					<span class="nf-status-brand" v-if="scope.row.state === 0 ">接单成功</span>
					<span class="nf-status-brand" v-if="scope.row.state === 1 ">提交待审核</span>
					<span class="nf-status-brand" v-if="scope.row.state === 2 ">审核成功</span>
					<span class="nf-status-brand" v-if="scope.row.state === 3 ">已拒绝</span>
					<span class="nf-status-brand" v-if="scope.row.state === 4 ">已维权</span>
					<span class="nf-status-brand" v-if="scope.row.state === 5 ">已放弃</span>
				</template>
				</el-table-column>
				<el-table-column
					fixed='right'
					label="操作">
					<template slot-scope="scope">
						<el-button
							size="mini"
							type="primary"
							 @click="check(scope.$index, scope.row)">查看
						</el-button>
					</template>
				</el-table-column>
			</el-table>
			<div class="nf-table-card__pager">
				<el-pagination
					@size-change="handleSizeChange"
					@current-change="handleCurrentChange"
					:page-sizes="[5, 10, 15, 20]"
					:page-size="limit"
					:current-page="page"
					layout="total,sizes, prev, pager, next,jumper"
					:total="taskData.totalCount">
				</el-pagination>
			</div>
		</div>

		<!-- 服务查看弹框 -->
		<el-dialog title="查看" :visible.sync="dialogFormVisible" center>
		  <div v-for="(item,index) in helpTaskData" :key="index" style="text-align: center;">
			  <span>步骤 {{index+1}}</span>
			  <p class="red">验证图</p>
			  <img :src="item.picture" alt="" width="260" height="460">
		  </div>
		  <div v-if="helpTaskData == '' " style="text-align: center;">暂无内容</div>
		  <div slot="footer" class="dialog-footer">
		    <el-button @click="dialogFormVisible = false">取 消</el-button>
		    <el-button type="primary" @click="dialogFormVisible = false">确 定</el-button>
		  </div>
		</el-dialog>
	</div>
</template>

<script>
	export default {
	    data() {
	        return {
				state:0,
				limit:5,
				page:1,
				dialogFormVisible:false,
				tableDataLoading:true,
				tableData:{},
			    taskData:[],
				helpTaskData:[]
	        }
	    },
	    methods: {
			// 返回上一级
			prev(){
				this.$router.back()
			},
			handleSizeChange(val) {
				this.limit = val;
				this.taskSelect()
			},
			handleCurrentChange(val) {
				this.page = val;
				this.taskSelect()
			},
			// 接单人查看
			check(index,rows){
				this.$http({
					url: this.$http.adornUrl('helpTask/selectSendOrderDetailsById'),
					method: 'get',
					params: this.$http.adornParams({
						'id':rows.id
					})
				}).then(({data}) => {
					if (data.code === 0) {
						let returnData = data.data;
						this.dialogFormVisible = true
						this.helpTaskData = returnData
					}
				})
				
			},
			// 获取数据列表
			dataSelect () {
				let id = this.$route.query.id
				this.$http({
					url: this.$http.adornUrl('helpTask/selectTakeOrderDetails'),
					method: 'get',
					params: this.$http.adornParams({
						'id':id
					})
				}).then(({data}) => {
					if (data.code === 0) {
						let returnData = data.data;
						this.tableData = returnData;
					}
				})
			},
			// 获取数据列表
			taskSelect () {
				this.tableDataLoading = true
				let page = this.page-1
				let id = this.$route.query.id
				this.$http({
					url: this.$http.adornUrl('helpTask/selectSendOrderByTaskList'),
					method: 'get',
					params: this.$http.adornParams({
						'page':page,
						'limit':this.limit,
						'id':id
					})
				}).then(({data}) => {
					if (data.code === 0) {
						this.tableDataLoading = false
						let returnData = data.data;
						this.taskData = returnData;
					}
				})
			},
	    },
		mounted() {
			this.dataSelect()
			this.taskSelect()
		},
	}
</script>

<style scoped>
.nf-missiondetails-page {
	overflow-x: hidden;
}

.nf-missiondetails-toolbar {
	display: flex;
	align-items: center;
	justify-content: space-between;
	flex-wrap: wrap;
	gap: 12px;
}

.nf-missiondetails-back {
	display: inline-flex;
	align-items: center;
	gap: 4px;
	font-size: 14px;
	color: #01c3c5;
	text-decoration: none;
}

.nf-missiondetails-back:hover {
	color: #019192;
}

.nf-missiondetails-back__icon {
	width: 1.2em;
	height: 1.2em;
}

.nf-missiondetails-toolbar__tip {
	font-size: 13px;
	color: #909399;
}

.nf-missiondetails-info-table-wrap {
	overflow-x: auto;
}

.nf-missiondetails-info-table {
	width: 100%;
	border-collapse: collapse;
}

.nf-missiondetails-info-table tr {
	border-bottom: 1px solid #E8EAED;
}

.nf-missiondetails-info-table th {
	background-color: #F7F8FA;
	padding: 12px 16px;
	border-right: 1px solid #E8EAED;
	border-bottom: 1px solid #E8EAED;
	color: #303133;
	font-weight: 500;
	font-size: 13px;
	line-height: 1.5;
	white-space: nowrap;
}

.nf-missiondetails-info-table td {
	padding: 12px 16px;
	border-right: 1px solid #E8EAED;
	border-bottom: 1px solid #E8EAED;
	color: #606266;
	font-size: 13px;
	line-height: 1.5;
	word-break: break-all;
}

.nf-missiondetails-info-table__label--wide {
	width: 180px;
}

.nf-missiondetails-info-table__cell--wide {
	width: 180px;
}

.border-rt {
	border-right: none !important;
}

.border-bt {
	border-bottom: none !important;
}

.nf-missiondetails-section-head {
	display: flex;
	align-items: center;
	font-size: 14px;
	font-weight: 500;
	color: #303133;
	margin-bottom: 12px;
}

.nf-missiondetails-section-head i {
	margin-right: 8px;
	color: #01c3c5;
}

.nf-table-card__pager {
	display: flex;
	justify-content: center;
	padding-top: 12px;
	margin-top: 4px;
	border-top: 1px solid #E8EAED;
}

.nf-status-brand {
	color: #01c3c5;
}
</style>
