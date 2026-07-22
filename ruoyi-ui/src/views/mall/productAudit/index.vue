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
      <el-form-item label="商品" prop="productId">
        <el-select v-model="queryParams.productId" placeholder="选择商品" clearable filterable style="width:200px">
          <el-option v-for="item in productOptions" :key="item.productId" :label="productLabel(item)" :value="item.productId" />
        </el-select>
      </el-form-item>
      <el-form-item label="商品名称" prop="productName">
        <el-input v-model="queryParams.productName" placeholder="商品名称" clearable @keyup.enter.native="handleQuery" />
      </el-form-item>
      <el-form-item v-if="!isMerchant" label="商户" prop="merchantId">
        <el-select v-model="queryParams.merchantId" placeholder="选择商户" clearable filterable style="width:200px">
          <el-option v-for="item in merchantOptions" :key="item.merchantId" :label="merchantLabel(item)" :value="item.merchantId" />
        </el-select>
      </el-form-item>
      <el-form-item label="审核状态" prop="auditStatus">
        <el-select v-model="queryParams.auditStatus" placeholder="审核状态" clearable>
          <el-option v-for="item in auditStatusOptions" :key="item.value" :label="item.label" :value="item.value" />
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
        <el-button type="primary" plain icon="el-icon-plus" size="mini" @click="handleAdd" v-hasPermi="['mall:productAudit:add']">新增</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="success" plain icon="el-icon-edit" size="mini" :disabled="single" @click="handleUpdate" v-hasPermi="['mall:productAudit:edit']">修改</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="danger" plain icon="el-icon-delete" size="mini" :disabled="multiple" @click="handleDelete" v-hasPermi="['mall:productAudit:remove']">删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="warning" plain icon="el-icon-download" size="mini" @click="handleExport" v-hasPermi="['mall:productAudit:export']">导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="auditList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="审核ID" align="center" prop="auditId" width="80" />
      <el-table-column label="商品名称" align="center" prop="productName" min-width="140" :show-overflow-tooltip="true" />
      <el-table-column label="商户名称" align="center" prop="merchantName" min-width="140" :show-overflow-tooltip="true" />
      <el-table-column label="审核状态" align="center" prop="auditStatus" width="90">
        <template slot-scope="scope">
          <el-tag v-if="scope.row.auditStatus === '0'" type="warning">待审核</el-tag>
          <el-tag v-else-if="scope.row.auditStatus === '1'" type="success">已通过</el-tag>
          <el-tag v-else-if="scope.row.auditStatus === '2'" type="danger">已驳回</el-tag>
        </template>
      </el-table-column>
      <el-table-column label="审核意见" align="center" prop="auditRemark" min-width="140" :show-overflow-tooltip="true" />
      <el-table-column label="审核人" align="center" prop="auditBy" width="100" />
      <el-table-column label="审核时间" align="center" prop="auditTime" width="160">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.auditTime) }}</span>
        </template>
      </el-table-column>
      <el-table-column label="创建时间" align="center" prop="createTime" width="160">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.createTime) }}</span>
        </template>
      </el-table-column>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width" width="150">
        <template slot-scope="scope">
          <el-button size="mini" type="text" icon="el-icon-edit" @click="handleUpdate(scope.row)" v-hasPermi="['mall:productAudit:edit']">修改</el-button>
          <el-button size="mini" type="text" icon="el-icon-delete" @click="handleDelete(scope.row)" v-hasPermi="['mall:productAudit:remove']">删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <pagination v-show="total>0" :total="total" :page.sync="queryParams.pageNum" :limit.sync="queryParams.pageSize" @pagination="getList" />

    <el-dialog :title="title" :visible.sync="open" width="680px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-form-item label="商品" prop="productId">
          <el-select v-model="form.productId" placeholder="选择商品" filterable style="width:100%" @change="handleProductChange">
            <el-option v-for="item in productOptions" :key="item.productId" :label="productLabel(item)" :value="item.productId" />
          </el-select>
        </el-form-item>
        <el-form-item v-if="!isMerchant" label="商户" prop="merchantId">
          <el-select v-model="form.merchantId" placeholder="选择商户" filterable style="width:100%">
            <el-option v-for="item in merchantOptions" :key="item.merchantId" :label="merchantLabel(item)" :value="item.merchantId" />
          </el-select>
        </el-form-item>
        <el-form-item v-if="!isMerchant" label="审核状态" prop="auditStatus">
          <el-select v-model="form.auditStatus" placeholder="审核状态" style="width:100%">
            <el-option v-for="item in auditStatusOptions" :key="item.value" :label="item.label" :value="item.value" />
          </el-select>
        </el-form-item>
        <el-form-item label="审核意见" prop="auditRemark">
          <el-input v-model="form.auditRemark" type="textarea" placeholder="请输入审核意见" />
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
import { listProductAudit, getProductAudit, delProductAudit, addProductAudit, updateProductAudit } from "@/api/mall/productAudit"
import { listProduct } from "@/api/mall/product"
import { listMerchant } from "@/api/mall/merchant"
import merchantScope from "@/mixins/merchantScope"

