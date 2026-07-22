<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="80px">
      <el-form-item label="关联商品" prop="productId">
        <el-select v-model="queryParams.productId" placeholder="选择商品" clearable filterable style="width:200px">
          <el-option v-for="item in productOptions" :key="item.productId" :label="item.productName" :value="item.productId" />
        </el-select>
      </el-form-item>
      <el-form-item label="会员ID" prop="memberId">
        <el-input v-model="queryParams.memberId" placeholder="会员ID" clearable @keyup.enter.native="handleQuery" />
      </el-form-item>
      <el-form-item label="状态" prop="status">
        <el-select v-model="queryParams.status" placeholder="显示状态" clearable>
          <el-option label="显示" value="0" />
          <el-option label="隐藏" value="1" />
        </el-select>
      </el-form-item>
      <el-form-item label="问题" prop="question">
        <el-input v-model="queryParams.question" placeholder="问题关键词" clearable @keyup.enter.native="handleQuery" />
      </el-form-item>
      <el-form-item>
        <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5">
        <el-button type="primary" plain icon="el-icon-plus" size="mini" @click="handleAdd" v-hasPermi="['mall:qa:add']">新增</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="success" plain icon="el-icon-edit" size="mini" :disabled="single" @click="handleUpdate" v-hasPermi="['mall:qa:edit']">修改</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="danger" plain icon="el-icon-delete" size="mini" :disabled="multiple" @click="handleDelete" v-hasPermi="['mall:qa:remove']">删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="warning" plain icon="el-icon-download" size="mini" @click="handleExport" v-hasPermi="['mall:qa:export']">导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="qaList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="问答ID" align="center" prop="qaId" width="80" />
      <el-table-column label="商品名称" align="center" prop="productName" min-width="140" :show-overflow-tooltip="true" />
      <el-table-column label="会员ID" align="center" prop="memberId" width="90" />
      <el-table-column label="问题" align="center" prop="question" min-width="180" :show-overflow-tooltip="true" />
      <el-table-column label="回答" align="center" prop="answer" min-width="180" :show-overflow-tooltip="true">
        <template slot-scope="scope">
          <span v-if="scope.row.answer">{{ scope.row.answer }}</span>
          <el-tag v-else type="warning" size="mini">待回复</el-tag>
        </template>
      </el-table-column>
      <el-table-column label="状态" align="center" prop="status" width="80">
        <template slot-scope="scope">
          <el-tag v-if="scope.row.status === '0'" type="success">显示</el-tag>
          <el-tag v-else type="info">隐藏</el-tag>
        </template>
      </el-table-column>
      <el-table-column label="创建时间" align="center" prop="createTime" width="160">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.createTime) }}</span>
        </template>
      </el-table-column>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width" width="180">
        <template slot-scope="scope">
          <el-button size="mini" type="text" icon="el-icon-chat-line-round" @click="handleReply(scope.row)" v-hasPermi="['mall:qa:edit']">回复</el-button>
          <el-button size="mini" type="text" icon="el-icon-edit" @click="handleUpdate(scope.row)" v-hasPermi="['mall:qa:edit']">修改</el-button>
          <el-button size="mini" type="text" icon="el-icon-delete" @click="handleDelete(scope.row)" v-hasPermi="['mall:qa:remove']">删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <pagination v-show="total>0" :total="total" :page.sync="queryParams.pageNum" :limit.sync="queryParams.pageSize" @pagination="getList" />

    <el-dialog :title="title" :visible.sync="open" width="650px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-form-item label="关联商品" prop="productId">
          <el-select v-model="form.productId" placeholder="选择商品" filterable style="width:100%">
            <el-option v-for="item in productOptions" :key="item.productId" :label="item.productName" :value="item.productId" />
          </el-select>
        </el-form-item>
        <el-form-item label="会员ID" prop="memberId">
          <el-input-number v-model="form.memberId" :min="0" controls-position="right" style="width:100%" />
        </el-form-item>
        <el-form-item label="问题" prop="question">
          <el-input v-model="form.question" type="textarea" :rows="3" placeholder="请输入问题" />
        </el-form-item>
        <el-form-item label="回答" prop="answer">
          <el-input v-model="form.answer" type="textarea" :rows="3" placeholder="请输入回答" />
        </el-form-item>
        <el-form-item label="状态" prop="status">
          <el-radio-group v-model="form.status">
            <el-radio label="0">显示</el-radio>
            <el-radio label="1">隐藏</el-radio>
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
import { listQa, getQa, delQa, addQa, updateQa } from "@/api/mall/qa"
import { listProduct } from "@/api/mall/product"

export default {
  name: "MallQa",
  data() {
    return {
      loading: true,
      ids: [],
      single: true,
      multiple: true,
      showSearch: true,
      total: 0,
      qaList: [],
      productOptions: [],
      title: "",
      open: false,
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        productId: undefined,
        memberId: undefined,
        status: undefined,
        question: undefined
      },
      form: {},
      rules: {
        productId: [{ required: true, message: "请选择关联商品", trigger: "change" }],
        question: [{ required: true, message: "问题不能为空", trigger: "blur" }]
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
      listQa(this.queryParams).then(response => {
        this.qaList = response.rows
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
        qaId: undefined,
        productId: undefined,
        memberId: 0,
        question: undefined,
        answer: undefined,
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
      this.ids = selection.map(item => item.qaId)
      this.single = selection.length != 1
      this.multiple = !selection.length
    },
    handleAdd() {
      this.reset()
      this.open = true
      this.title = "添加商品问答"
    },
    handleUpdate(row) {
      this.reset()
      const qaId = row.qaId || this.ids[0]
      getQa(qaId).then(response => {
        this.form = response.data
        this.open = true
        this.title = "修改商品问答"
      })
    },
    handleReply(row) {
      this.reset()
      getQa(row.qaId).then(response => {
        this.form = response.data
        this.open = true
        this.title = "回复问答"
      })
    },
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.qaId != undefined) {
            updateQa(this.form).then(() => {
              this.$modal.msgSuccess("保存成功")
              this.open = false
              this.getList()
            })
          } else {
            addQa(this.form).then(() => {
              this.$modal.msgSuccess("新增成功")
              this.open = false
              this.getList()
            })
          }
        }
      })
    },
    handleDelete(row) {
      const qaIds = row.qaId || this.ids
      this.$modal.confirm('是否确认删除问答编号为"' + qaIds + '"的数据项？').then(function() {
        return delQa(qaIds)
      }).then(() => {
        this.getList()
        this.$modal.msgSuccess("删除成功")
      }).catch(() => {})
    },
    handleExport() {
      this.download('mall/qa/export', {
        ...this.queryParams
      }, `qa_${new Date().getTime()}.xlsx`)
    }
  }
}
</script>
