<template>
	<div class="nf-page nf-virtual-page">
		<!-- hero：badge + 标题 + 说明 + 底细条 -->
		<div class="nf-page-hero">
			<span class="nf-page-hero__badge">商品 / 虚拟</span>
			<h2 class="nf-page-hero__title">虚拟商品</h2>
			<p class="nf-page-hero__desc">管理虚拟商品库存与卡密，支持标题筛选、补货录入及编辑跳转</p>
		</div>

		<!-- 筛选白卡 -->
		<div class="nf-filter-card nf-virtual-filter">
			<div class="nf-filter-card__head">
				<i class="el-icon-search"></i>筛选查询
			</div>
			<div class="nf-virtual-filter__body">
				<div class="nf-virtual-filter__fields">
					<div class="nf-virtual-filter__item">
						<span class="nf-virtual-filter__label">商品标题：</span>
						<el-input class="nf-virtual-filter__input" @keydown.enter.native="select" clearable
							placeholder="请输入商品标题" v-model="title"></el-input>
					</div>
				</div>
				<div class="nf-virtual-filter__actions">
					<el-button type="primary" size="small" icon="el-icon-search" @click="select">查询</el-button>
					<el-button type="primary" size="small" icon="el-icon-refresh-left" @click="cleans">重置</el-button>
					<el-button type="primary" size="small" icon="el-icon-refresh" @click="refresh">刷新</el-button>
				</div>
			</div>
		</div>

		<!-- 表格白卡 -->
		<div class="nf-table-card">
			<el-table v-loading="tableDataLoading" :data="tableData.content" stripe>
				<el-table-column prop="id" label="编号" width="80">
				</el-table-column>
				<el-table-column prop="coverImg" label="商品图片" width="100">
					<template slot-scope="scope">
						<div class="nf-virtual-cover" v-if="scope.row.coverImg">
							<img :src="scope.row.coverImg" alt="" width="60" height="60">
						</div>
						<span v-else class="nf-virtual-cover__empty">暂无图片</span>
					</template>
				</el-table-column>
				<el-table-column prop="title" label="商品标题" width="200">
				</el-table-column>
				<el-table-column prop="originalPrice" label="商品原价">
				</el-table-column>
				<el-table-column prop="price" label="商品价格">
				</el-table-column>
				<el-table-column prop="memberPrice" label="会员价格">
				</el-table-column>
				<el-table-column prop="virtualSum" label="虚拟商品总数">
				</el-table-column>
				<el-table-column prop="virtualCount" label="虚拟商品库存">
				</el-table-column>
				<el-table-column fixed="right" label="操作" width="150">
					<template slot-scope="scope">
						<el-button size="mini" type="primary" :disabled="!isAuth('virtual:replen')"
							@click="program(scope.row)">补货
						</el-button>
						<el-button size="mini" type="primary" @click="compile(scope.row)">编辑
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

		<!-- 补货 -->
		<el-dialog title="补货" :visible.sync="dialogFormVisible" center>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">卡密链接：</span>
				<el-input style="width:60%;" v-model="linkUrl" placeholder="请输入卡密链接"></el-input>
			</div>
			<div style="margin-bottom: 10px;">
				<span
					style="width: 200px;display: inline-block;text-align: right;position: relative;top: -110px;">卡密内容：</span>
				<el-input style="width:60%;" v-model="content" type="textarea" :rows="6"
					placeholder="请输入卡密内容"></el-input>
				<p style="font-size: 13px;color: #999999;padding-left: 200px;margin-top: 5px;">*可以批量新增，每行一个，可以智能去重</p>
			</div>
			<div slot="footer" class="dialog-footer">
				<el-button @click="dialogFormVisible = false">取 消</el-button>
				<el-button type="primary" @click="programNoticeTo()">确 定</el-button>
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
				title1: '',
				linkUrl: '',
				content: '',
				goodsId: '',
				coverImg: '',
				type: '',
				status: 0,
				formLabelWidth: '200px',
				tableDataLoading: false,
				dialogFormVisible: false,
				tableData: [],
			}
		},
		methods: {
			handleSizeChange(val) {
				this.size = val;
				this.shopSelect()
			},
			handleCurrentChange(val) {
				this.page = val;
				this.shopSelect()
			},
			//搜索
			select() {
				this.shopSelect()
			},
			// 重置
			cleans() {
				this.title = ''
				this.status = 0
				this.shopSelect()
			},
			// 刷新
			refresh() {
				this.shopSelect()
			},
			// 编辑
			compile(rows) {
				this.$router.push({
					path: '/virtualAmend',
					query: {
						goodsId: rows.id
					}
				});
			},
			// 补货弹框
			program(row) {
				this.dialogFormVisible = true
				this.title1 = row.title
				this.coverImg = row.coverImg
				this.goodsId = row.id
			},
			// 补货
			programNoticeTo() {
				let content = this.content.replace(/\r\n/g, ',').replace(/\n/g, ',').replace(/\s/g, ',')
				let cont = content.split(',')
				cont = [...new Set(cont)]
				this.content = cont.join(',')
				if (this.linkUrl == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请输入卡密链接',
						type: 'warning'
					});
					return
				}
				if (this.content == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请输入卡密内容',
						type: 'warning'
					});
					return
				}
				this.$http({
					url: this.$http.adornUrl('/selfGoodsVirtual/save'),
					method: 'post',
					data: this.$http.adornData({
						'title': this.title1,
						'content': this.content,
						'linkUrl': this.linkUrl,
						'goodsId': this.goodsId,
						'coverImg': this.coverImg,
					})
				}).then(({
					data
				}) => {
					if (data.status == 0) {
						this.dialogFormVisible = false
						this.$message({
							message: data.data,
							type: 'success',
							duration: 3500,
							onClose: () => {
								this.linkUrl = ''
								this.content = ''
								this.shopSelect()
							}
						})
					} else {
						this.$message({
							message: data.data,
							type: 'error',
							duration: 3500,
							onClose: () => {
								this.linkUrl = ''
								this.content = ''
								this.shopSelect()
							}
						})
					}

				})
			},
			// 获取商品数据
			shopSelect() {
				let page = this.page - 1
				let status = 0
				this.tableDataLoading = true
				this.$http({
					url: this.$http.adornUrl('/goods/goodsList'),
					method: 'get',
					params: this.$http.adornParams({
						'page': page,
						'size': this.size,
						'title': this.title,
						'type': this.type,
						'isExpress': 2,
						'status': status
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
.nf-virtual-page {
	overflow-x: hidden;
}

.nf-virtual-filter__body {
	display: flex;
	align-items: flex-end;
	justify-content: space-between;
	flex-wrap: wrap;
	gap: 12px;
}

.nf-virtual-filter__fields {
	display: flex;
	flex-wrap: wrap;
	align-items: center;
	gap: 12px 16px;
}

.nf-virtual-filter__item {
	display: flex;
	align-items: center;
}

.nf-virtual-filter__label {
	font-size: 13px;
	color: #606266;
	white-space: nowrap;
	margin-right: 8px;
}

.nf-virtual-filter__input {
	width: 160px;
}

.nf-virtual-filter__actions {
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

.nf-virtual-cover img {
	border-radius: 6px;
	object-fit: cover;
}

.nf-virtual-cover__empty {
	font-size: 13px;
	color: #909399;
}
</style>
