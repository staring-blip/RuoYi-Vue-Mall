<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="80px">
      <el-form-item label="所属商品" prop="productId">
        <el-select v-model="queryParams.productId" placeholder="选择商品" clearable filterable style="width:220px">
          <el-option v-for="item in productOptions" :key="item.productId" :label="item.productName" :value="item.productId" />
        </el-select>
      </el-form-item>
      <el-form-item label="SKU编码" prop="skuCode">
        <el-input v-model="queryParams.skuCode" placeholder="请输入SKU编码" clearable @keyup.enter.native="handleQuery" />
      </el-form-item>
      <el-form-item label="规格名称" prop="skuName">
        <el-input v-model="queryParams.skuName" placeholder="请输入规格名称" clearable @keyup.enter.native="handleQuery" />
      </el-form-item>
      <el-form-item label="状态" prop="status">
        <el-select v-model="queryParams.status" placeholder="状态" clearable>
          <el-option v-for="dict in dict.type.sys_normal_disable" :key="dict.value" :label="dict.label" :value="dict.value" />
        </el-select>
      </el-form-item>
      <el-form-item>
        <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5">
        <el-button type="primary" plain icon="el-icon-plus" size="mini" @click="handleAdd" v-hasPermi="['mall:productSku:add']">新增</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="success" plain icon="el-icon-edit" size="mini" :disabled="single" @click="handleUpdate" v-hasPermi="['mall:productSku:edit']">修改</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="danger" plain icon="el-icon-delete" size="mini" :disabled="multiple" @click="handleDelete" v-hasPermi="['mall:productSku:remove']">删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="warning" plain icon="el-icon-download" size="mini" @click="handleExport" v-hasPermi="['mall:productSku:export']">导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="skuList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="SKU ID" align="center" prop="skuId" width="80" />
      <el-table-column label="所属商品" align="center" prop="productName" min-width="140" :show-overflow-tooltip="true" />
      <el-table-column label="SKU编码" align="center" prop="skuCode" width="130" />
      <el-table-column label="规格名称" align="center" prop="skuName" width="120" />
      <el-table-column label="规格JSON" align="center" prop="specJson" min-width="160" :show-overflow-tooltip="true" />
      <el-table-column label="销售价" align="center" prop="price" width="90" />
      <el-table-column label="库存" align="center" prop="stock" width="70" />
      <el-table-column label="预警库存" align="center" prop="warnStock" width="90" />
      <el-table-column label="销量" align="center" prop="saleCount" width="70" />
      <el-table-column label="状态" align="center" prop="status" width="80">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.sys_normal_disable" :value="scope.row.status"/>
        </template>
      </el-table-column>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width" width="150">
        <template slot-scope="scope">
          <el-button size="mini" type="text" icon="el-icon-edit" @click="handleUpdate(scope.row)" v-hasPermi="['mall:productSku:edit']">修改</el-button>
          <el-button size="mini" type="text" icon="el-icon-delete" @click="handleDelete(scope.row)" v-hasPermi="['mall:productSku:remove']">删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <pagination v-show="total>0" :total="total" :page.sync="queryParams.pageNum" :limit.sync="queryParams.pageSize" @pagination="getList" />

    <el-dialog :title="title" :visible.sync="open" width="700px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-form-item label="所属商品" prop="productId">
          <el-select v-model="form.productId" placeholder="选择商品" filterable style="width:100%">
            <el-option v-for="item in productOptions" :key="item.productId" :label="item.productName" :value="item.productId" />
          </el-select>
        </el-form-item>
        <el-form-item label="SKU编码" prop="skuCode">
          <el-input v-model="form.skuCode" placeholder="如 IP15P-256-BK" />
        </el-form-item>
        <el-form-item label="规格名称" prop="skuName">
          <el-input v-model="form.skuName" placeholder="如 256G/黑色" />
        </el-form-item>
        <el-form-item label="规格JSON" prop="specJson">
          <el-input v-model="form.specJson" type="textarea" :rows="2" placeholder='如 {"内存":"256G","颜色":"黑色"}' />
        </el-form-item>
        <el-row>
          <el-col :span="12">
            <el-form-item label="销售价" prop="price">
              <el-input-number v-model="form.price" :precision="2" :min="0" controls-position="right" style="width:100%" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="划线价" prop="originalPrice">
              <el-input-number v-model="form.originalPrice" :precision="2" :min="0" controls-position="right" style="width:100%" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="成本价" prop="costPrice">
              <el-input-number v-model="form.costPrice" :precision="2" :min="0" controls-position="right" style="width:100%" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="库存" prop="stock">
              <el-input-number v-model="form.stock" :min="0" controls-position="right" style="width:100%" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="预警库存" prop="warnStock">
              <el-input-number v-model="form.warnStock" :min="0" controls-position="right" style="width:100%" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="销量" prop="saleCount">
              <el-input-number v-model="form.saleCount" :min="0" controls-position="right" style="width:100%" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-form-item label="SKU图片" prop="pic">
          <image-upload v-model="form.pic" :limit="1"/>
        </el-form-item>
        <el-form-item label="状态" prop="status">
          <el-radio-group v-model="form.status">
            <el-radio v-for="dict in dict.type.sys_normal_disable" :key="dict.value" :label="dict.value">{{dict.label}}</el-radio>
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
import { listProductSku, getProductSku, delProductSku, addProductSku, updateProductSku } from "@/api/mall/productSku"
import { listProduct } from "@/api/mall/product"

