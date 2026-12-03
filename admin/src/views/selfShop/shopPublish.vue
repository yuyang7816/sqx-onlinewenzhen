<template>
  <div class="nf-page nf-shoppublish-page">
    <div class="nf-page-hero">
      <span class="nf-page-hero__badge">自营商城 / 商品</span>
      <h2 class="nf-page-hero__title">商品发布</h2>
      <p class="nf-page-hero__desc">填写商品标题、分类、价格、规格、图片与详情，发布后加入自营商品管理列表</p>
    </div>

    <div class="nf-filter-card nf-shoppublish-toolbar-card">
      <div class="nf-filter-card__head">
        <i class="el-icon-back"></i>页面操作
      </div>
      <div class="nf-shoppublish-toolbar">
        <a href="#" class="nf-shoppublish-back" @click.prevent="prev">
          <icon-svg name="jiantou" class="nf-shoppublish-back__icon"></icon-svg>
          返回列表
        </a>
        <span class="nf-shoppublish-toolbar__tip">填写完成后请点击底部发布按钮提交</span>
      </div>
    </div>

    <div class="nf-filter-card nf-shoppublish-basic">
      <div class="nf-filter-card__head">
        <i class="el-icon-goods"></i>基础信息
      </div>
      <div class="nf-shoppublish-form">
        <el-row :gutter="16">
          <el-col :span="6">
            <div class="nf-shoppublish-field">
              <span class="nf-shoppublish-field__label">商品标题：</span>
              <el-input class="nf-shoppublish-field__input" placeholder="请输入商品标题" v-model="title" autosize></el-input>
            </div>
          </el-col>
          <el-col :span="6">
            <div class="nf-shoppublish-field">
              <span class="nf-shoppublish-field__label">商品分类：</span>
              <el-cascader class="nf-shoppublish-field__input" v-model="value" :options="typeDatas"
                placeholder="请选择商品分类" :show-all-levels="false" @change="handleChange1">
              </el-cascader>
            </div>
          </el-col>
          <el-col :span="6">
            <div class="nf-shoppublish-field">
              <span class="nf-shoppublish-field__label">商品原价：</span>
              <el-input class="nf-shoppublish-field__input" placeholder="请输入商品原价" type="number" :min="0"
                :controls="false" v-model="originalPrice" autosize
                onkeyup="value=value.replace(/^\D*(\d*(?:\.\d{0,2})?).*$/g, '$1')"></el-input>
            </div>
          </el-col>
          <el-col :span="6">
            <div class="nf-shoppublish-field">
              <span class="nf-shoppublish-field__label">商品价格：</span>
              <el-input class="nf-shoppublish-field__input" placeholder="请输入商品价格" type="number" :min="0"
                :controls="false" v-model="price" autosize
                onkeyup="value=value.replace(/^\D*(\d*(?:\.\d{0,2})?).*$/g, '$1')"></el-input>
            </div>
          </el-col>
        </el-row>
        <el-row :gutter="16">
          <el-col :span="6">
            <div class="nf-shoppublish-field">
              <span class="nf-shoppublish-field__label">商品佣金：</span>
              <el-input class="nf-shoppublish-field__input" placeholder="请输入商品佣金" type="number" :min="0"
                :controls="false" v-model="commissionPrice" autosize></el-input>
            </div>
          </el-col>
          <el-col :span="6">
            <div class="nf-shoppublish-field">
              <span class="nf-shoppublish-field__label">商品销量：</span>
              <el-input class="nf-shoppublish-field__input" placeholder="请输入商品销量" type="number" :min="0"
                :controls="false" v-model="sales" autosize></el-input>
            </div>
          </el-col>
          <el-col :span="6">
            <div class="nf-shoppublish-field">
              <span class="nf-shoppublish-field__label">商品状态：</span>
              <el-select v-model="status" class="nf-shoppublish-field__input" placeholder="请选择商品状态">
                <el-option v-for="(item,index) in statusmain2" :key="item.index" :label="item.label"
                  :value="item.value">
                </el-option>
              </el-select>
            </div>
          </el-col>
          <el-col :span="6">
            <div class="nf-shoppublish-field">
              <span class="nf-shoppublish-field__label">必买理由：</span>
              <el-input class="nf-shoppublish-field__input" placeholder="请输入必买理由" v-model="buyReason"
                autosize></el-input>
            </div>
          </el-col>
        </el-row>
        <el-row :gutter="16">
          <el-col :span="6">
            <div class="nf-shoppublish-field">
              <span class="nf-shoppublish-field__label">是否发货：</span>
              <el-select v-model="isExpress" class="nf-shoppublish-field__input" placeholder="请选择商品是否发货">
                <el-option v-for="(item,index) in isExpressmain" :key="item.index" :label="item.label"
                  :value="item.value">
                </el-option>
              </el-select>
            </div>
          </el-col>
          <el-col :span="6">
            <div class="nf-shoppublish-field nf-shoppublish-field--radio">
              <span class="nf-shoppublish-field__label">精选好物：</span>
              <el-radio-group v-model="isSelect">
                <el-radio :label="1">是</el-radio>
                <el-radio :label="0">否</el-radio>
              </el-radio-group>
            </div>
          </el-col>
          <el-col :span="6">
            <div class="nf-shoppublish-field nf-shoppublish-field--radio">
              <span class="nf-shoppublish-field__label">首页商品：</span>
              <el-radio-group v-model="homeGoods">
                <el-radio :label="1">是</el-radio>
                <el-radio :label="0">否</el-radio>
              </el-radio-group>
            </div>
          </el-col>
          <el-col :span="6">
            <div class="nf-shoppublish-field nf-shoppublish-field--radio">
              <span class="nf-shoppublish-field__label">每日推荐：</span>
              <el-radio-group v-model="isRecommend">
                <el-radio :label="1">是</el-radio>
                <el-radio :label="0">否</el-radio>
              </el-radio-group>
            </div>
          </el-col>
        </el-row>
      </div>
    </div>

    <div class="nf-filter-card nf-shoppublish-media">
      <div class="nf-filter-card__head">
        <i class="el-icon-picture-outline"></i>商品图片
      </div>
      <div class="nf-shoppublish-media__row">
        <span class="nf-shoppublish-media__label">商品封面图：</span>
        <div class="nf-shoppublish-upload nf-shoppublish-upload--cover">
          <el-upload class="avatar-uploader" v-model="coverImg" :action="$http.adornUrlUp('alioss/upload')"
            :show-file-list="false" :on-success="handleAvatarSuccess1">
            <img v-if="coverImg" :src="coverImg" class="avatar nf-shoppublish-cover-img" />
            <i v-else class="el-icon-plus avatar-uploader-icon nf-shoppublish-upload-icon"></i>
          </el-upload>
        </div>
      </div>
      <div class="nf-shoppublish-media__row nf-shoppublish-media__row--carousel">
        <span class="nf-shoppublish-media__label">商品轮播图：</span>
        <div class="nf-shoppublish-carousel">
          <el-upload :action="$http.adornUrlUp('alioss/upload')" list-type="picture-card"
            :on-success="handleUploadSuccess" :on-change="handleChange" :on-remove="handleRemove">
            <i class="el-icon-plus"></i>
          </el-upload>
        </div>
      </div>
    </div>

    <div class="nf-filter-card nf-shoppublish-spec">
      <div class="nf-filter-card__head">
        <i class="el-icon-s-grid"></i>商品规格
      </div>
      <div class="nf-shoppublish-spec__row">
        <span class="nf-shoppublish-spec__label">商品规格：</span>
        <el-radio-group v-model="guige" @change="guigeChange">
          <el-radio :label="0">单规格</el-radio>
          <el-radio :label="1">多规格</el-radio>
        </el-radio-group>
        <div v-if="guigeshow" class="nf-shoppublish-spec__select">
          <el-select v-model="ruleId" placeholder="请选择商品规格" class="nf-shoppublish-field__input"
            @change="selectTrigger(ruleId)">
            <el-option v-for="(item,index) in specifdata" :key="item.index" :label="item.ruleName" :value="item.id">
            </el-option>
          </el-select>
        </div>
      </div>
      <div v-if="ruleValue" class="nf-shoppublish-rule-list">
        <div class="ruleitem" v-for="(item,index) in ruleValue" :key="index">
          <div>{{item.value}} <span @click="deleterule(index)">
              <icon-svg name="shanchu" class="ruleicon"></icon-svg>
            </span></div>
          <div>
            <el-tag :key="tag" v-for="(tag,j) in item.detail.split(',')" closable :disable-transitions="false"
              @close="handleClose(tag,j,item)">
              {{tag}}
            </el-tag>
            <el-input class="input-new-tag" v-model="inputValues[index]" ref="saveTagInput" size="small"
              style="width:120px;" placeholder="请输入属性名" @keyup.enter.native="handleInputConfirm(index,item)">
            </el-input>
            <el-button class="button-new-tag" size="small" @click="handleInputConfirm(index,item)">添加</el-button>
          </div>
        </div>
        <div class="nf-shoppublish-spec-actions" v-if="ruleshow">
          <div v-if="isshow" class="btn_specif">
            <el-button type="primary" size="small" @click="btnToclick()">添加新规格</el-button>
            <el-button type="success" size="small" @click="create()">立即生成</el-button>
          </div>
        </div>
        <div v-if="!isshow" class="nf-shoppublish-spec-inline">
          <div class="nf-shoppublish-spec-inline__item">
            <span class="nf-shoppublish-spec-inline__label">规格：</span>
            <el-input class="nf-shoppublish-spec-inline__input" v-model="releobject.value" placeholder="例:颜色"></el-input>
          </div>
          <div class="nf-shoppublish-spec-inline__item">
            <span class="nf-shoppublish-spec-inline__label">规格值：</span>
            <el-input class="nf-shoppublish-spec-inline__input" v-model="releobject.detail" placeholder="例:黑色"></el-input>
          </div>
          <div class="nf-shoppublish-spec-inline__actions">
            <el-button type="primary" size="small" @click="speciTo()">确 定</el-button>
            <el-button size="small" @click="speciTotwo()">取 消</el-button>
          </div>
        </div>
      </div>
    </div>

    <div class="nf-table-card nf-shoppublish-attr" v-if="propshow">
      <div class="nf-filter-card__head">
        <i class="el-icon-s-order"></i>商品属性
      </div>
      <div class="property_table">
        <table class="nf-shoppublish-attr-header">
          <tr>
            <th v-for="item in headerData" :key="item">{{item}}</th>
          </tr>
        </table>
        <el-table :data="valueData" stripe>
          <el-table-column v-if="detailJson.length == 1" prop="value0" width="120">
          </el-table-column>
          <el-table-column v-if="detailJson.length == 2" prop="value0" width="120">
          </el-table-column>
          <el-table-column v-if="detailJson.length == 2" prop="value1" width="120">
          </el-table-column>
          <el-table-column v-if="detailJson.length == 3" prop="value0" width="120">
          </el-table-column>
          <el-table-column v-if="detailJson.length == 3" prop="value1" width="120">
          </el-table-column>
          <el-table-column v-if="detailJson.length == 3" prop="value2" width="120">
          </el-table-column>
          <el-table-column v-if="detailJson.length == 4" prop="value0" width="120">
          </el-table-column>
          <el-table-column v-if="detailJson.length == 4" prop="value1" width="120">
          </el-table-column>
          <el-table-column v-if="detailJson.length == 4" prop="value2" width="120">
          </el-table-column>
          <el-table-column v-if="detailJson.length == 4" prop="value3" width="120">
          </el-table-column>
          <el-table-column v-if="detailJson.length == 5" prop="value0" width="120">
          </el-table-column>
          <el-table-column v-if="detailJson.length == 5" prop="value1" width="120">
          </el-table-column>
          <el-table-column v-if="detailJson.length == 5" prop="value2" width="120">
          </el-table-column>
          <el-table-column v-if="detailJson.length == 5" prop="value3" width="120">
          </el-table-column>
          <el-table-column v-if="detailJson.length == 5" prop="value4" width="120">
          </el-table-column>
          <el-table-column prop="skuImg" width="100">
            <template slot-scope="scope">
              <div class="imgWrap nf-shoppublish-sku-upload">
                <el-upload style="width: 60px;height: 60px;" class="avatar-uploader" v-model="scope.row.skuImg"
                  :action="$http.adornUrlUp('alioss/upload')" :show-file-list="false"
                  :on-success="handleAvatarSuccess">
                  <img v-if="scope.row.skuImg" :src="scope.row.skuImg" class="avatar"
                    style="border-radius: 6px;width:60px;height: 60px;" @click="curRowIndex=scope.$index" />
                  <i v-else class="el-icon-plus avatar-uploader-icon" @click="curRowIndex=scope.$index"></i>
                </el-upload>
              </div>
            </template>
          </el-table-column>
          <el-table-column prop="skuOriginalPrice" width="120">
            <template slot-scope="scope">
              <div>
                <el-input type="text" v-model="scope.row.skuOriginalPrice" style="width:80px;font-size:14px;"
                  onkeyup="value=value.replace(/^\D*(\d*(?:\.\d{0,0})?).*$/g, '$1')" min="0">
                </el-input>
              </div>
            </template>
          </el-table-column>
          <el-table-column prop="skuPrice" width="120">
            <template slot-scope="scope">
              <div>
                <el-input type="text" v-model="scope.row.skuPrice" style="width:80px;font-size:14px;"
                  onkeyup="value=value.replace(/^\D*(\d*(?:\.\d{0,0})?).*$/g, '$1')" min="0">
                </el-input>
              </div>
            </template>
          </el-table-column>
          <el-table-column prop="stock" width="120">
            <template slot-scope="scope">
              <div>
                <el-input type="text" v-model="scope.row.stock" style="width:80px;font-size:14px;"
                  onkeyup="value=value.replace(/^(0+)|[^\d]+/g,'')" min="0">
                </el-input>
              </div>
            </template>
          </el-table-column>
          <el-table-column prop="sales" width="120">
            <template slot-scope="scope">
              <div>
                <el-input type="text" v-model="scope.row.sales" style="width:80px;font-size:14px;"
                  onkeyup="value=value.replace(/^(0+)|[^\d]+/g,'')" min="0">
                </el-input>
              </div>
            </template>
          </el-table-column>
          <el-table-column width="120">
            <template slot-scope="scope">
              <el-button :disabled="!isAuth('userList:delete')" size="mini" type="danger"
                @click="deleter(scope.$index)">删除
              </el-button>
            </template>
          </el-table-column>
        </el-table>
      </div>
    </div>

    <div class="nf-table-card nf-shoppublish-attr" v-if="propshow1">
      <div class="nf-filter-card__head">
        <i class="el-icon-s-order"></i>商品属性
      </div>
      <div class="property_table">
        <table class="nf-shoppublish-attr-header nf-shoppublish-attr-header--single">
          <tr>
            <th v-for="item in headerData2" :key="item">{{item}}</th>
          </tr>
        </table>
        <el-table :data="valueData2" stripe>
          <el-table-column prop="skuImg" width="150">
            <template slot-scope="scope">
              <div class="imgWrap nf-shoppublish-sku-upload">
                <el-upload style="width: 60px;height: 60px;" class="avatar-uploader" v-model="scope.row.skuImg"
                  :action="$http.adornUrlUp('alioss/upload')" :show-file-list="false"
                  :on-success="handleAvatarSuccess3">
                  <img v-if="scope.row.skuImg" :src="scope.row.skuImg" class="avatar"
                    style="border-radius: 6px;width:60px;height: 60px;" @click="curRowIndex=scope.$index" />
                  <i v-else class="el-icon-plus avatar-uploader-icon" @click="curRowIndex=scope.$index"></i>
                </el-upload>
              </div>
            </template>
          </el-table-column>
          <el-table-column prop="skuOriginalPrice" width="150">
            <template slot-scope="scope">
              <div>
                <el-input type="text" v-model="scope.row.skuOriginalPrice" style="width:80px;font-size:14px;"
                  onkeyup="value=value.replace(/^\D*(\d*(?:\.\d{0,2})?).*$/g, '$1')" min="0">
                </el-input>
              </div>
            </template>
          </el-table-column>
          <el-table-column prop="skuPrice" width="150">
            <template slot-scope="scope">
              <div>
                <el-input type="text" v-model="scope.row.skuPrice" style="width:80px;font-size:14px;"
                  onkeyup="value=value.replace(/^\D*(\d*(?:\.\d{0,2})?).*$/g, '$1')" min="0">
                </el-input>
              </div>
            </template>
          </el-table-column>
          <el-table-column prop="stock" width="150">
            <template slot-scope="scope">
              <div>
                <el-input type="text" v-model="scope.row.stock" style="width:80px;font-size:14px;"
                  onkeyup="value=value.replace(/^(0+)|[^\d]+/g,'')" min="0">
                </el-input>
              </div>
            </template>
          </el-table-column>
          <el-table-column prop="sales" width="150">
            <template slot-scope="scope">
              <div>
                <el-input type="text" v-model="scope.row.sales" style="width:80px;font-size:14px;"
                  onkeyup="value=value.replace(/^(0+)|[^\d]+/g,'')" min="0">
                </el-input>
              </div>
            </template>
          </el-table-column>
        </el-table>
      </div>
    </div>

    <div class="nf-filter-card nf-shoppublish-shipping">
      <div class="nf-filter-card__head">
        <i class="el-icon-truck"></i>配送设置
      </div>
      <div class="nf-shoppublish-shipping__row">
        <span class="nf-shoppublish-shipping__label">是否包邮：</span>
        <el-radio-group v-model="positage" @change="agreeChange">
          <el-radio :label="0">是</el-radio>
          <el-radio :label="1">否</el-radio>
          <el-input v-if="priceshow" class="nf-shoppublish-shipping__input" placeholder="请输入邮费" type="number" min="0"
            v-model="postagePrice" autosize
            onkeyup="value=value.replace(/^\D*(\d*(?:\.\d{0,2})?).*$/g, '$1')"></el-input>
        </el-radio-group>
      </div>
    </div>

    <div class="nf-filter-card nf-shoppublish-detail">
      <div class="nf-filter-card__head">
        <i class="el-icon-document"></i>商品详情
      </div>
      <div class="nf-shoppublish-detail__editor tinymce-content">
        <quill-editor ref="myTextEditor" v-model="descrition" :options="quillOption" class="nf-shoppublish-quill">
        </quill-editor>
      </div>
    </div>

    <div class="nf-filter-card nf-shoppublish-footer">
      <el-button size="small" type="primary" icon="el-icon-back" @click="prev">返回上一页</el-button>
      <el-button size="small" type="primary" icon="el-icon-check" @click="artiReleass">发布商品</el-button>
    </div>
  </div>
