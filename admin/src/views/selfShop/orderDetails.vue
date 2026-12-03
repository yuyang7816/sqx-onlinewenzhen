<template>
  <div class="nf-page nf-orderdetails-page">
    <!-- hero：badge + 标题 + 说明 + 底细条 -->
    <div class="nf-page-hero">
      <span class="nf-page-hero__badge">自营 / 订单</span>
      <h2 class="nf-page-hero__title">订单详情</h2>
      <p class="nf-page-hero__desc">查看自营订单的完整信息，包含订单状态、商品明细、收货地址及物流/虚拟商品信息</p>
    </div>

    <!-- 操作白卡 -->
    <div class="nf-filter-card nf-orderdetails-toolbar-card">
      <div class="nf-filter-card__head">
        <i class="el-icon-back"></i>页面操作
      </div>
      <div class="nf-orderdetails-toolbar">
        <a href="#" class="nf-orderdetails-back" @click.prevent="prev">
          <icon-svg name="jiantou" class="nf-orderdetails-back__icon"></icon-svg>
          返回列表
        </a>
        <span class="nf-orderdetails-toolbar__tip">从自营订单列表进入，查看当前订单的完整详情</span>
      </div>
    </div>

    <!-- 主内容双列 -->
    <div class="nf-orderdetails-layout">
      <div class="nf-orderdetails-main">
        <!-- 订单信息 · 双列明细格 -->
        <div class="nf-filter-card nf-orderdetails-info-card">
          <div class="nf-filter-card__head">
            <i class="el-icon-document"></i>订单信息
          </div>
          <div class="nf-orderdetails-info-table-wrap">
            <table class="nf-orderdetails-info-table">
              <tbody>
                <tr>
                  <th>订单号</th>
                  <td>{{ tableData.orderNum }}</td>
                  <th>订单备注</th>
                  <td class="border-rt">{{ tableData.descrition ? tableData.descrition : '暂无备注' }}</td>
                </tr>
                <tr>
                  <th>订单状态</th>
                  <td>
                    <span v-if="tableData.status == 1">待付款</span>
                    <span v-if="tableData.status == 2">待发货</span>
                    <span v-if="tableData.status == 3">已发货</span>
                    <span v-if="tableData.status == 4">已收货</span>
                    <span v-if="tableData.status == 5">已取消</span>
                    <span v-if="tableData.status == 6">退款中</span>
                    <span v-if="tableData.status == 7">已退款</span>
                    <span v-if="tableData.status === 8">拒绝退款</span>
                    <span v-if="tableData.status === 9">拼团中</span>
                    <span v-if="tableData.status === 10">已评价</span>
                  </td>
                  <th>支付方式</th>
                  <td class="border-rt">
                    <span class="nf-status-brand" v-if="tableData.payWay === 1">app微信</span>
                    <span class="nf-status-brand" v-if="tableData.payWay === 2">微信公众号</span>
                    <span class="nf-status-brand" v-if="tableData.payWay === 3">微信小程序</span>
                    <span class="nf-status-brand" v-if="tableData.payWay === 4">app支付宝</span>
                    <span class="nf-status-brand" v-if="tableData.payWay === 5">H5支付宝</span>
                    <span class="nf-status-brand" v-if="tableData.payWay === 6">零钱</span>
                    <span class="nf-status-brand" v-if="tableData.payWay === 7">积分</span>
                    <span v-if="tableData.payWay === null || tableData.payWay === ''">未支付</span>
                  </td>
                </tr>
                <tr>
                  <th class="border-bt">创建时间</th>
                  <td class="border-bt">{{ tableData.createAt }}</td>
                  <th class="border-bt">付款时间</th>
                  <td class="border-bt border-rt">{{ tableData.payTime }}</td>
                </tr>
              </tbody>
            </table>
          </div>
        </div>

        <!-- 商品信息 · 表格白卡 -->
        <div class="nf-table-card nf-orderdetails-goods-card">
          <div class="nf-orderdetails-section-head">
            <i class="el-icon-goods"></i>商品信息
          </div>
          <div class="nf-orderdetails-goods-table-wrap">
            <table class="nf-orderdetails-goods-table">
              <thead>
                <tr>
                  <th>商品图片</th>
                  <th>商品标题</th>
                  <th>商品价格</th>
                  <th>运费</th>
                  <th>支付金额</th>
                </tr>
              </thead>
              <tbody>
                <tr>
                  <td>
                    <img :src="tableData.img" alt="" class="nf-orderdetails-goods-img" width="40" height="40">
                  </td>
                  <td>
                    <div class="nf-orderdetails-goods-title">{{ tableData.title }}</div>
                    <div class="nf-orderdetails-goods-spec">规格：{{ tableData.detailJson ? tableData.detailJson : '-' }}</div>
                  </td>
                  <td>￥{{ tableData.price }} x {{ tableData.number }}</td>
                  <td>￥{{ tableData.postagePrice }}</td>
                  <td>￥{{ tableData.payMoney }}</td>
                </tr>
              </tbody>
            </table>
          </div>
        </div>
      </div>

      <div class="nf-orderdetails-side">
        <!-- 发货信息 -->
        <div class="nf-filter-card nf-orderdetails-side-card">
          <div class="nf-filter-card__head">
            <i class="el-icon-truck"></i>发货信息
          </div>
          <div class="nf-orderdetails-kv-list">
            <div class="nf-orderdetails-kv-item">
              <span class="nf-orderdetails-kv-label">发货人</span>
              <span class="nf-orderdetails-kv-value">官方</span>
            </div>
            <div class="nf-orderdetails-kv-item">
              <span class="nf-orderdetails-kv-label">订单数量</span>
              <span class="nf-orderdetails-kv-value">{{ tableData.number }}件</span>
            </div>
          </div>
        </div>

        <!-- 收货信息 -->
        <div class="nf-filter-card nf-orderdetails-side-card">
          <div class="nf-filter-card__head">
            <i class="el-icon-location-outline"></i>收货信息
          </div>
          <div class="nf-orderdetails-kv-list">
            <div class="nf-orderdetails-kv-item">
              <span class="nf-orderdetails-kv-label">收货人</span>
              <span class="nf-orderdetails-kv-value">{{ tableData.consignee }}</span>
            </div>
            <div class="nf-orderdetails-kv-item">
              <span class="nf-orderdetails-kv-label">手机号</span>
              <span class="nf-orderdetails-kv-value">{{ tableData.mobile }}</span>
            </div>
            <div class="nf-orderdetails-kv-item nf-orderdetails-kv-item--full">
              <span class="nf-orderdetails-kv-label">收货地址</span>
              <span class="nf-orderdetails-kv-value">{{ tableData.provinces }}{{ tableData.detail }}</span>
            </div>
          </div>
        </div>

        <!-- 物流信息 -->
        <div class="nf-filter-card nf-orderdetails-side-card" v-if="tableData.isExpress == 1">
          <div class="nf-filter-card__head">
            <i class="el-icon-s-order"></i>物流信息
          </div>
          <div class="nf-orderdetails-kv-list" v-if="tableData.status == 3 || tableData.status == 4">
            <div class="nf-orderdetails-kv-item">
              <span class="nf-orderdetails-kv-label">物流公司</span>
              <span class="nf-orderdetails-kv-value">{{ tableData.expressName }}</span>
            </div>
            <div class="nf-orderdetails-kv-item">
              <span class="nf-orderdetails-kv-label">运单号</span>
              <span class="nf-orderdetails-kv-value">{{ tableData.expressNumber }}</span>
            </div>
          </div>
          <div class="nf-orderdetails-empty" v-else>暂无信息</div>
        </div>

        <!-- 虚拟商品信息 -->
        <div class="nf-filter-card nf-orderdetails-side-card" v-else>
          <div class="nf-filter-card__head">
            <i class="el-icon-tickets"></i>虚拟商品信息
          </div>
          <div class="nf-orderdetails-kv-list">
            <div class="nf-orderdetails-kv-item">
              <span class="nf-orderdetails-kv-label">商品标题</span>
              <span class="nf-orderdetails-kv-value">{{ virtualData.title }}</span>
            </div>
            <div class="nf-orderdetails-kv-item">
              <span class="nf-orderdetails-kv-label">兑换码</span>
              <span class="nf-orderdetails-kv-value">{{ virtualData.content }}</span>
            </div>
            <div class="nf-orderdetails-kv-item nf-orderdetails-kv-item--full">
              <span class="nf-orderdetails-kv-label">兑换地址</span>
              <span class="nf-orderdetails-kv-value">{{ virtualData.linkUrl }}</span>
            </div>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script>
  export default {
    data() {
      return {
        id: '',
        expressName: '',
        expressNumber: '',
        orderName: '',
        orderNumber: '',
        virtualId: '',
        dialogFormVisible: false,
        tableData: {},
        discussData: '',
        virtualData: {},
      }
    },

    methods: {
      // 获取评价数据
      discusselect() {
        let id = this.$route.query.id
        let page = this.page - 1
        this.tableDataLoading = true
        this.$http({
          url: this.$http.adornUrl2('/selfGoodsComment/findByOrderId'),
          method: 'get',
          params: this.$http.adornParams({
            'orderId': id
          })
        }).then(({
          data
        }) => {
          if (data && data.status == 0) {
            this.tableDataLoading = false
            let returnData = data.data;
            this.discussData = returnData
          } else {
            this.$message.error(data.msg)
          }

        })
      },
      // 返回上一级
      prev() {
        this.$router.back()
      },
      // 获取订单详情数据
      dataSelect() {
        let id = this.$route.query.id
        this.tableDataLoading = true
        this.$http({
          url: this.$http.adornUrl('selfOrders/find'),
          method: 'get',
          params: this.$http.adornParams({
            'id': id
          })
        }).then(({
          data
        }) => {
          this.tableDataLoading = false
          let returnData = data.data;
          this.tableData = returnData
          this.virtualId = returnData.virtualId
          console.log(this.virtualId)
          this.$http({
            url: this.$http.adornUrl('selfGoodsVirtual/find'),
            method: 'get',
            params: this.$http.adornParams({
              'id': this.virtualId
            })
          }).then(({
            data
          }) => {
            this.tableDataLoading = false
            let returnData = data.data;
            this.virtualData = returnData
          })
        })
      }
    },
    activated() {
      this.dataSelect()
      this.discusselect()
    }
  };
