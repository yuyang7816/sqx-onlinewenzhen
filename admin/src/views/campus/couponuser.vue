<template>
	<div class="nf-page nf-couponuser-page">
		<!-- hero：badge + 标题 + 说明 + 底细条 -->
		<div class="nf-page-hero">
			<span class="nf-page-hero__badge">营销 / 优惠券</span>
			<h2 class="nf-page-hero__title">优惠券领取记录</h2>
			<p class="nf-page-hero__desc">查看用户已领取的优惠券明细，支持按优惠券名称、手机号及使用状态筛选</p>
		</div>

		<!-- 筛选白卡 -->
		<div class="nf-filter-card nf-couponuser-filter">
			<div class="nf-filter-card__head">
				<i class="el-icon-search"></i>筛选查询
			</div>
			<div class="nf-couponuser-filter__body">
				<div class="nf-couponuser-filter__fields">
					<div class="nf-couponuser-filter__item">
						<span class="nf-couponuser-filter__label">优惠券名称：</span>
						<el-input class="nf-couponuser-filter__input" @keydown.enter.native="select" clearable
							placeholder="请输入优惠券名称" v-model="couponName"></el-input>
					</div>
					<div class="nf-couponuser-filter__item">
						<span class="nf-couponuser-filter__label">手机号：</span>
						<el-input class="nf-couponuser-filter__input" @keydown.enter.native="select" clearable
							placeholder="请输入手机号" v-model="phone"></el-input>
					</div>
					<div class="nf-couponuser-filter__item">
						<span class="nf-couponuser-filter__label">状态：</span>
						<el-select class="nf-couponuser-filter__select" v-model="status" @change="select(status)">
							<el-option v-for="item in statesnum" :key="item.value" :label="item.label"
								:value="item.value">
							</el-option>
						</el-select>
					</div>
				</div>
				<div class="nf-couponuser-filter__actions">
					<el-button type="primary" size="small" icon="el-icon-search" @click="select">查询</el-button>
					<el-button type="primary" size="small" icon="el-icon-refresh-left" @click="cleans">重置</el-button>
					<el-button type="primary" size="small" icon="el-icon-refresh" @click="refresh">刷新</el-button>
				</div>
			</div>
		</div>

		<!-- 表格白卡 -->
		<div class="nf-table-card">
			<el-table v-loading="tableDataLoading" :data="tableData.records" stripe>
				<el-table-column prop="id" label="编号" width="80">
				</el-table-column>
				<el-table-column prop="couponName" label="优惠券名称" width="150">
				</el-table-column>
				<el-table-column prop="couponPicture" label="优惠券图片">
					<template slot-scope="scope">
						<img v-if="scope.row.couponPicture" :src="scope.row.couponPicture" alt="" width="40"
							height="40">
					</template>
				</el-table-column>
				<el-table-column prop="nickName" label="所属用户">
					<template slot-scope="scope">
						<el-button size="mini" class="nf-link-btn" type="primary"
							:disabled="!isAuth('userList:details')" @click="updates(scope.row)">
							{{scope.row.userName ? scope.row.userName : '未绑定'}}
						</el-button>
					</template>
				</el-table-column>
				<el-table-column prop="avatar" label="用户头像">
					<template slot-scope="scope">
						<img v-if="scope.row.avatar" :src="scope.row.avatar" alt="" width="40" height="40">
					</template>
				</el-table-column>
				<el-table-column prop="phone" label="手机号">
				</el-table-column>
				<el-table-column prop="money" label="优惠券面值">
				</el-table-column>
				<el-table-column prop="minMoney" label="优惠券最低消费">
				</el-table-column>
				<el-table-column prop="expirationTime" label="优惠券失效时间" width="150">
				</el-table-column>
				<el-table-column label="状态">
					<template slot-scope="scope">
						<span class="nf-status--active" v-if="scope.row.status == 0">未使用</span>
						<span v-if="scope.row.status == 1">已使用</span>
						<span v-if="scope.row.status == 2">已过期</span>
					</template>
				</el-table-column>
				<el-table-column prop="createTime" label="创建时间" width="150">
				</el-table-column>
			</el-table>
			<div class="nf-table-card__pager">
				<el-pagination @size-change="handleSizeChange" @current-change="handleCurrentChange"
					:page-sizes="[10, 20, 30, 50, 100]" :page-size="size" :current-page="page"
					layout="total,sizes, prev, pager, next" :total="tableData.total">
				</el-pagination>
			</div>
		</div>
	</div>
</template>

<script>
	export default {
		data() {
			return {
				size: 10,
				page: 1,
				couponName: '',
				formLabelWidth: '200px',
				tableDataLoading: false,
				dialogFormVisible: false,
				tableData: [],
				phone: '',
				status: '',
				statesnum: [{
						label: '全部',
						value: ''
					},
					{
						label: '未使用',
						value: 0
					},
					{
						label: '已使用',
						value: 1
					},
					{
						label: '已过期',
						value: 2
					},
				],
			}
		},

		methods: {
			handleSizeChange(val) {
				this.size = val;
				this.dataSelect()
			},
			handleCurrentChange(val) {
				this.page = val;
				this.dataSelect()
			},
			// 查询
			select() {
				this.page = 1
				this.dataSelect()
			},
			// 重置
			cleans() {
				this.page = 1
				this.phone = ''
				this.status = ''
				this.couponName = ''
				this.dataSelect()
			},
			// 刷新
			refresh() {
				this.dataSelect()
			},
			//获取已发布优惠券数据
			dataSelect() {
				this.tableDataLoading = true
				this.$http({
					url: this.$http.adornUrl('admin/couponUser/getMyCouponList'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'limit': this.size,
						'couponName': this.couponName,
						'phone': this.phone,
						'status': this.status,
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					let returnData = data.data;
					this.tableData = returnData
				})
			},
			// 详情跳转
			updates(row) {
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
	};
</script>

<style scoped>
.nf-couponuser-page {
	overflow-x: hidden;
}

.nf-couponuser-filter__body {
	display: flex;
	align-items: flex-end;
	justify-content: space-between;
	flex-wrap: wrap;
	gap: 12px;
}

.nf-couponuser-filter__fields {
	display: flex;
	flex-wrap: wrap;
	align-items: center;
	gap: 12px 16px;
}

.nf-couponuser-filter__item {
	display: flex;
	align-items: center;
}

.nf-couponuser-filter__label {
	font-size: 13px;
	color: #606266;
	white-space: nowrap;
	margin-right: 8px;
}

.nf-couponuser-filter__input {
	width: 200px;
}

.nf-couponuser-filter__select {
	width: 150px;
}

.nf-couponuser-filter__actions {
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

.nf-status--active {
	color: #01c3c5;
}
</style>
