<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="80px">
      <el-form-item label="商品" prop="productId">
        <el-select v-model="queryParams.productId" placeholder="选择商品" clearable filterable style="width:200px" @change="handleProductChange">
          <el-option v-for="item in productOptions" :key="item.productId" :label="item.productName" :value="item.productId" />
        </el-select>
      </el-form-item>
      <el-form-item label="SKU" prop="skuId">
        <el-select v-model="queryParams.skuId" placeholder="选择SKU" clearable filterable style="width:180px">
          <el-option v-for="item in querySkuOptions" :key="item.skuId" :label="item.skuName" :value="item.skuId" />
        </el-select>
      </el-form-item>
      <el-form-item label="变动类型" prop="changeType">
        <el-select v-model="queryParams.changeType" placeholder="变动类型" clearable>
          <el-option label="入库" value="0" />
          <el-option label="出库" value="1" />
        </el-select>
      </el-form-item>
      <el-form-item label="操作人" prop="operator">
        <el-input v-model="queryParams.operator" placeholder="请输入操作人" clearable @keyup.enter.native="handleQuery" />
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
        <el-button type="primary" plain icon="el-icon-plus" size="mini" @click="handleAdd" v-hasPermi="['mall:stockLog:add']">新增</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="success" plain icon="el-icon-edit" size="mini" :disabled="single" @click="handleUpdate" v-hasPermi="['mall:stockLog:edit']">修改</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="danger" plain icon="el-icon-delete" size="mini" :disabled="multiple" @click="handleDelete" v-hasPermi="['mall:stockLog:remove']">删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="warning" plain icon="el-icon-download" size="mini" @click="handleExport" v-hasPermi="['mall:stockLog:export']">导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="logList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="日志ID" align="center" prop="logId" width="80" />
      <el-table-column label="商品名称" align="center" prop="productName" min-width="140" :show-overflow-tooltip="true" />
      <el-table-column label="SKU名称" align="center" prop="skuName" width="120" />
      <el-table-column label="变动类型" align="center" prop="changeType" width="90">
        <template slot-scope="scope">
          <el-tag v-if="scope.row.changeType === '0'" type="success">入库</el-tag>
          <el-tag v-else-if="scope.row.changeType === '1'" type="danger">出库</el-tag>
        </template>
      </el-table-column>
      <el-table-column label="变动数量" align="center" prop="changeNum" width="90" />
      <el-table-column label="变动前" align="center" prop="beforeStock" width="80" />
      <el-table-column label="变动后" align="center" prop="afterStock" width="80" />
      <el-table-column label="操作人" align="center" prop="operator" width="100" />
      <el-table-column label="备注" align="center" prop="remark" min-width="120" :show-overflow-tooltip="true" />
      <el-table-column label="创建时间" align="center" prop="createTime" width="160">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.createTime) }}</span>
        </template>
      </el-table-column>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width" width="150">
        <template slot-scope="scope">
          <el-button size="mini" type="text" icon="el-icon-edit" @click="handleUpdate(scope.row)" v-hasPermi="['mall:stockLog:edit']">修改</el-button>
          <el-button size="mini" type="text" icon="el-icon-delete" @click="handleDelete(scope.row)" v-hasPermi="['mall:stockLog:remove']">删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <pagination v-show="total>0" :total="total" :page.sync="queryParams.pageNum" :limit.sync="queryParams.pageSize" @pagination="getList" />

    <el-dialog :title="title" :visible.sync="open" width="600px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-form-item label="商品" prop="productId">
          <el-select v-model="form.productId" placeholder="选择商品" filterable style="width:100%" @change="handleFormProductChange">
            <el-option v-for="item in productOptions" :key="item.productId" :label="item.productName" :value="item.productId" />
          </el-select>
        </el-form-item>
        <el-form-item label="SKU" prop="skuId">
          <el-select v-model="form.skuId" placeholder="选择SKU" filterable style="width:100%">
            <el-option v-for="item in formSkuOptions" :key="item.skuId" :label="item.skuName" :value="item.skuId" />
          </el-select>
        </el-form-item>
        <el-form-item label="变动类型" prop="changeType">
          <el-radio-group v-model="form.changeType">
            <el-radio label="0">入库</el-radio>
            <el-radio label="1">出库</el-radio>
          </el-radio-group>
        </el-form-item>
        <el-row>
          <el-col :span="12">
            <el-form-item label="变动数量" prop="changeNum">
              <el-input-number v-model="form.changeNum" :min="1" controls-position="right" style="width:100%" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="操作人" prop="operator">
              <el-input v-model="form.operator" placeholder="请输入操作人" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="变动前库存" prop="beforeStock">
              <el-input-number v-model="form.beforeStock" :min="0" controls-position="right" style="width:100%" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="变动后库存" prop="afterStock">
              <el-input-number v-model="form.afterStock" :min="0" controls-position="right" style="width:100%" />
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
import { listStockLog, getStockLog, delStockLog, addStockLog, updateStockLog } from "@/api/mall/stockLog"
import { listProduct } from "@/api/mall/product"
import { listProductSku } from "@/api/mall/productSku"

