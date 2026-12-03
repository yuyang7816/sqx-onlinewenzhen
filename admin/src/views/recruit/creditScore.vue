<template>
	<div class="nf-page nf-credit-page">
		<!-- hero：badge + 标题 + 说明 + 底细条 -->
		<div class="nf-page-hero">
			<span class="nf-page-hero__badge">师傅 / 信用</span>
			<h2 class="nf-page-hero__title">信用分明细</h2>
			<p class="nf-page-hero__desc">查看师傅信用分变动记录，支持按师傅昵称、手机号筛选查询</p>
		</div>

		<!-- 筛选白卡 -->
		<div class="nf-filter-card nf-credit-filter">
			<div class="nf-filter-card__head">
				<i class="el-icon-search"></i>筛选查询
			</div>
			<div class="nf-credit-filter__body">
				<div class="nf-credit-filter__fields">
					<div class="nf-credit-filter__item">
						<span class="nf-credit-filter__label">师傅昵称：</span>
						<el-input class="nf-credit-filter__input" @keydown.enter.native="select" clearable
							placeholder="请输入师傅昵称" v-model="userName"></el-input>
					</div>
					<div class="nf-credit-filter__item">
						<span class="nf-credit-filter__label">师傅手机号：</span>
						<el-input class="nf-credit-filter__input" @keydown.enter.native="select" clearable
							placeholder="请输入师傅手机号" v-model="phone"></el-input>
					</div>
				</div>
				<div class="nf-credit-filter__actions">
					<el-button type="primary" size="small" icon="el-icon-search" @click="select">查询</el-button>
					<el-button type="primary" size="small" icon="el-icon-refresh-left" @click="cleans">重置</el-button>
					<el-button type="primary" size="small" icon="el-icon-refresh" @click="refresh">刷新</el-button>
				</div>
			</div>
		</div>

		<!-- tabs 零 margin -->
		<el-tabs v-model="activeName" @tab-click="handleClick" class="nf-credit-tabs">
			<el-tab-pane label="信用分明细" name="first">
				<!-- 表格白卡 -->
				<div class="nf-table-card">
					<el-table v-loading="tableDataLoading" :data="tableData.records" stripe>
						<el-table-column prop="recordId" label="编号" width="80">
						</el-table-column>
						<el-table-column prop="sysUserName" label="操作用户" width="150">
							<template slot-scope="scope">
								<span class="nf-credit-text-brand">{{scope.row.sysUserName ? scope.row.sysUserName : '未绑定'}}</span>
							</template>
						</el-table-column>
						<el-table-column prop="riderUserName" label="师傅昵称" width="150">
							<template slot-scope="scope">
								<el-button size="mini" class="nf-link-btn" type="primary"
									:disabled="!isAuth('userList:details')" @click="updates(scope.row.riderUserId)">
									{{scope.row.riderUserName ? scope.row.riderUserName : '未绑定'}}
								</el-button>
							</template>
						</el-table-column>
						<el-table-column prop="riderPhone" label="师傅手机号"></el-table-column>
						<el-table-column prop="lastCreditScore" label="修改前信用分"></el-table-column>
						<el-table-column prop="nextCreditScore" label="修改后信用分"></el-table-column>
						<el-table-column prop="num" label="信用分" width="100">
							<template slot-scope="scope">
								<span class="nf-credit-score nf-credit-score--minus" v-if="scope.row.type==2">- {{ scope.row.num }}</span>
								<span class="nf-credit-score nf-credit-score--plus" v-if="scope.row.type==1">+ {{ scope.row.num }}</span>
							</template>
						</el-table-column>
						<el-table-column prop="reason" label="备注"></el-table-column>
						<el-table-column prop="createTime" label="创建时间" width="180"></el-table-column>
					</el-table>
					<div class="nf-table-card__pager">
						<el-pagination @size-change="handleSizeChange" @current-change="handleCurrentChange"
							:page-sizes="[10, 20, 30, 50, 100]" :page-size="size" :current-page="page"
							layout="total,sizes, prev, pager, next" :total="tableData.total">
						</el-pagination>
					</div>
				</div>
			</el-tab-pane>
		</el-tabs>

		<!-- 回复 -->
		<el-dialog title="回复" :visible.sync="dialogFormVisible" center>
			<el-form :model="form">
				<el-form-item label="回复内容：" :label-width="formLabelWidth">
					<el-input v-model="form.reply" type="textarea" :rows="4" style="width:65%;"
						placeholder="请输入回复内容">
					</el-input>
				</el-form-item>
			</el-form>
			<div slot="footer" class="dialog-footer">
				<el-button @click="dialogFormVisible = false">取 消</el-button>
				<el-button type="primary" @click="replyNoticeTo()">确 定</el-button>
			</div>
		</el-dialog>
	</div>
