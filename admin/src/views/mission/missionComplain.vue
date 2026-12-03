<template>
	<div class="nf-page nf-mission-complain-page">
		<!-- hero：badge + 标题 + 说明 + 底细条 -->
		<div class="nf-page-hero">
			<span class="nf-page-hero__badge">服务 / 投诉</span>
			<h2 class="nf-page-hero__title">服务投诉</h2>
			<p class="nf-page-hero__desc">查看与管理用户服务投诉，支持按投诉内容筛选、查看截图及详情处理</p>
		</div>

		<!-- 筛选白卡 -->
		<div class="nf-filter-card nf-mission-complain-filter">
			<div class="nf-filter-card__head">
				<i class="el-icon-search"></i>筛选查询
			</div>
			<div class="nf-mission-complain-filter__body">
				<div class="nf-mission-complain-filter__fields">
					<div class="nf-mission-complain-filter__item">
						<span class="nf-mission-complain-filter__label">投诉内容：</span>
						<el-input class="nf-mission-complain-filter__input nf-mission-complain-filter__input--wide"
							@keydown.enter.native="select" clearable placeholder="请输入投诉内容" v-model="content">
						</el-input>
					</div>
				</div>
				<div class="nf-mission-complain-filter__actions">
					<el-button type="primary" size="small" icon="el-icon-search" @click="select">查询</el-button>
					<el-button type="primary" size="small" icon="el-icon-refresh-left" @click="cleans">重置</el-button>
				</div>
			</div>
		</div>

		<!-- 表格白卡 -->
		<div class="nf-table-card">
			<el-table v-loading="tableDataLoading" :data="tableData.list" stripe>
				<el-table-column fixed prop="id" label="id" width="80">
				</el-table-column>
				<el-table-column prop="nickName" label="用户昵称" width="150">
					<template slot-scope="scope">
						<el-button size="mini" class="nf-link-btn" type="primary" @click="updates(scope.row)">
							{{ scope.row.nickName ? scope.row.nickName : '未绑定' }}
						</el-button>
					</template>
				</el-table-column>
				<el-table-column prop="title" label="标题">
				</el-table-column>
				<el-table-column prop="picture" label="截图">
					<template slot-scope="scope">
						<div v-if="scope.row.picture == null || scope.row.picture == ''">
							暂无图片
						</div>
						<div v-else-if="scope.row.picture.includes(',')" class="nf-mission-complain-pics">
							<div v-for="item in scope.row.picture.split(',')" :key="item" class="nf-mission-complain-pics__item">
								<el-popover placement="top-start" title="" trigger="hover">
									<img class="nf-mission-complain-pics__thumb" :src="item" alt="" slot="reference">
									<img class="nf-mission-complain-pics__preview" :src="item" alt="">
								</el-popover>
							</div>
						</div>
						<div v-else>
							<el-popover placement="top-start" title="" trigger="hover">
								<img class="nf-mission-complain-pics__thumb" :src="scope.row.picture" alt="" slot="reference">
								<img class="nf-mission-complain-pics__preview" :src="scope.row.picture" alt="">
							</el-popover>
						</div>
					</template>
				</el-table-column>
				<el-table-column prop="content" label="投诉内容">
				</el-table-column>
				<el-table-column prop="createTime" label="创建时间" width="160">
				</el-table-column>
				<el-table-column fixed="right" prop="state" label="状态" width="100">
					<template slot-scope="scope">
						<span class="nf-status-brand" v-if="scope.row.state === 1">待审核</span>
						<span v-if="scope.row.state === 2">已审核</span>
					</template>
				</el-table-column>
				<el-table-column fixed="right" label="操作" width="150">
					<template slot-scope="scope">
						<el-button size="mini" type="primary" @click="complainDetails(scope.row)">详情/处理
						</el-button>
					</template>
				</el-table-column>
			</el-table>
			<div class="nf-table-card__pager">
				<el-pagination @size-change="handleSizeChange" @current-change="handleCurrentChange"
					:page-sizes="[10, 20, 30, 40]" :page-size="limit" :current-page="page"
					layout="total,sizes, prev, pager, next,jumper" :total="tableData.totalCount">
				</el-pagination>
			</div>
		</div>

		<!-- 服务投诉 -->
		<el-dialog title="服务投诉详情" :visible.sync="dialogFormVisible" center>
			<el-form :model="form">
				<el-form-item label="投诉内容：" :label-width="formLabelWidth">
					<span>{{ form.content }}</span>
				</el-form-item>
				<el-form-item label="投诉截图：" :label-width="formLabelWidth">
					<div class="nf-mission-complain-dialog-pics">
						<div v-for="(item, index) of imgs" :key="index" class="nf-mission-complain-dialog-pics__item">
							<img :src="item" class="avatar nf-mission-complain-dialog-pics__img" />
						</div>
					</div>
				</el-form-item>
			</el-form>
			<div slot="footer" class="dialog-footer" v-if="form.state == 1">
				<el-button @click="dialogFormVisible = false">取 消</el-button>
				<el-button type="primary" @click="amendNoticeTo()">处 理</el-button>
			</div>
		</el-dialog>
		<!-- 处理服务 -->
		<el-dialog title="处理服务" :visible.sync="dialogFormVisible1" center>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">服务状态：</span>
				<el-radio-group v-model="state">
					<el-radio :label="2">下架</el-radio>
					<el-radio :label="3">不下架</el-radio>
				</el-radio-group>
			</div>
			<div slot="footer" class="dialog-footer">
				<el-button @click="dialogFormVisible1 = false">取 消</el-button>
				<el-button type="primary" @click="complainTo()">确 定</el-button>
			</div>
		</el-dialog>
	</div>
