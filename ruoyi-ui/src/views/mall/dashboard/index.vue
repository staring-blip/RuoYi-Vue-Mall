<template>
  <div class="dashboard-container" v-loading="loading">
    <el-row :gutter="20" class="panel-group">
      <el-col :xs="12" :sm="12" :lg="6">
        <div class="card-panel">
          <div class="card-panel-icon icon-money">
            <i class="el-icon-money"></i>
          </div>
          <div class="card-panel-description">
            <div class="card-panel-text">销售总额（元）</div>
            <count-to :start-val="0" :end-val="salesAmount" :duration="2000" :decimals="2" class="card-panel-num" />
          </div>
        </div>
      </el-col>
      <el-col :xs="12" :sm="12" :lg="6">
        <div class="card-panel">
          <div class="card-panel-icon icon-order">
            <i class="el-icon-s-order"></i>
          </div>
          <div class="card-panel-description">
            <div class="card-panel-text">已支付订单</div>
            <count-to :start-val="0" :end-val="paidOrderCount" :duration="2000" class="card-panel-num" />
          </div>
        </div>
      </el-col>
      <el-col :xs="12" :sm="12" :lg="6">
        <div class="card-panel">
          <div class="card-panel-icon icon-member">
            <i class="el-icon-user"></i>
          </div>
          <div class="card-panel-description">
            <div class="card-panel-text">会员总数</div>
            <count-to :start-val="0" :end-val="memberCount" :duration="2000" class="card-panel-num" />
          </div>
        </div>
      </el-col>
      <el-col :xs="12" :sm="12" :lg="6">
        <div class="card-panel">
          <div class="card-panel-icon icon-message">
            <i class="el-icon-chat-dot-round"></i>
          </div>
          <div class="card-panel-description">
            <div class="card-panel-text">待回复留言</div>
            <count-to :start-val="0" :end-val="pendingMessageCount" :duration="2000" class="card-panel-num" />
          </div>
        </div>
      </el-col>
    </el-row>

    <el-row :gutter="20" style="margin-top:20px;">
      <el-col :span="24">
        <el-card shadow="never">
          <div slot="header">近7日订单趋势</div>
          <div ref="trendChart" class="chart-box"></div>
        </el-card>
      </el-col>
    </el-row>

    <el-row :gutter="20" style="margin-top:20px;">
      <el-col :xs="24" :sm="24" :lg="12">
        <el-card shadow="never">
          <div slot="header">订单状态分布</div>
          <div ref="statusChart" class="chart-box"></div>
        </el-card>
      </el-col>
      <el-col :xs="24" :sm="24" :lg="12">
        <el-card shadow="never">
          <div slot="header">商品销量 TOP5</div>
          <div ref="productChart" class="chart-box"></div>
        </el-card>
      </el-col>
    </el-row>
  </div>
</template>

<script>
import * as echarts from 'echarts'
import CountTo from 'vue-count-to'
import { getDashboardStats } from '@/api/mall/dashboard'

