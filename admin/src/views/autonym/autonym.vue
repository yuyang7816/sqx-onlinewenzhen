<template>
	<div class="nf-page nf-autonym-page">
		<!-- hero：badge + 标题 + 说明 + 底细条 -->
		<div class="nf-page-hero">
			<span class="nf-page-hero__badge">用户 / 认证</span>
			<h2 class="nf-page-hero__title">医生管理</h2>
			<p class="nf-page-hero__desc">查看与管理医生实名认证信息，支持审核、修改与服务配置</p>
		</div>

		<!-- 筛选白卡 -->
		<div class="nf-filter-card nf-autonym-filter">
			<div class="nf-filter-card__head">
				<i class="el-icon-search"></i>筛选查询
			</div>
			<div class="nf-autonym-filter__body">
				<div class="nf-autonym-filter__fields">
					<div class="nf-autonym-filter__item">
						<span class="nf-autonym-filter__label">认证状态：</span>
						<el-select v-model="statusT" class="nf-autonym-filter__select" @change="select()">
							<el-option v-for="item in statesnum" :key="item.value" :label="item.label" :value="item.value">
							</el-option>
						</el-select>
					</div>
					<div class="nf-autonym-filter__item">
						<span class="nf-autonym-filter__label">用户昵称：</span>
						<el-input class="nf-autonym-filter__input" @keydown.enter.native="select" placeholder="请输入用户昵称"
							v-model="userNameT">
						</el-input>
					</div>
					<div class="nf-autonym-filter__item">
						<span class="nf-autonym-filter__label">真实姓名：</span>
						<el-input class="nf-autonym-filter__input" @keydown.enter.native="select" placeholder="请输入真实姓名"
							v-model="realNameT">
						</el-input>
					</div>
					<div class="nf-autonym-filter__item">
						<span class="nf-autonym-filter__label">电话：</span>
						<el-input class="nf-autonym-filter__input" @keydown.enter.native="select" placeholder="请输入电话"
							v-model="phoneT">
						</el-input>
					</div>
					<div class="nf-autonym-filter__item">
						<span class="nf-autonym-filter__label">医院名称：</span>
						<el-input class="nf-autonym-filter__input" @keydown.enter.native="select" placeholder="请输入医院名称"
							v-model="hospitalNameT">
						</el-input>
					</div>
					<div class="nf-autonym-filter__item">
						<span class="nf-autonym-filter__label">科室名称：</span>
						<el-input class="nf-autonym-filter__input" @keydown.enter.native="select" placeholder="请输入科室名称"
							v-model="departmentNameT">
						</el-input>
					</div>
				</div>
				<div class="nf-autonym-filter__actions">
					<el-button type="primary" size="small" icon="el-icon-search" @click="select">查询</el-button>
					<el-button type="primary" size="small" icon="el-icon-refresh-left" @click="cleans">重置</el-button>
				</div>
			</div>
		</div>

		<!-- 表格白卡 -->
		<div class="nf-table-card">
		<el-table v-loading="tableDataLoading" :data="tableData.records" stripe>
			<el-table-column prop="id" label="编号" width="80" fixed="left">
			</el-table-column>
			<el-table-column prop="title" label="职称" width="160">
			</el-table-column>
			<el-table-column prop="userName" label="用户昵称" width="140" fixed="left">
				<template slot-scope="scope">
					<span class="nf-link-text"
						@click="updates(scope.row)">{{scope.row.userName ? scope.row.userName : '未绑定'}}</span>
				</template>
			</el-table-column>
			<el-table-column prop="realName" label="真实姓名" width="100" fixed="left">
				<template slot-scope="scope">
					<span class="nf-link-text"
						@click="updates(scope.row)">{{scope.row.realName ? scope.row.realName : '未绑定'}}</span>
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
			<el-table-column prop="idNumber" label="身份证号码" width="200">
			</el-table-column>
			<el-table-column prop="idCardFront" label="身份证正面" width="100">
				<template slot-scope="scope">
					<div v-if="scope.row.idCardFront == null || scope.row.idCardFront == ''">
						暂无图片
					</div>
					<div v-if="scope.row.idCardFront" style="display:flex;flex-wrap: wrap;">
						<el-popover placement="top-start" title="" trigger="hover">
							<img style="width: 50px; height: 50px" :src="scope.row.idCardFront" alt="" slot="reference">
							<img style="width: 200px; height: auto" :src="scope.row.idCardFront" alt="">
						</el-popover>
					</div>
				</template>
			</el-table-column>
			<el-table-column prop="idCardBack" label="身份证反面" width="100">
				<template slot-scope="scope">
					<div v-if="scope.row.idCardBack == null || scope.row.idCardBack == ''">
						暂无图片
					</div>
					<div v-if="scope.row.idCardBack" style="display:flex;flex-wrap: wrap;">
						<el-popover placement="top-start" title="" trigger="hover">
							<img style="width: 50px; height: 50px" :src="scope.row.idCardBack" alt="" slot="reference">
							<img style="width: 200px; height: auto" :src="scope.row.idCardBack" alt="">
						</el-popover>
					</div>
				</template>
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
			<!-- <el-table-column prop="imageTextMoney" label="图文咨询价格/次(0表示不接受)">
			</el-table-column>
			<el-table-column prop="phoneMoney" label="电话咨询价格/次(0表示不接受)">
			</el-table-column> -->
			<el-table-column prop="selfIntroduction" label="自我介绍" width="200">
			</el-table-column>
			<el-table-column prop="examineRemarks" label="审核内容" width="160">
			</el-table-column>
			<el-table-column prop="createTime" label="创建时间" width="160">
			</el-table-column>
			<el-table-column fixed='right' prop="status" label="状态" width="100">
				<template slot-scope="scope">
					<span v-if="scope.row.status == 0">待审核</span>
					<span v-if="scope.row.status == 1">审核成功</span>
					<span v-if="scope.row.status == 2">已拒绝</span>
				</template>
			</el-table-column>
			<el-table-column fixed='right' label="操作" width="200">
				<template slot-scope="scope">
					<!-- <el-button size="mini" type="primary" style="margin: 5px;" @click="xunihaoClicks(scope.row)">
						虚拟号
					</el-button> -->
					<el-button size="mini" type="primary" :disabled="scope.row.status !== 0 || !isAuth('autonym:jujue')"
						@click="refuseClick(scope.row)" style="margin: 5px;">
						审核
					</el-button>
					<!-- <el-button size="mini" type="warning" style="margin: 5px;" @click="timeClicks(scope.row)">
						预约时间
					</el-button> -->
					<el-button size="mini" type="primary" style="margin: 5px;" @click="fuwuClicks(scope.row)" plain>
						服务
					</el-button>
					<!-- <el-button size="mini" type="primary" style="margin: 5px;" @click="huanzheBtn(scope.row)">
						患者信息
					</el-button> -->
					<el-button size="mini" type="warning" plain :disabled="!isAuth('autonym:update')"
						@click="updateClicks(scope.row)" style="margin: 5px;">
						修改
					</el-button>
					<el-button size="mini" type="danger" :disabled="!isAuth('autonym:delete')"
						@click="choidelete(scope.row)" style="margin: 5px;">删除
					</el-button>
					
					
					
				</template>
			</el-table-column>
		</el-table>
		<div class="nf-table-card__pager">
			<el-pagination @size-change="handleSizeChange" @current-change="handleCurrentChange"
				:page-sizes="[10, 20, 30, 40]" :page-size="limit" :current-page="page"
				layout="total,sizes, prev, pager, next,jumper" :total="tableData.total">
			</el-pagination>
		</div>
		</div>
		<!-- 服务拒绝弹框 -->
		<el-dialog title="审核拒绝" :visible.sync="dialogFormVisible" center>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">审核结果：</span>
				<el-radio-group v-model="status">
					<el-radio :label="1">通过</el-radio>
					<el-radio :label="2">拒绝</el-radio>
				</el-radio-group>
			</div>
			<div style="margin-bottom: 10px;">
				<span
					style="width: 200px;display: inline-block;text-align: right;position: relative;top: -70px;">审核理由：</span>
				<el-input style="width:50%;" v-model="content" type="textarea" :rows="4" placeholder="请输入审核理由">
				</el-input>
			</div>
			<div slot="footer" class="dialog-footer">
				<el-button @click="dialogFormVisible = false">取 消</el-button>
				<el-button type="primary" @click="refuseto()">确 定</el-button>
			</div>
		</el-dialog>
		<el-dialog title="修改认证信息" :visible.sync="dialogFormVisibleR" center width="80%">
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">医院：</span>
				<el-select v-model="hospitalId" style="width:50%;" filterable @change="yiyanBtn()">
					<el-option v-for="item in yyData" :key="item.hospitalId" :label="item.hospitalName"
						:value="item.hospitalId">
					</el-option>
				</el-select>&nbsp;&nbsp;
			</div>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">科室：</span>
				
				<el-tag type="success">{{departmentName}}</el-tag>
				<!-- <el-select v-model="departmentId" style="width:50%;" filterable>
					<el-option v-for="item in ksData" :key="item.departmentId" :label="item.departmentName"
						:value="item.departmentId">
					</el-option>
				</el-select>&nbsp;&nbsp; -->
				<el-cascader class="margin15"v-model="value" :options="ksData" placeholder="请选择科室" style="width:200px;"
					:show-all-levels="false" :change-on-select="true" :props="{value:'departmentId',label:'departmentName', }"
					@change="handleChange1">
				</el-cascader>
			</div>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">真实姓名：</span>
				<el-input style="width:50%;" v-model="realName" type="text" placeholder="请输入真实姓名"></el-input>
			</div>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">电话：</span>
				<el-input style="width:50%;" v-model="phone" type="text" placeholder="请输入电话"></el-input>
			</div>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">性别：</span>
				<el-radio-group v-model="sex">
					<el-radio :label="1">男</el-radio>
					<el-radio :label="2">女</el-radio>
				</el-radio-group>
			</div>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">职称：</span>
				<el-input style="width:50%;" v-model="title" type="text" placeholder="请输入职称"></el-input>
			</div>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">医师执业证书编号：</span>
				<el-input style="width:50%;" v-model="certificateNumber" type="text"
					placeholder="请输入医师执业证书编号"></el-input>
			</div>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">身份证号：</span>
				<el-input style="width:50%;" v-model="idNumber" type="text" placeholder="请输入身份证号"></el-input>
			</div>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">自我介绍：</span>
				<el-input style="width:50%;" v-model="selfIntroduction" type="textarea" :rows="3"
					placeholder="请输入自我介绍"></el-input>
			</div>
			<!-- <div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">图文咨询价格/次(0表示不接受)：</span>
				<el-input style="width:50%;" v-model="imageTextMoney" type="text"
					placeholder="请输入图文咨询价格/次(0表示不接受)"></el-input>
			</div>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">电话咨询价格/次(0表示不接受)：</span>
				<el-input style="width:50%;" v-model="phoneMoney" type="text"
					placeholder="请输入电话咨询价格/次(0表示不接受)"></el-input>
			</div> -->
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">真实头像：</span>
				<div style="display: inline-block;">
					<el-upload class="avatar-uploader" v-model="realAvatar" :action="$http.adornUrlUp('alioss/upload')"
						:show-file-list="false" :on-success="handleAvatarSuccess5">
						<img v-if="realAvatar" :src="realAvatar" class="avatar" style="width: 148px;height: 148px;" />
						<i v-else class="el-icon-plus avatar-uploader-icon" style="font-size: 28px;color: #8c939d"></i>
					</el-upload>
				</div>
			</div>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">身份证正面图：</span>
				<div style="display: inline-block;">
					<el-upload class="avatar-uploader" v-model="idCardFront" :action="$http.adornUrlUp('alioss/upload')"
						:show-file-list="false" :on-success="handleAvatarSuccess1">
						<img v-if="idCardFront" :src="idCardFront" class="avatar" style="width: 148px;height: 148px;" />
						<i v-else class="el-icon-plus avatar-uploader-icon" style="font-size: 28px;color: #8c939d"></i>
					</el-upload>
				</div>
			</div>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">身份证反面图：</span>
				<div style="display: inline-block;">
					<el-upload class="avatar-uploader" v-model="idCardBack" :action="$http.adornUrlUp('alioss/upload')"
						:show-file-list="false" :on-success="handleAvatarSuccess2">
						<img v-if="idCardBack" :src="idCardBack" class="avatar" style="width: 148px;height: 148px;" />
						<i v-else class="el-icon-plus avatar-uploader-icon" style="font-size: 28px;color: #8c939d"></i>
					</el-upload>
				</div>
			</div>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">执业证书图片：</span>
				<div class="imgs" v-for="(item,index) in certificateImage" :key="index">
					<img width="100%" class="images" height="100%" :src="item" alt="">
					<span class="dels">
						<i class="el-icon-delete" @click="clear1(index)"></i>
					</span>
				</div>
				<div class="imgs"
					style=" width:148px;height:148px;border: 1px dashed #c0ccda;border-radius: 6px;text-align: center;line-height: 148px;">
					<el-upload :action="$http.adornUrlUp('alioss/upload')" :show-file-list="false"
						:on-success="handleUploadSuccess3" :on-progress="onprogress1">
						<el-progress v-if="percentage1>0 && percentage1<100" type="circle"
							:percentage="percentage1"></el-progress>
						<i v-else class="el-icon-plus"></i>
					</el-upload>
				</div>
			</div>
			<div slot="footer" class="dialog-footer">
				<el-button @click="dialogFormVisibleR = false">取 消</el-button>
				<el-button type="primary" @click="refusetoUp()">确 定</el-button>
			</div>
		</el-dialog>
		<!-- 服务列表 -->
		<el-dialog title="服务列表" :visible.sync="dialogFormVisibleFw" center width="80%">
			<div>
				<el-button size="mini" type="primary" plain @click="shuaxin()" style="margin: 5px;">
					刷新
				</el-button>
				<el-button size="mini" type="primary" @click="fwClicks()" style="margin: 5px;">
					添加
				</el-button>
			</div>

			<el-table v-loading="tableDataLoading1" :data="fwData.records">
				<el-table-column prop="serviceId" label="编号" width="80" fixed="left">
				</el-table-column>
				<el-table-column prop="serviceType" label="服务类型" width="80">
					<template slot-scope="scope">
						<span v-if="scope.row.serviceType==1">图文</span>
						<span v-if="scope.row.serviceType==2">电话</span>
						<span v-if="scope.row.serviceType==3">语音</span>
						<span v-if="scope.row.serviceType==4">视频</span>
					</template>
				</el-table-column>
				<el-table-column prop="title" label="服务名称">
				</el-table-column>
				<el-table-column prop="remark" label="服务说明">
				</el-table-column>
				<el-table-column prop="img" label="服务图标">
					<template slot-scope="scope">
						<div v-if="scope.row.img == null || scope.row.img == ''">
							暂无图片
						</div>
						<div v-if="scope.row.img" style="display:flex;flex-wrap: wrap;">
							<el-popover placement="top-start" title="" trigger="hover">
								<img style="width: 50px; height: 50px" :src="scope.row.img" alt="" slot="reference">
								<img style="width: 200px; height: auto" :src="scope.row.img" alt="">
							</el-popover>
						</div>
					</template>
				</el-table-column>
				<el-table-column prop="minute" label="时长(小时)/次">
				</el-table-column>
				<el-table-column prop="money" label="价格">
				</el-table-column>
				<el-table-column prop="sort" label="排序">
				</el-table-column>
				<el-table-column prop="createTime" label="创建时间" width="160">
				</el-table-column>
				<el-table-column fixed='right' label="操作" width="160">
					<template slot-scope="scope">
						<el-button size="mini" type="primary" plain :disabled="!isAuth('autonym:update')"
							@click="fwClicks(scope.row)" style="margin: 5px;">
							修改
						</el-button>
						<el-button size="mini" type="danger" :disabled="!isAuth('autonym:delete')"
							@click="choideleteFw(scope.row)" style="margin: 5px;">删除
						</el-button>
					</template>
				</el-table-column>
			</el-table>
			<div style="text-align: center;margin-top: 10px;">
				<el-pagination @size-change="handleSizeChangeF" @current-change="handleCurrentChangeF"
					:page-sizes="[10, 20, 30, 40]" :page-size="limitF" :current-page="pageF"
					layout="total,sizes, prev, pager, next,jumper" :total="fwData.total">
				</el-pagination>
			</div>
		</el-dialog>
		<!-- 添加、修改 服务 -->
		<el-dialog :title="titles" :visible.sync="dialogFormVisibleF" center width="70%">
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">服务类型：</span>
				<el-radio-group v-model="serviceType">
					<el-radio :label="1">图文</el-radio>
					<el-radio :label="2">电话</el-radio>
					<el-radio :label="3">语音</el-radio>
					<el-radio :label="4">视频</el-radio>
				</el-radio-group>
			</div>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">服务名称：</span>
				<el-input style="width:50%;" v-model="title" type="text" placeholder="请输入服务名称"></el-input>
			</div>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">服务说明：</span>
				<el-input style="width:50%;" v-model="remark" type="text" placeholder="请输入服务说明"></el-input>
			</div>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">时长(小时)/次：</span>
				<el-input style="width:50%;" v-model="minute" type="text" placeholder="请输入时长(小时)/次"></el-input>
			</div>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">价格：</span>
				<el-input style="width:50%;" v-model="money" type="text" placeholder="请输入价格"></el-input>
			</div>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">排序：</span>
				<el-input style="width:50%;" v-model="sort" type="text" placeholder="请输入排序"></el-input>
			</div>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">服务图标：</span>
				<div
					style=" width:148px;height:148px;border: 1px dashed #c0ccda;border-radius: 6px;text-align: center;line-height: 148px;display: inline-block;">
					<el-upload class="avatar-uploader" v-model="img" :action="$http.adornUrlUp('alioss/upload')"
						:show-file-list="false" :on-success="handleAvatarSuccess3">
						<img v-if="img" :src="img" class="avatar" style="width: 148px;height: 148px;" />
						<i v-else class="el-icon-plus avatar-uploader-icon" style="font-size: 28px;color: #8c939d"></i>
					</el-upload>
				</div>
			</div>

			<div slot="footer" class="dialog-footer">
				<el-button @click="dialogFormVisibleF = false">取 消</el-button>
				<el-button type="primary" @click="refusetoFw()">确 定</el-button>
			</div>
		</el-dialog>
		<el-dialog title="虚拟号列表" :visible.sync="dialogFormVisibleXmh" center width="80%">
			<div>
				<el-button size="mini" type="primary" plain @click="shuaxinXnh()" style="margin: 5px;">
					刷新
				</el-button>
				<!-- <el-button size="mini" type="primary"  @click="fwClicks()"  style="margin: 5px;">
					添加
				</el-button> -->
			</div>

			<el-table v-loading="tableDataLoading1" :data="fwData.records">
				<el-table-column prop="bindingId" label="编号" width="80" fixed="left">
				</el-table-column>
				<!-- <el-table-column prop="serviceType" label="服务类型" width="80">
					<template slot-scope="scope">
						<span v-if="scope.row.serviceType==1">图文</span>
						<span v-if="scope.row.serviceType==2">电话</span>
						<span v-if="scope.row.serviceType==3">语音</span>
						<span v-if="scope.row.serviceType==4">视频</span>
					</template>
				</el-table-column> -->
				<el-table-column prop="riderPhone" label="手机号">
				</el-table-column>
				<el-table-column prop="indentNumber" label="订单号">
				</el-table-column>

				<el-table-column prop="secretNo" label="虚拟隐私号">
				</el-table-column>
				<el-table-column prop="unbindingTime" label="到期时间">
				</el-table-column>
				<el-table-column prop="createTime" label="创建时间" width="160">
				</el-table-column>
				<el-table-column fixed='right' label="操作" width="160">
					<template slot-scope="scope">
						<el-button size="mini" type="danger" :disabled="!isAuth('locality:delete')"
							@click="choideleteJb(scope.row)" style="margin: 5px;">解绑
						</el-button>
					</template>
				</el-table-column>
			</el-table>
			<div style="text-align: center;margin-top: 10px;">
				<el-pagination @size-change="handleSizeChangeX" @current-change="handleCurrentChangeX"
					:page-sizes="[10, 20, 30, 40]" :page-size="limitF" :current-page="pageF"
					layout="total,sizes, prev, pager, next,jumper" :total="fwData.total">
				</el-pagination>
			</div>
		</el-dialog>
		<!-- 预约时间列表 -->
		<el-dialog title="预约时间列表" :visible.sync="dialogFormVisibleSj" center width="80%">
			<div>
				<el-button size="mini" type="primary" plain @click="shuaxinSj()" style="margin: 5px;">
					刷新
				</el-button>
				<el-button size="mini" type="primary" @click="sjClicks()" style="margin: 5px;">
					添加
				</el-button>
			</div>

			<el-table v-loading="tableDataLoading1" :data="fwData.records">
				<el-table-column prop="timeId" label="编号" width="80" fixed="left">
				</el-table-column>
				<el-table-column prop="optionTime" label="时间">
				</el-table-column>

				<!-- <el-table-column prop="sort" label="排序">
				</el-table-column> -->
				<el-table-column prop="createTime" label="创建时间">
				</el-table-column>
				<el-table-column fixed='right' label="操作" width="160">
					<template slot-scope="scope">
						<el-button size="mini" type="primary" plain :disabled="!isAuth('autonym:update')"
							@click="sjClicks(scope.row)" style="margin: 5px;">
							修改
						</el-button>
						<el-button size="mini" type="danger" :disabled="!isAuth('autonym:delete')"
							@click="choideleteSj(scope.row)" style="margin: 5px;">删除
						</el-button>
					</template>
				</el-table-column>
			</el-table>
			<div style="text-align: center;margin-top: 10px;">
				<el-pagination @size-change="handleSizeChangeT" @current-change="handleCurrentChangeT"
					:page-sizes="[10, 20, 30, 40]" :page-size="limitF" :current-page="pageF"
					layout="total,sizes, prev, pager, next,jumper" :total="fwData.total">
				</el-pagination>
			</div>
		</el-dialog>
		<!-- 添加、修改 服务 -->
		<el-dialog :title="titles" :visible.sync="dialogFormVisibleS" center width="70%">
			
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">时间：</span>
				<el-time-picker
				    v-model="optionTime"
				    :picker-options="{
				      selectableRange: '7:30:00 - 23:30:00'
				    }"
				    placeholder="任意时间点" style="width:50%;">
				  </el-time-picker>
			</div>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">排序：</span>
				<el-input style="width:50%;" v-model="sort" type="text" placeholder="请输入排序"></el-input>
			</div>


			<div slot="footer" class="dialog-footer">
				<el-button @click="dialogFormVisibleS = false">取 消</el-button>
				<el-button type="primary" @click="refusetoSj()">确 定</el-button>
			</div>
		</el-dialog>
		<!-- 患者信息 -->
		<el-dialog title="患者信息" :visible.sync="dialogFormVisibleHz" center width="80%">
			<div>
				<el-button size="mini" type="primary" plain @click="shuaxinHz()" style="margin: 5px;">
					刷新
				</el-button>
			</div>
		
			<el-table v-loading="tableDataLoading1" :data="fwData">
				<el-table-column fixed prop="infoId" label="编号" width="80">
				</el-table-column>
				<el-table-column prop="name" label="姓名" fixed>
					<template slot-scope="scope">
						<span class="nf-link-text" @click="updates(scope.row.userId)">{{ scope.row.name }}</span>
					</template>
				</el-table-column>
				<el-table-column prop="sex" label="性别">
					<template slot-scope="scope">
						<span>{{ scope.row.sex == 1 ? '男' : '女' }}</span>
					</template>
				</el-table-column>
				<el-table-column prop="idNumber" label="证件号码" width="170">
				</el-table-column>
				<el-table-column prop="age" label="年龄">
				</el-table-column>
				<el-table-column prop="weight" label="体重">
				</el-table-column>
				<el-table-column prop="bloodType" label="血型">
				</el-table-column>
				<el-table-column prop="allergyHistory" label="过敏史">
					<template slot-scope="scope">
						<span v-if="scope.row.allergyHistory == 1">有</span>
						<span v-else>无</span>
					</template>
				</el-table-column>
				<el-table-column prop="liverFunction" label="肝功能">
					<template slot-scope="scope">
						<span v-if="scope.row.liverFunction == 1">正常</span>
						<span v-else>异常</span>
					</template>
				</el-table-column>
				<el-table-column prop="renalFunction" label="肾功能">
					<template slot-scope="scope">
						<span v-if="scope.row.renalFunction == 1">正常</span>
						<span v-else>异常</span>
					</template>
				</el-table-column>
				<el-table-column prop="isSmoke" label="吸烟史">
					<template slot-scope="scope">
						<span v-if="scope.row.allergyHistory == 1">有</span>
						<span v-else>无</span>
					</template>
				</el-table-column>
				<el-table-column prop="isDrink" label="饮酒史">
					<template slot-scope="scope">
						<span v-if="scope.row.isDrink == 1">有</span>
						<span v-else>无</span>
					</template>
				</el-table-column>
				<el-table-column prop="isPregnant" label="孕育史">
					<template slot-scope="scope">
						<span v-if="scope.row.isPregnant == 1">怀孕中</span>
						<span v-else-if="scope.row.isPregnant == 2">哺育中</span>
						<span v-else>无</span>
					</template>
				</el-table-column>
				<el-table-column prop="createTime" label="创建时间" width="160">
				</el-table-column>
				<!-- <el-table-column fixed='right' label="操作" width="160">
					<template slot-scope="scope">
						<el-button size="mini" type="primary" plain :disabled="!isAuth('autonym:update')"
							@click="sjClicks(scope.row)" style="margin: 5px;">
							修改
						</el-button>
						<el-button size="mini" type="danger" :disabled="!isAuth('locality:delete')"
							@click="choideleteSj(scope.row)" style="margin: 5px;">删除
						</el-button>
					</template>
				</el-table-column> -->
			</el-table>
			<!-- <div style="text-align: center;margin-top: 10px;">
				<el-pagination @size-change="handleSizeChangeH" @current-change="handleCurrentChangeH"
					:page-sizes="[10, 20, 30, 40]" :page-size="limitF" :current-page="pageF"
					layout="total,sizes, prev, pager, next,jumper" :total="fwData.total">
				</el-pagination>
			</div> -->
		</el-dialog>
	</div>
