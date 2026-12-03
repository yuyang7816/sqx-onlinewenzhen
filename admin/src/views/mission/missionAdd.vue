<template>
  <div class="nf-page nf-missionadd-page">
    <div class="nf-page-hero">
      <span class="nf-page-hero__badge">服务 / 派单</span>
      <h2 class="nf-page-hero__title">{{ titles }}</h2>
      <p class="nf-page-hero__desc">填写服务基础信息、图片、满返规则与配送范围，保存后将在服务列表展示</p>
    </div>

    <div class="nf-filter-card nf-missionadd-toolbar-card">
      <div class="nf-filter-card__head">
        <i class="el-icon-back"></i>页面操作
      </div>
      <div class="nf-missionadd-toolbar">
        <a href="#" class="nf-missionadd-back" @click.prevent="prev">
          <icon-svg name="jiantou" class="nf-missionadd-back__icon"></icon-svg>
          返回列表
        </a>
        <span class="nf-missionadd-toolbar__tip">填写完成后请点击底部保存按钮提交</span>
      </div>
    </div>

    <div class="nf-filter-card nf-missionadd-section">
      <div class="nf-filter-card__head">
        <i class="el-icon-s-order"></i>基础信息
      </div>
      <div class="nf-missionadd-form">
        <div class="nf-missionadd-field">
          <span class="nf-missionadd-field__label">服务类型：</span>
          <el-radio-group v-model="goodsType">
            <el-radio :label="1">普通服务</el-radio>
            <el-radio :label="2">商铺服务</el-radio>
          </el-radio-group>
        </div>
        <div class="nf-missionadd-field" v-if="goodsType==2">
          <span class="nf-missionadd-field__label">商铺：</span>
          <el-input v-model="shangpuName" class="nf-missionadd-field__input" placeholder="请选择商铺" @focus="shangpu"></el-input>
        </div>
        <div class="nf-missionadd-field">
          <span class="nf-missionadd-field__label">服务标题：</span>
          <el-input v-model="goodsTitle" class="nf-missionadd-field__input" placeholder="请输入服务标题"></el-input>
        </div>
        <div class="nf-missionadd-field">
          <span class="nf-missionadd-field__label">服务品类：</span>
          <el-select v-model="fromType" class="nf-missionadd-field__input" @change="onChang">
            <el-option v-for="(item,index) in cities" :key="index" :label="item.name" :value="item.id">
            </el-option>
          </el-select>
        </div>
        <div class="nf-missionadd-field">
          <span class="nf-missionadd-field__label">小程序跳转链接：</span>
          <el-input v-model="url" class="nf-missionadd-field__input" placeholder="请输入小程序跳转链接"></el-input>
        </div>
        <div class="nf-missionadd-field nf-missionadd-field--block">
          <span class="nf-missionadd-field__label">服务分类：</span>
          <el-checkbox-group v-model="checkedCities" @change="handleCheckedCitiesChange" class="nf-missionadd-checkbox-group">
            <span v-for="(item,index) in fromTypes" :key="index" class="nf-missionadd-checkbox-item">
              <el-checkbox v-if="item.state==1" :label="item.id">{{item.classifyName}}</el-checkbox>
            </span>
          </el-checkbox-group>
        </div>
        <div class="nf-missionadd-field">
          <span class="nf-missionadd-field__label">服务平台：</span>
          <el-radio-group v-model="classify">
            <el-radio :label="1">饿了么</el-radio>
            <el-radio :label="2">美团</el-radio>
          </el-radio-group>
        </div>
        <div class="nf-missionadd-field">
          <span class="nf-missionadd-field__label">级别：</span>
          <el-radio-group v-model="isGoods">
            <el-radio :label="1">精选</el-radio>
            <el-radio :label="2">普通</el-radio>
          </el-radio-group>
        </div>
        <div class="nf-missionadd-field">
          <span class="nf-missionadd-field__label">状态：</span>
          <el-radio-group v-model="status">
            <el-radio :label="1">上架</el-radio>
            <el-radio :label="2">下架</el-radio>
          </el-radio-group>
        </div>
      </div>
    </div>

    <div class="nf-filter-card nf-missionadd-section">
      <div class="nf-filter-card__head">
        <i class="el-icon-picture-outline"></i>服务图片
      </div>
      <div class="nf-missionadd-media">
        <div class="nf-missionadd-media__row">
          <span class="nf-missionadd-media__label">封面图：</span>
          <div class="nf-missionadd-upload nf-missionadd-upload--cover">
            <el-upload class="avatar-uploader" v-model="titleImg"
              :action="$http.adornUrl('alioss/upload')" :show-file-list="false"
              :on-success="handleAvatarSuccess">
              <img v-if="titleImg" :src="titleImg" class="avatar nf-missionadd-cover-img" />
              <i v-else class="el-icon-plus avatar-uploader-icon nf-missionadd-upload-icon"></i>
            </el-upload>
          </div>
        </div>
        <div class="nf-missionadd-media__row nf-missionadd-media__row--carousel">
          <span class="nf-missionadd-media__label">轮播图：</span>
          <div class="nf-missionadd-carousel">
            <div class="imgs" v-for="(item,index) in img" :key="index">
              <img width="100%" class="images" height="100%" :src="item" alt="">
              <span class="dels">
                <i class="el-icon-delete" @click="dels(index)"></i>
              </span>
            </div>
            <div class="nf-missionadd-carousel-upload">
              <el-upload :action="$http.adornUrl('alioss/upload')" list-type="picture-card"
                :show-file-list="false" :on-success="handleRemove">
                <i class="el-icon-plus"></i>
              </el-upload>
              <el-dialog :visible.sync="dialogVisible">
                <img width="100%" :src="dialogImageUrl" alt="">
              </el-dialog>
            </div>
          </div>
        </div>
      </div>
    </div>

    <div class="nf-filter-card nf-missionadd-section">
      <div class="nf-filter-card__head">
        <i class="el-icon-coin"></i>满返与佣金
      </div>
      <div class="nf-missionadd-form">
        <div class="nf-missionadd-field" v-if="goodsType==2">
          <span class="nf-missionadd-field__label">商家返利金额：</span>
          <el-input v-model="merchantMoney" class="nf-missionadd-field__input" placeholder="请输入返现积分"
            onkeyup="value=value.replace(/^(\-)*(\d+)\.(\d\d).*$/,'$1$2.$3')" type="number" min="0"></el-input>
        </div>
        <div class="nf-missionadd-field nf-missionadd-field--inline">
          <span class="nf-missionadd-field__label">会员满返：</span>
          <div class="nf-missionadd-inline-group">
            <span>满</span>
            <el-input v-model="memberPrice" class="nf-missionadd-inline-input" placeholder="请输入金额要求"
              onkeyup="value=value.replace(/^(\-)*(\d+)\.(\d\d).*$/,'$1$2.$3')" type="number" min="0"></el-input>
            <span>返</span>
            <el-input v-model="memberMoney" class="nf-missionadd-inline-input" placeholder="请输入优惠金额"
              onkeyup="value=value.replace(/^(\-)*(\d+)\.(\d\d).*$/,'$1$2.$3')" type="number" min="0"></el-input>
          </div>
        </div>
        <div class="nf-missionadd-field nf-missionadd-field--inline">
          <span class="nf-missionadd-field__label">普通用户满返：</span>
          <div class="nf-missionadd-inline-group">
            <span>满</span>
            <el-input v-model="price" class="nf-missionadd-inline-input" placeholder="请输入金额要求"
              onkeyup="value=value.replace(/^(\-)*(\d+)\.(\d\d).*$/,'$1$2.$3')" type="number" min="0"></el-input>
            <span>返</span>
            <el-input v-model="money" class="nf-missionadd-inline-input" placeholder="请输入优惠金额"
              onkeyup="value=value.replace(/^(\-)*(\d+)\.(\d\d).*$/,'$1$2.$3')" type="number" min="0"></el-input>
          </div>
        </div>
        <div class="nf-missionadd-field">
          <span class="nf-missionadd-field__label">返现金额：</span>
          <el-input v-model="returnMoney" class="nf-missionadd-field__input" placeholder="请输入返现积分"
            onkeyup="value=value.replace(/^(\-)*(\d+)\.(\d\d).*$/,'$1$2.$3')"></el-input>
        </div>
      </div>
    </div>

    <div class="nf-filter-card nf-missionadd-section">
      <div class="nf-filter-card__head">
        <i class="el-icon-edit-outline"></i>服务要求
      </div>
      <div class="nf-missionadd-form">
        <el-row :gutter="16">
          <el-col :span="8">
            <div class="nf-missionadd-field nf-missionadd-field--col">
              <span class="nf-missionadd-field__label">评星数量：</span>
              <el-input v-model="numStar" class="nf-missionadd-field__input" placeholder="请输入评星数量"
                onkeyup="value=value.replace(/^(0+)|[^\d]+/g,'')" type="number" min="0"></el-input>
            </div>
          </el-col>
          <el-col :span="8">
            <div class="nf-missionadd-field nf-missionadd-field--col">
              <span class="nf-missionadd-field__label">上传图片数量：</span>
              <el-input v-model="numImg" class="nf-missionadd-field__input" placeholder="请输入上传图片数量"
                onkeyup="value=value.replace(/^(0+)|[^\d]+/g,'')" type="number" min="0"></el-input>
            </div>
          </el-col>
          <el-col :span="8">
            <div class="nf-missionadd-field nf-missionadd-field--col">
              <span class="nf-missionadd-field__label">评论字数：</span>
              <el-input v-model="numWord" class="nf-missionadd-field__input" placeholder="请输入评论字数"
                onkeyup="value=value.replace(/^(0+)|[^\d]+/g,'')" type="number" min="0"></el-input>
            </div>
          </el-col>
        </el-row>
        <div class="nf-missionadd-field nf-missionadd-field--block">
          <span class="nf-missionadd-field__label">备注：</span>
          <el-input v-model="remark" style="display: none;" placeholder="请输入备注"></el-input>
          <quill-editor ref="myTextEditor" v-model="remark" :options="quillOption" class="nf-missionadd-quill">
          </quill-editor>
        </div>
      </div>
    </div>

    <div class="nf-filter-card nf-missionadd-section">
      <div class="nf-filter-card__head">
        <i class="el-icon-time"></i>时间与数量
      </div>
      <div class="nf-missionadd-form">
        <div class="nf-missionadd-field">
          <span class="nf-missionadd-field__label">起止时间：</span>
          <el-date-picker v-model="value1" value-format="yyyy-MM-dd HH:mm:ss" type="datetimerange" range-separator="至"
            start-placeholder="开始日期" end-placeholder="结束日期" @change="changeaa" :default-time="['09:00:00', '23:59:59']"
            class="nf-missionadd-field__input nf-missionadd-field__input--date">
          </el-date-picker>
        </div>
        <div class="nf-missionadd-field">
          <span class="nf-missionadd-field__label">接单数量：</span>
          <el-input v-model="sumNum" class="nf-missionadd-field__input" placeholder="请输入接单数量"
            onkeyup="value=value.replace(/^(\-)*(\d+)\.(\d\d).*$/,'$1$2.$3')" type="number" min="0"></el-input>
        </div>
      </div>
    </div>

    <div class="nf-filter-card nf-missionadd-section">
      <div class="nf-filter-card__head">
        <i class="el-icon-location-outline"></i>位置与配送
      </div>
      <div class="nf-missionadd-form">
        <div class="nf-missionadd-field">
          <span class="nf-missionadd-field__label">城市：</span>
          <el-cascader class="nf-missionadd-field__input" size="large" :options="options" ref="cascaderAddr" v-model="storeAddress"
            :placeholder="storeAddre" @change="handleChange55" :value="storeAddre">
          </el-cascader>
        </div>
        <div class="nf-missionadd-field">
          <span class="nf-missionadd-field__label">地址：</span>
          <el-input v-model="address" @keydown.enter.native="select" class="nf-missionadd-field__input" placeholder="请输入详细地址"></el-input>
        </div>
        <el-row :gutter="16">
          <el-col :span="8">
            <div class="nf-missionadd-field nf-missionadd-field--col">
              <span class="nf-missionadd-field__label">纬度：</span>
              <el-input v-model="latitude" class="nf-missionadd-field__input" placeholder="请输入纬度"></el-input>
            </div>
          </el-col>
          <el-col :span="8">
            <div class="nf-missionadd-field nf-missionadd-field--col">
              <span class="nf-missionadd-field__label">经度：</span>
              <el-input v-model="longitude" class="nf-missionadd-field__input" placeholder="请输入经度"></el-input>
            </div>
          </el-col>
          <el-col :span="8">
            <div class="nf-missionadd-field nf-missionadd-field--col">
              <span class="nf-missionadd-field__label">配送范围(米)：</span>
              <el-input v-model="scope" class="nf-missionadd-field__input" placeholder="请输入配送范围" type="number" min="0"></el-input>
            </div>
          </el-col>
        </el-row>
      </div>
    </div>

    <div class="nf-filter-card nf-missionadd-section">
      <div class="nf-filter-card__head">
        <i class="el-icon-user"></i>渠道设置
      </div>
      <div class="nf-missionadd-form">
        <div class="nf-missionadd-field">
          <span class="nf-missionadd-field__label">是否渠道用户：</span>
          <el-radio-group v-model="isChannel">
            <el-radio :label="1">是</el-radio>
            <el-radio :label="0">否</el-radio>
          </el-radio-group>
        </div>
        <div class="nf-missionadd-field" v-if="isChannel==1">
          <span class="nf-missionadd-field__label">渠道用户：</span>
          <el-input v-model="nickName" @focus="userselect" class="nf-missionadd-field__input" placeholder="请选择用户"></el-input>
        </div>
        <div class="nf-missionadd-field" v-if="isChannel==1">
          <span class="nf-missionadd-field__label">渠道佣金：</span>
          <el-input v-model="channelMoney" class="nf-missionadd-field__input" placeholder="请输入渠道佣金"
            onkeyup="value=value.replace(/^(\-)*(\d+)\.(\d\d).*$/,'$1$2.$3')"></el-input>
        </div>
      </div>
    </div>

    <div class="nf-filter-card nf-missionadd-map-card">
      <div class="nf-filter-card__head">
        <i class="el-icon-map-location"></i>地图定位
      </div>
      <div id="container1" class="nf-missionadd-map"></div>
    </div>

    <div class="nf-filter-card nf-missionadd-footer">
      <el-button size="small" type="primary" icon="el-icon-back" @click="prev">取 消</el-button>
      <el-button size="small" type="primary" icon="el-icon-check" @click="addmissionNoticeTo()">保 存</el-button>
    </div>

    <el-dialog title="用户列表" :visible.sync="dialogFormVisible3" center class="nf-missionadd-dialog">
      <div class="nf-missionadd-dialog-filter">
        <el-input class="nf-missionadd-dialog-filter__input" @keydown.enter.native="userclick" clearable placeholder="请输入手机号"
          v-model="phone"></el-input>
        <el-button size="small" type="primary" icon="el-icon-search" @click="userclick">查询</el-button>
        <el-button size="small" type="primary" icon="el-icon-refresh-left" @click="userclose">重置</el-button>
      </div>
      <div class="nf-table-card nf-missionadd-dialog-table">
        <el-table v-loading="tableDataLoading4" v-if="userIds" :data="userIds.list" stripe>
          <el-table-column fixed prop="channelName" width="220" label="渠道商">
            <template slot-scope="scope">
              <span class="nf-missionadd-channel-name">{{scope.row.channelName ? scope.row.channelName : '未设置'}}</span>
            </template>
          </el-table-column>
          <el-table-column prop="phone" width="220" label="手机号">
            <template slot-scope="scope">
              <span>{{scope.row.phone ? scope.row.phone : '未绑定'}}</span>
            </template>
          </el-table-column>
          <el-table-column prop="createTime" width="220" label="创建时间">
          </el-table-column>
          <el-table-column label="操作" fixed="right" width="120">
            <template slot-scope="scope">
              <el-button size="mini" type="primary" @click="confirm(scope.row)">确定</el-button>
            </template>
          </el-table-column>
        </el-table>
        <div class="nf-table-card__pager" v-if="userIds">
          <el-pagination @size-change="handleSizeChange2" @current-change="handleCurrentChange2"
            :page-sizes="[5, 10, 15, 20]" :page-size="size" :current-page="pages"
            layout="total,sizes, prev, pager, next,jumper" :total="userIds.totalCount">
          </el-pagination>
        </div>
      </div>
    </el-dialog>

    <el-dialog title="商铺列表" :visible.sync="dialogFormVisible5" center class="nf-missionadd-dialog">
      <div class="nf-missionadd-dialog-filter nf-missionadd-dialog-filter--shop">
        <div class="nf-missionadd-dialog-filter__fields">
          <span>商铺名：</span>
          <el-input class="nf-missionadd-dialog-filter__input" @keydown.enter.native="select1" placeholder="请输入申请商铺名" v-model="merchantName">
          </el-input>
          <span>电话：</span>
          <el-input class="nf-missionadd-dialog-filter__input" @keydown.enter.native="select1" placeholder="请输入申请电话" v-model="merchantPhone">
          </el-input>
        </div>
        <div class="nf-missionadd-dialog-filter__actions">
          <el-button size="small" type="primary" icon="el-icon-search" @click="select1">查询</el-button>
          <el-button size="small" type="primary" icon="el-icon-refresh-left" @click="cleans">重置</el-button>
        </div>
      </div>
      <div class="nf-table-card nf-missionadd-dialog-table">
        <el-table v-loading="tableDataLoading" :data="renwuData.records" stripe>
          <el-table-column fixed prop="merchantId" label="编号" align="center" width="80">
          </el-table-column>
          <el-table-column prop="nickName" label="渠道商">
            <template slot-scope="scope">
              <el-button size="mini" class="nf-link-btn" type="primary"
                :disabled="!isAuth('userList:details')" @click="updates(scope.row)">
                {{scope.row.nickName ? scope.row.nickName : '未绑定'}}
              </el-button>
            </template>
          </el-table-column>
          <el-table-column prop="merchantTypeName" label="商铺类型">
          </el-table-column>
          <el-table-column prop="merchantName" label="商铺名称">
          </el-table-column>
          <el-table-column prop="merchantLogo" label="商铺logo" width="180" align="center">
            <template slot-scope="scope">
              <img v-if="scope.row.merchantLogo" :src="scope.row.merchantLogo" alt="" width="80" height="80"
                class="nf-missionadd-shop-logo">
              <span v-else>暂无</span>
            </template>
          </el-table-column>
          <el-table-column prop="merchantPhone" label="电话">
          </el-table-column>
          <el-table-column prop="merchantAddress" label="地址" width="300">
            <template slot-scope="scope">
              <span>{{scope.row.merchantProvince}}{{scope.row.merchantCity}}{{scope.row.merchantDistrict}}{{scope.row.merchantAddress}}</span>
            </template>
          </el-table-column>
          <el-table-column prop="isGoods" label="状态" width="100">
            <template slot-scope="scope">
              <span v-if="scope.row.status==1">待审核</span>
              <span v-if="scope.row.status==2">已上架</span>
              <span v-if="scope.row.status==3">拒绝</span>
              <span v-if="scope.row.status==4">下架</span>
            </template>
          </el-table-column>
          <el-table-column prop="createTime" label="创建时间">
          </el-table-column>
          <el-table-column fixed="right" label="操作" width="80" align="center">
            <template slot-scope="scope">
              <el-button size="mini" type="primary" @click="queren(scope.row)">确认</el-button>
            </template>
          </el-table-column>
        </el-table>
        <div class="nf-table-card__pager">
          <el-pagination @size-change="handleSizeChange" @current-change="handleCurrentChange"
            :page-sizes="[10, 20, 30, 40]" :page-size="limit" :current-page="page"
            layout="total,sizes, prev, pager, next,jumper" :total="renwuData.total">
          </el-pagination>
        </div>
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
  import BaiduMap from 'vue-baidu-map/components/map/Map.vue'
  import quillConfig from './quill-config.js'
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
  import axios from 'axios';
  import {
    jsonp
  } from 'vue-jsonp'
  export default {
    name: 'news',
    components: {
      BaiduMap,
      quillEditor
    },
    data() {
      return {
        titles: '添加服务',
        goodsType:'',
        goodsId: '', //服务id
        shangpuList:[],//商铺列表
        shangpuId:'',//商铺Id
        classify: '', //服务平台 1饿了么 2美团
        goodsTitle: '', //服务名称
        goodsPrice: '', //服务价格
        titleImg: '', //服务封面图
        img: [], //服务轮播图
        isGoods: 0, //是否是精选商品 0不是  1是
        isChannel: '', //是否为渠道用户 0否 1是
        channelUserid: '', //渠道用户Id
        channelMoney: '', //渠道用户佣金
        returnMoney: '', //返现积分
        numImg: '', //服务图片数
        numStar: '', //服务评星数
        numWord: '', //服务评论字数
        memberPrice: '', //会员满
        memberMoney: '', //会员减
        price: '', //普通用户满
        money: '', //普通用户减
        startTime: '', //开始时间
        endTime: '', //结束时间
        remark: '', //备注（富文本）
        editorOption: {},
        url: '', //小程序跳转链接
        typeId: '', //品类id
        options: regionData,
        address: '',
        sumNum: '', //服务总数量
        status: 0, //状态 1上架  2下架
        fromType: [],
        fromTypes: [],
        checkAll: false,
        activityIds: '', //分类id
        activityNames: '', //分类名称
        checkedCities: [], //选中分类id合集
        province: '', //省
        city: '', //市
        district: '', //区
        cities: cityOptions,
        isIndeterminate: true,
        longitude: '', //维度
        latitude: '', //经度
        scope: '', //配送范围
        merchantMoney:'',//商家返利金额
        dialogVisible: false,
        // 地图相关
        loadingMap: true,
        BMap: '',
        map: '',
        geoc: '',
        keyword: '',
        showMap: false,
        pointLngLat: '',
        center: {
          lng: 109.45744048529967,
          lat: 36.49771311230842
        },
        storeAddress: [],
        storeAddre: '请选择城市',
        form: {
          province: '',
          city: '', //市
          district: '', //区
        },
        pickerOptions: {
          value1: [],
          value2: ''
        },
        value1: '',
        value2: '',
        missions: 0, //获取修改数据
        dialogImageUrl: [],
        disabled: false,
        quillOption: quillConfig,
        dialogFormVisible3: false,
        tableDataLoading4: false,
        dialogFormVisible5: false,
        tableDataLoading:false,
        phone: '',
        nickName: '',
        member: '',
        userIds: {},
        page: 1,
        pages: 1,
        size: 10,
        // 商铺列表
        limit:5,
        page:1,
        renwuData: {},
        merchantName:'',
        merchantPhone:'',
        shangpuName:'',
      }
    },
    methods: {
      handleSizeChange2(val) {
        this.size = val
        this.tableDataLoading4 = true
        this.userClass()
      },
      handleCurrentChange2(val) {
        this.pages = val
        this.tableDataLoading4 = true
        this.userClass()
      },
      // 返回上一级
      prev() {
        sessionStorage.setItem('page', this.page);
        this.$router.back()
      },
      // 确定添加
      addmissionNoticeTo() {
        this.select()
        console.log('this.img', this.img)
        if(this.goodsType==''){
          this.$notify({
            title: '提示',
            duration: 1800,
            message: '请选择服务类型',
            type: 'warning'
          });
          return
        }
        if(this.goodsType==2){
          if (this.shangpuId == '') {
            this.$notify({
              title: '提示',
              duration: 1800,
              message: '请选择商铺',
              type: 'warning'
            });
            return
          }
          if (this.merchantMoney == '') {
            this.$notify({
              title: '提示',
              duration: 1800,
              message: '请输入商家返利金额',
              type: 'warning'
            });
            return
          }
        }
        if (this.goodsTitle == '') {
          this.$notify({
            title: '提示',
            duration: 1800,
            message: '请输入服务标题',
            type: 'warning'
          });
          return
        }
        if (this.titleImg == '') {
          this.$notify({
            title: '提示',
            duration: 1800,
            message: '请上传服务封面图',
            type: 'warning'
          });
          return
        }
        if (this.img.length == 0) {
          this.$notify({
            title: '提示',
            duration: 1800,
            message: '请上传服务轮播图',
            type: 'warning'
          });
          return
        }
        if (this.memberPrice == '' || this.memberMoney == 0) {
          this.$notify({
            title: '提示',
            duration: 1800,
            message: '请输入会员满返金额',
            type: 'warning'
          });
          return
        }
        if (this.memberPrice < 0 || this.memberMoney < 0) {
          this.$notify({
            title: '提示',
            duration: 1800,
            message: '请输入有效的满返金额',
            type: 'warning'
          });
          return
        }
        if (this.price == '' || this.money == '') {
          this.$notify({
            title: '提示',
            duration: 1800,
            message: '请输入普通用户满减金额',
            type: 'warning'
          });
          return
        }
        if (this.price < 0 || this.money < 0) {
          this.$notify({
            title: '提示',
            duration: 1800,
            message: '请输入普通用户有效的满减金额',
            type: 'warning'
          });
          return
        }
        if (this.fromType == '') {
          this.$notify({
            title: '提示',
            duration: 1800,
            message: '请选择服务品类',
            type: 'warning'
          });
          return
        }
        if (this.url == '') {
          this.$notify({
            title: '提示',
            duration: 1800,
            message: '请输入小程序跳转链接',
            type: 'warning'
          });
          return
        }
        if (this.checkedCities.length == 0) {
          this.$notify({
            title: '提示',
            duration: 1800,
            message: '请选择服务分类',
            type: 'warning'
          });
          return
        }
        if (this.numStar == '' || Number(this.numStar) == null) {
          this.$notify({
            title: '提示',
            duration: 1800,
            message: '请输入有效的评星数量',
            type: 'warning'
          });
          return
        }
        if (this.numImg == '' || Number(this.numImg) == null) {
          this.$notify({
            title: '提示',
            duration: 1800,
            message: '请输入有效的上传图片数量',
            type: 'warning'
          });
          return
        }
        if (this.numWord == '' || Number(this.numWord) == null) {
          this.$notify({
            title: '提示',
            duration: 1800,
            message: '请输入有效的评论字数数量',
            type: 'warning'
          });
          return
        }
        if (this.remark == '') {
          this.$notify({
            title: '提示',
            duration: 1800,
            message: '请输入备注',
            type: 'warning'
          });
          return
        }
        if (this.classify == '') {
          this.$notify({
            title: '提示',
            duration: 1800,
            message: '请选择服务平台',
            type: 'warning'
          });
          return
        }
        if (this.value1 == '') {
          this.$notify({
            title: '提示',
            duration: 1800,
            message: '请选择起止时间',
            type: 'warning'
          });
          return
        }
        if (this.sumNum == '' || Number(this.sumNum) == null) {
          this.$notify({
            title: '提示',
            duration: 1800,
            message: '请输入有效的接单数量',
            type: 'warning'
          });
          return
        }
        if (this.province == '') {
          this.$notify({
            title: '提示',
            duration: 1800,
            message: '请选择所在城市',
            type: 'warning'
          });
          return
        }
        if (this.address == '') {
          this.$notify({
            title: '提示',
            duration: 1800,
            message: '详细地址不能为空',
            type: 'warning'
          });
          return
        }
        if (this.scope == '') {
          this.$notify({
            title: '提示',
            duration: 1800,
            message: '请输入配送范围',
            type: 'warning'
          });
          return
        }
        if (this.isChannel == 1) {
          if (this.channelUserid == '') {
            this.$notify({
              title: '提示',
              duration: 1800,
              message: '请选择渠道用户',
              type: 'warning'
            });
            return
          }
          if (this.channelMoney == '') {
            this.$notify({
              title: '提示',
              duration: 1800,
              message: '请输入渠道佣金',
              type: 'warning'
            });
            return
          }
        }
        // if(this.returnMoney==''){
        //   this.$notify({
        //     title: '提示',
        //     duration: 1800,
        //     message: '请输入返现金额',
        //     type: 'warning'
        //   });
        //   return
        // }
        if (this.isChannel == 0 || this.isChannel == '') {
          this.channelMoney = ''
          this.channelUserid = ''
        }
        if (this.isGoods == 0) {
          this.$notify({
            title: '提示',
            duration: 1800,
            message: '请选择服务是否为精选',
            type: 'warning'
          });
          return
        }
        if (this.status == 0) {
          this.$notify({
            title: '提示',
            duration: 1800,
            message: '请选择服务状态',
            type: 'warning'
          });
          return
        }
        // toString()
        let urls = ''
        if (this.missions == 0) {
          urls = 'wm/insertGoods'
        } else {
          urls = 'wm/updateGoods'
        }
        let that = this
        setTimeout(function() {
          that.$http({
            url: that.$http.adornUrl(urls),
            method: 'post',
            data: that.$http.adornData({
              'activityIds': that.checkedCities.toString(),
              'address': that.address,
              'city': that.city,
              'classify': that.classify,
              'district': that.district,
              'endNum': that.endNum,
              'endTime': that.value1[1].toString(),
              'goodsPrice': that.goodsPrice,
              'goodsTitle': that.goodsTitle,
              'img': that.img.toString(),
              'isGoods': that.isGoods,
              'latitude': that.latitude,
              'longitude': that.longitude,
              'memberMoney': that.memberMoney,
              'memberPrice': that.memberPrice,
              'money': that.money,
              'price': that.price,
              'numImg': that.numImg,
              'numStar': that.numStar,
              'numWord': that.numWord,
              'province': that.province,
              'remark': that.remark,
              'startTime': that.value1[0].toString(),
              'status': that.status,
              'sumNum': that.sumNum,
              'titleImg': that.titleImg,
              'typeId': that.typeId,
              'url': that.url,
              'goodsId': that.goodsId,
              'scope': that.scope,
              'channelUserId': that.channelUserid,
              'channelMoney': that.channelMoney,
              'returnMoney': that.returnMoney,
              'merchantId':that.shangpuId,
              'merchantMoney':that.merchantMoney
            })
          }).then(({
            data
          }) => {
            console.log('提交结果', data)
            if(data.code==0){
              that.$message({
                message: '操作成功',
                type: 'success',
                duration: 1500,
                onClose: () => {
                  that.prev()
                }
              })
            }else{
              that.$message({
                message: data.msg,
                type: 'warning',
                duration: 1500,
                onClose: () => {
                }
              })
            }

          })
        }, 1000)

      },
      // 获取服务分类
      task() {
        this.$http({
          url: this.$http.adornUrl('banner/selectBannerList'),
          method: 'get',
          params: this.$http.adornParams({
            'state': -1,
            'classify': 2,
          })
        }).then(({
          data
        }) => {
          console.log('服务分类', data.data)
          if (data && data.code === 0) {
            let returnData = data.data;
            this.cities = returnData;
          }
        })
      },
      // 获取服务品类
      category() {
        this.$http({
          url: this.$http.adornUrl('helpClassify/selectClassifyList'),
          method: 'get',
          params: this.$http.adornParams({})
        }).then(({
          data
        }) => {
          console.log('服务分品类', data.data)
          if (data && data.code === 0) {
            let returnData = data.data;
            this.fromTypes = returnData;
          }
        })
      },
      onChang(e) {
        console.log(e)
        this.typeId = e
      },
      onChang1(e){
        this.shangpuId = e
      },
      // 封面图片上传
      handleAvatarSuccess(file) {
        this.titleImg = file.data;
      },
      // 轮播图片上传
      handleRemove(file) {
        console.log(file, this.img)
        this.img.push(file.data);
      },
      handleDownload(file) {

        console.log(file, this.img)
      },
      // 删除轮播图
      dels(index) {
        this.img.splice(index, 1);
        console.log(this.img)
      },
      // 分类选择
      handleCheckAllChange(val) {
        this.checkedCities = val ? cityOptions : [];
        this.isIndeterminate = false;
      },
      handleCheckedCitiesChange(value) {
        console.log(value)
        let checkedCount = value.length;
        this.checkAll = checkedCount === this.cities.length;
        this.isIndeterminate = checkedCount > 0 && checkedCount < this.cities.length;
      },
      handleChange55(value) {
        value = this.$refs['cascaderAddr'].currentLabels
        this.province = value[0]
        this.city = value[1]
        this.district = value[2]
        this.form.city = value[1]
        if (this.city == '市辖区') {
          this.city = this.province
        }
        if (this.form.city == '市辖区') {
          this.city = this.province
        }
        console.log(this.$refs['cascaderAddr'].currentLabels)
      },
      //定位获得当前位置信息
      getMyLocation() {
        var geolocation = new qq.maps.Geolocation("WYJBZ-BOVK2-QZSU2-CJHY2-7BFHE-JEFNP", "来点小收入");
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
          var center = new qq.maps.LatLng(34.34281541842994, 108.93970884382725);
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
          jsonp('https://apis.map.qq.com/ws/geocoder/v1/?location=' + event.latLng.getLat() + ',' + event.latLng
            .getLng() + '&key=WYJBZ-BOVK2-QZSU2-CJHY2-7BFHE-JEFNP&get_poi=1&output=jsonp', {
              myCustomUrlParam: 'veryNice'
            }).then(response => {
            console.log('response', response, response.result.formatted_addresses.recommend)
            that.address = response.result.formatted_addresses.recommend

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
          var marker = new qq.maps.Marker({
            map: map,
            position: event.latLng
          });
          markersArray.push(marker);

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
      select() {
        console.log(this.address)
        // this.address = this.province+ this.city+this.district+this.address
        var addr = this.province + this.city + this.district + this.address
        let that = this
        jsonp('https://apis.map.qq.com/ws/geocoder/v1/?address==' + addr +
          '&key=WYJBZ-BOVK2-QZSU2-CJHY2-7BFHE-JEFNP&get_poi=1&output=jsonp', {
            myCustomUrlParam: 'veryNice'
          }).then(response => {
          // handle success
          console.log('response', response)
          that.longitude = response.result.location.lng; // 经度
          that.latitude = response.result.location.lat; // 纬度
          // that.address = response.result.title
          that.setMap()
        }).catch(error => {
          // handle error
        }).then(() => {
          // always executed
        });
      },
      changeaa(e) {
        console.log('eeee', e)
      },
      // 获取用户
      userselect() {
        this.dialogFormVisible3 = true
        this.tableDataLoading4 = true
        this.userClass()
      },
      // 获取用户列表
      userClass() {
        let phone = -1
        if (this.phone) {
          phone = this.phone
        }
        let nickName = -1
        if (this.nickName) {
          nickName = this.nickName
        }
        this.$http({
          url: this.$http.adornUrl('user/selectUserList'),
          method: 'get',
          params: this.$http.adornParams({
            'page': this.pages,
            'limit': this.size,
            'isChannel': 1,
            'phone': this.phone,
            'member': -1,
            'address': '',
            'teamIndex': -2
          })
        }).then(({
          data
        }) => {
          this.tableDataLoading4 = false
          let returnData = data.data
          this.userIds = returnData
        })
      },
      // 查询用户列表
      userclick() {
        this.pages = 1
        this.tableDataLoading4 = true
        this.userClass()
      },
      // 重置用户列表数据
      userclose() {
        this.phone = ''
        this.nickName = ''
        this.tableDataLoading4 = true
        this.userClass()
      },
      // 确定用户
      confirm(row) {
        this.channelUserid = row.userId
        console.log(row, this.channelUserid)
        this.nickName = row.channelName
        this.phone = row.phone
        if (this.nickName == '' || this.nickName == null) {
          this.nickName = row.phone
        }
        this.dialogFormVisible3 = false
      },
      // 获取商铺列表
      spList() {
        this.$http({
          url: this.$http.adornUrl(`goodsMerchant/selectGoodsMerchantList`),
          method: 'get',
          params: this.$http.adornParams({
            'merchantPhone':'',
            'merchantName': '',
            'status': ''
          })
        }).then(({
          data
        }) => {
          console.log('服务分品类', data.data)
          if (data && data.code === 0) {
            let returnData = data.data;
            this.shangpuList = returnData;
          }
        })
      },
      shangpu(){
        this.dialogFormVisible5 = true
        this.dataSelect()
      },
      // 获取商铺列表
      dataSelect() {
        this.tableDataLoading = true
        this.$http({
          url: this.$http.adornUrl(`goodsMerchant/selectGoodsMerchantPage`),
          method: 'get',
          params: this.$http.adornParams({
            'page': this.page,
            'limit': this.limit,
            'merchantPhone':this.merchantPhone,
            'merchantName': this.merchantName,
            'status': 0
          })
        }).then(({
          data
        }) => {
          if (data && data.code === 0) {
            console.log(data)
            this.tableDataLoading = false
            let returnData = data.data;
            this.renwuData = returnData
          }
        })
      },
      select1(){
        this.dataSelect()
      },
      cleans(){
        this.merchantName = ''
        this.merchantPhone = ''
        this.dataSelect()
      },
      handleSizeChange(val) {
        this.limit = val
        this.dataSelect()
      },
      handleCurrentChange(val) {
        this.page = val
        this.dataSelect()
      },
      queren(row){
        this.shangpuId = row.merchantId
        this.shangpuName = row.merchantName
        this.dialogFormVisible5 = false
      },
    },
    width() {
      console.log('111111111111111')
    },
    mounted() {
      this.spList()
      let missions = this.$route.query.missions
      this.missions = missions
      console.log('missions',missions,missions.img)
      if (missions != 0) {
        this.titles = '修改服务'
        if(missions.activityIds){
          this.activityIds = missions.activityIds.split(',');
        }
        if(missions.merchantId){
          this.goodsType = 2
          this.shangpuId = missions.merchantId
          this.shangpuName = missions.merchantName
        }else{
          this.goodsType = 1
        }
        this.address = missions.address;
        this.city = missions.city;
        this.classify = missions.classify;
        this.district = missions.district;
        this.endNum = missions.endNum;
        this.endTime = missions.endTime;
        this.goodsPrice = missions.goodsPrice;
        this.goodsTitle = missions.goodsTitle;
        this.img = missions.img.split(',');
        this.dialogImageUrl = missions.img.split(',');
        console.log('this.dialogImageUrl', this.dialogImageUrl)
        this.isGoods = missions.isGoods;
        this.latitude = missions.latitude;
        this.longitude = missions.longitude;
        this.memberMoney = missions.memberMoney;
        this.memberPrice = missions.memberPrice;
        this.money = missions.money;
        this.price = missions.price;
        this.numImg = missions.numImg;
        this.numStar = missions.numStar;
        this.numWord = missions.numWord;
        this.province = missions.province;
        this.remark = missions.remark;
        this.startTime = missions.startTime;
        this.status = missions.status;
        this.sumNum = missions.sumNum;
        this.titleImg = missions.titleImg;
        this.typeId = missions.typeId;
        this.url = missions.url;
        this.goodsId = missions.goodsId
        this.fromType = missions.typeName;
        this.scope = missions.scope;
        this.merchantMoney = missions.merchantMoney
        if(missions.activityIds){
          this.checkedCities = missions.activityIds.split(',')
          let a = []
          for (var i in this.checkedCities) {
            a.push(Number(this.checkedCities[i]))
          }
          console.log(this.checkedCities, a)
          this.checkedCities = a
        }


        let value1 = [];
        value1.push(this.startTime)
        value1.push(this.endTime)
        this.value1 = value1
        this.returnMoney = missions.returnMoney
        this.storeAddress.push(this.province)
        this.storeAddress.push(this.city)
        this.storeAddress.push(this.district)
        this.storeAddre = this.province + '/' + this.city + '/' + this.district
        if (missions.channelUserId) {
          this.isChannel = 1
          this.channelMoney = missions.channelMoney
          this.channelUserid = missions.channelUserId
          this.nickName = missions.channelName
        } else {
          this.isChannel = 0
        }
      }
      console.log("获取数据", missions, this.$route.query.page)
      this.page = this.$route.query.page
      this.getMyLocation();
      this.task();
      this.category()
    }
  }
</script>

<style scoped>
.nf-missionadd-page {
  overflow-x: hidden;
}

.nf-missionadd-toolbar {
  display: flex;
  align-items: center;
  justify-content: space-between;
  flex-wrap: wrap;
  gap: 12px;
  padding: 12px 16px;
}

.nf-missionadd-back {
  display: inline-flex;
  align-items: center;
  gap: 4px;
  font-size: 14px;
  color: #01c3c5;
  text-decoration: none;
}

.nf-missionadd-back:hover {
  color: #019192;
}

.nf-missionadd-back__icon {
  width: 1.2em;
  height: 1.2em;
}

.nf-missionadd-toolbar__tip {
  font-size: 13px;
  color: #909399;
}

.nf-missionadd-form {
  padding: 12px 16px 16px;
}

.nf-missionadd-field {
  display: flex;
  align-items: center;
  flex-wrap: wrap;
  gap: 12px;
  margin-bottom: 12px;
}

.nf-missionadd-field:last-child {
  margin-bottom: 0;
}

.nf-missionadd-field--block {
  align-items: flex-start;
}

.nf-missionadd-field--inline {
  align-items: center;
}

.nf-missionadd-field--col {
  flex-direction: column;
  align-items: stretch;
  gap: 6px;
}

.nf-missionadd-field__label {
  flex-shrink: 0;
  width: 140px;
  font-size: 13px;
  color: #606266;
  text-align: right;
}

.nf-missionadd-field--col .nf-missionadd-field__label {
  width: auto;
  text-align: left;
}

.nf-missionadd-field--block .nf-missionadd-field__label {
  padding-top: 4px;
}

.nf-missionadd-field__input {
  flex: 1;
  min-width: 200px;
  max-width: 480px;
}

.nf-missionadd-field__input--date {
  max-width: 520px;
}

.nf-missionadd-inline-group {
  display: flex;
  align-items: center;
  flex-wrap: wrap;
  gap: 8px;
  font-size: 13px;
  color: #606266;
}

.nf-missionadd-inline-input {
  width: 160px;
}

.nf-missionadd-checkbox-group {
  flex: 1;
  display: flex;
  flex-wrap: wrap;
  gap: 8px 20px;
}

.nf-missionadd-checkbox-item {
  display: inline-block;
}

.nf-missionadd-media {
  padding: 12px 16px 16px;
}

.nf-missionadd-media__row {
  display: flex;
  align-items: flex-start;
  gap: 12px;
  margin-bottom: 16px;
}

.nf-missionadd-media__row:last-child {
  margin-bottom: 0;
}

.nf-missionadd-media__row--carousel {
  flex-wrap: wrap;
}

.nf-missionadd-media__label {
  flex-shrink: 0;
  width: 140px;
  font-size: 13px;
  color: #606266;
  text-align: right;
  padding-top: 8px;
}

.nf-missionadd-upload {
  width: 148px;
  height: 148px;
  background-color: #fbfdff;
  border: 1px dashed #c0ccda;
  border-radius: 6px;
  text-align: center;
  overflow: hidden;
}

.nf-missionadd-upload--cover {
  line-height: 148px;
}

.nf-missionadd-cover-img {
  width: 148px;
  height: 148px;
  object-fit: cover;
  border-radius: 6px;
}

.nf-missionadd-upload-icon {
  font-size: 28px;
  color: #8c939d;
}

.nf-missionadd-carousel {
  display: flex;
  flex-wrap: wrap;
  align-items: flex-start;
  gap: 10px;
  flex: 1;
}

.nf-missionadd-carousel-upload {
  display: inline-block;
}

.nf-missionadd-quill {
  flex: 1;
  width: 100%;
  max-width: 100%;
  height: 300px;
  padding-bottom: 50px;
  margin-bottom: 16px;
}

.nf-missionadd-map {
  width: 100%;
  height: 500px;
  margin: 0 16px 16px;
  border-radius: 8px;
  overflow: hidden;
  border: 1px solid #E8EAED;
}

.nf-missionadd-map-card .nf-filter-card__head {
  margin-bottom: 0;
}

.nf-missionadd-footer {
  display: flex;
  justify-content: center;
  gap: 16px;
  padding: 12px 16px;
}

.nf-missionadd-dialog-filter {
  display: flex;
  align-items: center;
  flex-wrap: wrap;
  gap: 12px;
  margin-bottom: 12px;
  padding: 0 4px;
}

.nf-missionadd-dialog-filter--shop {
  flex-direction: column;
  align-items: stretch;
}

.nf-missionadd-dialog-filter__fields {
  display: flex;
  align-items: center;
  flex-wrap: wrap;
  gap: 8px 12px;
  font-size: 13px;
  color: #606266;
}

.nf-missionadd-dialog-filter__input {
  width: 180px;
}

.nf-missionadd-dialog-filter__actions {
  display: flex;
  gap: 8px;
}

.nf-missionadd-dialog-table {
  margin-top: 0;
}

.nf-missionadd-channel-name {
  color: #f56c6c;
}

.nf-missionadd-shop-logo {
  border-radius: 50%;
}

.imgs {
  position: relative;
  border-radius: 6px;
  width: 148px;
  height: 148px;
  display: inline-block;
  overflow: hidden;
  border: 1px solid #E8EAED;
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
  cursor: pointer;
}

.imgs:hover .dels {
  width: 100%;
  height: 100%;
  background: #000;
  display: block;
  opacity: 0.5;
}

.nf-missionadd-form .el-row {
  margin-bottom: 12px;
}

.nf-missionadd-form .el-row:last-child {
  margin-bottom: 0;
}
</style>
