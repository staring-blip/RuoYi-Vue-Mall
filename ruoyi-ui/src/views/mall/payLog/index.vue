<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="80px">
      <el-form-item label="订单" prop="orderId">
        <el-select v-model="queryParams.orderId" placeholder="选择订单" clearable filterable style="width:200px">
          <el-option v-for="item in orderOptions" :key="item.orderId" :label="orderLabel(item)" :value="item.orderId" />
        </el-select>
      </el-form-item>
      <el-form-item label="订单号" prop="orderNo">
        <el-input v-model="queryParams.orderNo" placeholder="订单编号" clearable @keyup.enter.native="handleQuery" />
      </el-form-item>
      <el-form-item label="流水号" prop="payNo">
        <el-input v-model="queryParams.payNo" placeholder="支付流水号" clearable @keyup.enter.native="handleQuery" />
      </el-form-item>
      <el-form-item label="支付方式" prop="payType">
        <el-select v-model="queryParams.payType" placeholder="支付方式" clearable>
          <el-option v-for="item in payTypeOptions" :key="item.value" :label="item.label" :value="item.value" />
        </el-select>
      </el-form-item>
      <el-form-item label="支付状态" prop="payStatus">
        <el-select v-model="queryParams.payStatus" placeholder="支付状态" clearable>
          <el-option v-for="item in payStatusOptions" :key="item.value" :label="item.label" :value="item.value" />
        </el-select>
      </el-form-item>
      <el-form-item label="支付时间">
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
        <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5">
        <el-button type="primary" plain icon="el-icon-plus" size="mini" @click="handleAdd" v-hasPermi="['mall:payLog:add']">新增</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="success" plain icon="el-icon-edit" size="mini" :disabled="single" @click="handleUpdate" v-hasPermi="['mall:payLog:edit']">修改</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="danger" plain icon="el-icon-delete" size="mini" :disabled="multiple" @click="handleDelete" v-hasPermi="['mall:payLog:remove']">删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="warning" plain icon="el-icon-download" size="mini" @click="handleExport" v-hasPermi="['mall:payLog:export']">导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="logList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="流水ID" align="center" prop="logId" width="80" />
      <el-table-column label="订单编号" align="center" prop="orderNo" min-width="140" :show-overflow-tooltip="true" />
      <el-table-column label="支付流水号" align="center" prop="payNo" min-width="150" :show-overflow-tooltip="true" />
      <el-table-column label="支付方式" align="center" prop="payType" width="90">
        <template slot-scope="scope">
          <span>{{ payTypeText(scope.row.payType) }}</span>
        </template>
      </el-table-column>
      <el-table-column label="支付金额" align="center" prop="amount" width="100" />
      <el-table-column label="支付状态" align="center" prop="payStatus" width="90">
        <template slot-scope="scope">
          <el-tag v-if="scope.row.payStatus === '0'" type="info">待支付</el-tag>
          <el-tag v-else-if="scope.row.payStatus === '1'" type="success">成功</el-tag>
          <el-tag v-else-if="scope.row.payStatus === '2'" type="danger">失败</el-tag>
          <el-tag v-else-if="scope.row.payStatus === '3'" type="warning">已退款</el-tag>
        </template>
      </el-table-column>
      <el-table-column label="退款金额" align="center" prop="refundAmount" width="90" />
      <el-table-column label="支付时间" align="center" prop="payTime" width="160">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.payTime) }}</span>
        </template>
      </el-table-column>
      <el-table-column label="备注" align="center" prop="remark" min-width="120" :show-overflow-tooltip="true" />
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width" width="150">
        <template slot-scope="scope">
          <el-button size="mini" type="text" icon="el-icon-edit" @click="handleUpdate(scope.row)" v-hasPermi="['mall:payLog:edit']">修改</el-button>
          <el-button size="mini" type="text" icon="el-icon-delete" @click="handleDelete(scope.row)" v-hasPermi="['mall:payLog:remove']">删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <pagination v-show="total>0" :total="total" :page.sync="queryParams.pageNum" :limit.sync="queryParams.pageSize" @pagination="getList" />

    <el-dialog :title="title" :visible.sync="open" width="680px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-form-item label="订单" prop="orderId">
          <el-select v-model="form.orderId" placeholder="选择订单" filterable style="width:100%">
            <el-option v-for="item in orderOptions" :key="item.orderId" :label="orderLabel(item)" :value="item.orderId" />
          </el-select>
        </el-form-item>
        <el-form-item label="支付流水号" prop="payNo">
          <el-input v-model="form.payNo" placeholder="请输入支付流水号" />
        </el-form-item>
        <el-row>
          <el-col :span="12">
            <el-form-item label="支付方式" prop="payType">
              <el-select v-model="form.payType" placeholder="支付方式" style="width:100%">
                <el-option v-for="item in payTypeOptions" :key="item.value" :label="item.label" :value="item.value" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="支付状态" prop="payStatus">
              <el-select v-model="form.payStatus" placeholder="支付状态" style="width:100%">
                <el-option v-for="item in payStatusOptions" :key="item.value" :label="item.label" :value="item.value" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="支付金额" prop="amount">
              <el-input-number v-model="form.amount" :precision="2" :min="0.01" controls-position="right" style="width:100%" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="退款金额" prop="refundAmount">
              <el-input-number v-model="form.refundAmount" :precision="2" :min="0" controls-position="right" style="width:100%" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="支付时间" prop="payTime">
              <el-date-picker v-model="form.payTime" type="datetime" value-format="yyyy-MM-dd HH:mm:ss" placeholder="选择支付时间" style="width:100%" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-form-item label="备注" prop="remark">
          <el-input v-model="form.remark" type="textarea" placeholder="请输入备注" />
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import { listPayLog, getPayLog, delPayLog, addPayLog, updatePayLog } from "@/api/mall/payLog"
import { listOrder } from "@/api/mall/order"

