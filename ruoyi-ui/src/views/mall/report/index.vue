<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" label-width="80px">
      <el-form-item label="统计日期">
        <el-date-picker
          v-model="dateRange"
          style="width: 240px"
          value-format="yyyy-MM-dd"
          type="daterange"
          range-separator="-"
          start-placeholder="开始日期"
          end-placeholder="结束日期"
        />
      </el-form-item>
      <el-form-item>
        <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">查询</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
        <el-button type="warning" plain icon="el-icon-download" size="mini" @click="handleExport" v-hasPermi="['mall:report:view']">导出</el-button>
      </el-form-item>
    </el-form>

    <el-tabs v-model="activeTab" @tab-click="handleTabChange">
      <el-tab-pane label="订单报表" name="order">
        <el-table v-loading="loading" :data="orderList">
          <el-table-column label="统计日期" align="center" prop="statDate" width="120" />
          <el-table-column label="订单总数" align="center" prop="orderCount" width="100" />
          <el-table-column label="已支付数" align="center" prop="paidCount" width="100" />
          <el-table-column label="支付金额（元）" align="center" prop="paidAmount" width="130" />
          <el-table-column label="未支付数" align="center" prop="unpaidCount" width="100" />
        </el-table>
      </el-tab-pane>

      <el-tab-pane label="商品报表" name="product">
        <el-table v-loading="loading" :data="productList">
          <el-table-column label="商品ID" align="center" prop="productId" width="90" />
          <el-table-column label="商品名称" align="center" prop="productName" min-width="160" :show-overflow-tooltip="true" />
          <el-table-column label="销量" align="center" prop="salesQty" width="90" />
          <el-table-column label="销售额（元）" align="center" prop="salesAmount" width="120" />
          <el-table-column label="关联订单数" align="center" prop="orderCount" width="110" />
        </el-table>
      </el-tab-pane>

      <el-tab-pane label="用户报表" name="member">
        <el-table v-loading="loading" :data="memberList">
          <el-table-column label="会员ID" align="center" prop="memberId" width="90" />
          <el-table-column label="昵称" align="center" prop="nickname" width="100" />
          <el-table-column label="手机号" align="center" prop="phone" width="120" />
          <el-table-column label="注册日期" align="center" prop="regDate" width="120" />
          <el-table-column label="下单次数" align="center" prop="orderCount" width="100" />
          <el-table-column label="累计消费（元）" align="center" prop="totalSpent" width="130" />
        </el-table>
      </el-tab-pane>
    </el-tabs>

    <pagination
      v-show="total > 0"
      :total="total"
      :page.sync="queryParams.pageNum"
      :limit.sync="queryParams.pageSize"
      @pagination="getList"
    />
  </div>
</template>

<script>
import { listOrderReport, listProductReport, listMemberReport } from '@/api/mall/report'

function formatDate(date) {
  const y = date.getFullYear()
  const m = String(date.getMonth() + 1).padStart(2, '0')
  const d = String(date.getDate()).padStart(2, '0')
  return `${y}-${m}-${d}`
}

function defaultDateRange() {
  const end = new Date()
  const start = new Date()
  start.setDate(end.getDate() - 29)
  return [formatDate(start), formatDate(end)]
}

export default {
  name: 'MallReport',
  data() {
    return {
      loading: false,
      activeTab: 'order',
      total: 0,
      dateRange: defaultDateRange(),
      orderList: [],
      productList: [],
      memberList: [],
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        beginDate: undefined,
        endDate: undefined
      }
    }
  },
  created() {
    this.syncDateParams()
    this.getList()
  },
  methods: {
    syncDateParams() {
      this.queryParams.beginDate = this.dateRange && this.dateRange[0]
      this.queryParams.endDate = this.dateRange && this.dateRange[1]
    },
    getList() {
      this.syncDateParams()
      this.loading = true
      const requestMap = {
        order: listOrderReport,
        product: listProductReport,
        member: listMemberReport
      }
      const requestFn = requestMap[this.activeTab]
      requestFn(this.queryParams).then(response => {
        if (this.activeTab === 'order') {
          this.orderList = response.rows
        } else if (this.activeTab === 'product') {
          this.productList = response.rows
        } else {
          this.memberList = response.rows
        }
        this.total = response.total
        this.loading = false
      }).catch(() => {
        this.loading = false
      })
    },
    handleQuery() {
      this.queryParams.pageNum = 1
      this.getList()
    },
    resetQuery() {
      this.dateRange = defaultDateRange()
      this.queryParams.pageNum = 1
      this.getList()
    },
    handleTabChange() {
      this.queryParams.pageNum = 1
      this.getList()
    },
    handleExport() {
      this.syncDateParams()
      const exportMap = {
        order: 'mall/report/order/export',
        product: 'mall/report/product/export',
        member: 'mall/report/member/export'
      }
      const prefixMap = {
        order: 'order_report',
        product: 'product_report',
        member: 'member_report'
      }
      this.download(exportMap[this.activeTab], {
        ...this.queryParams
      }, `${prefixMap[this.activeTab]}_${new Date().getTime()}.xlsx`)
    }
  }
}
</script>
