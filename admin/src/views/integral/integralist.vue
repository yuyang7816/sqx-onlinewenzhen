<template>
	<div class="nf-page nf-integralist-page">
		<!-- hero：badge + 标题 + 说明 + 底细条 -->
		<div class="nf-page-hero">
			<span class="nf-page-hero__badge">积分 / 商品</span>
			<h2 class="nf-page-hero__title">积分商品</h2>
			<p class="nf-page-hero__desc">管理积分兑换商品，支持按标题与状态筛选、发布商品及修改上下架</p>
		</div>

		<!-- 筛选白卡 -->
		<div class="nf-filter-card nf-integralist-filter">
			<div class="nf-filter-card__head">
				<i class="el-icon-search"></i>筛选查询
			</div>
			<div class="nf-integralist-filter__body">
				<div class="nf-integralist-filter__fields">
					<div class="nf-integralist-filter__item">
						<span class="nf-integralist-filter__label">商品标题：</span>
						<el-input class="nf-integralist-filter__input" @keydown.enter.native="select" clearable
							placeholder="请输入商品标题" v-model="title"></el-input>
					</div>
					<div class="nf-integralist-filter__item">
						<span class="nf-integralist-filter__label">商品状态：</span>
						<el-select class="nf-integralist-filter__select" v-model="status" placeholder="请选择商品状态"
							@change="select(status)">
							<el-option v-for="item in statusmain" :key="item.value" :label="item.label"
								:value="item.value">
							</el-option>
						</el-select>
					</div>
				</div>
				<div class="nf-integralist-filter__actions">
					<el-button type="primary" size="small" icon="el-icon-search" @click="select">查询</el-button>
					<el-button type="primary" size="small" icon="el-icon-refresh-left" @click="cleans">重置</el-button>
				</div>
			</div>
		</div>

		<!-- tabs 零 margin -->
		<el-tabs v-model="activeName" class="nf-integralist-tabs">
			<el-tab-pane label="积分商品列表" name="first">
				<!-- 表格白卡 -->
				<div class="nf-table-card">
					<div class="nf-integralist-table__toolbar">
						<el-button size="small" type="primary" icon="el-icon-plus" @click="addShop">发布商品</el-button>
						<el-button size="small" type="primary" icon="el-icon-refresh" @click="refresh">刷新</el-button>
					</div>
					<el-table v-loading="tableDataLoading" :data="tableData.content" stripe>
						<el-table-column fixed prop="id" label="编号" width="80">
						</el-table-column>
						<el-table-column fixed prop="coverImg" label="商品图片">
							<template slot-scope="scope">
								<img :src="scope.row.coverImg" alt="" width="60" height="60">
							</template>
						</el-table-column>
						<el-table-column prop="title" label="商品标题" width="200">
						</el-table-column>
						<el-table-column prop="price" label="商品积分">
							<template slot-scope="scope">
								<span class="nf-integralist-price">{{scope.row.price}}</span>
							</template>
						</el-table-column>
						<el-table-column prop="sales" label="商品销量">
						</el-table-column>
						<el-table-column prop="buyReason" label="商品参数" width="200">
						</el-table-column>
						<el-table-column label="是否需要发货" width="150">
							<template slot-scope="scope">
								<span v-if="scope.row.isExpress == 1">普通商品需要发货</span>
								<span v-if="scope.row.isExpress== 2">虚拟商品无需发货</span>
								<span v-if="scope.row.isExpress == 3">门店核销无需发货</span>
							</template>
						</el-table-column>
						<el-table-column prop="status" label="商品状态">
							<template slot-scope="scope">
								<span class="nf-integralist-status" v-if="scope.row.status === 1 ">上架</span>
								<span class="nf-integralist-status" v-if="scope.row.status === 2 ">下架</span>
							</template>
						</el-table-column>
						<el-table-column prop="createAt" label="创建时间" width="160">
						</el-table-column>
						<el-table-column fixed="right" label="操作" width="100">
							<template slot-scope="scope">
								<el-button size="mini" type="primary" @click="shopUpdates(scope.$index, scope.row)">修改
								</el-button>
							</template>
						</el-table-column>
					</el-table>
					<div class="nf-table-card__pager">
						<el-pagination @size-change="handleSizeChange" @current-change="handleCurrentChange"
							:page-sizes="[10, 20, 30, 50, 100]" :page-size="size" :current-page="page"
							layout="total,sizes, prev, pager, next" :total="tableData.totalElements">
						</el-pagination>
					</div>
				</div>
			</el-tab-pane>
		</el-tabs>
	</div>
</template>

