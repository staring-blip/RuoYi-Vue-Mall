<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="80px">
      <el-form-item label="商品类型" prop="typeId">
        <el-select v-model="queryParams.typeId" placeholder="请选择类型" clearable>
          <el-option v-for="item in typeOptions" :key="item.typeId" :label="item.typeName" :value="item.typeId" />
        </el-select>
      </el-form-item>
      <el-form-item label="属性名称" prop="attrName">
        <el-input v-model="queryParams.attrName" placeholder="请输入属性名称" clearable @keyup.enter.native="handleQuery" />
      </el-form-item>
      <el-form-item label="属性类型" prop="attrType">
        <el-select v-model="queryParams.attrType" placeholder="属性类型" clearable>
          <el-option label="销售属性" value="0" />
          <el-option label="基础属性" value="1" />
        </el-select>
      </el-form-item>
      <el-form-item>
        <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5"><el-button type="primary" plain icon="el-icon-plus" size="mini" @click="handleAdd" v-hasPermi="['mall:attr:add']">新增</el-button></el-col>
      <el-col :span="1.5"><el-button type="success" plain icon="el-icon-edit" size="mini" :disabled="single" @click="handleUpdate" v-hasPermi="['mall:attr:edit']">修改</el-button></el-col>
      <el-col :span="1.5"><el-button type="danger" plain icon="el-icon-delete" size="mini" :disabled="multiple" @click="handleDelete" v-hasPermi="['mall:attr:remove']">删除</el-button></el-col>
      <el-col :span="1.5"><el-button type="warning" plain icon="el-icon-download" size="mini" @click="handleExport" v-hasPermi="['mall:attr:export']">导出</el-button></el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="attrList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="属性ID" align="center" prop="attrId" width="80" />
      <el-table-column label="商品类型" align="center" prop="typeName" />
      <el-table-column label="属性名称" align="center" prop="attrName" />
      <el-table-column label="属性类型" align="center" prop="attrType" width="100">
        <template slot-scope="scope">{{ scope.row.attrType === '0' ? '销售属性' : '基础属性' }}</template>
      </el-table-column>
      <el-table-column label="排序" align="center" prop="sort" width="80" />
      <el-table-column label="状态" align="center" prop="status" width="100">
        <template slot-scope="scope"><dict-tag :options="dict.type.sys_normal_disable" :value="scope.row.status"/></template>
      </el-table-column>
      <el-table-column label="操作" align="center" width="150">
        <template slot-scope="scope">
          <el-button size="mini" type="text" icon="el-icon-edit" @click="handleUpdate(scope.row)" v-hasPermi="['mall:attr:edit']">修改</el-button>
          <el-button size="mini" type="text" icon="el-icon-delete" @click="handleDelete(scope.row)" v-hasPermi="['mall:attr:remove']">删除</el-button>
        </template>
      </el-table-column>
    </el-table>
    <pagination v-show="total>0" :total="total" :page.sync="queryParams.pageNum" :limit.sync="queryParams.pageSize" @pagination="getList" />

    <el-dialog :title="title" :visible.sync="open" width="550px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="90px">
        <el-form-item label="商品类型" prop="typeId">
          <el-select v-model="form.typeId" placeholder="请选择商品类型" style="width:100%">
            <el-option v-for="item in typeOptions" :key="item.typeId" :label="item.typeName" :value="item.typeId" />
          </el-select>
        </el-form-item>
        <el-form-item label="属性名称" prop="attrName">
          <el-input v-model="form.attrName" placeholder="如颜色、尺寸、内存" />
        </el-form-item>
        <el-form-item label="属性类型" prop="attrType">
          <el-radio-group v-model="form.attrType">
            <el-radio label="0">销售属性</el-radio>
            <el-radio label="1">基础属性</el-radio>
          </el-radio-group>
        </el-form-item>
        <el-form-item label="显示排序" prop="sort">
          <el-input-number v-model="form.sort" controls-position="right" :min="0" />
        </el-form-item>
        <el-form-item label="状态" prop="status">
          <el-radio-group v-model="form.status">
            <el-radio v-for="dict in dict.type.sys_normal_disable" :key="dict.value" :label="dict.value">{{dict.label}}</el-radio>
          </el-radio-group>
        </el-form-item>
        <el-form-item label="备注" prop="remark"><el-input v-model="form.remark" type="textarea" /></el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import { listAttr, getAttr, delAttr, addAttr, updateAttr } from "@/api/mall/attr"
import { listProductType } from "@/api/mall/productType"

export default {
  name: "MallAttr",
  dicts: ['sys_normal_disable'],
  data() {
    return {
      loading: true, ids: [], single: true, multiple: true, showSearch: true, total: 0,
      attrList: [], typeOptions: [], title: "", open: false,
      queryParams: { pageNum: 1, pageSize: 10, typeId: undefined, attrName: undefined, attrType: undefined },
      form: {},
      rules: {
        typeId: [{ required: true, message: "请选择商品类型", trigger: "change" }],
        attrName: [{ required: true, message: "属性名称不能为空", trigger: "blur" }],
        sort: [{ required: true, message: "显示排序不能为空", trigger: "blur" }]
      }
    }
  },
  created() {
    this.loadTypeOptions()
    this.getList()
  },
  methods: {
    loadTypeOptions() {
      listProductType({ pageNum: 1, pageSize: 100 }).then(res => { this.typeOptions = res.rows })
    },
    getList() {
      this.loading = true
      listAttr(this.queryParams).then(response => {
        this.attrList = response.rows
        this.total = response.total
        this.loading = false
      })
    },
    cancel() { this.open = false; this.reset() },
    reset() {
      this.form = { attrId: undefined, typeId: undefined, attrName: undefined, attrType: "0", sort: 0, status: "0", remark: undefined }
      this.resetForm("form")
    },
    handleQuery() { this.queryParams.pageNum = 1; this.getList() },
    resetQuery() { this.resetForm("queryForm"); this.handleQuery() },
    handleSelectionChange(selection) {
      this.ids = selection.map(item => item.attrId)
      this.single = selection.length != 1
      this.multiple = !selection.length
    },
    handleAdd() { this.reset(); this.open = true; this.title = "添加商品属性" },
    handleUpdate(row) {
      this.reset()
      const attrId = row.attrId || this.ids[0]
      getAttr(attrId).then(response => {
        this.form = response.data
        this.open = true
        this.title = "修改商品属性"
      })
    },
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (!valid) return
        const req = this.form.attrId ? updateAttr(this.form) : addAttr(this.form)
        req.then(() => {
          this.$modal.msgSuccess(this.form.attrId ? "修改成功" : "新增成功")
          this.open = false
          this.getList()
        })
      })
    },
    handleDelete(row) {
      const attrIds = row.attrId || this.ids
      this.$modal.confirm('删除属性将同时删除其下所有属性值，是否继续？').then(() => delAttr(attrIds)).then(() => {
        this.getList()
        this.$modal.msgSuccess("删除成功")
      }).catch(() => {})
    },
    handleExport() {
      this.download('mall/attr/export', { ...this.queryParams }, `attr_${new Date().getTime()}.xlsx`)
    }
  }
}
</script>
