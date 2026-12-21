<template>
  <div class="dash">
    <div class="hero">
      <div class="hero-main">
        <div class="hero-kicker">OVERVIEW</div>
        <h1 class="hero-title">技能管理平台 · 运营总览</h1>
        <p class="hero-sub">AI Agent 技能资产、提示词、评测、编排与调用的统一工作台</p>
      </div>
      <div class="hero-side">
        <span class="hero-date">{{ today }}</span>
        <el-button type="primary" size="small" :loading="loading" @click="loadAll">刷新数据</el-button>
      </div>
    </div>

    <div class="kpi-row">
      <div class="kpi-card" v-for="k in kpis" :key="k.label" @click="go(k.to)">
        <div class="kpi-top">
          <span class="kpi-label">{{ k.label }}</span>
          <el-icon class="kpi-icon" :style="{ color: k.color, background: k.bg }"><component :is="k.icon" /></el-icon>
        </div>
        <div class="kpi-value">{{ k.value }}<span class="kpi-unit">{{ k.unit }}</span></div>
        <div class="kpi-foot">{{ k.foot }}</div>
      </div>
    </div>

    <div class="mid-row">
      <el-card shadow="never" class="panel trend-panel">
        <template #header>
          <div class="panel-head">
            <span class="panel-title">近 14 天调用量</span>
            <span class="panel-tip" v-if="metric.length">日均 {{ avgCalls }} 次 · 平均成功率 {{ avgRate }}%</span>
          </div>
        </template>
        <div class="trend" v-if="metric.length">
          <div class="trend-col" v-for="m in metric" :key="m.statDate">
            <div class="trend-tip">{{ m.statDate }}<br />{{ fmtNum(m.totalCalls) }} 次</div>
            <div class="trend-bar-wrap">
              <div class="trend-bar" :style="{ height: barHeight(m.totalCalls) }"></div>
            </div>
            <div class="trend-x">{{ String(m.statDate).slice(5) }}</div>
          </div>
        </div>
        <div v-else class="panel-empty">暂无指标数据</div>
      </el-card>

      <el-card shadow="never" class="panel rank-panel">
        <template #header>
          <div class="panel-head">
            <span class="panel-title">热门技能 TOP 6</span>
            <span class="panel-link" @click="go('/agent_skill_hub/analytics/rank_board/list')">查看排行 →</span>
          </div>
        </template>
        <div class="rank-list" v-if="hotList.length">
          <div class="rank-row" v-for="(r, i) in hotList" :key="r.id">
            <span class="rank-no" :class="{ top3: i < 3 }">{{ i + 1 }}</span>
            <div class="rank-main">
              <div class="rank-name">
                <span>{{ r.name }}</span>
                <span class="rank-score">{{ r.score }}</span>
              </div>
              <div class="rank-bar"><i :style="{ width: r.score + '%' }"></i></div>
            </div>
            <span class="rank-meta">v{{ r.version }}</span>
          </div>
        </div>
        <div v-else class="panel-empty">暂无排行数据</div>
      </el-card>
    </div>

    <el-card shadow="never" class="panel domain-panel">
      <template #header>
        <div class="panel-head">
          <span class="panel-title">业务域快捷入口</span>
          <span class="panel-tip">{{ domainCount }} 个业务域 · {{ pageCount }} 个功能页面</span>
        </div>
      </template>
      <div class="domain-grid">
        <div class="domain-item" v-for="g in domains" :key="g.path" @click="go(g.target)">
          <div class="domain-icon"><el-icon><component :is="g.icon" /></el-icon></div>
          <div class="domain-body">
            <div class="domain-name">{{ g.title }}</div>
            <div class="domain-desc">{{ g.pages }} 个页面</div>
          </div>
        </div>
      </div>
    </el-card>
  </div>
</template>

<script>
import { getSkillAssetList } from '@/api/skill_asset'
import { getAgentProfileList } from '@/api/agent_profile'
import { getEvalTaskList } from '@/api/eval_task'
import { getReviewSubmissionList } from '@/api/review_submission'
import { getMetricDailyList } from '@/api/metric_daily'
import { getRankBoardList } from '@/api/rank_board'

async function totalOf(fn) {
  try {
    const res = await fn({ page: 1, size: 1 })
    return (res && res.data && res.data.total) || 0
  } catch (e) {
    return 0
  }
}

