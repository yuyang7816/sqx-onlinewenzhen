<template>
	<div class="nf-page nf-universal-mission-page">
		<!-- hero：badge + 标题 + 说明 + 底细条 -->
		<div class="nf-page-hero">
			<span class="nf-page-hero__badge">医院 / 科室</span>
			<h2 class="nf-page-hero__title">医院管理</h2>
			<p class="nf-page-hero__desc">管理医院基础信息与科室配置，支持按名称筛选、添加编辑及科室关联</p>
		</div>

		<!-- 筛选白卡 -->
		<div class="nf-filter-card nf-um-filter">
			<div class="nf-filter-card__head">
				<i class="el-icon-search"></i>筛选查询
			</div>
			<div class="nf-um-filter__body">
				<div class="nf-um-filter__fields">
					<div class="nf-um-filter__item">
						<span class="nf-um-filter__label">医院名称：</span>
						<el-input class="nf-um-filter__input" @keydown.enter.native="select1"
							placeholder="请输入医院名称" v-model="content1">
						</el-input>
					</div>
				</div>
				<div class="nf-um-filter__actions">
					<el-button type="primary" size="small" icon="el-icon-search" @click="select1">查询</el-button>
					<el-button type="primary" size="small" icon="el-icon-refresh-left" @click="cleans">重置</el-button>
					<el-button type="primary" size="small" icon="el-icon-plus" :disabled="!isAuth('universalMission:add')"
						@click="classifyStair(1)">添加</el-button>
				</div>
			</div>
		</div>

		<!-- tabs 零 margin -->
		<el-tabs v-model="activeName" @tab-click="handleClick" class="nf-um-tabs">
			<el-tab-pane label="医院管理" name="first">
				<!-- 表格白卡 -->
				<div class="nf-table-card">
			<el-table v-loading="tableDataLoading" :data="tableData.records" stripe>
				<el-table-column fixed prop="hospitalId" label="编号"></el-table-column>
				<el-table-column fixed prop="hospitalName" label="医院名称"></el-table-column>
				<el-table-column prop="hospitalImg" label="医院图片" width="180">
					<template slot-scope="scope">
						<span v-if="scope.row.hospitalImg">
							<img v-for="(item,index) in scope.row.hospitalImg.split(',')" :key="index" :src="item"
								width="40" height="40" style="margin:3px" />
						</span>
						　
					</template>
				</el-table-column>
				<el-table-column prop="hospitalLevel" label="医院等级"></el-table-column>
				<el-table-column prop="hospitalType" label="医院类型"></el-table-column>
				<el-table-column prop="hospitalDetails" label="医院简介" width="200">
					<template slot-scope="scope">
						<el-popover placement="top-start" title="" trigger="hover">
							<div style="display: -webkit-box;-webkit-box-orient: vertical;-webkit-line-clamp: 3;overflow: hidden;max-height:80px;"
								slot="reference">{{scope.row.hospitalDetails}}</div>
							<div style="width:500px;height: auto;">{{scope.row.hospitalDetails}}</div>
						</el-popover>
					</template>
				</el-table-column>
				<el-table-column prop="departmentDetails" label="重点科室" width="200">
					<template slot-scope="scope">
						<el-popover placement="top-start" title="" trigger="hover">
							<div style="display: -webkit-box;-webkit-box-orient: vertical;-webkit-line-clamp: 3;overflow: hidden;max-height:80px;"
								slot="reference">{{scope.row.departmentDetails}}</div>
							<div style="width:500px;height: auto;">{{scope.row.departmentDetails}}</div>
						</el-popover>
					</template>
				</el-table-column>
				<el-table-column prop="sort" label="排序"></el-table-column>
				<el-table-column prop="province" label="省"></el-table-column>
				<el-table-column prop="city" label="市"></el-table-column>
				<el-table-column prop="district" label="区"></el-table-column>
				<el-table-column prop="addressDetails" label="详细地址" width="160"></el-table-column>
				<el-table-column prop="hospitalLng" label="经度" width="160"></el-table-column>
				<el-table-column prop="hospitalLat" label="纬度" width="160"></el-table-column>
				<!-- <el-table-column fixed="right" prop="isEnable" label="状态" width="100">
					<template slot-scope="scope">
						<span style="color: #01c3c5;" v-if="scope.row.isEnable === 1 ">开启</span>
						<span style="color: #01c3c5;" v-if="scope.row.isEnable === 0 ">关闭</span>
					</template>
				</el-table-column> -->
				<el-table-column prop="isEnable" label="状态" fixed="right">
					<template slot-scope="scope">
						<el-switch v-model="scope.row.isEnable" @change="change(scope.row)"
							:disabled="!isAuth('universalMission:update')" :active-value="openValue2"
							:inactive-value="closeValue2" active-color="#01c3c5" inactive-color="#ff4949">
						</el-switch>

					</template>
				</el-table-column>
				<el-table-column fixed="right" label="操作" width="180">
					<template slot-scope="scope">

						<el-button size="mini" type="primary" :disabled="!isAuth('universalMission:update')"
							@click="classifyStair(2, scope.row)" style="margin: 3px;">编辑
						</el-button>
						<el-button size="mini" type="danger" :disabled="!isAuth('universalMission:delete')"
							@click="deleteStair(scope.row)" style="margin: 3px;">删除
						</el-button>
						<el-button size="mini" type="primary" @click="classifyQx(scope.row)" style="margin: 3px;">科室管理
						</el-button>
					</template>
				</el-table-column>
			</el-table>
					<div class="nf-table-card__pager">
						<el-pagination @size-change="handleSizeChange" @current-change="handleCurrentChange"
							:page-sizes="[10, 20, 30, 40]" :page-size="limit" :current-page="page"
							layout="total,sizes, prev, pager, next" :total="tableData.total">
						</el-pagination>
					</div>
				</div>
			</el-tab-pane>
		</el-tabs>

		<!-- 添加、修改医院 -->
		<el-dialog :title="titles" :visible.sync="dialogFormVisible" center width="70%">
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">医院名称：</span>
				<el-input style="width:50%;" v-model="hospitalName" type="text" placeholder="请输入医院名称"></el-input>
			</div>
			<div style="margin-bottom: 10px;display:flex;">
				<span style="width: 200px;display: inline-block;text-align: right;">医院LOGO：</span>
				<div class="imgs" v-for="(item,index) in icon" :key="index">
					<img width="100%" class="images" height="100%" :src="item" alt="">
					<span class="dels">
						<i class="el-icon-delete" @click="clear2(index)"></i>
					</span>
				</div>

				<div class="imgs" style="width: 50%;" v-if="icon.length==0">
					<el-upload :action="$http.adornUrl('alioss/upload')" list-type="picture-card"
						:show-file-list="false" :on-success="handleUploadSuccess2" :on-progress="onprogress2">
						<el-progress v-if="percentage2>0 && percentage2<100" type="circle" :percentage="percentage2">
						</el-progress>
						<i v-else class="el-icon-plus"></i>
					</el-upload>
				</div>
			</div>
			<div style="margin-bottom: 10px;display:flex;">
				<span style="width: 200px;display: inline-block;text-align: right;">医院图片：</span>
				<div class="imgs" v-for="(item,index) in hospitalImg" :key="index">
					<img width="100%" class="images" height="100%" :src="item" alt="">
					<span class="dels">
						<i class="el-icon-delete" @click="clear(index)"></i>
					</span>
				</div>

				<div class="imgs" style="width: 50%;" v-if="hospitalImg.length==0">
					<el-upload :action="$http.adornUrl('alioss/upload')" list-type="picture-card"
						:show-file-list="false" :on-success="handleUploadSuccess" :on-progress="onprogress1">
						<el-progress v-if="percentage1>0 && percentage1<100" type="circle" :percentage="percentage1">
						</el-progress>
						<i v-else class="el-icon-plus"></i>
					</el-upload>
				</div>
			</div>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">医院等级：</span>
				<el-select v-model="hospitalLevel" style="width:50%;">
					<el-option v-for="item in djData" :key="item.value" :label="item.value" :value="item.value">
					</el-option>
				</el-select>
			</div>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">医院类型：</span>
				<el-select v-model="hospitalType" style="width:50%;">
					<el-option v-for="item in lxData" :key="item.value" :label="item.value" :value="item.value">
					</el-option>
				</el-select>&nbsp;&nbsp;&nbsp;
			</div>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">医院简介：</span>
				<el-input style="width:50%;" v-model="hospitalDetails" type="textarea" :rows="4"
					placeholder="请输入医院简介"></el-input>
			</div>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">重点科室：</span>
				<el-input style="width:50%;" v-model="departmentDetails" type="textarea" :rows="4"
					placeholder="请输入重点科室"></el-input>
			</div>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">排序：</span>
				<el-input style="width:50%;" v-model="sort" type="number" min="0" placeholder="请输入排序"></el-input>
			</div>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">服务地区：</span>
				<el-cascader style="width:50%" size="large" :options="options" ref="cascaderAddr" v-model="storeAddress"
					:placeholder="storeAddre" @change="handleChange55" :value="storeAddre">
				</el-cascader>
			</div>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">详细地址：</span>
				<el-input v-model="addressDetails" @keydown.enter.native="selectDt" style="width:50%;"
					placeholder="请输入详细地址">
				</el-input>
			</div>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">纬度：</span>
				<el-input v-model="latitude" style="width:50%;" placeholder="请输入纬度" disabled></el-input>
			</div>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">经度：</span>
				<el-input v-model="longitude" style="width:50%;" placeholder="请输入经度" disabled></el-input>
			</div>
			<div>
				<div id="container1" style="width:80%;height:500px;margin-left: 10%;"></div>
			</div>
			<div slot="footer" class="dialog-footer">
				<el-button @click="dialogFormVisible = false">取 消</el-button>
				<el-button type="primary" @click="StairNoticeTo()">确 定</el-button>
			</div>
		</el-dialog>
		<!-- 科室管理弹框 -->
		<el-dialog title="科室管理" :visible.sync="dialogFormVisible2" center width="70%">
			<!-- <div style="display: inline-block;margin: 3px;">
				<div style="position: relative;display: inline-block;">
					<span>科室名称：</span>
					<el-input style="width: 200px;" @keydown.enter.native="selectKs" placeholder="请输入科室名称"
						v-model="departmentNameT"></el-input>&nbsp;&nbsp;
				</div>
			</div> -->
			<div style="text-align: right;margin: 10px;">
				<el-button style="margin-left:15px;" size="mini" type="primary" plain icon="document" @click="selectKs">刷新
				</el-button>
				<!-- <el-button style="margin-left:15px;" size="mini" type="primary" icon="document" @click="cleansKs">重置
				</el-button> -->
				<el-button style="margin:0 0 20px 20px;" :disabled="!isAuth('universalMission:add')" size="mini"
					type="primary" icon="document" @click="compile(1)">选取科室</el-button>
				<!-- <el-upload   :action="$http.adornUrl('admin/department/departmentListExcelIn?hospitalId='+hospitalId)" :headers="{'token':token}"  :on-success="handleUploadSuccessExcel" style="display: inline-block;margin:10px;" :show-file-list="false" >
					<el-button style='margin-left:15px;' size="mini" type="warning" icon="document" plain >导入Excel
					</el-button>
				</el-upload>
				<el-button style='margin-left:15px;' size="mini" type="warning" icon="document" @click="exportBtn" >导出Excel
				</el-button>
				<el-button style='margin-left:15px;' size="mini" type="info" icon="document" >
					<a :href="urlDr" style="color: #fff;text-decoration:none">下载导入模板</a>
				</el-button> -->
			</div>
			<el-table v-loading="tableDataLoadingK" :data="tableDataK"  row-key="departmentId"  default-expand-all
    :tree-props="{children: 'departmentsList', hasChildren: 'hasChildren'}">
				<el-table-column fixed prop="departmentId" label="编号" width="100">
				</el-table-column>
				<el-table-column prop="img" label="图片">
					<template slot-scope="scope">
						　　<img v-if="scope.row.img" :src="scope.row.img" width="60" height="60" />
					</template>
				</el-table-column>
				<el-table-column prop="familiar" label="是否常见">
					<template slot-scope="scope">
						<div v-if="scope.row.familiar==1">是</div>
						<div v-else>否</div>
					</template>
				</el-table-column>
				<el-table-column prop="departmentName" label="科室名称">
				</el-table-column>
				<el-table-column prop="remark" label="描述">
				</el-table-column>
				<el-table-column prop="sort" label="排序">
				</el-table-column>
				<el-table-column prop="createTime" label="创建时间" width="160">
				</el-table-column>
				<!-- <el-table-column prop="departmentId" label="编号"></el-table-column>
				<el-table-column prop="departmentName" label="科室名称"></el-table-column>

				<el-table-column prop="sort" label="排序"></el-table-column>
				<el-table-column prop="isEnable" label="状态" width="100">
					<template slot-scope="scope">
						<span style="color: #01c3c5;" v-if="scope.row.isEnable === 1 ">开启</span>
						<span style="color: #01c3c5;" v-if="scope.row.isEnable === 0 ">关闭</span>
					</template>
				</el-table-column>
				<el-table-column label="操作" width="180">
					<template slot-scope="scope">
						<el-button size="mini" type="primary" @click="classifyQxEr(scope.row)" style="margin: 3px;">二级科室
						</el-button>
						<el-button size="mini" type="primary" :disabled="!isAuth('universalMission:update')"
							@click="compile(2, scope.row)" style="margin: 3px;">编辑
						</el-button>
						<el-button size="mini" type="danger" :disabled="!isAuth('universalMission:delete')"
							@click="deleteStairKs(scope.row,1)" style="margin: 3px;">删除
						</el-button>
					</template>
				</el-table-column> -->
			</el-table>
			<!-- <div style="text-align: center;margin-top: 10px;">
				<el-pagination @size-change="handleSizeChangeK1" @current-change="handleCurrentChangeK1"
					:page-sizes="[10, 20, 30, 40]" :page-size="limitK1" :current-page="pageK1"
					layout="total,sizes, prev, pager, next" :total="tableDataK.total">
				</el-pagination>
			</div> -->
		</el-dialog>
		<!-- 二级科室 -->
		<el-dialog title="二级科室" :visible.sync="dialogFormVisibleEr" center width="60%">
			<div style="text-align: right;margin-right:10px">
				<el-button style="margin-left:15px;" size="mini" type="primary" icon="document" @click="selectKsEr">刷新
				</el-button>
			</div>
			<el-table v-loading="tableDataLoadingK2" :data="tableDataK2.records">
				<el-table-column prop="departmentId" label="编号"></el-table-column>
				<el-table-column prop="departmentName" label="科室名称"></el-table-column>

				<el-table-column prop="sort" label="排序"></el-table-column>

				<!-- <el-table-column prop="isEnable" label="状态" width="100">
					<template slot-scope="scope">
						<span style="color: #01c3c5;" v-if="scope.row.isEnable === 1 ">开启</span>
						<span style="color: #01c3c5;" v-if="scope.row.isEnable === 0 ">关闭</span>
					</template>
				</el-table-column> -->
				<el-table-column label="操作" width="180">
					<template slot-scope="scope">
						<el-button size="mini" type="primary" :disabled="!isAuth('universalMission:update')"
							@click="compile(2, scope.row)" style="margin: 3px;">编辑
						</el-button>
						<el-button size="mini" type="danger" :disabled="!isAuth('universalMission:delete')"
							@click="deleteStairKs(scope.row,2)" style="margin: 3px;">删除
						</el-button>
					</template>
				</el-table-column>
			</el-table>
			<div style="text-align: center;margin-top: 10px;">
				<el-pagination @size-change="handleSizeChangeK2" @current-change="handleCurrentChangeK2"
					:page-sizes="[10, 20, 30, 40]" :page-size="limitK2" :current-page="pageK2"
					layout="total,sizes, prev, pager, next" :total="tableDataK2.total">
				</el-pagination>
			</div>
		</el-dialog>
		<!-- 添加 -->
		<el-dialog :title="titles" :visible.sync="dialogFormVisible3" center>
			<div>
				<span style="width: 200px;display: inline-block;text-align: right;">选择科室：</span>
				<el-tree :data="menuList" :props="menuListTreeProps" node-key="departmentId" ref="menuListTree" style="margin-left: 200px;"
					:default-expand-all="true" show-checkbox>
				</el-tree>
			</div>
			<!-- <div style = "margin-bottom: 10px;" v-if="titles=='添加科室'">
				<span style = "width: 200px;display: inline-block;text-align: right;">选择分类：</span>
				<el-select v-model = "parentIdnum" placeholder = "请选择分类" style = "width:50%;">
				  <el-option v-for = "item in classnum" :key = "item.value" :label = "item.label" :value = "item.value">
				  </el-option>
				</el-select>
			</div>
			<div style="margin-bottom: 10px;" v-if = "titles=='添加科室'&&parentIdnum==1">
				<span style="width: 200px;display: inline-block;text-align: right;">上级科室：</span>
				<el-select v-model = "parentIds" placeholder = "请选择上级科室" style = "width:50%;" @change = "handleChange(parentIds)">
				  <el-option v-for = "item in tableDataKList" :key = "item.departmentId" :label = "item.departmentName" :value = "item.departmentId">
				  </el-option>
				</el-select>
			</div>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">科室名称：</span>
				<el-input style="width:50%;" v-model="departmentName" type="text" placeholder="请输入科室名称"></el-input>
			</div>
			<div style="margin-bottom: 10px;">
				<span style="width: 200px;display: inline-block;text-align: right;">排序：</span>
				<el-input style="width:50%;" v-model="sort" type="number" min="0" placeholder="请输入排序"></el-input>
			</div> -->
			<div slot="footer" class="dialog-footer">
				<el-button @click="dialogFormVisible3 = false">取 消</el-button>
				<el-button type="primary" @click="CompileNoticeTo()">确 定</el-button>
			</div>
		</el-dialog>

	</div>
