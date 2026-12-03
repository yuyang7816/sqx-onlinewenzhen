<template>
	<div class="nf-page nf-couponyhqlist-page">
		<!-- hero：badge + 标题 + 说明 + 底细条 -->
		<div class="nf-page-hero">
			<span class="nf-page-hero__badge">营销 / 优惠券</span>
			<h2 class="nf-page-hero__title">优惠券列表</h2>
			<p class="nf-page-hero__desc">查看用户已领取的优惠券明细，支持按使用状态、手机号筛选查询</p>
		</div>

		<!-- 筛选白卡 -->
		<div class="nf-filter-card nf-couponyhqlist-filter">
			<div class="nf-filter-card__head">
				<i class="el-icon-search"></i>筛选查询
			</div>
			<div class="nf-couponyhqlist-filter__body">
				<div class="nf-couponyhqlist-filter__fields">
					<div class="nf-couponyhqlist-filter__item">
						<span class="nf-couponyhqlist-filter__label">状态：</span>
						<el-select class="nf-couponyhqlist-filter__select" v-model="state" @change="animeDat(state)">
							<el-option v-for="item in typeList" :key="item.value" :label="item.label"
								:value="item.value">
							</el-option>
						</el-select>
					</div>
					<div class="nf-couponyhqlist-filter__item">
						<span class="nf-couponyhqlist-filter__label">手机号：</span>
						<el-input class="nf-couponyhqlist-filter__input" @keydown.enter.native="animeDat" clearable
							placeholder="请输入手机号" v-model="phone">
						</el-input>
					</div>
				</div>
				<div class="nf-couponyhqlist-filter__actions">
					<el-button type="primary" size="small" icon="el-icon-search" @click="animeDat">查询</el-button>
					<el-button type="primary" size="small" icon="el-icon-refresh-left" @click="cleans">重置</el-button>
				</div>
			</div>
		</div>

		<!-- tabs 零 margin -->
		<el-tabs v-model="activeName" @tab-click="handleClick" class="nf-couponyhqlist-tabs">
			<el-tab-pane label="优惠券列表" name="seventh">
				<!-- 表格白卡 -->
				<div class="nf-table-card">
					<el-table v-loading="tableDataLoading" :data="tableData.list" stripe>
						<el-table-column fixed prop="id" label="编号" width="80">
						</el-table-column>
						<el-table-column fixed prop="nickName" label="昵称" width="150">
							<template slot-scope="scope">
								<el-button size="mini" class="nf-link-btn" type="primary"
									@click="updataDetails(scope.row)">
									{{scope.row.nickName ? scope.row.nickName : '未绑定'}}
								</el-button>
							</template>
						</el-table-column>
						<el-table-column label="图像">
							<template slot-scope="scope">
								<img v-if="scope.row.avatar==null" src="~@/assets/img/avatar.png" alt="" width="40"
									height="40">
								<img v-else :src="scope.row.avatar" alt="" width="40" height="40">
							</template>
						</el-table-column>
						<el-table-column prop="phone" label="手机号">
						</el-table-column>
						<el-table-column prop="couponName" label="优惠券名称">
						</el-table-column>
						<el-table-column prop="couponPicture" label="图片">
							<template slot-scope="scope">
								<img :src="scope.row.couponPicture" alt="" width="40" height="40">
							</template>
						</el-table-column>
						<el-table-column prop="money" label="优惠券金额">
						</el-table-column>
						<el-table-column prop="minMoney" label="最低消费">
						</el-table-column>
						<el-table-column prop="createTime" label="领取时间">
						</el-table-column>
						<el-table-column prop="expirationTime" label="过期时间">
						</el-table-column>
						<el-table-column prop="expirationTime" label="状态">
							<template slot-scope="scope">
								<span class="nf-status--active" v-if="scope.row.status==0">待使用</span>
								<span v-else-if="scope.row.status==1">已使用</span>
								<span v-else-if="scope.row.status==2">已失效</span>
							</template>
						</el-table-column>
					</el-table>
					<div class="nf-table-card__pager">
						<el-pagination @size-change="handleSizeChange" @current-change="handleCurrentChange"
							:page-sizes="[10, 20, 30,50,100]" :page-size="limit" :current-page="page"
							layout="total,sizes, prev, pager, next" :total="tableData.totalCount">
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
				limit: 10,
				page: 1,
				state: '',
				url: '',
				title: '',
				type: '',
				id: '',
				types: [{
						value: 'word',
						label: '文字'
					},
					{
						value: 'url',
						label: '链接'
					}
				],
				phone: '',
				content: '',
				activeName: 'seventh',
				tableDataLoading: false,
				dialogFormVisible1: false,
				dialogFormVisible2: false,
				dialogFormVisible: false,
				tableData: [],
				typeList: [{
						value: '',
						label: '全部'
					},
					{
						value: 0,
						label: '待使用'
					},
					{
						value: 1,
						label: '已使用'
					},
					{
						value: 2,
						label: '已失效'
					}
				],
				phone: '',
			}
		},
		methods: {
			// 详情跳转
			updataDetails(row) {
				this.$router.push({
					path: '/userDetail',
					query: {
						userId: row.userId
					}
				});
			},
			handleSizeChange(val) {
				this.limit = val;
				this.dataSelect()
			},
			handleCurrentChange(val) {
				this.page = val;
				this.dataSelect()
			},
			handleClick(tab, event) {

				if (tab._props.label == '优惠券列表') {
					this.page = 1
					this.limit = 10
					this.state = 8
					this.dataSelect()
				}
			},
			// 获取数据列表
			dataSelect() {
				this.tableDataLoading = true
				this.$http({
					url: this.$http.adornUrl('admin/dataCentre/selectCouponByUserId'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'limit': this.limit,
						'userId': '',
						'status': this.state,
						'phone': this.phone
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					let returnData = data.data;
					this.tableData = returnData
				})
			},
			animeDat() {
				this.page = 1
				this.dataSelect()
			},
			cleans() {
				this.page = 1
				this.phone = ''
				this.state = ''
				this.dataSelect()
			}
		},
		mounted() {
			this.dataSelect()
		}
	};
</script>

<style scoped>
.nf-couponyhqlist-page {
	overflow-x: hidden;
}

.nf-couponyhqlist-filter__body {
	display: flex;
	align-items: flex-end;
	justify-content: space-between;
	flex-wrap: wrap;
	gap: 12px;
}

.nf-couponyhqlist-filter__fields {
	display: flex;
	flex-wrap: wrap;
	align-items: center;
	gap: 12px 16px;
}

.nf-couponyhqlist-filter__item {
	display: flex;
	align-items: center;
}

.nf-couponyhqlist-filter__label {
	font-size: 13px;
	color: #606266;
	white-space: nowrap;
	margin-right: 8px;
}

.nf-couponyhqlist-filter__input {
	width: 200px;
}

.nf-couponyhqlist-filter__select {
	width: 150px;
}

.nf-couponyhqlist-filter__actions {
	display: flex;
	align-items: center;
	gap: 8px;
	flex-shrink: 0;
	flex-wrap: wrap;
}

.nf-couponyhqlist-tabs >>> .el-tabs__header {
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

.nf-status--active {
	color: #01c3c5;
}
</style>
