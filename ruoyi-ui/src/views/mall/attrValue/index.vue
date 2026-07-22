<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="80px">
      <el-form-item label="所属属性" prop="attrId">
        <el-select v-model="queryParams.attrId" placeholder="请选择属性" clearable filterable>
          <el-option v-for="item in attrOptions" :key="item.attrId" :label="item.typeName + ' / ' + item.attrName" :value="item.attrId" />
        </el-select>
      </el-form-item>
      <el-form-item label="属性值" prop="valueName">
        <el-input v-model="queryParams.valueName" placeholder="请输入属性值" clearable @keyup.enter.native="handleQuery" />
      </el-form-item>
      <el-form-item>
        <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5"><el-button type="primary" plain icon="el-icon-plus" size="mini" @click="handleAdd" v-hasPermi="['mall:attrValue:add']">新增</el-button></el-col>
      <el-col :span="1.5"><el-button type="success" plain icon="el-icon-edit" size="mini" :disabled="single" @click="handleUpdate" v-hasPermi="['mall:attrValue:edit']">修改</el-button></el-col>
      <el-col :span="1.5"><el-button type="danger" plain icon="el-icon-delete" size="mini" :disabled="multiple" @click="handleDelete" v-hasPermi="['mall:attrValue:remove']">删除</el-button></el-col>
      <el-col :span="1.5"><el-button type="warning" plain icon="el-icon-download" size="mini" @click="handleExport" v-hasPermi="['mall:attrValue:export']">导出</el-button></el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="valueList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="值ID" align="center" prop="valueId" width="80" />
      <el-table-column label="所属属性" align="center" prop="attrName" />
      <el-table-column label="属性值" align="center" prop="valueName" />
      <el-table-column label="排序" align="center" prop="sort" width="80" />
      <el-table-column label="状态" align="center" prop="status" width="100">
        <template slot-scope="scope"><dict-tag :options="dict.type.sys_normal_disable" :value="scope.row.status"/></template>
      </el-table-column>
      <el-table-column label="操作" align="center" width="150">
        <template slot-scope="scope">
          <el-button size="mini" type="text" icon="el-icon-edit" @click="handleUpdate(scope.row)" v-hasPermi="['mall:attrValue:edit']">修改</el-button>
          <el-button size="mini" type="text" icon="el-icon-delete" @click="handleDelete(scope.row)" v-hasPermi="['mall:attrValue:remove']">删除</el-button>
        </template>
      </el-table-column>
    </el-table>
    <pagination v-show="total>0" :total="total" :page.sync="queryParams.pageNum" :limit.sync="queryParams.pageSize" @pagination="getList" />

    <el-dialog :title="title" :visible.sync="open" width="500px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="90px">
        <el-form-item label="所属属性" prop="attrId">
          <el-select v-model="form.attrId" placeholder="请选择属性" filterable style="width:100%">
            <el-option v-for="item in attrOptions" :key="item.attrId" :label="item.typeName + ' / ' + item.attrName" :value="item.attrId" />
          </el-select>
        </el-form-item>
        <el-form-item label="属性值" prop="valueName">
          <el-input v-model="form.valueName" placeholder="如红色、XL、128G" />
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
import { listAttrValue, getAttrValue, delAttrValue, addAttrValue, updateAttrValue } from "@/api/mall/attrValue"
import { listAttr } from "@/api/mall/attr"

export default {
  name: "MallAttrValue",
  dicts: ['sys_normal_disable'],
  data() {
    return {
      loading: true, ids: [], single: true, multiple: true, showSearch: true, total: 0,
      valueList: [], attrOptions: [], title: "", open: false,
      queryParams: { pageNum: 1, pageSize: 10, attrId: undefined, valueName: undefined },
      form: {},
      rules: {
        attrId: [{ required: true, message: "请选择所属属性", trigger: "change" }],
        valueName: [{ required: true, message: "属性值不能为空", trigger: "blur" }],
        sort: [{ required: true, message: "显示排序不能为空", trigger: "blur" }]
      }
    }
  },
  created() {
    this.loadAttrOptions()
    this.getList()
  },
  methods: {
    loadAttrOptions() {
      listAttr({ pageNum: 1, pageSize: 200 }).then(res => { this.attrOptions = res.rows })
    },
    getList() {
      this.loading = true
      listAttrValue(this.queryParams).then(response => {
        this.valueList = response.rows
        this.total = response.total
        this.loading = false
      })
    },
    cancel() { this.open = false; this.reset() },
    reset() {
      this.form = { valueId: undefined, attrId: undefined, valueName: undefined, sort: 0, status: "0", remark: undefined }
      this.resetForm("form")
    },
    handleQuery() { this.queryParams.pageNum = 1; this.getList() },
    resetQuery() { this.resetForm("queryForm"); this.handleQuery() },
    handleSelectionChange(selection) {
      this.ids = selection.map(item => item.valueId)
      this.single = selection.length != 1
      this.multiple = !selection.length
    },
    handleAdd() { this.reset(); this.open = true; this.title = "添加属性值" },
    handleUpdate(row) {
      this.reset()
      const valueId = row.valueId || this.ids[0]
      getAttrValue(valueId).then(response => {
        this.form = response.data
        this.open = true
        this.title = "修改属性值"
      })
    },
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (!valid) return
        const req = this.form.valueId ? updateAttrValue(this.form) : addAttrValue(this.form)
        req.then(() => {
          this.$modal.msgSuccess(this.form.valueId ? "修改成功" : "新增成功")
          this.open = false
          this.getList()
        })
      })
    },
    handleDelete(row) {
      const valueIds = row.valueId || this.ids
      this.$modal.confirm('是否确认删除属性值编号为"' + valueIds + '"的数据？').then(() => delAttrValue(valueIds)).then(() => {
        this.getList()
        this.$modal.msgSuccess("删除成功")
      }).catch(() => {})
    },
    handleExport() {
      this.download('mall/attrValue/export', { ...this.queryParams }, `attrValue_${new Date().getTime()}.xlsx`)
    }
  }
}
</script>
