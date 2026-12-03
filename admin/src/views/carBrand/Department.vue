<template>
	<div class="nf-page nf-department-page">
		<!-- hero：badge + 标题 + 说明 + 底细条 -->
		<div class="nf-page-hero">
			<span class="nf-page-hero__badge">医院 / 科室</span>
			<h2 class="nf-page-hero__title">科室列表</h2>
			<p class="nf-page-hero__desc">管理医院科室分类与层级配置，支持添加、修改、删除及树形展示</p>
		</div>

		<!-- 筛选白卡（快捷操作） -->
		<div class="nf-filter-card nf-department-filter">
			<div class="nf-filter-card__head">
				<i class="el-icon-s-operation"></i>快捷操作
			</div>
			<div class="nf-department-filter__body">
				<div class="nf-department-filter__actions">
					<el-button type="primary" size="small" icon="el-icon-refresh" @click="shuaxin">刷新</el-button>
					<el-button type="primary" size="small" icon="el-icon-plus" :disabled="!isAuth('Department:add')"
						@click="addNotice">添加</el-button>
				</div>
			</div>
		</div>

		<!-- tabs 零 margin -->
		<el-tabs v-model="activeName" @tab-click="handleClick" class="nf-department-tabs">
			<el-tab-pane label="科室配置" name="first">
				<!-- 表格白卡 -->
				<div class="nf-table-card">
					<el-table v-loading="tableDataLoading" :data="tableData" row-key="departmentId"
						default-expand-all :tree-props="{children: 'departmentsList', hasChildren: 'hasChildren'}">
						<el-table-column fixed prop="departmentId" label="编号" width="100">
						</el-table-column>
						<el-table-column prop="img" label="图片">
							<template slot-scope="scope">
								　　<img v-if="scope.row.img" :src="scope.row.img" width="60" height="60" />
							</template>
						</el-table-column>
						<el-table-column prop="familiar" label="是否常见">
							<template slot-scope="scope">
								<div v-if="scope.row.familiar==1">是</div>
								<div v-else>否</div>
							</template>
						</el-table-column>
						<el-table-column prop="departmentName" label="科室名称">
						</el-table-column>
						<el-table-column prop="remark" label="描述">
						</el-table-column>
						<el-table-column prop="sort" label="排序">
						</el-table-column>
						<el-table-column prop="createTime" label="创建时间" width="160">
						</el-table-column>
						<el-table-column label="操作" width="180">
							<template slot-scope="scope">
								<el-button size="mini" type="primary" :disabled="!isAuth('Department:update')"
									@click="amendBanner(scope.row)">修改
								</el-button>
								<el-button size="mini" type="danger" :disabled="!isAuth('Department:delete')"
									@click="deletes(scope.row)">删除
								</el-button>
							</template>
						</el-table-column>
					</el-table>
				</div>
			</el-tab-pane>
		</el-tabs>

		<el-dialog :title="title" :visible.sync="dialogFormVisible" center>
			<div style = "margin-bottom: 10px;" v-if="title=='添加'">
				<span style = "width: 200px;display: inline-block;text-align: right;">选择分类：</span>
				<el-select v-model = "parentIdnum" placeholder = "请选择分类" style = "width:50%;">
				  <el-option v-for = "item in classnum" :key = "item.value" :label = "item.label" :value = "item.value">
				  </el-option>
				</el-select>
			</div>
			<div style="margin-bottom: 10px;" v-if = "title=='添加'&&parentIdnum==1">
				<span style="width: 200px;display: inline-block;text-align: right;">上级科室：</span>
				<el-select v-model = "parentIds" placeholder = "请选择上级科室" style = "width:50%;" @change = "handleChange()">
				  <el-option v-for = "item in tableDataKList" :key = "item.departmentId" :label = "item.departmentName" :value = "item.departmentId">
				  </el-option>
				</el-select>
			</div>
			<div style="margin-bottom: 10px;display: flex;">
				<span style="width: 200px;display: inline-block;text-align: right;">图片：</span>
				<div
					style=" width:148px;height:148px;border: 1px dashed #c0ccda;border-radius: 6px;text-align: center;line-height: 148px;">
					<el-upload class="avatar-uploader" v-model="memberImg"
						:action="$http.adornUrlUp('alioss/upload')" :show-file-list="false"
						:on-success="handleAvatarSuccess">
						<img v-if="memberImg" :src="memberImg" class="avatar"
							style="border-radius: 6px;width: 148px;height: 148px;" />
						<i v-else class="el-icon-plus avatar-uploader-icon"></i>
					</el-upload>
				</div>
			</div>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">科室名称：</span>
				<el-input style="width:50%;" v-model="memberName" placeholder="请输入科室名称"></el-input>
			</div>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">描述：</span>
				<el-input style="width:50%;" v-model="remark" placeholder="请输入描述"></el-input>
			</div>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">是否常见：</span>
				<el-radio-group v-model="type">
					<el-radio :label="1">是</el-radio>
					<el-radio :label="2">否</el-radio>
				</el-radio-group>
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
				type: '', //是否常见 1 常见 2非常见
				title: '添加',
				activeName: 'first',
				dialogFormVisibleEr:false,
				dialogFormVisible2: false,
				dialogFormVisible3: false,
				
				departmentNameT: '',
				parentId:0,
				parentIds:'',
				tableDataK2:{},
				parentIdnum: '',
				classnum: [
				   {
				     value: 0,
				     label: '一级分类'
				   },
				   {
				     value: 1,
				     label: '二级分类'
				   }
				 ],
				 pageK1:1,
				 limitK1:10,
				 pageK2:1,
				 limitK2:10,
				 departmentId:0,
				 parentIdT:0,
				 token:'',
				 urlDr:'',
				 openValue2: 1,
				 closeValue2: 0,
				 tableDataKList:[],
				 tableDataLoadingK2:false,
				 titles:'',
				 departmentName:'',
				 isEnable:1,
				 isScreen:1,

			}
		},
		methods: {
			handleClick(tab, event) {
				this.page = 1
				if (tab._props.label == '科室配置') {
					this.type = ''
					this.dataSelect()
				}
				if (tab._props.label == '医生特权') {
					this.type = 2
					this.dataSelect()
				}

			},
			shuaxin() {
				this.page = 1
				this.dataSelect()
			},
			// 获取数据列表
			dataSelect() {
				this.tableDataLoading = true
				this.$http({
					url: this.$http.adornUrl('admin/department/getDepartmentList'),
					method: 'get',
					data: this.$http.adornData({
						'page': this.page,
						'limit': this.limit,
						'departmentName': '',
						'isScreen': '',
						'isEnable': this.type,

					})
				}).then(({
					data
				}) => {
					if (data && data.code === 0) {
						console.log('会员列表', data)
						this.tableDataLoading = false
						if(data.data.length>0){
							for(var i in data.data){
								data.data[i].children = data.data[i].departmentsList
							}
						}
						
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
				this.parentId = 0
				this.parentIds = ''
				this.parentIdnum = ''
				this.memberImg = ''
				this.remark = ''
				this.id = ''
				this.type = 1
				this.memberName = ''
				this.sort = ''
				this.title = '添加'
				this.dialogFormVisible = true
				this.dataSelectKsL()
			},
			handleCurrentChange(val) {
				this.page = val
				this.dataSelect()
			},
			handleSizeChange(val) {
				this.limit = val
				this.dataSelect()
			},
			handleSizeChangeK2(val) {
				this.limitK2 = val
				this.dataSelectKsEr()
			},
			handleCurrentChangeK2(val) {
				this.pageK2 = val
				this.dataSelectKsEr()
			},
			// 添加banner图
			addNoticeTo() {
				// if (this.memberImg == '') {
				// 	this.$notify({
				// 		title: '提示',
				// 		duration: 1800,
				// 		message: '请上传图片',
				// 		type: 'warning'
				// 	});
				// 	return
				// }
				if (this.memberName == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请输入科室名称',
						type: 'warning'
					});
					return
				}
				if (this.title == '添加') {
					var url = 'admin/department/addDepartment'
				} else {
					var url = 'admin/department/updateDepartment'
				}
				this.$http({
					url: this.$http.adornUrl(url),
					method: 'post',
					params: this.$http.adornParams({
					// data: this.$http.adornData({
						'img': this.memberImg,
						'departmentId': this.id,
						'departmentName': this.memberName,
						'remark': this.remark,
						'familiar': this.type,
						'sort': this.sort,
						'parentId':this.parentId,
						'isEnable':this.isEnable,
						// 'isScreen':this.isScreen,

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
				this.id = rows.departmentId
				this.memberImg = rows.img
				this.remark = rows.remark
				this.memberName = rows.departmentName
				this.type = rows.familiar
				this.sort = rows.sort
				this.parentId = rows.parentId
				this.title = '修改'
			},
			//删除一级
			deletes(row) {
				let delid = row.departmentId
				this.$confirm(`确定删除此条信息?`, '提示', {
					confirmButtonText: '确定',
					cancelButtonText: '取消',
					type: 'warning'
				}).then(() => {
					this.$http({
						url: this.$http.adornUrl(`admin/department/deleteDepartment?departmentId=${delid}`),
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
			// 二级科室列表弹框
			classifyQxEr(row) {
				this.pageK2 = 1
				this.departmentNameT = ''
				this.parentIdT = row.departmentId
				this.dataSelectKsEr()
				// this.tableDataK2 = row.departmentsList
				this.dialogFormVisibleEr = true
			
			},
			handleChange () {
			    this.parentId = this.parentIds
			},
			// 二级科室列表
			dataSelectKsEr() {
				this.tableDataLoadingK2 = true
				this.$http({
					url: this.$http.adornUrl('admin/department/getDepartmentPageList'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.pageK2,
						'limit': this.limitK2,
						'departmentName': this.departmentNameT,
						'hospitalId': this.hospitalId,
						// 'departmentId':this.departmentId,
						'parentId':this.parentIdT
					})
				}).then(({
					data
				}) => {
					this.tableDataLoadingK2 = false
					let returnData = data.data
					if(data.data){
						this.tableDataK2 = returnData
					}else{
						this.tableDataK2.records = []
					}
						
					
				})
			},
			
			
			// 科室列表
			dataSelectKsL() {
				this.$http({
					url: this.$http.adornUrl('admin/department/getDepartmentList'),
					method: 'get',
					params: this.$http.adornParams({
						'departmentName': '',
						'parentId':0,
						'isScreen': '',
					})
				}).then(({
					data
				}) => {
					let returnData = data.data
					if(data.code==0){
						this.tableDataKList = returnData
					}else{
						this.tableDataKList = []
					}
						
					
					
				})
			},
			// 导出
			exportBtn() {
				// if (this.endTime == '') {
				// 	this.endTime = this.info.stockDate
				// }
				// if (this.startTime == '') {
				// 	this.startTime = this.info2.stockDate2
				// }
				// var endTime = this.endTime
				// if (this.endTime != '') {
				// 	endTime = this.endTime + " 23:59:59"
				// }
				this.$http({
					url: this.$http.adornUrl('admin/department/departmentExcelOut'),
					method: 'get',
					responseType: 'blob',
					params: this.$http.adornParams({
						// 'page': page,
						// 'size': this.size,
						'departmentName': this.departmentNameT,
						'hospitalId': this.hospitalId,
						'parentId':this.parentId
					})
				}).then(({
					data
				}) => {
					let blob = new Blob([data], {
						type: 'application/vnd.ms-excel,application/vnd.openxmlformats-officedocument.spreadsheetml.sheet'
					})
					if (window.navigator.msSaveOrOpenBlob) {
						navigator.msSaveBlob(blob)
					} else {
						let url = window.URL.createObjectURL(blob)
						let elink = document.createElement('a')
						elink.download = '科室列表.xlsx'
						elink.style.display = 'none'
						elink.href = url
						document.body.appendChild(elink)
						elink.click()
						document.body.removeChild(elink)
					}
				})
			},
			// 导入文件
			handleUploadSuccessExcel(file, fileList) {
				console.log('导入----',file,fileList)
				if(file.code==0){
					this.$message({
						message: file.msg,
						type: 'success',
						duration: 1500,
						onClose: () => {
							this.pageK1 = 1
							this.dataSelectKs()
						}
					})
				}else{
					this.$message({
						message: file.msg,
						type: 'warning',
						duration: 1500,
						onClose: () => {}
					})
				}
				// this.hospitalImg.push(file.data)
			},
		},
		mounted() {
			this.dataSelect()
		}
	}
</script>

<style scoped>
.nf-department-page {
	overflow-x: hidden;
}

.nf-department-filter__body {
	display: flex;
	align-items: center;
	justify-content: flex-end;
	flex-wrap: wrap;
	gap: 12px;
}

.nf-department-filter__actions {
	display: flex;
	align-items: center;
	gap: 8px;
	flex-shrink: 0;
	flex-wrap: wrap;
}

.nf-department-tabs >>> .el-tabs__header {
	margin-bottom: 0;
}
</style>
