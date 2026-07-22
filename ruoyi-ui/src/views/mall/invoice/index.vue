<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="80px">
      <el-form-item label="订单号" prop="orderNo">
        <el-input v-model="queryParams.orderNo" placeholder="订单编号" clearable @keyup.enter.native="handleQuery" />
      </el-form-item>
      <el-form-item label="会员" prop="memberId">
        <el-select v-model="queryParams.memberId" placeholder="选择会员" clearable filterable style="width:180px">
          <el-option v-for="item in memberOptions" :key="item.memberId" :label="memberLabel(item)" :value="item.memberId" />
        </el-select>
      </el-form-item>
      <el-form-item label="昵称" prop="nickname">
        <el-input v-model="queryParams.nickname" placeholder="会员昵称" clearable @keyup.enter.native="handleQuery" />
      </el-form-item>
      <el-form-item label="发票类型" prop="invoiceType">
        <el-select v-model="queryParams.invoiceType" placeholder="发票类型" clearable>
          <el-option v-for="item in invoiceTypeOptions" :key="item.value" :label="item.label" :value="item.value" />
        </el-select>
      </el-form-item>
      <el-form-item label="开票状态" prop="status">
        <el-select v-model="queryParams.status" placeholder="开票状态" clearable>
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
        <el-button type="primary" plain icon="el-icon-plus" size="mini" @click="handleAdd" v-hasPermi="['mall:invoice:add']">新增</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="success" plain icon="el-icon-edit" size="mini" :disabled="single" @click="handleUpdate" v-hasPermi="['mall:invoice:edit']">修改</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="danger" plain icon="el-icon-delete" size="mini" :disabled="multiple" @click="handleDelete" v-hasPermi="['mall:invoice:remove']">删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="warning" plain icon="el-icon-download" size="mini" @click="handleExport" v-hasPermi="['mall:invoice:export']">导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="invoiceList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="发票ID" align="center" prop="invoiceId" width="80" />
      <el-table-column label="订单编号" align="center" prop="orderNo" min-width="140" :show-overflow-tooltip="true" />
      <el-table-column label="会员昵称" align="center" prop="nickname" width="100" />
      <el-table-column label="手机号" align="center" prop="phone" width="120" />
      <el-table-column label="发票类型" align="center" prop="invoiceType" width="90">
        <template slot-scope="scope">
          <el-tag v-if="scope.row.invoiceType === '1'" type="info">个人</el-tag>
          <el-tag v-else-if="scope.row.invoiceType === '2'" type="primary">企业</el-tag>
        </template>
      </el-table-column>
      <el-table-column label="发票抬头" align="center" prop="title" min-width="140" :show-overflow-tooltip="true" />
      <el-table-column label="税号" align="center" prop="taxNo" width="150" :show-overflow-tooltip="true" />
      <el-table-column label="开票金额" align="center" prop="amount" width="100" />
      <el-table-column label="开票状态" align="center" prop="status" width="90">
        <template slot-scope="scope">
          <el-tag v-if="scope.row.status === '0'" type="warning">待开票</el-tag>
          <el-tag v-else-if="scope.row.status === '1'" type="success">已开票</el-tag>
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
          <el-button size="mini" type="text" icon="el-icon-edit" @click="handleUpdate(scope.row)" v-hasPermi="['mall:invoice:edit']">修改</el-button>
          <el-button size="mini" type="text" icon="el-icon-delete" @click="handleDelete(scope.row)" v-hasPermi="['mall:invoice:remove']">删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <pagination v-show="total>0" :total="total" :page.sync="queryParams.pageNum" :limit.sync="queryParams.pageSize" @pagination="getList" />

    <el-dialog :title="title" :visible.sync="open" width="680px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-form-item label="订单" prop="orderId">
          <el-select v-model="form.orderId" placeholder="选择订单" filterable style="width:100%" @change="handleOrderChange">
            <el-option v-for="item in orderOptions" :key="item.orderId" :label="orderLabel(item)" :value="item.orderId" />
          </el-select>
        </el-form-item>
        <el-form-item label="会员" prop="memberId">
          <el-select v-model="form.memberId" placeholder="选择会员" filterable style="width:100%">
            <el-option v-for="item in memberOptions" :key="item.memberId" :label="memberLabel(item)" :value="item.memberId" />
          </el-select>
        </el-form-item>
        <el-row>
          <el-col :span="12">
            <el-form-item label="发票类型" prop="invoiceType">
              <el-select v-model="form.invoiceType" placeholder="发票类型" style="width:100%">
                <el-option v-for="item in invoiceTypeOptions" :key="item.value" :label="item.label" :value="item.value" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="开票状态" prop="status">
              <el-select v-model="form.status" placeholder="开票状态" style="width:100%">
                <el-option v-for="item in statusOptions" :key="item.value" :label="item.label" :value="item.value" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="发票抬头" prop="title">
              <el-input v-model="form.title" placeholder="请输入发票抬头" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="税号" prop="taxNo" v-if="form.invoiceType === '2'">
              <el-input v-model="form.taxNo" placeholder="企业发票请填写税号" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="开票金额" prop="amount">
              <el-input-number v-model="form.amount" :precision="2" :min="0.01" controls-position="right" style="width:100%" />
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
import { listInvoice, getInvoice, delInvoice, addInvoice, updateInvoice } from "@/api/mall/invoice"
import { listOrder } from "@/api/mall/order"
import { listMember } from "@/api/mall/member"

