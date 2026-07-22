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
      <el-form-item label="变动类型" prop="changeType">
        <el-select v-model="queryParams.changeType" placeholder="变动类型" clearable>
          <el-option v-for="item in changeTypeOptions" :key="item.value" :label="item.label" :value="item.value" />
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
        <el-button type="primary" plain icon="el-icon-plus" size="mini" @click="handleAdd" v-hasPermi="['mall:balanceLog:add']">新增</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="success" plain icon="el-icon-edit" size="mini" :disabled="single" @click="handleUpdate" v-hasPermi="['mall:balanceLog:edit']">修改</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="danger" plain icon="el-icon-delete" size="mini" :disabled="multiple" @click="handleDelete" v-hasPermi="['mall:balanceLog:remove']">删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="warning" plain icon="el-icon-download" size="mini" @click="handleExport" v-hasPermi="['mall:balanceLog:export']">导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="logList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="流水ID" align="center" prop="logId" width="80" />
      <el-table-column label="会员昵称" align="center" prop="nickname" width="100" />
      <el-table-column label="手机号" align="center" prop="phone" width="120" />
      <el-table-column label="变动类型" align="center" prop="changeType" width="90">
        <template slot-scope="scope">
          <el-tag v-if="scope.row.changeType === '0'" type="success">充值</el-tag>
          <el-tag v-else-if="scope.row.changeType === '1'" type="danger">消费</el-tag>
          <el-tag v-else-if="scope.row.changeType === '2'" type="warning">退款</el-tag>
        </template>
      </el-table-column>
      <el-table-column label="变动金额" align="center" prop="changeAmount" width="100" />
      <el-table-column label="变动前" align="center" prop="beforeBalance" width="90" />
      <el-table-column label="变动后" align="center" prop="afterBalance" width="90" />
      <el-table-column label="备注" align="center" prop="remark" min-width="120" :show-overflow-tooltip="true" />
      <el-table-column label="创建时间" align="center" prop="createTime" width="160">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.createTime) }}</span>
        </template>
      </el-table-column>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width" width="150">
        <template slot-scope="scope">
          <el-button size="mini" type="text" icon="el-icon-edit" @click="handleUpdate(scope.row)" v-hasPermi="['mall:balanceLog:edit']">修改</el-button>
          <el-button size="mini" type="text" icon="el-icon-delete" @click="handleDelete(scope.row)" v-hasPermi="['mall:balanceLog:remove']">删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <pagination v-show="total>0" :total="total" :page.sync="queryParams.pageNum" :limit.sync="queryParams.pageSize" @pagination="getList" />

    <el-dialog :title="title" :visible.sync="open" width="620px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-form-item label="会员" prop="memberId">
          <el-select v-model="form.memberId" placeholder="选择会员" filterable style="width:100%">
            <el-option v-for="item in memberOptions" :key="item.memberId" :label="memberLabel(item)" :value="item.memberId" />
          </el-select>
        </el-form-item>
        <el-form-item label="变动类型" prop="changeType">
          <el-radio-group v-model="form.changeType">
            <el-radio v-for="item in changeTypeOptions" :key="item.value" :label="item.value">{{ item.label }}</el-radio>
          </el-radio-group>
        </el-form-item>
        <el-row>
          <el-col :span="12">
            <el-form-item label="变动金额" prop="changeAmount">
              <el-input-number v-model="form.changeAmount" :precision="2" :min="0.01" controls-position="right" style="width:100%" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="变动前余额" prop="beforeBalance">
              <el-input-number v-model="form.beforeBalance" :precision="2" :min="0" controls-position="right" style="width:100%" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="变动后余额" prop="afterBalance">
              <el-input-number v-model="form.afterBalance" :precision="2" :min="0" controls-position="right" style="width:100%" />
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
import { listBalanceLog, getBalanceLog, delBalanceLog, addBalanceLog, updateBalanceLog } from "@/api/mall/balanceLog"
import { listMember } from "@/api/mall/member"

export default {
  name: "MallBalanceLog",
  data() {
    return {
      loading: true,
      ids: [],
      single: true,
      multiple: true,
      showSearch: true,
      total: 0,
      logList: [],
      memberOptions: [],
      dateRange: [],
      title: "",
      open: false,
      changeTypeOptions: [
        { value: "0", label: "充值" },
        { value: "1", label: "消费" },
        { value: "2", label: "退款" }
      ],
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        memberId: undefined,
        nickname: undefined,
        changeType: undefined
      },
      form: {},
      rules: {
        memberId: [{ required: true, message: "请选择会员", trigger: "change" }],
        changeType: [{ required: true, message: "请选择变动类型", trigger: "change" }],
        changeAmount: [{ required: true, message: "变动金额不能为空", trigger: "blur" }]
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
    getList() {
      this.loading = true
      listBalanceLog(this.addDateRange(this.queryParams, this.dateRange)).then(response => {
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
        memberId: undefined,
        changeType: "0",
        changeAmount: 0,
        beforeBalance: 0,
        afterBalance: 0,
        remark: undefined
      }
      this.resetForm("form")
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
      this.ids = selection.map(item => item.logId)
      this.single = selection.length != 1
      this.multiple = !selection.length
    },
    handleAdd() {
      this.reset()
      this.open = true
      this.title = "添加余额流水"
    },
    handleUpdate(row) {
      this.reset()
      const logId = row.logId || this.ids[0]
      getBalanceLog(logId).then(response => {
        this.form = response.data
        this.open = true
        this.title = "修改余额流水"
      })
    },
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.logId != undefined) {
            updateBalanceLog(this.form).then(() => {
              this.$modal.msgSuccess("修改成功")
              this.open = false
              this.getList()
            })
          } else {
            addBalanceLog(this.form).then(() => {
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
      this.$modal.confirm('是否确认删除流水编号为"' + logIds + '"的数据项？').then(function() {
        return delBalanceLog(logIds)
      }).then(() => {
        this.getList()
        this.$modal.msgSuccess("删除成功")
      }).catch(() => {})
    },
    handleExport() {
      this.download('mall/balanceLog/export', {
        ...this.addDateRange(this.queryParams, this.dateRange)
      }, `balanceLog_${new Date().getTime()}.xlsx`)
    }
  }
}
</script>