export default {
  name: 'Home',
  data() {
    return {
      loading: false,
      today: new Date().toLocaleDateString('zh-CN', { year: 'numeric', month: 'long', day: 'numeric', weekday: 'long' }),
      metric: [],
      hotList: [],
      domains: [],
      count: { skill: 0, published: 0, agent: 0, eval: 0, review: 0 }
    }
  },
  computed: {
    kpis() {
      const c = this.count
      return [
        { label: '技能资产', value: c.skill, unit: '个', foot: '已上架 ' + c.published + ' 个', icon: 'MagicStick', color: '#e1251b', bg: '#fdeceb', to: '/agent_skill_hub/skill/skill_asset/list' },
        { label: '智能体', value: c.agent, unit: '个', foot: '已配置档案与模型路由', icon: 'Avatar', color: '#3b6cff', bg: '#eaf0ff', to: '/agent_skill_hub/agent/agent_profile/list' },
        { label: '评测任务', value: c.eval, unit: '次', foot: '覆盖代码、文档、SQL、浏览器等场景', icon: 'DataLine', color: '#0f9d78', bg: '#e6f7f1', to: '/agent_skill_hub/eval/eval_task/list' },
        { label: '待审核提交', value: c.review, unit: '条', foot: '审核通过后才会进入发布流程', icon: 'Stamp', color: '#d48806', bg: '#fdf3e1', to: '/agent_skill_hub/review/review_submission/list' }
      ]
    },
    domainCount() { return this.domains.length },
    pageCount() { return this.domains.reduce((a, g) => a + g.pages, 0) },
    avgCalls() {
      if (!this.metric.length) return 0
      const sum = this.metric.reduce((a, m) => a + Number(m.totalCalls || 0), 0)
      return Math.round(sum / this.metric.length).toLocaleString()
    },
    avgRate() {
      if (!this.metric.length) return '0'
      const sum = this.metric.reduce((a, m) => a + Number(m.successRate || 0), 0)
      return (sum / this.metric.length * 100).toFixed(2)
    }
  },
  created() {
    this.loadDomains()
    this.loadAll()
  },
  methods: {
    fmtNum(n) { return Number(n || 0).toLocaleString() },
    barHeight(v) {
      const max = Math.max(...this.metric.map(m => Number(m.totalCalls || 0)), 1)
      return Math.max(8, Math.round(Number(v || 0) / max * 100)) + '%'
    },
    go(path) { if (path && this.$route.path !== path) this.$router.push(path) },
    loadDomains() {
      const sys = this.$router.options.routes.find(r => r.path === '/agent_skill_hub')
      if (!sys) return
      const groups = (sys.children || []).filter(c => c.children && c.children.length)
      this.domains = groups.map(g => {
        const first = g.children[0]
        return {
          path: g.path,
          title: (g.meta && g.meta.title) || g.path,
          icon: (g.meta && g.meta.icon) || 'Menu',
          pages: g.children.length,
          target: sys.path + '/' + g.path + '/' + first.path
        }
      })
    },
    async loadAll() {
      this.loading = true
      try {
        const [skillRes, agentTotal, evalTotal, reviewRes, metricRes, rankRes] = await Promise.all([
          getSkillAssetList({ page: 1, size: 100 }).catch(() => null),
          totalOf(getAgentProfileList),
          totalOf(getEvalTaskList),
          getReviewSubmissionList({ page: 1, size: 100 }).catch(() => null),
          getMetricDailyList({ page: 1, size: 14 }).catch(() => null),
          getRankBoardList({ page: 1, size: 100 }).catch(() => null)
        ])
        const skills = (skillRes && skillRes.data && skillRes.data.list) || []
        const skillMap = {}
        skills.forEach(s => { skillMap[String(s.id)] = s })
        const reviews = (reviewRes && reviewRes.data && reviewRes.data.list) || []
        this.count = {
          skill: (skillRes && skillRes.data && skillRes.data.total) || skills.length,
          published: skills.filter(s => Number(s.status) === 1).length,
          agent: agentTotal,
          eval: evalTotal,
          review: reviews.filter(r => Number(r.status) === 2).length
        }
        const metric = (metricRes && metricRes.data && metricRes.data.list) || []
        this.metric = metric.slice().sort((a, b) => String(a.statDate).localeCompare(String(b.statDate)))
        const ranks = (rankRes && rankRes.data && rankRes.data.list) || []
        this.hotList = ranks
          .filter(r => r.boardType === 'hot')
          .sort((a, b) => Number(a.rankNo) - Number(b.rankNo))
          .slice(0, 6)
          .map(r => {
            const s = skillMap[String(r.skillId)] || {}
            return { id: r.id, name: s.skillName || ('技能 #' + r.skillId), version: s.latestVersion || '-', score: Number(r.score || 0) }
          })
      } finally {
        this.loading = false
      }
    }
  }
}
</script>