</template>

<script>
	export default {
		data() {
			return {
				size: 10,
				page: 1,
				goodsId: '',
				form: {
					commentId: '',
					reply: ''
				},
				scoreType: 0,
				scoreTypes: [{
						value: 0,
						label: '全部'
					},
					{
						value: 1,
						label: '好评'
					},
					{
						value: 2,
						label: '中评'
					},
					{
						value: 3,
						label: '差评'
					}
				],
				formLabelWidth: '200px',
				tableDataLoading: false,
				dialogFormVisible: false,
				tableData: [],
				content: '',
				title: '',
				userName: '',
				phone: '',
				activeName: 'first',

			}
		},
		methods: {
			// 返回上一级
			prev() {
				this.$router.back()
			},
			handleSizeChange(val) {
				this.size = val;
				this.dataSelect()
			},
			handleCurrentChange(val) {
				this.page = val;
				this.dataSelect()
			},
			
			// tabs切换
			handleClick(tab, event) {
				this.phone = ''
				this.page = 1
				this.userName = ''
				if (tab._props.label == '评价列表') {
					this.dataSelect()
				}
				
			},
			// 刷新
			refresh() {
				this.dataSelect()
			},
			//搜索
			select() {
				this.page = 1
				this.dataSelect()
			},
			// 重置
			cleans() {
				this.title = ''
				this.userName = ''
				this.phone = ''
				this.content = ''
				this.page = 1
				this.dataSelect()
			},
			
			// 回复
			replyClick(row) {
				this.dialogFormVisible = true
				this.form.commentId = row.commentId
				this.form.reply = row.reply
			},
			replyNoticeTo() {
				this.$http({
					url: this.$http.adornUrl('/selfGoodsComment/reply'),
					method: 'get',
					params: this.$http.adornParams({
						'commentId': this.form.commentId,
						'reply': this.form.reply,
					})
				}).then(({
					data
				}) => {
					this.$message({
						message: '回复成功',
						type: 'success',
						duration: 1500,
						onClose: () => {
							this.dataSelect()
						}
					})
					this.dialogFormVisible = false
				})
			},
			// 删除评价
			deletes(row) {
				this.$confirm(`确定删除此条信息?`, '提示', {
					confirmButtonText: '确定',
					cancelButtonText: '取消',
					type: 'warning'
				}).then(() => {
					this.$http({
						url: this.$http.adornUrl(`takingComment/deleteOrderTakingComment/${row.id}`),
						method: 'post',
						params: this.$http.adornParams({})
					}).then(({
						data
					}) => {
						if (data.code == 0) {
							this.$message({
								message: '删除成功',
								type: 'success',
								duration: 1500,
								onClose: () => {
									this.dataSelect()
								}
							})
						} else {
							this.$message({
								message: data.msg,
								type: 'warning',
								duration: 1500,
								onClose: () => {}
							})
						}
					})
				}).catch(() => {})
			},
			// 获取评价列表数据
			dataSelect() {
				this.tableDataLoading = true
				this.$http({
					url: this.$http.adornUrl('admin/creditRecord/getCreditRecordList'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'limit': this.size,
						'riderUserName': this.userName,
						// 'content': this.content,
						'riderPhone': this.phone
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					let returnData = data.data;
					this.tableData = returnData
				})
			},
			
			// 详情跳转
			updates(userId) {
				this.$router.push({
					path: '/userDetail',
					query: {
						userId: userId
					}
				})
			},
			// 商品跳转
			toGoods(title) {
				this.$router.push({
					path: '/shopAdmin1',
					query: {
						title: title
					}
				})
			},
			
		},
		activated() {
			this.dataSelect()
		}
	};
</script>

<style scoped>
.nf-credit-page {
	overflow-x: hidden;
}

.nf-credit-filter__body {
	display: flex;
	align-items: flex-end;
	justify-content: space-between;
	flex-wrap: wrap;
	gap: 12px;
}

.nf-credit-filter__fields {
	display: flex;
	flex-wrap: wrap;
	align-items: center;
	gap: 12px 16px;
}

.nf-credit-filter__item {
	display: flex;
	align-items: center;
}

.nf-credit-filter__label {
	font-size: 13px;
	color: #606266;
	white-space: nowrap;
	margin-right: 8px;
}

.nf-credit-filter__input {
	width: 200px;
}

.nf-credit-filter__actions {
	display: flex;
	align-items: center;
	gap: 8px;
	flex-shrink: 0;
}

.nf-credit-tabs >>> .el-tabs__header {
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

.nf-credit-text-brand {
	color: #01c3c5;
}

.nf-credit-score--minus {
	color: #f56c6c;
}

.nf-credit-score--plus {
	color: #006600;
}
</style>
