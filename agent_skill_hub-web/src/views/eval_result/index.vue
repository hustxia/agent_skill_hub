<template>
  <div class="app-container">
    <!-- <gen:begin key="vue-template"> -->
    <!-- 页头：一眼看清「我在哪个页面、这页能干什么」 -->
    <div class="page-head">
      <div class="page-head__main">
        <h2 class="page-title">评测结果</h2>
        <p class="page-desc">维护评测结果数据，可按条件筛选、编辑与导出</p>
      </div>
      <div class="page-head__meta">
        <span class="meta-pill">{{ total }} 条记录</span>
      </div>
    </div>
    <!-- 列表 -->
    <el-card shadow="never" class="table-card">
      <template #header><div class="card-header">
        <div class="card-title">
          <span class="title">评测结果</span>
          <span class="subtitle">共 {{ total }} 条</span>
        </div>
        <div class="card-actions">
          <el-button v-hasPermi="['agent_skill_hub_eval_result:add']" type="primary" icon="Plus" size="small" @click="openDialog()">新增评测结果</el-button>
          <el-button icon="Download" size="small" @click="handleExport">导出</el-button>
        </div>
      </div></template>

      <el-table
        v-loading="loading"
        :data="list"
        class="data-table"
        stripe
        header-cell-class-name="table-head-cell"
        empty-text="暂无数据"
      >
        <el-table-column prop="taskId" label="任务" min-width="110" show-overflow-tooltip
          :formatter="(row) => refText('taskId', row.taskId)" />
        <el-table-column prop="caseId" label="用例" min-width="110" show-overflow-tooltip
          :formatter="(row) => refText('caseId', row.caseId)" />
        <el-table-column prop="outputText" label="实际输出" min-width="220" show-overflow-tooltip />
        <el-table-column prop="score" label="得分" width="110" align="right" show-overflow-tooltip />
        <el-table-column prop="passed" label="是否通过" width="110" align="right" show-overflow-tooltip />
        <el-table-column prop="latencyMs" label="耗时毫秒" width="110" align="right" show-overflow-tooltip />
        <el-table-column prop="errorMsg" label="错误信息" min-width="140" show-overflow-tooltip />
        <el-table-column prop="updateTime" label="更新时间" width="170" align="center" />
        <el-table-column label="操作" width="216" fixed="right" align="center">
          <template #default="{ row }">
            <el-button type="text" @click="openDetail(row)">详情</el-button>
            <el-button v-hasPermi="['agent_skill_hub_eval_result:edit']" type="text" @click="openDialog(row)">编辑</el-button>
            <el-button v-hasPermi="['agent_skill_hub_eval_result:remove']" type="text" class="danger-btn" @click="handleDelete(row)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>

      <el-pagination
        class="pagination"
        background
        layout="total, sizes, prev, pager, next, jumper"
        :total="total"
        :page-sizes="[10, 20, 50]"
        :page-size="query.size"
        v-model:current-page="query.page"
        @size-change="handleSizeChange"
        @current-change="fetchList"
      />
    </el-card>

    <!-- 新增/编辑弹窗 -->
    <el-dialog :title="form.id ? '编辑评测结果' : '新增评测结果'" v-model="dialogVisible" width="760px" top="6vh" class="form-dialog">
      <el-form ref="form" :model="form" :rules="rules" label-width="96px">
        <el-row :gutter="20">
          <el-col :span="12">
        <el-form-item label="任务" prop="taskId">
          <el-select v-model="form.taskId" filterable remote clearable placeholder="输入关键字搜索任务"
            :remote-method="kw => searchRef('taskId', 'eval_task', 'task_name', kw)"
            :loading="refLoading['taskId']" style="width: 100%">
            <el-option v-for="o in refOptions['taskId'] || []" :key="o.id" :label="o.label" :value="o.id" />
          </el-select>
        </el-form-item>
          </el-col>
          <el-col :span="12">
        <el-form-item label="用例" prop="caseId">
          <el-select v-model="form.caseId" filterable remote clearable placeholder="输入关键字搜索用例"
            :remote-method="kw => searchRef('caseId', 'eval_case', 'input_text', kw)"
            :loading="refLoading['caseId']" style="width: 100%">
            <el-option v-for="o in refOptions['caseId'] || []" :key="o.id" :label="o.label" :value="o.id" />
          </el-select>
        </el-form-item>
          </el-col>
          <el-col :span="12">
        <el-form-item label="实际输出" prop="outputText">
          <el-input v-model="form.outputText" type="textarea" :rows="3" placeholder="请输入实际输出" />
        </el-form-item>
          </el-col>
          <el-col :span="12">
        <el-form-item label="得分" prop="score">
          <el-input-number v-model="form.score" controls-position="right" style="width: 100%" />
        </el-form-item>
          </el-col>
          <el-col :span="12">
        <el-form-item label="是否通过" prop="passed">
          <el-input-number v-model="form.passed" controls-position="right" style="width: 100%" />
        </el-form-item>
          </el-col>
          <el-col :span="12">
        <el-form-item label="耗时毫秒" prop="latencyMs">
          <el-input-number v-model="form.latencyMs" controls-position="right" style="width: 100%" />
        </el-form-item>
          </el-col>
          <el-col :span="12">
        <el-form-item label="错误信息" prop="errorMsg">
          <el-input v-model="form.errorMsg" placeholder="请输入错误信息" />
        </el-form-item>
          </el-col>
        </el-row>
      </el-form>


      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" :loading="submitting" @click="submitForm">确定</el-button>
      </template>
    </el-dialog>

    <!-- 详情抽屉（只读）。主子表：宽抽屉 + el-tabs，tab1 主表字段，tab2..N 每张明细一张只读表；
         数据复用 /with-children 一次拉全，不逐 tab 发请求 -->
    <el-drawer title="评测结果详情" v-model="detailVisible" size="420px">
      <div class="detail-body">
        <div class="detail-row">
          <span class="detail-label">任务</span>
          <span class="detail-value">{{ refText('taskId', detail.taskId) }}</span>
        </div>
        <div class="detail-row">
          <span class="detail-label">用例</span>
          <span class="detail-value">{{ refText('caseId', detail.caseId) }}</span>
        </div>
        <div class="detail-row">
          <span class="detail-label">实际输出</span>
          <span class="detail-value">{{ detail.outputText }}</span>
        </div>
        <div class="detail-row">
          <span class="detail-label">得分</span>
          <span class="detail-value">{{ detail.score }}</span>
        </div>
        <div class="detail-row">
          <span class="detail-label">是否通过</span>
          <span class="detail-value">{{ detail.passed }}</span>
        </div>
        <div class="detail-row">
          <span class="detail-label">耗时毫秒</span>
          <span class="detail-value">{{ detail.latencyMs }}</span>
        </div>
        <div class="detail-row">
          <span class="detail-label">错误信息</span>
          <span class="detail-value">{{ detail.errorMsg }}</span>
        </div>
        <div class="detail-row">
          <span class="detail-label">创建时间</span>
          <span class="detail-value">{{ detail.createTime }}</span>
        </div>
        <div class="detail-row">
          <span class="detail-label">更新时间</span>
          <span class="detail-value">{{ detail.updateTime }}</span>
        </div>
      </div>
    </el-drawer>

    <!-- <gen:end key="vue-template"> -->
  </div>
