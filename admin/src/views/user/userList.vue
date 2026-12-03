<template>
	<div class="nf-page nf-userlist-page">
		<!-- hero：badge + 标题 + 说明 + 底细条 -->
		<div class="nf-page-hero">
			<span class="nf-page-hero__badge">用户 / 权限</span>
			<h2 class="nf-page-hero__title">用户列表</h2>
			<p class="nf-page-hero__desc">管理全部、普通、会员、医生与推广员用户，支持多条件筛选、状态切换、佣金比例调整与 Excel 导出</p>
		</div>

		<!-- 筛选白卡 -->
		<div class="nf-filter-card nf-userlist-filter">
			<div class="nf-filter-card__head">
				<i class="el-icon-search"></i>筛选查询
			</div>
			<div class="nf-userlist-filter__body">
				<div class="nf-userlist-filter__fields">
					<div class="nf-userlist-filter__item">
						<span class="nf-userlist-filter__label">手机号：</span>
						<el-input class="nf-userlist-filter__input" @keydown.enter.native="select" clearable
							placeholder="请输入手机号" v-model="phone"></el-input>
					</div>
					<div class="nf-userlist-filter__item">
						<span class="nf-userlist-filter__label">昵称：</span>
						<el-input class="nf-userlist-filter__input" @keydown.enter.native="select" clearable
							placeholder="请输入昵称" v-model="campus"></el-input>
					</div>
					<div class="nf-userlist-filter__item">
						<span class="nf-userlist-filter__label">邀请码：</span>
						<el-input class="nf-userlist-filter__input" @keydown.enter.native="select" clearable
							placeholder="请输入邀请码" v-model="invitationCode"></el-input>
					</div>
					<div class="nf-userlist-filter__item">
						<span class="nf-userlist-filter__label">邀请人邀请码：</span>
						<el-input class="nf-userlist-filter__input" @keydown.enter.native="select" clearable
							placeholder="请输入邀请人邀请码" v-model="inviterCode"></el-input>
					</div>
					<div class="nf-userlist-filter__item">
						<span class="nf-userlist-filter__label">开始时间：</span>
						<el-date-picker class="nf-userlist-filter__input nf-userlist-filter__input--date"
							v-model="startTime" align="right" type="date" format="yyyy-MM-dd"
							value-format="yyyy-MM-dd" placeholder="选择开始时间">
						</el-date-picker>
					</div>
					<div class="nf-userlist-filter__item">
						<span class="nf-userlist-filter__label">截止时间：</span>
						<el-date-picker class="nf-userlist-filter__input nf-userlist-filter__input--date"
							v-model="endTime" align="right" type="date" format="yyyy-MM-dd"
							value-format="yyyy-MM-dd" placeholder="选择截止时间">
						</el-date-picker>
					</div>
				</div>
				<div class="nf-userlist-filter__actions">
					<el-button type="primary" size="small" icon="el-icon-search" @click="select">查询</el-button>
					<el-button type="primary" size="small" icon="el-icon-refresh-left" @click="cleans">重置</el-button>
					<el-button type="warning" size="small" icon="el-icon-download" @click="exportBtn">导出Excel</el-button>
				</div>
			</div>
		</div>

		<!-- tabs 零 margin -->
		<el-tabs v-model="activeName" @tab-click="handleClick" class="nf-userlist-tabs">
			<el-tab-pane label="全部用户" name="first">
				<!-- 表格白卡 -->
				<div class="nf-table-card">
				<el-table v-loading="tableDataLoading" :data="tableData.list" stripe>
					<el-table-column prop="userId" label="编号" width="80" fixed="left"></el-table-column>
					<el-table-column fixed prop="userName" label="昵称" width="150">
						<template slot-scope="scope">
							<span style="color: #f56c6c;">{{ scope.row.userName ? scope.row.userName : '未绑定' }}</span>
						</template>
					</el-table-column>
					<el-table-column prop="sex" label="性别">
						<template slot-scope="scope">
							<span v-if="scope.row.sex==1">男</span>
							<span v-else-if="scope.row.sex==2">女</span>
							<span v-else>未设置</span>
						</template>
					</el-table-column>
					<el-table-column label="图像">
						<template slot-scope="scope">
							<div class="nf-avatar-cell">
								<img v-if="scope.row.avatar==null" src="~@/assets/img/avatar.png" alt="" width="40"
									height="40">
								<img v-else :src="scope.row.avatar" alt="" width="40" height="40">
							</div>
						</template>
					</el-table-column>
					<el-table-column prop="phone" label="手机号">
						<template slot-scope="scope">
							<el-button size="mini" class="nf-link-btn" type="primary"
								:disabled="!isAuth('userList:details')" @click="updates(scope.row)">
								{{ scope.row.phone ? scope.row.phone : '未绑定' }}
							</el-button>
						</template>
					</el-table-column>
					<!-- <el-table-column prop="phone" label="用户类型">
						<template slot-scope="scope">
							<span v-if=" scope.row.isAuthentication==1">个人认证</span>
							<span v-else-if=" scope.row.isAuthentication==2">企业认证</span>
							<span v-else-if=" scope.row.isAuthentication==3">个人企业认证</span>
							<span v-else>普通用户</span>
						</template>
					</el-table-column> -->
					
					<!-- <el-table-column prop="creditScore" label="信用分"></el-table-column> -->
					<el-table-column prop="invitationCode" label="邀请码"></el-table-column>
					<el-table-column label="邀请人邀请码">
						<template slot-scope="scope">
							<!-- <span style="color: #01c3c5;cursor: pointer;"
								@click="updates2(scope.row)">{{ scope.row.inviterCode ? scope.row.inviterCode : '未绑定' }}</span> -->
								<el-button size="mini" class="nf-link-btn" type="primary"
									:disabled="!isAuth('userList:details')" @click="updates2(scope.row)">
									{{ scope.row.inviterCode ? scope.row.inviterCode : '未绑定' }}
								</el-button>
						</template>
					</el-table-column>
					<el-table-column prop="zhiFuBaoName" label="是否实名">
						<template slot-scope="scope">
							<span v-if="scope.row.isAuthentication==1">是</span>
							<span v-else>否</span>
						</template>
					</el-table-column>
					<!-- <el-table-column prop="isVip" label="是否是会员" fixed="right">
						<template slot-scope="scope">
							<span style="color: #999;" v-if="scope.row.isVip==1">是</span>
							<span style="color: #999;" v-else>否</span>
						</template>
					</el-table-column> -->
					<el-table-column prop="wxImg" label="收款二维码" width="150">
						<template slot-scope="scope">
							<div v-if="scope.row.wxImg == null || scope.row.wxImg == ''">
								暂无收款二维码
							</div>
							<div v-else style="display:flex;flex-wrap: wrap;">
								<div style="margin: 2px;">
									<el-popover placement="top-start" title="" trigger="hover">
										<img style="width: 50px; height: 50px" :src="scope.row.wxImg" alt=""
											slot="reference">
										<img style="width: 300px; height: 300px" :src="scope.row.wxImg" alt="">
									</el-popover>
								</div>
							</div>
						</template>
					</el-table-column>
					<el-table-column prop="zhiFuBaoName" label="支付宝名称">
						<template slot-scope="scope">
							<span>{{ scope.row.zhiFuBaoName ? scope.row.zhiFuBaoName : '未绑定' }}</span>
						</template>
					</el-table-column>
					<el-table-column prop="zhiFuBao" label="支付宝账号">
						<template slot-scope="scope">
							<span>{{ scope.row.zhiFuBao ? scope.row.zhiFuBao : '未绑定' }}</span>
						</template>
					</el-table-column>
					<el-table-column prop="rate" label="医生佣金比例" width="150">
						<template slot-scope="scope">
							<span>{{scope.row.rate?scope.row.rate:'0'}}</span>
							<el-button size="mini" class="nf-text-btn" :disabled="!isAuth('userList:updatebl')"
								@click="xiugai(scope.row,'rate')">
								修改</el-button>
						</template>
					</el-table-column>
					<el-table-column prop="zhiRate" label="推广员佣金比例" width="150">
						<template slot-scope="scope">
							<span>{{scope.row.zhiRate?scope.row.zhiRate:'0'}}</span>
							<el-button size="mini" class="nf-text-btn" :disabled="!isAuth('userList:updatebl')"
								@click="xiugai(scope.row,'zhiRate')">修改</el-button>
						</template>
					</el-table-column>
					<!-- <el-table-column prop="feiRate" label="二级推广员佣金比例" width="150">
						<template slot-scope="scope">
							<span>{{scope.row.feiRate?scope.row.feiRate:'0'}}</span>
							<el-button size="mini" class="nf-text-btn" :disabled="!isAuth('userList:updatebl')"
								@click="xiugai(scope.row,'feiRate')">修改</el-button>
						</template>
					</el-table-column> -->
					<el-table-column prop="vipExpireTime" label="会员到期时间" width="160"></el-table-column>
					<el-table-column prop="createTime" label="创建时间" width="160"></el-table-column>
					<el-table-column prop="state " label="状态">
						<template slot-scope="scope">
							<el-switch v-model="scope.row.status" @change="change(scope.row.status,scope.row.userId)"
								:active-value="openValue" :disabled="!isAuth('userList:delete')"
								:inactive-value="closeValue" active-color="#13ce66" inactive-color="#ff4949">
							</el-switch>
						</template>
					</el-table-column>
					<el-table-column fixed="right" label="操作" width="120">
						<template slot-scope="scope">
							
							<el-button size="mini" type="primary" :disabled="!isAuth('userList:details')" @click="updates(scope.row)">用户详情</el-button>
							<el-button size="mini" type="warning" @click="updateVip(scope.row)" :disabled="!isAuth('userList:update')" v-if="scope.row.isVip!=1">设置会员</el-button>
							<el-button size="mini" type="warning" @click="quxiaoVip(scope.row)" :disabled="!isAuth('userList:update')" v-if="scope.row.isVip==1" plain>取消会员</el-button>
							<el-button size="mini" type="danger" :disabled="!isAuth('userList:delete')"
								@click="deleteuser(scope.row)">删除用户</el-button>
							<!-- <el-button size = "mini" type = "danger" @click = "updates1(scope.row)">封号</el-button> -->
						</template>
					</el-table-column>
				</el-table>
				<div class="nf-table-card__pager">
					<el-pagination @size-change="handleSizeChange" @current-change="handleCurrentChange"
						:page-sizes="[10, 20, 30, 40, 50]" :page-size="limit" :current-page="page"
						layout="total,sizes, prev, pager, next,jumper" :total="tableData.totalCount">
					</el-pagination>
				</div>
				</div>
			</el-tab-pane>
			<el-tab-pane label="普通用户" name="second">
				<div class="nf-table-card">
				<el-table v-loading="tableDataLoading" :data="tableData.list" stripe>
					<el-table-column prop="userId" label="编号" width="80" fixed="left"></el-table-column>
					<el-table-column fixed prop="userName" label="昵称" width="150">
						<template slot-scope="scope">
							<span style="color: #f56c6c;">{{ scope.row.userName ? scope.row.userName : '未绑定' }}</span>
						</template>
					</el-table-column>
					<el-table-column prop="sex" label="性别">
						<template slot-scope="scope">
							<span v-if="scope.row.sex==1">男</span>
							<span v-else-if="scope.row.sex==2">女</span>
							<span v-else>未设置</span>
						</template>
					</el-table-column>
					<el-table-column label="图像">
						<template slot-scope="scope">
							<div class="nf-avatar-cell">
								<img v-if="scope.row.avatar==null" src="~@/assets/img/avatar.png" alt="" width="40"
									height="40">
								<img v-else :src="scope.row.avatar" alt="" width="40" height="40">
							</div>
						</template>
					</el-table-column>
					<el-table-column prop="phone" label="手机号">
						<template slot-scope="scope">
							<el-button size="mini" class="nf-link-btn" type="primary"
								:disabled="!isAuth('userList:details')" @click="updates(scope.row)">
								{{ scope.row.phone ? scope.row.phone : '未绑定' }}
							</el-button>
						</template>
					</el-table-column>
					<!-- <el-table-column prop="phone" label="用户类型">
						<template slot-scope="scope">
							<span v-if=" scope.row.isAuthentication==1">个人认证</span>
							<span v-else-if=" scope.row.isAuthentication==2">企业认证</span>
							<span v-else-if=" scope.row.isAuthentication==3">个人企业认证</span>
							<span v-else>普通用户</span>
						</template>
					</el-table-column> -->
					<!-- <el-table-column prop="creditScore" label="信用分"></el-table-column> -->
					<el-table-column prop="invitationCode" label="邀请码"></el-table-column>
					<el-table-column label="邀请人邀请码">
						<template slot-scope="scope">
							<!-- <span style="color: #01c3c5;cursor: pointer;"
								@click="updates2(scope.row)">{{ scope.row.inviterCode ? scope.row.inviterCode : '未绑定' }}</span> -->
								<el-button size="mini" class="nf-link-btn" type="primary"
									:disabled="!isAuth('userList:details')" @click="updates2(scope.row)">
									{{ scope.row.inviterCode ? scope.row.inviterCode : '未绑定' }}
								</el-button>
								
						</template>
					</el-table-column>
					<el-table-column prop="zhiFuBaoName" label="是否实名">
						<template slot-scope="scope">
							<span v-if="scope.row.isAuthentication==1">是</span>
							<span v-else>否</span>
						</template>
					</el-table-column>
					<el-table-column prop="zhiFuBaoName" label="支付宝名称">
						<template slot-scope="scope">
							<span>{{ scope.row.zhiFuBaoName ? scope.row.zhiFuBaoName : '未绑定' }}</span>
						</template>
					</el-table-column>
					<el-table-column prop="zhiFuBao" label="支付宝账号">
						<template slot-scope="scope">
							<span>{{ scope.row.zhiFuBao ? scope.row.zhiFuBao : '未绑定' }}</span>
						</template>
					</el-table-column>
					<el-table-column prop="rate" label="医生佣金比例" width="150">
						<template slot-scope="scope">
							<span>{{scope.row.rate?scope.row.rate:'0'}}</span>
							<el-button size="mini" class="nf-text-btn" :disabled="!isAuth('userList:updatebl')"
								@click="xiugai(scope.row,'rate')">
								修改</el-button>
						</template>
					</el-table-column>
					<el-table-column prop="zhiRate" label="推广员佣金比例" width="150">
						<template slot-scope="scope">
							<span>{{scope.row.zhiRate?scope.row.zhiRate:'0'}}</span>
							<el-button size="mini" class="nf-text-btn" :disabled="!isAuth('userList:updatebl')"
								@click="xiugai(scope.row,'zhiRate')">修改</el-button>
						</template>
					</el-table-column>
					<!-- <el-table-column prop="feiRate" label="二级推广员佣金比例" width="150">
						<template slot-scope="scope">
							<span>{{scope.row.feiRate?scope.row.feiRate:'0'}}</span>
							<el-button size="mini" class="nf-text-btn" :disabled="!isAuth('userList:updatebl')"
								@click="xiugai(scope.row,'feiRate')">修改</el-button>
						</template>
					</el-table-column> -->
					<el-table-column prop="vipExpireTime" label="会员到期时间" width="160"></el-table-column>
					<el-table-column prop="createTime" label="创建时间" width="160"></el-table-column>
					<el-table-column prop="state " label="状态">
						<template slot-scope="scope">
							<el-switch v-model="scope.row.status" @change="change(scope.row.status,scope.row.userId)"
								:active-value="openValue" :disabled="!isAuth('userList:delete')"
								:inactive-value="closeValue" active-color="#13ce66" inactive-color="#ff4949">
							</el-switch>
						</template>
					</el-table-column>
					<el-table-column fixed="right" label="操作" width="120">
						<template slot-scope="scope">
							<el-button size="mini" type="primary" :disabled="!isAuth('userList:details')"  @click="updates(scope.row)">用户详情</el-button>
							<el-button size="mini" type="warning" @click="updateVip(scope.row)" :disabled="!isAuth('userList:update')" v-if="scope.row.isVip!=1">设置会员</el-button>
							<el-button size="mini" type="warning" @click="quxiaoVip(scope.row)" :disabled="!isAuth('userList:update')" v-if="scope.row.isVip==1" plain>取消会员</el-button>
							<el-button size="mini" type="danger" :disabled="!isAuth('userList:delete')"
								@click="deleteuser(scope.row)">删除用户</el-button>
							<!-- <el-button size = "mini" type = "danger" @click = "updates1(scope.row)">封号</el-button> -->
						</template>
					</el-table-column>
				</el-table>
				<div class="nf-table-card__pager">
					<el-pagination @size-change="handleSizeChange" @current-change="handleCurrentChange"
						:page-sizes="[10, 20, 30, 40, 50]" :page-size="limit" :current-page="page"
						layout="total,sizes, prev, pager, next,jumper" :total="tableData.totalCount">
					</el-pagination>
				</div>
				</div>
			</el-tab-pane>
			<el-tab-pane label="会员用户" name="secondVip">
				<div class="nf-table-card">
				<el-table v-loading="tableDataLoading" :data="tableData.list" stripe>
					<el-table-column prop="userId" label="编号" width="80" fixed="left"></el-table-column>
					<el-table-column fixed prop="userName" label="昵称" width="150">
						<template slot-scope="scope">
							<span style="color: #f56c6c;">{{ scope.row.userName ? scope.row.userName : '未绑定' }}</span>
						</template>
					</el-table-column>
					<el-table-column prop="sex" label="性别">
						<template slot-scope="scope">
							<span v-if="scope.row.sex==1">男</span>
							<span v-else-if="scope.row.sex==2">女</span>
							<span v-else>未设置</span>
						</template>
					</el-table-column>
					<el-table-column label="图像">
						<template slot-scope="scope">
							<div class="nf-avatar-cell">
								<img v-if="scope.row.avatar==null" src="~@/assets/img/avatar.png" alt="" width="40"
									height="40">
								<img v-else :src="scope.row.avatar" alt="" width="40" height="40">
							</div>
						</template>
					</el-table-column>
					<el-table-column prop="phone" label="手机号">
						<template slot-scope="scope">
							<el-button size="mini" class="nf-link-btn" type="primary"
								:disabled="!isAuth('userList:details')" @click="updates(scope.row)">
								{{ scope.row.phone ? scope.row.phone : '未绑定' }}
							</el-button>
						</template>
					</el-table-column>
					<!-- <el-table-column prop="phone" label="用户类型">
						<template slot-scope="scope">
							<span v-if=" scope.row.isAuthentication==1">个人认证</span>
							<span v-else-if=" scope.row.isAuthentication==2">企业认证</span>
							<span v-else-if=" scope.row.isAuthentication==3">个人企业认证</span>
							<span v-else>普通用户</span>
						</template>
					</el-table-column> -->
					<!-- <el-table-column prop="creditScore" label="信用分"></el-table-column> -->
					<el-table-column prop="invitationCode" label="邀请码"></el-table-column>
					<el-table-column label="邀请人邀请码">
						<template slot-scope="scope">
							<!-- <span style="color: #01c3c5;cursor: pointer;"
								@click="updates2(scope.row)">{{ scope.row.inviterCode ? scope.row.inviterCode : '未绑定' }}</span> -->
								<el-button size="mini" class="nf-link-btn" type="primary"
									:disabled="!isAuth('userList:details')" @click="updates2(scope.row)">
									{{ scope.row.inviterCode ? scope.row.inviterCode : '未绑定' }}
								</el-button>
								
						</template>
					</el-table-column>
					<el-table-column prop="zhiFuBaoName" label="是否实名">
						<template slot-scope="scope">
							<span v-if="scope.row.isAuthentication==1">是</span>
							<span v-else>否</span>
						</template>
					</el-table-column>
					<el-table-column prop="zhiFuBaoName" label="支付宝名称">
						<template slot-scope="scope">
							<span>{{ scope.row.zhiFuBaoName ? scope.row.zhiFuBaoName : '未绑定' }}</span>
						</template>
					</el-table-column>
					<el-table-column prop="zhiFuBao" label="支付宝账号">
						<template slot-scope="scope">
							<span>{{ scope.row.zhiFuBao ? scope.row.zhiFuBao : '未绑定' }}</span>
						</template>
					</el-table-column>
					<el-table-column prop="rate" label="医生佣金比例" width="150">
						<template slot-scope="scope">
							<span>{{scope.row.rate?scope.row.rate:'0'}}</span>
							<el-button size="mini" class="nf-text-btn" :disabled="!isAuth('userList:updatebl')"
								@click="xiugai(scope.row,'rate')">
								修改</el-button>
						</template>
					</el-table-column>
					<el-table-column prop="zhiRate" label="推广员佣金比例" width="150">
						<template slot-scope="scope">
							<span>{{scope.row.zhiRate?scope.row.zhiRate:'0'}}</span>
							<el-button size="mini" class="nf-text-btn" :disabled="!isAuth('userList:updatebl')"
								@click="xiugai(scope.row,'zhiRate')">修改</el-button>
						</template>
					</el-table-column>
					<!-- <el-table-column prop="feiRate" label="二级推广员佣金比例" width="150">
						<template slot-scope="scope">
							<span>{{scope.row.feiRate?scope.row.feiRate:'0'}}</span>
							<el-button size="mini" class="nf-text-btn" :disabled="!isAuth('userList:updatebl')"
								@click="xiugai(scope.row,'feiRate')">修改</el-button>
						</template>
					</el-table-column> -->
					<el-table-column prop="vipExpireTime" label="会员到期时间" width="160"></el-table-column>
					<el-table-column prop="createTime" label="创建时间" width="160"></el-table-column>
					<el-table-column prop="state " label="状态">
						<template slot-scope="scope">
							<el-switch v-model="scope.row.status" @change="change(scope.row.status,scope.row.userId)"
								:active-value="openValue" :disabled="!isAuth('userList:delete')"
								:inactive-value="closeValue" active-color="#13ce66" inactive-color="#ff4949">
							</el-switch>
						</template>
					</el-table-column>
					<el-table-column fixed="right" label="操作" width="120">
						<template slot-scope="scope">
							<el-button size="mini" type="primary" :disabled="!isAuth('userList:details')"  @click="updates(scope.row)">用户详情</el-button>
							<el-button size="mini" type="warning" @click="updateVip(scope.row)" :disabled="!isAuth('userList:update')" v-if="scope.row.isVip!=1">设置会员</el-button>
							<el-button size="mini" type="warning" @click="quxiaoVip(scope.row)" :disabled="!isAuth('userList:update')" v-if="scope.row.isVip==1" plain>取消会员</el-button>
							<el-button size="mini" type="danger" :disabled="!isAuth('userList:delete')"
								@click="deleteuser(scope.row)">删除用户</el-button>
							<!-- <el-button size = "mini" type = "danger" @click = "updates1(scope.row)">封号</el-button> -->
						</template>
					</el-table-column>
				</el-table>
				<div class="nf-table-card__pager">
					<el-pagination @size-change="handleSizeChange" @current-change="handleCurrentChange"
						:page-sizes="[10, 20, 30, 40, 50]" :page-size="limit" :current-page="page"
						layout="total,sizes, prev, pager, next,jumper" :total="tableData.totalCount">
					</el-pagination>
				</div>
				</div>
			</el-tab-pane>
			<el-tab-pane label="医生用户" name="third">
				<div class="nf-table-card">
				<el-table v-loading="tableDataLoading" :data="tableData.list" stripe>
					<el-table-column prop="userId" label="编号" width="80" fixed="left"></el-table-column>
					<el-table-column fixed prop="userName" label="昵称" width="150">
						<template slot-scope="scope">
							<span style="color: #f56c6c;">{{ scope.row.userName ? scope.row.userName : '未绑定' }}</span>
						</template>
					</el-table-column>
					<el-table-column prop="sex" label="性别">
						<template slot-scope="scope">
							<span v-if="scope.row.sex==1">男</span>
							<span v-else-if="scope.row.sex==2">女</span>
							<span v-else>未设置</span>
						</template>
					</el-table-column>
					<el-table-column label="图像">
						<template slot-scope="scope">
							<div class="nf-avatar-cell">
								<img v-if="scope.row.avatar==null" src="~@/assets/img/avatar.png" alt="" width="40"
									height="40">
								<img v-else :src="scope.row.avatar" alt="" width="40" height="40">
							</div>
						</template>
					</el-table-column>
					<el-table-column prop="phone" label="手机号">
						<template slot-scope="scope">
							<el-button size="mini" class="nf-link-btn" type="primary"
								:disabled="!isAuth('userList:details')" @click="updates(scope.row)">
								{{ scope.row.phone ? scope.row.phone : '未绑定' }}
							</el-button>
						</template>
					</el-table-column>
					<!-- <el-table-column prop="phone" label="用户类型">
						<template slot-scope="scope">
							<span v-if=" scope.row.isAuthentication==1">个人认证</span>
							<span v-else-if=" scope.row.isAuthentication==2">企业认证</span>
							<span v-else-if=" scope.row.isAuthentication==3">个人企业认证</span>
							<span v-else>普通用户</span>
						</template>
					</el-table-column> -->
					<!-- <el-table-column prop="creditScore" label="信用分"></el-table-column> -->
					<el-table-column prop="invitationCode" label="邀请码"></el-table-column>
					<el-table-column label="邀请人邀请码">
						<template slot-scope="scope">
							<!-- <span style="color: #01c3c5;cursor: pointer;"
								@click="updates2(scope.row)">{{ scope.row.inviterCode ? scope.row.inviterCode : '未绑定' }}</span> -->
								<el-button size="mini" class="nf-link-btn" type="primary"
									:disabled="!isAuth('userList:details')" @click="updates2(scope.row)">
									{{ scope.row.inviterCode ? scope.row.inviterCode : '未绑定' }}
								</el-button>
						</template>
					</el-table-column>
					<el-table-column prop="zhiFuBaoName" label="是否实名">
						<template slot-scope="scope">
							<span v-if="scope.row.isAuthentication==1">是</span>
							<span v-else>否</span>
						</template>
					</el-table-column>
					<el-table-column prop="zhiFuBaoName" label="支付宝名称">
						<template slot-scope="scope">
							<span>{{ scope.row.zhiFuBaoName ? scope.row.zhiFuBaoName : '未绑定' }}</span>
						</template>
					</el-table-column>
					<el-table-column prop="zhiFuBao" label="支付宝账号">
						<template slot-scope="scope">
							<span>{{ scope.row.zhiFuBao ? scope.row.zhiFuBao : '未绑定' }}</span>
						</template>
					</el-table-column>
					<el-table-column prop="rate" label="医生佣金比例" width="150">
						<template slot-scope="scope">
							<span>{{scope.row.rate?scope.row.rate:'0'}}</span>
							<el-button size="mini" class="nf-text-btn" :disabled="!isAuth('userList:updatebl')" @click="xiugai(scope.row,'rate')">
								修改</el-button>
						</template>
					</el-table-column>
					<el-table-column prop="zhiRate" label="推广员佣金比例" width="150">
						<template slot-scope="scope">
							<span>{{scope.row.zhiRate?scope.row.zhiRate:'0'}}</span>
							<el-button size="mini" class="nf-text-btn" :disabled="!isAuth('userList:updatebl')"
								@click="xiugai(scope.row,'zhiRate')">修改</el-button>
						</template>
					</el-table-column>
					<!-- <el-table-column prop="feiRate" label="二级推广员佣金比例" width="150">
						<template slot-scope="scope">
							<span>{{scope.row.feiRate?scope.row.feiRate:'0'}}</span>
							<el-button size="mini" class="nf-text-btn" :disabled="!isAuth('userList:updatebl')"
								@click="xiugai(scope.row,'feiRate')">修改</el-button>
						</template>
					</el-table-column> -->
					<el-table-column prop="vipExpireTime" label="会员到期时间" width="160"></el-table-column>
					<el-table-column prop="createTime" label="创建时间" width="160"></el-table-column>
					<el-table-column prop="shopState" label="是否接单" fixed="right">
						<template slot-scope="scope">
							<el-switch v-model="scope.row.shopState"
								@change="changeZx(scope.row.shopState,scope.row.userId)"
								:disabled="!isAuth('userList:updateStatus')" :active-value="openValue"
								:inactive-value="closeValue" active-color="#13ce66" inactive-color="#ff4949">
							</el-switch>
							<span v-if="scope.row.shopState==1" style="color:#13ce66;">是</span>
							<span v-else style="color:#ff4949;">否</span>
						</template>
					</el-table-column>
					<el-table-column prop="state" label="状态">
						<template slot-scope="scope">
							<el-switch v-model="scope.row.status" @change="change(scope.row.status,scope.row.userId)"
								:active-value="openValue" :disabled="!isAuth('userList:delete')"
								:inactive-value="closeValue" active-color="#13ce66" inactive-color="#ff4949">
							</el-switch>
						</template>
					</el-table-column>
					<el-table-column fixed="right" label="操作" width="120">
						<template slot-scope="scope">
							<el-button size="mini" type="primary" :disabled="!isAuth('userList:details')" @click="updates(scope.row)">用户详情</el-button>
							<el-button size="mini" type="warning" @click="quxiaodates(scope.row)" :disabled="!isAuth('userList:quxiao')">取消医生</el-button>
							<el-button size="mini" type="danger" :disabled="!isAuth('userList:delete')"
								@click="deleteuser(scope.row)">删除用户</el-button>
							<el-button size="mini" type="warning" @click="updateVip(scope.row)" :disabled="!isAuth('userList:update')" v-if="scope.row.isVip!=1">设置会员</el-button>
							<el-button size="mini" type="warning" @click="quxiaoVip(scope.row)" :disabled="!isAuth('userList:update')" v-if="scope.row.isVip==1" plain>取消会员</el-button>
							<!-- <el-button size = "mini" type = "danger" @click = "updates1(scope.row)">封号</el-button> -->
						</template>
					</el-table-column>
				</el-table>
				<div class="nf-table-card__pager">
					<el-pagination @size-change="handleSizeChange" @current-change="handleCurrentChange"
						:page-sizes="[10, 20, 30, 40, 50]" :page-size="limit" :current-page="page"
						layout="total,sizes, prev, pager, next,jumper" :total="tableData.totalCount">
					</el-pagination>
				</div>
				</div>
			</el-tab-pane>
			<el-tab-pane label="推广员用户" name="four">
				<div class="nf-table-card">
				<el-table v-loading="tableDataLoading" :data="tableData.list" stripe>
					<el-table-column prop="userId" label="编号" width="80" fixed="left"></el-table-column>
					<el-table-column fixed prop="userName" label="昵称" width="150">
						<template slot-scope="scope">
							<span style="color: #f56c6c;">{{ scope.row.userName ? scope.row.userName : '未绑定' }}</span>
						</template>
					</el-table-column>
					<el-table-column prop="sex" label="性别">
						<template slot-scope="scope">
							<span v-if="scope.row.sex==1">男</span>
							<span v-else-if="scope.row.sex==2">女</span>
							<span v-else>未设置</span>
						</template>
					</el-table-column>
					<el-table-column label="图像">
						<template slot-scope="scope">
							<div class="nf-avatar-cell">
								<img v-if="scope.row.avatar==null" src="~@/assets/img/avatar.png" alt="" width="40"
									height="40">
								<img v-else :src="scope.row.avatar" alt="" width="40" height="40">
							</div>
						</template>
					</el-table-column>
					<el-table-column prop="phone" label="手机号">
						<template slot-scope="scope">
							<el-button size="mini" class="nf-link-btn" type="primary"
								:disabled="!isAuth('userList:details')" @click="updates(scope.row)">
								{{ scope.row.phone ? scope.row.phone : '未绑定' }}
							</el-button>
						</template>
					</el-table-column>
					<!-- <el-table-column prop="phone" label="用户类型">
						<template slot-scope="scope">
							<span v-if=" scope.row.isAuthentication==1">个人认证</span>
							<span v-else-if=" scope.row.isAuthentication==2">企业认证</span>
							<span v-else-if=" scope.row.isAuthentication==3">个人企业认证</span>
							<span v-else>普通用户</span>
						</template>
					</el-table-column> -->
					<!-- <el-table-column prop="creditScore" label="信用分"></el-table-column> -->
					<el-table-column prop="invitationCode" label="邀请码"></el-table-column>
					<el-table-column label="邀请人邀请码">
						<template slot-scope="scope">
							<!-- <span style="color: #01c3c5;cursor: pointer;"
								@click="updates2(scope.row)">{{ scope.row.inviterCode ? scope.row.inviterCode : '未绑定' }}</span> -->
								<el-button size="mini" class="nf-link-btn" type="primary"
									:disabled="!isAuth('userList:details')" @click="updates2(scope.row)">
									{{ scope.row.inviterCode ? scope.row.inviterCode : '未绑定' }}
								</el-button>
						</template>
					</el-table-column>
					<el-table-column prop="zhiFuBaoName" label="是否实名">
						<template slot-scope="scope">
							<span v-if="scope.row.isAuthentication==1">是</span>
							<span v-else>否</span>
						</template>
					</el-table-column>
					<el-table-column prop="zhiFuBaoName" label="支付宝名称">
						<template slot-scope="scope">
							<span>{{ scope.row.zhiFuBaoName ? scope.row.zhiFuBaoName : '未绑定' }}</span>
						</template>
					</el-table-column>
					<el-table-column prop="zhiFuBao" label="支付宝账号">
						<template slot-scope="scope">
							<span>{{ scope.row.zhiFuBao ? scope.row.zhiFuBao : '未绑定' }}</span>
						</template>
					</el-table-column>
					<el-table-column prop="rate" label="医生佣金比例" width="150">
						<template slot-scope="scope">
							<span>{{scope.row.rate?scope.row.rate:'0'}}</span>
							<el-button size="mini" class="nf-text-btn" :disabled="!isAuth('userList:updatebl')"
								@click="xiugai(scope.row,'rate')">
								修改</el-button>
						</template>
					</el-table-column>
					<el-table-column prop="zhiRate" label="推广员佣金比例" width="150">
						<template slot-scope="scope">
							<span>{{scope.row.zhiRate?scope.row.zhiRate:'0'}}</span>
							<el-button size="mini" class="nf-text-btn" :disabled="!isAuth('userList:updatebl')"
								@click="xiugai(scope.row,'zhiRate')">修改</el-button>
						</template>
					</el-table-column>
					<!-- <el-table-column prop="feiRate" label="二级推广员佣金比例" width="150">
						<template slot-scope="scope">
							<span>{{scope.row.feiRate?scope.row.feiRate:'0'}}</span>
							<el-button size="mini" class="nf-text-btn" :disabled="!isAuth('userList:updatebl')"
								@click="xiugai(scope.row,'feiRate')">修改</el-button>
						</template>
					</el-table-column> -->
					<el-table-column prop="vipExpireTime" label="会员到期时间" width="160"></el-table-column>
					<el-table-column prop="createTime" label="创建时间" width="160"></el-table-column>
					<el-table-column prop="state" label="状态">
						<template slot-scope="scope">
							<el-switch v-model="scope.row.status" @change="change(scope.row.status,scope.row.userId)"
								:active-value="openValue" :disabled="!isAuth('userList:delete')"
								:inactive-value="closeValue" active-color="#13ce66" inactive-color="#ff4949">
							</el-switch>
						</template>
					</el-table-column>
					<el-table-column fixed="right" label="操作" width="120">
						<template slot-scope="scope">
							<el-button size="mini" type="warning" @click="updateVip(scope.row)" :disabled="!isAuth('userList:update')" v-if="scope.row.isVip!=1">设置会员</el-button>
							<el-button size="mini" type="warning" @click="quxiaoVip(scope.row)" :disabled="!isAuth('userList:update')" v-if="scope.row.isVip==1" plain>取消会员</el-button>
							<el-button size="mini" type="primary" :disabled="!isAuth('userList:details')" @click="updates(scope.row)">用户详情</el-button>
							<el-button size="mini" type="danger" :disabled="!isAuth('userList:delete')"
								@click="deleteuser(scope.row)">删除用户</el-button>
							<!-- <el-button size = "mini" type = "danger" @click = "updates1(scope.row)">封号</el-button> -->
						</template>
					</el-table-column>
				</el-table>
				<div class="nf-table-card__pager">
					<el-pagination @size-change="handleSizeChange" @current-change="handleCurrentChange"
						:page-sizes="[10, 20, 30, 40, 50]" :page-size="limit" :current-page="page"
						layout="total,sizes, prev, pager, next,jumper" :total="tableData.totalCount">
					</el-pagination>
				</div>
				</div>
			</el-tab-pane>
			<!-- <el-tab-pane label="代理商用户" name="five">
				<div class="nf-table-card">
				<el-table v-loading="tableDataLoading" :data="tableData.list" stripe>
					<el-table-column prop="userId" label="编号" width="80" fixed="left"></el-table-column>
					<el-table-column fixed prop="userName" label="昵称" width="150">
						<template slot-scope="scope">
							<span style="color: #f56c6c;">{{ scope.row.userName ? scope.row.userName : '未绑定' }}</span>
						</template>
					</el-table-column>
					<el-table-column prop="sex" label="性别">
						<template slot-scope="scope">
							<span v-if="scope.row.sex==1">男</span>
							<span v-else-if="scope.row.sex==2">女</span>
							<span v-else>未设置</span>
						</template>
					</el-table-column>
					<el-table-column label="图像">
						<template slot-scope="scope">
							<div class="nf-avatar-cell">
								<img v-if="scope.row.avatar==null" src="~@/assets/img/avatar.png" alt="" width="40"
									height="40">
								<img v-else :src="scope.row.avatar" alt="" width="40" height="40">
							</div>
						</template>
					</el-table-column>
					<el-table-column prop="phone" label="手机号">
						<template slot-scope="scope">
							<el-button size="mini" class="nf-link-btn" type="primary"
								:disabled="!isAuth('userList:details')" @click="updates(scope.row)">
								{{ scope.row.phone ? scope.row.phone : '未绑定' }}
							</el-button>
						</template>
					</el-table-column>
					<el-table-column prop="province" label="代理区域"></el-table-column>
					<el-table-column prop="creditScore" label="信用分"></el-table-column>
					<el-table-column prop="invitationCode" label="邀请码"></el-table-column>
					<el-table-column label="邀请人邀请码">
						<template slot-scope="scope">
								<el-button size="mini" class="nf-link-btn" type="primary"
									:disabled="!isAuth('userList:details')" @click="updates2(scope.row)">
									{{ scope.row.inviterCode ? scope.row.inviterCode : '未绑定' }}
								</el-button>
						</template>
					</el-table-column>
					<el-table-column prop="zhiFuBaoName" label="是否实名">
						<template slot-scope="scope">
							<span v-if="scope.row.isAuthentication==1">是</span>
							<span v-else>否</span>
						</template>
					</el-table-column>
					<el-table-column prop="zhiFuBaoName" label="支付宝名称">
						<template slot-scope="scope">
							<span>{{ scope.row.zhiFuBaoName ? scope.row.zhiFuBaoName : '未绑定' }}</span>
						</template>
					</el-table-column>
					<el-table-column prop="zhiFuBao" label="支付宝账号">
						<template slot-scope="scope">
							<span>{{ scope.row.zhiFuBao ? scope.row.zhiFuBao : '未绑定' }}</span>
						</template>
					</el-table-column>
					<el-table-column prop="rate" label="医生佣金比例" width="150">
						<template slot-scope="scope">
							<span>{{scope.row.rate?scope.row.rate:'0'}}</span>
							<el-button size="mini" class="nf-text-btn" :disabled="!isAuth('userList:updatebl')"
								@click="xiugai(scope.row,'rate')">
								修改</el-button>
						</template>
					</el-table-column>
					<el-table-column prop="zhiRate" label="推广员佣金比例" width="150">
						<template slot-scope="scope">
							<span>{{scope.row.zhiRate?scope.row.zhiRate:'0'}}</span>
							<el-button size="mini" class="nf-text-btn" :disabled="!isAuth('userList:updatebl')"
								@click="xiugai(scope.row,'zhiRate')">修改</el-button>
						</template>
					</el-table-column>
					<el-table-column prop="feiRate" label="代理商佣金比例" width="150">
						<template slot-scope="scope">
							<span>{{scope.row.feiRate?scope.row.feiRate:'0'}}</span>
							<el-button size="mini" class="nf-text-btn" :disabled="!isAuth('userList:updatebl')"
								@click="xiugai(scope.row,'feiRate')">修改</el-button>
						</template>
					</el-table-column>
					<el-table-column prop="createTime" label="创建时间" width="160"></el-table-column>
					<el-table-column prop="state" label="状态">
						<template slot-scope="scope">
							<el-switch v-model="scope.row.status" @change="change(scope.row.status,scope.row.userId)"
								:active-value="openValue" :disabled="!isAuth('userList:delete')"
								:inactive-value="closeValue" active-color="#13ce66" inactive-color="#ff4949">
							</el-switch>
						</template>
					</el-table-column>
					<el-table-column fixed="right" label="操作" width="120">
						<template slot-scope="scope">
							<el-button size="mini" type="primary" :disabled="!isAuth('userList:details')" @click="updates(scope.row)">用户详情</el-button>
							<el-button size="mini" type="danger" :disabled="!isAuth('userList:delete')"
								@click="deleteuser(scope.row)">删除用户</el-button>
						</template>
					</el-table-column>
				</el-table>
				<div class="nf-table-card__pager">
					<el-pagination @size-change="handleSizeChange" @current-change="handleCurrentChange"
						:page-sizes="[10, 20, 30, 40, 50]" :page-size="limit" :current-page="page"
						layout="total,sizes, prev, pager, next,jumper" :total="tableData.totalCount">
					</el-pagination>
				</div>
				</div>
			</el-tab-pane> -->
		</el-tabs>

		<!-- 修改比例 -->
		<el-dialog title="修改佣金比例" :visible.sync="dialogFormVisible2" center>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">佣金比例：</span>
				<el-input style="width:50%;" v-model="proportion" type="number" :min="0" :controls="false"
					placeholder="请输入佣金比例"></el-input>
			</div>
			<div slot="footer" class="dialog-footer">
				<el-button @click="dialogFormVisible2 = false">取 消</el-button>
				<el-button type="primary" @click="StairNoticeTo2()">确 定</el-button>
			</div>
		</el-dialog>
	</div>