export default {
  name: "MallInvoice",
  data() {
    return {
      loading: true,
      ids: [],
      single: true,
      multiple: true,
      showSearch: true,
      total: 0,
      invoiceList: [],
      orderOptions: [],
      memberOptions: [],
      dateRange: [],
      title: "",
      open: false,
      invoiceTypeOptions: [
        { value: "1", label: "个人" },
        { value: "2", label: "企业" }
      ],
      statusOptions: [
        { value: "0", label: "待开票" },
        { value: "1", label: "已开票" },
        { value: "2", label: "已驳回" }
      ],
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        orderNo: undefined,
        memberId: undefined,
        nickname: undefined,
        invoiceType: undefined,
        status: undefined
      },
      form: {},
      rules: {
        orderId: [{ required: true, message: "请选择订单", trigger: "change" }],
        memberId: [{ required: true, message: "请选择会员", trigger: "change" }],
        invoiceType: [{ required: true, message: "请选择发票类型", trigger: "change" }],
        title: [{ required: true, message: "发票抬头不能为空", trigger: "blur" }],
        amount: [{ required: true, message: "开票金额不能为空", trigger: "blur" }]
      }
    }
  },
  created() {
    this.loadOrderOptions()
    this.loadMemberOptions()
    this.getList()
  },
  methods: {
    loadOrderOptions() {
      listOrder({ pageNum: 1, pageSize: 500 }).then(response => {
        this.orderOptions = response.rows
      })
    },
    loadMemberOptions() {
      listMember({ pageNum: 1, pageSize: 500 }).then(response => {
        this.memberOptions = response.rows
      })
    },
    orderLabel(item) {
      return item.orderNo + " (¥" + item.payAmount + ")"
    },
    memberLabel(item) {
      return item.nickname + " (" + item.phone + ")"
    },
    handleOrderChange(orderId) {
      const order = this.orderOptions.find(item => item.orderId === orderId)
      if (order) {
        this.form.memberId = order.memberId
        if (!this.form.amount) {
          this.form.amount = order.payAmount
        }
      }
    },
    getList() {
      this.loading = true
      listInvoice(this.addDateRange(this.queryParams, this.dateRange)).then(response => {
        this.invoiceList = response.rows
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
        invoiceId: undefined,
        orderId: undefined,
        memberId: undefined,
        invoiceType: "1",
        title: undefined,
        taxNo: "",
        amount: 0,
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
      this.ids = selection.map(item => item.invoiceId)
      this.single = selection.length != 1
      this.multiple = !selection.length
    },
    handleAdd() {
      this.reset()
      this.open = true
      this.title = "添加发票"
    },
    handleUpdate(row) {
      this.reset()
      const invoiceId = row.invoiceId || this.ids[0]
      getInvoice(invoiceId).then(response => {
        this.form = response.data
        this.open = true
        this.title = "修改发票"
      })
    },
    submitForm() {
      if (this.form.invoiceType === "2" && !this.form.taxNo) {
        this.$modal.msgError("企业发票请填写税号")
        return
      }
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.invoiceId != undefined) {
            updateInvoice(this.form).then(() => {
              this.$modal.msgSuccess("修改成功")
              this.open = false
              this.getList()
            })
          } else {
            addInvoice(this.form).then(() => {
              this.$modal.msgSuccess("新增成功")
              this.open = false
              this.getList()
            })
          }
        }
      })
    },
    handleDelete(row) {
      const invoiceIds = row.invoiceId || this.ids
      this.$modal.confirm('是否确认删除发票编号为"' + invoiceIds + '"的数据项？').then(function() {
        return delInvoice(invoiceIds)
      }).then(() => {
        this.getList()
        this.$modal.msgSuccess("删除成功")
      }).catch(() => {})
    },
    handleExport() {
      this.download('mall/invoice/export', {
        ...this.addDateRange(this.queryParams, this.dateRange)
      }, `invoice_${new Date().getTime()}.xlsx`)
    }
  }
}
</script>
