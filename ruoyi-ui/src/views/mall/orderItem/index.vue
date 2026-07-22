<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="80px">
      <el-form-item label="订单编号" prop="orderNo">
        <el-input v-model="queryParams.orderNo" placeholder="订单编号" clearable @keyup.enter.native="handleQuery" />
      </el-form-item>
      <el-form-item label="所属订单" prop="orderId">
        <el-select v-model="queryParams.orderId" placeholder="选择订单" clearable filterable style="width:200px">
          <el-option v-for="item in orderOptions" :key="item.orderId" :label="item.orderNo" :value="item.orderId" />
        </el-select>
      </el-form-item>
      <el-form-item label="商品名称" prop="productName">
        <el-input v-model="queryParams.productName" placeholder="商品名称" clearable @keyup.enter.native="handleQuery" />
      </el-form-item>
      <el-form-item>
        <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5">
        <el-button type="primary" plain icon="el-icon-plus" size="mini" @click="handleAdd" v-hasPermi="['mall:orderItem:add']">新增</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="success" plain icon="el-icon-edit" size="mini" :disabled="single" @click="handleUpdate" v-hasPermi="['mall:orderItem:edit']">修改</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="danger" plain icon="el-icon-delete" size="mini" :disabled="multiple" @click="handleDelete" v-hasPermi="['mall:orderItem:remove']">删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="warning" plain icon="el-icon-download" size="mini" @click="handleExport" v-hasPermi="['mall:orderItem:export']">导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="itemList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="明细ID" align="center" prop="itemId" width="80" />
      <el-table-column label="订单编号" align="center" prop="orderNo" width="160" />
      <el-table-column label="商品名称" align="center" prop="productName" min-width="140" :show-overflow-tooltip="true" />
      <el-table-column label="SKU名称" align="center" prop="skuName" width="120" />
      <el-table-column label="单价" align="center" prop="price" width="90" />
      <el-table-column label="数量" align="center" prop="quantity" width="70" />
      <el-table-column label="小计" align="center" prop="totalAmount" width="100" />
      <el-table-column label="创建时间" align="center" prop="createTime" width="160">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.createTime) }}</span>
        </template>
      </el-table-column>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width" width="150">
        <template slot-scope="scope">
          <el-button size="mini" type="text" icon="el-icon-edit" @click="handleUpdate(scope.row)" v-hasPermi="['mall:orderItem:edit']">修改</el-button>
          <el-button size="mini" type="text" icon="el-icon-delete" @click="handleDelete(scope.row)" v-hasPermi="['mall:orderItem:remove']">删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <pagination v-show="total>0" :total="total" :page.sync="queryParams.pageNum" :limit.sync="queryParams.pageSize" @pagination="getList" />

    <el-dialog :title="title" :visible.sync="open" width="650px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-form-item label="所属订单" prop="orderId">
          <el-select v-model="form.orderId" placeholder="选择订单" filterable style="width:100%">
            <el-option v-for="item in orderOptions" :key="item.orderId" :label="item.orderNo" :value="item.orderId" />
          </el-select>
        </el-form-item>
        <el-form-item label="关联商品" prop="productId">
          <el-select v-model="form.productId" placeholder="选择商品" filterable style="width:100%" @change="handleFormProductChange">
            <el-option v-for="item in productOptions" :key="item.productId" :label="item.productName" :value="item.productId" />
          </el-select>
        </el-form-item>
        <el-form-item label="SKU" prop="skuId">
          <el-select v-model="form.skuId" placeholder="选择SKU" filterable style="width:100%" @change="handleSkuChange">
            <el-option v-for="item in formSkuOptions" :key="item.skuId" :label="item.skuName" :value="item.skuId" />
          </el-select>
        </el-form-item>
        <el-row>
          <el-col :span="12">
            <el-form-item label="单价" prop="price">
              <el-input-number v-model="form.price" :precision="2" :min="0" controls-position="right" style="width:100%" @change="calcTotal" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="数量" prop="quantity">
              <el-input-number v-model="form.quantity" :min="1" controls-position="right" style="width:100%" @change="calcTotal" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="小计">
              <el-input-number v-model="form.totalAmount" :precision="2" :min="0" controls-position="right" style="width:100%" disabled />
            </el-form-item>
          </el-col>
        </el-row>
        <el-form-item label="商品图片" prop="pic">
          <image-upload v-model="form.pic" :limit="1"/>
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
import { listOrderItem, getOrderItem, delOrderItem, addOrderItem, updateOrderItem } from "@/api/mall/orderItem"
import { listOrder } from "@/api/mall/order"
import { listProduct } from "@/api/mall/product"
import { listProductSku } from "@/api/mall/productSku"