export default {
  name: 'MallDashboard',
  components: { CountTo },
  data() {
    return {
      loading: true,
      salesAmount: 0,
      paidOrderCount: 0,
      memberCount: 0,
      pendingMessageCount: 0,
      stats: null,
      trendChart: null,
      statusChart: null,
      productChart: null
    }
  },
  mounted() {
    this.loadStats()
    window.addEventListener('resize', this.handleResize)
  },
  beforeDestroy() {
    window.removeEventListener('resize', this.handleResize)
    this.disposeCharts()
  },
  methods: {
    loadStats() {
      this.loading = true
      getDashboardStats().then(res => {
        this.stats = res.data
        this.salesAmount = Number(this.stats.totalSalesAmount || 0)
        this.paidOrderCount = Number(this.stats.paidOrderCount || 0)
        this.memberCount = Number(this.stats.memberCount || 0)
        this.pendingMessageCount = Number(this.stats.pendingMessageCount || 0)
        this.$nextTick(() => {
          this.renderCharts()
        })
      }).finally(() => {
        this.loading = false
      })
    },
    renderCharts() {
      this.renderTrendChart()
      this.renderStatusChart()
      this.renderProductChart()
    },
    renderTrendChart() {
      if (!this.$refs.trendChart) return
      if (!this.trendChart) {
        this.trendChart = echarts.init(this.$refs.trendChart)
      }
      this.trendChart.setOption({
        tooltip: { trigger: 'axis' },
        legend: { data: ['订单量', '销售额'] },
        grid: { left: '3%', right: '4%', bottom: '3%', containLabel: true },
        xAxis: { type: 'category', data: this.stats.trendDates || [] },
        yAxis: [
          { type: 'value', name: '订单量', minInterval: 1 },
          { type: 'value', name: '销售额', axisLabel: { formatter: '{value} 元' } }
        ],
        series: [
          {
            name: '订单量',
            type: 'bar',
            data: (this.stats.trendCounts || []).map(v => Number(v))
          },
          {
            name: '销售额',
            type: 'line',
            yAxisIndex: 1,
            smooth: true,
            data: (this.stats.trendAmounts || []).map(v => Number(v))
          }
        ]
      })
    },
    renderStatusChart() {
      if (!this.$refs.statusChart) return
      if (!this.statusChart) {
        this.statusChart = echarts.init(this.$refs.statusChart)
      }
      const list = this.stats.orderStatusStats || []
      this.statusChart.setOption({
        tooltip: { trigger: 'item', formatter: '{b}: {c} 单 ({d}%)' },
        legend: { orient: 'vertical', left: 'left' },
        series: [{
          type: 'pie',
          radius: '65%',
          center: ['55%', '50%'],
          data: list.map(item => ({ name: item.name, value: Number(item.count || 0) }))
        }]
      })
    },
    renderProductChart() {
      if (!this.$refs.productChart) return
      if (!this.productChart) {
        this.productChart = echarts.init(this.$refs.productChart)
      }
      const list = this.stats.productTopStats || []
      this.productChart.setOption({
        tooltip: { trigger: 'axis', axisPointer: { type: 'shadow' } },
        grid: { left: '3%', right: '4%', bottom: '3%', containLabel: true },
        xAxis: {
          type: 'category',
          data: list.map(item => item.name),
          axisLabel: { interval: 0, rotate: 20 }
        },
        yAxis: { type: 'value', name: '销售额（元）' },
        series: [{
          type: 'bar',
          barMaxWidth: 40,
          data: list.map(item => Number(item.value || 0))
        }]
      })
    },
    handleResize() {
      if (this.trendChart) this.trendChart.resize()
      if (this.statusChart) this.statusChart.resize()
      if (this.productChart) this.productChart.resize()
    },
    disposeCharts() {
      if (this.trendChart) {
        this.trendChart.dispose()
        this.trendChart = null
      }
      if (this.statusChart) {
        this.statusChart.dispose()
        this.statusChart = null
      }
      if (this.productChart) {
        this.productChart.dispose()
        this.productChart = null
      }
    }
  }
}
</script>

<style lang="scss" scoped>
.dashboard-container {
  padding: 20px;
  background: #f0f2f5;
  min-height: calc(100vh - 84px);
}

.panel-group {
  .card-panel {
    height: 108px;
    background: #fff;
    border-radius: 4px;
    display: flex;
    align-items: center;
    padding: 0 20px;
    margin-bottom: 20px;
    box-shadow: 0 1px 4px rgba(0, 21, 41, 0.08);
  }

  .card-panel-icon {
    width: 64px;
    height: 64px;
    border-radius: 8px;
    display: flex;
    align-items: center;
    justify-content: center;
    font-size: 32px;
    color: #fff;
    margin-right: 16px;
  }

  .icon-money { background: #40c9c6; }
  .icon-order { background: #36a3f7; }
  .icon-member { background: #f4516c; }
  .icon-message { background: #34bfa3; }

  .card-panel-text {
    color: rgba(0, 0, 0, 0.45);
    font-size: 14px;
    margin-bottom: 8px;
  }

  .card-panel-num {
    font-size: 24px;
    font-weight: bold;
    color: #303133;
  }
}

.chart-box {
  width: 100%;
  height: 360px;
}
</style>