</template>

<script>
	import {
		jsonp
	} from 'vue-jsonp'
	import {
		provinceAndCityData,
		regionData,
		provinceAndCityDataPlus,
		regionDataPlus,
		CodeToText,
		TextToCode
	} from 'element-china-area-data'
	var cityOptions = []
	var geocoder, map, markersArray = [];
	export default {
		data() {
			return {
				limit: 10,
				page: 1,
				content: '',
				statusT: '',
				statesnum: [{
						value: '',
						label: '全部'
					},
					{
						value: 0,
						label: '待审核'
					}, {
						value: 1,
						label: '审核成功'
					}, {
						value: 2,
						label: '拒绝'
					}
				],
				classify: '',
				classlyList: [{
					value: '',
					label: '全部'
				}, {
					value: 1,
					label: '陪诊认证'
				}, {
					value: 2,
					label: '陪护认证'
				}],
				userNameT: '',
				realNameT: '',
				phoneT: '',
				hospitalNameT: '',
				departmentNameT: '',
				activeName: 'first',
				tableDataLoading: false,
				dialogFormVisible: false,
				tableData: {},
				checkBoxData: [], //多选框选择的值
				shopId: '',
				// ````
				birth: '',
				classifyIds: '',
				phone: '',
				name: '',
				age: '',
				front: '',
				back: '',
				avatar: '',
				address: '',
				dialogFormVisibleR: false,
				userIds: '',
				percentage1: 0,
				certification: [],
				imagePhoto: [],
				info: {
					stockDate: this.getNowTime(), //日期
				},

				authentication: 1,
				workAge: '',
				province: '',
				city: '',
				district: '',
				options: regionData,
				storeAddress: [],
				storeAddre: '请选择城市',
				serviceIds: [], //服务项目

				yyData: [],
				ksData: [],
				details: '',

				// -------
				id: 2,
				userId: '', //用户id
				realAvatar: '', //真实头像
				realName: '', //真实姓名
				idNumber: '', //证件号码
				sex: 1, //性别 1男 2女
				title: '', //职称
				certificateNumber: '', //医师执业证书编号
				departmentId: 14, //科室id
				hospitalId: 5, //医院id
				selfIntroduction: '', //自我介绍
				idCardFront: '', //身份证正面图片
				idCardBack: '', //身份证背面图片
				certificateImage: [], //执业证书图片
				examineRemarks: '', //审核备注
				status: 0, //状态 0待审核 1审核通过 2审核未通过
				imageTextMoney: 20, //图文咨询价格/次(0表示不接受)
				phoneMoney: 30, //电话咨询价格/次(0表示不接受)
				phone: '', //用户手机号
				userName: '', //用户昵称
				departmentName: '', //科室名称
				hospitalName: '', //医院名称

				dialogFormVisibleFw: false,
				tableDataLoading1: false,
				pageF: 1,
				limitF: 10,
				fwData: [],
				dialogFormVisibleF: false,
				serviceId: '', //服务id
				money: '', //价格
				minute: '', //时长(分钟)/次
				serviceType: 1, //价格类型  1图文 2电话 3语音 4视频
				sort: '', //排序
				title: '', //服务名称
				remark: '', //服务说明
				img: '', //服务图标
				titles: '',
				dialogFormVisibleXmh: false,
				dialogFormVisibleSj: false,
				dialogFormVisibleS: false,
				optionTime: '',
				dialogFormVisibleHz:false,
				value:[],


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
			// 多选
			changeFun(val) {
				this.checkBoxData = val;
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
			handleSizeChange(val) {
				this.limit = val;
				this.dataSelect()
			},
			handleCurrentChange(val) {
				this.page = val;
				this.dataSelect()
			},
			handleSizeChangeF(val) {
				this.limitF = val;
				this.fuwuSelect()
			},
			handleCurrentChangeF(val) {
				this.pageF = val;
				this.fuwuSelect()
			},
			handleSizeChangeX(val) {
				this.limitF = val;
				this.xunihaoSelect()
			},
			handleCurrentChangeX(val) {
				this.pageF = val;
				this.xunihaoSelect()
			},
			handleSizeChangeT(val) {
				this.limitF = val;
				this.timeSelect()
			},
			handleCurrentChangeT(val) {
				this.pageF = val;
				this.timeSelect()
			},
			handleSizeChangeH(val) {
				this.limitF = val;
				this.huanzheSelect()
			},
			handleCurrentChangeH(val) {
				this.pageF = val;
				this.huanzheSelect()
			},
			//服务通过
			passClick(id) {
				this.status = 1
				this.content = '同意'
				var ids = id ? [id] : this.checkBoxData.map(item => {
					return item.id
				})
				this.$http({
					url: this.$http.adornUrl(
						`student/auditStudentAuthentication/${ids}/${this.status}/${this.content}`),
					method: 'post',
					data: this.$http.adornData({})
				}).then(({
					data
				}) => {
					if (data.code == 0) {
						this.$message({
							message: '操作成功',
							type: 'success',
							duration: 1500,
							onClose: () => {
								this.content = ''
								this.status = ''
								this.dataSelect()
							}
						})
					} else {
						this.$message({
							message: data.msg,
							type: 'error',
							duration: 1500,
							onClose: () => {
								this.content = ''
								this.status = ''
								this.dataSelect()
							}
						})
					}
				})
			},
			//单条服务通过
			passClicks(row) {
				this.status = 1
				this.content = '同意'
				this.$http({
					url: this.$http.adornUrl('admin/userCertification/auditorUserCertification'),
					method: 'get',
					params: this.$http.adornParams({
						'status': this.status,
						'id': row.id,
						'examineRemarks': '通过'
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
								this.content = ''
								this.status = ''
								this.dataSelect()
							}
						})
					} else {
						this.$message({
							message: data.msg,
							type: 'error',
							duration: 1500,
							onClose: () => {
								this.content = ''
								this.status = ''
								this.dataSelect()
							}
						})
					}
				})
			},
			//审核
			refuseClick(rows) {
				this.status = ''
				this.shopId = rows.id
				this.helpTakeId = rows.userId
				this.content = ''
				this.dialogFormVisible = true
			},
			refuseto() {
				if (this.status == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请选择审核结果',
						type: 'warning'
					});
					return
				}
				if (this.status == 2) {
					if (this.content == '') {
						this.$notify({
							title: '提示',
							duration: 1800,
							message: '请输入拒绝理由',
							type: 'warning'
						});
						return
					}
				}


				this.$http({
					url: this.$http.adornUrl('admin/userCertification/auditorUserCertification'),
					method: 'post',
					params: this.$http.adornParams({
						'status': this.status,
						'id': this.shopId,
						'examineRemarks': this.content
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
								this.content = ''
								this.status = ''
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
			},
			// 查询
			select() {
				this.page = 1
				this.limit = 10
				this.dataSelect()
			},
			// 重置
			cleans() {
				this.statusT = ''
				this.userNameT = ''
				this.realNameT = ''
				this.phoneT = ''
				this.hospitalNameT = ''
				this.departmentNameT = ''
				this.dataSelect()
			},
			// 获取派单数据列表
			dataSelect() {
				this.tableDataLoading = true
				this.$http({
					url: this.$http.adornUrl('admin/userCertification/getUserCertificationList'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'limit': this.limit,
						'status': this.statusT,
						'userName': this.userNameT,
						'realName': this.realNameT,
						'hospitalName': this.hospitalNameT,
						'departmentName': this.departmentNameT,
						'phone': this.phoneT,

					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					this.tableData = data.data
				})
			},
			// 修改实名信息
			updateClicks(row) {
				this.ids = row.id
				this.userId = row.userId
				this.realAvatar = row.realAvatar
				this.realName = row.realName
				this.idNumber = row.idNumber
				this.sex = row.sex
				this.title = row.title
				this.certificateNumber = row.certificateNumber
				this.departmentId = Number(row.departmentId)
				this.departmentName = row.departmentName
				this.hospitalId = row.hospitalId
				this.selfIntroduction = row.selfIntroduction
				this.idCardFront = row.idCardFront
				this.idCardBack = row.idCardBack
				this.imageTextMoney = row.imageTextMoney
				this.phoneMoney = row.phoneMoney
				this.phone = row.phone
				if (row.certificateImage) {
					this.certificateImage = row.certificateImage.split(',')
				} else {
					this.certificateImage = []
				}
				this.value = []
				this.yiyuanSelect()
				this.keshiSelect()
				this.dialogFormVisibleR = true
			},
			refusetoUp() {

				if (this.title == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '职称不能为空',
						type: 'warning'
					});
					return
				}
				if (this.realName == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '真实姓名不能为空',
						type: 'warning'
					});
					return
				}
				if (this.phone == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '电话不能为空',
						type: 'warning'
					});
					return
				}
				if (this.realAvatar == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '真实头像不能为空',
						type: 'warning'
					});
					return
				}
				if (this.sex == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '性别不能为空',
						type: 'warning'
					});
					return
				}
				if (this.selfIntroduction == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '自我介绍不能为空',
						type: 'warning'
					});
					return
				}

				if (this.hospitalId === '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '医院不能为空',
						type: 'warning'
					});
					return
				}
				if (this.departmentId === '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '科室不能为空',
						type: 'warning'
					});
					return
				}
				if (this.idNumber == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '身份证号不能为空',
						type: 'warning'
					});
					return
				}

				if (this.idCardFront == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '身份证正面不能为空',
						type: 'warning'
					});
					return
				}
				if (this.idCardBack == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '身份证反面图不能为空',
						type: 'warning'
					});
					return
				}
				if (this.certificateNumber == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '医师执业证书编号不能为空',
						type: 'warning'
					});
					return
				}
				// if (this.imageTextMoney === '') {
				// 	this.$notify({
				// 		title: '提示',
				// 		duration: 1800,
				// 		message: '图文咨询价格/次不能为空',
				// 		type: 'warning'
				// 	});
				// 	return
				// }
				// if (this.phoneMoney == '') {
				// 	this.$notify({
				// 		title: '提示',
				// 		duration: 1800,
				// 		message: '电话咨询价格/次不能为空',
				// 		type: 'warning'
				// 	});
				// 	return
				// }
				if (this.certificateImage.length == 0) {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '执业证书图片不能为空',
						type: 'warning'
					});
					return
				}

				this.$http({
					url: this.$http.adornUrl('admin/userCertification/updateUserCertification'),
					method: 'post',
					data: this.$http.adornData({
						'userId': this.userId,
						'realAvatar': this.realAvatar,
						'realName': this.realName,
						'phone': this.phone,
						'sex': this.sex,
						'idNumber': this.idNumber,
						'certificateImage': this.certificateImage.toString(),
						'age': this.age,
						'idCardFront': this.idCardFront,
						'idCardBack': this.idCardBack,
						'imageTextMoney': this.imageTextMoney,
						'phoneMoney': this.phoneMoney,
						'id': this.ids,
						'title': this.title,
						'certificateNumber': this.certificateNumber,
						'departmentId': this.departmentId,
						'hospitalId': this.hospitalId,
						'selfIntroduction': this.selfIntroduction,

					}, false, 'from')
				}).then(({
					data
				}) => {
					if (data.code == 0) {
						this.$message({
							message: '操作成功',
							type: 'success',
							duration: 1500,
							onClose: () => {
								this.dialogFormVisibleR = false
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
			// 修改弹框
			handleAvatarSuccess1(file, fileList) {
				this.idCardFront = file.data
			},
			handleAvatarSuccess2(file, fileList) {
				this.idCardBack = file.data
			},
			handleAvatarSuccess3(file, fileList) {
				this.img = file.data
			},
			handleAvatarSuccess5(file, fileList) {
				this.realAvatar = file.data
			},
			// 获取省市区
			handleChange55(value) {
				value = this.$refs['cascaderAddr'].currentLabels
				this.province = value[0]
				this.city = value[1]
				this.district = value[2]
				if (this.city == '市辖区') {
					this.city = this.province
				}
				console.log(this.$refs['cascaderAddr'].currentLabels)
			},
			//上传成功
			handleUploadSuccess3(file, fileList) {
				this.certificateImage.push(file.data)
				console.log('this.contentImg', this.certification)
			},
			// 删除
			clear1(index) {
				this.certificateImage.splice(index, 1);
			},
			onprogress1(event, file, fileList) {
				this.percentage1 = parseInt(event.percent)
			},
			// 删除信息
			choidelete(row) {
				let delid = row.id
				this.$confirm(`确定删除此条信息?`, '提示', {
					confirmButtonText: '确定',
					cancelButtonText: '取消',
					type: 'warning'
				}).then(() => {
					this.$http({
						url: this.$http.adornUrl('admin/userCertification/deleteCertification'),
						method: 'post',
						params: this.$http.adornParams({
							'id': delid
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
				}).catch(() => {})
			},

			// 获取医院列表
			yiyuanSelect() {
				this.$http({
					url: this.$http.adornUrl('admin/hospital/getHospitalList'),
					method: 'get',
					params: this.$http.adornParams({
						'page': 1,
						'limit': 100,
						// 'phone': this.phone1,
						// 'status': this.status1,
						'hospitalName': '',
						// 'gameId':this.gameId
					})
				}).then(({
					data
				}) => {
					let returnData = data.data
					this.yyData = returnData.records
				})
			},
			// 获取科室列表
			keshiSelect() {
				this.$http({
					url: this.$http.adornUrl('admin/department/getDepartmentList'),
					method: 'get',
					params: this.$http.adornParams({
						'page': 1,
						'limit': 100,
						
					})
				}).then(({
					data
				}) => {
					if(data.data.length>0){
						for(var i in data.data){
							data.data[i].children = data.data[i].departmentsList
						}
					}
					let returnData = data.data
					
					this.ksData = returnData
					
					
					
				})
			},
			yiyanBtn() {
				this.departmentId = ''
				this.keshiSelect()
			},
			// 服务列表 弹框
			fuwuClicks(row) {
				this.pageF = 1
				this.userId = row.userId
				this.fuwuSelect()
				this.dialogFormVisibleFw = true

			},
			shuaxin() {
				this.pageF = 1
				this.fuwuSelect()
			},
			// 获取服务项目
			fuwuSelect() {
				this.tableDataLoading1 = true
				this.$http({
					url: this.$http.adornUrl('admin/doctorMoney/getDoctorMoneyList'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.pageF,
						'limit': this.limitF,
						'userId': this.userId,
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading1 = false
					let returnData = data.data
					this.fwData = returnData
				})
			},
			// 服务添加、修改 弹框
			fwClicks(row) {
				if (row) {
					this.serviceId = row.serviceId
					this.money = row.money
					this.minute = row.minute
					this.serviceType = row.serviceType
					this.sort = row.sort
					this.title = row.title
					this.remark = row.remark
					this.img = row.img
					this.titles = '修改服务'
				} else {
					this.serviceId = ''
					this.money = '' //价格
					this.minute = '' //时长(分钟)/次
					this.serviceType = '' //价格类型  1图文 2电话 3语音 4视频
					this.sort = '' //排序
					this.title = '' //服务名称
					this.remark = '' //服务说明
					this.img = '' //服务图标
					this.titles = '添加服务'
				}
				this.dialogFormVisibleF = true
			},
			// 服务添加、修改
			refusetoFw() {
				// if (this.phoneMoney == '') {
				// 	this.$notify({
				// 		title: '提示',
				// 		duration: 1800,
				// 		message: '电话咨询价格/次不能为空',
				// 		type: 'warning'
				// 	});
				// 	return
				// }
				// if (this.certificateImage.length == 0) {
				// 	this.$notify({
				// 		title: '提示',
				// 		duration: 1800,
				// 		message: '执业证书图片不能为空',
				// 		type: 'warning'
				// 	});
				// 	return
				// }

				this.$http({
					url: this.$http.adornUrl('admin/doctorMoney/saveDoctorMoney'),
					method: 'post',
					data: this.$http.adornData({
						'userId': this.userId,
						'serviceId': this.serviceId,
						'money': this.money,
						'minute': this.minute,
						'serviceType': this.serviceType,
						'sort': this.sort,
						'title': this.title,
						'remark': this.remark,
						'img': this.img,

					}, false, 'from')
				}).then(({
					data
				}) => {
					if (data.code == 0) {
						this.$message({
							message: '操作成功',
							type: 'success',
							duration: 1500,
							onClose: () => {
								this.dialogFormVisibleF = false
								this.fuwuSelect()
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
			// 删除服务信息
			choideleteFw(row) {
				let delid = row.id
				this.$confirm(`确定删除此条信息?`, '提示', {
					confirmButtonText: '确定',
					cancelButtonText: '取消',
					type: 'warning'
				}).then(() => {
					this.$http({
						url: this.$http.adornUrl('admin/userCertification/deleteCertification'),
						method: 'post',
						params: this.$http.adornParams({
							'id': delid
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
									this.fuwuSelect()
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
				}).catch(() => {})
			},
			// 虚拟号 弹框
			xunihaoClicks(row) {
				this.pageF = 1
				this.userId = row.userId
				this.xunihaoSelect()
				this.dialogFormVisibleXmh = true

			},
			shuaxinXnh() {
				this.pageF = 1
				this.xunihaoSelect()
			},
			// 获取虚拟号
			xunihaoSelect() {
				this.tableDataLoading1 = true
				this.$http({
					url: this.$http.adornUrl('admin/bindingPhone/getBindingPhoneList'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.pageF,
						'limit': this.limitF,
						'userId': this.userId,
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading1 = false
					let returnData = data.data
					this.fwData = returnData
				})
			},
			// 解绑虚拟号
			choideleteJb(row) {
				let delid = row.indentId
				this.$confirm(`确定解绑此虚拟号?`, '提示', {
					confirmButtonText: '确定',
					cancelButtonText: '取消',
					type: 'warning'
				}).then(() => {
					this.$http({
						url: this.$http.adornUrl('admin/bindingPhone/unbindPhone'),
						method: 'get',
						params: this.$http.adornParams({
							'indentId': delid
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
									this.xunihaoSelect()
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
				}).catch(() => {})
			},
			// 预约时间 弹框
			timeClicks(row) {
				this.pageF = 1
				this.userId = row.userId
				this.timeSelect()
				this.dialogFormVisibleSj = true

			},
			shuaxinSj() {
				this.pageF = 1
				this.timeSelect()
			},
			// 获取预约时间
			timeSelect() {
				this.tableDataLoading1 = true
				this.$http({
					url: this.$http.adornUrl('admin/doctorTime/getDoctorTimeList'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.pageF,
						'limit': this.limitF,
						'userId': this.userId,
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading1 = false
					let returnData = data.data
					this.fwData = returnData
				})
			},
			// 预约时间添加、修改 弹框
			sjClicks(row) {
				if (row) {
					this.serviceId = row.timeId
					this.optionTime = row.optionTime

					this.titles = '修改预约时间'
				} else {
					this.serviceId = ''
					this.optionTime = '' //价格

					this.titles = '添加预约时间'
				}
				this.dialogFormVisibleS = true
			},
			// 预约时间添加、修改
			refusetoSj() {
				// if (this.optionTime == '') {
				// 	this.$notify({
				// 		title: '提示',
				// 		duration: 1800,
				// 		message: '时间不能为空',
				// 		type: 'warning'
				// 	});
				// 	return
				// }

				this.$http({
					url: this.$http.adornUrl('admin/doctorTime/saveDoctorTime'),
					method: 'post',
					data: this.$http.adornData({
						'userId': this.userId,
						'timeId': this.serviceId,
						'optionTime': this.optionTime,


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
								this.dialogFormVisibleS = false
								this.timeSelect()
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
			// 删除预约时间信息
			choideleteSj(row) {
				let delid = row.id
				this.$confirm(`确定删除此条信息?`, '提示', {
					confirmButtonText: '确定',
					cancelButtonText: '取消',
					type: 'warning'
				}).then(() => {
					this.$http({
						url: this.$http.adornUrl('admin/userCertification/deleteCertification'),
						method: 'post',
						params: this.$http.adornParams({
							'id': delid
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
									this.timeSelect()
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
				}).catch(() => {})
			},
			// 患者信息弹框
			huanzheBtn(row){
				this.pageF = 1
				this.userId = row.id
				this.huanzheSelect()
				this.dialogFormVisibleHz = true
			},
			shuaxinHz() {
				this.pageF = 1
				this.huanzheSelect()
			},
			// 获取患者信息
			huanzheSelect() {
				this.fwData = []
				this.tableDataLoading1 = true
				this.$http({
					url: this.$http.adornUrl('admin/suffererInfo/doctorSufferList'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.pageF,
						'limit': this.limitF,
						'doctorId': this.userId,
						'sufferName':'',
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading1 = false
					let returnData = data.data
					this.fwData = returnData
				})
			},
			handleChange1(value) {
			  this.value.forEach(element => {
				  console.log('element',element)
			    this.departmentId = element;
				
			  });
			  for(var i in this.ksData){
			  	if(this.value[0]==this.ksData[i].departmentId){
			  		for(var j in this.ksData[i].departmentsList){
			  			if(this.value[1]==this.ksData[i].departmentsList[j].departmentId){
							this.departmentName = this.ksData[i].departmentsList[j].departmentName
						}
			  		}
			  		
			  	}
			  	
			  }
			  // console.log('departmentName',)
			},

		},
		mounted() {
			this.dataSelect()
			this.yiyuanSelect()
		}
	};
</script>

<style scoped>
.nf-autonym-page {
	overflow-x: hidden;
}

.nf-autonym-filter__body {
	display: flex;
	align-items: flex-end;
	justify-content: space-between;
	flex-wrap: wrap;
	gap: 12px;
}

.nf-autonym-filter__fields {
	display: flex;
	flex-wrap: wrap;
	align-items: center;
	gap: 12px 16px;
	flex: 1;
}

.nf-autonym-filter__item {
	display: flex;
	align-items: center;
}

.nf-autonym-filter__label {
	font-size: 13px;
	color: #606266;
	white-space: nowrap;
	margin-right: 8px;
}

.nf-autonym-filter__input {
	width: 180px;
}

.nf-autonym-filter__select {
	width: 150px;
}

.nf-autonym-filter__actions {
	display: flex;
	align-items: center;
	gap: 8px;
	flex-shrink: 0;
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

.imgs {
		position: relative;
		border-radius: 6px;
		width: 148px;
		height: 148px;
		margin-right: 10px;
		display: inline-block;
	}

	.dels {
		position: absolute;
		top: 0;
		left: 0;
		display: none;
	}

	.dels .el-icon-delete {
		line-height: 148px;
		padding-left: 58px;
		font-size: 25px;
		color: #fff;
	}

	.imgs:hover .dels {
		width: 100%;
		height: 100%;
		background: #000;
		display: block;
		opacity: 0.5;
	}
</style>