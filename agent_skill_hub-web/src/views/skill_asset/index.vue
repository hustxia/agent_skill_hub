<template>
  <div class="app-container">
    <!-- <gen:begin key="vue-template"> -->
    <!-- 页头：一眼看清「我在哪个页面、这页能干什么」 -->
    <div class="page-head">
      <div class="page-head__main">
        <h2 class="page-title">技能资产</h2>
        <p class="page-desc">维护技能资产数据，可按条件筛选、编辑与导出</p>
      </div>
      <div class="page-head__meta">
        <span class="meta-pill">{{ total }} 条记录</span>
      </div>
    </div>
    <!-- 列表 -->
    <el-card shadow="never" class="table-card">
      <template #header><div class="card-header">
        <div class="card-title">
          <span class="title">技能资产</span>
          <span class="subtitle">共 {{ total }} 条</span>
        </div>
        <div class="card-actions">
          <el-button v-hasPermi="['agent_skill_hub_skill_asset:add']" type="primary" icon="Plus" size="small" @click="openDialog()">新增技能资产</el-button>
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
        <el-table-column prop="skillCode" label="技能编码" min-width="140" show-overflow-tooltip />
        <el-table-column prop="skillName" label="技能名称" min-width="140" show-overflow-tooltip />
        <el-table-column prop="categoryId" label="所属分类" width="110" align="right" show-overflow-tooltip />
        <el-table-column prop="summary" label="技能简介" min-width="140" show-overflow-tooltip />
        <el-table-column prop="description" label="技能详情" min-width="140" show-overflow-tooltip
          :formatter="(row) => richTextSummary(row.description)" />
        <el-table-column prop="author" label="作者" min-width="140" show-overflow-tooltip />
        <el-table-column prop="latestVersion" label="最新版本" min-width="140" show-overflow-tooltip />
        <el-table-column prop="license" label="开源协议" min-width="140" show-overflow-tooltip />
        <el-table-column prop="status" label="状态" min-width="130" show-overflow-tooltip
          :formatter="(row) => dictText('sys_status', row.status)" />
        <el-table-column prop="installCount" label="安装次数" width="110" align="right" show-overflow-tooltip />
        <el-table-column prop="callCount" label="调用次数" width="110" align="right" show-overflow-tooltip />
        <el-table-column prop="rating" label="综合评分" width="110" align="right" show-overflow-tooltip />
        <el-table-column prop="tags" label="标签" min-width="140" show-overflow-tooltip />
        <el-table-column prop="publishedAt" label="发布时间" width="170" align="center" show-overflow-tooltip />
        <el-table-column prop="updateTime" label="更新时间" width="170" align="center" />
        <el-table-column label="操作" width="216" fixed="right" align="center">
          <template #default="{ row }">
            <el-button type="text" @click="openDetail(row)">详情</el-button>
            <el-button v-hasPermi="['agent_skill_hub_skill_asset:edit']" type="text" @click="openDialog(row)">编辑</el-button>
            <el-button v-hasPermi="['agent_skill_hub_skill_asset:remove']" type="text" class="danger-btn" @click="handleDelete(row)">删除</el-button>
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
    <el-dialog :title="form.id ? '编辑技能资产' : '新增技能资产'" v-model="dialogVisible" width="760px" top="6vh" class="form-dialog">
      <el-form ref="form" :model="form" :rules="rules" label-width="96px">
        <el-row :gutter="20">
          <el-col :span="12">
        <el-form-item label="技能编码" prop="skillCode">
          <el-input v-model="form.skillCode" placeholder="请输入技能编码" />
        </el-form-item>
          </el-col>
          <el-col :span="12">
        <el-form-item label="技能名称" prop="skillName">
          <el-input v-model="form.skillName" placeholder="请输入技能名称" />
        </el-form-item>
          </el-col>
          <el-col :span="12">
        <el-form-item label="所属分类" prop="categoryId">
          <el-input-number v-model="form.categoryId" controls-position="right" style="width: 100%" />
        </el-form-item>
          </el-col>
          <el-col :span="12">
        <el-form-item label="技能简介" prop="summary">
          <el-input v-model="form.summary" placeholder="请输入技能简介" />
        </el-form-item>
          </el-col>
          <el-col :span="12">
        <el-form-item label="技能详情" prop="description">
          <rich-text-editor v-model="form.description" />
        </el-form-item>
          </el-col>
          <el-col :span="12">
        <el-form-item label="作者" prop="author">
          <el-input v-model="form.author" placeholder="请输入作者" />
        </el-form-item>
          </el-col>
          <el-col :span="12">
        <el-form-item label="最新版本" prop="latestVersion">
          <el-input v-model="form.latestVersion" placeholder="请输入最新版本" />
        </el-form-item>
          </el-col>
          <el-col :span="12">
        <el-form-item label="开源协议" prop="license">
          <el-input v-model="form.license" placeholder="请输入开源协议" />
        </el-form-item>
          </el-col>
          <el-col :span="12">
        <el-form-item label="状态" prop="status">
          <el-select v-model="form.status" placeholder="请选择状态" clearable style="width: 100%">
            <el-option v-for="d in dicts.sys_status || []" :key="d.value" :label="d.label" :value="d.value" />
          </el-select>
        </el-form-item>
          </el-col>
          <el-col :span="12">
        <el-form-item label="安装次数" prop="installCount">
          <el-input-number v-model="form.installCount" controls-position="right" style="width: 100%" />
        </el-form-item>
          </el-col>
          <el-col :span="12">
        <el-form-item label="调用次数" prop="callCount">
          <el-input-number v-model="form.callCount" controls-position="right" style="width: 100%" />
        </el-form-item>
          </el-col>
          <el-col :span="12">
        <el-form-item label="综合评分" prop="rating">
          <el-input-number v-model="form.rating" controls-position="right" style="width: 100%" />
        </el-form-item>
          </el-col>
          <el-col :span="12">
        <el-form-item label="标签" prop="tags">
          <el-input v-model="form.tags" placeholder="请输入标签" />
        </el-form-item>
          </el-col>
          <el-col :span="12">
        <el-form-item label="发布时间" prop="publishedAt">
          <el-date-picker v-model="form.publishedAt" type="datetime" value-format="yyyy-MM-dd HH:mm:ss" placeholder="请选择发布时间" style="width: 100%" />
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
    <el-drawer title="技能资产详情" v-model="detailVisible" size="420px">
      <div class="detail-body">
        <div class="detail-row">
          <span class="detail-label">技能编码</span>
          <span class="detail-value">{{ detail.skillCode }}</span>
        </div>
        <div class="detail-row">
          <span class="detail-label">技能名称</span>
          <span class="detail-value">{{ detail.skillName }}</span>
        </div>
        <div class="detail-row">
          <span class="detail-label">所属分类</span>
          <span class="detail-value">{{ detail.categoryId }}</span>
        </div>
        <div class="detail-row">
          <span class="detail-label">技能简介</span>
          <span class="detail-value">{{ detail.summary }}</span>
        </div>
        <div class="detail-row">
          <span class="detail-label">技能详情</span>
          <span class="detail-value" v-html="richTextHtml(detail.description)"></span>
        </div>
        <div class="detail-row">
          <span class="detail-label">作者</span>
          <span class="detail-value">{{ detail.author }}</span>
        </div>
        <div class="detail-row">
          <span class="detail-label">最新版本</span>
          <span class="detail-value">{{ detail.latestVersion }}</span>
        </div>
        <div class="detail-row">
          <span class="detail-label">开源协议</span>
          <span class="detail-value">{{ detail.license }}</span>
        </div>
        <div class="detail-row">
          <span class="detail-label">状态</span>
          <span class="detail-value">{{ dictText('sys_status', detail.status) }}</span>
        </div>
        <div class="detail-row">
          <span class="detail-label">安装次数</span>
          <span class="detail-value">{{ detail.installCount }}</span>
        </div>
        <div class="detail-row">
          <span class="detail-label">调用次数</span>
          <span class="detail-value">{{ detail.callCount }}</span>
        </div>
        <div class="detail-row">
          <span class="detail-label">综合评分</span>
          <span class="detail-value">{{ detail.rating }}</span>
        </div>
        <div class="detail-row">
          <span class="detail-label">标签</span>
          <span class="detail-value">{{ detail.tags }}</span>
        </div>
        <div class="detail-row">
          <span class="detail-label">发布时间</span>
          <span class="detail-value">{{ detail.publishedAt }}</span>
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
  getSkillAssetList,
  exportSkillAsset,
  createSkillAsset,
  updateSkillAsset,
  deleteSkillAsset
} from '@/api/skill_asset'
// 字典兜底、唯一性查重、导入失败明细下载都直接用通用 request，不依赖宿主是否提供专用 api 模块
import request from '@/utils/request'
// V9.5 §4.7 富文本列：页面里有 richtext 列才引入富文本编辑器
import RichTextEditor from '@/components/RichTextEditor.vue'

