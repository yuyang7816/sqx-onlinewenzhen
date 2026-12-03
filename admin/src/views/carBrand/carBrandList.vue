<template>
	<div class="nf-page nf-carbrand-page">
		<!-- hero：badge + 标题 + 说明 + 底细条 -->
		<div class="nf-page-hero">
			<span class="nf-page-hero__badge">医院 / 患者</span>
			<h2 class="nf-page-hero__title">患者列表</h2>
			<p class="nf-page-hero__desc">查看与管理患者档案信息，支持按姓名、证件号码筛选与增删改</p>
		</div>

		<!-- 筛选白卡 -->
		<div class="nf-filter-card nf-carbrand-filter">
			<div class="nf-filter-card__head">
				<i class="el-icon-search"></i>筛选查询
			</div>
			<div class="nf-carbrand-filter__body">
				<div class="nf-carbrand-filter__fields">
					<div class="nf-carbrand-filter__item">
						<span class="nf-carbrand-filter__label">姓名：</span>
						<el-input class="nf-carbrand-filter__input" @keydown.enter.native="select"
							placeholder="请输入姓名" v-model="realNameT">
						</el-input>
					</div>
					<div class="nf-carbrand-filter__item">
						<span class="nf-carbrand-filter__label">证件号码：</span>
						<el-input class="nf-carbrand-filter__input" @keydown.enter.native="select"
							placeholder="请输入证件号码" v-model="phone">
						</el-input>
					</div>
				</div>
				<div class="nf-carbrand-filter__actions">
					<el-button type="primary" size="small" icon="el-icon-search" @click="select">查询</el-button>
					<el-button type="primary" size="small" icon="el-icon-refresh-left" @click="cleans">重置</el-button>
					<el-button type="primary" size="small" icon="el-icon-plus" :disabled="!isAuth('carBrandList:add')"
						@click="addPatient()">添加患者</el-button>
				</div>
			</div>
		</div>

		<!-- tabs 零 margin -->
		<el-tabs v-model="activeName" @tab-click="handleClick" class="nf-carbrand-tabs">
			<el-tab-pane label="患者列表" name="first">
				<!-- 表格白卡 -->
				<div class="nf-table-card">
				<el-table v-loading="tableDataLoading" :data="tableData.records" stripe>
					<el-table-column fixed prop="infoId" label="编号" width="80">
					</el-table-column>
					<el-table-column prop="name" label="姓名" fixed>
						<template slot-scope="scope">
							<el-button size="mini" class="nf-link-btn" type="primary"
								@click="updates(scope.row.userId)">{{ scope.row.name }}</el-button>
						</template>
					</el-table-column>
					<el-table-column prop="sex" label="性别">
						<template slot-scope="scope">
							<span>{{ scope.row.sex == 1 ? '男' : '女' }}</span>
						</template>
					</el-table-column>
					<el-table-column prop="idNumber" label="证件号码" width="170">
					</el-table-column>
					<el-table-column prop="age" label="年龄">
					</el-table-column>
					<el-table-column prop="weight" label="体重">
					</el-table-column>
					<el-table-column prop="bloodType" label="血型">
					</el-table-column>
					<el-table-column prop="allergyHistory" label="过敏史">
						<template slot-scope="scope">
							<span v-if="scope.row.allergyHistory == 1">有</span>
							<span v-else>无</span>
						</template>
					</el-table-column>
					<el-table-column prop="liverFunction" label="肝功能">
						<template slot-scope="scope">
							<span v-if="scope.row.liverFunction == 1">正常</span>
							<span v-else>异常</span>
						</template>
					</el-table-column>
					<el-table-column prop="renalFunction" label="肾功能">
						<template slot-scope="scope">
							<span v-if="scope.row.renalFunction == 1">正常</span>
							<span v-else>异常</span>
						</template>
					</el-table-column>
					<el-table-column prop="isSmoke" label="吸烟史">
						<template slot-scope="scope">
							<span v-if="scope.row.allergyHistory == 1">有</span>
							<span v-else>无</span>
						</template>
					</el-table-column>
					<el-table-column prop="isDrink" label="饮酒史">
						<template slot-scope="scope">
							<span v-if="scope.row.isDrink == 1">有</span>
							<span v-else>无</span>
						</template>
					</el-table-column>
					<el-table-column prop="isPregnant" label="孕育史">
						<template slot-scope="scope">
							<span v-if="scope.row.isPregnant == 1">怀孕中</span>
							<span v-else-if="scope.row.isPregnant == 2">哺育中</span>
							<span v-else>无</span>
						</template>
					</el-table-column>
					<el-table-column prop="createTime" label="创建时间" width="160">
					</el-table-column>
					<el-table-column label="操作" width="180" fixed="right">
						<template slot-scope="scope">
							<el-button size="mini" type="primary" :disabled="!isAuth('carBrandList:update')"
								@click="addPatient(scope.row)" style="margin: 5px;">修改
							</el-button>
							<el-button size="mini" type="danger" :disabled="!isAuth('carBrandList:delete')"
								@click="deletes(scope.row)" style="margin: 5px;">删除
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
		<!--添加患者-->
		<el-dialog :title="titles" :visible.sync="dialogVisible" width="60%" center>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">所属用户：</span>
				<el-input v-model="userName" @focus="userBtn()" style="width:45%;"
					placeholder="请输入所属用户">
				</el-input>
			</div>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">姓名：</span>
				<el-input v-model="name" style="width:45%;" placeholder="请输入姓名">
				</el-input>
			</div>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">性别：</span>
				<el-radio-group v-model="sex">
					<el-radio :label="1">男</el-radio>
					<el-radio :label="2">女</el-radio>
				</el-radio-group>
			</div>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">证件号码：</span>
				<el-input v-model="idNumber" style="width:45%;" placeholder="请输入证件号码">
				</el-input>
			</div>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">年龄：</span>
				<el-input v-model="age" style="width:45%;" placeholder="请输入年龄">
				</el-input>
			</div>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">体重：</span>
				<el-input v-model="weight" style="width:45%;" placeholder="请输入体重">
				</el-input>
			</div>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">过敏史：</span>
				<el-radio-group v-model="allergyHistory">
					<el-radio :label="1">是</el-radio>
					<el-radio :label="0">否</el-radio>
				</el-radio-group>
			</div>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">血型：</span>
				<el-radio-group v-model="bloodType">
					<el-radio label="A">A</el-radio>
					<el-radio label="B">B</el-radio>
					<el-radio label="AB">AB</el-radio>
					<el-radio label="O">O</el-radio>
				</el-radio-group>
			</div>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">肝功能：</span>
				<el-radio-group v-model="liverFunction">
					<el-radio :label="1">正常</el-radio>
					<el-radio :label="0">异常</el-radio>
				</el-radio-group>
			</div>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">肾功能：</span>
				<el-radio-group v-model="renalFunction">
					<el-radio :label="1">正常</el-radio>
					<el-radio :label="0">异常</el-radio>
				</el-radio-group>
			</div>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">吸烟史：</span>
				<el-radio-group v-model="isSmoke">
					<el-radio :label="1">有</el-radio>
					<el-radio :label="0">无</el-radio>
				</el-radio-group>
			</div>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">饮酒史：</span>
				<el-radio-group v-model="isDrink">
					<el-radio :label="1">有</el-radio>
					<el-radio :label="0">无</el-radio>
				</el-radio-group>
			</div>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">孕育史：</span>
				<el-radio-group v-model="isPregnant">
					
					<el-radio :label="0">无</el-radio>
					<el-radio :label="1">怀孕中</el-radio>
					<el-radio :label="2">哺育中</el-radio>
				</el-radio-group>
			</div>
			<span slot="footer" class="dialog-footer" style="margin-top: 30px;text-align: center;">
				<el-button @click="dialogVisible = false">取 消</el-button>
				<el-button type="primary" @click="addNoticeTo()">确 定</el-button>
			</span>
		</el-dialog>
		<!--选择用户-->
		<el-dialog title="选择用户" :visible.sync="dialogVisibles" width="70%" center>
			<div style="margin:2% 0;display: inline-block;">
				<span>手机号:</span>
				<el-input style="width: 150px;" @keydown.enter.native="selectUser" clearable placeholder="请输入手机号"
					v-model="phoneUser"></el-input>
			</div>&emsp;&emsp;
			<div style="margin:2% 0;display: inline-block;">
				<span>昵称:</span>
				<el-input style="width: 150px;" @keydown.enter.native="selectUser" clearable placeholder="请输入昵称"
					v-model="userNameUser"></el-input>
			</div>&emsp;&emsp;
			<div style="display: inline-block;">
				<el-button style="margin-left:15px;" size="mini" type="primary" icon="document" @click="selectUser">查询
				</el-button>
				<el-button style="margin-left:15px;" size="mini" type="primary" icon="document" @click="cleansUser">重置
				</el-button>
			</div>
			<el-table v-loading="tableDataLoadings" :data="userList.list">
				<el-table-column fixed prop="userId" label="编号" width="80">
				</el-table-column>
				<el-table-column fixed prop="userName" label="昵称" width="150">
					<template slot-scope="scope">
						<span style="color: #f56c6c;">{{ scope.row.userName ? scope.row.userName : '未绑定' }}</span>
					</template>
				</el-table-column>
				<el-table-column prop="sex" label="性别">
					<template slot-scope="scope">
						<span v-if="scope.row.sex==1">男</span>
						<span v-else-if="scope.row.sex==2">女</span>
						<span v-else>未设置</span>
					</template>
				</el-table-column>
				<el-table-column label="图像">
					<template slot-scope="scope">
						<img v-if="scope.row.avatar==null" src="~@/assets/img/avatar.png" alt="" width="40" height="40">
						<img v-else :src="scope.row.avatar" alt="" width="40" height="40">
					</template>
				</el-table-column>
				<el-table-column prop="phone" label="手机号">
					<template slot-scope="scope">
						<!-- <span style="color: #01c3c5;cursor: pointer;" @click="updates(scope.row)">
							{{ scope.row.phone ? scope.row.phone : '未绑定' }}
						</span> -->
						<el-button size="mini" style="color: #008000;background: #fff;border: none;padding: 0;" type="primary"
							:disabled="!isAuth('userList:details')" @click="updates(scope.row.userId)">
							{{scope.row.phone ? scope.row.phone : '未绑定'}}
						</el-button>
					</template>
				</el-table-column>
				<el-table-column prop="invitationCode" label="邀请码"></el-table-column>
				<el-table-column label="邀请人邀请码">
					<template slot-scope="scope">
						<span style="color: #01c3c5;cursor: pointer;"
							@click="updates2(scope.row)">{{ scope.row.inviterCode ? scope.row.inviterCode : '未绑定' }}</span>
					</template>
				</el-table-column>
				<el-table-column label="操作" width="80">
					<template slot-scope="scope">
						<el-button size="mini" type="primary" :disabled="!isAuth('carBrandList:update')"
							@click="amendBanner(scope.row)" style="margin: 5px;">选择
						</el-button>
					</template>
				</el-table-column>
			</el-table>
			<div style="text-align: center;margin-top: 10px;">
				<el-pagination @size-change="handleSizeChanges" @current-change="handleCurrentChanges"
					:page-sizes="[10, 20, 30, 40]" :page-size="limit1" :current-page="page1"
					layout="total,sizes, prev, pager, next,jumper" :total="userList.totalCount">
				</el-pagination>
			</div>
		</el-dialog>
	</div>