export default {
  name: "MallStockLog",
  data() {
    return {
      loading: true,
      ids: [],
      single: true,
      multiple: true,
      showSearch: true,
      total: 0,
      logList: [],
      productOptions: [],
      allSkuOptions: [],
      querySkuOptions: [],
      formSkuOptions: [],
      dateRange: [],
      title: "",
      open: false,
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        productId: undefined,
        skuId: undefined,
        changeType: undefined,
        operator: undefined
      },
      form: {},
      rules: {
        productId: [{ required: true, message: "请选择商品", trigger: "change" }],
        skuId: [{ required: true, message: "请选择SKU", trigger: "change" }],
        changeType: [{ required: true, message: "请选择变动类型", trigger: "change" }],
        changeNum: [{ required: true, message: "请输入变动数量", trigger: "blur" }]
      }
    }
  },
  created() {
    this.loadProductOptions()
    this.loadSkuOptions()
    this.getList()
  },
  methods: {
    loadProductOptions() {
      listProduct({ pageNum: 1, pageSize: 500 }).then(response => {
        this.productOptions = response.rows
      })
    },
    loadSkuOptions() {
      listProductSku({ pageNum: 1, pageSize: 500 }).then(response => {
        this.allSkuOptions = response.rows
        this.filterSkuOptions()
      })
    },
    filterSkuOptions(productId, target) {
      const list = productId
        ? this.allSkuOptions.filter(item => item.productId === productId)
        : this.allSkuOptions
      if (target === 'form') {
        this.formSkuOptions = list
      } else if (target === 'query') {
        this.querySkuOptions = list
      } else {
        this.querySkuOptions = list
        this.formSkuOptions = list
      }
    },
    handleProductChange(productId) {
      this.queryParams.skuId = undefined
      this.filterSkuOptions(productId, 'query')
    },
    handleFormProductChange(productId) {
      this.form.skuId = undefined
      this.filterSkuOptions(productId, 'form')
    },
    getList() {
      this.loading = true
      listStockLog(this.addDateRange(this.queryParams, this.dateRange)).then(response => {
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
        productId: undefined,
        skuId: undefined,
        changeType: "0",
        changeNum: 1,
        beforeStock: 0,
        afterStock: 0,
        operator: undefined,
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
      this.dateRange = []
      this.querySkuOptions = this.allSkuOptions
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
      this.title = "添加库存日志"
    },
    handleUpdate(row) {
      this.reset()
      const logId = row.logId || this.ids[0]
      getStockLog(logId).then(response => {
        this.form = response.data
        this.filterSkuOptions(this.form.productId, 'form')
        this.open = true
        this.title = "修改库存日志"
      })
    },
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.logId != undefined) {
            updateStockLog(this.form).then(() => {
              this.$modal.msgSuccess("修改成功")
              this.open = false
              this.getList()
            })
          } else {
            addStockLog(this.form).then(() => {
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
      this.$modal.confirm('是否确认删除库存日志编号为"' + logIds + '"的数据项？').then(function() {
        return delStockLog(logIds)
      }).then(() => {
        this.getList()
        this.$modal.msgSuccess("删除成功")
      }).catch(() => {})
    },
    handleExport() {
      this.download('mall/stockLog/export', {
        ...this.addDateRange(this.queryParams, this.dateRange)
      }, `stockLog_${new Date().getTime()}.xlsx`)
    }
  }
}
</script>