export default {
  name: "MallOrderItem",
  data() {
    return {
      loading: true,
      ids: [],
      single: true,
      multiple: true,
      showSearch: true,
      total: 0,
      itemList: [],
      orderOptions: [],
      productOptions: [],
      allSkuOptions: [],
      formSkuOptions: [],
      title: "",
      open: false,
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        orderId: undefined,
        orderNo: undefined,
        productName: undefined
      },
      form: {},
      rules: {
        orderId: [{ required: true, message: "请选择所属订单", trigger: "change" }],
        productId: [{ required: true, message: "请选择关联商品", trigger: "change" }],
        skuId: [{ required: true, message: "请选择SKU", trigger: "change" }],
        price: [{ required: true, message: "单价不能为空", trigger: "blur" }],
        quantity: [{ required: true, message: "数量不能为空", trigger: "blur" }]
      }
    }
  },
  created() {
    this.loadOrderOptions()
    this.loadProductOptions()
    this.loadSkuOptions()
    this.getList()
  },
  methods: {
    loadOrderOptions() {
      listOrder({ pageNum: 1, pageSize: 500 }).then(response => {
        this.orderOptions = response.rows
      })
    },
    loadProductOptions() {
      listProduct({ pageNum: 1, pageSize: 500 }).then(response => {
        this.productOptions = response.rows
      })
    },
    loadSkuOptions() {
      listProductSku({ pageNum: 1, pageSize: 500 }).then(response => {
        this.allSkuOptions = response.rows
      })
    },
    handleFormProductChange(productId) {
      this.form.skuId = undefined
      this.formSkuOptions = productId
        ? this.allSkuOptions.filter(item => item.productId === productId)
        : this.allSkuOptions
    },
    handleSkuChange(skuId) {
      const sku = this.allSkuOptions.find(item => item.skuId === skuId)
      if (sku) {
        this.form.productName = sku.productName
        this.form.skuName = sku.skuName
        this.form.price = sku.price
        this.form.pic = sku.pic
        this.calcTotal()
      }
    },
    calcTotal() {
      const price = this.form.price || 0
      const quantity = this.form.quantity || 0
      this.form.totalAmount = Number((price * quantity).toFixed(2))
    },
    getList() {
      this.loading = true
      listOrderItem(this.queryParams).then(response => {
        this.itemList = response.rows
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
        itemId: undefined,
        orderId: undefined,
        productId: undefined,
        skuId: undefined,
        productName: undefined,
        skuName: undefined,
        pic: undefined,
        price: 0,
        quantity: 1,
        totalAmount: 0,
        remark: undefined
      }
      this.formSkuOptions = this.allSkuOptions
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
      this.ids = selection.map(item => item.itemId)
      this.single = selection.length != 1
      this.multiple = !selection.length
    },
    handleAdd() {
      this.reset()
      this.open = true
      this.title = "添加订单明细"
    },
    handleUpdate(row) {
      this.reset()
      const itemId = row.itemId || this.ids[0]
      getOrderItem(itemId).then(response => {
        this.form = response.data
        this.handleFormProductChange(this.form.productId)
        this.open = true
        this.title = "修改订单明细"
      })
    },
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          this.calcTotal()
          if (this.form.itemId != undefined) {
            updateOrderItem(this.form).then(() => {
              this.$modal.msgSuccess("修改成功")
              this.open = false
              this.getList()
            })
          } else {
            addOrderItem(this.form).then(() => {
              this.$modal.msgSuccess("新增成功")
              this.open = false
              this.getList()
            })
          }
        }
      })
    },
    handleDelete(row) {
      const itemIds = row.itemId || this.ids
      this.$modal.confirm('是否确认删除明细编号为"' + itemIds + '"的数据项？').then(function() {
        return delOrderItem(itemIds)
      }).then(() => {
        this.getList()
        this.$modal.msgSuccess("删除成功")
      }).catch(() => {})
    },
    handleExport() {
      this.download('mall/orderItem/export', {
        ...this.queryParams
      }, `orderItem_${new Date().getTime()}.xlsx`)
    }
  }
}
</script>
