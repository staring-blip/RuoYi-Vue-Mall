<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="80px">
      <el-form-item label="订单编号" prop="orderNo">
        <el-input v-model="queryParams.orderNo" placeholder="订单编号" clearable @keyup.enter.native="handleQuery" />
      </el-form-item>
      <el-form-item label="会员ID" prop="memberId">
        <el-input v-model="queryParams.memberId" placeholder="会员ID" clearable @keyup.enter.native="handleQuery" />
      </el-form-item>
      <el-form-item label="售后类型" prop="type">
        <el-select v-model="queryParams.type" placeholder="售后类型" clearable>
          <el-option v-for="dict in dict.type.mall_after_sale_type" :key="dict.value" :label="dict.label" :value="dict.value" />
        </el-select>
      </el-form-item>
      <el-form-item label="状态" prop="status">
        <el-select v-model="queryParams.status" placeholder="审核状态" clearable>
          <el-option v-for="dict in dict.type.mall_after_sale_status" :key="dict.value" :label="dict.label" :value="dict.value" />
        </el-select>
      </el-form-item>
      <el-form-item>
        <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5">
        <el-button type="primary" plain icon="el-icon-plus" size="mini" @click="handleAdd" v-hasPermi="['mall:afterSale:add']">新增</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="success" plain icon="el-icon-edit" size="mini" :disabled="single" @click="handleUpdate" v-hasPermi="['mall:afterSale:edit']">修改</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="danger" plain icon="el-icon-delete" size="mini" :disabled="multiple" @click="handleDelete" v-hasPermi="['mall:afterSale:remove']">删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="warning" plain icon="el-icon-download" size="mini" @click="handleExport" v-hasPermi="['mall:afterSale:export']">导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="afterSaleList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="售后ID" align="center" prop="afterSaleId" width="80" />
      <el-table-column label="订单编号" align="center" prop="orderNo" width="160" />
      <el-table-column label="商品名称" align="center" prop="productName" min-width="140" :show-overflow-tooltip="true" />
      <el-table-column label="会员ID" align="center" prop="memberId" width="90" />
      <el-table-column label="类型" align="center" prop="type" width="100">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.mall_after_sale_type" :value="scope.row.type"/>
        </template>
      </el-table-column>
      <el-table-column label="原因" align="center" prop="reason" min-width="140" :show-overflow-tooltip="true" />
      <el-table-column label="退款金额" align="center" prop="amount" width="100" />
      <el-table-column label="状态" align="center" prop="status" width="100">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.mall_after_sale_status" :value="scope.row.status"/>
        </template>
      </el-table-column>
      <el-table-column label="创建时间" align="center" prop="createTime" width="160">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.createTime) }}</span>
        </template>
      </el-table-column>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width" width="200">
        <template slot-scope="scope">
          <el-button v-if="scope.row.status === '0'" size="mini" type="text" icon="el-icon-check" @click="handleAudit(scope.row, '1')" v-hasPermi="['mall:afterSale:edit']">通过</el-button>
          <el-button v-if="scope.row.status === '0'" size="mini" type="text" icon="el-icon-close" @click="handleAudit(scope.row, '2')" v-hasPermi="['mall:afterSale:edit']">拒绝</el-button>
          <el-button size="mini" type="text" icon="el-icon-edit" @click="handleUpdate(scope.row)" v-hasPermi="['mall:afterSale:edit']">修改</el-button>
          <el-button size="mini" type="text" icon="el-icon-delete" @click="handleDelete(scope.row)" v-hasPermi="['mall:afterSale:remove']">删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <pagination v-show="total>0" :total="total" :page.sync="queryParams.pageNum" :limit.sync="queryParams.pageSize" @pagination="getList" />

    <el-dialog :title="title" :visible.sync="open" width="650px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-form-item label="所属订单" prop="orderId">
          <el-select v-model="form.orderId" placeholder="选择订单" filterable style="width:100%" @change="handleOrderChange">
            <el-option v-for="item in orderOptions" :key="item.orderId" :label="item.orderNo + ' / 会员' + item.memberId" :value="item.orderId" />
          </el-select>
        </el-form-item>
        <el-form-item label="订单明细" prop="orderItemId">
          <el-select v-model="form.orderItemId" placeholder="选择明细" filterable style="width:100%" @change="handleOrderItemChange">
            <el-option v-for="item in formItemOptions" :key="item.itemId" :label="item.productName + ' / ' + item.skuName" :value="item.itemId" />
          </el-select>
        </el-form-item>
        <el-form-item label="会员ID" prop="memberId">
          <el-input-number v-model="form.memberId" :min="0" controls-position="right" style="width:100%" />
        </el-form-item>
        <el-form-item label="售后类型" prop="type">
          <el-radio-group v-model="form.type">
            <el-radio v-for="dict in dict.type.mall_after_sale_type" :key="dict.value" :label="dict.value">{{ dict.label }}</el-radio>
          </el-radio-group>
        </el-form-item>
        <el-form-item label="退款金额" prop="amount">
          <el-input-number v-model="form.amount" :precision="2" :min="0" controls-position="right" style="width:100%" />
        </el-form-item>
        <el-form-item label="申请原因" prop="reason">
          <el-input v-model="form.reason" type="textarea" :rows="3" placeholder="请输入申请原因" />
        </el-form-item>
        <el-form-item label="凭证图片" prop="pics">
          <image-upload v-model="form.pics" :limit="5"/>
        </el-form-item>
        <el-form-item label="审核状态" prop="status">
          <el-radio-group v-model="form.status">
            <el-radio v-for="dict in dict.type.mall_after_sale_status" :key="dict.value" :label="dict.value">{{ dict.label }}</el-radio>
          </el-radio-group>
        </el-form-item>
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
import { listAfterSale, getAfterSale, delAfterSale, addAfterSale, updateAfterSale } from "@/api/mall/afterSale"
import { listOrder } from "@/api/mall/order"
import { listOrderItem } from "@/api/mall/orderItem"

