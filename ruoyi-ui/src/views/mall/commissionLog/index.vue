<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="80px">
      <el-form-item label="分销员" prop="distributorId">
        <el-select v-model="queryParams.distributorId" placeholder="选择分销员" clearable filterable style="width:180px">
          <el-option v-for="item in distributorOptions" :key="item.distributorId" :label="distributorLabel(item)" :value="item.distributorId" />
        </el-select>
      </el-form-item>
      <el-form-item label="昵称" prop="nickname">
        <el-input v-model="queryParams.nickname" placeholder="分销员昵称" clearable @keyup.enter.native="handleQuery" />
      </el-form-item>
      <el-form-item label="订单号" prop="orderNo">
        <el-input v-model="queryParams.orderNo" placeholder="订单编号" clearable @keyup.enter.native="handleQuery" />
      </el-form-item>
      <el-form-item label="结算状态" prop="status">
        <el-select v-model="queryParams.status" placeholder="结算状态" clearable>
          <el-option v-for="item in statusOptions" :key="item.value" :label="item.label" :value="item.value" />
        </el-select>
      </el-form-item>
      <el-form-item label="创建时间">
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
        <el-button type="primary" plain icon="el-icon-plus" size="mini" @click="handleAdd" v-hasPermi="['mall:commissionLog:add']">新增</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="success" plain icon="el-icon-edit" size="mini" :disabled="single" @click="handleUpdate" v-hasPermi="['mall:commissionLog:edit']">修改</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="danger" plain icon="el-icon-delete" size="mini" :disabled="multiple" @click="handleDelete" v-hasPermi="['mall:commissionLog:remove']">删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="warning" plain icon="el-icon-download" size="mini" @click="handleExport" v-hasPermi="['mall:commissionLog:export']">导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="logList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="流水ID" align="center" prop="logId" width="80" />
      <el-table-column label="分销员" align="center" prop="nickname" width="100" />
      <el-table-column label="手机号" align="center" prop="phone" width="120" />
      <el-table-column label="订单编号" align="center" prop="orderNo" min-width="140" :show-overflow-tooltip="true" />
      <el-table-column label="佣金金额" align="center" prop="commissionAmount" width="100" />
      <el-table-column label="结算状态" align="center" prop="status" width="90">
        <template slot-scope="scope">
          <el-tag v-if="scope.row.status === '0'" type="warning">待结算</el-tag>
          <el-tag v-else-if="scope.row.status === '1'" type="success">已结算</el-tag>
        </template>
      </el-table-column>
      <el-table-column label="备注" align="center" prop="remark" min-width="120" :show-overflow-tooltip="true" />
      <el-table-column label="创建时间" align="center" prop="createTime" width="160">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.createTime) }}</span>
        </template>
      </el-table-column>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width" width="150">
        <template slot-scope="scope">
          <el-button size="mini" type="text" icon="el-icon-edit" @click="handleUpdate(scope.row)" v-hasPermi="['mall:commissionLog:edit']">修改</el-button>
          <el-button size="mini" type="text" icon="el-icon-delete" @click="handleDelete(scope.row)" v-hasPermi="['mall:commissionLog:remove']">删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <pagination v-show="total>0" :total="total" :page.sync="queryParams.pageNum" :limit.sync="queryParams.pageSize" @pagination="getList" />

    <el-dialog :title="title" :visible.sync="open" width="620px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-form-item label="分销员" prop="distributorId">
          <el-select v-model="form.distributorId" placeholder="选择分销员" filterable style="width:100%">
            <el-option v-for="item in distributorOptions" :key="item.distributorId" :label="distributorLabel(item)" :value="item.distributorId" />
          </el-select>
        </el-form-item>
        <el-form-item label="订单" prop="orderId">
          <el-select v-model="form.orderId" placeholder="选择订单" filterable style="width:100%">
            <el-option v-for="item in orderOptions" :key="item.orderId" :label="orderLabel(item)" :value="item.orderId" />
          </el-select>
        </el-form-item>
        <el-row>
          <el-col :span="12">
            <el-form-item label="佣金金额" prop="commissionAmount">
              <el-input-number v-model="form.commissionAmount" :precision="2" :min="0.01" controls-position="right" style="width:100%" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="结算状态" prop="status">
              <el-select v-model="form.status" placeholder="结算状态" style="width:100%">
                <el-option v-for="item in statusOptions" :key="item.value" :label="item.label" :value="item.value" />
              </el-select>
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
import { listCommissionLog, getCommissionLog, delCommissionLog, addCommissionLog, updateCommissionLog } from "@/api/mall/commissionLog"
import { listDistributor } from "@/api/mall/distributor"
import { listOrder } from "@/api/mall/order"

export default {
  name: "MallCommissionLog",
  data() {
    return {
      loading: true,
      ids: [],
      single: true,
      multiple: true,
      showSearch: true,
      total: 0,
      logList: [],
      distributorOptions: [],
      orderOptions: [],
      dateRange: [],
      title: "",
      open: false,
      statusOptions: [
        { value: "0", label: "待结算" },
        { value: "1", label: "已结算" }
      ],
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        distributorId: undefined,
        nickname: undefined,
        orderNo: undefined,
        status: undefined
      },
      form: {},
      rules: {
        distributorId: [{ required: true, message: "请选择分销员", trigger: "change" }],
        orderId: [{ required: true, message: "请选择订单", trigger: "change" }],
        commissionAmount: [{ required: true, message: "佣金金额不能为空", trigger: "blur" }],
        status: [{ required: true, message: "请选择结算状态", trigger: "change" }]
      }
    }
  },
  created() {
    this.loadDistributorOptions()
    this.loadOrderOptions()
    this.getList()
  },
  methods: {
    loadDistributorOptions() {
      listDistributor({ pageNum: 1, pageSize: 500 }).then(response => {
        this.distributorOptions = response.rows
      })
    },
    loadOrderOptions() {
      listOrder({ pageNum: 1, pageSize: 500 }).then(response => {
        this.orderOptions = response.rows
      })
    },
    distributorLabel(item) {
      return item.nickname + " (" + item.phone + ")"
    },
    orderLabel(item) {
      return item.orderNo + " / ¥" + item.payAmount
    },
    getList() {
      this.loading = true
      listCommissionLog(this.addDateRange(this.queryParams, this.dateRange)).then(response => {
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
        distributorId: undefined,
        orderId: undefined,
        commissionAmount: 0,
        status: "0",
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
      this.title = "添加佣金流水"
    },
    handleUpdate(row) {
      this.reset()
      const logId = row.logId || this.ids[0]
      getCommissionLog(logId).then(response => {
        this.form = response.data
        this.open = true
        this.title = "修改佣金流水"
      })
    },
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.logId != undefined) {
            updateCommissionLog(this.form).then(() => {
              this.$modal.msgSuccess("修改成功")
              this.open = false
              this.getList()
            })
          } else {
            addCommissionLog(this.form).then(() => {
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
        return delCommissionLog(logIds)
      }).then(() => {
        this.getList()
        this.$modal.msgSuccess("删除成功")
      }).catch(() => {})
    },
    handleExport() {
      this.download('mall/commissionLog/export', {
        ...this.addDateRange(this.queryParams, this.dateRange)
      }, `commissionLog_${new Date().getTime()}.xlsx`)
    }
  }
}
</script>
