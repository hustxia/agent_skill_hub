# AI Agent 技能管理平台（SkillHub）

面向 AI Agent 生态的**技能资产全生命周期管理后台**：把技能包、提示词、评测、智能体编排、分发安装、调用监控、审核治理统一到一个可运行的管理系统里。

> 选题背景：对 GitHub Trending 的流量结构分析显示，AI Agent / Skills 生态（agentic-awesome-skills、CowAgent、AstrBot、ag-ui 等）是当前关注度和增速最高的方向之一。本项目用本机「码匠代码生成器」生成完整前后端，并以语义真实的运营演示数据填充，可直接运行、演示、二次开发。

## 运行地址（本机演示）

| 服务     | 地址                        | 说明                                          |
| ------ | ------------------------- | ------------------------------------------- |
| 前端     | <http://localhost:9041>   | 演示模式，打开即自动签发会话，无需登录                         |
| 后端     | <http://localhost:8141>   | `/health` 健康检查；`POST /auth/demo-login` 演示登录 |
| 代码生成平台 | <http://localhost:8120>   | 生成流水线管理台                                    |
| 数据库    | MySQL 8 `agent_skill_hub` | 39 张业务表 + 系统表，root/root                     |

## 功能架构（11 个业务域 / 39 个功能页面）

| 业务域   | 页面数 | 核心内容                  |
| ----- | --: | --------------------- |
| 技能资产  |   4 | 技能包登记、版本、文件清单、依赖声明    |
| 提示词模板 |   4 | 模板、版本、变量、示例，支持版本回滚    |
| 评测中心  |   4 | 评测集、用例、任务、结果，含打分与轨迹比对 |
| 智能体配置 |   4 | 智能体档案、模型路由、技能绑定、接入渠道  |
| 编排工作流 |   3 | 流程定义、节点配置、运行记录        |
| 安装分发  |   4 | 安装记录、版本发布、设备、分发渠道     |
| 调用监控  |   4 | 调用流水、按日统计、错误明细、告警规则   |
| 审核治理  |   3 | 提交审核、审核记录、风险检查        |
| 标签分类  |   3 | 技能分类、标签及关联            |
| 知识文档  |   3 | 使用指南、代码示例、常见问题        |
| 运营分析  |   3 | 运营指标日报、排行榜、收藏         |

## 技术栈

- 后端：Spring Boot 3.x + MyBatis-Plus + MySQL 8 + POI 导出 + Knife4j/OpenAPI
- 前端：Vue 3 + Vite 5 + Element Plus + Vue Router + Vuex + Axios
- 工程化：码匠 codegen-server 四步向导生成，14 步流水线（含 SPEC 规格一致性护栏，偏差率 >20% 阻断）
- 统一响应码 `code=200`；演示模式免登录；列表页支持筛选、分页、详情、新增、编辑、删除、导出

## 目录结构

```
agent_skill_hub/
├── agent_skill_hub-web/     # 前端 Vue 3 + Vite 源码（本次提交）
├── agent_skill_hub-server/  # 后端 Spring Boot 源码 + db/ 初始化脚本（本次提交）
├── docs/
│   ├── images/              # 验收截图
│   ├── design/              # 策展表结构（skillhub_tables.json）与功能设计（skillhub_design.md）
│   └── scripts/             # 演示数据种子与菜单重建脚本
└── README.md
```

## 从零启动

```bash
# 1) 建库并初始化（MySQL 8）
mysql -uroot -proot -e "CREATE DATABASE IF NOT EXISTS agent_skill_hub DEFAULT CHARACTER SET utf8mb4"
cd agent_skill_hub-server
for f in db/init_tables.sql db/init_sys_user.sql db/init_menu.sql db/init_sys_flow.sql db/dict.sql db/init_seed.sql; do
  mysql -uroot -proot --default-character-set=utf8mb4 agent_skill_hub < "$f"
done

# 2) 启动后端（默认 8141，可用 DB_URL/DB_USERNAME/DB_PASSWORD 覆盖数据源）
mvn spring-boot:run

# 3) 启动前端（默认 9041，代理指向 127.0.0.1:8141）
cd ../agent_skill_hub-web
npm install
npm run dev
```

> `docs/scripts/` 下的 `seed_skillhub_demo.py`（重建 420 行语义演示数据）与 `rebuild_skillhub_routes.py`（重建菜单与前端路由）保留的是本机生成时使用的脚本，内含本机 MySQL 路径和工作区绝对路径，二次开发时请按需修改常量。

## 演示数据

共 **39 张业务表 / 420 行**语义真实数据，围绕 13 个真实感技能（联网搜索 Pro、PDF 结构化提取、代码审查助手、浏览器自动化 Pilot、文生图工作台、客服工单分类等）串起版本、评测、调用、审核、排行全链路；不是随机占位文本。

## 截图

![首页运营总览](docs/images/skillhub-home.png)

![技能资产列表](docs/images/skillhub-skill_asset.png)

## 后续可做（适合作为开源项目迭代方向）

1. 技能包真实上传/下载与 `SKILL.md` 规范校验，接入对象存储
2. 调用网关与 API Key 计量，接 Prometheus + Grafana
3. 评测任务异步执行器与打分插件化
4. 工作流 DAG 可视化编辑器
5. 技能市场门户页（公开列表 + 一键安装命令）

## GitHub 项目信息

推荐仓库描述：`AI Agent skill hub — manage skills, prompts, evals, agents, distribution and runtime analytics in one place`

推荐 Topics：`ai-agent`, `agent-skills`, `skills-marketplace`, `prompt-engineering`, `agent-evaluation`, `llm-ops`, `vue3`, `element-plus`, `spring-boot`, `mybatis-plus`, `codegen`, `admin-dashboard`, `low-code`, `developer-tools`, `workflow`, `observability`, `china-ai`, `open-source`
