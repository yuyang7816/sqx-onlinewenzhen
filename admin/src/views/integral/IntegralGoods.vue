<template>
	<div class="nf-page nf-integralgoods-page">
		<!-- hero：badge + 标题 + 说明 + 底细条 -->
		<div class="nf-page-hero">
			<span class="nf-page-hero__badge">积分 / 充值</span>
			<h2 class="nf-page-hero__title">充值分类</h2>
			<p class="nf-page-hero__desc">管理充值金额档位及赠送优惠券配置，支持添加、修改与删除</p>
		</div>

		<!-- 筛选白卡 -->
		<div class="nf-filter-card nf-integralgoods-filter">
			<div class="nf-filter-card__head">
				<i class="el-icon-s-order"></i>列表操作
			</div>
			<div class="nf-integralgoods-filter__body">
				<span class="nf-integralgoods-filter__tip">共 {{ tableData.totalCount || 0 }} 条充值分类记录</span>
				<el-button type="primary" size="small" icon="el-icon-refresh" @click="Notice">刷新列表</el-button>
			</div>
		</div>

		<!-- tabs 零 margin -->
		<el-tabs v-model="activeName" class="nf-integralgoods-tabs">
			<el-tab-pane label="充值分类列表" name="first">
				<!-- 表格白卡 -->
				<div class="nf-table-card">
					<div class="nf-integralgoods-table__toolbar">
						<el-button :disabled="!isAuth('IntegralGoods:add')" size="small" type="primary"
							icon="el-icon-plus" @click="addNotice">添加充值分类</el-button>
					</div>
					<el-table v-loading="tableDataLoading" :data="tableData.list" stripe>
						<el-table-column fixed prop="payClassifyId" label="编号" width="80">
						</el-table-column>
						<!-- <el-table-column prop="memberImg" label="图片">
        <template slot-scope="scope">
          　　<img :src="scope.row.memberImg" width="60" height="60" />
        </template>
      </el-table-column> -->
						<el-table-column prop="price" label="充值金额">
						</el-table-column>
						<el-table-column prop="giveNum" label="赠送优惠券数量">
						</el-table-column>
						<!-- <el-table-column prop="sort" label="排序">
			</el-table-column> -->
						<el-table-column prop="coupon.couponName" label="赠送优惠券">
						</el-table-column>
						<el-table-column fixed="right" label="操作" width="180">
							<template slot-scope="scope">
								<el-button size="mini" type="primary" :disabled="!isAuth('IntegralGoods:update')"
									@click="amendBanner(scope.$index, scope.row)">修改
								</el-button>
								<el-button size="mini" type="danger" :disabled="!isAuth('IntegralGoods:delete')"
									@click="deletes(scope.row)">删除
								</el-button>
							</template>
						</el-table-column>
					</el-table>
					<div class="nf-table-card__pager">
						<el-pagination @size-change="handleSizeChange" @current-change="handleCurrentChange"
							:page-sizes="[10, 20, 30, 50, 100]" :page-size="limit" :current-page="page"
							layout="total,sizes, prev, pager, next,jumper" :total="tableData.totalCount">
						</el-pagination>
					</div>
				</div>
			</el-tab-pane>
		</el-tabs>
		<el-dialog :title="title" :visible.sync="dialogFormVisible" center>
			<!-- <div style="margin-bottom: 10px;display: flex;">
    		<span style="width: 200px;display: inline-block;text-align: right;">图片：</span>
    		<div style=" width:148px;height:148px;border: 1px dashed #c0ccda;border-radius: 6px;text-align: center;line-height: 148px;">
    			<el-upload
    				class="avatar-uploader"
    				v-model="memberImg"
    				:action="$http.adornUrl('alioss/upload')"
    				:show-file-list="false"
    				:on-success="handleAvatarSuccess"
    				>
    				<img v-if="memberImg" :src="memberImg" class="avatar" style="border-radius: 6px;width: 148px;height: 148px;"/>
    				<i v-else class="el-icon-plus avatar-uploader-icon"></i>
    			</el-upload>
    		</div>
    	</div> -->
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">充值金额：</span>
				<el-input style="width:50%;" v-model="price" placeholder="请输入充值金额"></el-input>
			</div>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">赠送优惠券数量：</span>
				<el-input style="width:50%;" v-model="giveNum" placeholder="请输入赠送优惠券数量"></el-input>
			</div>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">赠送的优惠券：</span>
				<!-- <el-button size="small" v-if="couponName!=''">{{couponName}}</el-button> -->
				<span v-if="couponName!=''">
					<el-tag v-for="tag in couponName.split(',')" :key="tag" closable @close="closes()" :type="tag">
						{{tag}}
					</el-tag>
				</span>

				<!-- <el-input style="width:50%;" v-model="couponName" placeholder="请输入赠送的优惠券" disabled></el-input> -->
				<el-button type="primary" plain class="button-new-tag" size="small" @click="couponIdBtn()">选择优惠券
				</el-button>
			</div>
			<!-- <div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">排序：</span>
				<el-input style="width:50%;" v-model="sort" placeholder="请输入排序"
					onkeyup="value=value.replace(/^(0+)|[^\d]+/g,'')"></el-input>
			</div> -->
			<div slot="footer" class="dialog-footer">
				<el-button @click="dialogFormVisible = false">取 消</el-button>
				<el-button type="primary" @click="addNoticeTo()">确 定</el-button>
			</div>
		</el-dialog>
		<!-- 优惠券列表 -->
		<el-dialog title="优惠券列表" :visible.sync="dialogFormVisible4" center>

			<el-table v-loading="tableDataLoading" :data="tableDataY.records">
				<el-table-column prop="couponId" label="编号">
				</el-table-column>
				<el-table-column prop="couponName" label="优惠券名称">
				</el-table-column>
				<el-table-column prop="money" label="优惠券面值" width="100">
				</el-table-column>
				<el-table-column prop="minMoney" label="优惠券最低消费" width="150">
				</el-table-column>
				<el-table-column prop="validDays" label="优惠券有效期限(天)" width="150">
					<template slot-scope="scope">
						<span>{{scope.row.validDays==0?'永久':scope.row.validDays}}</span>
					</template>
				</el-table-column>
				<el-table-column prop="createTime" label="操作">
					<template slot-scope="scope">
						<el-button class="button-new-tag" size="small" @click="couponIdBtnQ(scope.row)">添加</el-button>
					</template>
				</el-table-column>

			</el-table>
			<div style="text-align: center;margin-top: 10px;">
				<el-pagination @size-change="handleSizeChangeY" @current-change="handleCurrentChangeY"
					:page-sizes="[10, 20, 30, 50, 100]" :page-size="size1" :current-page="page1"
					layout="total,sizes, prev, pager, next" :total="tableDataY.total">
				</el-pagination>
			</div>
		</el-dialog>
	</div>