const defaultForm = () => ({
  id: undefined,
  skillCode: '',
  skillName: '',
  categoryId: undefined,
  summary: '',
  description: '',
  author: '',
  latestVersion: '',
  license: '',
  status: '',
  installCount: undefined,
  callCount: undefined,
  rating: undefined,
  tags: '',
  publishedAt: undefined,
})

export default {
  name: 'SkillAsset',
  components: { RichTextEditor },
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
      dicts: { sys_status: [] },
      rules: {
        skillCode: [{ max: 64, message: '技能编码长度不能超过64个字符', trigger: 'blur' }],
        skillName: [{ max: 128, message: '技能名称长度不能超过128个字符', trigger: 'blur' }],
        summary: [{ max: 512, message: '技能简介长度不能超过512个字符', trigger: 'blur' }],
        author: [{ max: 64, message: '作者长度不能超过64个字符', trigger: 'blur' }],
        latestVersion: [{ max: 32, message: '最新版本长度不能超过32个字符', trigger: 'blur' }],
        license: [{ max: 64, message: '开源协议长度不能超过64个字符', trigger: 'blur' }],
        tags: [{ max: 256, message: '标签长度不能超过256个字符', trigger: 'blur' }],
      },
      form: defaultForm()
      // <gen:end key="vue-data">
    }
  },
  created() {
    this.loadDicts()
    this.fetchList()
  },
  methods: {
    // <gen:begin key="vue-methods">
    // V9.5 §4.7 富文本：列表/摘要区取纯文本前 60 字（不渲染原始 HTML，防 XSS）；
    // 详情页渲染已净化 HTML（剥掉 script/iframe/事件属性/javascript: 链接）。
    richTextSummary(raw) {
      const text = this.richTextPlain(raw)
      return text.length > 60 ? text.slice(0, 60) + '…' : text
    },
    richTextPlain(raw) {
      if (!raw) return ''
      const div = document.createElement('div')
      div.innerHTML = String(raw)
      return (div.textContent || '').replace(/\s+/g, ' ').trim()
    },
    richTextHtml(raw) {
      if (!raw) return ''
      const box = document.createElement('div')
      box.innerHTML = String(raw)
      box.querySelectorAll('script,style,iframe,object,embed,link,meta').forEach(n => n.remove())
      box.querySelectorAll('*').forEach(n => {
        for (const a of Array.from(n.attributes)) {
          const nm = a.name.toLowerCase()
          if (nm.startsWith('on') || ((nm === 'href' || nm === 'src') && /^\s*javascript:/i.test(a.value))) {
            n.removeAttribute(a.name)
          }
        }
      })
      return box.innerHTML
    },
    async loadDicts() {
      const codes = ['sys_status']
      await Promise.all(codes.map(async code => {
        try {
          // 直接走通用 request，不依赖宿主工程是否提供 @/api/dict；
          // 宿主没有字典接口时这里会抛错，下面 catch 把选项降级为空数组，页面照常可用
          const res = await request({ url: '/api/demo/system/dict/data/type/' + code, method: 'get' })
          this.dicts[code] = (res && res.data) || []
        } catch (e) {
          this.dicts[code] = []
        }
      }))
    },
    dictText(code, value) {
      const hit = (this.dicts[code] || []).find(d => String(d.value) === String(value))
      return hit ? hit.label : (value === undefined || value === null ? '' : value)
    },
    async fetchList() {
      this.loading = true
      try {
        const res = await getSkillAssetList(this.query)
        // api 层 getSkillAssetList 以 toPageData 包装：data 里是 {list,total}，不是 MP 原始 {records,total}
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
    openDetail(row) {
      this.detail = row || {}
      this.detailVisible = true
    },
    openDialog(row) {
      this.form = row ? { ...defaultForm(), ...row } : defaultForm()
      this.dialogVisible = true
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
          await updateSkillAsset(this.form.id, this.form)
        } else {
          await createSkillAsset(this.form)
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
      this.$confirm(`确定删除该技能资产吗？`, '提示', { type: 'warning' })
        .then(async () => {
          await deleteSkillAsset(row.id)
          this.$message.success('删除成功')
          if (this.list.length === 1 && this.query.page > 1) this.query.page--
          this.fetchList()
        })
        .catch(() => {})
    },
    async handleExport() {
      try {
        const res = await exportSkillAsset(this.query)
        const blob = new Blob([res.data], { type: 'application/vnd.openxmlformats-officedocument.spreadsheetml.sheet' })
        const url = window.URL.createObjectURL(blob)
        const a = document.createElement('a')
        a.href = url
        a.download = '技能资产.xlsx'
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