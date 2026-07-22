<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="80px">
      <el-form-item label="会员" prop="memberId">
        <el-select v-model="queryParams.memberId" placeholder="选择会员" clearable filterable style="width:180px">
          <el-option v-for="item in memberOptions" :key="item.memberId" :label="memberLabel(item)" :value="item.memberId" />
        </el-select>
      </el-form-item>
      <el-form-item label="昵称" prop="nickname">
        <el-input v-model="queryParams.nickname" placeholder="会员昵称" clearable @keyup.enter.native="handleQuery" />
      </el-form-item>
      <el-form-item label="状态" prop="status">
        <el-select v-model="queryParams.status" placeholder="分销员状态" clearable>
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
        <el-button type="primary" plain icon="el-icon-plus" size="mini" @click="handleAdd" v-hasPermi="['mall:distributor:add']">新增</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="success" plain icon="el-icon-edit" size="mini" :disabled="single" @click="handleUpdate" v-hasPermi="['mall:distributor:edit']">修改</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="danger" plain icon="el-icon-delete" size="mini" :disabled="multiple" @click="handleDelete" v-hasPermi="['mall:distributor:remove']">删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="warning" plain icon="el-icon-download" size="mini" @click="handleExport" v-hasPermi="['mall:distributor:export']">导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="distributorList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="分销员ID" align="center" prop="distributorId" width="90" />
      <el-table-column label="会员昵称" align="center" prop="nickname" width="100" />
      <el-table-column label="手机号" align="center" prop="phone" width="120" />
      <el-table-column label="佣金比例" align="center" prop="commissionRate" width="100">
        <template slot-scope="scope">
          <span>{{ formatRate(scope.row.commissionRate) }}</span>
        </template>
      </el-table-column>
      <el-table-column label="累计佣金" align="center" prop="totalCommission" width="110" />
      <el-table-column label="状态" align="center" prop="status" width="80">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.sys_normal_disable" :value="scope.row.status"/>
        </template>
      </el-table-column>
      <el-table-column label="备注" align="center" prop="remark" min-width="120" :show-overflow-tooltip="true" />
      <el-table-column label="创建时间" align="center" prop="createTime" width="160">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.createTime) }}</span>
        </template>
      </el-table-column>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width" width="150">
        <template slot-scope="scope">
          <el-button size="mini" type="text" icon="el-icon-edit" @click="handleUpdate(scope.row)" v-hasPermi="['mall:distributor:edit']">修改</el-button>
          <el-button size="mini" type="text" icon="el-icon-delete" @click="handleDelete(scope.row)" v-hasPermi="['mall:distributor:remove']">删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <pagination v-show="total>0" :total="total" :page.sync="queryParams.pageNum" :limit.sync="queryParams.pageSize" @pagination="getList" />

    <el-dialog :title="title" :visible.sync="open" width="600px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-form-item label="会员" prop="memberId">
          <el-select v-model="form.memberId" placeholder="选择会员" filterable style="width:100%">
            <el-option v-for="item in memberOptions" :key="item.memberId" :label="memberLabel(item)" :value="item.memberId" />
          </el-select>
        </el-form-item>
        <el-row>
          <el-col :span="12">
            <el-form-item label="佣金比例" prop="commissionRate">
              <el-input-number v-model="form.commissionRate" :precision="2" :min="0.01" :max="1" :step="0.01" controls-position="right" style="width:100%" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="累计佣金" prop="totalCommission">
              <el-input-number v-model="form.totalCommission" :precision="2" :min="0" controls-position="right" style="width:100%" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-form-item label="状态" prop="status">
          <el-radio-group v-model="form.status">
            <el-radio v-for="dict in dict.type.sys_normal_disable" :key="dict.value" :label="dict.value">{{ dict.label }}</el-radio>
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
import { listDistributor, getDistributor, delDistributor, addDistributor, updateDistributor } from "@/api/mall/distributor"
import { listMember } from "@/api/mall/member"

export default {
  name: "MallDistributor",
  dicts: ['sys_normal_disable'],
  data() {
    return {
      loading: true,
      ids: [],
      single: true,
      multiple: true,
      showSearch: true,
      total: 0,
      distributorList: [],
      memberOptions: [],
      title: "",
      open: false,
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        memberId: undefined,
        nickname: undefined,
        status: undefined
      },
      form: {},
      rules: {
        memberId: [{ required: true, message: "请选择会员", trigger: "change" }],
        commissionRate: [{ required: true, message: "佣金比例不能为空", trigger: "blur" }]
      }
    }
  },
  created() {
    this.loadMemberOptions()
    this.getList()
  },
  methods: {
    loadMemberOptions() {
      listMember({ pageNum: 1, pageSize: 500 }).then(response => {
        this.memberOptions = response.rows
      })
    },
    memberLabel(item) {
      return item.nickname + " (" + item.phone + ")"
    },
    formatRate(rate) {
      if (rate == null) return ''
      return (rate * 100).toFixed(0) + '%'
    },
    getList() {
      this.loading = true
      listDistributor(this.queryParams).then(response => {
        this.distributorList = response.rows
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
        distributorId: undefined,
        memberId: undefined,
        commissionRate: 0.05,
        totalCommission: 0,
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
      this.ids = selection.map(item => item.distributorId)
      this.single = selection.length != 1
      this.multiple = !selection.length
    },
    handleAdd() {
      this.reset()
      this.open = true
      this.title = "添加分销员"
    },
    handleUpdate(row) {
      this.reset()
      const distributorId = row.distributorId || this.ids[0]
      getDistributor(distributorId).then(response => {
        this.form = response.data
        this.open = true
        this.title = "修改分销员"
      })
    },
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.distributorId != undefined) {
            updateDistributor(this.form).then(() => {
              this.$modal.msgSuccess("修改成功")
              this.open = false
              this.getList()
            })
          } else {
            addDistributor(this.form).then(() => {
              this.$modal.msgSuccess("新增成功")
              this.open = false
              this.getList()
            })
          }
        }
      })
    },
    handleDelete(row) {
      const distributorIds = row.distributorId || this.ids
      this.$modal.confirm('是否确认删除分销员编号为"' + distributorIds + '"的数据项？').then(function() {
        return delDistributor(distributorIds)
      }).then(() => {
        this.getList()
        this.$modal.msgSuccess("删除成功")
      }).catch(() => {})
    },
    handleExport() {
      this.download('mall/distributor/export', {
        ...this.queryParams
      }, `distributor_${new Date().getTime()}.xlsx`)
    }
  }
}
</script>
