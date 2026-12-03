<template>
	<div class="nf-page nf-top-page">
		<!-- hero：badge + 标题 + 说明 + 底细条 -->
		<div class="nf-page-hero">
			<span class="nf-page-hero__badge">招商 / 代理</span>
			<h2 class="nf-page-hero__title">排行榜管理</h2>
			<p class="nf-page-hero__desc">查看推广收益、代理收益与师傅收益排行榜，支持用户详情跳转</p>
		</div>

		<!-- 筛选白卡 -->
		<div class="nf-filter-card nf-top-filter">
			<div class="nf-filter-card__head">
				<i class="el-icon-search"></i>筛选查询
			</div>
			<div class="nf-top-filter__body">
				<div class="nf-top-filter__hint">切换下方标签查看不同维度收益排行榜</div>
				<div class="nf-top-filter__actions">
					<el-button type="primary" size="small" icon="el-icon-refresh" @click="select">刷新</el-button>
				</div>
			</div>
		</div>

		<!-- tabs 零 margin -->
		<el-tabs v-model="activeName" @tab-click="handleClick" class="nf-top-tabs">
			<el-tab-pane label="推广收益排行榜" name="first">
				<div class="nf-table-card">
					<el-table v-loading="tableDataLoading" :data="homeData.records" stripe>
						<el-table-column fixed prop="user_id" label="编号" width="80">
						</el-table-column>
						<el-table-column prop="user_name" label="代理商昵称">
							<template slot-scope="scope">
								<el-button size="mini" class="nf-link-btn" :disabled="!isAuth('userList:details')"
									type="primary" @click="updatesvideo(scope.row)">
									{{scope.row.user_name?scope.row.user_name:'未绑定'}}
								</el-button>
							</template>
						</el-table-column>
						<el-table-column prop="nickName" label="头像">
							<template slot-scope="scope">
								<div class="nf-avatar-cell" v-if="scope.row.avatar">
									<img :src="scope.row.avatar" width="40" height="40" />
								</div>
								<div v-else>暂无头像</div>
							</template>
						</el-table-column>
						<el-table-column prop="money" label="总收益">
						</el-table-column>
					</el-table>
					<div class="nf-table-card__pager">
						<el-pagination @size-change="handleSizeChange1" @current-change="handleCurrentChange1"
							:page-sizes="[10, 20, 30, 40]" :page-size="size" :current-page="page"
							layout="total,sizes, prev, pager, next,jumper" :total="homeData.total">
						</el-pagination>
					</div>
				</div>
			</el-tab-pane>
			<el-tab-pane label="代理收益排行榜" name="second">
				<div class="nf-table-card">
					<el-table v-loading="tableDataLoading" :data="homeData.records" stripe>
						<el-table-column fixed prop="user_id" label="编号" width="80">
						</el-table-column>
						<el-table-column prop="user_name" label="代理商昵称">
							<template slot-scope="scope">
								<el-button size="mini" class="nf-link-btn" :disabled="!isAuth('userList:details')"
									type="primary" @click="updatesvideo(scope.row)">
									{{scope.row.user_name?scope.row.user_name:'未绑定'}}
								</el-button>
							</template>
						</el-table-column>
						<el-table-column prop="nickName" label="头像">
							<template slot-scope="scope">
								<div class="nf-avatar-cell" v-if="scope.row.avatar">
									<img :src="scope.row.avatar" width="40" height="40" />
								</div>
								<div v-else>暂无头像</div>
							</template>
						</el-table-column>
						<el-table-column prop="money" label="总收益">
						</el-table-column>
					</el-table>
					<div class="nf-table-card__pager">
						<el-pagination @size-change="handleSizeChange1" @current-change="handleCurrentChange1"
							:page-sizes="[10, 20, 30, 40]" :page-size="size" :current-page="page"
							layout="total,sizes, prev, pager, next,jumper" :total="homeData.total">
						</el-pagination>
					</div>
				</div>
			</el-tab-pane>
			<el-tab-pane label="师傅收益排行榜" name="third">
				<div class="nf-table-card">
					<el-table v-loading="tableDataLoading" :data="homeData.records" stripe>
						<el-table-column fixed prop="user_id" label="编号" width="80">
						</el-table-column>
						<el-table-column prop="user_name" label="师傅昵称">
							<template slot-scope="scope">
								<el-button size="mini" class="nf-link-btn" :disabled="!isAuth('userList:details')"
									type="primary" @click="updatesvideo(scope.row)">
									{{scope.row.user_name?scope.row.user_name:'未绑定'}}
								</el-button>
							</template>
						</el-table-column>
						<el-table-column prop="nickName" label="头像">
							<template slot-scope="scope">
								<div class="nf-avatar-cell" v-if="scope.row.avatar">
									<img :src="scope.row.avatar" width="40" height="40" />
								</div>
								<div v-else>暂无头像</div>
							</template>
						</el-table-column>
						<el-table-column prop="money" label="总收益">
						</el-table-column>
					</el-table>
					<div class="nf-table-card__pager">
						<el-pagination @size-change="handleSizeChange1" @current-change="handleCurrentChange1"
							:page-sizes="[10, 20, 30, 40]" :page-size="size" :current-page="page"
							layout="total,sizes, prev, pager, next,jumper" :total="homeData.total">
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
				size: 10,
				page: 1,
				state: '',
				limit: 10,
				title: '',
				type: 1,
				activeName: 'first',
				tableDataLoading: true,
				homeData: {},
				flag: 1,
				info: {
					stockDate: this.getNowTime(), //日期
				},
				flags: [{
					value: 1,
					label: '按天查询'
				}, {
					value: 2,
					label: '按月查询'
				}, {
					value: 3,
					label: '按年查询'
				}],
				phone:'',
			}
		},
		methods: {
			//处理默认选中当前日期
			getNowTime() {
				var now = new Date()
				var year = now.getFullYear() //得到年份
				var month = now.getMonth() //得到月份
				var date = now.getDate() //得到日期
				var hh = now.getHours() < 10 ? '0' + now.getHours() : now.getHours()
				var mm = now.getMinutes() < 10 ? '0' + now.getMinutes() : now.getMinutes()
				var ss = now.getSeconds() < 10 ? '0' + now.getSeconds() : now.getSeconds()
				month = month + 1
				month = month.toString().padStart(2, '0')
				date = date.toString().padStart(2, '0')
				var defaultDate = `${year}-${month}-${date} ${hh}:${mm}:${ss}`
				return defaultDate
				this.$set(this.info, 'stockDate', defaultDate)
			},
			handleSizeChange1(val) {
				this.limit = val
				this.homeSelect()
			},
			handleCurrentChange1(val) {
				this.page = val
				this.homeSelect()
			},
			handleClick(tab, event) {
				this.page = 1
				if (tab._props.label == '推广收益排行榜') {
					this.type = 1
					this.homeSelect()
				}
				if (tab._props.label == '代理收益排行榜') {
					this.type = 2
					this.homeSelect()
				}
				if (tab._props.label == '师傅收益排行榜') {
					
					this.homeSelectSf()
				}
				
			},
			// 信息数据
			homeSelect() {
				this.tableDataLoading = true
				if(this.type==1){
					var url = 'Details/getRankingList'
				}
				if(this.type==2){
					var url = 'Details/getAgentList'
				}
				this.$http({
					url: this.$http.adornUrl(url),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'limit': this.limit,
						// 'phone': this.phone,
						// 'time': this.info.stockDate,
						// 'flag': this.flag,
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					let returnData = data.data

					console.log(data.data.state)
					this.homeData = data.data
				})
			},
			homeSelectSf() {
				this.tableDataLoading = true
				
				this.$http({
					url: this.$http.adornUrl('orders/getProfitList'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'limit': this.limit,
						// 'phone': this.phone,
						// 'time': this.info.stockDate,
						// 'flag': this.flag,
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					let returnData = data.data
			
					console.log(data.data.state)
					this.homeData = data.data
				})
			},
			// 详情跳转
			updatesvideo(row) {
				if (row.user_id) {
					this.$router.push({
						path: '/userDetail',
						query: {
							userId: row.user_id
						}
					})
				} else {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '未绑定用户',
						type: 'warning'
					})
					return
				}

			},
			// 查询
			select() {
				this.page = 1
				
				this.homeSelect()
			},
			// 重置
			cleans() {
				this.phone = ''
				this.page = 1
				this.homeSelect()
			},
			// 订单分析选择日期
			animeOrder() {
				console.log('info', this.info)
				this.homeSelect()
				// this.colonel()
			},
			// 订单分析年月日
			orderfenxi(value) {
				this.page = 1
				let vanumber = value
				this.flag = value
				this.homeSelect()

			},
		},
		mounted() {
			this.homeSelect()
		}
	}
</script>

<style scoped>
.nf-top-page {
	overflow-x: hidden;
}

.nf-top-filter__body {
	display: flex;
	align-items: center;
	justify-content: space-between;
	flex-wrap: wrap;
	gap: 12px;
}

.nf-top-filter__hint {
	font-size: 13px;
	color: #909399;
}

.nf-top-filter__actions {
	display: flex;
	align-items: center;
	gap: 8px;
	flex-shrink: 0;
	flex-wrap: wrap;
}

.nf-top-tabs >>> .el-tabs__header {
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

.nf-avatar-cell img {
	border-radius: 50%;
	object-fit: cover;
}
</style>
