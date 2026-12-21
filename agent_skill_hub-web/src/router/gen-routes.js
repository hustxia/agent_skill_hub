/* eslint-disable */
// 该文件由代码生成器自动维护，请勿手工编辑。
// 按 11 个业务域重建（数据源：skillhub_tables.json 设计 + gen_table 表注释）。
import Layout from '@/layout/index.vue'
import { h } from 'vue'
import { RouterView } from 'vue-router'
const GroupView = { name: 'GroupView', render: () => h(RouterView) }

export default [
  {
    path: '/agent_skill_hub',
    component: Layout,
    meta: { title: 'AI Agent 技能管理平台', i18nKey: 'menu.agent_skill_hub' },
    children: [
      {
        path: 'skill',
        component: GroupView,
        meta: { title: '技能资产', i18nKey: 'menu.agent_skill_hub.skill', icon: 'MagicStick' },
        children: [
          {
            path: 'skill_asset/list',
            name: 'SkillAsset',
            component: () => import('@/views/skill_asset/index.vue'),
            meta: { title: '技能资产', i18nKey: 'menu.agent_skill_hub.skill.skill_asset' }
          },
          {
            path: 'skill_version/list',
            name: 'SkillVersion',
            component: () => import('@/views/skill_version/index.vue'),
            meta: { title: '技能版本', i18nKey: 'menu.agent_skill_hub.skill.skill_version' }
          },
          {
            path: 'skill_file/list',
            name: 'SkillFile',
            component: () => import('@/views/skill_file/index.vue'),
            meta: { title: '技能文件', i18nKey: 'menu.agent_skill_hub.skill.skill_file' }
          },
          {
            path: 'skill_dependency/list',
            name: 'SkillDependency',
            component: () => import('@/views/skill_dependency/index.vue'),
            meta: { title: '技能依赖', i18nKey: 'menu.agent_skill_hub.skill.skill_dependency' }
          }
        ]
      },
      {
        path: 'prompt',
        component: GroupView,
        meta: { title: '提示词模板', i18nKey: 'menu.agent_skill_hub.prompt', icon: 'EditPen' },
        children: [
          {
            path: 'prompt_template/list',
            name: 'PromptTemplate',
            component: () => import('@/views/prompt_template/index.vue'),
            meta: { title: '提示词模板', i18nKey: 'menu.agent_skill_hub.prompt.prompt_template' }
          },
          {
            path: 'prompt_version/list',
            name: 'PromptVersion',
            component: () => import('@/views/prompt_version/index.vue'),
            meta: { title: '模板版本', i18nKey: 'menu.agent_skill_hub.prompt.prompt_version' }
          },
          {
            path: 'prompt_variable/list',
            name: 'PromptVariable',
            component: () => import('@/views/prompt_variable/index.vue'),
            meta: { title: '模板变量', i18nKey: 'menu.agent_skill_hub.prompt.prompt_variable' }
          },
          {
            path: 'prompt_example/list',
            name: 'PromptExample',
            component: () => import('@/views/prompt_example/index.vue'),
            meta: { title: '模板示例', i18nKey: 'menu.agent_skill_hub.prompt.prompt_example' }
          }
        ]
      },
      {
        path: 'eval',
        component: GroupView,
        meta: { title: '评测中心', i18nKey: 'menu.agent_skill_hub.eval', icon: 'DataLine' },
        children: [
          {
            path: 'eval_dataset/list',
            name: 'EvalDataset',
            component: () => import('@/views/eval_dataset/index.vue'),
            meta: { title: '评测集', i18nKey: 'menu.agent_skill_hub.eval.eval_dataset' }
          },
          {
            path: 'eval_case/list',
            name: 'EvalCase',
            component: () => import('@/views/eval_case/index.vue'),
            meta: { title: '评测用例', i18nKey: 'menu.agent_skill_hub.eval.eval_case' }
          },
          {
            path: 'eval_task/list',
            name: 'EvalTask',
            component: () => import('@/views/eval_task/index.vue'),
            meta: { title: '评测任务', i18nKey: 'menu.agent_skill_hub.eval.eval_task' }
          },
          {
            path: 'eval_result/list',
            name: 'EvalResult',
            component: () => import('@/views/eval_result/index.vue'),
            meta: { title: '评测结果', i18nKey: 'menu.agent_skill_hub.eval.eval_result' }
          }
        ]
      },
      {
        path: 'agent',
        component: GroupView,
        meta: { title: '智能体配置', i18nKey: 'menu.agent_skill_hub.agent', icon: 'Avatar' },
        children: [
          {
            path: 'agent_profile/list',
            name: 'AgentProfile',
            component: () => import('@/views/agent_profile/index.vue'),
            meta: { title: '智能体档案', i18nKey: 'menu.agent_skill_hub.agent.agent_profile' }
          },
          {
            path: 'agent_skill_bind/list',
            name: 'AgentSkillBind',
            component: () => import('@/views/agent_skill_bind/index.vue'),
            meta: { title: '智能体技能绑定', i18nKey: 'menu.agent_skill_hub.agent.agent_skill_bind' }
          },
          {
            path: 'agent_channel/list',
            name: 'AgentChannel',
            component: () => import('@/views/agent_channel/index.vue'),
            meta: { title: '智能体渠道', i18nKey: 'menu.agent_skill_hub.agent.agent_channel' }
          },
          {
            path: 'agent_model/list',
            name: 'AgentModel',
            component: () => import('@/views/agent_model/index.vue'),
            meta: { title: '模型配置', i18nKey: 'menu.agent_skill_hub.agent.agent_model' }
          }
        ]
      },
      {
        path: 'flow',
        component: GroupView,
        meta: { title: '编排工作流', i18nKey: 'menu.agent_skill_hub.flow', icon: 'Share' },
        children: [
          {
            path: 'flow_definition/list',
            name: 'FlowDefinition',
            component: () => import('@/views/flow_definition/index.vue'),
            meta: { title: '工作流定义', i18nKey: 'menu.agent_skill_hub.flow.flow_definition' }
          },
          {
            path: 'flow_node/list',
            name: 'FlowNode',
            component: () => import('@/views/flow_node/index.vue'),
            meta: { title: '工作流节点', i18nKey: 'menu.agent_skill_hub.flow.flow_node' }
          },
          {
            path: 'flow_run/list',
            name: 'FlowRun',
            component: () => import('@/views/flow_run/index.vue'),
            meta: { title: '工作流执行', i18nKey: 'menu.agent_skill_hub.flow.flow_run' }
          }
        ]
      },
      {
        path: 'dist',
        component: GroupView,
        meta: { title: '安装分发', i18nKey: 'menu.agent_skill_hub.dist', icon: 'Promotion' },
        children: [
          {
            path: 'skill_install/list',
            name: 'SkillInstall',
            component: () => import('@/views/skill_install/index.vue'),
            meta: { title: '技能安装', i18nKey: 'menu.agent_skill_hub.dist.skill_install' }
          },
          {
            path: 'skill_release/list',
            name: 'SkillRelease',
            component: () => import('@/views/skill_release/index.vue'),
            meta: { title: '技能发布', i18nKey: 'menu.agent_skill_hub.dist.skill_release' }
          },
          {
            path: 'client_device/list',
            name: 'ClientDevice',
            component: () => import('@/views/client_device/index.vue'),
            meta: { title: '客户端设备', i18nKey: 'menu.agent_skill_hub.dist.client_device' }
          },
          {
            path: 'dist_channel/list',
            name: 'DistChannel',
            component: () => import('@/views/dist_channel/index.vue'),
            meta: { title: '分发渠道', i18nKey: 'menu.agent_skill_hub.dist.dist_channel' }
          }
        ]
      },
      {
        path: 'call',
        component: GroupView,
        meta: { title: '调用监控', i18nKey: 'menu.agent_skill_hub.call', icon: 'Monitor' },
        children: [
          {
            path: 'call_record/list',
            name: 'CallRecord',
            component: () => import('@/views/call_record/index.vue'),
            meta: { title: '调用记录', i18nKey: 'menu.agent_skill_hub.call.call_record' }
          },
          {
            path: 'call_stat/list',
            name: 'CallStat',
            component: () => import('@/views/call_stat/index.vue'),
            meta: { title: '调用统计', i18nKey: 'menu.agent_skill_hub.call.call_stat' }
          },
          {
            path: 'call_error/list',
            name: 'CallError',
            component: () => import('@/views/call_error/index.vue'),
            meta: { title: '调用异常', i18nKey: 'menu.agent_skill_hub.call.call_error' }
          },
          {
            path: 'alert_rule/list',
            name: 'AlertRule',
            component: () => import('@/views/alert_rule/index.vue'),
            meta: { title: '告警规则', i18nKey: 'menu.agent_skill_hub.call.alert_rule' }
          }
        ]
      },
      {
        path: 'review',
        component: GroupView,
        meta: { title: '审核治理', i18nKey: 'menu.agent_skill_hub.review', icon: 'Stamp' },
        children: [
          {
            path: 'review_submission/list',
            name: 'ReviewSubmission',
            component: () => import('@/views/review_submission/index.vue'),
            meta: { title: '审核提交', i18nKey: 'menu.agent_skill_hub.review.review_submission' }
          },
          {
            path: 'review_record/list',
            name: 'ReviewRecord',
            component: () => import('@/views/review_record/index.vue'),
            meta: { title: '审核记录', i18nKey: 'menu.agent_skill_hub.review.review_record' }
          },
          {
            path: 'risk_check/list',
            name: 'RiskCheck',
            component: () => import('@/views/risk_check/index.vue'),
            meta: { title: '合规检查', i18nKey: 'menu.agent_skill_hub.review.risk_check' }
          }
        ]
      },
      {
        path: 'taxonomy',
        component: GroupView,
        meta: { title: '标签分类', i18nKey: 'menu.agent_skill_hub.taxonomy', icon: 'Collection' },
        children: [
          {
            path: 'skill_category/list',
            name: 'SkillCategory',
            component: () => import('@/views/skill_category/index.vue'),
            meta: { title: '技能分类', i18nKey: 'menu.agent_skill_hub.taxonomy.skill_category' }
          },
          {
            path: 'skill_tag/list',
            name: 'SkillTag',
            component: () => import('@/views/skill_tag/index.vue'),
            meta: { title: '技能标签', i18nKey: 'menu.agent_skill_hub.taxonomy.skill_tag' }
          },
          {
            path: 'skill_tag_rel/list',
            name: 'SkillTagRel',
            component: () => import('@/views/skill_tag_rel/index.vue'),
            meta: { title: '标签关联', i18nKey: 'menu.agent_skill_hub.taxonomy.skill_tag_rel' }
          }
        ]
      },
      {
        path: 'docs',
        component: GroupView,
        meta: { title: '知识文档', i18nKey: 'menu.agent_skill_hub.docs', icon: 'Document' },
        children: [
          {
            path: 'doc_article/list',
            name: 'DocArticle',
            component: () => import('@/views/doc_article/index.vue'),
            meta: { title: '技能文档', i18nKey: 'menu.agent_skill_hub.docs.doc_article' }
          },
          {
            path: 'doc_example/list',
            name: 'DocExample',
            component: () => import('@/views/doc_example/index.vue'),
            meta: { title: '使用示例', i18nKey: 'menu.agent_skill_hub.docs.doc_example' }
          },
          {
            path: 'doc_faq/list',
            name: 'DocFaq',
            component: () => import('@/views/doc_faq/index.vue'),
            meta: { title: '常见问题', i18nKey: 'menu.agent_skill_hub.docs.doc_faq' }
          }
        ]
      },
      {
        path: 'analytics',
        component: GroupView,
        meta: { title: '运营分析', i18nKey: 'menu.agent_skill_hub.analytics', icon: 'TrendCharts' },
        children: [
          {
            path: 'metric_daily/list',
            name: 'MetricDaily',
            component: () => import('@/views/metric_daily/index.vue'),
            meta: { title: '每日指标', i18nKey: 'menu.agent_skill_hub.analytics.metric_daily' }
          },
          {
            path: 'rank_board/list',
            name: 'RankBoard',
            component: () => import('@/views/rank_board/index.vue'),
            meta: { title: '榜单排名', i18nKey: 'menu.agent_skill_hub.analytics.rank_board' }
          },
          {
            path: 'skill_favorite/list',
            name: 'SkillFavorite',
            component: () => import('@/views/skill_favorite/index.vue'),
            meta: { title: '技能收藏', i18nKey: 'menu.agent_skill_hub.analytics.skill_favorite' }
          }
        ]
      }
    ]
  },
]