</template>

<script>
  
  import {
    quillEditor
  } from 'vue-quill-editor'
  import 'quill/dist/quill.core.css'
  import 'quill/dist/quill.snow.css'
  import 'quill/dist/quill.bubble.css'
  import quillConfig from '../mission/quill-config.js'
  export default {
    name: 'news',
    components: {
      quillEditor
    },
    data() {
      return {
        specif: '',
        typeId: '',
        title: '',
        merchants: '',
        originalPrice: '',
        price: '',
        memberPrice: '',
        positage: 0,
        guige: 1,
        skuImg: '',
        ruleId: '',
        postagePrice: 0,
        priceshow: true,
        isshow: true,
        commissionPrice: '',
        buyReason: '',
        ruleshow: false,
        propshow: false,
        guigeshow: true,
        propshow1: false,
        ruleValue: [],
        attr: [],
        attrs: [],
        headerData: [],
        valueData: [],
        detailJson: [],
        inputValues: {
          inputValue0: '',
          inputValue1: '',
          inputValue2: '',
          inputValue3: '',
          inputValue4: '',
          inputValue5: ''
        },
        sku: [],
        img: '',
        sales: '',
        status: '',
        photos: '',
        typeDatas: [],
        value: [],
        isSelect: 1,
        homeGoods: 1,
        isRecommend: 1,
        isExpress: '',
        coverImg: '',
        valueData2: [],
        headerData2: [],
        statusmain2: [{
            value: 1,
            label: '上架'
          },
          {
            value: 2,
            label: '下架'
          }
        ],
        isExpressmain: [{
            value: 1,
            label: '普通商品需要发货'
          },
          {
            value: 2,
            label: '虚拟商品无需发货'
          },
          {
            value: 3,
            label: '门店核销无需发货'
          }
        ],
        attrName: '',
        ruleName: '',
        attrValue: [],
        releobject: {
          value: '',
          detail: ''
        },
        brandId: '',
        brandIds: [],
        specifdata: [],
        dialogVisible: false,
        isShow: false,
        hideUpload: false,
        limit: 1,
        id: '',
        hasChange: false,
        hasInit: false,
        tinymceId: 'tinymceId',
        height: 435,
        toolbar: [],
        menubar: 'file edit insert view format table',
        languageTypeList: {
          'en': 'en',
          'zh': 'zh_CN'
        },
        artiCletypes: [],
        // 富文本内容
        descrition: '',
		quillOption: quillConfig,
      }
    },
    
    methods: {
      // 图标上传
      handleAvatarSuccess(file) {
        if (this.curRowIndex == 0) {
          this.skuImg = file.data;
          this.valueData[0].skuImg = this.skuImg
          console.log('this.valueData',this.valueData)
          return
        } else {
          this.skuImg = file.data;
          this.valueData[this.curRowIndex].skuImg = this.skuImg
        }
        console.log('this.valueData',this.valueData)
      },
      // 图标上传
      handleAvatarSuccess3(file) {
        this.skuImg = file.data;
        this.valueData2[0].skuImg = this.skuImg
        console.log('this.valueData2',this.valueData2)
      },
      // 是否包邮
      agreeChange(val) {
        if (val == 1) {
          this.priceshow = true
          this.postagePrice = ''
        } else {
          this.priceshow = false
          this.postagePrice = 0
        }
      },
      // 是否多规格
      guigeChange(val) {
        if (val == 1) {
          this.ruleId = ''
          this.guigeshow = true
          this.propshow1 = false
        } else {
          this.ruleId = 0
          this.guigeshow = false
          this.propshow1 = true
          this.propshow = false
          this.ruleshow = false
          this.attr = []
          this.ruleValue = []
          this.guigeclect()
        }
      },
      // 单规格
      guigeclect() {
        if (this.originalPrice == '') {
          this.originalPrice = '0'
        }
        if (this.price == '') {
          this.price = '0'
        }
        if (this.memberPrice == '') {
          this.memberPrice = '0'
        }
        this.$http({
          url: this.$http.adornUrl('goods/onlyFormatAttr'),
          method: 'get',
          params: this.$http.adornParams({
            'originalPrice': this.originalPrice,
            'price': this.price,
            'memberPrice': this.price,
            'coverImg': this.coverImg,
          })
        }).then(({
          data
        }) => {
          let returnData = data.data;
          this.headerData2 = returnData.header
          this.valueData2 = returnData.value
          this.propshow = false
          this.propshow1 = true
          this.sku = returnData.value
        })
      },
      handleChange1(value) {
        this.value.forEach(element => {
          this.typeId = element;
        });
      },
      handleChange(file, fileList) {
        this.hideUpload = fileList.length >= this.limit;
      },
      handleRemove(file, fileList) {
        this.hideUpload = fileList.length >= this.limit;
      },
      handleAvatarSuccess1(file, fileList) {
        this.coverImg = file.data
      },
      //上传成功
      handleUploadSuccess(file, fileList) {
        this.photos += file.data + ','
      },
      // 返回上一级
      prev() {
        this.$router.back()
      },
      // 发布商品
      artiReleass() {
        let photost = this.photos;
        photost = photost.substr(0, photost.length - 1)
        if (this.title == '') {
          this.$notify({
            title: '提示',
            duration: 1800,
            message: '请输入商品标题',
            type: 'warning'
          });
          return
        }
        if (this.typeId == '') {
          this.$notify({
            title: '提示',
            duration: 1800,
            message: '请选择商品类型',
            type: 'warning'
          });
          return
        }
        if (this.originalPrice == '') {
          this.$notify({
            title: '提示',
            duration: 1800,
            message: '请输入商品原价',
            type: 'warning'
          });
          return
        }
        if (this.originalPrice < 1) {
          this.$notify({
            title: '提示',
            duration: 1800,
            message: '商品原价不能小于1元',
            type: 'warning'
          });
          return
        }
        if (this.price == '') {
          this.$notify({
            title: '提示',
            duration: 1800,
            message: '请输入商品价格',
            type: 'warning'
          });
          return
        }
        if (this.price < 1) {
          this.$notify({
            title: '提示',
            duration: 1800,
            message: '商品价格不能小于1元',
            type: 'warning'
          });
          return
        }
        // if (this.memberPrice == '') {
        //   this.$notify({
        //     title: '提示',
        //     duration: 1800,
        //     message: '请输入会员价格',
        //     type: 'warning'
        //   });
        //   return
        // }
        if (this.status == '') {
          this.$notify({
            title: '提示',
            duration: 1800,
            message: '请选择商品状态',
            type: 'warning'
          });
          return
        }
        if (this.sales == '') {
          this.$notify({
            title: '提示',
            duration: 1800,
            message: '请输入商品销量',
            type: 'warning'
          });
          return
        }
        if (this.commissionPrice === '') {
          this.$notify({
            title: '提示',
            duration: 1800,
            message: '请输入商品佣金',
            type: 'warning'
          });
          return
        }
        if (this.buyReason == '') {
          this.$notify({
            title: '提示',
            duration: 1800,
            message: '请输入必买理由',
            type: 'warning'
          });
          return
        }
        if (this.isExpress == '') {
          this.$notify({
            title: '提示',
            duration: 1800,
            message: '请选择商品是否发货',
            type: 'warning'
          });
          return
        }
        if (this.coverImg == '') {
          this.$notify({
            title: '提示',
            duration: 1800,
            message: '请选择商品封面图',
            type: 'warning'
          });
          return
        }
        if (this.descrition == '') {
          this.$notify({
            title: '提示',
            duration: 1800,
            message: '请输入商品详情',
            type: 'warning'
          });
          return
        }
        if (this.sku.length == 0) {
          this.$notify({
            title: '提示',
            duration: 1800,
            message: '请选择商品规格',
            type: 'warning'
          });
          return
        }
        for(var i  in this.valueData){
          if(this.valueData[i].skuImg==''){
            this.$notify({
              title: '提示',
              duration: 1800,
              message: '请上传商品属性图片',
              type: 'warning'
            });
            return
          }
        }
				if(this.positage==1){
					if (this.postagePrice === '') {
					  this.$notify({
					    title: '提示',
					    duration: 1800,
					    message: '请输入邮费',
					    type: 'warning'
					  });
					  return
					}
					if (this.postagePrice <=0 ) {
					  this.$notify({
					    title: '提示',
					    duration: 1800,
					    message: '邮费必须大于0',
					    type: 'warning'
					  });
					  return
					}
				}
        
        this.$http({
          url: this.$http.adornUrl('goods/save'),
          method: 'post',
          data: this.$http.adornData({
            'img': photost,
            'title': this.title,
            'typeId': this.typeId,
            'merchants': this.merchants,
            'originalPrice': this.originalPrice,
            'price': this.price,
            'memberPrice': this.price,
            'sales': this.sales,
            'status': this.status,
            'coverImg': this.coverImg,
            'descrition': this.descrition,
            'commissionPrice': this.commissionPrice,
            'isSelect': this.isSelect,
            'homeGoods': this.homeGoods,
            'buyReason': this.buyReason,
            'isRecommend': this.isRecommend,
            'isExpress': this.isExpress,
            'postagePrice': this.postagePrice,
            'sku': this.sku,
            'attr': this.attr,
            'brandId': this.brandId
          })
        }).then(({
          data
        }) => {
          this.$message({
            message: '操作成功',
            type: 'success',
            duration: 1500,
            onClose: () => {
              this.title = ''
              this.type = ''
              this.merchants = ''
              this.price = ''
              this.memberPrice = ''
              this.originalPrice = ''
              this.sales = ''
              this.descrition = ''
              this.postagePrice = ''
              this.status = ''
              this.buyReason = ''
              this.brandId = ''
              this.$router.push({
                path: '/shopAdmin'
              })
            }
          })
        })
      },
      
      // 商品分类
      dataSelect() {
        this.tableDataLoading = true
        this.$http({
          url: this.$http.adornUrl('goodsType/result'),
          method: 'get',
          params: this.$http.adornParams({})
        }).then(({
          data
        }) => {
          this.tableDataLoading = false
          let returnData = data.data;
          this.typeDatas = returnData
        })
      },
      // 商品规格
      specifSelect() {
        this.$http({
          url: this.$http.adornUrl('goods/info'),
          method: 'get',
          params: this.$http.adornParams({})
        }).then(({
          data
        }) => {
          let returnData = data.data;
          this.specifdata = returnData;
        })
      },
      // 删除商品属性
      deleter(index) {
        let length = this.sku.length
        if (length == 1) {
          this.$message({
            title: '提示',
            type: 'error',
            duration: 1800,
            message: '属性至少要有一个',
            type: 'warning'
          });
          return
        } else {
          this.sku.splice(index, 1);
        }
      },
      // 查询商品规格
      selectTrigger(val) {
        this.$http({
          url: this.$http.adornUrl('selfGoodsRule/find'),
          method: 'get',
          params: this.$http.adornParams({
            'id': val
          })
        }).then(({
          data
        }) => {
          let returnData = data.data;
          this.ruleValue = returnData.ruleValue
          this.attrName = returnData.ruleName
          this.ruleshow = true
          this.ruleId = returnData.id
          this.create()
        })
      },
      deleterule(index) {
        this.ruleValue.splice(index, 1);
      },
      btnToclick() {
        this.isshow = false
        this.releobject.value = ''
        this.releobject.detail = ''
      },
      speciTotwo() {
        this.isshow = true
        this.releobject.value = ''
        this.releobject.detail = ''
      },
      speciTo() {
        if (this.releobject.value == '') {
          this.$message({
            title: '提示',
            type: 'error',
            duration: 1800,
            message: '请输入规格',
            type: 'warning'
          });
          return
        }
        if (this.releobject.detail == '') {
          this.$message({
            title: '提示',
            duration: 1800,
            type: 'error',
            message: '请输入规格值',
            type: 'warning'
          });
          return
        }
        this.ruleValue.push({
          value: this.releobject.value,
          detail: this.releobject.detail
        });
        this.isshow = true
        this.releobject.value = ''
        this.releobject.detail = ''
      },
      handleClose(tag, j, item) {
        console.log('删除·········',tag, j, item)
        var detailarr = item.detail.split(',')
        // detailarr.splice(detailarr.indexOf('tag'), j);
        detailarr.splice(j, 1);
        if (detailarr.length < 1) {
          this.$message({
            title: '提示',
            type: 'error',
            duration: 1800,
            message: '规格值至少要有一个',
            type: 'warning'
          });
          return
        } else {
          item.detail = String(detailarr)
        }
      },
      handleInputConfirm(index, item) {
        let inputValue = this.inputValues[index];
        if (inputValue) {
          var detailarr = item.detail.split(',')
          detailarr.push(inputValue)
          for (var i = 0; i < detailarr.length; i++) {
            for (var j = 0; j < detailarr.length; j++) {
              if (detailarr[i] == detailarr[j] && i != j) {
                detailarr.splice(j, 1);
              }
            }
          }
          item.detail = String(detailarr)
          this.inputValues[index] = '';
        }
        this.inputVisible = false;
      },
      // 获取品牌
      brandSelect() {
        let page = this.page - 1
        this.tableDataLoading = true
        this.$http({
          url: this.$http.adornUrl('selfGoodsBrand/result'),
          method: 'get',
          params: this.$http.adornParams({})
        }).then(({
          data
        }) => {
          this.tableDataLoading = false
          let returnData = data.data;
          this.brandIds = returnData
        })
      },
      // 立即生成
      create() {
        this.attr = []
        this.attr.push({
          attrName: this.attrName,
          attrValue: this.ruleValue,
          ruleId: this.ruleId
        })
        if (this.originalPrice == '') {
          this.originalPrice = '0'
        }
        if (this.price == '') {
          this.price = '0'
        }
        if (this.memberPrice == '') {
          this.memberPrice = '0'
        }
        this.$http({
          url: this.$http.adornUrl(
            `goods/isFormatAttr?coverImg=${this.coverImg}&originalPrice=${this.originalPrice}&price=${this.price}&memberPrice=${this.price}`
            ),
          method: 'post',
          data: this.attr[0]
        }).then(({
          data
        }) => {
          let returnData = data.data;
          this.headerData = returnData.header
          this.valueData = returnData.value
          // for(var i in this.valueData){
          //   this.valueData[i].skuImg = ''
          // }
          this.propshow = true
          this.propshow1 = false
          this.sku = returnData.value
          this.detailJson = returnData.value[0].detailJson.split(',')
        })
      }
    },
    mounted() {
      this.dataSelect()
      this.specifSelect()
      // this.brandSelect()
    },
    
  }