</template>

<script>
	export default {
		data() {
			return {
				activeName: 'first',
				page: 1,
				limit: 10,
				page1: 1,
				size1: 10,
				tableDataLoading: true,
				dialogFormVisible: false,
				tableData: [],
				tableDataY: {},
				price: '',
				memberImg: '',
				memberId: '',
				giveNum: '',
				couponId: '',
				couponName: '',
				sort: '',
				payClassifyId: '',
				title: '添加',
				dialogFormVisible4: false,
			}
		},
		methods: {
			// 获取数据列表
			dataSelect() {
				this.tableDataLoading = true
				this.$http({
					url: this.$http.adornUrl('payClassify/selectPayClassifyList'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'limit': this.limit
					})
				}).then(({
					data
				}) => {
					if (data && data.code === 0) {
						console.log('会员列表', data)
						this.tableDataLoading = false
						let returnData = data.data;
						this.tableData = returnData;
					}

				})
			},
			//上传成功
			handleAvatarSuccess(file) {
				this.memberImg = file.data
			},
			Notice() {
				this.page = 1
				this.dataSelect()
			},
			addNotice() {
				this.giveNum = ''
				this.memberId = ''
				this.price = ''
				this.couponId = ''
				this.sort = ''
				this.couponName = ''
				this.title = '添加'
				this.dialogFormVisible = true
			},
			handleCurrentChange(val) {
				this.page = val
				this.dataSelect()
			},
			handleSizeChange(val) {
				this.limit = val
				this.dataSelect()
			},
			handleSizeChangeY(val) {
				this.size1 = val;
				this.dataSelectY()
			},
			handleCurrentChangeY(val) {
				this.page1 = val;
				this.dataSelectY()
			},
			// 添加banner图
			addNoticeTo() {
				if (this.price == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请输入充值金额',
						type: 'warning'
					});
					return
				}
				if (this.couponName == '') {
					this.couponId = ''
				}
				if (this.giveNum == '' && this.couponId == '') {

				} else {
					if (this.giveNum == '') {
						this.$notify({
							title: '提示',
							duration: 1800,
							message: '请输入数量',
							type: 'warning'
						});
						return
					}
					if (this.couponId == '') {
						this.$notify({
							title: '提示',
							duration: 1800,
							message: '请选择赠送的优惠券',
							type: 'warning'
						});
						return
					}
				}
				// if (this.giveNum == '') {
				// 	this.$notify({
				// 		title: '提示',
				// 		duration: 1800,
				// 		message: '请输入数量',
				// 		type: 'warning'
				// 	});
				// 	return
				// }
				// if (this.couponId == '') {
				// 	this.$notify({
				// 		title: '提示',
				// 		duration: 1800,
				// 		message: '请选择赠送的优惠券',
				// 		type: 'warning'
				// 	});
				// 	return
				// }
				// this.classify = 1
				if (this.title == '添加') {
					var url = 'payClassify/insertPayClassify'
				} else {
					var url = 'payClassify/updatePayClassify'
				}
				this.$http({
					url: this.$http.adornUrl(url),
					method: 'post',
					data: this.$http.adornData({
						'giveNum': this.giveNum,
						'memberId': this.memberId,
						'price': this.price,
						'sort': this.sort,
						'couponId': this.couponId,
						'payClassifyId': this.payClassifyId,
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
							type: 'warning',
							duration: 1500,
							onClose: () => {}
						})
					}

				})
			},
			// 修改
			amendBanner(index, rows, a) {
				if (a == 1) {
					this.pl = 1
				} else {
					this.pl = 0
				}
				this.dialogFormVisible = true
				this.payClassifyId = rows.payClassifyId
				this.giveNum = rows.giveNum
				this.sort = rows.sort
				this.couponId = rows.couponId
				if (rows.coupon) {
					this.couponName = rows.coupon.couponName
				} else {
					this.couponName = ''
				}

				this.price = rows.price
				this.title = '修改'
			},
			//删除一级
			deletes(row) {
				let delid = row.payClassifyId
				this.$confirm(`确定删除此条信息?`, '提示', {
					confirmButtonText: '确定',
					cancelButtonText: '取消',
					type: 'warning'
				}).then(() => {
					this.$http({
						url: this.$http.adornUrl(
							`payClassify/deletePayClassify/?payClassifyId=${delid}`),
						method: 'post',
						params: this.$http.adornParams({})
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
						}else {
						this.$message({
							message: data.msg,
							type: 'error',
							duration: 1500,
							onClose: () => {
							}
						})
					}
						
					})
				}).catch(() => {})
			},
			//获取优惠券数据
			dataSelectY() {
				this.tableDataLoading = true
				this.$http({
					url: this.$http.adornUrl('admin/coupon/getCouponPageList'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page1,
						'limit': this.size1
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					let returnData = data.data;
					this.tableDataY = returnData
				})
			},
			// 打开优惠券列表
			couponIdBtn() {
				this.dataSelectY()
				this.dialogFormVisible4 = true
			},
			couponIdBtnQ(rows) {
				this.couponName = rows.couponName
				this.couponId = rows.couponId
				this.dialogFormVisible4 = false
			},
			closes() {
				this.couponName = ''
				this.couponId = ''
			}
		},
		mounted() {
			this.dataSelect()
		}
	}
</script>

<style scoped>
.nf-integralgoods-page {
	overflow-x: hidden;
}

.nf-integralgoods-filter__body {
	display: flex;
	align-items: center;
	justify-content: space-between;
	flex-wrap: wrap;
	gap: 12px;
}

.nf-integralgoods-filter__tip {
	font-size: 13px;
	color: #909399;
}

.nf-integralgoods-tabs >>> .el-tabs__header {
	margin-bottom: 0;
}

.nf-integralgoods-table__toolbar {
	display: flex;
	justify-content: flex-end;
	gap: 8px;
	margin-bottom: 12px;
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
