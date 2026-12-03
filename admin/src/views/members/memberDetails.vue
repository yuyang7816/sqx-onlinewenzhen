<template>
	<div class="nf-page nf-memberdetails-page">
		<!-- hero：badge + 标题 + 说明 + 底细条 -->
		<div class="nf-page-hero">
			<span class="nf-page-hero__badge">会员 / 配置</span>
			<h2 class="nf-page-hero__title">会员配置</h2>
			<p class="nf-page-hero__desc">管理会员套餐名称、价格、月数及排序，支持启用/停用、添加、编辑与删除会员配置</p>
		</div>

		<!-- 操作白卡 -->
		<div class="nf-filter-card nf-memberdetails-filter">
			<div class="nf-filter-card__head">
				<i class="el-icon-s-custom"></i>列表操作
			</div>
			<div class="nf-memberdetails-filter__body">
				<span class="nf-memberdetails-filter__tip">共 {{ configData.total || 0 }} 条会员配置</span>
				<div class="nf-memberdetails-filter__actions">
					<el-button type="primary" size="small" icon="el-icon-refresh" @click="shuaxin">刷新</el-button>
					<el-button size="small" type="primary" icon="el-icon-plus"
						:disabled="!isAuth('memberDetails:add')" @click="addNotice">添加会员</el-button>
				</div>
			</div>
		</div>

		<!-- 表格白卡 -->
		<div class="nf-table-card">
			<el-table v-loading="tableDataLoading" :data="configData.records" stripe>
				<el-table-column prop="id" label="编号" width="80">
				</el-table-column>
				<el-table-column prop="vipName" label="会员名称">
				</el-table-column>
				<el-table-column prop="money" label="会员价格">
				</el-table-column>
				<el-table-column prop="vipMonthCount" label="月数" width="150">
				</el-table-column>
				<el-table-column prop="sort" label="排序" width="150">
				</el-table-column>
				<el-table-column prop="isEnable" label="是否启用">
					<template slot-scope="scope">
						<el-switch v-model="scope.row.isEnable" @change="change(scope.row)"
							:disabled="!isAuth('bannerList:update')" :active-value="openValue" :inactive-value="closeValue"
							active-color="#01c3c5" inactive-color="#ff4949">
						</el-switch>
					</template>
				</el-table-column>
				<el-table-column label="操作" fixed='right' width="200">
					<template slot-scope="scope">
						<el-button size="mini" type="primary" :disabled="!isAuth('memberDetails:update')"
							@click="amendone(scope.$index, scope.row)">编辑
						</el-button>
						<el-button size="mini" type="danger" :disabled="!isAuth('memberDetails:delete')"
							@click="deletes(scope.row)">删除
						</el-button>
					</template>
				</el-table-column>
			</el-table>
			<div class="nf-table-card__pager">
				<el-pagination @size-change="handleSizeChange" @current-change="handleCurrentChange"
					:page-sizes="[5, 10, 15, 20]" :page-size="size" :current-page="page"
					layout="total,sizes, prev, pager, next,jumper" :total="configData.total">
				</el-pagination>
			</div>
		</div>

		<el-dialog title="添加会员" :visible.sync="dialogFormVisible" center>
			<div style="margin-bottom: 20px;">
				<span style="width: 200px;display: inline-block;text-align: right;">会员名称：</span>
				<el-input style="width:50%;" v-model="vipName" placeholder="请输入会员名称"></el-input>
			</div>
			<div style="margin-bottom: 20px;">
				<span style="width: 200px;display: inline-block;text-align: right;">会员价格：</span>
				<el-input style="width:50%;" v-model="money" type="number" placeholder="请输入会员价格" min="0"
					onkeyup="value=value.replace(/^\D*(\d*(?:\.\d{0,2})?).*$/g, '$1')"></el-input>
			</div>
			<div style="margin-bottom: 20px;">
				<span style="width: 200px;display: inline-block;text-align: right;">月数：</span>
				<el-input style="width:50%;" v-model="vipMonthCount" type="number" placeholder="请输入月数" min="0"
					onkeyup="value=value.replace(/^\D*(\d*(?:\.\d{0,2})?).*$/g, '$1')"></el-input>
			</div>
			<div style="margin-bottom: 20px;">
				<span style="width: 200px;display: inline-block;text-align: right;">排序：</span>
				<el-input-number v-model="sort" style="width:50%;" :min="0" placeholder="请输入排序"></el-input-number>
			</div>
			<div slot="footer" class="dialog-footer">
				<el-button @click="dialogFormVisible = false">取 消</el-button>
				<el-button type="primary" @click="releasNoticeTo()">确 定</el-button>
			</div>
		</el-dialog>
		<!-- 修改配置弹框 -->
		<el-dialog title="编辑会员配置" :visible.sync="dialogFormVisible1" center>
			<el-form :model="form">
				<el-form-item label="会员名称：" :label-width="formLabelWidth">
					<el-input v-model="form.vipName" style="width:65%;"></el-input>
				</el-form-item>
				<el-form-item label="会员价格：" :label-width="formLabelWidth">
					<el-input v-model="form.money" type="number" style="width:65%;" min="0"
						onkeyup="value=value.replace(/^\D*(\d*(?:\.\d{0,2})?).*$/g, '$1')"></el-input>
				</el-form-item>
				<el-form-item label="月数：" :label-width="formLabelWidth">
					<el-input v-model="form.vipMonthCount" style="width:65%;" type="number" min="0"
						onkeyup="value=value.replace(/^\D*(\d*(?:\.\d{0,2})?).*$/g, '$1')"
						placeholder="请输入月数"></el-input>
				</el-form-item>
				<el-form-item label="排序：" :label-width="formLabelWidth">
					<el-input-number v-model="form.sort" style="width:65%;" :min="0"
						placeholder="请输入排序"></el-input-number>
				</el-form-item>
			</el-form>
			<div slot="footer" class="dialog-footer">
				<el-button @click="dialogFormVisible1 = false">取 消</el-button>
				<el-button type="primary" @click="amendoneNoticeTo()">确 定</el-button>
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
				totalnum: 0,
				totalnum2: 0,
				openValue: 1,
				closeValue: 0,
				ids: '',
				content: '',
				activeName: 'first',
				tableDataLoading: false,
				dialogFormVisible: false,
				dialogFormVisible1: false,
				dialogFormVisible2: false,
				dialogFormVisible3: false,
				memberGrade: '',
				vipName: '',
				money: '',
				vipMonthCount: '',
				sort: '',
				vipNameType: 0,
				formLabelWidth: '200px',
				checkBoxData: [], //多选框选择的值
				tableData: [],
				configData: {},
				form: {
					id: '',
					vipName: '',
					money: 0.00,
					vipMonthCount: '',
					sort: '',
					vipNameType: 0,
					isEnable: '',
				},
				form2: {
					picture: '',
				},
			}
		},
		methods: {
			changeInput() {
				var pattern = /^[1-9][1-9]*$/ // 正整数的正则表达式
				// 不符合正整数时
				if (!pattern.test(this.memberGrade)) {
					// input 框绑定的内容为空
					this.memberGrade = ''
				}
			},
			deletes(row) {
				this.$confirm(`确定删除此条信息?`, '提示', {
					confirmButtonText: '确定',
					cancelButtonText: '取消',
					type: 'warning'
				}).then(() => {
					this.$http({
						url: this.$http.adornUrl('admin/vipDetails/deleteVipDetails'),
						method: 'post',
						params: this.$http.adornParams({
							'id': row.id
						})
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
						}else{
							this.$message({
								message: data.msg,
								type: 'warning',
								duration: 1500,
								onClose: () => {
								}
							})
						}
						
					})
				}).catch(() => {})
			},
			handleAvatarSuccess1(file) {
				this.memberIcon = file.data;
			},
			handleAvatarSuccess2(file) {
				this.memberImg = file.data;
			},
			handleAvatarSuccess3(file) {
				this.form.memberIcon = file.data;
			},
			handleAvatarSuccess4(file) {
				this.form.memberImg = file.data;
			},
			handleSizeChange(val) {
				this.size = val
				this.dataSelect()
			},
			handleCurrentChange(val) {
				this.page = val
				this.dataSelect()
			},
			// 图片预览
			lookMember(rows) {
				this.dialogFormVisible2 = true
				this.form2.picture = rows.picture
			},
			selectTrigger() {
				this.page = 1
				this.size = 5
				this.dataSelect()
			},
			addNotice() {
				this.vipName = ''
				this.money = ''
				this.award = ''
				this.vipMonthCount = ''
				this.sort = 0
				this.dialogFormVisible = true
			},
			//添加会员配置
			releasNoticeTo() {

				if (this.vipName == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请输入会员名称',
						type: 'warning'
					});
					return
				}

				if (this.money == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请输入会员价格',
						type: 'warning'
					});
					return
				}
				if (this.vipMonthCount == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请输入月数',
						type: 'warning'
					});
					return
				}
				this.$http({
					url: this.$http.adornUrl('admin/vipDetails/saveVipDetails'),
					method: 'post',
					data: this.$http.adornData({
						'vipName': this.vipName,
						'money': this.money,
						'vipMonthCount': this.vipMonthCount,
						'sort': this.sort,
						'isEnable': 1,
						'id': '',
					}, false, 'from')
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
							type: 'warning',
							duration: 1500,
							onClose: () => {}
						})
					}

				})
			},
			// 修改配置弹框
			amendone(index, rows) {
				this.dialogFormVisible1 = true
				this.form.id = rows.id
				this.form.vipName = rows.vipName
				this.form.money = rows.money
				this.form.vipMonthCount = rows.vipMonthCount
				this.form.sort = rows.sort
				this.form.isEnable = rows.isEnable

			},
			// 修改配置
			amendoneNoticeTo() {

				if (this.form.vipName == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请输入会员名称',
						type: 'warning'
					});
					return
				}
				if (this.form.money == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请输入会员价格',
						type: 'warning'
					});
					return
				}

				if (this.form.vipMonthCount == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请输入月数',
						type: 'warning'
					});
					return
				}

				this.$http({
					url: this.$http.adornUrl('admin/vipDetails/saveVipDetails'),
					method: 'post',
					data: this.$http.adornData({
						'id': this.form.id,
						'vipName': this.form.vipName,
						'money': this.form.money,
						'vipMonthCount': this.form.vipMonthCount,
						'sort': this.form.sort,
						'isEnable': this.form.isEnable,
					}, false, 'from')
				}).then(({
					data
				}) => {
					if (data && data.code === 0) {
						this.dialogFormVisible1 = false
						this.$message({
							message: '操作成功',
							type: 'success',
							duration: 1500,
							onClose: () => {
								this.dataSelect()
							}
						})
					} else {
						this.$message.error(data.msg)
					}
				})
			},
			// 是否启用
			change(row) {
				this.$http({
					url: this.$http.adornUrl('admin/vipDetails/saveVipDetails'),
					method: 'post',
					data: this.$http.adornData({
						'vipName': row.vipName,
						'money': row.money,
						'vipMonthCount': row.vipMonthCount,
						'sort': row.sort,
						'isEnable': row.isEnable,
						'id': row.id,
					}, false, 'from')
				}).then(({
					data
				}) => {
					if (data.code == 0) {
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
							onClose: () => {
								this.dataSelect()
							}
						})
					}

				})
			},
			shuaxin() {
				this.page = 1
				this.dataSelect()
			},
			// 获取数据列表
			dataSelect() {
				this.tableDataLoading = true
				let page = this.page
				this.$http({
					url: this.$http.adornUrl('admin/vipDetails/getVipDetailsList'),
					method: 'get',
					params: this.$http.adornParams({
						'page': page,
						'limit': this.size,
						'vipName': '',
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					let returnData = data.data
					this.configData = returnData
				})
			},
		},
		mounted() {
			this.dataSelect()
		}
	}
</script>

<style scoped>
.nf-memberdetails-page {
	overflow-x: hidden;
}

.nf-memberdetails-filter__body {
	display: flex;
	align-items: center;
	justify-content: space-between;
	flex-wrap: wrap;
	gap: 12px;
}

.nf-memberdetails-filter__tip {
	font-size: 13px;
	color: #909399;
}

.nf-memberdetails-filter__actions {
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
</style>