</script>

<style scoped>
.nf-shoppublish-page {
  overflow-x: hidden;
}

.nf-shoppublish-toolbar {
  display: flex;
  align-items: center;
  justify-content: space-between;
  flex-wrap: wrap;
  gap: 12px;
}

.nf-shoppublish-back {
  display: inline-flex;
  align-items: center;
  gap: 4px;
  font-size: 14px;
  color: #01c3c5;
  text-decoration: none;
}

.nf-shoppublish-back:hover {
  color: #019192;
}

.nf-shoppublish-back__icon {
  width: 1.2em;
  height: 1.2em;
}

.nf-shoppublish-toolbar__tip {
  font-size: 13px;
  color: #909399;
}

.nf-shoppublish-form .el-row {
  margin-bottom: 12px;
}

.nf-shoppublish-form .el-row:last-child {
  margin-bottom: 0;
}

.nf-shoppublish-field {
  display: flex;
  flex-direction: column;
  gap: 6px;
  margin-bottom: 4px;
}

.nf-shoppublish-field--radio {
  flex-direction: row;
  align-items: center;
  flex-wrap: wrap;
  gap: 8px;
  min-height: 32px;
}

.nf-shoppublish-field--radio .nf-shoppublish-field__label {
  margin-right: 4px;
}

.nf-shoppublish-field__label {
  font-size: 13px;
  color: #606266;
  white-space: nowrap;
}

