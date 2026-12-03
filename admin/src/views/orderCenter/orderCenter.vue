<template>
	<div class="nf-page nf-order-center-page">
		<!-- hero：badge + 标题 + 说明 + 底细条 -->
		<div class="nf-page-hero">
			<span class="nf-page-hero__badge">问诊 / 订单</span>
			<h2 class="nf-page-hero__title">订单中心</h2>
			<p class="nf-page-hero__desc">管理问诊订单，支持按类型、状态、医院及时间筛选，查看订单详情、完成/取消订单与处方信息</p>
		</div>

		<!-- tabs 零 margin -->
		<el-tabs v-model="activeName" @tab-click="handleClick" class="nf-order-center-tabs">
			<el-tab-pane label="订单中心" name="first">
				<!-- 筛选白卡 -->
				<div class="nf-filter-card nf-order-center-filter">
					<div class="nf-filter-card__head">
						<i class="el-icon-search"></i>筛选查询
					</div>
					<div class="nf-order-center-filter__body">
						<div class="nf-order-center-filter__fields">
							<div class="nf-order-center-filter__item">
								<span class="nf-order-center-filter__label">订单类型：</span>
								<el-select v-model="indentTypeT" class="nf-order-center-filter__input" @change="animeDat()">
									<el-option v-for="item in typeNum" :key="item.value" :label="item.label" :value="item.value">
									</el-option>
								</el-select>
							</div>
							<div class="nf-order-center-filter__item">
								<span class="nf-order-center-filter__label">状态：</span>
								<el-select v-model="indentStatusT" class="nf-order-center-filter__input" @change="animeDat()">
									<el-option v-for="item in statesnum" :key="item.value" :label="item.label" :value="item.value">
									</el-option>
								</el-select>
							</div>
							<div class="nf-order-center-filter__item">
								<span class="nf-order-center-filter__label">医院：</span>
								<el-select v-model="hospitalId" filterable class="nf-order-center-filter__input"
									@change="animeDat(hospitalId)">
									<el-option v-for="item in hospitalList" :key="item.hospitalId" :label="item.hospitalName"
										:value="item.hospitalId">
									</el-option>
								</el-select>
							</div>
							<div class="nf-order-center-filter__item">
								<span class="nf-order-center-filter__label">医生姓名：</span>
								<el-input class="nf-order-center-filter__input" @keydown.enter.native="select" clearable
									placeholder="请输入医生姓名" v-model="userNameX"></el-input>
							</div>
							<div class="nf-order-center-filter__item">
								<span class="nf-order-center-filter__label">用户昵称：</span>
								<el-input class="nf-order-center-filter__input" @keydown.enter.native="select" clearable
									placeholder="请输入用户昵称" v-model="userName"></el-input>
							</div>
							<div class="nf-order-center-filter__item">
								<span class="nf-order-center-filter__label">订单编号：</span>
								<el-input class="nf-order-center-filter__input" @keydown.enter.native="select" clearable
									placeholder="请输入订单编号" v-model="ordersNo"></el-input>
							</div>
							<div class="nf-order-center-filter__item">
								<span class="nf-order-center-filter__label">开始时间：</span>
								<el-date-picker class="nf-order-center-filter__input" v-model="startTime" align="right"
									type="datetime" format="yyyy-MM-dd" value-format="yyyy-MM-dd" placeholder="选择开始时间">
								</el-date-picker>
							</div>
							<div class="nf-order-center-filter__item">
								<span class="nf-order-center-filter__label">截止时间：</span>
								<el-date-picker class="nf-order-center-filter__input" v-model="endTime" align="right"
									type="datetime" format="yyyy-MM-dd" value-format="yyyy-MM-dd" placeholder="选择截止时间">
								</el-date-picker>
							</div>
						</div>
						<div class="nf-order-center-filter__actions">
							<el-button type="primary" size="small" icon="el-icon-search" @click="select">查询</el-button>
							<el-button type="primary" size="small" icon="el-icon-refresh-left" @click="cleans">重置</el-button>
							<el-button type="warning" size="small" icon="el-icon-download" @click="exportBtn">导出Excel</el-button>
						</div>
					</div>
					<p class="nf-order-center-filter__tip">* 导出订单提示：导出订单前请进行时间或者状态等筛选，否则导出订单量过多易出现卡顿或系统崩溃</p>
				</div>

				<!-- 表格白卡 -->
				<div class="nf-table-card">
					<el-table v-loading="tableDataLoading" :data="tableData.records" stripe>
				<el-table-column prop="indentId" label="编号" width="80" fixed="left">
				</el-table-column>
				<!-- <el-table-column prop="userName" label="下单用户">
					<template slot-scope="scope">
						<el-button size="mini" style="color: #008000;background: #fff;border: none;padding: 0;" type="primary"
							:disabled="!isAuth('userList:details')" @click="updates(scope.row.userId)">
							{{scope.row.ordersUserName ? scope.row.ordersUserName : '未绑定'}}
						</el-button>
					</template>
				</el-table-column> -->
				<el-table-column prop="userName" label="用户昵称">
					<template slot-scope="scope">
						<el-button size="mini" class="nf-link-btn" type="primary" @click="updates(scope.row.userId)">
							{{ scope.row.userName ? scope.row.userName : '未绑定' }}
						</el-button>
					</template>
				</el-table-column>
				<el-table-column prop="doctorName" label="医生姓名" width="150">
				</el-table-column>
				<el-table-column prop="indentNumber" label="订单编号" width="150">
				</el-table-column>
				<el-table-column prop="indentType" label="订单类型">
					<template slot-scope="scope">
						<span v-if="scope.row.indentType==1">图文</span>
						<span v-if="scope.row.indentType==2">电话</span>
						<span v-if="scope.row.indentType==3">语音</span>
						<span v-if="scope.row.indentType==4">视频</span>
					</template>
				</el-table-column>
				<el-table-column prop="hospitalName" label="医院名称" width="150">
				</el-table-column>
				<!-- <el-table-column prop="hospitalImg" label="医院照片" width="200">
					<template slot-scope="scope">
						<div v-if="scope.row.appointInformation&&scope.row.appointInformation.hospitalImg">
							<img v-for="(item,index) in scope.row.appointInformation.hospitalImg.split(',')"
								:key="index" :src="item" width="40" height="40" style="margin:3px" />
						</div>
					</template>
				</el-table-column> -->
				<el-table-column prop="departmentName" label="科室" width="150">
				</el-table-column>
				<el-table-column prop="userPhone" label="用户手机号" width="150">
				</el-table-column>
				<el-table-column prop="riderPhone" label="医生手机号" width="150">
				</el-table-column>
				<el-table-column prop="appointInformation.departmentName" label="问诊信息" width="150">
					<template slot-scope="scope">
						<span class="nf-link-text" @click="dataDel(scope.row,4)">查看详情</span>
					</template>
				</el-table-column>
				<el-table-column prop="couponMoney" label="优惠券金额">
					<template slot-scope="scope">
						<span>{{scope.row.couponMoney?scope.row.couponMoney:'0'}}</span>
					</template>
				</el-table-column>
				<el-table-column prop="baseMoney" label="基础价格">
					<template slot-scope="scope">
						<span>{{scope.row.baseMoney?scope.row.baseMoney:'0'}}</span>
					</template>
				</el-table-column>
				<el-table-column prop="discountMoney" label="折扣金额">
					<template slot-scope="scope">
						<span>{{scope.row.discountMoney?scope.row.discountMoney:'0'}}</span>
					</template>
				</el-table-column>
				<el-table-column prop="riderMoney" label="医生收入">
					<template slot-scope="scope">
							<el-button size="mini" style="color: #DD0000;background: #fff;border: none;padding: 0;" type="primary">
								{{scope.row.riderMoney ? scope.row.riderMoney : '0'}}
							</el-button>
					</template>
				</el-table-column>
				<el-table-column prop="userScaleMoney" label="上级佣金">
					<template slot-scope="scope">
							<el-button size="mini" style="color: #DD0000;background: #fff;border: none;padding: 0;" type="primary"
								:disabled="!isAuth('userList:details')" @click="updates(scope.row.userScaleUserId)">
								{{scope.row.userScaleMoney ? scope.row.userScaleMoney : '0'}}
							</el-button>
					</template>
				</el-table-column>
				<el-table-column prop="userTwoMoney" label="上上级佣金">
					<template slot-scope="scope">
							<el-button size="mini" style="color: #DD0000;background: #fff;border: none;padding: 0;" type="primary"
								:disabled="!isAuth('userList:details')" @click="updates(scope.row.userTwoUserId)">
								{{scope.row.userTwoMoney ? scope.row.userTwoMoney : '0'}}
							</el-button>
					</template>
				</el-table-column>
				<el-table-column prop="platformMoney" label="平台金额">
					<template slot-scope="scope">
						<span>{{scope.row.platformMoney?scope.row.platformMoney:'0'}}</span>
					</template>
				</el-table-column>
				<el-table-column prop="indentMoney" label="支付金额">
					<template slot-scope="scope">
						<span style="color: #f56c6c;">{{scope.row.indentMoney ? scope.row.indentMoney : '-'}}</span>
					</template>
				</el-table-column>
				<el-table-column prop="payWay" label="支付类型">
					<template slot-scope="scope">
						<span v-if="scope.row.payWay==0">余额</span>
						<span v-if="scope.row.payWay==1">微信</span>
						<span v-if="scope.row.payWay==2">支付宝</span>
					</template>
				</el-table-column>
				<el-table-column prop="hopeDateTime" label="预约时间" width="160">
					<template slot-scope="scope">
						<span v-if="scope.row.hopeDateTime">{{scope.row.hopeDateTime}}</span>
						<el-button size="mini" type="primary" plain :disabled="!isAuth('orderCenter:update')"
							@click="updateBz(scope.row)" style="margin:5px;">修改</el-button>
					</template>
				</el-table-column>
				<!-- <el-table-column prop="appointInformation.remarks" label="备注" width="200">
					<template slot-scope="scope">
						<span v-if="scope.row.appointInformation">{{scope.row.appointInformation.remarks}}</span>
						<el-button size="mini" type="primary" plain :disabled="!isAuth('orderCenter:update')"
							@click="updateBz(scope.row.appointInformation)" style="margin:5px;">修改</el-button>
					</template>
				</el-table-column>
				<el-table-column prop="imgRemarks" label="图片备注" width="200">
					<template slot-scope="scope">
						<div v-if="scope.row.appointInformation&&scope.row.appointInformation.imgRemarks">
							<div v-for="(item,index) in scope.row.appointInformation.imgRemarks.split(',')" :key="index"
								style="display: inline-block;margin: 3ox;">
								<el-popover placement="top-start" title="" trigger="hover">
									<img :src="item" width="40" height="40" style="margin:3px" slot="reference" />
									<img :src="item" width="200" height="200" style="margin:3px" />
								</el-popover>
							</div>
						</div>
					</template>
				</el-table-column>
				<el-table-column prop="code" label="确认码">
				</el-table-column> -->
				<!-- <el-table-column prop="effectiveTime" label="有效时间(分钟)">
				</el-table-column> -->
				<!-- <el-table-column prop="connectCount" label="总沟通次数">
				</el-table-column>
				<el-table-column prop="residueCount" label="剩余沟通次数">
				</el-table-column> -->
				
				<el-table-column prop="isVip" label="是否是会员订单" fixed="right">
					<template slot-scope="scope">
						<span style="color: #999;" v-if="scope.row.isVip==1">是</span>
						<span style="color: #999;" v-else>否</span>
					</template>
				</el-table-column>
				<el-table-column prop="openVip" label="本单是否开通会员" fixed="right">
					<template slot-scope="scope">
						<span style="color: #999;" v-if="scope.row.openVip==1">是</span>
						<span style="color: #999;" v-else>否</span>
					</template>
				</el-table-column>
				<el-table-column prop="isEvaluate" label="是否已评价" fixed="right">
					<template slot-scope="scope">
						<span style="color: #999;" v-if="scope.row.isEvaluate==1">是</span>
						<span style="color: #999;" v-else>否</span>
					</template>
				</el-table-column>
				<el-table-column prop="indentStatus" label="订单状态" fixed="right">
					<template slot-scope="scope">
						<span style="color: #f56c6c;" v-if="scope.row.indentStatus==0">待支付</span>
						<span style="color: #E87D0D;" v-if="scope.row.indentStatus==1">待接单</span>
						<span style="color: #009900;" v-if="scope.row.indentStatus==2">问诊中</span>
						<span style="color: #999;" v-if="scope.row.indentStatus==3">已完成</span>
						<span style="color: #999;" v-if="scope.row.indentStatus==4">已取消</span>
					</template>
				</el-table-column>
				<el-table-column prop="payTime" label="支付时间">
				</el-table-column>
				<el-table-column prop="createTime" label="创建时间" width="160">
				</el-table-column>
				<el-table-column prop="createTime" fixed="right" label="操作" width="200">
					<template slot-scope="scope">
						<el-button size="mini" type="primary" v-if="scope.row.indentStatus === 1||scope.row.indentStatus === 2"
							:disabled="!isAuth('orderCenter:wancheng')" @click="wancheng(scope.row)"
							style="margin: 3px;">完成</el-button>
						<!-- <el-button size="mini" type="warning" v-if="scope.row.indentStatus == 1" plain
							:disabled="!isAuth('orderCenter:nojorder')" @click="qvxiao(scope.row.indentId,'取消接单')"
							style="margin: 3px;">取消接单</el-button> -->
						<!-- <el-button size="mini" type="primary" v-if="scope.row.indentStatus === 1"
							:disabled="!isAuth('orderCenter:wancheng')" @click="zhuandan(scope.row)"
							style="margin: 3px;">转单</el-button> -->
						<el-button size="mini" type="warning" v-if="scope.row.indentStatus != 0&&scope.row.indentStatus != 4&&scope.row.indentStatus != 3" plain
							:disabled="!isAuth('orderCenter:noorder')" @click="qvxiao(scope.row.indentId,'取消订单')"
							style="margin: 3px;">取消订单</el-button>
						<!-- <el-button size="mini" type="primary" plain
							v-if="scope.row.indentStatus === 1||scope.row.indentStatus === 2||scope.row.indentStatus === 3"
							:disabled="!isAuth('orderCenter:tuikuan')" @click="tuikuanBtn(scope.row,0)"
							style="margin: 3px;">全部退款</el-button> -->
						<!-- <el-button size="mini" type="primary" v-if="scope.row.indentStatus === 1"
							:disabled="!isAuth('orderCenter:wancheng')" @click="zhuandan(scope.row,'pd')"
							style="margin: 3px;">派单</el-button> -->
						<!-- <el-button size="mini" type="warning"
							v-if="scope.row.indentStatus === 1||scope.row.indentStatus === 2||scope.row.indentStatus === 3"
							:disabled="!isAuth('orderCenter:tuikuan')" @click="tuikuanBtn2(scope.row)"
							style="margin: 3px;">部分退款</el-button> -->
						<!-- <el-button size="mini" type="danger" :disabled="!isAuth('orderCenter:delete')"
							@click="deletes(scope.row)" style="margin: 3px;">删除</el-button> -->
						<el-button size="mini" type="primary" @click="chufangBtn(scope.row)"  v-if="scope.row.indentStatus==2||scope.row.indentStatus==3"
							style="margin: 3px;">查看处方</el-button>
					</template>
				</el-table-column>
			</el-table>
					<div class="nf-order-center-summary" v-if="totalMoney || zhiRateZong || feiRateZong || pingRateZong">
						<div class="nf-kpi-grid">
							<div class="nf-kpi-card" v-if="totalMoney">
								<div class="nf-kpi-card__label">本页累计交易统计</div>
								<div class="nf-kpi-card__value text_color"><span>{{totalMoney}}</span>元</div>
							</div>
							<div class="nf-kpi-card" v-if="zhiRateZong">
								<div class="nf-kpi-card__label">本页累计上级佣金统计</div>
								<div class="nf-kpi-card__value text_color"><span>{{zhiRateZong}}</span>元</div>
							</div>
							<div class="nf-kpi-card" v-if="feiRateZong">
								<div class="nf-kpi-card__label">本页累计上上级佣金统计</div>
								<div class="nf-kpi-card__value text_color"><span>{{feiRateZong}}</span>元</div>
							</div>
							<div class="nf-kpi-card" v-if="pingRateZong">
								<div class="nf-kpi-card__label">本页累计平台金额统计</div>
								<div class="nf-kpi-card__value text_color"><span>{{pingRateZong}}</span>元</div>
							</div>
						</div>
					</div>
					<div class="nf-table-card__pager">
						<el-pagination @size-change="handleSizeChange" @current-change="handleCurrentChange"
							:page-sizes="[10, 20, 30, 40]" :page-size="limit" :current-page="page"
							layout="total,sizes, prev, pager, next,jumper" :total="tableData.total">
						</el-pagination>
					</div>
				</div>
			</el-tab-pane>
		</el-tabs>

		<!-- 医生列表 -->
		<el-dialog title="医生列表" :visible.sync="dialogFormVisible" center width="80%">
			<div style="position: relative;display: inline-block;margin: 5px;">
				<span>用户昵称：</span>
				<el-input style="width: 200px;" @keydown.enter.native="selectU" placeholder="请输入用户昵称"
					v-model="userNameT">
				</el-input>&nbsp;&nbsp;
			</div>
			<div style="position: relative;display: inline-block;margin: 5px;">
				<span>真实姓名：</span>
				<el-input style="width: 200px;" @keydown.enter.native="selectU" placeholder="请输入真实姓名"
					v-model="campus">
				</el-input>&nbsp;&nbsp;
			</div>
			<div style="position: relative;display: inline-block;margin: 5px;">
				<span>电话：</span>
				<el-input style="width: 200px;" @keydown.enter.native="selectU" placeholder="请输入电话" v-model="phone">
				</el-input>&nbsp;&nbsp;
			</div>
			
			
			<div style="display: inline-block;">
				<el-button style="margin-left:15px;" size="mini" type="primary" icon="document" @click="selectU">查询
				</el-button>
				<el-button style="margin-left:15px;" size="mini" type="primary" icon="document" @click="cleansU">重置
				</el-button>
			</div>
			<el-table v-loading="tableDataLoadingU" :data="userData.records">
				<el-table-column prop="userId" label="编号" width="80">
				</el-table-column>
				<el-table-column prop="title" label="职称" width="160">
				</el-table-column>
				<el-table-column prop="userName" label="用户昵称" width="140" fixed="left">
					<template slot-scope="scope">
						<span style="color: #008000;cursor: pointer;"
							@click="updates(scope.row.userId)">{{scope.row.userName ? scope.row.userName : '未绑定'}}</span>
					</template>
				</el-table-column>
				<el-table-column prop="realName" label="真实姓名" width="100" fixed="left">
					<template slot-scope="scope">
						<span style="color: #008000;cursor: pointer;"
							@click="updates(scope.row.userId)">{{scope.row.realName ? scope.row.realName : '未绑定'}}</span>
						</el-button>
					</template>
				</el-table-column>
				<el-table-column prop="realAvatar" label="真实头像" width="100">
					<template slot-scope="scope">
						<div v-if="scope.row.realAvatar == null || scope.row.realAvatar == ''">
							暂无图片
						</div>
						<div v-if="scope.row.realAvatar" style="display:flex;flex-wrap: wrap;">
							<el-popover placement="top-start" title="" trigger="hover">
								<img style="width: 50px; height: 50px" :src="scope.row.realAvatar" alt="" slot="reference">
								<img style="width: 200px; height: auto" :src="scope.row.realAvatar" alt="">
							</el-popover>
						</div>
					</template>
				</el-table-column>
				<el-table-column prop="phone" label="电话" width="150">
				</el-table-column>
				<el-table-column prop="sex" label="性别" width="80">
					<template slot-scope="scope">
						<span v-if="scope.row.sex==1">男</span>
						<span v-if="scope.row.sex==2">女</span>
					</template>
				</el-table-column>
				<el-table-column prop="hospitalName" label="医院名称">
				</el-table-column>
				<el-table-column prop="departmentName" label="科室名称">
				</el-table-column>
				<el-table-column prop="certificateNumber" label="医师执业证书编号" width="140">
				</el-table-column>
				<el-table-column prop="certificateImage" label="执业证书图片" width="160">
					<template slot-scope="scope">
						<div style="display:flex;flex-wrap: wrap;" v-if="scope.row.certificateImage">
							<div v-for="(item,index) in scope.row.certificateImage.split(',')" :key="index">
								<el-popover placement="top-start" title="" trigger="hover">
									<img style="width: 50px; height: 50px;margin:3px;" :src="item" alt="" slot="reference">
									<img style="width: 200px; height: auto" :src="item" alt="">
								</el-popover>
							</div>
						</div>
					</template>
				</el-table-column>
				<el-table-column prop="imageTextMoney" label="图文咨询价格/次(0表示不接受)">
				</el-table-column>
				<el-table-column prop="phoneMoney" label="电话咨询价格/次(0表示不接受)">
				</el-table-column>
				<el-table-column prop="selfIntroduction" label="自我介绍" width="200">
				</el-table-column>
				<!-- <el-table-column prop="workStatus" label="接单状态">
					<template slot-scope="scope">
						<span style="color: #008000;" v-if="scope.row.workStatus==0">空闲</span>
						<span style="color: #DD0000;" v-else>忙碌</span>
					</template>
				</el-table-column> -->
				<el-table-column prop="createTime" label="创建时间" width="180">
				</el-table-column>
				<el-table-column label="操作" prop="id" width="100" fixed='right' align="center">
					<template slot-scope="scope">
						<el-button size="mini" type="primary" @click="userBtns(scope.row)">确认
						</el-button>
					</template>
				</el-table-column>
			</el-table>
			<div style="text-align: center;margin-top: 10px;">
				<el-pagination @size-change="handleSizeChangeU" @current-change="handleCurrentChangeU"
					:page-sizes="[10, 20, 30, 40]" :page-size="limit1" :current-page="page1"
					layout="total,sizes, prev, pager, next,jumper" :total="userData.total">
				</el-pagination>
			</div>
		</el-dialog>
		<!-- 信息详情 -->
		<el-dialog :title="titles" :visible.sync="dialogFormVisibleDel" center width="80%">
			<el-row>
				<el-col :span="8" class="cards">
					<div class="box">
						<div class="box_num">
							<div class="box_color">姓名</div>
							<div class="text_color"><span style="cursor: pointer;color: #01c3c5;"
									v-if="detaDatle"
									@click="updates(detaDatle.riderUserId)">{{detaDatle.realName}}</span>
							</div>
						</div>
					</div>
				</el-col>
				<el-col :span="8" class="cards">
					<div class="box">
						<div class="box_num">
							<div class="box_color">性别</div>
							<div class="text_color"><span
									v-if="detaDatle">{{detaDatle.sex==1?'男':'女'}}</span></div>
						</div>
					</div>
				</el-col>
				<el-col :span="8" class="cards">
					<div class="box">
						<div class="box_num">
							<div class="box_color">年龄</div>
							<div class="text_color"><span
									v-if="detaDatle.age">{{detaDatle.age}}</span>
							</div>
						</div>
					</div>
				</el-col>
				<el-col :span="8" class="cards">
					<div class="box">
						<div class="box_num">
							<div class="box_color">病情描述</div>
							<div class="text_color"><span>{{detaDatle.describeRemark?detaDatle.describeRemark:'-'}}</span>
							</div>
						</div>
					</div>
				</el-col>
				<el-col :span="8" class="cards">
					<div class="box">
						<div class="box_num">
							<div class="box_color">历史报告图片</div>
							<div class="text_color">
								<div v-if="detaDatle.describeImg">
									<div v-for="(item,index) in detaDatle.describeImg.split(',')" :key="index"
										style="display: inline-block;margin: 3ox;">
										<el-popover placement="top-start" title="" trigger="hover">
											<img :src="item" width="40" height="40" style="margin:3px" slot="reference" />
											<img :src="item" width="200" height="200" style="margin:3px" />
										</el-popover>
									</div>
								</div>
								<div v-else> - </div>
								
								
							</div>
						</div>
					</div>
				</el-col>
				<el-col :span="8" class="cards">
					<div class="box">
						<div class="box_num">
							<div class="box_color">预约时间</div>
							<div class="text_color"><span>{{detaDatle.hopeDateTime?detaDatle.hopeDateTime:'-'}}</span>
							</div>
						</div>
					</div>
				</el-col>
				<!-- <el-col :span="8" class="cards">
					<div class="box">
						<div class="box_num">
							<div class="box_color">护理天数</div>
							<div class="text_color"><span>{{detaDatle.serviceNum?detaDatle.serviceNum:'-'}}</span></div>
						</div>
					</div>
				</el-col>
				<el-col :span="8" class="cards">
					<div class="box">
						<div class="box_num">
							<div class="box_color">备注</div>
							<div class="text_color"><span>{{detaDatle.remarks?detaDatle.remarks:'-'}}</span></div>
						</div>
					</div>
				</el-col> -->
			</el-row>
		</el-dialog>
		<!-- 修改备注时间 -->
		<el-dialog title="修改备注时间" :visible.sync="dialogFormVisibleBz" center>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">预约时间：</span>
				<el-date-picker style="width: 50%;" v-model="serveTime" align="right" type="datetime"
					format="yyyy-MM-dd HH:mm" value-format="yyyy-MM-dd HH:mm" placeholder="选择开始时间">
				</el-date-picker>&nbsp;&nbsp;&nbsp;
			</div>
			<div style="margin-bottom: 10px;">
				<span
					style="width: 200px;display: inline-block;text-align: right;position: relative;top: -70px;">备注：</span>
				<el-input style="width:50%;" v-model="content" type="textarea" :rows="4" placeholder="请输入备注">
				</el-input>
			</div>
			<div slot="footer" class="dialog-footer">
				<el-button @click="dialogFormVisibleBz = false">取 消</el-button>
				<el-button type="primary" @click="replyNoticeTo()">确 定</el-button>
			</div>
		</el-dialog>
		<!-- 部分退款 -->
		<el-dialog title="部分退款" :visible.sync="dialogFormVisibleTk" center>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">退款金额：</span>
				<el-input style="width:50%;" v-model="content" type="number" min="0" placeholder="请输入退款金额">
				</el-input></br>
				<span style="color: red;margin-left: 200px;">* 当前订单支付金额为：{{datasD.payMoney}}</span>
			</div>
			<div slot="footer" class="dialog-footer">
				<el-button @click="dialogFormVisibleTk = false">取 消</el-button>
				<el-button type="primary" @click="replyNoticeToTk()">确 定</el-button>
			</div>
		</el-dialog>
		<!-- 处方列表 -->
		<el-dialog title="处方列表" :visible.sync="dialogFormVisibleCf" center width="80%">
			<el-row>
				<el-col :span="8" class="cards">
					<div class="box">
						<div class="box_num">
							<div class="box_color">患者</div>
							<div class="text_color">
								<span style="cursor: pointer;color: #01c3c5;" v-if="chufangData.sufferName">{{chufangData.sufferName}}</span>
							</div>
						</div>
					</div>
				</el-col>
				<el-col :span="8" class="cards">
					<div class="box">
						<div class="box_num">
							<div class="box_color">年龄</div>
							<div class="text_color"><span
									v-if="chufangData.sufferAge">{{chufangData.sufferAge}}</span>
							</div>
						</div>
					</div>
				</el-col>
				<el-col :span="8" class="cards">
					<div class="box">
						<div class="box_num">
							<div class="box_color">性别</div>
							<div class="text_color"><span
									v-if="chufangData.sufferSex">{{chufangData.sufferSex==1?'男':'女'}}</span></div>
						</div>
					</div>
				</el-col>
				<el-col :span="8" class="cards">
					<div class="box">
						<div class="box_num">
							<div class="box_color">诊断</div>
							<div class="text_color"><span v-if="chufangData.remark">{{chufangData.remark?chufangData.remark:'-'}}</span>
							</div>
						</div>
					</div>
				</el-col>
			</el-row>
			<el-table v-loading="tableDataLoadingU" :data="chufangData.prescriptionMedicineList">
				<el-table-column prop="id" label="编号" width="80">
				</el-table-column>
				<el-table-column prop="name" label="名称">
				</el-table-column>
				
				<el-table-column prop="goodsInfo" label="数量" width="150">
				</el-table-column>
				
				<el-table-column prop="medicineUsage" label="说明">
				</el-table-column>
			</el-table>
		</el-dialog>
	</div>
