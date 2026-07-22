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
      <el-form-item label="留言类型" prop="msgType">
        <el-select v-model="queryParams.msgType" placeholder="留言类型" clearable>
          <el-option v-for="item in msgTypeOptions" :key="item.value" :label="item.label" :value="item.value" />
        </el-select>
      </el-form-item>
      <el-form-item label="标题" prop="title">
        <el-input v-model="queryParams.title" placeholder="留言标题" clearable @keyup.enter.native="handleQuery" />
      </el-form-item>
      <el-form-item label="状态" prop="status">
        <el-select v-model="queryParams.status" placeholder="回复状态" clearable>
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
        <el-button type="primary" plain icon="el-icon-plus" size="mini" @click="handleAdd" v-hasPermi="['mall:message:add']">新增</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="success" plain icon="el-icon-edit" size="mini" :disabled="single" @click="handleUpdate" v-hasPermi="['mall:message:edit']">修改</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="danger" plain icon="el-icon-delete" size="mini" :disabled="multiple" @click="handleDelete" v-hasPermi="['mall:message:remove']">删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="warning" plain icon="el-icon-download" size="mini" @click="handleExport" v-hasPermi="['mall:message:export']">导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="messageList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="留言ID" align="center" prop="messageId" width="80" />
      <el-table-column label="会员昵称" align="center" prop="nickname" width="100" />
      <el-table-column label="手机号" align="center" prop="phone" width="120" />
      <el-table-column label="类型" align="center" prop="msgType" width="80">
        <template slot-scope="scope">
          <el-tag v-if="scope.row.msgType === '1'" type="danger">投诉</el-tag>
          <el-tag v-else-if="scope.row.msgType === '2'" type="primary">咨询</el-tag>
        </template>
      </el-table-column>
      <el-table-column label="标题" align="center" prop="title" min-width="120" :show-overflow-tooltip="true" />
      <el-table-column label="留言内容" align="center" prop="content" min-width="160" :show-overflow-tooltip="true" />
      <el-table-column label="关联商品" align="center" prop="productName" min-width="120" :show-overflow-tooltip="true" />
      <el-table-column label="状态" align="center" prop="status" width="90">
        <template slot-scope="scope">
          <el-tag v-if="scope.row.status === '0'" type="warning">待回复</el-tag>
          <el-tag v-else-if="scope.row.status === '1'" type="success">已回复</el-tag>
        </template>
      </el-table-column>
      <el-table-column label="创建时间" align="center" prop="createTime" width="160">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.createTime) }}</span>
        </template>
      </el-table-column>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width" width="150">
        <template slot-scope="scope">
          <el-button size="mini" type="text" icon="el-icon-edit" @click="handleUpdate(scope.row)" v-hasPermi="['mall:message:edit']">回复</el-button>
          <el-button size="mini" type="text" icon="el-icon-delete" @click="handleDelete(scope.row)" v-hasPermi="['mall:message:remove']">删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <pagination v-show="total>0" :total="total" :page.sync="queryParams.pageNum" :limit.sync="queryParams.pageSize" @pagination="getList" />

    <el-dialog :title="title" :visible.sync="open" width="720px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-row>
          <el-col :span="12">
            <el-form-item label="会员" prop="memberId">
              <el-select v-model="form.memberId" placeholder="选择会员" filterable style="width:100%">
                <el-option v-for="item in memberOptions" :key="item.memberId" :label="memberLabel(item)" :value="item.memberId" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="留言类型" prop="msgType">
              <el-select v-model="form.msgType" placeholder="留言类型" style="width:100%">
                <el-option v-for="item in msgTypeOptions" :key="item.value" :label="item.label" :value="item.value" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="标题" prop="title">
              <el-input v-model="form.title" placeholder="请输入留言标题" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="留言内容" prop="content">
              <el-input v-model="form.content" type="textarea" :rows="3" placeholder="请输入留言内容" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="关联商品" prop="productId">
              <el-select v-model="form.productId" placeholder="可选关联商品" clearable filterable style="width:100%">
                <el-option v-for="item in productOptions" :key="item.productId" :label="productLabel(item)" :value="item.productId" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="回复内容" prop="replyContent">
              <el-input v-model="form.replyContent" type="textarea" :rows="3" placeholder="填写回复后状态自动变为已回复" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="状态" prop="status">
              <el-select v-model="form.status" placeholder="回复状态" style="width:100%">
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
import { listMessage, getMessage, delMessage, addMessage, updateMessage } from "@/api/mall/message"
import { listMember } from "@/api/mall/member"
import { listProduct } from "@/api/mall/product"