</template>

<script>
import {
  getEvalResultList,
  getEvalResultOptions,
  exportEvalResult,
  createEvalResult,
  updateEvalResult,
  deleteEvalResult
} from '@/api/eval_result'

const defaultForm = () => ({
  id: undefined,
  taskId: undefined,
  caseId: undefined,
  outputText: '',
  score: undefined,
  passed: undefined,
  latencyMs: undefined,
  errorMsg: '',
})

export default {
  name: 'EvalResult',
  data() {
    return {
      // <gen:begin key="vue-data">
      loading: false,
      list: [],
      total: 0,
      query: { page: 1, size: 10 },
      dialogVisible: false,
      submitting: false,
      detailVisible: false,
      detail: {},
      refOptions: {},
      refLoading: {},
      // 列表/详情里把 xxxId 显示成名称用的字典：{ 字段名: { id: label } }
      refLabels: {},
      rules: {
        errorMsg: [{ max: 512, message: '错误信息长度不能超过512个字符', trigger: 'blur' }],
      },
      form: defaultForm()
      // <gen:end key="vue-data">
    }
  },
  created() {
    this.loadRefLabels()
    this.fetchList()
  },
  methods: {
    // <gen:begin key="vue-methods">
    async fetchList() {
      this.loading = true
      try {
        const res = await getEvalResultList(this.query)
        // api 层 getEvalResultList 以 toPageData 包装：data 里是 {list,total}，不是 MP 原始 {records,total}
        this.list = res.data.list || res.data.records || []
        this.total = res.data.total || 0
      } catch (e) {
        this.list = []
        this.total = 0
      } finally {
        this.loading = false
      }
    },
    handleSearch() {
      this.query.page = 1
      this.fetchList()
    },
    handleReset() {
      this.query = { page: 1, size: this.query.size }
      this.fetchList()
    },
    handleSizeChange(size) {
      this.query.size = size
      this.query.page = 1
      this.fetchList()
    },
    async searchRef(field, refTable, label, keyword) {
      this.refLoading[field] = true
      try {
        const res = await getEvalResultOptions(refTable, label, keyword)
        this.refOptions[field] = res.data || []
      } catch (e) {
        this.refOptions[field] = []
      } finally {
        this.refLoading[field] = false
      }
    },
    initRefs() {
      this.searchRef('taskId', 'eval_task', 'task_name', '')
      this.searchRef('caseId', 'eval_case', 'input_text', '')
    },
    /**
     * 列表里的 xxxId 显示成名称。
     * 关联表通常是字典/客户/产品这类小表，一次性拉成 { id: 名称 } 比逐行查省得多；
     * 拉不到就退回显示原始 ID，页面不会因为关联表没权限/没数据而白屏。
     */
    loadRefLabels() {
      this.fetchRefLabels('taskId', 'eval_task', 'task_name')
      this.fetchRefLabels('caseId', 'eval_case', 'input_text')
    },
    async fetchRefLabels(field, refTable, label) {
      try {
        const res = await getEvalResultOptions(refTable, label, '')
        const map = {}
        ;(res.data || []).forEach(o => { map[String(o.id)] = o.label })
        this.refLabels[field] = map
      } catch (e) {
        this.refLabels[field] = {}
      }
    },
    /**
     * 把 xxxId 显示成名称：主表列与子表明细列都会用到，定义跟随 hasRefHelper
     * （主表无引用列但子表外键有引用时也必须存在，否则明细行渲染崩溃）。
     */
    refText(field, id) {
      if (id === null || id === undefined || id === '') {
        return ''
      }
      const map = this.refLabels[field]
      return (map && map[String(id)]) || id
    },
    openDetail(row) {
      this.detail = row || {}
      this.detailVisible = true
    },
    openDialog(row) {
      this.form = row ? { ...defaultForm(), ...row } : defaultForm()
      this.dialogVisible = true
      this.initRefs()
      this.$nextTick(() => {
        if (this.$refs.form) this.$refs.form.clearValidate()
      })
    },
    async submitForm() {
      const valid = await this.$refs.form.validate().catch(() => false)
      if (!valid) return
      this.submitting = true
      try {
        if (this.form.id) {
          await updateEvalResult(this.form.id, this.form)
        } else {
          await createEvalResult(this.form)
        }
        this.$message.success(this.form.id ? '更新成功' : '创建成功')
        this.dialogVisible = false
        this.fetchList()
      } catch (e) {
        // 拦截器已提示；V9.17 唯一冲突(400)时按 data.field 把红字落到对应表单项，弹窗不关
        
      } finally {
        this.submitting = false
      }
    },
    handleDelete(row) {
      this.$confirm(`确定删除该评测结果吗？`, '提示', { type: 'warning' })
        .then(async () => {
          await deleteEvalResult(row.id)
          this.$message.success('删除成功')
          if (this.list.length === 1 && this.query.page > 1) this.query.page--
          this.fetchList()
        })
        .catch(() => {})
    },
    async handleExport() {
      try {
        const res = await exportEvalResult(this.query)
        const blob = new Blob([res.data], { type: 'application/vnd.openxmlformats-officedocument.spreadsheetml.sheet' })
        const url = window.URL.createObjectURL(blob)
        const a = document.createElement('a')
        a.href = url
        a.download = '评测结果.xlsx'
        a.click()
        window.URL.revokeObjectURL(url)
      } catch (e) { /* 拦截器已提示 */ }
    }
    // <gen:end key="vue-methods">
    // ===== 以下为手写区：自定义方法写在这里，重新生成不会被覆盖 =====
  }
}
</script>

