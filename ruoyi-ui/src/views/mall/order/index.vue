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
      <el-form-item label="订单号" prop="orderNo">
        <el-input v-model="queryParams.orderNo" placeholder="订单号" clearable @keyup.enter.native="handleQuery" />
      </el-form-item>
      <el-form-item label="会员ID" prop="memberId">
        <el-input v-model="queryParams.memberId" placeholder="会员ID" clearable @keyup.enter.native="handleQuery" />
      </el-form-item>
      <el-form-item label="订单状态" prop="orderStatus">
        <el-select v-model="queryParams.orderStatus" placeholder="订单状态" clearable>
          <el-option v-for="dict in dict.type.mall_order_status" :key="dict.value" :label="dict.label" :value="dict.value" />
        </el-select>
      </el-form-item>
      <el-form-item label="支付状态" prop="payStatus">
        <el-select v-model="queryParams.payStatus" placeholder="支付状态" clearable>
          <el-option v-for="dict in dict.type.mall_pay_status" :key="dict.value" :label="dict.label" :value="dict.value" />
        </el-select>
      </el-form-item>
      <el-form-item label="创建时间">
        <el-date-picker v-model="dateRange" style="width: 240px" value-format="yyyy-MM-dd" type="daterange" range-separator="-" start-placeholder="开始" end-placeholder="结束" />
      </el-form-item>
      <el-form-item>
        <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5">
        <el-button type="primary" plain icon="el-icon-plus" size="mini" @click="handleAdd" v-hasPermi="['mall:order:add']">新增</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="success" plain icon="el-icon-edit" size="mini" :disabled="single" @click="handleUpdate" v-hasPermi="['mall:order:edit']">修改</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="danger" plain icon="el-icon-delete" size="mini" :disabled="multiple" @click="handleDelete" v-hasPermi="['mall:order:remove']">删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="warning" plain icon="el-icon-download" size="mini" @click="handleExport" v-hasPermi="['mall:order:export']">导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="orderList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="订单ID" align="center" prop="orderId" width="80" />
      <el-table-column label="订单号" align="center" prop="orderNo" min-width="150" />
      <el-table-column label="会员ID" align="center" prop="memberId" width="90" />
      <el-table-column label="实付金额" align="center" prop="payAmount" width="100" />
      <el-table-column label="支付方式" align="center" prop="payType" width="100">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.mall_pay_type" :value="scope.row.payType"/>
        </template>
      </el-table-column>
      <el-table-column label="支付状态" align="center" prop="payStatus" width="90">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.mall_pay_status" :value="scope.row.payStatus"/>
        </template>
      </el-table-column>
      <el-table-column label="订单状态" align="center" prop="orderStatus" width="100">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.mall_order_status" :value="scope.row.orderStatus"/>
        </template>
      </el-table-column>
      <el-table-column label="收货人" align="center" prop="receiverName" width="90" />
      <el-table-column label="手机号" align="center" prop="receiverPhone" width="120" />
      <el-table-column label="创建时间" align="center" prop="createTime" width="160">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.createTime) }}</span>
        </template>
      </el-table-column>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width" width="220">
        <template slot-scope="scope">
          <el-button size="mini" type="text" icon="el-icon-view" @click="handleDetail(scope.row)" v-hasPermi="['mall:order:query']">详情</el-button>
          <el-button v-if="scope.row.orderStatus === '1'" size="mini" type="text" icon="el-icon-truck" @click="handleShip(scope.row)" v-hasPermi="['mall:order:ship']">发货</el-button>
          <el-button v-if="scope.row.orderStatus === '0' || scope.row.orderStatus === '1'" size="mini" type="text" icon="el-icon-close" @click="handleCancel(scope.row)" v-hasPermi="['mall:order:cancel']">作废</el-button>
          <el-button size="mini" type="text" icon="el-icon-edit" @click="handleUpdate(scope.row)" v-hasPermi="['mall:order:edit']">修改</el-button>
        </template>
      </el-table-column>
    </el-table>

    <pagination v-show="total>0" :total="total" :page.sync="queryParams.pageNum" :limit.sync="queryParams.pageSize" @pagination="getList" />

    <el-dialog :title="title" :visible.sync="open" width="750px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-row>
          <el-col :span="12">
            <el-form-item label="订单号" prop="orderNo">
              <el-input v-model="form.orderNo" placeholder="如 ORD202607010001" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="会员ID" prop="memberId">
              <el-input-number v-model="form.memberId" :min="0" controls-position="right" style="width:100%" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="商品总额" prop="totalAmount">
              <el-input-number v-model="form.totalAmount" :precision="2" :min="0" controls-position="right" style="width:100%" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="运费" prop="freightAmount">
              <el-input-number v-model="form.freightAmount" :precision="2" :min="0" controls-position="right" style="width:100%" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="优惠金额" prop="discountAmount">
              <el-input-number v-model="form.discountAmount" :precision="2" :min="0" controls-position="right" style="width:100%" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="实付金额" prop="payAmount">
              <el-input-number v-model="form.payAmount" :precision="2" :min="0" controls-position="right" style="width:100%" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="支付方式" prop="payType">
              <el-select v-model="form.payType" placeholder="支付方式" style="width:100%">
                <el-option v-for="dict in dict.type.mall_pay_type" :key="dict.value" :label="dict.label" :value="dict.value" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="支付状态" prop="payStatus">
              <el-select v-model="form.payStatus" placeholder="支付状态" style="width:100%">
                <el-option v-for="dict in dict.type.mall_pay_status" :key="dict.value" :label="dict.label" :value="dict.value" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="订单状态" prop="orderStatus">
              <el-select v-model="form.orderStatus" placeholder="订单状态" style="width:100%">
                <el-option v-for="dict in dict.type.mall_order_status" :key="dict.value" :label="dict.label" :value="dict.value" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="收货人" prop="receiverName">
              <el-input v-model="form.receiverName" placeholder="收货人" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="手机号" prop="receiverPhone">
              <el-input v-model="form.receiverPhone" placeholder="手机号" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-form-item label="收货地址" prop="receiverAddress">
          <el-input v-model="form.receiverAddress" placeholder="收货地址" />
        </el-form-item>
        <el-form-item label="买家备注" prop="note">
          <el-input v-model="form.note" type="textarea" placeholder="买家备注" />
        </el-form-item>
        <el-form-item label="备注" prop="remark">
          <el-input v-model="form.remark" type="textarea" placeholder="后台备注" />
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>

    <el-dialog title="订单详情" :visible.sync="detailOpen" width="700px" append-to-body>
      <el-descriptions :column="2" border v-if="detail">
        <el-descriptions-item label="订单号">{{ detail.orderNo }}</el-descriptions-item>
        <el-descriptions-item label="会员ID">{{ detail.memberId }}</el-descriptions-item>
        <el-descriptions-item label="实付金额">{{ detail.payAmount }}</el-descriptions-item>
        <el-descriptions-item label="订单状态">
          <dict-tag :options="dict.type.mall_order_status" :value="detail.orderStatus"/>
        </el-descriptions-item>
        <el-descriptions-item label="收货人">{{ detail.receiverName }}</el-descriptions-item>
        <el-descriptions-item label="手机号">{{ detail.receiverPhone }}</el-descriptions-item>
        <el-descriptions-item label="收货地址" :span="2">{{ detail.receiverAddress }}</el-descriptions-item>
        <el-descriptions-item label="快递公司">{{ detail.expressCompany || '-' }}</el-descriptions-item>
        <el-descriptions-item label="快递单号">{{ detail.expressNo || '-' }}</el-descriptions-item>
        <el-descriptions-item label="支付时间">{{ parseTime(detail.payTime) || '-' }}</el-descriptions-item>
        <el-descriptions-item label="发货时间">{{ parseTime(detail.deliveryTime) || '-' }}</el-descriptions-item>
        <el-descriptions-item label="买家备注" :span="2">{{ detail.note || '-' }}</el-descriptions-item>
      </el-descriptions>
    </el-dialog>

    <el-dialog title="订单发货" :visible.sync="shipOpen" width="500px" append-to-body>
      <el-form ref="shipForm" :model="shipForm" :rules="shipRules" label-width="100px">
        <el-form-item label="订单号">
          <el-input v-model="shipForm.orderNo" disabled />
        </el-form-item>
        <el-form-item label="快递公司" prop="expressCompany">
          <el-input v-model="shipForm.expressCompany" placeholder="如 顺丰速运" />
        </el-form-item>
        <el-form-item label="快递单号" prop="expressNo">
          <el-input v-model="shipForm.expressNo" placeholder="快递单号" />
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitShip">确认发货</el-button>
        <el-button @click="shipOpen = false">取 消</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import { listOrder, getOrder, delOrder, addOrder, updateOrder, shipOrder, cancelOrder } from "@/api/mall/order"