export default {
  name: "MallMessage",
  data() {
    return {
      loading: true,
      ids: [],
      single: true,
      multiple: true,
      showSearch: true,
      total: 0,
      messageList: [],
      memberOptions: [],
      productOptions: [],
      dateRange: [],
      title: "",
      open: false,
      msgTypeOptions: [
        { value: "1", label: "投诉" },
        { value: "2", label: "咨询" }
      ],
      statusOptions: [
        { value: "0", label: "待回复" },
        { value: "1", label: "已回复" }
      ],
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        memberId: undefined,
        nickname: undefined,
        msgType: undefined,
        title: undefined,
        status: undefined
      },
      form: {},
      rules: {
        memberId: [{ required: true, message: "请选择会员", trigger: "change" }],
        msgType: [{ required: true, message: "请选择留言类型", trigger: "change" }],
        title: [{ required: true, message: "标题不能为空", trigger: "blur" }],
        content: [{ required: true, message: "留言内容不能为空", trigger: "blur" }]
      }
    }
  },
  created() {
    this.loadMemberOptions()
    this.loadProductOptions()
    this.getList()
  },
  methods: {
    loadMemberOptions() {
      listMember({ pageNum: 1, pageSize: 500 }).then(response => {
        this.memberOptions = response.rows
      })
    },
    loadProductOptions() {
      listProduct({ pageNum: 1, pageSize: 500 }).then(response => {
        this.productOptions = response.rows
      })
    },
    memberLabel(item) {
      return item.nickname + " (" + item.phone + ")"
    },
    productLabel(item) {
      return item.productName + " (ID:" + item.productId + ")"
    },
    getList() {
      this.loading = true
      listMessage(this.addDateRange(this.queryParams, this.dateRange)).then(response => {
        this.messageList = response.rows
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
        messageId: undefined,
        memberId: undefined,
        msgType: "2",
        title: undefined,
        content: undefined,
        replyContent: "",
        status: "0",
        productId: undefined,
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
      this.ids = selection.map(item => item.messageId)
      this.single = selection.length != 1
      this.multiple = !selection.length
    },
    handleAdd() {
      this.reset()
      this.open = true
      this.title = "添加客服留言"
    },
    handleUpdate(row) {
      this.reset()
      const messageId = row.messageId || this.ids[0]
      getMessage(messageId).then(response => {
        this.form = response.data
        this.open = true
        this.title = "回复客服留言"
      })
    },
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.replyContent) {
            this.form.status = "1"
          }
          if (this.form.messageId != undefined) {
            updateMessage(this.form).then(() => {
              this.$modal.msgSuccess("修改成功")
              this.open = false
              this.getList()
            })
          } else {
            addMessage(this.form).then(() => {
              this.$modal.msgSuccess("新增成功")
              this.open = false
              this.getList()
            })
          }
        }
      })
    },
    handleDelete(row) {
      const messageIds = row.messageId || this.ids
      this.$modal.confirm('是否确认删除留言编号为"' + messageIds + '"的数据项？').then(function() {
        return delMessage(messageIds)
      }).then(() => {
        this.getList()
        this.$modal.msgSuccess("删除成功")
      }).catch(() => {})
    },
    handleExport() {
      this.download('mall/message/export', {
        ...this.addDateRange(this.queryParams, this.dateRange)
      }, `message_${new Date().getTime()}.xlsx`)
    }
  }
}
</script>