<style scoped>
/* <gen:begin key="vue-style"> */
/* ===== 语义变量：全局 :global(:root) 兜底 teleport 弹窗，组件根再定义一次保证 scoped 生效 ===== */
:global(:root){
  --app-text: #1f2d50;
  --app-text-secondary: #7c87a3;
  --app-text-placeholder: #9fa8bd;
  --app-primary: #3d6df5;
  --app-primary-soft: #ecf0fe;
  --app-border: #e9eef8;
  --app-bg-hover: #f5f8fe;
  --app-danger: #d64545;
  --app-success: #0f9d58;
  --app-warn: #d98a16;
  --app-mono: ui-monospace, SFMono-Regular, Menlo, Consolas, monospace;
}

.app-container {
  padding: 0;
  background: transparent;

  --app-text: #1f2d50;
  --app-text-secondary: #7c87a3;
  --app-text-placeholder: #9fa8bd;
  --app-primary: #3d6df5;
  --app-primary-soft: #ecf0fe;
  --app-border: #e9eef8;
  --app-bg-hover: #f5f8fe;
  --app-danger: #d64545;
  --app-success: #0f9d58;
  --app-warn: #d98a16;
  --app-mono: ui-monospace, SFMono-Regular, Menlo, Consolas, monospace;
}

/* ===== 页头 ===== */
.page-head {
  display: flex;
  align-items: flex-start;
  justify-content: space-between;
  gap: 16px;
  margin-bottom: 14px;
  padding-bottom: 12px;
  border-bottom: 1px solid var(--app-border);
}