.nf-shoppublish-field__input {
  width: 100%;
}

.nf-shoppublish-media__row {
  display: flex;
  align-items: flex-start;
  gap: 12px;
  margin-bottom: 16px;
}

.nf-shoppublish-media__row:last-child {
  margin-bottom: 0;
}

.nf-shoppublish-media__row--carousel {
  flex-wrap: wrap;
}

.nf-shoppublish-media__label {
  flex-shrink: 0;
  width: 90px;
  font-size: 13px;
  color: #606266;
  line-height: 32px;
  text-align: right;
}

.nf-shoppublish-upload {
  width: 148px;
  height: 148px;
  background-color: #fbfdff;
  border: 1px dashed #c0ccda;
  border-radius: 6px;
  text-align: center;
  line-height: 148px;
  overflow: hidden;
}

.nf-shoppublish-cover-img {
  width: 140px;
  height: 140px;
  object-fit: cover;
}

.nf-shoppublish-upload-icon {
  font-size: 28px;
  color: #8c939d;
}

.nf-shoppublish-carousel {
  display: flex;
  flex-wrap: wrap;
  align-items: flex-start;
  gap: 8px;
}

.nf-shoppublish-spec__row {
  display: flex;
  align-items: center;
  flex-wrap: wrap;
  gap: 12px;
}

