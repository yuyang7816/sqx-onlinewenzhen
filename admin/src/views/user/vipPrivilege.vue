<template>
	<div class="nf-page nf-vip-privilege-page">
		<!-- hero：badge + 标题 + 说明 + 底细条 -->
		<div class="nf-page-hero">
			<span class="nf-page-hero__badge">用户 / 权限</span>
			<h2 class="nf-page-hero__title">会员特权</h2>
			<p class="nf-page-hero__desc">管理用户与医生会员特权条目，支持图标、名称与描述维护及添加、修改、删除</p>
		</div>

		<!-- 筛选白卡 -->
		<div class="nf-filter-card nf-vip-privilege-filter">
			<div class="nf-filter-card__head">
				<i class="el-icon-search"></i>筛选查询
			</div>
			<div class="nf-vip-privilege-filter__body">
				<div class="nf-vip-privilege-filter__hint">切换下方标签查看用户特权或医生特权列表</div>
				<div class="nf-vip-privilege-filter__actions">
					<el-button type="primary" size="small" icon="el-icon-refresh" @click="shuaxin">刷新</el-button>
					<el-button type="primary" size="small" icon="el-icon-plus" :disabled="!isAuth('bannerList:add')"
						@click="addNotice">添加</el-button>
				</div>
			</div>
		</div>

		<!-- tabs 零 margin -->
		<el-tabs v-model="activeName" @tab-click="handleClick" class="nf-vip-privilege-tabs">
			<el-tab-pane label="用户特权" name="first">
				<div class="nf-table-card">
					<el-table v-loading="tableDataLoading" :data="tableData.records" stripe>
						<el-table-column fixed prop="id" label="编号" width="80">
						</el-table-column>
						<el-table-column prop="icon" label="图片" width="100">
							<template slot-scope="scope">
								<div class="nf-vip-privilege-icon" v-if="scope.row.icon">
									<img :src="scope.row.icon" width="60" height="60" />
								</div>
								<span v-else class="nf-vip-privilege-icon__empty">暂无图片</span>
							</template>
						</el-table-column>
						<el-table-column prop="name" label="特权名称">
						</el-table-column>
						<el-table-column prop="remark" label="描述">
						</el-table-column>
						<el-table-column prop="createTime" label="创建时间" width="160">
						</el-table-column>
						<el-table-column label="操作" width="180" fixed="right">
							<template slot-scope="scope">
								<el-button size="mini" type="primary" :disabled="!isAuth('bannerList:update')"
									@click="amendBanner(scope.row)">修改
								</el-button>
								<el-button size="mini" type="danger" :disabled="!isAuth('bannerList:delete')"
									@click="deletes(scope.row)">删除
								</el-button>
							</template>
						</el-table-column>
					</el-table>
					<div class="nf-table-card__pager">
						<el-pagination @size-change="handleSizeChange" @current-change="handleCurrentChange"
							:page-sizes="[10, 20, 30, 40]" :page-size="limit" :current-page="page"
							layout="total,sizes, prev, pager, next,jumper" :total="tableData.total">
						</el-pagination>
					</div>
				</div>
			</el-tab-pane>
			<el-tab-pane label="医生特权" name="second">
				<div class="nf-table-card">
					<el-table v-loading="tableDataLoading" :data="tableData.records" stripe>
						<el-table-column fixed prop="id" label="编号" width="80">
						</el-table-column>
						<el-table-column prop="icon" label="图片" width="100">
							<template slot-scope="scope">
								<div class="nf-vip-privilege-icon" v-if="scope.row.icon">
									<img :src="scope.row.icon" width="60" height="60" />
								</div>
								<span v-else class="nf-vip-privilege-icon__empty">暂无图片</span>
							</template>
						</el-table-column>
						<el-table-column prop="name" label="特权名称">
						</el-table-column>
						<el-table-column prop="remark" label="描述">
						</el-table-column>
						<el-table-column prop="createTime" label="创建时间" width="160">
						</el-table-column>
						<el-table-column label="操作" width="180" fixed="right">
							<template slot-scope="scope">
								<el-button size="mini" type="primary" :disabled="!isAuth('bannerList:update')"
									@click="amendBanner(scope.row)">修改
								</el-button>
								<el-button size="mini" type="danger" :disabled="!isAuth('bannerList:delete')"
									@click="deletes(scope.row)">删除
								</el-button>
							</template>
						</el-table-column>
					</el-table>
					<div class="nf-table-card__pager">
						<el-pagination @size-change="handleSizeChange" @current-change="handleCurrentChange"
							:page-sizes="[10, 20, 30, 40]" :page-size="limit" :current-page="page"
							layout="total,sizes, prev, pager, next,jumper" :total="tableData.total">
						</el-pagination>
					</div>
				</div>
			</el-tab-pane>
		</el-tabs>

		<el-dialog :title="title" :visible.sync="dialogFormVisible" center>
			<div style="margin-bottom: 10px;display: flex;">
				<span style="width: 200px;display: inline-block;text-align: right;">图片：</span>
				<div
					style=" width:148px;height:148px;border: 1px dashed #c0ccda;border-radius: 6px;text-align: center;line-height: 148px;">
					<el-upload class="avatar-uploader" v-model="memberImg" :action="$http.adornUrlUp('alioss/upload')"
						:show-file-list="false" :on-success="handleAvatarSuccess">
						<img v-if="memberImg" :src="memberImg" class="avatar"
							style="border-radius: 6px;width: 148px;height: 148px;" />
						<i v-else class="el-icon-plus avatar-uploader-icon"></i>
					</el-upload>
				</div>
			</div>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">名称：</span>
				<el-input style="width:50%;" v-model="memberName" placeholder="请输入名称"></el-input>
			</div>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">描述：</span>
				<el-input style="width:50%;" v-model="remark" placeholder="请输入描述"></el-input>
			</div>
			<div slot="footer" class="dialog-footer">
				<el-button @click="dialogFormVisible = false">取 消</el-button>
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
				dialogFormVisible: false,
				tableData: [],
				memberName: '',
				memberImg: '',
				id: '',
				sort: '',
				remark: '',
				type:1,//1 用户特权 2医生特权
				title: '添加',
				activeName: 'first',

			}
		},
		methods: {
			handleClick(tab, event) {
				this.page = 1
				if (tab._props.label == '用户特权') {
					this.type = 1
					this.dataSelect()
				}
				if (tab._props.label == '医生特权') {
					this.type = 2
					this.dataSelect()
				}
				
			},
			shuaxin(){
				this.page = 1
				this.dataSelect()
			},
			// 获取数据列表
			dataSelect() {
				this.tableDataLoading = true
				this.$http({
					url: this.$http.adornUrl('admin/vipPrivilege/page'),
					method: 'post',
					data: this.$http.adornData({
						'page': this.page,
						'limit': this.limit,
						'name': '',
						'remark': '',
						'type':this.type,

					})
				}).then(({
					data
				}) => {
					if (data && data.code === 0) {
						console.log('会员列表', data)
						this.tableDataLoading = false
						let returnData = data.data;
						this.tableData = returnData;
					}

				})
			},
			//上传成功
			handleAvatarSuccess(file) {
				this.memberImg = file.data
			},
			addNotice() {
				this.memberImg = ''
				this.remark = ''
				this.id = ''
				this.memberName = ''
				this.sort = ''
				this.title = '添加'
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
				if (this.title == '添加') {
					var url = 'admin/vipPrivilege/save'
				} else {
					var url = 'admin/vipPrivilege/update'
				}
				this.$http({
					url: this.$http.adornUrl(url),
					method: 'post',
					data: this.$http.adornData({
						'icon': this.memberImg,
						'id': this.id,
						'name': this.memberName,
						'remark': this.remark,
						'type': this.type,
					})
				}).then(({
					data
				}) => {
					if (data.code == 0) {
						this.dialogFormVisible = false
						this.$message({
							message: '操作成功',
							type: 'success',
							duration: 1500,
							onClose: () => {

								this.dataSelect()
							}
						})
					} else {
						this.$message({
							message: data.msg,
							type: 'error',
							duration: 1500,
							onClose: () => {}
						})
					}

				})
			},
			// 修改
			amendBanner(rows) {
				this.dialogFormVisible = true
				this.id = rows.id
				this.memberImg = rows.icon
				this.remark = rows.remark
				this.memberName = rows.name
				this.title = '修改'
			},
			// 修改
			
			//删除一级
			deletes(row) {
				let delid = row.id
				this.$confirm(`确定删除此条信息?`, '提示', {
					confirmButtonText: '确定',
					cancelButtonText: '取消',
					type: 'warning'
				}).then(() => {
					this.$http({
						url: this.$http.adornUrl(`admin/vipPrivilege/delete?id=${delid}`),
						method: 'get',
						data: this.$http.adornData({})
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
								type: 'error',
								duration: 1500,
								onClose: () => {}
							})
						}

					})
				}).catch(() => {})
			},
		},
		mounted() {
			this.dataSelect()
		}
	}
</script>

<style scoped>
.nf-vip-privilege-page {
	overflow-x: hidden;
}

.nf-vip-privilege-filter__body {
	display: flex;
	align-items: center;
	justify-content: space-between;
	flex-wrap: wrap;
	gap: 12px;
}

.nf-vip-privilege-filter__hint {
	font-size: 13px;
	color: #909399;
}

.nf-vip-privilege-filter__actions {
	display: flex;
	align-items: center;
	gap: 8px;
	flex-shrink: 0;
	flex-wrap: wrap;
}

.nf-vip-privilege-tabs >>> .el-tabs__header {
	margin-bottom: 0;
}

.nf-table-card__pager {
	display: flex;
	justify-content: center;
	padding-top: 12px;
	margin-top: 4px;
	border-top: 1px solid #E8EAED;
}

.nf-vip-privilege-icon img {
	border-radius: 6px;
	object-fit: cover;
}

.nf-vip-privilege-icon__empty {
	font-size: 13px;
	color: #909399;
}
</style>