.page-title {
  margin: 0;
  font-size: 21px;
  font-weight: 700;
  color: var(--app-text);
  letter-spacing: 0.2px;
}

.page-desc {
  margin: 6px 0 0;
  font-size: 12px;
  color: var(--app-text-secondary);
}

.page-head__meta {
  display: flex;
  align-items: center;
  gap: 8px;
  padding-top: 4px;
}

.meta-pill {
  padding: 3px 10px;
  border: 1px solid var(--app-border);
  border-radius: 4px;
  background: transparent;
  color: var(--app-primary);
  font-family: var(--app-mono);
  font-size: 12px;
  font-weight: 500;
}

/* ===== 卡片：去阴影，1px 边框建层级 ===== */
.filter-card,
.table-card {
  border: 1px solid var(--app-border);
  border-radius: 6px;
  box-shadow: none;
}

.filter-card {
  margin-bottom: 14px;
}

.filter-card :deep(.el-card__body) {
  padding: 16px 18px 2px;
}

.filter-card :deep(.el-form-item) {
  margin-right: 16px;
  margin-bottom: 14px;
}

.filter-card :deep(.el-form-item__label) {
  color: var(--app-text-secondary);
  font-size: 13px;
}

.table-card :deep(.el-card__header) {
  padding: 12px 18px;
  border-bottom: 1px solid var(--app-border);
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.card-title {
  display: flex;
  align-items: baseline;
}

.card-title .title {
  font-size: 15px;
  font-weight: 700;
  color: var(--app-text);
}

.card-title .subtitle {
  margin-left: 10px;
  font-size: 12px;
  color: var(--app-text-placeholder);
}

.card-actions :deep(.el-button + .el-button) {
  margin-left: 8px;
}

/* ===== 表格 ===== */
.data-table :deep(.table-head-cell) {
  background: var(--app-bg-hover) !important;
  color: var(--app-text-secondary);
  font-weight: 600;
}

.data-table :deep(td) {
  padding: 10px 0;
}

.data-table :deep(.el-table__row:hover > td) {
  background: var(--app-bg-hover);
}

/* 状态标签：色点 + 文字 + 边框三重编码，色点跟随 currentColor */
.data-table :deep(.el-tag) {
  border-radius: 3px;
  border: 1px solid currentColor;
}

.data-table :deep(.el-tag::before) {
  content: '';
  display: inline-block;
  width: 6px;
  height: 6px;
  margin-right: 5px;
  border-radius: 50%;
  background: currentColor;
  vertical-align: 1px;
}

/* 数据列等宽：ID/数字/日期 */
.data-table :deep(.cell) {
  font-variant-numeric: tabular-nums;
}

.data-table :deep(.el-button--text) {
  padding: 3px 6px;
  color: var(--app-primary);
  font-weight: 400;
}

/* ===== 分页：细边框，选中态实心 ===== */
.pagination {
  margin-top: 16px;
  text-align: right;
}

.pagination :deep(.el-pager li) {
  border: 1px solid var(--app-border);
  border-radius: 4px;
  font-family: var(--app-mono);
}

.pagination :deep(.el-pager li.is-active) {
  border-color: var(--app-primary);
  color: var(--app-primary);
}

.danger-btn {
  color: var(--app-danger);
}

/* ===== 子表 / 详情 / 导入 ===== */
.child-bar {
  display: flex;
  align-items: center;
  gap: 12px;
  margin-bottom: 8px;
}

.child-tip {
  color: var(--app-text-placeholder);
  font-size: 12px;
}

.import-summary {
  margin-bottom: 8px;
}

.import-tpl-tip {
  margin-bottom: 10px;
  padding: 8px 12px;
  background: var(--app-bg-hover);
  border: 1px solid var(--app-border);
  border-radius: 4px;
  font-size: 12px;
  line-height: 1.7;
  color: var(--app-text-secondary);
}

.import-summary .ok {
  color: var(--app-success);
}

.import-summary .bad {
  color: var(--app-danger);
}

.import-fail-box {
  max-height: 200px;
  overflow: auto;
  padding: 8px;
  background: var(--app-bg-hover);
  border: 1px solid var(--app-border);
  border-radius: 4px;
}

.import-fail-head {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 4px;
  font-weight: 600;
}

.import-fail {
  color: var(--app-danger);
  font-size: 12px;
  line-height: 20px;
}

.import-fail-more {
  color: var(--app-text-placeholder);
  font-size: 12px;
}

.child-table {
  margin-bottom: 8px;
}

.detail-body {
  padding: 0 20px;
}

.detail-row {
  display: flex;
  padding: 8px 0;
  border-bottom: 1px solid var(--app-border);
  font-size: 13px;
}

.detail-label {
  width: 110px;
  color: var(--app-text-secondary);
  flex-shrink: 0;
}

.detail-value {
  color: var(--app-text);
  word-break: break-all;
}

.import-result {
  margin-top: 12px;
  font-size: 13px;
}

</style>
<!-- <gen:end key="vue-style"> -->