export default {
  name: "MallPayLog",
  data() {
    return {
      loading: true,
      ids: [],
      single: true,
      multiple: true,
      showSearch: true,
      total: 0,
      logList: [],
      orderOptions: [],
      dateRange: [],
      title: "",
      open: false,
      payTypeOptions: [
        { value: "1", label: "微信" },
        { value: "2", label: "支付宝" },
        { value: "3", label: "余额" },
        { value: "4", label: "银行卡" }
      ],
      payStatusOptions: [
        { value: "0", label: "待支付" },
        { value: "1", label: "成功" },
        { value: "2", label: "失败" },
        { value: "3", label: "已退款" }
      ],
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        orderId: undefined,
        orderNo: undefined,
        payNo: undefined,
        payType: undefined,
        payStatus: undefined
      },
      form: {},
      rules: {
        orderId: [{ required: true, message: "请选择订单", trigger: "change" }],
        payNo: [{ required: true, message: "支付流水号不能为空", trigger: "blur" }],
        payType: [{ required: true, message: "请选择支付方式", trigger: "change" }],
        amount: [{ required: true, message: "支付金额不能为空", trigger: "blur" }]
      }
    }
  },
  created() {
    this.loadOrderOptions()
    this.getList()
  },
  methods: {
    loadOrderOptions() {
      listOrder({ pageNum: 1, pageSize: 500 }).then(response => {
        this.orderOptions = response.rows
      })
    },
    orderLabel(item) {
      return item.orderNo + " (¥" + item.payAmount + ")"
    },
    payTypeText(value) {
      const item = this.payTypeOptions.find(opt => opt.value === value)
      return item ? item.label : value
    },
    getList() {
      this.loading = true
      listPayLog(this.addDateRange(this.queryParams, this.dateRange)).then(response => {
        this.logList = response.rows
        this.total = response.total
        this.loading = false
      })
    },
    cancel() {
      this.open = false
      this.reset()
    },
    reset() {
      this.form = {
        logId: undefined,
        orderId: undefined,
        payNo: undefined,
        payType: "1",
        amount: 0,
        payStatus: "0",
        refundAmount: 0,
        payTime: undefined,
        remark: undefined
      }
      this.resetForm("form")
    },
    handleQuery() {
      this.queryParams.pageNum = 1
      this.getList()
    },
    resetQuery() {
      this.dateRange = []
      this.resetForm("queryForm")
      this.handleQuery()
    },
    handleSelectionChange(selection) {
      this.ids = selection.map(item => item.logId)
      this.single = selection.length != 1
      this.multiple = !selection.length
    },
    handleAdd() {
      this.reset()
      this.open = true
      this.title = "添加支付流水"
    },
    handleUpdate(row) {
      this.reset()
      const logId = row.logId || this.ids[0]
      getPayLog(logId).then(response => {
        this.form = response.data
        this.open = true
        this.title = "修改支付流水"
      })
    },
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.logId != undefined) {
            updatePayLog(this.form).then(() => {
              this.$modal.msgSuccess("修改成功")
              this.open = false
              this.getList()
            })
          } else {
            addPayLog(this.form).then(() => {
              this.$modal.msgSuccess("新增成功")
              this.open = false
              this.getList()
            })
          }
        }
      })
    },
    handleDelete(row) {
      const logIds = row.logId || this.ids
      this.$modal.confirm('是否确认删除流水编号为"' + logIds + '"的数据项？').then(function() {
        return delPayLog(logIds)
      }).then(() => {
        this.getList()
        this.$modal.msgSuccess("删除成功")
      }).catch(() => {})
    },
    handleExport() {
      this.download('mall/payLog/export', {
        ...this.addDateRange(this.queryParams, this.dateRange)
      }, `payLog_${new Date().getTime()}.xlsx`)
    }
  }
}
</script>