</script>

<style scoped>
.nf-orderdetails-page {
  overflow-x: hidden;
}

.nf-orderdetails-toolbar {
  display: flex;
  align-items: center;
  justify-content: space-between;
  flex-wrap: wrap;
  gap: 12px;
}

.nf-orderdetails-back {
  display: inline-flex;
  align-items: center;
  gap: 4px;
  font-size: 14px;
  color: #01c3c5;
  text-decoration: none;
}

.nf-orderdetails-back:hover {
  color: #019192;
}

.nf-orderdetails-back__icon {
  width: 1.2em;
  height: 1.2em;
}

.nf-orderdetails-toolbar__tip {
  font-size: 13px;
  color: #909399;
}

.nf-orderdetails-layout {
  display: flex;
  align-items: flex-start;
  gap: 12px;
  flex-wrap: wrap;
}

.nf-orderdetails-main {
  flex: 1 1 520px;
  min-width: 0;
}

.nf-orderdetails-side {
  flex: 0 1 320px;
  min-width: 280px;
  max-width: 100%;
}

.nf-orderdetails-info-table-wrap,
.nf-orderdetails-goods-table-wrap {
  overflow-x: auto;
}

.nf-orderdetails-info-table,
.nf-orderdetails-goods-table {
  width: 100%;
  border-collapse: collapse;
}