</template>

<script>
	export default {
		data() {
			return {
				userList: {},
				gxList: [],
				page: 1,
				limit: 10,
				page1: 1,
				limit1: 10,
				tableData: {},
				memberName: '',
				memberImg: '',
				memberId: '',
				activeName: 'first',
				phone: '',
				userNameT: '',
				tableDataLoading: false,
				tableDataLoadings: false,
				dialogVisible: false,
				dialogVisibles: false,
				title: '添加患者',
				numberValidateForm: {
					realName: '',
					sex: 1,
					isUnderAge: 1,
					idNumber: '',
					relationship: '',
					
					userId: '',
					phone: '',
					emergencyPhone:'',
				},
				titles: '添加患者',
				phoneUser: '',
				userNameUser: '',
				realNameT:'',
				userName: '',
				// ----------------
				infoId: 1, //患者id（新增不传）
				userId: 116050, //用户id
				name: "测试", //姓名
				idNumber: "6105221998021456544", //证件号码
				sex: 1, //性别 1男 2女
				age: 30, //年龄
				weight: 110, //体重
				bloodType: "AB", //血型
				allergyHistory: 0, //过敏史 0无 1有
				liverFunction: 1, //肝功能 0异常 1正常
				renalFunction: 1, //肾功能 0异常 1正常
				isSmoke: 1, //吸烟史 0无 1有
				isDrink: 0, //饮酒史 0无 1有
				isPregnant: 0, //孕育史 0无 1怀孕中 2哺育中
			}
		},
		methods: {
			handleClick(tab, event) {
				if (tab._props.label == '患者列表') {
					this.dataSelect()
				}
				},
			//获取用户列表
			getUserList() {
				this.tableDataLoadings = true
				this.$http({
					url: this.$http.adornUrl('user/selectUserList'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page1,
						'limit': this.limit1,
						'isPromotion': -1,
						'phone': this.phoneUser,
						'userName': this.userNameUser,
						'isAuthentication': 2,
						'isAgent': -1
					})
				}).then(({
					data
				}) => {
					if (data && data.code === 0) {
						this.tableDataLoadings = false
						let returnData = data.data;
						this.userList = returnData;
					}

				})
			},
			selectUser() {
				this.page1 = 1
				this.getUserList()
			},
			cleansUser() {
				this.page1 = 1
				this.phoneUser = ''
				this.userNameUser = ''
				this.getUserList()
			},
			// 用户列表弹框
			userBtn() {
				this.dialogVisibles = true;
				this.getUserList()
			},

			//获取就诊关系
			getgxList() {
				let data = {
					type: '患者关系'
				}
				this.$http({
					url: this.$http.adornUrl('sys/dict/selectDictList'),
					method: 'get',
					params: this.$http.adornParams(data)
				}).then(({
					data
				}) => {
					if (data && data.code === 0) {
						this.gxList = data.data
					}

				})
			},
			// 获取数据列表
			dataSelect() {
				this.tableDataLoading = true
				this.$http({
					url: this.$http.adornUrl('admin/suffererInfo/getSuffererInfoList'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'limit': this.limit,
						'name': this.realNameT,
						'idNumber': this.phone,
						// 'userName':this.userNameT
					})
				}).then(({
					data
				}) => {
					if (data && data.code === 0) {
						this.tableDataLoading = false
						let returnData = data.data;
						this.tableData = returnData;
					}

				})
			},
			select() {
				this.page = 1
				this.dataSelect()
			},
			cleans() {
				this.page = 1
				this.userName = ''
				this.phone = ''
				this.realNameT = ''
				this.dataSelect()
			},
			handleCurrentChange(val) {
				this.page = val
				this.dataSelect()
			},
			handleSizeChange(val) {
				this.limit = val
				this.dataSelect()
			},
			handleCurrentChanges(val) {
				this.page1 = val
				this.getUserList()
			},
			handleSizeChanges(val) {
				this.limit1 = val
				this.getUserList()
			},
			// 添加、修改患者弹框
			addPatient(row) {
				if (row) {
					this.titles = '修改患者'
					this.infoId = row.infoId //患者id（新增不传）
					this.userId = row.userId //用户id
					this.name = row.name //姓名
					this.idNumber = row.idNumber //证件号码
					this.sex = row.sex //性别 1男 2女
					this.age = row.age //年龄
					this.weight = row.weight //体重
					this.bloodType = row.bloodType //血型
					if(row.allergyHistory!=null||row.allergyHistory!=''){
						this.allergyHistory = row.allergyHistory
					}else{
						this.allergyHistory = 0
					}
					if(row.liverFunction!=null||row.liverFunction!=''){
						this.liverFunction = row.liverFunction //肝功能 0异常 1正常
					}else{
						this.liverFunction = 1
					}
					if(row.renalFunction!=null||row.renalFunction!=''){
						this.renalFunction = row.renalFunction //肾功能 0异常 1正常
					}else{
						this.renalFunction = 1
					}
					if(row.isSmoke!=null||row.isSmoke!=''){
						this.isSmoke = row.isSmoke //吸烟史 0无 1有
					}else{
						this.isSmoke = 0
					}
					if(row.isDrink!=null||row.isDrink!=''){
						this.isDrink = row.isDrink //饮酒史 0无 1有
					}else{
						this.isDrink = 0
					}
					if(row.isPregnant!=null||row.isPregnant!=''){
						this.isPregnant = row.isPregnant //孕育史 0无 1怀孕中 2哺育中
					}else{
						this.isPregnant = 0
					}
					
					this.numberValidateForm.userName = row.userName
				} else {
					this.titles = '添加患者'
					this.infoId = ''
					this.userId = ''
					this.name = ''
					this.idNumber = ''
					this.sex = 1
					this.age = ''
					this.weight = ''
					this.bloodType = ''
					this.allergyHistor = 1
					this.liverFunction = 1
					this.renalFunction = 1
					this.isSmoke = 0
					this.isDrink = 0
					this.isPregnant = 0
					
				}
				this.dialogVisible = true
			},
			// 添加/修改患者
			addNoticeTo() {
				
				if (this.userId == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请选择所属用户',
						type: 'warning'
					});
					return
				}
				if (this.name == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请输入姓名',
						type: 'warning'
					});
					return
				}
				if (this.idNumber == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请输入证件号码',
						type: 'warning'
					});
					return
				}
				if (this.age == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请输入年龄',
						type: 'warning'
					});
					return
				}
				if (this.weight == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请输入体重',
						type: 'warning'
					});
					return
				}
				if (this.bloodType == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请选择血型',
						type: 'warning'
					});
					return
				}
				this.$http({
					url: this.$http.adornUrl('admin/suffererInfo/saveSuffererInfo'),
					method: 'post',
					data: this.$http.adornData({
					// params: this.$http.adornParams({
						'infoId': this.infoId,
						'userId': this.userId,
						'name': this.name,
						'idNumber': this.idNumber,
						'sex': this.sex,
						'age': this.age,
						'weight': this.weight,
						'bloodType': this.bloodType,
						'allergyHistor': this.allergyHistor,
						'liverFunction': this.liverFunction,
						'renalFunction': this.renalFunction,
						'isSmoke': this.isSmoke,
						'isDrink': this.isDrink,
						'isPregnant': this.isPregnant,
						
					},false,'from')
				}).then(({
					data
				}) => {
					if (data.code == 0) {
						this.dialogVisible = false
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
			// 选择用户
			amendBanner(row) {
				this.userName = row.userName
				this.userId = row.userId
				this.dialogVisibles = false
			},
			//删除
			deletes(row) {
				this.$confirm(`确定删除此条信息?`, '提示', {
					confirmButtonText: '确定',
					cancelButtonText: '取消',
					type: 'warning'
				}).then(() => {
					let data = {
						infoId: row.infoId
					}
					this.$http({
						url: this.$http.adornUrl('admin/suffererInfo/deleteSufferer'),
						method: 'post',
						params: this.$http.adornParams(data)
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
			// 详情跳转
			updates(userId) {
				if (userId) {
					this.$router.push({
						path: '/userDetail',
						query: {
							userId: userId
						}
					})
				}

			},
		},
		mounted() {
			this.dataSelect()
			this.getgxList();
		}
	}
</script>

<style scoped>
.nf-carbrand-page {
	overflow-x: hidden;
}

.nf-carbrand-filter__body {
	display: flex;
	align-items: flex-end;
	justify-content: space-between;
	flex-wrap: wrap;
	gap: 12px;
}

.nf-carbrand-filter__fields {
	display: flex;
	flex-wrap: wrap;
	align-items: center;
	gap: 12px 16px;
}

.nf-carbrand-filter__item {
	display: flex;
	align-items: center;
}

.nf-carbrand-filter__label {
	font-size: 13px;
	color: #606266;
	white-space: nowrap;
	margin-right: 8px;
}

.nf-carbrand-filter__input {
	width: 200px;
}

.nf-carbrand-filter__actions {
	display: flex;
	align-items: center;
	gap: 8px;
	flex-shrink: 0;
	flex-wrap: wrap;
}

.nf-carbrand-tabs >>> .el-tabs__header {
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
