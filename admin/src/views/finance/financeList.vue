<template>
	<div class="nf-page nf-finance-page">
		<!-- hero：badge + 标题 + 说明 + 底细条 -->
		<div class="nf-page-hero">
			<span class="nf-page-hero__badge">财务 / 资金</span>
			<h2 class="nf-page-hero__title">财务中心</h2>
			<p class="nf-page-hero__desc">管理提现审核与转账、查看提现/支付统计及支付记录，支持多条件筛选与 Excel 导出</p>
		</div>

		<!-- tabs 零 margin -->
		<el-tabs v-model="activeName" @tab-click="handleClick" class="nf-finance-tabs">
			<!-- 提现管理 -->
			<el-tab-pane label="提现管理" name="first">
				<div class="nf-filter-card nf-finance-filter">
					<div class="nf-filter-card__head">
						<i class="el-icon-search"></i>筛选查询
					</div>
					<div class="nf-finance-filter__body">
						<div class="nf-finance-filter__fields">
							<div class="nf-finance-filter__item">
								<span class="nf-finance-filter__label">支付宝账号：</span>
								<el-input class="nf-finance-filter__input" @keydown.enter.native="phoneSelect" clearable
									placeholder="请输入支付宝账号" v-model="zhifubao"></el-input>
							</div>
							<div class="nf-finance-filter__item">
								<span class="nf-finance-filter__label">支付宝名称：</span>
								<el-input class="nf-finance-filter__input" @keydown.enter.native="phoneSelect" clearable
									placeholder="请输入支付宝名称" v-model="zhifubaoName"></el-input>
							</div>
							<div class="nf-finance-filter__item">
								<span class="nf-finance-filter__label">手机号：</span>
								<el-input class="nf-finance-filter__input" @keydown.enter.native="phoneSelect" clearable
									placeholder="请输入手机号" v-model="phone"></el-input>
							</div>
							<div class="nf-finance-filter__item">
								<span class="nf-finance-filter__label">提现类型：</span>
								<el-select v-model="classify" placeholder="请选择类型" class="nf-finance-filter__input"
									@change="phoneSelect()">
									<el-option v-for="item in classifyStates" :key="item.value" :label="item.label"
										:value="item.value"></el-option>
								</el-select>
							</div>
							<div class="nf-finance-filter__item">
								<span class="nf-finance-filter__label">开始时间：</span>
								<el-date-picker class="nf-finance-filter__input" v-model="startTime" align="right"
									type="datetime" format="yyyy-MM-dd" value-format="yyyy-MM-dd" placeholder="选择开始时间">
								</el-date-picker>
							</div>
							<div class="nf-finance-filter__item">
								<span class="nf-finance-filter__label">截止时间：</span>
								<el-date-picker class="nf-finance-filter__input" v-model="endTime" align="right"
									type="datetime" format="yyyy-MM-dd" value-format="yyyy-MM-dd" placeholder="选择截止时间">
								</el-date-picker>
							</div>
						</div>
						<div class="nf-finance-filter__actions">
							<el-button type="primary" size="small" icon="el-icon-search" @click="phoneSelect">查询</el-button>
							<el-button type="primary" size="small" icon="el-icon-refresh-left" @click="cleans2">重置</el-button>
							<el-button type="primary" size="small" icon="el-icon-s-promotion" @click="transferClcik()"
								:disabled="checkBoxData.length <= 0 || !isAuth('financeList:transfer')">批量转账</el-button>
							<el-button type="warning" size="small" icon="el-icon-download" @click="exportBtn"
								:disabled="!isAuth('financeList:daochu')">导出Excel</el-button>
						</div>
					</div>
					<p class="nf-finance-filter__tip">* 导出提示：导出数据前请进行时间或者状态等筛选，否则导出数据量过多易出现卡顿或系统崩溃</p>
				</div>

				<div class="nf-table-card">
					<el-table @selection-change="changeFun" v-loading="tableDataLoading" :data="tableData" stripe>
						<el-table-column type="selection"></el-table-column>
						<el-table-column fixed prop="id" label="编号" width="80"></el-table-column>
						<el-table-column prop="phone" label="手机号" width="150">
							<template slot-scope="scope">
								<el-button size="mini" class="nf-link-btn" type="primary"
									:disabled="!isAuth('userList:details')" @click="updates(scope.row)">
									{{scope.row.phone ? scope.row.phone : '未绑定'}}
								</el-button>
							</template>
						</el-table-column>
						<el-table-column prop="zhifubao" label="支付宝账号" width="150">
							<template slot-scope="scope">
								<el-button size="mini" class="nf-link-btn" type="primary"
									:disabled="!isAuth('userList:details')" @click="updates(scope.row)">
									{{scope.row.zhifubao ? scope.row.zhifubao : '未绑定'}}
								</el-button>
							</template>
						</el-table-column>
						<el-table-column prop="zhifubaoName" label="支付宝名称" width="100">
							<template slot-scope="scope">
								<span>{{scope.row.zhifubaoName ? scope.row.zhifubaoName : '未绑定'}}</span>
							</template>
						</el-table-column>
						<el-table-column prop="cardFront" label="收款二维码" width="150">
							<template slot-scope="scope">
								<div v-if="scope.row.wxImg == null || scope.row.wxImg == ''">暂无图片</div>
								<div v-if="scope.row.wxImg" style="display:flex;flex-wrap: wrap;">
									<el-popover placement="top-start" title="" trigger="hover">
										<img style="width: 50px; height: 50px" :src="scope.row.wxImg" alt="" slot="reference">
										<img style="width: 200px; height: 200px" :src="scope.row.wxImg" alt="">
									</el-popover>
								</div>
							</template>
						</el-table-column>
						<el-table-column prop="classify" label="提现方式" width="100">
							<template slot-scope="scope">
								<span v-if="scope.row.classify == 1">支付宝</span>
								<span v-else-if="scope.row.classify == 2">微信小程序</span>
								<span v-else-if="scope.row.classify == 3">微信公众号</span>
								<span v-else>暂无</span>
							</template>
						</el-table-column>
						<el-table-column prop="money" label="提现金额" width="100"></el-table-column>
						<el-table-column prop="state" label="状态" width="100">
							<template slot-scope="scope">
								<span class="nf-status-pending" v-if="scope.row.state == 0">待转账</span>
								<span v-if="scope.row.state == 1">已转账</span>
								<span v-if="scope.row.state == -1">已拒绝</span>
							</template>
						</el-table-column>
						<el-table-column prop="refund" label="拒绝原因" width="220"></el-table-column>
						<el-table-column prop="createAt" label="申请时间" width="170"></el-table-column>
						<el-table-column prop="outAt" label="转账/拒绝时间" width="180"></el-table-column>
						<el-table-column prop="orderNumber" label="转账订单号" width="150"></el-table-column>
						<el-table-column fixed="right" label="操作" width="150">
							<template slot-scope="scope">
								<el-button size="mini" type="primary"
									:disabled="!isAuth('financeList:transfer') || scope.row.state != 0"
									@click="batch(scope.row)">转账</el-button>
								<el-button size="mini" type="primary"
									:disabled="!isAuth('financeList:refund') || scope.row.state != 0"
									@click="refund(scope.row)">拒绝</el-button>
							</template>
						</el-table-column>
					</el-table>
					<div class="nf-table-card__pager">
						<el-pagination @size-change="handleSizeChange" @current-change="handleCurrentChange"
							:page-sizes="[10, 20, 30, 40]" :page-size="limit" :current-page="page"
							layout="total,sizes, prev, pager, next,jumper" :total="totalnum">
						</el-pagination>
					</div>
				</div>

				<el-dialog title="拒绝" :visible.sync="dialogFormVisible" center>
					<el-form :model="form">
						<el-form-item label="拒绝原因：" :label-width="formLabelWidth">
							<el-input v-model="form.content" type="textarea" rows="4" placeholder="请输入拒绝原因"
								style="width:65%;"></el-input>
						</el-form-item>
					</el-form>
					<div slot="footer" class="dialog-footer">
						<el-button @click="dialogFormVisible = false">取 消</el-button>
						<el-button type="primary" @click="refundNoticeTo()">确 定</el-button>
					</div>
				</el-dialog>
			</el-tab-pane>

			<!-- 提现统计 -->
			<el-tab-pane label="提现统计" name="third">
				<div class="nf-filter-card nf-finance-stat-filter">
					<div class="nf-filter-card__head">
						<i class="el-icon-date"></i>统计筛选
					</div>
					<div class="nf-finance-stat-filter__body">
						<el-select v-model="flag" class="nf-finance-stat-filter__select" @change="animeDat2">
							<el-option v-for="item in flags" :key="item.value" :label="item.label" :value="item.value">
							</el-option>
						</el-select>
						<el-date-picker class="nf-finance-stat-filter__date" v-model="info1.stockDate1" align="right"
							type="datetime" format="yyyy-MM-dd hh:mm:ss" value-format="yyyy-MM-dd hh:mm:ss"
							placeholder="选择开始时间" @change="animeSelect2">
						</el-date-picker>
					</div>
				</div>

				<div class="nf-kpi-grid">
					<div class="nf-kpi-card">
						<div class="nf-kpi-card__label">累计提现总金额</div>
						<div class="nf-kpi-card__value text_color"><span>{{withdrawData.allMoney}}</span>元</div>
					</div>
					<div class="nf-kpi-card">
						<div class="nf-kpi-card__label">已提现金额</div>
						<div class="nf-kpi-card__value text_color"><span>{{withdrawData.traverseMoney}}</span>元</div>
					</div>
					<div class="nf-kpi-card">
						<div class="nf-kpi-card__label">待转账金额</div>
						<div class="nf-kpi-card__value text_color"><span>{{withdrawData.waitMoney}}</span>元</div>
					</div>
					<div class="nf-kpi-card">
						<div class="nf-kpi-card__label">已驳回金额</div>
						<div class="nf-kpi-card__value text_color"><span>{{withdrawData.refuseMoney}}</span>元</div>
					</div>
				</div>
				<div class="nf-kpi-grid">
					<div class="nf-kpi-card">
						<div class="nf-kpi-card__label">总提现次数</div>
						<div class="nf-kpi-card__value text_color"><span>{{withdrawData.allCount}}</span>笔</div>
					</div>
					<div class="nf-kpi-card">
						<div class="nf-kpi-card__label">已提现次数</div>
						<div class="nf-kpi-card__value text_color"><span>{{withdrawData.traverseCount}}</span>笔</div>
					</div>
					<div class="nf-kpi-card">
						<div class="nf-kpi-card__label">待转账次数</div>
						<div class="nf-kpi-card__value text_color"><span>{{withdrawData.waitCount}}</span>笔</div>
					</div>
					<div class="nf-kpi-card">
						<div class="nf-kpi-card__label">已驳回次数</div>
						<div class="nf-kpi-card__value text_color"><span>{{withdrawData.refuseCount}}</span>笔</div>
					</div>
				</div>
				<div class="nf-kpi-grid">
					<div class="nf-kpi-card">
						<div class="nf-kpi-card__label">支付宝提现总金额</div>
						<div class="nf-kpi-card__value text_color"><span>{{withdrawData.zfbAllMoney}}</span>元</div>
					</div>
					<div class="nf-kpi-card">
						<div class="nf-kpi-card__label">支付宝已提现金额</div>
						<div class="nf-kpi-card__value text_color"><span>{{withdrawData.zfbTraverseMoney}}</span>元</div>
					</div>
					<div class="nf-kpi-card">
						<div class="nf-kpi-card__label">支付宝待提现金额</div>
						<div class="nf-kpi-card__value text_color"><span>{{withdrawData.zfbWaitMoney}}</span>元</div>
					</div>
					<div class="nf-kpi-card">
						<div class="nf-kpi-card__label">支付宝已驳回金额</div>
						<div class="nf-kpi-card__value text_color"><span>{{withdrawData.zfbRefuseMoney}}</span>元</div>
					</div>
				</div>
				<div class="nf-kpi-grid">
					<div class="nf-kpi-card">
						<div class="nf-kpi-card__label">支付宝提现总次数</div>
						<div class="nf-kpi-card__value text_color"><span>{{withdrawData.zfbAllCount}}</span>笔</div>
					</div>
					<div class="nf-kpi-card">
						<div class="nf-kpi-card__label">支付宝已提现次数</div>
						<div class="nf-kpi-card__value text_color"><span>{{withdrawData.zfbTraverseCount}}</span>笔</div>
					</div>
					<div class="nf-kpi-card">
						<div class="nf-kpi-card__label">支付宝待提现次数</div>
						<div class="nf-kpi-card__value text_color"><span>{{withdrawData.zfbWaitCount}}</span>笔</div>
					</div>
					<div class="nf-kpi-card">
						<div class="nf-kpi-card__label">支付宝已驳回次数</div>
						<div class="nf-kpi-card__value text_color"><span>{{withdrawData.zfbRefuseCount}}</span>笔</div>
					</div>
				</div>
				<div class="nf-kpi-grid">
					<div class="nf-kpi-card">
						<div class="nf-kpi-card__label">微信提现总金额</div>
						<div class="nf-kpi-card__value text_color"><span>{{withdrawData.wxAllMoney}}</span>元</div>
					</div>
					<div class="nf-kpi-card">
						<div class="nf-kpi-card__label">微信已提现金额</div>
						<div class="nf-kpi-card__value text_color"><span>{{withdrawData.wxTraverseMoney}}</span>元</div>
					</div>
					<div class="nf-kpi-card">
						<div class="nf-kpi-card__label">微信待提现金额</div>
						<div class="nf-kpi-card__value text_color"><span>{{withdrawData.wxWaitMoney}}</span>元</div>
					</div>
					<div class="nf-kpi-card">
						<div class="nf-kpi-card__label">微信已驳回金额</div>
						<div class="nf-kpi-card__value text_color"><span>{{withdrawData.wxRefuseMoney}}</span>元</div>
					</div>
				</div>
				<div class="nf-kpi-grid">
					<div class="nf-kpi-card">
						<div class="nf-kpi-card__label">微信转账总次数</div>
						<div class="nf-kpi-card__value text_color"><span>{{withdrawData.wxAllCount}}</span>笔</div>
					</div>
					<div class="nf-kpi-card">
						<div class="nf-kpi-card__label">微信已转账次数</div>
						<div class="nf-kpi-card__value text_color"><span>{{withdrawData.wxTraverseCount}}</span>笔</div>
					</div>
					<div class="nf-kpi-card">
						<div class="nf-kpi-card__label">微信待转账次数</div>
						<div class="nf-kpi-card__value text_color"><span>{{withdrawData.wxWaitCount}}</span>笔</div>
					</div>
					<div class="nf-kpi-card">
						<div class="nf-kpi-card__label">微信已驳回次数</div>
						<div class="nf-kpi-card__value text_color"><span>{{withdrawData.wxRefuseCount}}</span>笔</div>
					</div>
				</div>
			</el-tab-pane>

			<!-- 支付统计 -->
			<el-tab-pane label="支付统计" name="sixth">
				<div class="nf-filter-card nf-finance-stat-filter">
					<div class="nf-filter-card__head">
						<i class="el-icon-date"></i>统计筛选
					</div>
					<div class="nf-finance-stat-filter__body">
						<el-select v-model="flag" class="nf-finance-stat-filter__select" @change="animeDat3">
							<el-option v-for="item in flags" :key="item.value" :label="item.label" :value="item.value">
							</el-option>
						</el-select>
						<el-date-picker class="nf-finance-stat-filter__date" v-model="info1.stockDate1" align="right"
							type="datetime" format="yyyy-MM-dd hh:mm:ss" value-format="yyyy-MM-dd hh:mm:ss"
							placeholder="选择开始时间" @change="animeSelect3">
						</el-date-picker>
					</div>
				</div>

				<div class="nf-kpi-grid">
					<div class="nf-kpi-card">
						<div class="nf-kpi-card__label">支付总金额</div>
						<div class="nf-kpi-card__value text_color">
							<span>{{rechgeData.allMoney ? rechgeData.allMoney : 0}}</span>元
						</div>
					</div>
					<div class="nf-kpi-card">
						<div class="nf-kpi-card__label">微信公众号支付金额</div>
						<div class="nf-kpi-card__value text_color">
							<span>{{rechgeData.wxOfficial ? rechgeData.wxOfficial : 0}}</span>元
						</div>
					</div>
					<div class="nf-kpi-card">
						<div class="nf-kpi-card__label">微信小程序支付金额</div>
						<div class="nf-kpi-card__value text_color">
							<span>{{rechgeData.wxCourse ? rechgeData.wxCourse : 0}}</span>元
						</div>
					</div>
					<div class="nf-kpi-card">
						<div class="nf-kpi-card__label">app微信支付金额</div>
						<div class="nf-kpi-card__value text_color">
							<span>{{rechgeData.wxApp ? rechgeData.wxApp : 0}}</span>元
						</div>
					</div>
				</div>
				<div class="nf-kpi-grid">
					<div class="nf-kpi-card">
						<div class="nf-kpi-card__label">支付宝H5支付金额</div>
						<div class="nf-kpi-card__value text_color">
							<span>{{rechgeData.zfbH5 ? rechgeData.zfbH5 : 0}}</span>元
						</div>
					</div>
					<div class="nf-kpi-card">
						<div class="nf-kpi-card__label">支付宝支付金额</div>
						<div class="nf-kpi-card__value text_color">
							<span>{{rechgeData.zfbApp ? rechgeData.zfbApp : 0}}</span>元
						</div>
					</div>
				</div>
			</el-tab-pane>

			<!-- 支付记录 -->
			<el-tab-pane label="支付记录" name="fourth">
				<div class="nf-filter-card nf-finance-filter">
					<div class="nf-filter-card__head">
						<i class="el-icon-search"></i>筛选查询
					</div>
					<div class="nf-finance-filter__body">
						<div class="nf-finance-filter__fields">
							<div class="nf-finance-filter__item">
								<span class="nf-finance-filter__label">状态：</span>
								<el-select v-model="state" placeholder="请选择状态" class="nf-finance-filter__input"
									@change="selectTrigger(state)">
									<el-option v-for="item in states" :key="item.value" :label="item.label"
										:value="item.value"></el-option>
								</el-select>
							</div>
							<div class="nf-finance-filter__item">
								<span class="nf-finance-filter__label">开始时间：</span>
								<el-date-picker class="nf-finance-filter__input" v-model="startTime" align="right"
									type="datetime" format="yyyy-MM-dd" value-format="yyyy-MM-dd" placeholder="选择开始时间">
								</el-date-picker>
							</div>
							<div class="nf-finance-filter__item">
								<span class="nf-finance-filter__label">截止时间：</span>
								<el-date-picker class="nf-finance-filter__input" v-model="endTime" align="right"
									type="datetime" format="yyyy-MM-dd" value-format="yyyy-MM-dd" placeholder="选择截止时间">
								</el-date-picker>
							</div>
						</div>
						<div class="nf-finance-filter__actions">
							<el-button type="primary" size="small" icon="el-icon-search" @click="timeDate">查询</el-button>
						</div>
					</div>
				</div>

				<div class="nf-table-card">
					<el-table v-loading="tableDataLoading" :data="rechargeData.list" stripe>
						<el-table-column fixed prop="id" label="编号" width="80"></el-table-column>
						<el-table-column prop="userName" label="用户名称">
							<template slot-scope="scope">
								<el-button size="mini" class="nf-link-btn" type="primary"
									:disabled="!isAuth('userList:details')" @click="updates(scope.row)">
									{{scope.row.userName ? scope.row.userName : '未绑定'}}
								</el-button>
							</template>
						</el-table-column>
						<el-table-column prop="orderId" label="支付订单号" width="250"></el-table-column>
						<el-table-column prop="money" label="支付金额" width="100"></el-table-column>
						<el-table-column label="分类" width="120">
							<template slot-scope="scope">
								<span class="nf-status-pending" v-if="scope.row.classify == 1">app微信</span>
								<span class="nf-status-pending" v-else-if="scope.row.classify == 2">微信公众号</span>
								<span class="nf-status-pending" v-else-if="scope.row.classify == 3">微信小程序</span>
								<span class="nf-status-pending" v-else-if="scope.row.classify == 4">支付宝</span>
								<span class="nf-status-pending" v-else>暂无</span>
							</template>
						</el-table-column>
						<el-table-column label="状态" width="120">
							<template slot-scope="scope">
								<span class="nf-status-pending" v-if="scope.row.state == 0">待支付</span>
								<span class="nf-status-pending" v-if="scope.row.state == 1">支付成功</span>
								<span class="nf-status-pending" v-if="scope.row.state == 2">支付失败</span>
							</template>
						</el-table-column>
						<el-table-column prop="createTime" label="创建时间" width="170"></el-table-column>
						<el-table-column prop="payTime" label="支付时间" width="170"></el-table-column>
					</el-table>
					<div class="nf-table-card__pager">
						<el-pagination @size-change="handleSizeChange1" @current-change="handleCurrentChange1"
							:page-sizes="[5, 10, 15]" :page-size="limit" :current-page="page"
							layout="total,sizes, prev, pager, next,jumper" :total="rechargeData.totalCount">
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
				page: 1,
				limit: 10,
				balance: -1,
				zhifubao: '',
				tkstatus: -1,
				state: 1,
				states: [{
						label: '全部',
						value: -1
					},
					{
						label: '待支付',
						value: 0
					},
					{
						label: '支付成功',
						value: 1
					},
					{
						label: '支付失败',
						value: 2
					}
				],
				zhifubaoName: '',
				content: '',
				startTime: '',
				endTime: '',
				cashId: '',
				type: -1,
				totalnum: 0,
				totalnum2: 0,
				sqxTotal: '',
				userTotal: '',
				taunTotal: '',
				relationId: '',
				sumMoneyByTime: '',
				money: '',
				activeName: 'first',
				formLabelWidth: '200px',
				dialogFormVisible: false,
				dialogFormVisible1: false,
				dialogFormVisible2: false,
				tableDataLoading: false,
				tableData: [],
				rechargeData: {},
				rechgeData: {},
				withdrawData: {},
				depositData: [],
				MoneyData: {},
				checkBoxData: [], //多选框选择的值
				flag: 1,
				form: {
					cashId: '',
					content: '',
				},
				form2: {
					id: '',
					money: '',
					createTime: ''
				},
				info: {
					stockDate: this.getNowTime(), //日期
				},
				info1: {
					stockDate1: this.getNowTime1(), //日期
				},
				info2: {
					stockDate2: this.getNowTime2(), //日期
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
				classify:'',
				classifyStates: [{
						label: '全部',
						value: ''
					},
					{
						label: '支付宝',
						value: 1
					},
					{
						label: '微信公众号',
						value: 3
					},
					{
						label: '微信小程序',
						value: 2
					}
				],
			}
		},
		methods: {
			// 会员详情跳转
			updates(row) {
				this.$router.push({
					path: '/userDetail',
					query: {
						userId: row.userId
					}
				})
			},
			// 批量转账
			transferClcik(id) {

				var ids = id ? [id] : this.checkBoxData.map(item => {
					return item.id
				})
				for (var i in ids) {
					this.$http({
						url: this.$http.adornUrl(`cash/alipay/${ids[i]}`),
						method: 'post',
						data: this.$http.adornData({})
					}).then(({
						data
					}) => {
						if (data.code == 0) {
							this.$notify({
								title: '提示',
								duration: 1800,
								message: data.msg,
								type: 'warning'
							})
							return
						}
						if (data.code == 9999) {
							this.$notify({
								title: '提示',
								duration: 1800,
								message: data.msg,
								type: 'error'
							})
							return
						}
					})
				}
			},
			// 多选
			changeFun(val) {
				this.checkBoxData = val
			},
			//转账
			batch(row) {
				if (row.state == 1) {
					this.$message({
						message: '已转账，请勿重复操作！',
						type: 'error',
						duration: 1500
					})
					return
				}
				this.$confirm(`确定转账?`, '提示', {
					confirmButtonText: '确定',
					cancelButtonText: '取消',
					type: 'warning'
				}).then(() => {
					this.$http({
						url: this.$http.adornUrl(`cash/alipay/${row.id}`),
						method: 'post',
						data: this.$http.adornData({})
					}).then(({
						data
					}) => {
						if (data.code == 0) {
							this.$message({
								message: data.msg,
								type: 'success',
								duration: 1500,
								onClose: () => {
									this.dataSelect()
								}
							})
							return
						}
						if (data.code == 9999) {
							this.$message({
								message: data.msg,
								type: 'error',
								duration: 1500,
								onClose: () => {
									this.dataSelect()
								}
							})
							return
						}
						if (data.code == 500) {
							this.$message({
								message: data.msg,
								type: 'error',
								duration: 1500,
								onClose: () => {
									this.dataSelect()
								}
							})
							return
						}
					})
				})
			},
			// 拒绝
			refund(row) {
				if (row.state == -1) {
					this.$message({
						message: '已拒绝，请勿重复操作！',
						type: 'error',
						duration: 1500
					})
				} else {
					this.dialogFormVisible = true
					this.form.cashId = row.id
				}
			},
			// 拒绝操作
			refundNoticeTo() {
				if (this.form.content == '') {
					this.$message({
						message: '请输入拒绝原因',
						type: 'error',
						duration: 1500
					})
					return
				}
				this.$http({
					url: this.$http.adornUrl(`cash/refund`),
					method: 'post',
					// data: this.$http.adornData({
					params: this.$http.adornParams({
						'cashId':this.form.cashId,
						'content':this.form.content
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
								this.form.content = ''
								this.dataSelect()
							}
						})
						return
					}else{
						this.$message({
							message: data.msg,
							type: 'error',
							duration: 1500,
							onClose: () => {
								this.form.content = ''
								this.dataSelect()
							}
						})
						return
					}
				})
			},
			timeDate() {
				this.rechargeSelect()
			},
			// 日期选择
			animeDat(value) {
				let vanumber = value
				if (vanumber === 1) {
					this.flag = 1
					this.incomeSelect()
				}
				if (vanumber === 2) {
					this.flag = 2
					this.incomeSelect()
				}
				if (vanumber === 3) {
					this.flag = 3
					this.incomeSelect()
				}
			},
			// 日期选择2
			animeDat2(value) {
				let vanumber = value
				if (vanumber === 1) {
					this.flag = 1
					this.withdrawSelect()
				}
				if (vanumber === 2) {

					this.flag = 2
					this.withdrawSelect()
				}
				if (vanumber === 3) {
					this.flag = 3
					this.withdrawSelect()
				}
			},
			// 日期选择3
			animeDat3(value) {
				let vanumber = value
				if (vanumber === 1) {
					this.flag = 1
					this.rechSelect()
				}
				if (vanumber === 2) {

					this.flag = 2
					this.rechSelect()
				}
				if (vanumber === 3) {
					this.flag = 3
					this.rechSelect()
				}
			},
			animeSelect() {
				this.incomeSelect()
			},
			animeSelect2() {
				this.withdrawSelect()
			},
			animeSelect3() {
				this.rechSelect()
			},
			//处理默认选中当前日期
			getNowTime1() {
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
			getNowTime2() {
				var now = new Date();
				var year = now.getFullYear(); //得到年份
				var month = now.getMonth(); //得到月份
				var date = now.getDate(); //得到日期
				month = month + 1;
				month = month.toString().padStart(2, "0");
				date = date.toString().padStart(2, "0");
				var defaultDate = `${year}-${month}-${date}`;
				return defaultDate;
				this.$set(this.info, "stockDate", defaultDate);
			},
			//处理默认选中当前日期
			getNowTime() {
				var now = new Date()
				var year = now.getFullYear() //得到年份
				var month = now.getMonth() - now.getMonth() //得到月份
				var date = now.getDate() - now.getDate() + 1 //得到日期
				month = month + 1
				month = month.toString().padStart(2, '0')
				date = date.toString().padStart(2, '0')
				var defaultDate = `${year}-${month}-${date}`
				return defaultDate
				this.$set(this.info, 'stockDate', defaultDate)
			},
			handleSizeChange(val) {
				this.limit = val
				this.dataSelect()
			},
			handleCurrentChange(val) {
				this.page = val
				this.dataSelect()
			},
			handleSizeChange1(val) {
				this.limit = val
				this.rechargeSelect()
			},
			handleCurrentChange1(val) {
				this.page = val
				this.rechargeSelect()
			},
			handleClick(tab, event) {
				if (tab._props.label == '提现管理') {
					this.page = 1
					this.limit = 10
					this.dataSelect()
				}
				if (tab._props.label == '收入统计') {
					this.flag = 1
					this.incomeSelect()
				}
				if (tab._props.label == '支付统计') {
					this.flag = 1
					this.rechSelect()
				}
				if (tab._props.label == '提现统计') {
					this.flag = 1
					this.withdrawSelect()
				}
				if (tab._props.label == '支付记录') {
					this.page = 1
					this.limit = 10
					this.rechargeSelect()
				}
			},
			// 查询
			phoneSelect() {
				this.page = 1
				this.dataSelect()
			},
			// 重置
			cleans2() {
				this.zhifubao = ''
				this.zhifubaoName = ''
				this.phone = ''
				this.classify = ''
				this.startTime = ''
				this.endTime = ''
				this.page = 1
				this.dataSelect()
			},
			// 获取数据列表
			dataSelect() {
				this.tableDataLoading = true
				this.$http({
					url: this.$http.adornUrl('cash/selectAdminHelpProfit'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'limit': this.limit,
						'zhifubaoName': this.zhifubaoName,
						'zhifubao': this.zhifubao,
						'startTime': this.startTime,
						'endTime': this.endTime,
						'phone':this.phone,
						'classify':this.classify
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					let returnData = data.data
					this.tableData = returnData.records
					this.totalnum = returnData.total
				})
			},
			// 收入统计
			incomeSelect() {
				this.$http({
					url: this.$http.adornUrl('statistical/statisticsIncomeMoney'),
					method: 'get',
					params: this.$http.adornParams({
						'time': this.info1.stockDate1,
						'flag': this.flag
					})
				}).then(({
					data
				}) => {
					if (data.code == 0) {
						let returnData = data.data
						this.MoneyData = returnData
					}
				})
			},
			// 支付统计
			rechSelect() {
				this.$http({
					url: this.$http.adornUrl('cash/payMember'),
					method: 'get',
					params: this.$http.adornParams({
						'time': this.info1.stockDate1,
						'flag': this.flag
					})
				}).then(({
					data
				}) => {
					if (data.code == 0) {
						let returnData = data.data
						this.rechgeData = returnData
					}
				})
			},
			// 提现统计
			withdrawSelect() {
				this.$http({
					url: this.$http.adornUrl('cash/statisticsCashMoney'),
					method: 'get',
					params: this.$http.adornParams({
						'time': this.info1.stockDate1,
						'flag': this.flag
					})
				}).then(({
					data
				}) => {
					let returnData = data.data
					this.withdrawData = returnData
				})
			},
			selectTrigger() {
				this.rechargeSelect()
			},
			// 获取支付记录
			rechargeSelect() {
				if (this.endTime == '') {
					this.endTime = this.info2.stockDate2
				}
				if (this.startTime == '') {
					this.startTime = this.info.stockDate
				}
				this.tableDataLoading = true
				this.$http({
					url: this.$http.adornUrl('cash/selectUserRecharge'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'limit': this.limit,
						'state': this.state,
						'startTime': this.startTime,
						'endTime': this.endTime
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					let returnData = data.data
					this.rechargeData = returnData
					this.totalnum2 = returnData.totalCount
				})
			},
			// 导出
			exportBtn() {
				this.$http({
					url: this.$http.adornUrl('cash/exportExcel'),
					method: 'get',
					responseType: 'blob',
					params: this.$http.adornParams({
						'zhifubaoName': this.zhifubaoName,
						'zhifubao': this.zhifubao,
						'startTime': this.startTime,
						'endTime': this.endTime,
						'phone':this.phone,
						'classify':this.classify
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
						elink.download = '财务列表.xlsx'
						elink.style.display = 'none'
						elink.href = url
						document.body.appendChild(elink)
						elink.click()
						document.body.removeChild(elink)
					}
				})
			},
		},
		mounted() {
			this.dataSelect()
		}
	}
</script>

<style scoped>
.nf-finance-page {
	overflow-x: hidden;
}

.nf-finance-tabs >>> .el-tabs__header {
	margin-bottom: 0;
}

.nf-finance-filter__body {
	display: flex;
	align-items: flex-end;
	justify-content: space-between;
	flex-wrap: wrap;
	gap: 12px;
}

.nf-finance-filter__fields {
	display: flex;
	flex-wrap: wrap;
	align-items: center;
	gap: 12px 16px;
}

.nf-finance-filter__item {
	display: flex;
	align-items: center;
}

.nf-finance-filter__label {
	font-size: 13px;
	color: #606266;
	white-space: nowrap;
	margin-right: 8px;
}

.nf-finance-filter__input {
	width: 160px;
}

.nf-finance-filter__actions {
	display: flex;
	align-items: center;
	gap: 8px;
	flex-shrink: 0;
	flex-wrap: wrap;
}

.nf-finance-filter__tip {
	margin: 10px 0 0;
	font-size: 12px;
	color: #E6A23C;
	line-height: 1.5;
}

.nf-finance-stat-filter__body {
	display: flex;
	align-items: center;
	gap: 12px;
	flex-wrap: wrap;
}

.nf-finance-stat-filter__select {
	width: 150px;
}

.nf-finance-stat-filter__date {
	width: 220px;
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

.nf-status-pending {
	color: #01c3c5;
	cursor: default;
}

.text_color {
	color: #01c3c5;
}

.text_color span {
	margin-right: 5px;
}
</style>