.nf-orderdetails-info-table tr,
.nf-orderdetails-goods-table tr {
  border-bottom: 1px solid #E8EAED;
}

.nf-orderdetails-info-table th,
.nf-orderdetails-goods-table th {
  background-color: #F7F8FA;
  padding: 12px 16px;
  border-right: 1px solid #E8EAED;
  border-bottom: 1px solid #E8EAED;
  color: #303133;
  font-weight: 500;
  font-size: 13px;
  line-height: 1.5;
  white-space: nowrap;
  text-align: left;
}

.nf-orderdetails-info-table td,
.nf-orderdetails-goods-table td {
  padding: 12px 16px;
  border-right: 1px solid #E8EAED;
  border-bottom: 1px solid #E8EAED;
  color: #606266;
  font-size: 13px;
  line-height: 1.5;
  word-break: break-all;
}

.nf-orderdetails-goods-table thead tr:last-child th {
  border-bottom: 1px solid #E8EAED;
}

.nf-orderdetails-goods-table tbody tr:last-child td {
  border-bottom: none;
}

.border-rt {
  border-right: none !important;
}

.border-bt {
  border-bottom: none !important;
}

.nf-orderdetails-section-head {
  display: flex;
  align-items: center;
  font-size: 14px;
  font-weight: 500;
  color: #303133;
  margin-bottom: 12px;
}

.nf-orderdetails-section-head i {
  margin-right: 8px;
  color: #01c3c5;
}

.nf-orderdetails-goods-img {
  display: block;
  border-radius: 4px;
  object-fit: cover;
}

.nf-orderdetails-goods-title {
  line-height: 1.5;
  margin-bottom: 4px;
  color: #303133;
}

.nf-orderdetails-goods-spec {
  font-size: 12px;
  color: #909399;
}

.nf-orderdetails-kv-list {
  display: flex;
  flex-direction: column;
  gap: 12px;
}

.nf-orderdetails-kv-item {
  display: flex;
  align-items: flex-start;
  gap: 12px;
  font-size: 13px;
  line-height: 1.5;
}

.nf-orderdetails-kv-item--full {
  flex-direction: column;
  gap: 4px;
}

.nf-orderdetails-kv-label {
  flex-shrink: 0;
  min-width: 64px;
  color: #909399;
}

.nf-orderdetails-kv-value {
  color: #606266;
  word-break: break-all;
}

.nf-orderdetails-empty {
  font-size: 13px;
  color: #909399;
  padding: 4px 0;
}

.nf-status-brand {
  color: #01c3c5;
}

.nf-orderdetails-side-card {
  margin-bottom: 12px;
}

.nf-orderdetails-side-card:last-child {
  margin-bottom: 0;
}

@media (max-width: 992px) {
  .nf-orderdetails-side {
    flex: 1 1 100%;
  }
}
</style>