export default {
  name: "MallAfterSale",
  dicts: ['mall_after_sale_type', 'mall_after_sale_status'],
  data() {
    return {
      loading: true,
      ids: [],
      single: true,
      multiple: true,
      showSearch: true,
      total: 0,
      afterSaleList: [],
      orderOptions: [],
      allOrderItems: [],
      formItemOptions: [],
      title: "",
      open: false,
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        orderNo: undefined,
        memberId: undefined,
        type: undefined,
        status: undefined
      },
      form: {},
      rules: {
        orderId: [{ required: true, message: "请选择所属订单", trigger: "change" }],
        type: [{ required: true, message: "请选择售后类型", trigger: "change" }],
        reason: [{ required: true, message: "申请原因不能为空", trigger: "blur" }]
      }
    }
  },
  created() {
    this.loadOrderOptions()
    this.loadOrderItems()
    this.getList()
  },
  methods: {
    loadOrderOptions() {
      listOrder({ pageNum: 1, pageSize: 500 }).then(response => {
        this.orderOptions = response.rows
      })
    },
    loadOrderItems() {
      listOrderItem({ pageNum: 1, pageSize: 500 }).then(response => {
        this.allOrderItems = response.rows
      })
    },
    handleOrderChange(orderId) {
      this.form.orderItemId = undefined
      const order = this.orderOptions.find(item => item.orderId === orderId)
      if (order) {
        this.form.memberId = order.memberId
      }
      this.formItemOptions = orderId
        ? this.allOrderItems.filter(item => item.orderId === orderId)
        : []
    },
    handleOrderItemChange(itemId) {
      const item = this.allOrderItems.find(row => row.itemId === itemId)
      if (item && !this.form.amount) {
        this.form.amount = item.totalAmount
      }
    },
    getList() {
      this.loading = true
      listAfterSale(this.queryParams).then(response => {
        this.afterSaleList = response.rows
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
        afterSaleId: undefined,
        orderId: undefined,
        orderItemId: undefined,
        memberId: 0,
        type: "1",
        reason: undefined,
        amount: 0,
        status: "0",
        pics: undefined,
        remark: undefined
      }
      this.formItemOptions = []
      this.resetForm("form")
    },
    handleQuery() {
      this.queryParams.pageNum = 1
      this.getList()
    },
    resetQuery() {
      this.resetForm("queryForm")
      this.handleQuery()
    },
    handleSelectionChange(selection) {
      this.ids = selection.map(item => item.afterSaleId)
      this.single = selection.length != 1
      this.multiple = !selection.length
    },
    handleAdd() {
      this.reset()
      this.open = true
      this.title = "添加售后"
    },
    handleUpdate(row) {
      this.reset()
      const afterSaleId = row.afterSaleId || this.ids[0]
      getAfterSale(afterSaleId).then(response => {
        this.form = response.data
        this.handleOrderChange(this.form.orderId)
        this.open = true
        this.title = "修改售后"
      })
    },
    handleAudit(row, status) {
      const label = status === '1' ? '通过' : '拒绝'
      this.$modal.confirm('确认' + label + '该售后申请？').then(() => {
        return updateAfterSale({ afterSaleId: row.afterSaleId, status: status })
      }).then(() => {
        this.getList()
        this.$modal.msgSuccess("操作成功")
      }).catch(() => {})
    },
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.afterSaleId != undefined) {
            updateAfterSale(this.form).then(() => {
              this.$modal.msgSuccess("修改成功")
              this.open = false
              this.getList()
            })
          } else {
            addAfterSale(this.form).then(() => {
              this.$modal.msgSuccess("新增成功")
              this.open = false
              this.getList()
            })
          }
        }
      })
    },
    handleDelete(row) {
      const afterSaleIds = row.afterSaleId || this.ids
      this.$modal.confirm('是否确认删除售后编号为"' + afterSaleIds + '"的数据项？').then(function() {
        return delAfterSale(afterSaleIds)
      }).then(() => {
        this.getList()
        this.$modal.msgSuccess("删除成功")
      }).catch(() => {})
    },
    handleExport() {
      this.download('mall/afterSale/export', {
        ...this.queryParams
      }, `afterSale_${new Date().getTime()}.xlsx`)
    }
  }
}
</script>