</template>

<script>
	import {
		quillEditor
	} from 'vue-quill-editor'
	import 'quill/dist/quill.core.css'
	import 'quill/dist/quill.snow.css'
	import 'quill/dist/quill.bubble.css'
	import quillConfig from '../locality/quill-config.js'
	import axios from 'axios';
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
	// import {
	// 	registry
	// } from 'gulp'
	var cityOptions = []
	var geocoder, map, markersArray = [];
	export default {
		components: {
			quillEditor
		},
		data() {
			return {
				dialogVisible: false,
				totalMoney: 0,
				limit: 10,
				page: 1,
				size1: 10,
				page1: 1,
				phone1: '',
				status1: 0,
				describes: '',
				taskNum: '',
				taskMoney: '',
				statesnum: [{
						label: '全部',
						value: 0
					},
					{
						label: '待接单',
						value: 2
					},
					{
						label: '进行中',
						value: 3
					},
					{
						label: '已完成',
						value: 4
					},
					{
						label: '已取消',
						value: 5
					},
				],

				helpMaintainId: '',
				content1: '',
				classifyIcon: '',
				classifyId: '',
				classifyUrl: '',
				classifyName: '',
				classifyDeatilsName: '',
				activeName: 'first',
				tableDataLoading4: false,
				tableDataLoading: false,
				tableDataLoadingK: false,
				tableDataLoadingK2: false,
				dialogFormVisible: false,
				dialogFormVisibleEr: false,
				dialogFormVisible2: false,
				dialogFormVisible3: false,
				tableData: {},
				tableDataK: [],
				departmentIdList:[],
				tableDataKList: [],

				// quillOption: quillConfig,
				options: regionData,
				storeAddress: [],
				storeAddre: '请选择城市',
				// 医院········
				hospitalId: '',
				hospitalName: '', //医院名称
				hospitalImg: [], //医院图片
				icon: [], //医院logo
				hospitalLevel: '', //医院等级
				hospitalType: '', //医院类型
				hospitalDetails: '', //医院简介
				departmentDetails: '', //科室简介
				addressDetails: '', //地址详细
				latitude: '', //精度
				longitude: '', //维度
				province: '', //省
				city: '', //市
				district: '', //区
				percentage1: 0,
				percentage2: 0,
				isEnable: 1,
				departmentName: '', //科室名称
				sort: 0,

				phone: '',
				titles: '添加',
				homeData1: [],
				info: {
					stockDate: this.getNowTime(), //日期
				},
				info2: {
					stockDate2: this.getNowTime2(), //日期
				},
				startTime: '',
				endTime: '',
				djData: [],
				lxData: [],
				departmentNameT: '',
				parentId: 0,
				parentIds: '',
				tableDataK2: {},
				parentIdnum: '',
				classnum: [{
						value: 0,
						label: '一级分类'
					},
					{
						value: 1,
						label: '二级分类'
					}
				],
				pageK1: 1,
				limitK1: 10,
				pageK2: 1,
				limitK2: 10,
				departmentId: 0,
				parentIdT: 0,
				token: '',
				urlDr: '',
				openValue2: 1,
				closeValue2: 0,
				
				menuListTreeProps: {
				  label: 'departmentName',
				  children: 'departmentsList'
				},
				menuList:[],
				tempKey: -666666 // 临时key, 用于解决tree半选中状态项不能传给后台接口问题. # 待优化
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
			// 详情跳转
			updates(userId) {
				this.$router.push({
					path: '/userDetail',
					query: {
						userId: userId
					}
				})
			},
			// 图标上传一级分类
			handleAvatarSuccess(file) {
				this.classifyIcon = file.data
			},
			// 图标上传一级分类编辑
			handleAvatarSuccess2(file) {
				this.form.classifyIcon = file.data
			},
			// 删除
			clear(index) {
				this.hospitalImg.splice(index, 1);
			},
			// 删除
			clear2(index) {
				this.icon.splice(index, 1);
			},
			//上传成功
			handleUploadSuccess2(file, fileList) {
				this.icon.push(file.data)
			},
			onprogress2(event, file, fileList) {
				this.percentage2 = parseInt(event.percent)
			},
			//上传成功
			handleUploadSuccess(file, fileList) {
				this.hospitalImg.push(file.data)
			},

			onprogress1(event, file, fileList) {
				this.percentage1 = parseInt(event.percent)
			},
			handleSizeChange(val) {
				this.limit = val
				this.dataSelect()
			},
			handleCurrentChange(val) {
				this.page = val
				this.dataSelect()
			},
			handleSizeChangeK1(val) {
				this.limitK1 = val
				this.dataSelectKs()
			},
			handleCurrentChangeK1(val) {
				this.pageK1 = val
				this.dataSelectKs()
			},
			handleSizeChangeK2(val) {
				this.limitK2 = val
				this.dataSelectKsEr()
			},
			handleCurrentChangeK2(val) {
				this.pageK2 = val
				this.dataSelectKsEr()
			},
			handleSizeChange2(val) {
				this.size1 = val
				this.tableDataLoading4 = true
				this.userClass()
			},
			handleCurrentChange2(val) {
				this.page1 = val
				this.tableDataLoading4 = true
				this.userClass()
			},
			// tabs切换
			handleClick(tab, event) {
				this.phone1 = ''
				this.gameId = ''
				this.status1 = 0
				if (tab._props.label == '医院管理') {
					this.page = 1
					this.limit = 10
					this.dataSelect()
				}
				if (tab._props.label == '接单管理') {
					this.page = 1
					this.limit = 10
					this.taskdataSelect()
				}
			},
			// 下架
			soldClick(row) {
				this.$confirm(`确定要下架此服务?`, '提示', {
					confirmButtonText: '确定',
					cancelButtonText: '取消',
					type: 'warning'
				}).then(() => {
					this.$http({
						url: this.$http.adornUrl(`help/outHelpOrder/?helpOrderId=${row.id}`),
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
									this.dataSelect()
								}
							})
						} else {
							this.$message({
								message: data.msg,
								type: 'error',
								duration: 1500,
								onClose: () => {
									this.dataSelect()
								}
							})
						}

					})
				}).catch(() => {})
			},
			// 添加弹框
			classifyStair(index, row) {

				if (index == 1) {
					this.titles = '添加医院'
					this.hospitalName = ''
					this.departmentDetails = ''
					this.hospitalDetails = ''
					this.hospitalImg = []
					this.icon = []
					this.hospitalLevel = ''
					this.hospitalType = ''
					this.addressDetails = ''
					this.latitude = ''
					this.longitude = ''
					this.province = ''
					this.city = ''
					this.district = ''
					this.hospitalId = ''
					this.isEnable = 1
					this.sort = 1
					this.storeAddress = []
					this.storeAddre = '请选择城市'

				} else {
					this.titles = '修改医院'
					this.hospitalId = row.hospitalId
					this.hospitalName = row.hospitalName
					this.departmentDetails = row.departmentDetails
					this.hospitalDetails = row.hospitalDetails
					if (row.hospitalImg) {
						this.hospitalImg = row.hospitalImg.split(',')
					} else {
						this.hospitalImg = []
					}
					if (row.icon) {
						this.icon = row.icon.split(',')
					} else {
						this.icon = []
					}
					if (row.sort) {
						this.sort = row.sort
					} else {
						this.sort = 1
					}

					this.hospitalLevel = row.hospitalLevel
					this.hospitalType = row.hospitalType
					this.addressDetails = row.addressDetails
					this.latitude = row.hospitalLat
					this.longitude = row.hospitalLng
					this.province = row.province
					this.city = row.city
					this.district = row.district
					if (row.isEnable) {
						this.isEnable = row.isEnable
					}
					this.storeAddress = []
					this.storeAddre = this.province + '/' + this.city + '/' + this.district
				}
				this.getMyLocation()
				this.dialogFormVisible = true
			},
			// 添加确定
			StairNoticeTo() {
				if (this.hospitalName == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请输入医院名称',
						type: 'warning'
					})
					return
				}
				if (this.icon.length == 0) {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请上传医院LOGO',
						type: 'warning'
					})
					return
				}
				if (this.hospitalImg.length == 0) {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请上传医院图片',
						type: 'warning'
					})
					return
				}
				if (this.hospitalLevel == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请输入医院等级',
						type: 'warning'
					})
					return
				}
				if (this.hospitalType == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请输入医院类型',
						type: 'warning'
					})
					return
				}
				if (this.hospitalDetails == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请输入医院简介',
						type: 'warning'
					})
					return
				}
				if (this.departmentDetails == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请输入重点科室',
						type: 'warning'
					})
					return
				}

				if (this.province == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请选择省市区',
						type: 'warning'
					})
					return
				}
				if (this.addressDetails == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请输入详细地址',
						type: 'warning'
					})
					return
				}
				if (this.latitude == '' || this.longitude == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请经纬度不能为空,请在地图上定位或者输入详细地址后按“回车键”进行获取',
						type: 'warning'
					})
					return
				}
				if (this.titles == '添加医院') {
					var urls = 'admin/hospital/addHospital'
				} else {
					var urls = 'admin/hospital/updateHospital'
				}
				this.$http({
					url: this.$http.adornUrl(urls),
					method: 'post',
					// params: this.$http.adornParams({
					data: this.$http.adornData({
						'hospitalType': this.hospitalType,
						'hospitalName': this.hospitalName,
						'hospitalImg': this.hospitalImg.toString(),
						'icon': this.icon.toString(),
						'hospitalLevel': this.hospitalLevel,
						'addressDetails': this.addressDetails,
						'hospitalLat': this.latitude,
						'hospitalLng': this.longitude,
						'province': this.province,
						'city': this.city,
						'district': this.district,
						'hospitalDetails': this.hospitalDetails,
						'departmentDetails': this.departmentDetails,
						'hospitalId': this.hospitalId,
						'isEnable': this.isEnable,
						'sort': this.sort
					}, false, 'from')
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
							onClose: () => {

							}
						})
					}

				})
			},
			// 获取数据列表
			dataSelectKeshi() {
				this.$http({
					url: this.$http.adornUrl('admin/department/getDepartmentList'),
					method: 'get',
					data: this.$http.adornData({
						'page': 1,
						'limit': 10,
						'departmentName': '',
						'isScreen': '',
						'isEnable': this.type,
			
					})
				}).then(({
					data
				}) => {
					if (data && data.code === 0) {
						console.log('会员列表', data)
						if(data.data.length>0){
							for(var i in data.data){
								data.data[i].children = data.data[i].departmentsList
							}
						}
						
						let returnData = data.data;
						this.menuList = returnData;
						var idx = this.departmentIdList.indexOf(this.tempKey)
						if (idx !== -1) {
						  this.departmentIdList.splice(idx, this.departmentIdList.length - idx)
						}
						this.$refs.menuListTree.setCheckedKeys(this.departmentIdList)
						console.log(this.$refs.menuListTree.setCheckedKeys(this.departmentIdList))
					}
			
				})
			},
			// 添加、修改科室
			compile(index, rows) {
				// this.dataSelectKsL()
				this.dialogFormVisible3 = true
				if (index == 1) {
					this.titles = '选择科室'
					this.parentId = 0
					this.departmentName = ''
					this.sort = 0
					this.isEnable = 1
					this.parentId = 0
					this.parentIds = ''
					this.parentIdnum = ''
					this.departmentId = ''
					this.dataSelectKeshi()
				} else {
					this.titles = '修改科室'
					this.departmentId = rows.departmentId
					this.departmentName = rows.departmentName
					this.sort = rows.sort
					this.isEnable = rows.isEnable
					this.parentId = rows.parentId
					this.parentIds = rows.parentId
					this.dataSelectKeshi()
				}
				

			},
			// 修改一级分类确定
			CompileNoticeTo() {
				// if (this.departmentName == '') {
				// 	this.$notify({
				// 		title: '提示',
				// 		duration: 1800,
				// 		message: '请输入科室名称',
				// 		type: 'warning'
				// 	})
				// 	return
				// }

				if (this.titles == '选择科室') {
					var urls = 'admin/hospital/reDepartment'
				} else {
					var urls = 'admin/hospital/reDepartment'
				}
				this.$http({
					url: this.$http.adornUrl(urls),
					method: 'post',
					// params: this.$http.adornParams({
					 data: this.$http.adornData({
						'hospitalId': this.hospitalId,
						'departmentIdList':  [].concat(this.$refs.menuListTree.getCheckedKeys(), [this.tempKey], this.$refs.menuListTree.getHalfCheckedKeys())
						// 'sort': this.sort,
						// 'isEnable': this.isEnable,
						// 'departmentId': this.departmentId,
						// 'parentId': this.parentId,
						
						
					})
				}).then(({
					data
				}) => {
					if (data.code == 0) {
						this.dialogFormVisible3 = false
						this.$message({
							message: '操作成功',
							type: 'success',
							duration: 1500,
							onClose: () => {
								this.dataSelectKs()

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
			//删除一级
			deleteStair(row) {
				let delid = row.hospitalId
				this.$confirm(`确定删除此条信息?`, '提示', {
					confirmButtonText: '确定',
					cancelButtonText: '取消',
					type: 'warning'
				}).then(() => {
					this.$http({
						url: this.$http.adornUrl('admin/hospital/deleteHospital'),
						method: 'get',
						params: this.$http.adornParams({
							'hospitalId': delid
						})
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
				}).catch(() => {})
			},
			// 删除科室
			deleteStairKs(row, index) {
				let delid = row.departmentId
				this.$confirm(`确定删除此条信息?`, '提示', {
					confirmButtonText: '确定',
					cancelButtonText: '取消',
					type: 'warning'
				}).then(() => {
					this.$http({
						url: this.$http.adornUrl('admin/department/deleteDepartment'),
						method: 'get',
						params: this.$http.adornParams({
							'departmentId': delid
						})
					}).then(({
						data
					}) => {
						if (data.code == 0) {
							this.$message({
								message: '删除成功',
								type: 'success',
								duration: 1500,
								onClose: () => {
									if (index == 1) {
										this.dataSelectKs()
									} else {
										this.dataSelectKsEr()
									}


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
			// 科室列表弹框
			classifyQx(row) {
				this.pageK1 = 1
				this.parentId = 0
				this.hospitalId = row.hospitalId
				this.dataSelectKs()
				this.dialogFormVisible2 = true

			},

			// 查询
			select1() {
				this.page = 1
				this.limit = 10
				this.dataSelect()
			},
			// 重置
			cleans() {
				this.page = 1
				this.phone1 = ''
				this.status1 = 0
				this.content1 = ''
				this.gameId = ''
				this.dataSelect()
			},
			// select选择事件
			animeDat(state) {
				this.page = 1
				this.dataSelect()
			},
			animeDat2(state) {
				this.page = 1
				this.taskdataSelect()
			},
			// 获取医院数据列表
			dataSelect() {
				this.tableDataLoading = true
				this.$http({
					url: this.$http.adornUrl('admin/hospital/getHospitalList'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.page,
						'limit': this.limit,
						// 'phone': this.phone1,
						// 'status': this.status1,
						'hospitalName': this.content1,
						// 'gameId':this.gameId
					})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					let returnData = data.data
					if (data.data) {
						this.tableData = returnData
					} else {
						this.tableData.records = []
					}

				})
			},

			// 获取省市区
			handleChange55(value) {
				value = this.$refs['cascaderAddr'].currentLabels
				this.province = value[0]
				this.city = value[1]
				this.district = value[2]
				// this.form.city = value[1]
				if (this.city == '市辖区') {
					this.city = this.province
				}
				// if (this.form.city == '市辖区') {
				// 	this.region = this.province
				// }
				// var regions = this.region
				// regions = regions.slice(0, regions.length - 1)
				// this.region = regions
				// console.log('regions', regions)
				console.log(this.$refs['cascaderAddr'].currentLabels)
			},
			//定位获得当前位置信息
			getMyLocation() {
				var geolocation = new qq.maps.Geolocation("DSQBZ-5MM3P-HEODO-VG6IX-SBRJE-PSBNX", "省钱兄家政服务");
				geolocation.getIpLocation(this.showPosition, this.showErr);
				// geolocation.getLocation(this.showPosition, this.showErr);//或者用getLocation精确度比较高
			},
			showPosition(position) {
				console.log(position);
				// this.latitude = position.lat;
				// this.longitude = position.lng;
				// this.city = position.city;
				this.setMap();
			},
			showErr(e) {
				console.log("定位失败", e);
				this.getMyLocation(); //定位失败再请求定位，测试使用
			},
			//位置信息在地图上展示
			setMap() {
				//步骤：定义map变量 调用 qq.maps.Map() 构造函数   获取地图显示容器
				//设置地图中心点
				var myLatlng = new qq.maps.LatLng(this.latitude, this.longitude);
				//定义工厂模式函数
				var myOptions = {
					zoom: 13, //设置地图缩放级别
					center: myLatlng, //设置中心点样式
					mapTypeId: qq.maps.MapTypeId.ROADMAP //设置地图样式详情参见MapType
				}
				// //获取dom元素添加地图信息
				var map = new qq.maps.Map(document.getElementById("container1"), myOptions);
				//给地图添加点击事件

				//给定位的位置添加图片标注
				var marker = new qq.maps.Marker({
					position: myLatlng,
					map: map
				});
				// `````````````
				var that = this;
				if (that.longitude == '') {
					var center = new qq.maps.LatLng(34.263161, 108.948024);
				} else {
					var center = new qq.maps.LatLng(that.latitude, that.longitude);
				}

				var map = new qq.maps.Map(document.getElementById("container1"), {
					center: center,
					zoom: 13
				});
				var marker = new qq.maps.Marker({
					position: center,
					map: map
				});
				var latlngBounds = new qq.maps.LatLngBounds();
				qq.maps.event.addListener(map, "click", function(event) {
					console.log(event, qq.maps);
					that.longitude = event.latLng.getLng(); // 经度
					that.latitude = event.latLng.getLat(); // 纬度

					jsonp('https://apis.map.qq.com/ws/geocoder/v1/?location=' + event.latLng.getLat() + ',' + event
						.latLng.getLng() + '&key=DSQBZ-5MM3P-HEODO-VG6IX-SBRJE-PSBNX&get_poi=1&output=jsonp', {
							myCustomUrlParam: 'veryNice'
						}).then(response => {
						console.log('response', response, response.result.address_component.city)
						that.addressDetails = response.result.address
						that.city = response.result.address_component.city
					}).catch(error => {
						// handle error
					}).then(() => {
						// always executed
					});
					if (markersArray) {
						for (let i in markersArray) {
							markersArray[i].setMap(null);
						}
					}
					if (!marker) {
						marker = new qq.maps.Marker({
							map: map,
							position: event.latLng
						});
					} else {
						marker.setPosition(event.latLng)
					}

					// markersArray.push(marker);

				});
				geocoder = new qq.maps.Geocoder({
					complete: function(result) {
						console.log(result);
						that.longitude = result.detail.location.lng;
						that.latitude = result.detail.location.lat;
						map.setCenter(result.detail.location);
						var marker = new qq.maps.Marker({
							map: map,
							position: result.detail.location
						});
						markersArray.push(marker);
					}
				});
			},
			// 地图定位
			selectDt() {
				console.log(this.addressDetails, this.addressDetails.replace(/^\s+|\s+$/gm, ''))

				if (this.addressDetails == '') {
					this.$notify({
						title: '提示',
						duration: 1800,
						message: '请输入详细地址',
						type: 'warning'
					});
					return
				} else {
					var add = this.province + this.city + this.district + this.addressDetails
					let that = this
					jsonp('https://apis.map.qq.com/ws/geocoder/v1/?address==' + add +
						'&key=DSQBZ-5MM3P-HEODO-VG6IX-SBRJE-PSBNX&get_poi=1&output=jsonp', {
							myCustomUrlParam: 'veryNice'
						}).then(response => {
						// handle success
						if (response.message == '查询无结果') {
							this.$notify({
								title: '提示',
								duration: 1800,
								message: '详细地址输入有误，请重新输入',
								type: 'warning'
							});
							return
						}
						console.log('response', response)
						that.longitude = response.result.location.lng; // 经度
						that.latitude = response.result.location.lat; // 纬度
						that.city = response.result.address_components.city;
						// 	.city + response.result.address_components.district + response.result.title
						that.setMap()
					}).catch(error => {
						// handle error
					}).then(() => {
						// always executed
					});
				}

			},

			// 获取服务分类启用列表
			homeSelect() {
				this.tableDataLoading = true
				this.$http({
					url: this.$http.adornUrl(`game/queryGame`),
					method: 'get',
					params: this.$http.adornParams({})
				}).then(({
					data
				}) => {
					this.tableDataLoading = false
					let returnData = data.data
					this.homeData1 = []
					if (data.data) {
						for (var i in data.data) {
							this.homeData1.push(data.data[i])
							data.data[i].state = Number(data.data[i].state)
						}
					}
					this.homeData = data.data
				})
			},
			// 导出
			exportBtnOld() {
				// if (this.endTime == '') {
				// 	this.endTime = this.info.stockDate
				// }
				// if (this.startTime == '') {
				// 	this.startTime = this.info2.stockDate2
				// }
				var endTime = this.endTime
				if (this.endTime != '') {
					endTime = this.endTime + " 23:59:59"
				}
				this.$http({
					url: this.$http.adornUrl('help/helpTakeListExcel'),
					method: 'get',
					responseType: 'blob',
					params: this.$http.adornParams({
						// 'page': page,
						// 'size': this.size,
						'phone': this.phone1,
						'status': this.status1,
						'gameId': this.gameId,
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
						elink.download = '万能订单列表.xlsx'
						elink.style.display = 'none'
						elink.href = url
						document.body.appendChild(elink)
						elink.click()
						document.body.removeChild(elink)
					}
				})
			},
			// 医院等级
			djSelect() {
				this.$http({
					url: this.$http.adornUrl('sys/dict/selectDictList'),
					method: 'get',
					params: this.$http.adornParams({
						'type': '医院等级'
					})
				}).then(({
					data
				}) => {
					let returnData = data.data
					this.djData = returnData
				})
			},
			// 医院类型
			lxSelect() {
				this.$http({
					url: this.$http.adornUrl('sys/dict/selectDictList'),
					method: 'get',
					params: this.$http.adornParams({
						'type': '医院类型'
					})
				}).then(({
					data
				}) => {
					let returnData = data.data
					this.lxData = returnData
				})
			},
			// 科室列表
			dataSelectKs() {
				this.tableDataLoadingK = true
				this.$http({
					url: this.$http.adornUrl('admin/hospital/getHospitalInfo'),
					method: 'get',
					params: this.$http.adornParams({
						// 'page': this.pageK1,
						// 'limit': this.limitK1,
						// 'departmentName': this.departmentNameT,
						'hospitalId': this.hospitalId,
						// 'parentId':this.parentId
					})
					// url: this.$http.adornUrl('admin/department/getDepartmentPageList'),
					// method: 'get',
					// params: this.$http.adornParams({
					// 	'page': this.pageK1,
					// 	'limit': this.limitK1,
					// 	'departmentName': this.departmentNameT,
					// 	'hospitalId': this.hospitalId,
					// 	'parentId':this.parentId
					// })
				}).then(({
					data
				}) => {
					this.tableDataLoadingK = false
					let returnData = data.data
					if (data.data.departmentList) {
						if(data.data.departmentList.length>0){
							for(var i in data.data.departmentList){
								data.data.departmentList[i].children = data.data.departmentList[i].departmentsList
							}
						}
						this.tableDataK = returnData.departmentList
						this.departmentIdList = returnData.departmentIdList
					} else {
						this.tableDataK = []
						this.departmentIdList = []
					}



				})
			},
			// 查询
			selectKs() {
				this.pageK1 = 1
				this.parentId = 0
				this.dataSelectKs()
			},
			// 重置
			cleansKs() {
				this.pageK1 = 1
				this.parentId = 0
				this.departmentNameT = ''
				this.dataSelectKs()
			},
			// 二级科室列表弹框
			classifyQxEr(row) {
				this.pageK2 = 1
				this.departmentNameT = ''
				this.parentIdT = row.departmentId
				this.dataSelectKsEr()
				// this.tableDataK2 = row.departmentsList
				this.dialogFormVisibleEr = true

			},
			handleChange(parentIds) {
				this.parentId = parentIds
			},
			// 二级科室列表
			dataSelectKsEr() {
				this.tableDataLoadingK2 = true
				this.$http({
					url: this.$http.adornUrl('admin/department/getDepartmentPageList'),
					method: 'get',
					params: this.$http.adornParams({
						'page': this.pageK2,
						'limit': this.limitK2,
						'departmentName': this.departmentNameT,
						'hospitalId': this.hospitalId,
						// 'departmentId':this.departmentId,
						'parentId': this.parentIdT
					})
				}).then(({
					data
				}) => {
					this.tableDataLoadingK2 = false
					let returnData = data.data
					if (data.data) {
						this.tableDataK2 = returnData
					} else {
						this.tableDataK2.records = []
					}


				})
			},
			selectKsEr() {
				this.pageK2 = 1
				this.dataSelectKsEr()
			},
			// 科室列表
			dataSelectKsL() {
				this.$http({
					url: this.$http.adornUrl('admin/department/getDepartmentPageList'),
					method: 'get',
					params: this.$http.adornParams({
						'departmentName': '',
						'hospitalId': this.hospitalId,
						'parentId': 0
					})
				}).then(({
					data
				}) => {
					let returnData = data.data
					if (data.code == 0) {
						this.tableDataKList = returnData.records
					} else {
						this.tableDataKList = []
					}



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
					url: this.$http.adornUrl('admin/department/departmentExcelOut'),
					method: 'get',
					responseType: 'blob',
					params: this.$http.adornParams({
						// 'page': page,
						// 'size': this.size,
						'departmentName': this.departmentNameT,
						'hospitalId': this.hospitalId,
						'parentId': this.parentId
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
						elink.download = '科室列表.xlsx'
						elink.style.display = 'none'
						elink.href = url
						document.body.appendChild(elink)
						elink.click()
						document.body.removeChild(elink)
					}
				})
			},
			// 导入文件
			handleUploadSuccessExcel(file, fileList) {
				console.log('导入----', file, fileList)
				if (file.code == 0) {
					this.$message({
						message: file.msg,
						type: 'success',
						duration: 1500,
						onClose: () => {
							this.pageK1 = 1
							this.dataSelectKs()
						}
					})
				} else {
					this.$message({
						message: file.msg,
						type: 'warning',
						duration: 1500,
						onClose: () => {}
					})
				}
				// this.hospitalImg.push(file.data)
			},
			// 下载导入模板按摩
			// mubanBtn(){
			// 	this.$http({
			// 		url: this.urlDr,
			// 		method: 'get',
			// 		responseType: 'blob',
			// 		params: this.$http.adornParams({
			// 		})
			// 	}).then(({
			// 		data
			// 	}) => {
			// 	})
			// },
			// 获取导入模板链接
			xianshi() {
				this.$http({
					url: this.$http.adornUrl('common/type/333'),
					method: 'get',
					data: this.$http.adornData({})
				}).then(({
					data
				}) => {
					if (data.code == 0) {
						this.urlDr = data.data.value
					}
				})
			},
			// 启用与否
			change(row) {
				this.$http({
					url: this.$http.adornUrl('admin/hospital/updateHospital'),
					method: 'post',
					params: this.$http.adornParams({
						'hospitalId': row.hospitalId,
						'isEnable': row.isEnable,
						'city': row.city,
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
							type: 'error',
							duration: 1500,
							onClose: () => {}
						})
					}

				})
			},
		},
		mounted() {
			this.token = this.$cookie.get('token')
			this.homeSelect()
			this.dataSelect()
			this.djSelect()
			this.lxSelect()
			this.xianshi()
		}
	}
</script>

<style scoped>
.nf-universal-mission-page {
	overflow-x: hidden;
}

.nf-um-filter__body {
	display: flex;
	align-items: center;
	justify-content: space-between;
	flex-wrap: wrap;
	gap: 12px;
}

.nf-um-filter__fields {
	display: flex;
	align-items: center;
	flex-wrap: wrap;
	gap: 12px 16px;
}

.nf-um-filter__item {
	display: flex;
	align-items: center;
}

.nf-um-filter__label {
	font-size: 13px;
	color: #606266;
	white-space: nowrap;
	margin-right: 8px;
}

.nf-um-filter__input {
	width: 200px;
}

.nf-um-filter__actions {
	display: flex;
	align-items: center;
	gap: 8px;
	flex-shrink: 0;
	flex-wrap: wrap;
}

.nf-um-tabs >>> .el-tabs__header {
	margin-bottom: 0;
}

.nf-table-card__pager {
	display: flex;
	justify-content: center;
	padding-top: 12px;
	margin-top: 4px;
	border-top: 1px solid #E8EAED;
}
</style>

<style>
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