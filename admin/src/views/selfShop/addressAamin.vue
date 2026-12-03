<template>
	<div class="nf-page nf-address-page">
		<!-- hero：badge + 标题 + 说明 + 底细条 -->
		<div class="nf-page-hero">
			<span class="nf-page-hero__badge">自营商城</span>
			<h2 class="nf-page-hero__title">地址管理</h2>
			<p class="nf-page-hero__desc">查看与管理用户收货地址信息</p>
		</div>

		<!-- 筛选白卡 -->
		<div class="nf-filter-card nf-address-filter">
			<div class="nf-filter-card__head">
				<i class="el-icon-location-outline"></i>地址列表
			</div>
			<div class="nf-address-filter__body">
				<span class="nf-address-filter__tip">共 {{ tableData.totalElements || 0 }} 条收货地址记录</span>
				<el-button type="primary" size="small" icon="el-icon-refresh" @click="dataSelect">刷新数据</el-button>
			</div>
		</div>

		<!-- 表格白卡 -->
		<div class="nf-table-card">
			<el-table v-loading="tableDataLoading" :data="tableData.content" stripe>
				<el-table-column prop="id" label="编号" width="80">
				</el-table-column>
				<el-table-column prop="consignee" label="收货人">
				</el-table-column>
				<el-table-column prop="mobile" label="手机号">
				</el-table-column>
				<el-table-column prop="detail" label="详细地址" min-width="200" show-overflow-tooltip>
				</el-table-column>
				<el-table-column prop="createAt" label="创建时间" width="180">
				</el-table-column>
			</el-table>
			<div class="nf-table-card__pager">
				<el-pagination @size-change="handleSizeChange" @current-change="handleCurrentChange"
					:page-sizes="[5, 10, 15, 20]" :page-size="size" :current-page="page"
					layout="total,sizes, prev, pager, next" :total="tableData.totalElements">
				</el-pagination>
			</div>
		</div>
	</div>
</template>

<script>
	export default {
		data() {
			return {
				size: 5,
				page: 1,
				consignee: '',
				mobile: '',
				detail: '',
				form: {
					id: '',
					consignee: '',
					mobile: '',
					detail: ''
				},
				formLabelWidth: '200px',
				tableDataLoading: false,
				dialogFormVisible1: false,
				dialogFormVisible: false,
				tableData: [],
			}
		},
		methods: {
			//处理默认选中当前日期
			getNowTime() {
				var now = new Date();
				var year = now.getFullYear(); //得到年份
				var month = now.getMonth(); //得到月份
				var date = now.getDate(); //得到日期
				var hh = now.getHours() < 10 ? "0" + now.getHours() : now.getHours();
				var mm = now.getMinutes() < 10 ? "0" + now.getMinutes() : now.getMinutes();
				var ss = now.getSeconds() < 10 ? "0" + now.getSeconds() : now.getSeconds();
				month = month + 1;
				month = month.toString().padStart(2, "0");
				date = date.toString().padStart(2, "0");
				var defaultDate = `${year}-${month}-${date} ${hh}:${mm}:${ss}`;
				return defaultDate;
				this.$set(this.info, "stockDate", defaultDate);
			},
			handleSizeChange(val) {
				this.size = val;
				this.dataSelect()
			},
			handleCurrentChange(val) {
				this.page = val;
				this.dataSelect()
			},
			// 获取地址数据
			dataSelect() {
				let page = this.page - 1
				this.tableDataLoading = true
				this.$http({
					url: this.$http.adornUrl('address/list'),
					method: 'get',
					params: this.$http.adornParams({
						'page': page,
						'size': this.size
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					let returnData = data.data;
					this.tableData = returnData
				})
			}
		},
		mounted() {
			this.dataSelect()
		}
	};
</script>

<style scoped>
.nf-address-page {
	overflow-x: hidden;
}

.nf-address-filter__body {
	display: flex;
	align-items: center;
	justify-content: space-between;
	flex-wrap: wrap;
	gap: 12px;
}

.nf-address-filter__tip {
	font-size: 13px;
	color: #909399;
}

.nf-table-card__pager {
	display: flex;
	justify-content: center;
	padding-top: 12px;
	margin-top: 4px;
	border-top: 1px solid #E8EAED;
}
</style>