</template>

<script>
	export default {
		data() {
			return {
				limit: 10,
				page: 1,
				limit1: 10,
				page1: 1,
				state: 2,
				status: '',
				userNameX: '',
				userName: '',
				type: '',
				indentTypeT:'',
				indentStatusT:'',
				id: '',
				statesnum: [{
						value: '',
						label: '全部'
					},
					{
						value: 0,
						label: '待支付'
					},
					{
						value: 1,
						label: '待接单'
					},
					{
						value: 2,
						label: '问诊中'
					},
					{
						value: 3,
						label: '已完成'
					},
					{
						value: 4,
						label: '已取消'
					}
				],
				typeNum: [{
						value: '',
						label: '全部'
					},
					{
						value: 1,
						label: '图文'
					},
					{
						value: 2,
						label: '电话'
					},
					{
						value: 3,
						label: '语音'
					},
					{
						value: 4,
						label: '视频'
					},
				],

				activeName: 'first',
				tableDataLoading: false,
				tableDataLoadingU: false,
				dialogFormVisible1: false,
				dialogFormVisible2: false,
				dialogFormVisible: false,
				tableData: {},
				ordersNo: '',
				info: {
					stockDate: this.getNowTime(), //日期
				},
				info2: {
					stockDate2: this.getNowTime2(), //日期
				},
				startTime: '',
				endTime: '',
				userData: {},
				phone: '',
				campus: '',
				ordersId: '',
				pd: '',
				titles: '信息详情',
				dialogFormVisibleDel: false,
				detaDatle: {},
				datleIndex: 1,
				hospitalId: '',
				hospitalList: [],

				totalMoney: 0,
				rateZong: 0,
				zhiRateZong: 0,
				feiRateZong: 0,
				pingRateZong: 0,
				// 修改备注，时间
				dialogFormVisibleBz: false,
				ordersId: '',
				content: '',
				serveTime: '',
				dialogFormVisibleTk: false,
				datasD: {},
				ordersType: 1,
				sexU: '',
				sexNum: [{
						value: '',
						label: '全部'
					},
					{
						value: 1,
						label: '男'
					},
					{
						value: 2,
						label: '女'
					},
				],
				cityU: '',
				userNameT:'',
				hospitalNameT:'',
				departmentNameT:'',
				dialogFormVisibleCf:false,
				chufangData:{},
				
			}
		},
		methods: {
			//处理默认选中当前日期
			getNowTime() {
				var now = new Date()
				var year = now.getFullYear() //得到年份
				var month = now.getMonth() //得到月份
				var date = now.getDate() //得到日期
				month = month + 1
				month = month.toString().padStart(2, '0')
				date = date.toString().padStart(2, '0')
				var defaultDate = `${year}-${month}-${date}`
				return defaultDate
				this.$set(this.info, 'stockDate', defaultDate)
			},
			//处理默认选中当前日期
			getNowTime2() {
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
				this.limit = val;
				this.dataSelect()
			},
			handleCurrentChange(val) {
				this.page = val;
				this.dataSelect()
			},
			handleSizeChangeU(val) {
				this.limit1 = val;
				this.dataSelectUser()()
			},
			handleCurrentChangeU(val) {
				this.page1 = val;
				this.dataSelectUser()
			},
			handleClick(tab, event) {
				if (tab._props.label == '订单中心') {
					this.page = 1
					this.limit = 10
					this.dataSelect()
				}
			},

			// 获取数据列表
			dataSelect() {
				this.totalMoney = 0
				this.rateZong = 0
				this.zhiRateZong = 0
				this.feiRateZong = 0
				this.pingRateZong = 0
				this.tableDataLoading = true
				var endTime = this.endTime
				if (this.endTime != '') {
					endTime = this.endTime + " 23:59:59"
				}
				this.$http({
					url: this.$http.adornUrl('admin/indent/getAdminIndentList'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'limit': this.limit,
						'indentType': this.indentTypeT,
						'doctorName': this.userNameX,
						'indentStatus': this.indentStatusT,
						'indentNumber': this.ordersNo,
						'startTime': this.startTime,
						'endTime': endTime,
						'hospitalId': this.hospitalId,
						'userName': this.userName
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					let returnData = data.data;
					if(data.data){
						this.tableData = returnData
						this.tableData.records.map(item => {
							item.goodsPriceZ = 0
							this.totalMoney = this.totalMoney + item.indentMoney
						
							// this.rateZong = this.rateZong + Number(item.rate)
							this.zhiRateZong = this.zhiRateZong + Number(item.userScaleMoney)
							this.feiRateZong = this.feiRateZong + Number(item.userTwoMoney)
							this.pingRateZong = this.pingRateZong + Number(item.platformMoney)
						
						
						
						})
						this.totalMoney = this.totalMoney.toFixed(2)
						// this.rateZong = this.rateZong.toFixed(2)
						this.zhiRateZong = this.zhiRateZong.toFixed(2)
						this.feiRateZong = this.feiRateZong.toFixed(2)
						this.pingRateZong = this.pingRateZong.toFixed(2)
					}else{
						this.tableData.records = []
					}
					
				})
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
			// 查询
			select() {
				this.page = 1
				this.limit = 10
				this.dataSelect()
			},
			// 重置
			cleans() {
				this.userName = ''
				this.indentStatusT = ''
				this.indentTypeT = ''
				this.ordersNo = ''
				this.startTime = ''
				this.endTime = ''
				this.hospitalId = ''
				this.userNameX = ''
				this.page = 1
				this.dataSelect()
			},
			// select选择事件
			animeDat(state) {
				this.page = 1
				this.dataSelect()
			},
			// 删除订单
			deletes(row) {
				let delid = row.indentId
				this.$confirm(`确定删除此条信息?`, '提示', {
					confirmButtonText: '确定',
					cancelButtonText: '取消',
					type: 'warning'
				}).then(() => {
					this.$http({
						url: this.$http.adornUrl(`orders/deleteOrders?id=${delid}`),
						method: 'post',
						params: this.$http.adornParams({})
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
								type: 'error',
								duration: 1500,
								onClose: () => {}
							})
						}

					})
				})
			},
			// 退款
			tuikuanBtn(row, index) {
				if (index === 0) {
					this.content = ''
				}
				let delid = row.indentId
				this.$confirm(`确定要进行退款操作?`, '提示', {
					confirmButtonText: '确定',
					cancelButtonText: '取消',
					type: 'warning'
				}).then(() => {
					this.$http({
						url: this.$http.adornUrl(`orders/cancelOrder?id=${row.indentId}&status=3`),
						method: 'get',
						params: this.$http.adornParams({
							'refundMoney': this.content
						})
					}).then(({
						data
					}) => {
						if (data.code == 0) {
							this.$message({
								message: '操作成功',
								type: 'success',
								duration: 1500,
								onClose: () => {
									this.dialogFormVisibleTk = false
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
				})
			},
			// 部分退款
			tuikuanBtn2(row) {
				this.content = ''
				this.datasD = row
				this.dialogFormVisibleTk = true
			},
			// 退款
			replyNoticeToTk() {

				if (this.content === '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '退款金额不能为空',
						type: 'warning'
					});
					return
				}
				this.content = Number(this.content)
				if (this.content == 0) {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '退款金额不能小于0或者等于0',
						type: 'warning'
					});
					return
				}
				if (this.content < 0) {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '退款金额不能小于0或者等于0',
						type: 'warning'
					});
					return
				}

				if (this.content > this.datasD.payMoney) {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '退款金额不能大于支付金额',
						type: 'warning'
					});
					return
				} else {
					this.tuikuanBtn(this.datasD, 1)
				}

			},

			//取消订单/取消接单
			qvxiao(id, name) {
				let status = ''
				if (name = '取消订单') {
					status = 3
				} else {
					status = 4
				}
				this.$confirm('是否确认' + name + '?', '提示', {
					confirmButtonText: '确定',
					cancelButtonText: '取消',
					type: 'warning'
				}).then(() => {
					this.$http({
						url: this.$http.adornUrl('admin/indent/cancelIndent'),
						method: 'post',
						params: this.$http.adornParams({
							'indentId': id
						})
					}).then(({
						data
					}) => {
						if (data.code == 0) {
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
				})
			},
			// 餐品完成
			wancheng(row) {
				this.$confirm(`是否确认完成订单?`, '提示', {
					confirmButtonText: '确定',
					cancelButtonText: '取消',
					type: 'warning'
				}).then(() => {
					this.$http({
						url: this.$http.adornUrl(`orders/cancelOrder?id=${row.indentId}&status=2`),
						method: 'get',
						params: this.$http.adornData({})
					}).then(({
						data
					}) => {
						if (data.code == 0) {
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
				})
			},
			// 导出
			exportBtn() {
				var endTime = this.endTime
				if (this.endTime != '') {
					endTime = this.endTime + " 23:59:59"
				}
				this.$http({
					url: this.$http.adornUrl('orders/ordersListExcel'),
					method: 'get',
					responseType: 'blob',
					params: this.$http.adornParams({
						// 'page': page,
						// 'size': this.size,
						'type': this.type,
						'name': this.userName,
						'status': this.status,
						'ordersNo': this.ordersNo,
						'startTime': this.startTime,
						'endTime': endTime,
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
						elink.download = '订单列表.xlsx'
						elink.style.display = 'none'
						elink.href = url
						document.body.appendChild(elink)
						elink.click()
						document.body.removeChild(elink)
					}
				})
			},
			// 转单弹框
			zhuandan(row, pd) {
				this.ordersId = row.indentId
				this.ordersType = row.ordersType
				if (pd) {
					this.pd = pd
				} else {
					this.pd = ''
				}
				this.page1 = 1
				this.campus = ''
				this.phone = ''
				this.userNameT = ''
				this.dataSelectUser()
				this.dialogFormVisible = true
			},
			// 确认选择
			userBtns(row) {
				let url = ''
				if (this.pd) {
					url = 'orders/distributionOrder'
				} else {
					url = 'orders/giveOrdersUser'
				}
				this.$http({
					url: this.$http.adornUrl(url),
					method: 'post',
					params: this.$http.adornParams({
						'userId': row.userId,
						'orderId': this.ordersId,
					})
				}).then(({
					data
				}) => {
					if (data.code == 0) {
						this.$message({
							message: '操作成功',
							type: 'success',
							duration: 1500,
							onClose: () => {
								this.dataSelect()
								this.dialogFormVisible = false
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
			// 获取数据列表
			dataSelectUser() {
				this.tableDataLoadingU = true
				 
				this.$http({
					url: this.$http.adornUrl('admin/userCertification/getUserCertificationList'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page1,
						'limit': this.limit1,
						'status': 1,
						'userName': this.userNameT,
						'realName': this.campus,
						'phone': this.phone,
						'hospitalName': this.hospitalNameT,
						'departmentName': this.departmentNameT,
						
					
					})
				}).then(({
					data
				}) => {
					this.tableDataLoadingU = false
					let returnData = data.data
					if(data.data){
						this.userData = returnData
					}else{
						this.userData.records = []
					}
					
				})
			},
			// 查询
			selectU() {
				this.page = 1
				this.dataSelectUser()
			},
			// 重置
			cleansU() {
				this.page1 = 1
				this.campus = ''
				this.phone = ''
				this.userNameT = ''
				this.dataSelectUser()
			},
			dataDel(row, index) {
				console.log(row)
				// if(index==1){
				// 	this.titles = '快递员信息'
				// }
				// if(index==2){
				// 	this.titles = '寄件人信息'
				// }
				// if(index==3){
				// 	this.titles = '收件人信息'
				// }
				// if(index==4){
				// 	this.titles = '申诉信息'
				// }
				// if(index==5){
				// 	this.titles = '物品信息'
				// }
				// if(index==6){
				this.titles = '就诊信息'
				// }
				this.datleIndex = index
				this.detaDatle = row
				this.dialogFormVisibleDel = true
			},
			// 医院列表
			dataSelectHospitalList() {
				this.$http({
					url: this.$http.adornUrl('admin/hospital/getHospitalList'),
					method: 'get',
					params: this.$http.adornParams({
						// 'province': this.province,
						// 'city': this.city,
						// 'district': this.district
					})
				}).then(({
					data
				}) => {
					if(data.data){
						this.hospitalList = data.data.records
					}else{
						this.hospitalList = []
					}
					
					console.log(data, '```````', this.hospitalList)

				})
			},
			// 修改备注、时间
			updateBz(row) {
				this.ordersId = row.indentId
				this.serveTime = row.hopeDateTime
				this.content = row.remarks
				this.dialogFormVisibleBz = true
			},
			// 修改
			replyNoticeTo() {

				this.$http({
					url: this.$http.adornUrl('admin/Information/updateInformation'),
					method: 'post',
					params: this.$http.adornParams({
						// data: this.$http.adornData({
						'ordersId': this.ordersId,
						'hopeTime': this.serveTime,
						'remarks': this.content,
					})
				}).then(({
					data
				}) => {
					if (data.code == 0) {
						this.$message({
							message: '修改成功',
							type: 'success',
							duration: 1500,
							onClose: () => {
								this.dataSelect()
							}
						})
						this.dialogFormVisibleBz = false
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
			// 查看处方
			chufangBtn(row){
				this.ordersId = row.indentId
				
				this.dataSelectCf()
				this.dialogFormVisibleCf = true
			},
			// 获取数据列表
			dataSelectCf() {
				this.tableDataLoadingU = true
				this.chufangData = {}
				this.$http({
					url: this.$http.adornUrl('admin/prescription/getInfoByIndentId'),
					method: 'get',
					params: this.$http.adornParams({
						'indentId': this.ordersId,
					})
				}).then(({
					data
				}) => {
					this.tableDataLoadingU = false
					if(data.data.prescriptionMedicineList&&data.data.prescriptionMedicineList.length>0){
						for (var i in data.data.prescriptionMedicineList) {
							var a = data.data.prescriptionMedicineList[i].goodsInfo.toString()
							var b = JSON.parse(a)
							data.data.prescriptionMedicineList[i].goodsInfo = b.number
							console.log('key', b)
						}
					}
					
					let returnData = data.data
					if(data.data){
						
						this.chufangData = returnData
					}
					
					
					
				})
			},
		},
		mounted() {
			if (this.$route.query.hospitalId) {
				this.hospitalId = Number(this.$route.query.hospitalId)
			} else {
				this.hospitalId = ''
			}
			this.dataSelect()
			this.dataSelectHospitalList()
		}
	};
</script>

<style scoped>
.nf-order-center-page {
	overflow-x: hidden;
}

.nf-order-center-tabs >>> .el-tabs__header {
	margin-bottom: 0;
}

.nf-order-center-filter__body {
	display: flex;
	align-items: flex-end;
	justify-content: space-between;
	flex-wrap: wrap;
	gap: 12px;
}

.nf-order-center-filter__fields {
	display: flex;
	flex-wrap: wrap;
	align-items: center;
	gap: 12px 16px;
}

.nf-order-center-filter__item {
	display: flex;
	align-items: center;
}

.nf-order-center-filter__label {
	font-size: 13px;
	color: #606266;
	white-space: nowrap;
	margin-right: 8px;
}

.nf-order-center-filter__input {
	width: 160px;
}

.nf-order-center-filter__actions {
	display: flex;
	align-items: center;
	gap: 8px;
	flex-shrink: 0;
	flex-wrap: wrap;
}

.nf-order-center-filter__tip {
	margin: 10px 0 0;
	font-size: 12px;
	color: #E6A23C;
	line-height: 1.5;
}

.nf-order-center-summary {
	padding-top: 12px;
	margin-top: 8px;
	border-top: 1px solid #E8EAED;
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

.text_color {
	color: #01c3c5;
}

.text_color span {
	margin-right: 5px;
}

.box {
	padding: 44px;
	border: 1px solid #eee;
	margin: 15px 10px;
}

.box_num {
	font-size: 14px;
	color: #01c3c5;
}

.box_num .box_color {
	color: #333;
	font-size: 14px;
	margin-bottom: 15px;
}

.box_num div span {
	font-size: 20px;
	margin-left: 5px;
}
</style>