<style scoped>
.dash { padding: 4px 2px 18px; }
.hero {
  display: flex; justify-content: space-between; align-items: flex-end; gap: 16px;
  padding: 22px 24px; border-radius: 14px; margin-bottom: 16px;
  background: linear-gradient(120deg, #1f2a44 0%, #2b3a66 55%, #5a2a2a 100%);
  color: #fff; box-shadow: 0 8px 24px rgba(31, 42, 68, 0.18);
}
.hero-kicker { font-size: 11px; letter-spacing: 2px; color: #ffb3ad; font-weight: 700; }
.hero-title { margin: 6px 0 6px; font-size: 22px; font-weight: 700; letter-spacing: 0.5px; }
.hero-sub { margin: 0; font-size: 13px; color: rgba(255, 255, 255, 0.72); }
.hero-side { display: flex; align-items: center; gap: 12px; flex: 0 0 auto; }
.hero-date { font-size: 12px; color: rgba(255, 255, 255, 0.72); }
.kpi-row { display: grid; grid-template-columns: repeat(4, minmax(0, 1fr)); gap: 14px; margin-bottom: 16px; }
.kpi-card {
  background: #fff; border: 1px solid #eef1f6; border-radius: 12px; padding: 16px 18px;
  cursor: pointer; transition: transform .15s ease, box-shadow .15s ease;
}
.kpi-card:hover { transform: translateY(-2px); box-shadow: 0 8px 20px rgba(31, 42, 68, 0.08); }
.kpi-top { display: flex; justify-content: space-between; align-items: center; }
.kpi-label { font-size: 13px; color: #6b7890; }
.kpi-icon { width: 30px; height: 30px; border-radius: 9px; display: flex; align-items: center; justify-content: center; font-size: 16px; }
.kpi-value { font-size: 28px; font-weight: 700; color: #1d2433; margin-top: 8px; line-height: 1.1; }
.kpi-unit { font-size: 12px; font-weight: 400; color: #8a94a6; margin-left: 4px; }
.kpi-foot { font-size: 12px; color: #8a94a6; margin-top: 6px; }
.mid-row { display: grid; grid-template-columns: minmax(0, 1.45fr) minmax(0, 1fr); gap: 14px; margin-bottom: 16px; }
.panel { border: 1px solid #eef1f6; border-radius: 12px; }
.panel :deep(.el-card__header) { padding: 14px 18px; border-bottom: 1px solid #f1f3f8; }
.panel :deep(.el-card__body) { padding: 16px 18px; }
.panel-head { display: flex; justify-content: space-between; align-items: center; }
.panel-title { font-size: 14px; font-weight: 600; color: #1d2433; }
.panel-tip { font-size: 12px; color: #8a94a6; }
.panel-link { font-size: 12px; color: var(--app-primary); cursor: pointer; }
.panel-empty { font-size: 13px; color: #9aa4b5; padding: 28px 0; text-align: center; }
.trend { display: flex; align-items: flex-end; gap: 8px; height: 190px; padding-top: 8px; }
.trend-col { flex: 1; display: flex; flex-direction: column; align-items: center; min-width: 0; position: relative; }
.trend-bar-wrap { height: 140px; width: 100%; display: flex; align-items: flex-end; justify-content: center; }
.trend-bar { width: 60%; max-width: 26px; border-radius: 5px 5px 2px 2px; background: linear-gradient(180deg, #ff6b5e, #e1251b); transition: height .3s ease; }
.trend-col:hover .trend-bar { background: linear-gradient(180deg, #3b6cff, #2449c9); }
.trend-x { font-size: 11px; color: #8a94a6; margin-top: 6px; white-space: nowrap; }
.trend-tip {
  position: absolute; bottom: 100%; margin-bottom: 6px; padding: 5px 8px; border-radius: 6px;
  background: #1d2433; color: #fff; font-size: 11px; line-height: 1.4; text-align: center; white-space: nowrap;
  opacity: 0; pointer-events: none; transition: opacity .15s ease; z-index: 2;
}
.trend-col:hover .trend-tip { opacity: 1; }
.rank-list { display: flex; flex-direction: column; gap: 12px; }
.rank-row { display: flex; align-items: center; gap: 10px; }
.rank-no { flex: 0 0 22px; height: 22px; border-radius: 6px; background: #f1f3f8; color: #6b7890; font-size: 12px; font-weight: 700; display: flex; align-items: center; justify-content: center; }
.rank-no.top3 { background: #fdeceb; color: var(--app-primary); }
.rank-main { flex: 1; min-width: 0; }
.rank-name { display: flex; justify-content: space-between; font-size: 13px; color: #1d2433; margin-bottom: 5px; }
.rank-score { color: #6b7890; font-weight: 600; }
.rank-bar { height: 6px; border-radius: 3px; background: #f1f3f8; overflow: hidden; }
.rank-bar i { display: block; height: 100%; border-radius: 3px; background: linear-gradient(90deg, #ff8a7d, #e1251b); }
.rank-meta { flex: 0 0 46px; text-align: right; font-size: 11px; color: #9aa4b5; }
.domain-grid { display: grid; grid-template-columns: repeat(4, minmax(0, 1fr)); gap: 12px; }
.domain-item {
  display: flex; align-items: center; gap: 12px; padding: 12px 14px; border-radius: 10px;
  border: 1px solid #eef1f6; background: #fbfcfe; cursor: pointer; transition: border-color .15s ease, background .15s ease;
}
.domain-item:hover { border-color: #f3b7b3; background: #fff7f6; }
.domain-icon { width: 34px; height: 34px; border-radius: 9px; background: #fdeceb; color: var(--app-primary); display: flex; align-items: center; justify-content: center; font-size: 17px; flex: 0 0 34px; }
.domain-name { font-size: 13px; font-weight: 600; color: #1d2433; }
.domain-desc { font-size: 12px; color: #8a94a6; margin-top: 2px; }
@media (max-width: 1200px) {
  .kpi-row { grid-template-columns: repeat(2, minmax(0, 1fr)); }
  .mid-row { grid-template-columns: minmax(0, 1fr); }
  .domain-grid { grid-template-columns: repeat(2, minmax(0, 1fr)); }
}
</style>
