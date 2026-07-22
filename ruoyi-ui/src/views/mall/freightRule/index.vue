<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="80px">
      <el-form-item label="运费模板" prop="templateId">
        <el-select v-model="queryParams.templateId" placeholder="选择模板" clearable filterable style="width:180px">
          <el-option v-for="item in templateOptions" :key="item.templateId" :label="item.templateName" :value="item.templateId" />
        </el-select>
      </el-form-item>
      <el-form-item label="地区名称" prop="regionNames">
        <el-input v-model="queryParams.regionNames" placeholder="地区名称" clearable @keyup.enter.native="handleQuery" />
      </el-form-item>
      <el-form-item>
        <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5">
        <el-button type="primary" plain icon="el-icon-plus" size="mini" @click="handleAdd" v-hasPermi="['mall:freightRule:add']">新增</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="success" plain icon="el-icon-edit" size="mini" :disabled="single" @click="handleUpdate" v-hasPermi="['mall:freightRule:edit']">修改</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="danger" plain icon="el-icon-delete" size="mini" :disabled="multiple" @click="handleDelete" v-hasPermi="['mall:freightRule:remove']">删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="warning" plain icon="el-icon-download" size="mini" @click="handleExport" v-hasPermi="['mall:freightRule:export']">导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="ruleList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="规则ID" align="center" prop="ruleId" width="80" />
      <el-table-column label="运费模板" align="center" prop="templateName" min-width="120" />
      <el-table-column label="地区名称" align="center" prop="regionNames" min-width="160" :show-overflow-tooltip="true" />
      <el-table-column label="首重/件" align="center" prop="firstWeight" width="80" />
      <el-table-column label="首费(元)" align="center" prop="firstFee" width="80" />
      <el-table-column label="续重/件" align="center" prop="continueWeight" width="80" />
      <el-table-column label="续费(元)" align="center" prop="continueFee" width="80" />
      <el-table-column label="满额包邮" align="center" prop="freeAmount" width="90" />
      <el-table-column label="备注" align="center" prop="remark" min-width="100" :show-overflow-tooltip="true" />
      <el-table-column label="创建时间" align="center" prop="createTime" width="160">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.createTime) }}</span>
        </template>
      </el-table-column>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width" width="150">
        <template slot-scope="scope">
          <el-button size="mini" type="text" icon="el-icon-edit" @click="handleUpdate(scope.row)" v-hasPermi="['mall:freightRule:edit']">修改</el-button>
          <el-button size="mini" type="text" icon="el-icon-delete" @click="handleDelete(scope.row)" v-hasPermi="['mall:freightRule:remove']">删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <pagination v-show="total>0" :total="total" :page.sync="queryParams.pageNum" :limit.sync="queryParams.pageSize" @pagination="getList" />

    <el-dialog :title="title" :visible.sync="open" width="680px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-form-item label="运费模板" prop="templateId">
          <el-select v-model="form.templateId" placeholder="选择运费模板" filterable style="width:100%">
            <el-option v-for="item in templateOptions" :key="item.templateId" :label="item.templateName" :value="item.templateId" />
          </el-select>
        </el-form-item>
        <el-form-item label="地区名称" prop="regionNames">
          <el-input v-model="form.regionNames" placeholder="多个地区用逗号分隔，如 北京,上海" />
        </el-form-item>
        <el-row>
          <el-col :span="12">
            <el-form-item label="首重/件" prop="firstWeight">
              <el-input-number v-model="form.firstWeight" :precision="2" :min="0" controls-position="right" style="width:100%" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="首费(元)" prop="firstFee">
              <el-input-number v-model="form.firstFee" :precision="2" :min="0" controls-position="right" style="width:100%" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="12">
            <el-form-item label="续重/件" prop="continueWeight">
              <el-input-number v-model="form.continueWeight" :precision="2" :min="0" controls-position="right" style="width:100%" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="续费(元)" prop="continueFee">
              <el-input-number v-model="form.continueFee" :precision="2" :min="0" controls-position="right" style="width:100%" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-form-item label="满额包邮" prop="freeAmount">
          <el-input-number v-model="form.freeAmount" :precision="2" :min="0" controls-position="right" style="width:100%" />
          <span class="form-tip">订单满此金额免运费，0 表示不包邮</span>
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
import { listFreightRule, getFreightRule, delFreightRule, addFreightRule, updateFreightRule } from "@/api/mall/freightRule"
import { listFreightTemplate } from "@/api/mall/freightTemplate"

export default {
  name: "MallFreightRule",
  data() {
    return {
      loading: true,
      ids: [],
      single: true,
      multiple: true,
      showSearch: true,
      total: 0,
      ruleList: [],
      templateOptions: [],
      title: "",
      open: false,
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        templateId: undefined,
        regionNames: undefined
      },
      form: {},
      rules: {
        templateId: [{ required: true, message: "请选择运费模板", trigger: "change" }],
        regionNames: [{ required: true, message: "地区名称不能为空", trigger: "blur" }],
        firstFee: [{ required: true, message: "首费不能为空", trigger: "blur" }]
      }
    }
  },
  created() {
    this.loadTemplateOptions()
    this.getList()
  },
  methods: {
    loadTemplateOptions() {
      listFreightTemplate({ pageNum: 1, pageSize: 100, status: "0" }).then(response => {
        this.templateOptions = response.rows || []
      })
    },
    getList() {
      this.loading = true
      listFreightRule(this.queryParams).then(response => {
        this.ruleList = response.rows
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
        ruleId: undefined,
        templateId: undefined,
        regionNames: undefined,
        firstWeight: 1,
        firstFee: 0,
        continueWeight: 1,
        continueFee: 0,
        freeAmount: 0,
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
      this.ids = selection.map(item => item.ruleId)
      this.single = selection.length != 1
      this.multiple = !selection.length
    },
    handleAdd() {
      this.reset()
      this.open = true
      this.title = "添加运费规则"
    },
    handleUpdate(row) {
      this.reset()
      const ruleId = row.ruleId || this.ids[0]
      getFreightRule(ruleId).then(response => {
        this.form = response.data
        this.open = true
        this.title = "修改运费规则"
      })
    },
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.ruleId != undefined) {
            updateFreightRule(this.form).then(() => {
              this.$modal.msgSuccess("修改成功")
              this.open = false
              this.getList()
            })
          } else {
            addFreightRule(this.form).then(() => {
              this.$modal.msgSuccess("新增成功")
              this.open = false
              this.getList()
            })
          }
        }
      })
    },
    handleDelete(row) {
      const ruleIds = row.ruleId || this.ids
      this.$modal.confirm('是否确认删除运费规则编号为"' + ruleIds + '"的数据项？').then(function() {
        return delFreightRule(ruleIds)
      }).then(() => {
        this.getList()
        this.$modal.msgSuccess("删除成功")
      }).catch(() => {})
    },
    handleExport() {
      this.download('mall/freightRule/export', {
        ...this.queryParams
      }, `freightRule_${new Date().getTime()}.xlsx`)
    }
  }
}
</script>

<style scoped>
.form-tip {
  margin-left: 8px;
  color: #909399;
  font-size: 12px;
}
</style>