</template>

<script>
	export default {
		data() {
			return {
				openValue: 1,
				closeValue: 2,
				state: 'false',
				limit: 10,
				page: 1,
				phone: '',
				nickNam: '',
				platform: 'all',
				isRelation: -1,
				isTuan: -1,
				value: '',
				member: '',
				isPromotion:-1,
				isAgent:-1,
				payData: [],
				nickName: '',
				grade: '',
				name: '',
				activeName: 'first',
				tableDataLoading: true,
				tableData: [],
				platforms: [{
						value: 'all',
						label: '全部'
					}, {
						value: 'wap',
						label: '网站'
					}, {
						value: 'app',
						label: 'APP'
					}, {
						value: 'weixin',
						label: '微信公众号'
					},
					{
						value: 'mp',
						label: '微信小程序'
					}
				],
				campus: '',
				homeData1: [],
				isAuthentication: 0,
				dialogFormVisible2: false,
				proportion: '',
				texts: '',
				userIdss: '',
				invitationCode:'',
				inviterCode:'',
				startTime: '',
				endTime: '',
				info: {
					stockDate: this.getNowTime(), //日期
				},
				info2: {
					stockDate2: this.getNowTime2(), //日期
				},
				zhiRate:null,
			}
		},
		methods: {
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
			// 状态
			change(val, userId) {
				this.$http({
					url: this.$http.adornUrl(`user/updateUserStatusByUserId?userId=${userId}`),
					method: 'get',
					data: this.$http.adornData({})
				}).then(({
					data
				}) => {
					this.$message({
						message: '操作成功',
						type: 'success',
						duration: 1500,
						onClose: () => {
							this.dataSelect()
						}
					})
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
			// 详情跳转
			updates2(row) {
				// this.$router.push({
				// 	path: '/userDetail',
				// 	query: {
				// 		userId: row.superior
				// 	}
				// })
				if(row.inviterCode){
					this.$http({
						url: this.$http.adornUrl('user/selectUserByInvitationCode'),
						method: 'get',
						params: this.$http.adornParams({
							'invitationCode': row.inviterCode
						})
					}).then(({
						data
					}) => {
						if (data.code == 0&&data.data) {
							this.$router.push({
								path: '/userDetail',
								query: {
									userId: data.data.userId
								}
							})
						}else if (data.code == 0&&data.data==null) {
							this.$message({
								message: '当前没有这个用户！',
								type: 'warning',
								duration: 1500,
								onClose: () => {}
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
				}else{
					this.$message({
						message: '未绑定邀请人',
						type: 'warning',
						duration: 1500,
						onClose: () => {}
					})
				}
			},
			handleClick(tab, event) {
				this.page = 1
				this.campus = ''
				this.invitationCode = ''
				this.inviterCode = ''
				this.phone = ''
				if (tab._props.label == '全部用户') {
					this.isAuthentication = null
					this.zhiRate = null
					this.member= null
					this.dataSelect()
				}
				if (tab._props.label == '普通用户') {
					this.isAuthentication = 0
					this.zhiRate = null
					this.member= 0
					this.dataSelect()
				}
				if (tab._props.label == '会员用户') {
					this.isAuthentication =null
					this.zhiRate = null
					this.member= 1
					this.dataSelect()
				}
				if (tab._props.label == '医生用户') {
					this.zhiRate =null
					this.member= null
					this.isAuthentication = 1
					this.dataSelect()
				}
				if (tab._props.label == '推广员用户') {
					this.isAuthentication =null
					this.zhiRate = 0
					this.member=null
					this.dataSelect()
				}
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
				this.paySelect()
			},
			handleCurrentChange1(val) {
				this.page = val
				this.paySelect()
			},
			// select自动选择
			selectTrigger() {
				this.dataSelect()
			},
			// 查询
			select() {
				this.page = 1
				this.dataSelect()
			},
			select2() {
				this.paySelect()
			},
			// 重置
			cleans() {
				this.page = 1
				this.campus = ''
				this.phone = ''
				this.invitationCode = ''
				this.inviterCode = ''
				this.startTime = ''
				this.endTime = ''
				this.dataSelect()
			},
			//删除用户
			deleteuser(row) {
				let delid = row.userId
				this.$confirm(`确定删除此条信息?`, '提示', {
					confirmButtonText: '确定',
					cancelButtonText: '取消',
					type: 'warning'
				}).then(() => {
					this.$http({
						url: this.$http.adornUrl(`user/deleteUserByUserId/${delid}`),
						method: 'post',
						params: this.$http.adornData({})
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
								type: 'warning',
								duration: 1500,
								onClose: () => {}
							})
						}
					})
				})
			},
			// 封号
			updates1(row) {

			},
			// 获取社区数据列表
			homeSelect() {
				this.tableDataLoading = true
				this.$http({
					url: this.$http.adornUrl('helpCampus/selectCampusList'),
					method: 'get',
					params: this.$http.adornParams({
						// 'page':this.page,
						// 'limit':this.limit,
						// 'content':this.content
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					let returnData = data.data;
					this.homeData1 = returnData
				})
			},
			// 筛选信息
			animeDat2(state) {
				this.dataSelect()
			},
			// 获取数据列表
			dataSelect() {
				this.tableDataLoading = true
				this.$http({
					url: this.$http.adornUrl('user/selectUserList'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'limit': this.limit,
						'zhiRate': this.zhiRate,
						'phone': this.phone,
						'userName': this.campus,
						'isAuthentication': this.isAuthentication,
						'isAgent':this.isAgent,
						'invitationCode':this.invitationCode,
						'inviterCode':this.inviterCode,
						'startTime': this.startTime,
						'endTime': this.endTime,
						'isVip':this.member
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					let returnData = data.data
					this.tableData = returnData
				})
			},
			xiugai(row, text) {
				if (text == 'rate') {
					this.proportion = row.rate
				}
				if (text == 'zhiRate') {
					this.proportion = row.zhiRate
				}
				if (text == 'feiRate') {
					this.proportion = row.feiRate
				}
				this.texts = text
				this.userIdss = row.userId
				this.dialogFormVisible2 = true
			},
			StairNoticeTo2() {
				var datas = {}
				if (this.texts == 'rate') {
					datas.rate = this.proportion
				}
				if (this.texts == 'zhiRate') {
					datas.zhiRate = this.proportion
				}
				if (this.texts == 'feiRate') {
					datas.feiRate = this.proportion
				}
				datas.userId = this.userIdss
				this.$http({
					url: this.$http.adornUrl('user/updateUserByUserId'),
					method: 'post',
					data: this.$http.adornData(datas)
				}).then(({
					data
				}) => {
					console.log('data', data)
					if(data.code==0){
						this.$message({
							message: '修改成功',
							type: 'success',
							duration: 1500,
							onClose: () => {
								this.dialogFormVisible2 = false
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
			},
			// 取消医生
			quxiaodates(row){
				let delid = row.userId
				this.$confirm(`确定要取消医生?`, '提示', {
					confirmButtonText: '确定',
					cancelButtonText: '取消',
					type: 'warning'
				}).then(() => {
					this.$http({
						url: this.$http.adornUrl('user/updateCertification'),
						method: 'post',
						params: this.$http.adornParams({
							'userId':delid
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
			// 导出
			exportBtn() {
				// if (this.endTime == '') {
				// 	this.endTime = this.info.stockDate
				// }
				// if (this.startTime == '') {
				// 	this.startTime = this.info2.stockDate2
				// }
				// var endTime = this.endTime
				// if (this.endTime != '') {
				// 	endTime = this.endTime + " 23:59:59"
				// }
				this.$http({
					url: this.$http.adornUrl('user/userExportExcel'),
					method: 'get',
					responseType: 'blob',
					params: this.$http.adornParams({
						// 'page': page,
						// 'size': this.size,
						'zhiRate': this.zhiRate,
						'phone': this.phone,
						'userName': this.campus,
						'isAuthentication': this.isAuthentication,
						'isAgent':this.isAgent,
						'invitationCode':this.invitationCode,
						'inviterCode':this.inviterCode,
						'startTime': this.startTime,
						'endTime': this.endTime,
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
						elink.download = '用户列表.xlsx'
						elink.style.display = 'none'
						elink.href = url
						document.body.appendChild(elink)
						elink.click()
						document.body.removeChild(elink)
					}
				})
			},
			// 医生是否在线
			changeZx(val, userId) {
				this.$http({
					url: this.$http.adornUrl('user/upShopState'),
					method: 'post',
					params: this.$http.adornParams({
						'userId': userId,
						// 'onLineFlag': val
					})
				}).then(({
					data
				}) => {
					this.$message({
						message: '操作成功',
						type: 'success',
						duration: 1500,
						onClose: () => {
							this.dataSelect()
						}
					})
				})
			},
			// 设置会员
			updateVip(row){
			
				this.$http({
					url: this.$http.adornUrl('admin/vipDetails/giveUserVip'),
					method: 'post',
					params: this.$http.adornParams({
						'userId':row.userId,
						'num':30
					})
				}).then(({
					data
				}) => {
					if(data.code==0){
						this.$message({
							message: '操作成功',
							type: 'success',
							duration: 1500,
							onClose: () => {
								this.dataSelect()
							}
						})
					}else{
						this.$message({
							message: data.msg,
							type: 'warning',
							duration: 1500,
							onClose: () => {
								this.dataSelect()
							}
						})
					}
			
				})
			},
			// 取消会员
			quxiaoVip(row){
				this.$confirm(`确定要取消会员?`, '提示', {
					confirmButtonText: '确定',
					cancelButtonText: '取消',
					type: 'warning'
				}).then(() => {
				this.$http({
					url: this.$http.adornUrl('user/updateUserByUserId'),
					method: 'post',
					data: this.$http.adornData({
					// params: this.$http.adornParams({
						'userId':row.userId,
						'isVip':0
					})
				}).then(({
					data
				}) => {
					if(data.code==0){
						this.$message({
							message: '操作成功',
							type: 'success',
							duration: 1500,
							onClose: () => {
								this.dataSelect()
							}
						})
					}else{
				this.$message({
					message: data.msg,
					type: 'warning',
					duration: 1500,
					onClose: () => {
					}
				})
					}
			
				})
				})
			},
		},
		mounted() {
			// this.homeSelect()
			this.dataSelect()
		}
	}
</script>

<style scoped>
.nf-userlist-page {
	overflow-x: hidden;
}

.nf-userlist-filter__body {
	display: flex;
	align-items: flex-end;
	justify-content: space-between;
	flex-wrap: wrap;
	gap: 12px;
}

.nf-userlist-filter__fields {
	display: flex;
	flex-wrap: wrap;
	align-items: center;
	gap: 12px 16px;
}

.nf-userlist-filter__item {
	display: flex;
	align-items: center;
}

.nf-userlist-filter__label {
	font-size: 13px;
	color: #606266;
	white-space: nowrap;
	margin-right: 8px;
}

.nf-userlist-filter__input {
	width: 150px;
}

.nf-userlist-filter__input--date {
	width: 160px;
}

.nf-userlist-filter__actions {
	display: flex;
	align-items: center;
	gap: 8px;
	flex-shrink: 0;
	flex-wrap: wrap;
}

.nf-userlist-tabs >>> .el-tabs__header {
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

.nf-text-btn.el-button {
	background-color: transparent !important;
	border: none !important;
	padding: 0 0 0 8px !important;
	color: #01c3c5;
	margin-left: 0 !important;
	margin-top: 0 !important;
}

.nf-text-btn.el-button:hover,
.nf-text-btn.el-button:focus {
	color: #019192;
	background-color: transparent !important;
}

.nf-avatar-cell img {
	border-radius: 50%;
	object-fit: cover;
}
</style>
