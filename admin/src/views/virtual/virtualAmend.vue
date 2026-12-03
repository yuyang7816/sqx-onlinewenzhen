<template>
	<div class="nf-page nf-virtual-amend-page">
		<!-- hero：badge + 标题 + 说明 + 底细条 -->
		<div class="nf-page-hero">
			<span class="nf-page-hero__badge">商品 / 虚拟</span>
			<h2 class="nf-page-hero__title">兑换码列表</h2>
			<p class="nf-page-hero__desc">查看与管理虚拟商品兑换码，支持筛选、批量启停、修改及订单详情跳转</p>
		</div>

		<!-- 筛选白卡 -->
		<div class="nf-filter-card nf-virtual-amend-filter">
			<div class="nf-filter-card__head">
				<i class="el-icon-search"></i>筛选查询
			</div>
			<div class="nf-virtual-amend-filter__body">
				<div class="nf-virtual-amend-filter__fields">
					<div class="nf-virtual-amend-filter__item">
						<span class="nf-virtual-amend-filter__label">兑换码：</span>
						<el-input class="nf-virtual-amend-filter__input" @keydown.enter.native="select" clearable
							placeholder="请输入兑换码" v-model="content"></el-input>
					</div>
				</div>
				<div class="nf-virtual-amend-filter__actions">
					<el-button type="primary" size="small" icon="el-icon-search" @click="select">查询</el-button>
					<el-button type="primary" size="small" icon="el-icon-refresh-left" @click="cleans">重置</el-button>
					<el-button type="danger" size="small" icon="el-icon-close" :disabled="checkBoxData.length <= 0"
						@click="closes()">批量关闭</el-button>
					<el-button type="primary" size="small" icon="el-icon-check" :disabled="checkBoxData.length <= 0"
						@click="closes2()">批量开启</el-button>
					<el-button type="primary" size="small" icon="el-icon-back" @click="prev">返回上一页</el-button>
					<el-button type="primary" size="small" icon="el-icon-refresh" @click="refresh">刷新</el-button>
				</div>
			</div>
		</div>

		<!-- 表格白卡 -->
		<div class="nf-table-card">
			<el-table @selection-change="changeFun" v-loading="tableDataLoading" :data="tableData.content" stripe>
				<el-table-column type="selection" fixed>
				</el-table-column>
				<el-table-column prop="id" label="编号" width="80">
				</el-table-column>
				<el-table-column prop="coverImg" label="商品图片" width="100">
					<template slot-scope="scope">
						<div class="nf-virtual-amend-cover" v-if="scope.row.coverImg">
							<img :src="scope.row.coverImg" alt="" width="60" height="60">
						</div>
						<span v-else class="nf-virtual-amend-cover__empty">暂无图片</span>
					</template>
				</el-table-column>
				<el-table-column prop="title" label="商品标题" width="200">
				</el-table-column>
				<el-table-column prop="content" label="兑换码">
				</el-table-column>
				<el-table-column prop="linkUrl" label="兑换地址" width="200">
				</el-table-column>
				<el-table-column label="订单号" width="180">
					<template slot-scope="scope">
						<span class="nf-link-text" @click="orderDetails(scope.row.orderId)">
							{{scope.row.orderNum?scope.row.orderNum:'暂无'}}
						</span>
					</template>
				</el-table-column>
				<el-table-column label="支付金额">
					<template slot-scope="scope">
						<span>{{scope.row.payMoney?scope.row.payMoney:'暂无'}}</span>
					</template>
				</el-table-column>
				<el-table-column label="支付方式">
					<template slot-scope="scope">
						<span>{{scope.row.payWay==1 ? '微信' : scope.row.payWay==2? '支付宝' : '零钱'}}</span>
					</template>
				</el-table-column>
				<el-table-column label="用户名">
					<template slot-scope="scope">
						<span>{{scope.row.nickName ? scope.row.nickName:'暂无'}}</span>
					</template>
				</el-table-column>
				<el-table-column label="电话" width="150">
					<template slot-scope="scope">
						<span>{{scope.row.phone?scope.row.phone:'暂无'}}</span>
					</template>
				</el-table-column>
				<el-table-column prop="status" label="状态" fixed="right">
					<template slot-scope="scope">
						<span class="nf-status-active" v-if="scope.row.status == '1'">正常</span>
						<span v-if="scope.row.status == '2'">关闭</span>
						<span v-if="scope.row.status == '3'">已使用</span>
					</template>
				</el-table-column>
				<el-table-column prop="createTime" label="出售时间" width="160">
					<template slot-scope="scope">
						<span>{{scope.row.expressTime?scope.row.expressTime:'未出售'}}</span>
					</template>
				</el-table-column>
				<el-table-column prop="createTime" label="创建时间" width="160">
				</el-table-column>
				<el-table-column label="操作" width="100" fixed="right">
					<template slot-scope="scope">
						<el-button size="mini" type="primary" v-if="scope.row.status!==3" @click="compile(scope.row)">修改
						</el-button>
						<el-button v-if="scope.row.status==3" size="mini" type="primary" disabled>修改
						</el-button>
					</template>
				</el-table-column>
			</el-table>
			<div class="nf-table-card__pager">
				<el-pagination @size-change="handleSizeChange" @current-change="handleCurrentChange"
					:page-sizes="[10, 15, 20, 25]" :page-size="size" :current-page="page"
					layout="total,sizes, prev, pager, next" :total="tableData.totalElements">
				</el-pagination>
			</div>
		</div>

		<!-- 修改兑换码 -->
		<el-dialog title="兑换码修改" :visible.sync="dialogFormVisible" center>
			<el-form :model="form">
				<el-form-item label="兑换地址：" :label-width="formLabelWidth">
					<el-input v-model="form.linkUrl" style="width:65%;" placeholder="请输入兑换地址"></el-input>
				</el-form-item>
				<el-form-item label="兑换码：" :label-width="formLabelWidth">
					<el-input v-model="form.content" style="width:65%;" placeholder="请输入兑换码"></el-input>
				</el-form-item>
				<el-form-item label="状态：" :label-width="formLabelWidth">
					<el-radio-group v-model="form.status">
						<el-radio :label="1">正常</el-radio>
						<el-radio :label="2">关闭</el-radio>
						<!-- <el-radio :label="3">已使用</el-radio> -->
					</el-radio-group>
				</el-form-item>
			</el-form>
			<div slot="footer" class="dialog-footer">
				<el-button @click="dialogFormVisible = false">取 消</el-button>
				<el-button type="primary" @click="compileNoticeTo()">确 定</el-button>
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
				title: '',
				linkUrl: '',
				content: '',
				goodsId: '',
				coverImg: '',
				content: '',
				type: '',
				status: 0,
				form: {
					id: '',
					goodsId: '',
					title: '',
					linkUrl: '',
					content: '',
					coverImg: '',
					status: '',
					createTime: '',
				},
				checkBoxData: [], //多选框选择的值
				formLabelWidth: '200px',
				tableDataLoading: false,
				dialogFormVisible: false,
				tableData: [],
			}
		},
		methods: {
			// 详情
			orderDetails(id) {
				this.$router.push({
					path: '/orderDetails',
					query: {
						id: id
					}
				})
			},
			// 多选
			changeFun(val) {
				this.checkBoxData = val;
			},
			// 返回上一级
			prev() {
				this.$router.back()
			},
			handleSizeChange(val) {
				this.size = val;
				this.shopSelect()
			},
			handleCurrentChange(val) {
				this.page = val;
				this.shopSelect()
			},
			// 刷新
			refresh() {
				this.shopSelect()
			},
			// 修改弹框
			compile(row) {
				this.dialogFormVisible = true
				this.form.title = row.title
				this.form.coverImg = row.coverImg
				this.form.goodsId = row.goodsId
				this.form.linkUrl = row.linkUrl
				this.form.content = row.content
				this.form.id = row.id
				this.form.status = row.status
				this.form.createTime = row.createTime
			},
			// 修改
			compileNoticeTo() {
				this.$http({
					url: this.$http.adornUrl('/selfGoodsVirtual/update'),
					method: 'post',
					data: this.$http.adornData({
						'title': this.form.title,
						'content': this.form.content,
						'linkUrl': this.form.linkUrl,
						'goodsId': this.form.goodsId,
						'coverImg': this.form.coverImg,
						'id': this.form.id,
						'status': this.form.status,
						'createTime': this.form.createTime,
					})
				}).then(({
					data
				}) => {
					this.dialogFormVisible = false
					this.$message({
						message: '操作成功',
						type: 'success',
						duration: 1500,
						onClose: () => {
							this.shopSelect()
						}
					})
				})
			},
			// 查询
			select() {
				if (this.content == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请输入兑换码查询',
						type: 'warning'
					});
					return
				}
				let page = this.page - 1
				this.tableDataLoading = true
				this.$http({
					url: this.$http.adornUrl('/selfGoodsVirtual/list'),
					method: 'get',
					params: this.$http.adornParams({
						'page': page,
						'size': this.size,
						'content': this.content,
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					let returnData = data.data;
					this.tableData = returnData
				})
			},
			cleans() {
				this.content = ''
				this.shopSelect()
			},
			// 批量关闭
			closes(id) {
				let checkBoxData = this.checkBoxData
				for (var i in checkBoxData) {
					this.$http({
						url: this.$http.adornUrl('selfGoodsVirtual/update'),
						method: 'post',
						data: this.$http.adornData({
							'title': checkBoxData[i].title,
							'content': checkBoxData[i].content,
							'linkUrl': checkBoxData[i].linkUrl,
							'goodsId': checkBoxData[i].goodsId,
							'coverImg': checkBoxData[i].coverImg,
							'id': checkBoxData[i].id,
							'status': 2,
							'createTime': checkBoxData[i].createTime,
						})
					}).then(({
						data
					}) => {
						this.$message({
							message: '批量关闭成功',
							type: 'success',
							duration: 1500,
							onClose: () => {
								this.shopSelect()
							}
						})
					})
				}
			},
			// 批量开启
			closes2(id) {
				let checkBoxData = this.checkBoxData
				for (var i in checkBoxData) {
					this.$http({
						url: this.$http.adornUrl('selfGoodsVirtual/update'),
						method: 'post',
						data: this.$http.adornData({
							'title': checkBoxData[i].title,
							'content': checkBoxData[i].content,
							'linkUrl': checkBoxData[i].linkUrl,
							'goodsId': checkBoxData[i].goodsId,
							'coverImg': checkBoxData[i].coverImg,
							'id': checkBoxData[i].id,
							'status': 1,
							'createTime': checkBoxData[i].createTime,
						})
					}).then(({
						data
					}) => {
						this.$message({
							message: '批量关闭成功',
							type: 'success',
							duration: 1500,
							onClose: () => {
								this.shopSelect()
							}
						})
					})
				}
			},
			// 获取商品数据
			shopSelect() {
				let page = this.page - 1
				let goodsId = this.$route.query.goodsId
				this.tableDataLoading = true
				this.$http({
					url: this.$http.adornUrl('/selfGoodsVirtual/list'),
					method: 'get',
					params: this.$http.adornParams({
						'page': page,
						'size': this.size,
						'goodsId': goodsId,
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					let returnData = data.data;
					this.tableData = returnData
				})
			},
		},
		mounted() {
			this.shopSelect()
		}
	};
</script>

<style scoped>
.nf-virtual-amend-page {
	overflow-x: hidden;
}

.nf-virtual-amend-filter__body {
	display: flex;
	align-items: flex-end;
	justify-content: space-between;
	flex-wrap: wrap;
	gap: 12px;
}

.nf-virtual-amend-filter__fields {
	display: flex;
	flex-wrap: wrap;
	align-items: center;
	gap: 12px 16px;
}

.nf-virtual-amend-filter__item {
	display: flex;
	align-items: center;
}

.nf-virtual-amend-filter__label {
	font-size: 13px;
	color: #606266;
	white-space: nowrap;
	margin-right: 8px;
}

.nf-virtual-amend-filter__input {
	width: 160px;
}

.nf-virtual-amend-filter__actions {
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

.nf-link-text {
	color: #01c3c5;
	cursor: pointer;
}

.nf-link-text:hover {
	color: #019192;
}

.nf-status-active {
	color: #01c3c5;
}

.nf-virtual-amend-cover img {
	border-radius: 6px;
	object-fit: cover;
}

.nf-virtual-amend-cover__empty {
	font-size: 13px;
	color: #909399;
}
</style>