.nf-shoppublish-spec__label {
  font-size: 13px;
  color: #606266;
}

.nf-shoppublish-spec__select {
  min-width: 200px;
}

.nf-shoppublish-rule-list {
  margin-top: 16px;
  padding-left: 12px;
  border-left: 2px solid #e1f8f8;
}

.nf-shoppublish-spec-actions {
  margin-top: 16px;
}

.nf-shoppublish-spec-inline {
  display: flex;
  flex-wrap: wrap;
  align-items: center;
  gap: 12px;
  margin-top: 16px;
}

.nf-shoppublish-spec-inline__label {
  font-size: 13px;
  color: #606266;
  white-space: nowrap;
}

.nf-shoppublish-spec-inline__input {
  width: 160px;
}

.nf-shoppublish-spec-inline__actions {
  display: flex;
  gap: 8px;
}

.nf-shoppublish-attr .nf-filter-card__head {
  margin-bottom: 12px;
}

.nf-shoppublish-attr-header {
  width: 100%;
  margin-bottom: 8px;
}

.nf-shoppublish-attr-header tr {
  display: flex;
  text-align: left;
}

.nf-shoppublish-attr-header th {
  width: 120px;
  font-size: 13px;
  font-weight: 500;
  color: #606266;
  padding: 4px 0;
}

