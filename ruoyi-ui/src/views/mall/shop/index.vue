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
      <el-form-item v-if="!isMerchant" label="商户" prop="merchantId">
        <el-select v-model="queryParams.merchantId" placeholder="选择商户" clearable filterable style="width:200px">
          <el-option v-for="item in merchantOptions" :key="item.merchantId" :label="merchantLabel(item)" :value="item.merchantId" />
        </el-select>
      </el-form-item>
      <el-form-item label="店铺名称" prop="shopName">
        <el-input v-model="queryParams.shopName" placeholder="店铺名称" clearable @keyup.enter.native="handleQuery" />
      </el-form-item>
      <el-form-item label="状态" prop="status">
        <el-select v-model="queryParams.status" placeholder="状态" clearable>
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
        <el-button type="primary" plain icon="el-icon-plus" size="mini" @click="handleAdd" v-hasPermi="['mall:shop:add']">新增</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="success" plain icon="el-icon-edit" size="mini" :disabled="single" @click="handleUpdate" v-hasPermi="['mall:shop:edit']">修改</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="danger" plain icon="el-icon-delete" size="mini" :disabled="multiple" @click="handleDelete" v-hasPermi="['mall:shop:remove']">删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="warning" plain icon="el-icon-download" size="mini" @click="handleExport" v-hasPermi="['mall:shop:export']">导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="shopList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="店铺ID" align="center" prop="shopId" width="80" />
      <el-table-column label="所属商户" align="center" prop="merchantName" min-width="140" :show-overflow-tooltip="true" />
      <el-table-column label="店铺名称" align="center" prop="shopName" min-width="140" :show-overflow-tooltip="true" />
      <el-table-column label="店铺Logo" align="center" prop="logo" width="80">
        <template slot-scope="scope">
          <image-preview v-if="scope.row.logo" :src="scope.row.logo" :width="40" :height="40" />
        </template>
      </el-table-column>
      <el-table-column label="简介" align="center" prop="description" min-width="120" :show-overflow-tooltip="true" />
      <el-table-column label="到期时间" align="center" prop="expireTime" width="160">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.expireTime) }}</span>
        </template>
      </el-table-column>
      <el-table-column label="状态" align="center" prop="status" width="90">
        <template slot-scope="scope">
          <el-tag v-if="scope.row.status === '0'" type="success">营业中</el-tag>
          <el-tag v-else-if="scope.row.status === '1'" type="info">已关闭</el-tag>
        </template>
      </el-table-column>
      <el-table-column label="备注" align="center" prop="remark" min-width="100" :show-overflow-tooltip="true" />
      <el-table-column label="创建时间" align="center" prop="createTime" width="160">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.createTime) }}</span>
        </template>
      </el-table-column>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width" width="150">
        <template slot-scope="scope">
          <el-button size="mini" type="text" icon="el-icon-edit" @click="handleUpdate(scope.row)" v-hasPermi="['mall:shop:edit']">修改</el-button>
          <el-button size="mini" type="text" icon="el-icon-delete" @click="handleDelete(scope.row)" v-hasPermi="['mall:shop:remove']">删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <pagination v-show="total>0" :total="total" :page.sync="queryParams.pageNum" :limit.sync="queryParams.pageSize" @pagination="getList" />

    <el-dialog :title="title" :visible.sync="open" width="720px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-form-item v-if="!isMerchant" label="所属商户" prop="merchantId">
          <el-select v-model="form.merchantId" placeholder="选择商户" filterable style="width:100%">
            <el-option v-for="item in merchantOptions" :key="item.merchantId" :label="merchantLabel(item)" :value="item.merchantId" />
          </el-select>
        </el-form-item>
        <el-form-item label="店铺名称" prop="shopName">
          <el-input v-model="form.shopName" placeholder="请输入店铺名称" />
        </el-form-item>
        <el-form-item label="店铺Logo" prop="logo">
          <image-upload v-model="form.logo" :limit="1" />
        </el-form-item>
        <el-form-item label="店铺简介" prop="description">
          <el-input v-model="form.description" type="textarea" placeholder="请输入店铺简介" />
        </el-form-item>
        <el-row>
          <el-col :span="12">
            <el-form-item label="到期时间" prop="expireTime">
              <el-date-picker v-model="form.expireTime" type="datetime" value-format="yyyy-MM-dd HH:mm:ss" placeholder="选择到期时间" style="width:100%" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="状态" prop="status">
              <el-select v-model="form.status" placeholder="状态" style="width:100%">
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
import { listShop, getShop, delShop, addShop, updateShop } from "@/api/mall/shop"
import { listMerchant } from "@/api/mall/merchant"
import merchantScope from "@/mixins/merchantScope"

export default {
  name: "MallShop",
  mixins: [merchantScope],
  data() {
    return {
      loading: true,
      ids: [],
      single: true,
      multiple: true,
      showSearch: true,
      total: 0,
      shopList: [],
      merchantOptions: [],
      dateRange: [],
      title: "",
      open: false,
      statusOptions: [
        { value: "0", label: "营业中" },
        { value: "1", label: "已关闭" }
      ],
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        merchantId: undefined,
        shopName: undefined,
        status: undefined
      },
      form: {},
      rules: {
        merchantId: [{ required: true, message: "请选择商户", trigger: "change" }],
        shopName: [{ required: true, message: "店铺名称不能为空", trigger: "blur" }]
      }
    }
  },
  created() {
    if (!this.isMerchant) {
      this.loadMerchantOptions()
    }
    this.getList()
  },
  methods: {
    loadMerchantOptions() {
      listMerchant({ pageNum: 1, pageSize: 500 }).then(response => {
        this.merchantOptions = response.rows
      })
    },
    merchantLabel(item) {
      return item.merchantName + " (ID:" + item.merchantId + ")"
    },
    getList() {
      this.loading = true
      this.clearMerchantQueryParams(this.queryParams)
      listShop(this.addDateRange(this.queryParams, this.dateRange)).then(response => {
        this.shopList = response.rows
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
        shopId: undefined,
        merchantId: undefined,
        shopName: undefined,
        logo: "",
        description: "",
        expireTime: undefined,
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
      this.ids = selection.map(item => item.shopId)
      this.single = selection.length != 1
      this.multiple = !selection.length
    },
    handleAdd() {
      this.reset()
      this.open = true
      this.title = "添加店铺"
    },
    handleUpdate(row) {
      this.reset()
      const shopId = row.shopId || this.ids[0]
      getShop(shopId).then(response => {
        this.form = response.data
        this.open = true
        this.title = "修改店铺"
      })
    },
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.shopId != undefined) {
            updateShop(this.form).then(() => {
              this.$modal.msgSuccess("修改成功")
              this.open = false
              this.getList()
            })
          } else {
            addShop(this.form).then(() => {
              this.$modal.msgSuccess("新增成功")
              this.open = false
              this.getList()
            })
          }
        }
      })
    },
    handleDelete(row) {
      const shopIds = row.shopId || this.ids
      this.$modal.confirm('是否确认删除店铺编号为"' + shopIds + '"的数据项？').then(function() {
        return delShop(shopIds)
      }).then(() => {
        this.getList()
        this.$modal.msgSuccess("删除成功")
      }).catch(() => {})
    },
    handleExport() {
      this.download('mall/shop/export', {
        ...this.addDateRange(this.queryParams, this.dateRange)
      }, `shop_${new Date().getTime()}.xlsx`)
    }
  }
}
</script>
