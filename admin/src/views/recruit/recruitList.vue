<template>
	<div class="nf-page nf-recruit-page">
		<!-- hero：badge + 标题 + 说明 + 底细条 -->
		<div class="nf-page-hero">
			<span class="nf-page-hero__badge">招商 / 代理</span>
			<h2 class="nf-page-hero__title">职务招商</h2>
			<p class="nf-page-hero__desc">查看与管理职务招聘申请信息，支持姓名/电话筛选与用户详情跳转</p>
		</div>

		<!-- 筛选白卡 -->
		<div class="nf-filter-card nf-recruit-filter">
			<div class="nf-filter-card__head">
				<i class="el-icon-search"></i>筛选查询
			</div>
			<div class="nf-recruit-filter__body">
				<div class="nf-recruit-filter__fields">
					<div class="nf-recruit-filter__item">
						<span class="nf-recruit-filter__label">姓名：</span>
						<el-input class="nf-recruit-filter__input" @keydown.enter.native="phoneSelect" clearable
							placeholder="请输入姓名" v-model="userName">
						</el-input>
					</div>
					<div class="nf-recruit-filter__item">
						<span class="nf-recruit-filter__label">电话：</span>
						<el-input class="nf-recruit-filter__input" @keydown.enter.native="phoneSelect" clearable
							placeholder="请输入电话" v-model="phone">
						</el-input>
					</div>
				</div>
				<div class="nf-recruit-filter__actions">
					<el-button type="primary" size="small" icon="el-icon-search" @click="phoneSelect">查询</el-button>
					<el-button type="primary" size="small" icon="el-icon-refresh-left" @click="cleans">重置</el-button>
				</div>
			</div>
		</div>

		<!-- tabs 零 margin -->
		<el-tabs v-model="activeName" @tab-click="handleClick" class="nf-recruit-tabs">
			<el-tab-pane label="职务招聘" name="first">
				<!-- 表格白卡 -->
				<div class="nf-table-card">
					<el-table v-loading="tableDataLoading" :data="tableData.list" stripe>
						<el-table-column fixed prop="id" label="编号" width="80">
						</el-table-column>
						<el-table-column prop="userName" label="姓名">
							<template slot-scope="scope">
								<el-button size="mini" class="nf-link-btn" :disabled="!isAuth('userList:details')"
									type="primary" @click="updatesvideo(scope.row)">
									{{scope.row.userName}}
								</el-button>
							</template>
						</el-table-column>
						<el-table-column prop="phone" label="电话">
						</el-table-column>
						<el-table-column prop="city" label="地址" min-width="160" show-overflow-tooltip>
						</el-table-column>
						<el-table-column prop="createTime" label="创建时间" width="180">
						</el-table-column>
					</el-table>
					<div class="nf-table-card__pager">
						<el-pagination @size-change="handleSizeChange" @current-change="handleCurrentChange"
							:page-sizes="[10, 20, 30, 40]" :page-size="limit" :current-page="page"
							layout="total,sizes, prev, pager, next,jumper" :total="tableData.totalCount">
						</el-pagination>
					</div>
				</div>
			</el-tab-pane>
			<!-- <el-tab-pane label="招商加盟" name="second">
				<div class="nf-table-card">
					<el-table v-loading="tableDataLoading" :data="tableData.list" stripe>
						<el-table-column fixed prop="id" label="编号" width="80">
						</el-table-column>
						<el-table-column prop="userName" label="姓名">
							<template slot-scope="scope">
								<el-button size="mini" class="nf-link-btn" type="primary" @click="updatesvideo(scope.row)">
									{{scope.row.userName}}
								</el-button>
							</template>
						</el-table-column>
						<el-table-column prop="phone" label="电话">
						</el-table-column>
						<el-table-column prop="city" label="地址">
						</el-table-column>
						<el-table-column prop="createTime" label="创建时间">
						</el-table-column>
					</el-table>
					<div class="nf-table-card__pager">
						<el-pagination @size-change="handleSizeChange" @current-change="handleCurrentChange"
							:page-sizes="[10, 20, 30, 40]" :page-size="limit" :current-page="page"
							layout="total,sizes, prev, pager, next,jumper" :total="tableData.totalCount">
						</el-pagination>
					</div>
				</div>
			</el-tab-pane> -->
		</el-tabs>

		<el-dialog :title="title" :visible.sync="dialogFormVisible" center>
			<div style="margin-bottom: 10px;display: flex;">
				<span style="width: 200px;display: inline-block;text-align: right;">图片：</span>
				<div
					style=" width:148px;height:148px;border: 1px dashed #c0ccda;border-radius: 6px;text-align: center;line-height: 148px;">
					<el-upload class="avatar-uploader" v-model="memberImg"
						:action="$http.adornUrl('alioss/upload')" :show-file-list="false"
						:on-success="handleAvatarSuccess">
						<img v-if="memberImg" :src="memberImg" class="avatar"
							style="border-radius: 6px;width: 148px;height: 148px;" />
						<i v-else class="el-icon-plus avatar-uploader-icon"></i>
					</el-upload>
				</div>
			</div>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">车辆名称：</span>
				<el-input style="width:50%;" v-model="memberName" placeholder="请输入车辆名称"></el-input>
			</div>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">排序：</span>
				<el-input style="width:50%;" v-model="sort" placeholder="请输入排序"
					onkeyup="value=value.replace(/^(0+)|[^\d]+/g,'')"></el-input>
			</div>
			<div slot="footer" class="dialog-footer">
				<el-button @click="dialogFormVisible = false">取 消</el-button>
				<el-button type="primary" @click="addNoticeTo()">确 定</el-button>
			</div>
		</el-dialog>
		<el-dialog title="型号列表" :visible.sync="dialogFormVisible1" center>
			<div style="float: right;margin-right:2%;">
				<el-button style='margin: 10px 0;' :disabled="!isAuth('carBrandList:add')" size="mini"
					type="primary" icon="document" @click="addNotice">添加型号</el-button>
			</div>
			<el-table v-loading="tableDataLoading1" :data="tableData.list">
				<el-table-column fixed prop="memberId" label="编号" width="50">
				</el-table-column>
				<el-table-column prop="memberName" label="型号名称">
				</el-table-column>
				<el-table-column prop="sort" label="创建时间">
				</el-table-column>
				<el-table-column label="操作" width="180">
					<template slot-scope="scope">
						<el-button size="mini" type="primary" :disabled="!isAuth('carBrandList:update')"
							@click="amendBanner(scope.$index, scope.row)">修改
						</el-button>
						<el-button size="mini" type="danger" :disabled="!isAuth('carBrandList:delete')"
							@click="deletes(scope.row)">删除
						</el-button>
					</template>
				</el-table-column>
			</el-table>
		</el-dialog>
		<el-dialog :title="title" :visible.sync="dialogFormVisible2" center>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">车辆名称：</span>
				<el-input style="width:50%;" v-model="memberName" placeholder="请输入车辆名称"></el-input>
			</div>
			<div slot="footer" class="dialog-footer">
				<el-button @click="dialogFormVisible2 = false">取 消</el-button>
				<el-button type="primary" @click="addNoticeTo()">确 定</el-button>
			</div>
		</el-dialog>
	</div>
