<template>
  <div class="nf-page nf-discuss-page">
    <!-- hero：badge + 标题 + 说明 + 底细条 -->
    <div class="nf-page-hero">
      <span class="nf-page-hero__badge">自营商城 / 商品评价</span>
      <h2 class="nf-page-hero__title">商品评价列表</h2>
      <p class="nf-page-hero__desc">查看与管理指定商品的用户评价，支持按评价状态筛选、回复与删除</p>
    </div>

    <!-- 筛选白卡 -->
    <div class="nf-filter-card nf-discuss-filter">
      <div class="nf-filter-card__head">
        <i class="el-icon-search"></i>筛选查询
      </div>
      <div class="nf-discuss-filter__body">
        <div class="nf-discuss-filter__fields">
          <div class="nf-discuss-filter__item">
            <span class="nf-discuss-filter__label">评价状态：</span>
            <el-select v-model="scoreType" placeholder="请选择评价状态" class="nf-discuss-filter__select"
              @change="select(scoreType)">
              <el-option v-for="item in scoreTypes" :key="item.value" :label="item.label" :value="item.value">
              </el-option>
            </el-select>
          </div>
        </div>
        <div class="nf-discuss-filter__actions">
          <el-button type="primary" size="small" icon="el-icon-search" @click="select">查询</el-button>
          <el-button type="primary" size="small" icon="el-icon-back" @click="prev">返回上一页</el-button>
          <el-button type="primary" size="small" icon="el-icon-refresh" @click="refresh">刷新</el-button>
        </div>
      </div>
    </div>

    <!-- tabs 零 margin -->
    <el-tabs v-model="activeName" class="nf-discuss-tabs">
      <el-tab-pane label="评价列表" name="first">
        <!-- 表格白卡 -->
        <div class="nf-table-card">
          <el-table v-loading="tableDataLoading" :data="tableData.content" stripe>
            <el-table-column prop="commentId" label="编号" width="80">
            </el-table-column>
            <el-table-column prop="userName" label="昵称">
              <template slot-scope="scope">
                <el-button size="mini" class="nf-link-btn" type="primary" @click="updates(scope.row)">
                  {{scope.row.userName ? scope.row.userName : '未绑定'}}
                </el-button>
              </template>
            </el-table-column>
            <el-table-column prop="userHeader" label="头像">
              <template slot-scope="scope">
                <img :src="scope.row.userHeader" alt="" width="60" height="60">
              </template>
            </el-table-column>
            <el-table-column prop="content" label="评论内容" width="180">
            </el-table-column>
            <el-table-column prop="score" label="评分">
              <template slot-scope="scope">
                <span>{{scope.row.score?scope.row.score:'暂无评分'}}</span>
              </template>
            </el-table-column>
            <el-table-column prop="score" label="评价状态">
              <template slot-scope="scope">
                <span v-if="scope.row.scoreType==1">好评</span>
                <span v-if="scope.row.scoreType==2">中评</span>
                <span v-if="scope.row.scoreType==3">差评</span>
              </template>
            </el-table-column>
            <el-table-column prop="sku" label="商品规格" width="180">
              <template slot-scope="scope">
                <span v-if="scope.row.sku==''">无</span>
                <span v-else>{{scope.row.sku}}</span>
              </template>
            </el-table-column>
            <el-table-column prop="reply" label="回复内容" width="180">
              <template slot-scope="scope">
                <span>{{scope.row.reply?scope.row.reply:'未回复'}}</span>
              </template>
            </el-table-column>
            <el-table-column prop="createTime" label="创建时间" width="180">
            </el-table-column>
            <el-table-column fixed="right" label="操作" width="150">
              <template slot-scope="scope">
                <el-button size="mini" type="danger" :disabled="!isAuth('discuss:delete')"
                  @click="deletes(scope.row)">删除
                </el-button>
                <el-button size="mini" type="primary" :disabled="!isAuth('discuss:huifu')"
                  @click="replyClick(scope.row)">
                  回复
                </el-button>
              </template>
            </el-table-column>
          </el-table>
          <div class="nf-table-card__pager">
            <el-pagination @size-change="handleSizeChange" @current-change="handleCurrentChange"
              :page-sizes="[10, 20, 30, 50, 100]" :page-size="size" :current-page="page"
              layout="total,sizes, prev, pager, next" :total="tableData.totalElements">
            </el-pagination>
          </div>
        </div>
      </el-tab-pane>
    </el-tabs>

    <!-- 回复 -->
    <el-dialog title="回复" :visible.sync="dialogFormVisible" center>
      <el-form :model="form">
        <el-form-item label="回复内容：" :label-width="formLabelWidth">
          <el-input v-model="form.reply" type="textarea" :rows="4" style="width:65%;" placeholder="请输入回复内容">
          </el-input>
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button @click="dialogFormVisible = false">取 消</el-button>
        <el-button type="primary" @click="replyNoticeTo()">确 定</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
  export default {
    data() {
      return {
        size: 10,
        page: 1,
        goodsId: '',
        activeName: 'first',
        form: {
          commentId: '',
          reply: ''
        },
        scoreType: 0,
        scoreTypes: [{
            value: 0,
            label: '全部'
          },
          {
            value: 1,
            label: '好评'
          },
          {
            value: 2,
            label: '中评'
          },
          {
            value: 3,
            label: '差评'
          }
        ],
        formLabelWidth: '200px',
        tableDataLoading: false,
        dialogFormVisible: false,
        tableData: [],
      }
    },
    methods: {
      // 返回上一级
      prev() {
        this.$router.back()
      },
      handleSizeChange(val) {
        this.size = val;
        this.dataSelect()
      },
      handleCurrentChange(val) {
        this.page = val;
        this.dataSelect()
      },
      // 刷新
      refresh() {
        this.dataSelect()
      },
      //搜索
      select() {
        this.dataSelect()
      },
      // 回复
      replyClick(row) {
        this.dialogFormVisible = true
        this.form.commentId = row.commentId
        this.form.reply = row.reply
      },
      replyNoticeTo() {
        this.$http({
          url: this.$http.adornUrl('selfGoodsComment/reply'),
          method: 'get',
          params: this.$http.adornParams({
            'commentId': this.form.commentId,
            'reply': this.form.reply,
          })
        }).then(({
          data
        }) => {
          this.$message({
            message: '回复成功',
            type: 'success',
            duration: 1500,
            onClose: () => {
              this.dataSelect()
            }
          })
          this.dialogFormVisible = false
        })
      },
      // 删除评论
      deletes(row) {
        this.$confirm(`确定删除此条信息?`, '提示', {
          confirmButtonText: '确定',
          cancelButtonText: '取消',
          type: 'warning'
        }).then(() => {
          this.$http({
            url: this.$http.adornUrl(`selfGoodsComment/delete?id=${row.commentId}`),
            method: 'get',
            params: this.$http.adornParams({})
          }).then(({
            data
          }) => {
            if (data.status == 0) {
              this.$message({
                message: '删除成功',
                type: 'success',
                duration: 1500,
                onClose: () => {
                  this.dataSelect()
                }
              })
            }
          })
        }).catch(() => {})
      },
      // 获取地址数据
      dataSelect() {
        let goodsId = this.$route.query.goodsId
        let page = this.page - 1
        this.tableDataLoading = true
        this.$http({
          url: this.$http.adornUrl('selfGoodsComment/list'),
          method: 'get',
          params: this.$http.adornParams({
            'page': page,
            'size': this.size,
            'goodsId': goodsId,
            'scoreType': this.scoreType
          })
        }).then(({
          data
        }) => {
          this.tableDataLoading = false
          let returnData = data.data;
          this.tableData = returnData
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
    },
    activated() {
      this.dataSelect()
    }
  };
</script>

<style scoped>
.nf-discuss-page {
  overflow-x: hidden;
}

.nf-discuss-filter__body {
  display: flex;
  align-items: flex-end;
  justify-content: space-between;
  flex-wrap: wrap;
  gap: 12px;
}

.nf-discuss-filter__fields {
  display: flex;
  flex-wrap: wrap;
  align-items: center;
  gap: 12px 16px;
}

.nf-discuss-filter__item {
  display: flex;
  align-items: center;
}

.nf-discuss-filter__label {
  font-size: 13px;
  color: #606266;
  white-space: nowrap;
  margin-right: 8px;
}

.nf-discuss-filter__select {
  width: 150px;
}

.nf-discuss-filter__actions {
  display: flex;
  align-items: center;
  gap: 8px;
  flex-shrink: 0;
  flex-wrap: wrap;
}

.nf-discuss-tabs >>> .el-tabs__header {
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
</style>