<script>
	export default {
		data() {
			return {
				activeName: 'first',
				size: 10,
				page: 1,
				id: '',
				img: '',
				title: '',
				type: '',
				typeId: '',
				readonly: true,
				merchants: '',
				price: '',
				memberPrice: '',
				originalPrice: '',
				sales: '',
				status: 0,
				status2: '',
				descrition: '',
				totalnum: 0,
				imgUrl: '',
				linkUrl: '',
				value: [],
				classDatas: [],
				isJiFenGoods: 1,
				form1: {
					id: '',
					title: '',
					img: '',
					typeId: '',
					merchants: '',
					price: '',
					memberPrice: '',
					status: '',
					sales: '',
					descrition: '',
					originalPrice: '',
					createAt: ''
				},
				statusmain: [{
						value: 0,
						label: '全部'
					},
					{
						value: 1,
						label: '上架'
					},
					{
						value: 2,
						label: '下架'
					}
				],
				statusmain2: [{
						value: 1,
						label: '上架'
					},
					{
						value: 2,
						label: '下架'
					}
				],
				formLabelWidth: '200px',
				tableDataLoading: false,
				dialogFormVisible2: false,
				dialogFormVisible3: false,
				typeDatas: [],
				advertData: [],
				tableData: [],
			}
		},
		filters: {
			numFilter(value) {
				let realVal = ''
				if (!isNaN(value) && value !== '') {
					// 截取当前数据到小数点后三位
					let tempVal = parseFloat(value).toFixed(3)
					realVal = tempVal.substring(0, tempVal.length - 1)
				} else {
					realVal = '--'
				}
				return realVal
			}
		},
		methods: {
			// 刷新
			refresh() {
				this.shopSelect()
			},
			handleChange(value) {
				this.value.forEach(element => {
					this.typeId = element;
				});
			},

			handleAvatarSuccess(file) {
				this.img = file.data;
			},
			handleAvatarSuccess2(file) {
				this.form1.img = file.data;
			},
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
				this.page = 1
				this.size = 10
				this.shopSelect()
			},
			// 重置
			cleans() {
				this.page = 1
				this.size = 10
				this.title = ''
				this.status = 0
				this.typeId = ''
				this.value = []
				this.shopSelect()
			},
			//发布商品
			addShop() {
				this.$router.push({
					path: '/intepublich'
				})
			},
			// 修改商品
			shopUpdates(index, rows) {
				this.$router.push({
					path: '/inteAmend',
					query: {
						id: rows.id
					}
				});
			},
			// 商品评价跳转
			discuss(index, rows) {
				this.$router.push({
					path: '/discuss',
					query: {
						goodsId: rows.id
					}
				});
			},
			// 删除商品
			shopdeletes(row) {
				this.$confirm(`确定删除此条信息?`, '提示', {
					confirmButtonText: '确定',
					cancelButtonText: '取消',
					type: 'warning'
				}).then(() => {
					this.$http({
						url: this.$http.adornUrl('goods/delete'),
						method: 'get',
						params: this.$http.adornParams({
							'id': row.id
						})
					}).then(({
						data
					}) => {
						this.$message({
							message: '删除成功',
							type: 'success',
							duration: 1500,
							onClose: () => {
								this.shopSelect()
							}
						})
					})
				}).catch(() => {})
			},
			// 获取商品数据
			shopSelect() {
				let page = this.page - 1
				this.tableDataLoading = true
				this.$http({
					url: this.$http.adornUrl('goods/list'),
					method: 'get',
					params: this.$http.adornParams({
						'page': page,
						'size': this.size,
						'title': this.title,
						'type': this.typeId,
						'status': this.status,
						'isJiFenGoods': this.isJiFenGoods
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					let returnData = data.data;
					this.tableData = returnData
				})
			},
			// 商品分类
			dataSelect() {
				this.tableDataLoading = true
				this.$http({
					url: this.$http.adornUrl('goodsType/result'),
					method: 'get',
					params: this.$http.adornParams({})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					let returnData = data.data;
					this.classDatas = returnData
				})
			}
		},
		mounted() {
			this.shopSelect()
		}
	};
</script>

<style scoped>
.nf-integralist-page {
	overflow-x: hidden;
}

.nf-integralist-filter__body {
	display: flex;
	align-items: flex-end;
	justify-content: space-between;
	flex-wrap: wrap;
	gap: 12px;
}

.nf-integralist-filter__fields {
	display: flex;
	flex-wrap: wrap;
	align-items: center;
	gap: 12px 16px;
}

.nf-integralist-filter__item {
	display: flex;
	align-items: center;
}

.nf-integralist-filter__label {
	font-size: 13px;
	color: #606266;
	white-space: nowrap;
	margin-right: 8px;
}

.nf-integralist-filter__input {
	width: 180px;
}

.nf-integralist-filter__select {
	width: 150px;
}

.nf-integralist-filter__actions {
	display: flex;
	align-items: center;
	gap: 8px;
	flex-shrink: 0;
	flex-wrap: wrap;
}

.nf-integralist-tabs >>> .el-tabs__header {
	margin-bottom: 0;
}

.nf-integralist-table__toolbar {
	display: flex;
	justify-content: flex-end;
	gap: 8px;
	margin-bottom: 12px;
	flex-wrap: wrap;
}

.nf-integralist-price {
	color: #f56c6c;
}

.nf-integralist-status {
	color: #01c3c5;
	cursor: pointer;
}

.nf-table-card__pager {
	display: flex;
	justify-content: center;
	padding-top: 12px;
	margin-top: 4px;
	border-top: 1px solid #E8EAED;
}
</style>