</template>

<script>
	export default {
		data() {
			return {
				page: 1,
				limit: 10,
				tableDataLoading: true,
				tableDataLoading1: true,
				dialogFormVisible: false,
				dialogFormVisible1: false,
				dialogFormVisible2: false,
				tableData: [],
				memberName: '',
				memberImg: '',
				memberId: '',
				sort: '',
				title: '添加',
				activeName: 'first',
				classify: 1,
				userName: '',
				phone: '',
			}
		},
		methods: {
			handleClick(tab, event) {
				this.page = 1
				if (tab._props.label == '职务招聘') {
					this.classify = 1
					this.dataSelect()
				}
				if (tab._props.label == '招商加盟') {
					this.classify = 2
					this.dataSelect()
				}
			},
			// 获取数据列表
			dataSelect() {
				this.tableDataLoading = true
				this.$http({
					url: this.$http.adornUrl('cityAgency/selectCityAgencyList'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'limit': this.limit,
						'userName': this.userName,
						'phone': this.phone,
						'classify': this.classify
					})
				}).then(({
					data
				}) => {
					if (data && data.code === 0) {
						console.log('列表', data)
						this.tableDataLoading = false
						let returnData = data.data;
						this.tableData = returnData;
					}

				})
			},
			phoneSelect() {
				this.page = 1
				this.dataSelect()
			},
			cleans() {
				this.page = 1
				this.userName = ''
				this.phone = ''
				this.dataSelect()
			},
			//上传成功
			handleAvatarSuccess(file) {
				this.memberImg = file.data
			},
			addNotice() {
				this.dialogFormVisible = true
			},
			handleCurrentChange(val) {
				this.page = val
				this.dataSelect()
			},
			handleSizeChange(val) {
				this.limit = val
				this.dataSelect()
			},
			// 添加banner图
			addNoticeTo() {
				if (this.memberImg == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请上传图片',
						type: 'warning'
					});
					return
				}
				if (this.memberName == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请输入名称',
						type: 'warning'
					});
					return
				}
				this.classify = 1
				if (this.title == '添加') {
					var url = 'member/insertMember'
				} else {
					var url = 'member/updateMember'
				}
				this.$http({
					url: this.$http.adornUrl(url),
					method: 'post',
					data: this.$http.adornData({
						'memberImg': this.memberImg,
						'memberId': this.memberId,
						'memberName': this.memberName,
						'sort': this.sort
					})
				}).then(({
					data
				}) => {
					if(data.code==0){
						this.dialogFormVisible = false
						this.$message({
							message: '操作成功',
							type: 'success',
							duration: 1500,
							onClose: () => {
								this.memberImg = ''
								this.memberId = ''
								this.memberName = ''
								this.sort = ''
								this.title = '添加'
								this.dataSelect()
							}
						})
					}else {
						this.$message({
							message: data.msg,
							type: 'error',
							duration: 1500,
							onClose: () => {
							}
						})
					}
					
				})
			},
			// 修改
			amendBanner(index, rows, a) {
				if (a == 1) {
					this.pl = 1
				} else {
					this.pl = 0
				}
				this.dialogFormVisible = true
				this.id = rows.id
				this.memberImg = rows.memberImg
				this.memberId = rows.memberId
				this.sort = rows.sort
				this.memberName = rows.memberName
				this.title = '修改'
			},
			// 修改
			amendNoticeTo() {
				this.$http({
					url: this.$http.adornUrl(
						`?memberId=${this.memberId}&memberImg=${this.memberImg}&sort=${this.sort}&memberName=${this.memberName}`
					),
					method: 'post',
					data: this.$http.adornData({})
				}).then(({
					data
				}) => {
					if(data.code==0){
						this.dialogFormVisible = false
						this.$message({
							message: '操作成功',
							type: 'success',
							duration: 1500,
							onClose: () => {
								this.dataSelect()
							}
						})
					}else {
						this.$message({
							message: data.msg,
							type: 'error',
							duration: 1500,
							onClose: () => {
							}
						})
					}
					
				})
			},
			//删除一级
			deletes(row) {
				let delid = row.memberId
				this.$confirm(`确定删除此条信息?`, '提示', {
					confirmButtonText: '确定',
					cancelButtonText: '取消',
					type: 'warning'
				}).then(() => {
					this.$http({
						url: this.$http.adornUrl(`member/deleteMemberById/?memberId=${delid}`),
						method: 'post',
						data: this.$http.adornData({})
					}).then(({
						data
					}) => {
						if(data.code==0){
							this.$message({
								message: '删除成功',
								type: 'success',
								duration: 1500,
								onClose: () => {
									this.dataSelect()
								}
							})
						}else {
						this.$message({
							message: data.msg,
							type: 'error',
							duration: 1500,
							onClose: () => {
							}
						})
					}
						
					})
				}).catch(() => {})
			},
			// 车辆型号列表
			models(row) {
				this.dialogFormVisible1 = true
			},
			// 详情跳转
			updatesvideo(row) {
				this.$router.push({
					path: '/userDetail',
					query: {
						userId: row.userId
					}
				})
			},
		},
		mounted() {
			this.dataSelect()
		}
	}
</script>

<style scoped>
.nf-recruit-page {
	overflow-x: hidden;
}

.nf-recruit-filter__body {
	display: flex;
	align-items: flex-end;
	justify-content: space-between;
	flex-wrap: wrap;
	gap: 12px;
}

.nf-recruit-filter__fields {
	display: flex;
	flex-wrap: wrap;
	align-items: center;
	gap: 12px 16px;
}

.nf-recruit-filter__item {
	display: flex;
	align-items: center;
}

.nf-recruit-filter__label {
	font-size: 13px;
	color: #606266;
	white-space: nowrap;
	margin-right: 8px;
}

.nf-recruit-filter__input {
	width: 200px;
}

.nf-recruit-filter__actions {
	display: flex;
	align-items: center;
	gap: 8px;
	flex-shrink: 0;
}

.nf-recruit-tabs >>> .el-tabs__header {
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