</template>
<script>
	export default {
		data() {
			return {
				limit: 10,
				page: 1,
				userId: '',
				content: '',
				form: {
					id: '',
					content: '',
					picture: '',
					state: ''
				},
				state: '',
				imgs: [],
				formLabelWidth: '200px',
				activeName: 'first',
				tableDataLoading: false,
				dialogFormVisible: false,
				dialogFormVisible1: false,
				tableData: [],
			}
		},
		methods: {
			handleSizeChange(val) {
				this.limit = val;
				this.dataSelect()
			},
			handleCurrentChange(val) {
				this.page = val;
				this.dataSelect()
			},
			// 用户详情跳转
			updates(row) {
				this.$router.push({
					path: '/userDetail',
					query: {
						userId: row.userId
					}
				})
			},
			//删除服务投诉
			deleteStair(row) {
				let delid = row.id
				this.$confirm(`确定删除此条信息?`, '提示', {
					confirmButtonText: '确定',
					cancelButtonText: '取消',
					type: 'warning'
				}).then(() => {
					this.$http({
						url: this.$http.adornUrl(`helpClassify/deleteClassifyById/?id=${delid}`),
						method: 'post',
						data: this.$http.adornData({})
					}).then(({
						data
					}) => {
						this.$message({
							message: '删除成功',
							type: 'success',
							duration: 1500,
							onClose: () => {
								this.name = '';
								this.classifySelect()
							}
						})
					})
				}).catch(() => {})
			},
			// 查询
			select() {
				this.dataSelect()
			},
			// 重置
			cleans() {
				this.content = ''
				this.dataSelect()
			},
			complainDetails(row) {
				this.form.id = row.id
				this.form.content = row.content
				this.form.picture = row.picture
				this.form.state = row.state
				let imgs = this.form.picture.split(',')
				this.imgs = imgs;
				this.dialogFormVisible = true
			},
			// 处理
			amendNoticeTo() {
				this.dialogFormVisible1 = true
			},
			// 处理投诉
			complainTo() {
				if (this.state == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请选择服务状态',
						type: 'warning'
					});
					return
				}
				this.$http({
					url: this.$http.adornUrl(`/helpComplaint/solveHelpComplaint/${this.form.id}/${this.state}`),
					method: 'post',
					data: this.$http.adornData({})
				}).then(({
					data
				}) => {
					if (data.code == 0) {
						this.$message({
							message: '操作成功',
							type: 'success',
							duration: 1500,
							onClose: () => {
								this.dialogFormVisible = false
								this.dialogFormVisible1 = false
								this.dataSelect()
							}
						})
					}
				})
			},
			// 获取服务投诉列表
			dataSelect() {
				this.tableDataLoading = true
				this.$http({
					url: this.$http.adornUrl('helpComplaint/selectHelpComplaintList'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'limit': this.limit,
						'userId': this.userId,
						'content': this.content
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					let returnData = data.data;
					this.tableData = returnData
				})
			}
		},
		mounted() {
			this.dataSelect()
		}
	};
</script>

<style scoped>
.nf-mission-complain-page {
	overflow-x: hidden;
}

.nf-mission-complain-filter__body {
	display: flex;
	align-items: flex-end;
	justify-content: space-between;
	flex-wrap: wrap;
	gap: 12px;
}

.nf-mission-complain-filter__fields {
	display: flex;
	flex-wrap: wrap;
	align-items: center;
	gap: 12px 16px;
}

.nf-mission-complain-filter__item {
	display: flex;
	align-items: center;
}

.nf-mission-complain-filter__label {
	font-size: 13px;
	color: #606266;
	white-space: nowrap;
	margin-right: 8px;
}

.nf-mission-complain-filter__input {
	width: 150px;
}

.nf-mission-complain-filter__input--wide {
	width: 200px;
}

.nf-mission-complain-filter__actions {
	display: flex;
	align-items: center;
	gap: 8px;
	flex-shrink: 0;
	flex-wrap: wrap;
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

.nf-status-brand {
	color: #01c3c5;
}

.nf-mission-complain-pics {
	display: flex;
	flex-wrap: wrap;
}

.nf-mission-complain-pics__item {
	margin: 2px;
}

.nf-mission-complain-pics__thumb {
	width: 50px;
	height: 50px;
}

.nf-mission-complain-pics__preview {
	width: 200px;
	height: 200px;
}

.nf-mission-complain-dialog-pics {
	display: flex;
	flex-wrap: wrap;
}

.nf-mission-complain-dialog-pics__item {
	margin-left: 10px;
	margin-top: 10px;
}

.nf-mission-complain-dialog-pics__img {
	width: 148px;
	height: 148px;
}
</style>