export default {
  name: "MallProductAudit",
  mixins: [merchantScope],
  data() {
    return {
      loading: true,
      ids: [],
      single: true,
      multiple: true,
      showSearch: true,
      total: 0,
      auditList: [],
      productOptions: [],
      merchantOptions: [],
      dateRange: [],
      title: "",
      open: false,
      auditStatusOptions: [
        { value: "0", label: "待审核" },
        { value: "1", label: "已通过" },
        { value: "2", label: "已驳回" }
      ],
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        productId: undefined,
        productName: undefined,
        merchantId: undefined,
        auditStatus: undefined
      },
      form: {},
      rules: {
        productId: [{ required: true, message: "请选择商品", trigger: "change" }],
        merchantId: [{ required: true, message: "请选择商户", trigger: "change" }]
      }
    }
  },
  created() {
    this.loadProductOptions()
    if (!this.isMerchant) {
      this.loadMerchantOptions()
    }
    this.getList()
  },
  methods: {
    loadProductOptions() {
      listProduct({ pageNum: 1, pageSize: 500 }).then(response => {
        this.productOptions = response.rows
      })
    },
    loadMerchantOptions() {
      listMerchant({ pageNum: 1, pageSize: 500 }).then(response => {
        this.merchantOptions = response.rows
      })
    },
    productLabel(item) {
      return item.productName + " (ID:" + item.productId + ")"
    },
    merchantLabel(item) {
      return item.merchantName + " (ID:" + item.merchantId + ")"
    },
    handleProductChange(productId) {
      const product = this.productOptions.find(item => item.productId === productId)
      if (product && product.merchantId && product.merchantId > 0) {
        this.form.merchantId = product.merchantId
      } else {
        this.applyMerchantFormDefaults(this.form)
      }
    },
    getList() {
      this.loading = true
      this.clearMerchantQueryParams(this.queryParams)
      listProductAudit(this.addDateRange(this.queryParams, this.dateRange)).then(response => {
        this.auditList = response.rows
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
        auditId: undefined,
        productId: undefined,
        merchantId: undefined,
        auditStatus: "0",
        auditRemark: "",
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
      this.ids = selection.map(item => item.auditId)
      this.single = selection.length != 1
      this.multiple = !selection.length
    },
    handleAdd() {
      this.reset()
      this.open = true
      this.title = "添加商品审核"
    },
    handleUpdate(row) {
      this.reset()
      const auditId = row.auditId || this.ids[0]
      getProductAudit(auditId).then(response => {
        this.form = response.data
        this.open = true
        this.title = "修改商品审核"
      })
    },
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.auditId != undefined) {
            updateProductAudit(this.form).then(() => {
              this.$modal.msgSuccess("修改成功")
              this.open = false
              this.getList()
            })
          } else {
            addProductAudit(this.form).then(() => {
              this.$modal.msgSuccess("新增成功")
              this.open = false
              this.getList()
            })
          }
        }
      })
    },
    handleDelete(row) {
      const auditIds = row.auditId || this.ids
      this.$modal.confirm('是否确认删除审核编号为"' + auditIds + '"的数据项？').then(function() {
        return delProductAudit(auditIds)
      }).then(() => {
        this.getList()
        this.$modal.msgSuccess("删除成功")
      }).catch(() => {})
    },
    handleExport() {
      this.download('mall/productAudit/export', {
        ...this.addDateRange(this.queryParams, this.dateRange)
      }, `productAudit_${new Date().getTime()}.xlsx`)
    }
  }
}
</script>