.nf-shoppublish-attr-header--single th {
  width: 150px;
}

.nf-shoppublish-sku-upload {
  width: 60px;
  height: 60px;
  background-color: #fbfdff;
  border: 1px dashed #c0ccda;
  border-radius: 6px;
  text-align: center;
  line-height: 60px;
}

.nf-shoppublish-shipping__row {
  display: flex;
  align-items: center;
  flex-wrap: wrap;
  gap: 12px;
}

.nf-shoppublish-shipping__label {
  font-size: 13px;
  color: #606266;
}

.nf-shoppublish-shipping__input {
  width: 200px;
}

.nf-shoppublish-detail__editor {
  width: 100%;
}

.nf-shoppublish-quill {
  padding-bottom: 50px;
  height: 300px;
  width: 100%;
  display: inline-table;
  margin-bottom: 16px;
}

.nf-shoppublish-footer {
  display: flex;
  justify-content: center;
  gap: 16px;
  padding-top: 12px;
  padding-bottom: 12px;
}

.tinymce-container {
  position: relative;
  line-height: normal;
}

.tinymce-container>>>.mce-fullscreen {
  z-index: 10000;
}

.tinymce-textarea {
  visibility: hidden;
  z-index: -1;
}

.hide .el-upload--picture-card {
  display: none;
}

.ruleitem {
  padding-left: 10px;
  margin-top: 15px;
}

.ruleitem .ruleicon {
  position: relative;
  top: 3px;
  left: 2px;
  width: 1.2em;
  height: 1.2em;
  cursor: pointer;
}

.el-tag+.el-tag {
  margin-left: 10px;
}

.el-tag--medium {
  margin-right: 10px;
}

.button-new-tag {
  height: 32px;
  line-height: 31px;
  padding-top: 0;
  padding-bottom: 0;
  border-radius: 4px;
  border-top-left-radius: 0;
  border-bottom-left-radius: 0;
  background-color: #f5f7fa;
  position: relative;
  left: -5px;
  border: 1px solid #dcdfe6;
}

.input-new-tag {
  width: 90px;
  margin-left: 10px;
  vertical-align: bottom;
}

.el-input--small .el-input__inner {
  border-top-right-radius: 0;
  border-bottom-right-radius: 0;
}

.el-table--enable-row-transition .el-table__body td {
  text-align: center;
}

.imgWrap .avatar-uploader .el-upload {
  width: 60px;
}

.el-table .cell {
  text-align: center !important;
}

.property_table {
  width: 100%;
  overflow-x: auto;
}
</style>