import merchantScope from "@/mixins/merchantScope"

export default {
  name: "MallOrder",
  mixins: [merchantScope],
  dicts: ['mall_order_status', 'mall_pay_type', 'mall_pay_status'],
  data() {
    return {
      loading: true,
      ids: [],
      single: true,
      multiple: true,
      showSearch: true,
      total: 0,
      orderList: [],
      dateRange: [],
      title: "",
      open: false,
      detailOpen: false,
      detail: null,
      shipOpen: false,
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        orderNo: undefined,
        memberId: undefined,
        orderStatus: undefined,
        payStatus: undefined
      },
      form: {},
      shipForm: {},
      rules: {
        orderNo: [{ required: true, message: "订单号不能为空", trigger: "blur" }],
        payAmount: [{ required: true, message: "实付金额不能为空", trigger: "blur" }]
      },
      shipRules: {
        expressCompany: [{ required: true, message: "快递公司不能为空", trigger: "blur" }],
        expressNo: [{ required: true, message: "快递单号不能为空", trigger: "blur" }]
      }
    }
  },
  created() {
    this.getList()
  },
  methods: {
    getList() {
      this.loading = true
      listOrder(this.addDateRange(this.queryParams, this.dateRange)).then(response => {
        this.orderList = response.rows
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
        orderId: undefined,
        orderNo: undefined,
        memberId: 0,
        merchantId: undefined,
        shopId: 0,
        totalAmount: 0,
        freightAmount: 0,
        discountAmount: 0,
        payAmount: 0,
        payType: "1",
        payStatus: "0",
        orderStatus: "0",
        receiverName: undefined,
        receiverPhone: undefined,
        receiverAddress: undefined,
        note: undefined,
        remark: undefined
      }
      this.resetForm("form")
      this.applyMerchantFormDefaults(this.form)
      if (!this.isMerchant) {
        this.form.merchantId = 0
      }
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
      this.ids = selection.map(item => item.orderId)
      this.single = selection.length != 1
      this.multiple = !selection.length
    },
    handleAdd() {
      this.reset()
      this.open = true
      this.title = "添加订单"
    },
    handleUpdate(row) {
      this.reset()
      const orderId = row.orderId || this.ids[0]
      getOrder(orderId).then(response => {
        this.form = response.data
        this.open = true
        this.title = "修改订单"
      })
    },
    handleDetail(row) {
      getOrder(row.orderId).then(response => {
        this.detail = response.data
        this.detailOpen = true
      })
    },
    handleShip(row) {
      this.shipForm = {
        orderId: row.orderId,
        orderNo: row.orderNo,
        expressCompany: '',
        expressNo: ''
      }
      this.shipOpen = true
      this.$nextTick(() => this.resetForm("shipForm"))
    },
    submitShip() {
      this.$refs["shipForm"].validate(valid => {
        if (valid) {
          shipOrder(this.shipForm).then(() => {
            this.$modal.msgSuccess("发货成功")
            this.shipOpen = false
            this.getList()
          })
        }
      })
    },
    handleCancel(row) {
      this.$modal.confirm('是否确认作废订单"' + row.orderNo + '"？').then(function() {
        return cancelOrder(row.orderId)
      }).then(() => {
        this.getList()
        this.$modal.msgSuccess("订单已作废")
      }).catch(() => {})
    },
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.orderId != undefined) {
            updateOrder(this.form).then(() => {
              this.$modal.msgSuccess("修改成功")
              this.open = false
              this.getList()
            })
          } else {
            addOrder(this.form).then(() => {
              this.$modal.msgSuccess("新增成功")
              this.open = false
              this.getList()
            })
          }
        }
      })
    },
    handleDelete(row) {
      const orderIds = row.orderId || this.ids
      this.$modal.confirm('是否确认删除订单编号为"' + orderIds + '"的数据项？').then(function() {
        return delOrder(orderIds)
      }).then(() => {
        this.getList()
        this.$modal.msgSuccess("删除成功")
      }).catch(() => {})
    },
    handleExport() {
      this.download('mall/order/export', {
        ...this.addDateRange(this.queryParams, this.dateRange)
      }, `order_${new Date().getTime()}.xlsx`)
    }
  }
}
</script>