export default {
  name: "MallProductSku",
  dicts: ['sys_normal_disable'],
  data() {
    return {
      loading: true,
      ids: [],
      single: true,
      multiple: true,
      showSearch: true,
      total: 0,
      skuList: [],
      productOptions: [],
      title: "",
      open: false,
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        productId: undefined,
        skuCode: undefined,
        skuName: undefined,
        status: undefined
      },
      form: {},
      rules: {
        productId: [{ required: true, message: "请选择所属商品", trigger: "change" }],
        skuName: [{ required: true, message: "规格名称不能为空", trigger: "blur" }],
        price: [{ required: true, message: "销售价不能为空", trigger: "blur" }]
      }
    }
  },
  created() {
    this.loadProductOptions()
    this.getList()
  },
  methods: {
    loadProductOptions() {
      listProduct({ pageNum: 1, pageSize: 500 }).then(response => {
        this.productOptions = response.rows
      })
    },
    getList() {
      this.loading = true
      listProductSku(this.queryParams).then(response => {
        this.skuList = response.rows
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
        skuId: undefined,
        productId: undefined,
        skuCode: undefined,
        skuName: undefined,
        specJson: undefined,
        pic: undefined,
        price: 0,
        originalPrice: 0,
        costPrice: 0,
        stock: 0,
        warnStock: 0,
        saleCount: 0,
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
      this.resetForm("queryForm")
      this.handleQuery()
    },
    handleSelectionChange(selection) {
      this.ids = selection.map(item => item.skuId)
      this.single = selection.length != 1
      this.multiple = !selection.length
    },
    handleAdd() {
      this.reset()
      this.open = true
      this.title = "添加SKU"
    },
    handleUpdate(row) {
      this.reset()
      const skuId = row.skuId || this.ids[0]
      getProductSku(skuId).then(response => {
        this.form = response.data
        this.open = true
        this.title = "修改SKU"
      })
    },
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.skuId != undefined) {
            updateProductSku(this.form).then(() => {
              this.$modal.msgSuccess("修改成功")
              this.open = false
              this.getList()
            })
          } else {
            addProductSku(this.form).then(() => {
              this.$modal.msgSuccess("新增成功")
              this.open = false
              this.getList()
            })
          }
        }
      })
    },
    handleDelete(row) {
      const skuIds = row.skuId || this.ids
      this.$modal.confirm('是否确认删除SKU编号为"' + skuIds + '"的数据项？').then(function() {
        return delProductSku(skuIds)
      }).then(() => {
        this.getList()
        this.$modal.msgSuccess("删除成功")
      }).catch(() => {})
    },
    handleExport() {
      this.download('mall/productSku/export', {
        ...this.queryParams
      }, `productSku_${new Date().getTime()}.xlsx`)
    }
  }
}
</script>
