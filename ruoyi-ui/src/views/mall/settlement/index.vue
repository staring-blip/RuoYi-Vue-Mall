<template>
  <div class="app-container">
    <el-alert
      v-if="isMerchant"
      :title="'当前商户：' + (merchantName || '未命名')"
      type="info"
      :closable="false"
      show-icon
      style="margin-bottom: 12px;"
    />
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="80px">
      <el-form-item v-if="!isMerchant" label="商户ID" prop="merchantId">
        <el-input v-model="queryParams.merchantId" placeholder="商户ID" clearable @keyup.enter.native="handleQuery" />
      </el-form-item>
      <el-form-item label="结算周期" prop="period">
        <el-input v-model="queryParams.period" placeholder="如 2026-07" clearable @keyup.enter.native="handleQuery" />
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
        <el-button type="primary" plain icon="el-icon-plus" size="mini" @click="handleAdd" v-hasPermi="['mall:settlement:add']">新增</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="success" plain icon="el-icon-edit" size="mini" :disabled="single" @click="handleUpdate" v-hasPermi="['mall:settlement:edit']">修改</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="danger" plain icon="el-icon-delete" size="mini" :disabled="multiple" @click="handleDelete" v-hasPermi="['mall:settlement:remove']">删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="warning" plain icon="el-icon-download" size="mini" @click="handleExport" v-hasPermi="['mall:settlement:export']">导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="settlementList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="结算ID" align="center" prop="settlementId" width="80" />
      <el-table-column label="商户ID" align="center" prop="merchantId" width="90" />
      <el-table-column label="结算周期" align="center" prop="period" width="100" />
      <el-table-column label="订单总额" align="center" prop="orderAmount" width="110" />
      <el-table-column label="平台佣金" align="center" prop="commissionAmount" width="110" />
      <el-table-column label="应结金额" align="center" prop="settleAmount" width="110" />
      <el-table-column label="结算状态" align="center" prop="status" width="90">
        <template slot-scope="scope">
          <el-tag v-if="scope.row.status === '0'" type="warning">待结算</el-tag>
          <el-tag v-else-if="scope.row.status === '1'" type="success">已结算</el-tag>
          <el-tag v-else-if="scope.row.status === '2'" type="danger">已驳回</el-tag>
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
          <el-button size="mini" type="text" icon="el-icon-edit" @click="handleUpdate(scope.row)" v-hasPermi="['mall:settlement:edit']">修改</el-button>
          <el-button size="mini" type="text" icon="el-icon-delete" @click="handleDelete(scope.row)" v-hasPermi="['mall:settlement:remove']">删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <pagination v-show="total>0" :total="total" :page.sync="queryParams.pageNum" :limit.sync="queryParams.pageSize" @pagination="getList" />

    <el-dialog :title="title" :visible.sync="open" width="680px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-row>
          <el-col v-if="!isMerchant" :span="12">
            <el-form-item label="商户ID" prop="merchantId">
              <el-input-number v-model="form.merchantId" :min="1" controls-position="right" style="width:100%" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="结算周期" prop="period">
              <el-input v-model="form.period" placeholder="如 2026-07" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="订单总额" prop="orderAmount">
              <el-input-number v-model="form.orderAmount" :precision="2" :min="0" controls-position="right" style="width:100%" @change="calcSettleAmount" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="平台佣金" prop="commissionAmount">
              <el-input-number v-model="form.commissionAmount" :precision="2" :min="0" controls-position="right" style="width:100%" @change="calcSettleAmount" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="应结金额" prop="settleAmount">
              <el-input-number v-model="form.settleAmount" :precision="2" :min="0" controls-position="right" style="width:100%" />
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
import { listSettlement, getSettlement, delSettlement, addSettlement, updateSettlement } from "@/api/mall/settlement"
import merchantScope from "@/mixins/merchantScope"

export default {
  name: "MallSettlement",
  mixins: [merchantScope],
  data() {
    return {
      loading: true,
      ids: [],
      single: true,
      multiple: true,
      showSearch: true,
      total: 0,
      settlementList: [],
      dateRange: [],
      title: "",
      open: false,
      statusOptions: [
        { value: "0", label: "待结算" },
        { value: "1", label: "已结算" },
        { value: "2", label: "已驳回" }
      ],
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        merchantId: undefined,
        period: undefined,
        status: undefined
      },
      form: {},
      rules: {
        merchantId: [{ required: true, message: "商户ID不能为空", trigger: "blur" }],
        period: [{ required: true, message: "结算周期不能为空", trigger: "blur" }],
        orderAmount: [{ required: true, message: "订单总额不能为空", trigger: "blur" }],
        settleAmount: [{ required: true, message: "应结金额不能为空", trigger: "blur" }]
      }
    }
  },
  created() {
    this.getList()
  },
  methods: {
    calcSettleAmount() {
      const order = Number(this.form.orderAmount || 0)
      const commission = Number(this.form.commissionAmount || 0)
      this.form.settleAmount = Math.max(0, order - commission)
    },
    getList() {
      this.loading = true
      this.clearMerchantQueryParams(this.queryParams)
      listSettlement(this.addDateRange(this.queryParams, this.dateRange)).then(response => {
        this.settlementList = response.rows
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
        settlementId: undefined,
        merchantId: undefined,
        period: undefined,
        orderAmount: 0,
        commissionAmount: 0,
        settleAmount: 0,
        status: "0",
        remark: undefined
      }
      this.resetForm("form")
      this.applyMerchantFormDefaults(this.form)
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
      this.ids = selection.map(item => item.settlementId)
      this.single = selection.length != 1
      this.multiple = !selection.length
    },
    handleAdd() {
      this.reset()
      this.open = true
      this.title = "添加结算单"
    },
    handleUpdate(row) {
      this.reset()
      const settlementId = row.settlementId || this.ids[0]
      getSettlement(settlementId).then(response => {
        this.form = response.data
        this.open = true
        this.title = "修改结算单"
      })
    },
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.settlementId != undefined) {
            updateSettlement(this.form).then(() => {
              this.$modal.msgSuccess("修改成功")
              this.open = false
              this.getList()
            })
          } else {
            addSettlement(this.form).then(() => {
              this.$modal.msgSuccess("新增成功")
              this.open = false
              this.getList()
            })
          }
        }
      })
    },
    handleDelete(row) {
      const settlementIds = row.settlementId || this.ids
      this.$modal.confirm('是否确认删除结算单编号为"' + settlementIds + '"的数据项？').then(function() {
        return delSettlement(settlementIds)
      }).then(() => {
        this.getList()
        this.$modal.msgSuccess("删除成功")
      }).catch(() => {})
    },
    handleExport() {
      this.download('mall/settlement/export', {
        ...this.addDateRange(this.queryParams, this.dateRange)
      }, `settlement_${new Date().getTime()}.xlsx`)
    }
  }
}
</script>
