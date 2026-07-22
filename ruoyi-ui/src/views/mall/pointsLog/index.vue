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
          <el-option label="增加" value="0" />
          <el-option label="减少" value="1" />
        </el-select>
      </el-form-item>
      <el-form-item label="来源类型" prop="sourceType">
        <el-select v-model="queryParams.sourceType" placeholder="来源类型" clearable>
          <el-option v-for="item in sourceTypeOptions" :key="item.value" :label="item.label" :value="item.value" />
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
        <el-button type="primary" plain icon="el-icon-plus" size="mini" @click="handleAdd" v-hasPermi="['mall:pointsLog:add']">新增</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="success" plain icon="el-icon-edit" size="mini" :disabled="single" @click="handleUpdate" v-hasPermi="['mall:pointsLog:edit']">修改</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="danger" plain icon="el-icon-delete" size="mini" :disabled="multiple" @click="handleDelete" v-hasPermi="['mall:pointsLog:remove']">删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="warning" plain icon="el-icon-download" size="mini" @click="handleExport" v-hasPermi="['mall:pointsLog:export']">导出</el-button>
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
          <el-tag v-if="scope.row.changeType === '0'" type="success">增加</el-tag>
          <el-tag v-else-if="scope.row.changeType === '1'" type="danger">减少</el-tag>
        </template>
      </el-table-column>
      <el-table-column label="变动积分" align="center" prop="changePoints" width="90" />
      <el-table-column label="变动前" align="center" prop="beforePoints" width="80" />
      <el-table-column label="变动后" align="center" prop="afterPoints" width="80" />
      <el-table-column label="来源类型" align="center" prop="sourceType" width="100">
        <template slot-scope="scope">
          <span>{{ sourceTypeLabel(scope.row.sourceType) }}</span>
        </template>
      </el-table-column>
      <el-table-column label="来源ID" align="center" prop="sourceId" width="80" />
      <el-table-column label="备注" align="center" prop="remark" min-width="120" :show-overflow-tooltip="true" />
      <el-table-column label="创建时间" align="center" prop="createTime" width="160">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.createTime) }}</span>
        </template>
      </el-table-column>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width" width="150">
        <template slot-scope="scope">
          <el-button size="mini" type="text" icon="el-icon-edit" @click="handleUpdate(scope.row)" v-hasPermi="['mall:pointsLog:edit']">修改</el-button>
          <el-button size="mini" type="text" icon="el-icon-delete" @click="handleDelete(scope.row)" v-hasPermi="['mall:pointsLog:remove']">删除</el-button>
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
            <el-radio label="0">增加</el-radio>
            <el-radio label="1">减少</el-radio>
          </el-radio-group>
        </el-form-item>
        <el-row>
          <el-col :span="12">
            <el-form-item label="变动积分" prop="changePoints">
              <el-input-number v-model="form.changePoints" :min="1" controls-position="right" style="width:100%" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="来源类型" prop="sourceType">
              <el-select v-model="form.sourceType" placeholder="来源类型" style="width:100%">
                <el-option v-for="item in sourceTypeOptions" :key="item.value" :label="item.label" :value="item.value" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="变动前积分" prop="beforePoints">
              <el-input-number v-model="form.beforePoints" :min="0" controls-position="right" style="width:100%" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="变动后积分" prop="afterPoints">
              <el-input-number v-model="form.afterPoints" :min="0" controls-position="right" style="width:100%" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="来源ID" prop="sourceId">
              <el-input-number v-model="form.sourceId" :min="0" controls-position="right" style="width:100%" />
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
import { listPointsLog, getPointsLog, delPointsLog, addPointsLog, updatePointsLog } from "@/api/mall/pointsLog"
import { listMember } from "@/api/mall/member"

export default {
  name: "MallPointsLog",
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
      sourceTypeOptions: [
        { value: "1", label: "订单" },
        { value: "2", label: "签到" },
        { value: "3", label: "管理员" },
        { value: "4", label: "兑换" },
        { value: "5", label: "退款" }
      ],
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        memberId: undefined,
        nickname: undefined,
        changeType: undefined,
        sourceType: undefined
      },
      form: {},
      rules: {
        memberId: [{ required: true, message: "请选择会员", trigger: "change" }],
        changeType: [{ required: true, message: "请选择变动类型", trigger: "change" }],
        changePoints: [{ required: true, message: "变动积分不能为空", trigger: "blur" }]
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
    sourceTypeLabel(value) {
      const item = this.sourceTypeOptions.find(opt => opt.value === value)
      return item ? item.label : value
    },
    getList() {
      this.loading = true
      listPointsLog(this.addDateRange(this.queryParams, this.dateRange)).then(response => {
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
        changePoints: 1,
        beforePoints: 0,
        afterPoints: 0,
        sourceType: "3",
        sourceId: 0,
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
      this.title = "添加积分流水"
    },
    handleUpdate(row) {
      this.reset()
      const logId = row.logId || this.ids[0]
      getPointsLog(logId).then(response => {
        this.form = response.data
        this.open = true
        this.title = "修改积分流水"
      })
    },
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.logId != undefined) {
            updatePointsLog(this.form).then(() => {
              this.$modal.msgSuccess("修改成功")
              this.open = false
              this.getList()
            })
          } else {
            addPointsLog(this.form).then(() => {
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
        return delPointsLog(logIds)
      }).then(() => {
        this.getList()
        this.$modal.msgSuccess("删除成功")
      }).catch(() => {})
    },
    handleExport() {
      this.download('mall/pointsLog/export', {
        ...this.addDateRange(this.queryParams, this.dateRange)
      }, `pointsLog_${new Date().getTime()}.xlsx`)
    }
  }
}
</script>
