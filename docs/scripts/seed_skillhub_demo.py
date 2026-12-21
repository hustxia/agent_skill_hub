# -*- coding: utf-8 -*-
"""用语义真实的演示数据替换 agent_skill_hub 业务表的随机种子数据。
用法: python seed_skillhub_demo.py   （生成 skillhub_demo_seed.sql 并导入）
"""
import subprocess, os

MYSQL = r"C:/Program Files/MySQL/MySQL Server 8.0/bin/mysql.exe"
DB = "agent_skill_hub"
OUT = os.path.join(os.path.dirname(os.path.abspath(__file__)), "skillhub_demo_seed.sql")

BASE = ("create_time", "update_time", "create_by", "update_by", "deleted")


def esc(v):
    if v is None:
        return "NULL"
    if isinstance(v, (int, float)):
        return str(v)
    s = str(v).replace("\\", "\\\\").replace("'", "''")
    return "'" + s + "'"


# ---------------------------------------------------------------- 数据定义
# 每条: (表名, 列清单, 行列表)；审计列由 build 自动补默认值
DATA = []

DATA.append(("skill_category",
    ["id", "parent_id", "category_name", "category_code", "icon", "sort_no", "description"], [
    (1, 0, "搜索与检索", "SEARCH", "Search", 1, "联网搜索、知识库召回与站内检索类技能"),
    (2, 0, "文档处理", "DOC", "Document", 2, "PDF / Word / Markdown 解析、摘要与翻译"),
    (3, 0, "代码开发", "CODE", "Cpu", 3, "代码审查、补全、单测与 Git 工作流"),
    (4, 0, "数据分析", "DATA", "DataAnalysis", 4, "SQL 生成、报表解读与表格清洗"),
    (5, 0, "浏览器自动化", "BROWSER", "Monitor", 5, "网页操作、表单填写、截图与巡检"),
    (6, 0, "通讯与协作", "COMM", "ChatDotRound", 6, "IM 通知、会议纪要、邮件与客服工单"),
    (7, 0, "多模态生成", "MM", "Picture", 7, "文生图、语音、视频与数字人"),
    (8, 0, "运维与安全", "OPS", "Lock", 8, "依赖扫描、告警分析与日志排查"),
]))

DATA.append(("skill_asset",
    ["id", "skill_code", "skill_name", "category_id", "summary", "description", "author", "latest_version",
     "license", "status", "install_count", "call_count", "rating", "tags", "published_at"], [
    (1, "SK-2025-0001", "联网搜索 Pro", 1, "聚合多引擎搜索结果，自动去重并输出带引用的结构化摘要",
     "接入 Bing / Google / 百度 / 必应新闻等 6 个检索源，支持时间范围、站点限定与结果去重，输出带来源引用的 Markdown 摘要，适合调研、事实核查与竞品跟踪场景。",
     "官方技能组", "2.3.0", "MIT", 1, 12840, 386210, 4.80, "官方,搜索,免配置", "2025-11-08 10:00:00"),
    (2, "SK-2025-0002", "PDF 结构化提取", 2, "将 PDF / 扫描件解析为 Markdown 与 JSON，保留表格与版面结构",
     "支持文本型与扫描型 PDF，自动识别标题层级、段落、表格与页眉页脚，输出 Markdown、JSON 两种结构，表格可导出为 CSV。",
     "官方技能组", "1.8.2", "Apache-2.0", 1, 9640, 214780, 4.70, "官方,文档,OCR,高频", "2025-12-02 09:30:00"),
    (3, "SK-2026-0003", "代码审查助手", 3, "按团队规范审查 PR，输出问题清单与修改建议",
     "拉取 PR 的 diff 与上下文代码，按安全、性能、可读性、测试覆盖四个维度给出审查意见，可挂载自定义规则集。",
     "开发者生态组", "3.1.0", "MIT", 1, 8730, 168450, 4.60, "官方,代码,开源,高频", "2026-01-15 14:20:00"),
    (4, "SK-2026-0004", "SQL 数据分析师", 4, "自然语言转 SQL，自动执行并生成图表化结论",
     "读取表结构与字段注释，将业务问题翻译为只读 SQL，在受控连接中执行并返回数据、图表建议与文字结论。",
     "数据平台组", "2.0.4", "MIT", 1, 6520, 132900, 4.50, "数据,SQL,需API Key", "2026-02-20 11:00:00"),
    (5, "SK-2025-0005", "浏览器自动化 Pilot", 5, "让智能体像人一样操作网页：点击、填表、截图与下载",
     "基于 Playwright 的无头浏览器技能，支持页面理解、元素定位、多步操作编排、失败重试与操作录像，适合后台巡检、报表导出与端到端测试。",
     "自动化小组", "1.4.0", "Apache-2.0", 1, 11230, 298340, 4.70, "热门,浏览器,自动化,高频", "2025-10-21 16:40:00"),
    (6, "SK-2026-0006", "飞书消息通知", 6, "通过飞书机器人发送富文本卡片与审批提醒",
     "封装飞书开放平台消息接口，内置 12 套卡片模板，支持 @成员、按钮回调与发送结果校验。",
     "官方技能组", "1.1.5", "MIT", 1, 4310, 88720, 4.30, "官方,协作,通知,免配置", "2026-03-05 10:10:00"),
    (7, "SK-2026-0007", "公众号排版发布", 6, "Markdown 一键排版为公众号样式并推送草稿箱",
     "内置 30+ 排版主题，支持代码块、引用、图片自适应，排版后直接推送至公众号草稿箱。",
     "内容运营组", "1.6.0", "MIT", 1, 3890, 61240, 4.40, "内容,排版,需API Key", "2026-03-28 15:10:00"),
    (8, "SK-2026-0008", "文生图工作台", 7, "支持多模型路由的文生图与图生图技能，附提示词改写",
     "可配置多个绘图后端并按成本、排队时长自动路由；内置提示词改写、负向词推荐与批量出图。",
     "多模态小组", "2.2.1", "Apache-2.0", 1, 7150, 149860, 4.60, "热门,多模态,绘图,需API Key", "2026-01-30 13:30:00"),
    (9, "SK-2026-0009", "Git 提交信息生成", 3, "依据 diff 生成符合 Conventional Commits 规范的提交说明",
     "分析暂存区 diff 自动归纳变更类型与影响范围，输出规范的提交信息，支持中英文。",
     "开发者生态组", "1.0.9", "MIT", 1, 5640, 103270, 4.50, "代码,Git,轻量,免配置", "2026-04-12 09:00:00"),
    (10, "SK-2026-0010", "会议纪要生成", 6, "将会议录音转写为纪要、待办与责任人清单",
     "支持中英双语转写与说话人分离，自动提炼决议、待办、风险，并可回写飞书妙记或邮件。",
     "办公效率组", "1.9.3", "Apache-2.0", 1, 4980, 90510, 4.60, "官方,会议,语音,办公", "2026-02-08 17:00:00"),
    (11, "SK-2026-0011", "表格清洗助手", 4, "自动识别脏数据，批量去重、纠错与字段标准化",
     "面向 Excel / CSV 的清洗技能：空值与重复行处理、日期与金额格式统一、地址与手机号标准化，输出清洗报告。",
     "数据平台组", "1.3.0", "MIT", 1, 4020, 74380, 4.40, "数据,Excel,清洗,免配置", "2026-04-02 10:30:00"),
    (12, "SK-2026-0012", "依赖安全扫描", 8, "扫描项目依赖与许可证风险，给出升级路径",
     "解析 Maven / npm / PyPI 依赖树，比对 OSV 漏洞库与许可证白名单，输出风险等级与最小升级版本。",
     "安全实验室", "2.4.0", "Apache-2.0", 0, 2870, 45630, 4.20, "安全,依赖,审计,企业级", "2026-05-17 11:20:00"),
    (13, "SK-2026-0013", "客服工单分类", 6, "根据工单内容自动打标、判定优先级并路由到责任小组",
     "覆盖 42 类售后与咨询意图，输出分类、优先级、建议回复与责任小组，支持低置信度转人工。",
     "客服产品组", "1.2.0", "MIT", 1, 3560, 58900, 4.30, "客服,高频,需API Key", "2026-05-09 09:40:00"),
]))

DATA.append(("skill_version",
    ["id", "skill_id", "version_no", "changelog", "package_path", "package_size", "checksum", "status", "published_at"], [
    (1, 1, "2.3.0", "新增多引擎路由与结果去重，平均耗时下降 40%", "/packages/web-search-pro-2.3.0.tgz", 182340, "sha256:9f2c41d8e6b7a1b7c3e5f0d2a4b6c8e1", 1, "2026-06-18 10:00:00"),
    (2, 1, "2.2.1", "修复必应结果分页丢失问题", "/packages/web-search-pro-2.2.1.tgz", 179200, "sha256:3a7e90c5b1d4f6a8e2c4b6d8f0a2c4e6", 1, "2026-04-26 10:00:00"),
    (3, 2, "1.8.2", "支持双栏排版与跨页表格还原", "/packages/pdf-extractor-1.8.2.tgz", 264110, "sha256:5c1d7f9a2b4e6c8d0f2a4b6c8e0d2f4a", 1, "2026-05-30 15:00:00"),
    (4, 2, "1.8.0", "新增 PaddleOCR 引擎，扫描件识别更稳定", "/packages/pdf-extractor-1.8.0.tgz", 258900, "sha256:7b2e4d6f8a0c2e4a6c8e0f2a4b6d8c0e", 1, "2026-03-14 15:00:00"),
    (5, 3, "3.1.0", "新增 Java / Go 审查规则集，支持挂载自定义规则", "/packages/code-reviewer-3.1.0.tgz", 142600, "sha256:1d3f5a7c9e0b2d4f6a8c0e2b4d6f8a0c", 1, "2026-06-05 11:30:00"),
    (6, 4, "2.0.4", "新增 ClickHouse 方言与图表结论导出", "/packages/sql-analyst-2.0.4.tgz", 98700, "sha256:2e4c6a8d0f2b4d6c8e0a2f4b6d8c0e2f", 1, "2026-06-02 14:00:00"),
    (7, 5, "1.4.0", "升级 Playwright 1.45，适配 Chromium 125", "/packages/browser-pilot-1.4.0.tgz", 312400, "sha256:4f6a8c0e2d4b6f8a0c2e4d6b8f0a2c4e", 1, "2026-06-12 09:20:00"),
    (8, 6, "1.1.5", "支持富文本卡片与审批提醒模板", "/packages/feishu-notify-1.1.5.tgz", 42100, "sha256:6a8c0e2f4d6b8a0c2e4f6d8b0a2c4e6f", 1, "2026-06-08 10:00:00"),
    (9, 7, "1.6.0", "新增小红书与头条排版模板", "/packages/mp-publisher-1.6.0.tgz", 88900, "sha256:8c0e2a4f6d8b0a2c4e6f8d0b2a4c6e8f", 1, "2026-06-19 16:20:00"),
    (10, 8, "2.2.1", "修复高并发下的显存泄漏", "/packages/image-gen-studio-2.2.1.tgz", 205300, "sha256:0e2a4c6f8d0b2a4c6e8f0d2b4a6c8e0f", 1, "2026-06-15 13:00:00"),
    (11, 9, "1.0.9", "支持 Conventional Commits 与 scope 自动推断", "/packages/git-commit-writer-1.0.9.tgz", 28300, "sha256:2a4c6e8f0d2b4a6c8e0f2d4b6a8c0e2f", 1, "2026-05-22 09:40:00"),
    (12, 10, "1.9.3", "支持中英双语转写与说话人分离", "/packages/meeting-minutes-1.9.3.tgz", 156800, "sha256:4c6e8f0a2d4b6c8e0f2a4d6b8c0e2f4a", 1, "2026-05-30 17:30:00"),
    (13, 11, "1.3.0", "新增地址与手机号标准化规则", "/packages/excel-cleaner-1.3.0.tgz", 67400, "sha256:6e8f0a2c4d6b8e0f2c4a6d8b0e2f4c6a", 1, "2026-06-21 10:10:00"),
    (14, 12, "2.4.0", "接入 OSV 漏洞库，支持许可证合规检查", "/packages/dep-security-scanner-2.4.0.tgz", 134900, "sha256:8f0a2c4e6d8b0f2a4c6e8d0b2f4a6c8e", 1, "2026-06-16 11:20:00"),
    (15, 13, "1.2.0", "意图分类扩展到 42 类并支持优先级判定", "/packages/ticket-classifier-1.2.0.tgz", 74100, "sha256:0a2c4e6f8d0b2a4c6e8f0d2b4a6c8e0a", 1, "2026-05-09 09:40:00"),
]))

DATA.append(("skill_file",
    ["id", "skill_id", "version_id", "file_name", "file_path", "file_type", "file_size", "content_hash"], [
    (1, 1, 1, "SKILL.md", "/skills/web-search-pro/SKILL.md", "markdown", 4820, "md5:7a3c9e1b5d2f4a6c8e0b2d4f"),
    (2, 1, 1, "handler.py", "/skills/web-search-pro/handler.py", "python", 9640, "md5:1b5d2f7a3c9e4a6c8e0b2d4f"),
    (3, 1, 1, "schema.json", "/skills/web-search-pro/schema.json", "json", 1420, "md5:9e1b5d2f7a3c4a6c8e0b2d4f"),
    (4, 2, 3, "SKILL.md", "/skills/pdf-extractor/SKILL.md", "markdown", 5210, "md5:2f7a3c9e1b5d4a6c8e0b2d4f"),
    (5, 2, 3, "extractor.py", "/skills/pdf-extractor/extractor.py", "python", 14870, "md5:5d2f7a3c9e1b4a6c8e0b2d4f"),
    (6, 2, 3, "requirements.txt", "/skills/pdf-extractor/requirements.txt", "text", 186, "md5:3c9e1b5d2f7a4a6c8e0b2d4f"),
    (7, 3, 5, "SKILL.md", "/skills/code-reviewer/SKILL.md", "markdown", 6120, "md5:7a3c9e1b5d2f4a6c8e0b2d4f"),
    (8, 3, 5, "rules.yaml", "/skills/code-reviewer/rules.yaml", "yaml", 22400, "md5:4a6c8e0b2d4f9e1b5d2f7a3c"),
    (9, 5, 7, "SKILL.md", "/skills/browser-pilot/SKILL.md", "markdown", 7340, "md5:6c8e0b2d4f1b5d2f7a3c9e1b"),
    (10, 5, 7, "browser_pilot.py", "/skills/browser-pilot/browser_pilot.py", "python", 19320, "md5:8e0b2d4f1b5d2f7a3c9e1b6c"),
    (11, 8, 10, "SKILL.md", "/skills/image-gen-studio/SKILL.md", "markdown", 3980, "md5:0b2d4f1b5d2f7a3c9e1b6c8e"),
    (12, 8, 10, "generate.py", "/skills/image-gen-studio/generate.py", "python", 11250, "md5:2d4f1b5d2f7a3c9e1b6c8e0b"),
    (13, 10, 12, "SKILL.md", "/skills/meeting-minutes/SKILL.md", "markdown", 4460, "md5:4f1b5d2f7a3c9e1b6c8e0b2d"),
    (14, 10, 12, "transcribe.py", "/skills/meeting-minutes/transcribe.py", "python", 8790, "md5:1b5d2f7a3c9e1b6c8e0b2d4f"),
    (15, 12, 14, "SKILL.md", "/skills/dep-security-scanner/SKILL.md", "markdown", 5120, "md5:5d2f7a3c9e1b6c8e0b2d4f1b"),
    (16, 12, 14, "scanner.py", "/skills/dep-security-scanner/scanner.py", "python", 13640, "md5:7a3c9e1b6c8e0b2d4f1b5d2f"),
    (17, 13, 15, "SKILL.md", "/skills/ticket-classifier/SKILL.md", "markdown", 3640, "md5:9e1b6c8e0b2d4f1b5d2f7a3c"),
    (18, 13, 15, "classifier.py", "/skills/ticket-classifier/classifier.py", "python", 9240, "md5:1b6c8e0b2d4f1b5d2f7a3c9e"),
]))

DATA.append(("skill_dependency",
    ["id", "skill_id", "dep_name", "dep_version", "dep_type", "is_required", "remark"], [
    (1, 1, "requests", ">=2.31.0", "python库", 1, "HTTP 客户端"),
    (2, 1, "beautifulsoup4", ">=4.12.0", "python库", 1, "搜索结果的正文抽取"),
    (3, 1, "serpapi-client", "^1.2.0", "sdk", 0, "可选：谷歌结果来源"),
    (4, 2, "pdfplumber", ">=0.10.0", "python库", 1, "文本型 PDF 解析"),
    (5, 2, "paddleocr", ">=2.7.0", "python库", 1, "扫描件 OCR"),
    (6, 2, "pydantic", ">=2.5.0", "python库", 1, "输出结构校验"),
    (7, 3, "gitpython", ">=3.1.0", "python库", 1, "读取仓库与 diff"),
    (8, 3, "tiktoken", ">=0.5.0", "python库", 0, "按 token 截断超长 diff"),
    (9, 5, "playwright", ">=1.42.0", "python库", 1, "浏览器驱动"),
    (10, 5, "nodejs", ">=18.0", "运行时", 1, "Playwright 依赖 Node 环境"),
    (11, 8, "pillow", ">=10.0.0", "python库", 1, "图像后处理"),
    (12, 8, "openai", ">=1.30.0", "sdk", 0, "可选：默认绘图后端"),
    (13, 10, "faster-whisper", ">=1.0.0", "python库", 1, "语音转写"),
    (14, 10, "ffmpeg", ">=6.0", "系统工具", 1, "音频解码"),
    (15, 12, "osv-scanner", ">=1.6.0", "系统工具", 1, "漏洞库查询"),
    (16, 13, "scikit-learn", ">=1.4.0", "python库", 1, "意图分类模型"),
]))

tag_rel = [(1, 1), (1, 2), (1, 3), (1, 5), (1, 6), (1, 10),
           (2, 1), (2, 5), (2, 8),
           (3, 3), (3, 7), (3, 9), (3, 11), (3, 12),
           (4, 6), (4, 9), (4, 11),
           (5, 4), (5, 7), (5, 8), (5, 13),
           (6, 1), (6, 2), (6, 3), (6, 5), (6, 10), (6, 13),
           (7, 8), (8, 9), (9, 12), (10, 12)]
tag_rows = [(i + 1, t[0], t[1]) for i, t in enumerate(tag_rel)]
tag_usage = {}
for _, tag_id, _s in [(0, a, b) for a, b in tag_rel]:
    tag_usage[tag_id] = tag_usage.get(tag_id, 0) + 1

DATA.append(("skill_tag", ["id", "tag_name", "color", "tag_type", "usage_count"], [
    (1, "官方", "#409EFF", "system", tag_usage.get(1, 0)),
    (2, "热门", "#F56C6C", "system", tag_usage.get(2, 0)),
    (3, "开源", "#67C23A", "system", tag_usage.get(3, 0)),
    (4, "免配置", "#909399", "system", tag_usage.get(4, 0)),
    (5, "需API Key", "#E6A23C", "system", tag_usage.get(5, 0)),
    (6, "高频", "#409EFF", "system", tag_usage.get(6, 0)),
    (7, "多模态", "#9B59B6", "custom", tag_usage.get(7, 0)),
    (8, "轻量", "#67C23A", "custom", tag_usage.get(8, 0)),
    (9, "企业级", "#E6A23C", "custom", tag_usage.get(9, 0)),
    (10, "新上架", "#F56C6C", "custom", tag_usage.get(10, 0)),
]))

DATA.append(("skill_tag_rel", ["id", "tag_id", "skill_id"], tag_rows))

DATA.append(("prompt_template",
    ["id", "template_code", "template_name", "scene", "model_type", "content", "variables", "version_no", "status", "usage_count"], [
    (1, "PT-001", "代码审查专家", "code_review", "gpt-4o",
     "你是一名资深的 {language} 工程师，请按以下清单审查下面的代码：\n1. 正确性与边界条件\n2. 安全风险（注入、越权、敏感信息泄露）\n3. 性能与资源开销\n4. 可读性与命名\n请逐条给出【位置 / 问题 / 建议】，最后给出总体结论。\n\n待审查代码：\n{code}",
     "language,code,focus", "v2.1", 1, 1240),
    (2, "PT-002", "会议纪要整理", "meeting_minutes", "gpt-4o",
     "请把下面的会议转写稿整理为会议纪要，包含四部分：\n一、会议主题与参会人\n二、讨论要点（分条、去口语化）\n三、形成的决议\n四、待办事项（事项 / 责任人 / 截止时间）\n\n参会人：{attendees}\n转写稿：\n{transcript}",
     "transcript,attendees", "v1.4", 1, 980),
    (3, "PT-003", "电商详情页文案", "product_copy", "gpt-4o-mini",
     "你是电商文案策划。请为「{product_name}」撰写详情页文案，突出卖点：{selling_points}，语气风格：{tone}。输出包含：主标题、3 条卖点短句、使用场景描述、规格参数说明。",
     "product_name,selling_points,tone", "v1.2", 1, 760),
    (4, "PT-004", "周报生成", "weekly_report", "general",
     "请根据以下内容生成本周工作周报，结构为：本周完成 / 关键数据 / 风险与阻塞 / 下周计划。语言简洁，避免流水账。\n本周完成：{done_list}\n风险：{risks}\n下周计划：{next_week}",
     "done_list,risks,next_week", "v1.1", 1, 540),
    (5, "PT-005", "数据洞察解读", "data_insight", "reasoning",
     "你是数据分析师。以下是数据集 `{dataset}` 在指标 {metric} 上的结果（按 {dimension} 拆分）：\n{result_table}\n请指出：1）最显著的变化及幅度；2）可能的原因假设；3）需要进一步验证的数据。不要编造未提供的数据。",
     "dataset,metric,dimension,result_table", "v2.0", 1, 410),
    (6, "PT-006", "SQL 生成助手", "text_to_sql", "code",
     "请根据下面的表结构生成一条只读的 MySQL 查询，解决业务问题。只输出 SQL，并用注释说明关键步骤。\n表结构：\n{schema}\n业务问题：{question}",
     "schema,question", "v1.3", 1, 620),
    (7, "PT-007", "客服话术润色", "cs_polish", "chat",
     "请把下面这句客服回复改写得更专业、更有同理心，保留原意与承诺的时限，不要添加未确认的补偿方案。品牌语气：{brand_tone}。\n原始回复：{draft}",
     "draft,brand_tone", "v1.0", 1, 330),
    (8, "PT-008", "招标文件要点抽取", "bid_extract", "long-text",
     "请从下面的招标公告中抽取以下字段并以 JSON 返回：项目名称、采购人、预算金额、投标截止时间、资质要求、是否接受联合体。字段缺失时填 null，不要推测。\n公告原文：\n{document}",
     "document", "v1.0", 0, 120),
]))

DATA.append(("prompt_version",
    ["id", "template_id", "version_no", "content", "change_note", "is_active", "operator_name"], [
    (1, 1, "v1.9", "你是一名资深工程师，请审查以下代码：\n{code}", "初版：基础审查清单", 0, "林晓"),
    (2, 1, "v2.0", "你是一名资深的 {language} 工程师，请按正确性、安全、性能、可读性四个维度审查：\n{code}", "增加语言变量与四维清单", 0, "张珂"),
    (3, 1, "v2.1", "你是一名资深的 {language} 工程师，请按以下清单审查下面的代码……\n待审查代码：\n{code}", "补充 focus 变量与输出格式约束", 1, "张珂"),
    (4, 2, "v1.3", "请把下面的会议转写整理为纪要：\n{transcript}", "初版", 0, "周宁"),
    (5, 2, "v1.4", "请把下面的会议转写稿整理为会议纪要，包含主题、要点、决议、待办……", "新增参会人变量与待办责任人字段", 1, "周宁"),
    (6, 3, "v1.2", "你是电商文案策划，为 {product_name} 撰写详情页文案……", "增加语气风格变量", 1, "陈可"),
    (7, 4, "v1.1", "请根据以下内容生成本周工作周报……", "调整输出结构为四段式", 1, "苏禾"),
    (8, 5, "v2.0", "你是数据分析师，请解读数据集 {dataset} 在指标 {metric} 上的结果……", "增加禁止编造约束", 1, "何川"),
    (9, 6, "v1.3", "请根据下面的表结构生成一条只读的 MySQL 查询……", "限定只读并输出注释", 1, "郑楠"),
    (10, 7, "v1.0", "请把下面这句客服回复改写得更专业、更有同理心……", "初版", 1, "白露"),
    (11, 8, "v1.0", "请从下面的招标公告中抽取以下字段并以 JSON 返回……", "初版，待灰度验证", 1, "顾言"),
    (12, 6, "v1.2", "请根据表结构生成 SQL：\n{schema}\n{question}", "未限定只读，已废弃", 0, "郑楠"),
]))

DATA.append(("prompt_variable",
    ["id", "template_id", "var_name", "var_type", "default_value", "is_required", "description"], [
    (1, 1, "language", "string", "Java", 1, "待审查代码的编程语言"),
    (2, 1, "code", "text", "", 1, "待审查的代码片段或 diff"),
    (3, 1, "focus", "string", "安全与性能", 0, "本次审查重点关注的方向"),
    (4, 2, "transcript", "text", "", 1, "会议录音转写稿"),
    (5, 2, "attendees", "string", "", 0, "参会人列表，逗号分隔"),
    (6, 3, "product_name", "string", "", 1, "商品名称"),
    (7, 3, "selling_points", "text", "", 1, "核心卖点，每行一条"),
    (8, 3, "tone", "string", "亲切", 0, "文案语气风格"),
    (9, 4, "done_list", "text", "", 1, "本周完成事项"),
    (10, 4, "risks", "text", "", 0, "风险与阻塞"),
    (11, 4, "next_week", "text", "", 0, "下周计划"),
    (12, 5, "dataset", "string", "", 1, "数据集名称"),
    (13, 5, "metric", "string", "", 1, "分析指标，如 GMV、复购率"),
    (14, 5, "dimension", "string", "", 1, "拆分维度，如渠道、地区"),
    (15, 5, "result_table", "text", "", 1, "查询结果表格"),
    (16, 6, "schema", "text", "", 1, "相关表结构与字段注释"),
    (17, 6, "question", "text", "", 1, "业务问题"),
    (18, 7, "draft", "text", "", 1, "客服原始回复"),
    (19, 7, "brand_tone", "string", "专业、亲切", 0, "品牌语气要求"),
    (20, 8, "document", "text", "", 1, "招标公告原文"),
]))

DATA.append(("prompt_example",
    ["id", "template_id", "title", "input_text", "output_text", "model_name"], [
    (1, 1, "审查含 SQL 注入风险的查询方法", "language=Python\ncode=def get_user(uid): sql = 'select * from user where id=%s' % uid; return db.execute(sql)",
     "【第 2 行 / 安全问题 / 字符串拼接 SQL 存在注入风险，改用参数化查询：db.execute('select * from user where id=%s', (uid,))】总体结论：不建议合并。", "gpt-4o"),
    (2, 2, "产品周会纪要整理", "transcript=……本周转化率环比提升 8%，下周三前完成新手引导改版……",
     "会议主题：产品周会；决议：新手引导改版下周三上线；待办：改版验收 / 王越 / 2026-07-02。", "gpt-4o"),
    (3, 3, "保温杯详情页文案", "product_name=轻量保温杯 500ml；selling_points=316 不锈钢内胆、24 小时保温、仅重 230g；tone=清爽",
     "主标题：230 克的轻，24 小时的暖。卖点短句：……", "gpt-4o-mini"),
    (4, 4, "研发周报生成", "done_list=完成技能版本灰度；risks=OCR 识别耗时偏高；next_week=优化批处理",
     "一、本周完成：完成技能版本灰度发布，覆盖 5% 流量……", "gpt-4o-mini"),
    (5, 5, "GMV 下滑原因解读", "dataset=ads_trade_daily；metric=GMV；dimension=channel；result_table=自然搜索 128.4 万（-12.6%）…",
     "1）最显著变化：自然搜索渠道 GMV 环比下降 12.6%……", "deepseek-v3"),
    (6, 6, "近 30 天新增用户数", "schema=user(id, created_at, channel)；question=近 30 天各渠道新增用户数",
     "SELECT channel, COUNT(*) AS new_users\nFROM user\nWHERE created_at >= DATE_SUB(CURDATE(), INTERVAL 30 DAY)\nGROUP BY channel;", "deepseek-v3"),
    (7, 7, "退款投诉回复润色", "draft=你的退款我们看到了，等着吧。；brand_tone=专业、亲切",
     "非常抱歉给您带来不便。您的退款申请已受理，我们将在 3 个工作日内原路退回，到账后会有短信提醒。", "qwen-max"),
    (8, 8, "招标公告要点抽取", "document=某市政务云平台扩容项目招标公告：预算金额 860 万元，投标截止 2026-07-20 09:30……",
     "{\"project\":\"某市政务云平台扩容项目\",\"budget\":8600000,\"deadline\":\"2026-07-20 09:30\"}", "gpt-4o"),
]))

DATA.append(("eval_dataset",
    ["id", "dataset_name", "skill_id", "description", "case_count", "status", "owner"], [
    (1, "代码审查基准集 v2", 3, "覆盖安全漏洞、性能隐患、可读性三类问题共 30 个真实 PR 片段", 30, 1, "林晓"),
    (2, "文档抽取回归集", 2, "40 份合同、发票与扫描件，核对表格与字段还原准确率", 40, 1, "王越"),
    (3, "SQL 准确性评测集", 4, "120 道自然语言问数题，来自经营分析真实提问", 120, 1, "何川"),
    (4, "浏览器任务基准集", 5, "20 个典型网页流程：登录、导出、筛选、下单回放", 20, 1, "陈可"),
    (5, "IM 卡片渲染回归集", 6, "200 条历史指令与预期飞书卡片结构", 200, 1, "周宁"),
    (6, "图像生成审美评测集", 8, "50 组提示词，从语义一致性、构图、光影三项打分", 50, 1, "周宁"),
]))

DATA.append(("eval_case",
    ["id", "dataset_id", "input_text", "expected_output", "scoring_rule", "difficulty", "tags"], [
    (1, 1, "def get_user(uid):\n    sql = 'select * from user where id=%s' % uid\n    return db.execute(sql)",
     "指出字符串拼接导致 SQL 注入，应改为参数化查询", "keyword_match", "简单", "安全,SQL注入"),
    (2, 1, "def close(f):\n    data = f.read()\n    return data",
     "指出文件句柄未关闭，应使用 with 上下文管理", "keyword_match", "简单", "资源泄漏"),
    (3, 1, "if (map.isEmpty()) { map.put(k, v); } 在多线程环境下使用 HashMap",
     "指出 HashMap 并发写存在线程安全问题，应先检查再写入并加锁或改用 ConcurrentHashMap 的原子方法", "llm_judge", "困难", "并发,集合"),
    (4, 2, "发票扫描件：购买方 杭州云栖科技有限公司，价税合计 ￥12,860.00，开票日期 2026-06-12",
     "购买方=杭州云栖科技有限公司；金额=12860.00；开票日期=2026-06-12", "exact_match", "中等", "发票,OCR"),
    (5, 2, "合同第 3.2 条：甲方应在验收合格后 15 个工作日内支付合同总额的 60%",
     "付款条件=验收合格后 15 个工作日内；比例=60%", "exact_match", "中等", "合同,条款"),
    (6, 3, "统计近 7 天各渠道的新增用户数",
     "SELECT channel, COUNT(*) FROM user WHERE created_at >= DATE_SUB(CURDATE(), INTERVAL 7 DAY) GROUP BY channel", "exec_result_match", "容易", "SQL,留存"),
    (7, 3, "按周计算 6 月的复购率",
     "按 WEEK(created_at) 分组，复购率 = 购买≥2 次用户数 / 购买用户数", "exec_result_match", "中等", "SQL,复购"),
    (8, 3, "各月客单价是多少",
     "SELECT DATE_FORMAT(pay_time,'%Y-%m') m, SUM(amount)/COUNT(DISTINCT user_id) FROM orders WHERE status=2 GROUP BY m", "exec_result_match", "中等", "SQL,客单价"),
    (9, 4, "登录供应商后台，进入对账中心，导出 6 月对账单",
     "完成登录 → 点击对账中心 → 设置账期 2026-06 → 点击导出并等待下载完成", "trajectory_match", "中等", "后台,导出"),
    (10, 4, "在 1688 搜索「不锈钢保温杯」，抓取前 20 条商品的名称与价格",
     "打开搜索页 → 提取 20 条商品卡片的标题和价格 → 输出结构化列表", "trajectory_match", "困难", "抓取,电商"),
    (11, 5, "向「研发告警群」发送一条包含服务名、错误码、发生时间三个字段的告警卡片",
     "调用飞书发送 interactive 卡片，三个字段齐全且群聊 ID 正确", "exact_match", "容易", "卡片,通知"),
    (12, 6, "赛博朋克风格的城市夜景，霓虹灯下雨后的街道，电影感光影",
     "评分 ≥ 4.0：主题符合、构图完整、无明显畸形", "llm_judge", "中等", "文生图"),
]))

DATA.append(("eval_task",
    ["id", "task_name", "dataset_id", "skill_version", "model_name", "status", "start_time", "end_time", "score"], [
    (1, "代码审查基准集-2026Q2 回归", 1, "code-reviewer@3.1.0", "gpt-4o", 1, "2026-06-20 09:00:00", "2026-06-20 10:12:00", 86.50),
    (2, "文档抽取精度评测", 2, "pdf-extractor@1.8.2", "deepseek-v3", 1, "2026-06-21 14:00:00", "2026-06-21 14:48:00", 91.20),
    (3, "自然语言问数准确率", 3, "sql-analyst@2.0.4", "gpt-4o", 1, "2026-06-22 10:00:00", "2026-06-22 11:05:00", 78.40),
    (4, "浏览器任务成功率", 4, "browser-pilot@1.4.0", "claude-3.7-sonnet", 1, "2026-06-22 15:00:00", "2026-06-22 16:30:00", 82.00),
    (5, "IM 卡片渲染回归", 5, "feishu-notify@1.1.5", "qwen-max", 1, "2026-06-23 09:30:00", "2026-06-23 09:58:00", 96.00),
    (6, "图像生成审美评测（暂停）", 6, "image-gen-studio@2.2.1", "gpt-4o", 0, "2026-06-24 10:00:00", "2026-06-24 11:20:00", 81.50),
]))

DATA.append(("eval_result",
    ["id", "task_id", "case_id", "output_text", "score", "passed", "latency_ms", "error_msg"], [
    (1, 1, 1, "指出第 2 行字符串拼接存在 SQL 注入，应改为参数化查询", 92.00, 1, 1830, None),
    (2, 1, 3, "仅指出应使用 ConcurrentHashMap，未说明复合操作的原子性", 45.00, 0, 2210, "未覆盖并发复合操作竞态条件"),
    (3, 2, 4, "购买方=杭州云栖科技有限公司；金额=12860.00；开票日期=2026-06-12", 96.00, 1, 3120, None),
    (4, 2, 5, "付款条件=验收合格后 15 个工作日内；比例=60%", 88.00, 1, 2980, None),
    (5, 3, 6, "SELECT channel, COUNT(*) FROM user WHERE created_at >= DATE_SUB(CURDATE(), INTERVAL 7 DAY) GROUP BY channel", 100.00, 1, 1450, None),
    (6, 3, 7, "按天分组统计了复购率，未按周聚合", 40.00, 0, 1620, "时间维度错误：应为按周分组"),
    (7, 3, 8, "各月客单价 SQL 结果与标准答案一致", 95.00, 1, 1510, None),
    (8, 4, 9, "登录 → 对账中心 → 导出 6 月对账单，下载完成", 100.00, 1, 15800, None),
    (9, 4, 10, "已打开搜索页，第 12 条商品卡片定位超时", 30.00, 0, 30200, "超时：页面懒加载导致元素未出现"),
    (10, 5, 11, "告警卡片发送成功，服务名/错误码/发生时间字段齐全", 100.00, 1, 480, None),
    (11, 6, 12, "主题符合赛博朋克设定，光影层次清晰，构图完整", 81.50, 1, 4320, None),
    (12, 1, 2, "指出文件句柄未关闭", 90.00, 1, 1900, None),
]))

DATA.append(("agent_model",
    ["id", "model_name", "provider", "base_url", "api_key", "max_tokens", "temperature", "status"], [
    (1, "gpt-4o", "OpenAI", "https://api.openai.com/v1", "sk-proj-****************7f3a", 128000, 0.70, 1),
    (2, "claude-3.7-sonnet", "Anthropic", "https://api.anthropic.com/v1", "sk-ant-****************c21d", 200000, 0.50, 1),
    (3, "deepseek-v3", "DeepSeek", "https://api.deepseek.com/v1", "sk-****************9b6e", 64000, 0.60, 1),
    (4, "qwen-max", "阿里云百炼", "https://dashscope.aliyuncs.com/compatible-mode/v1", "sk-****************4a90", 32000, 0.70, 1),
    (5, "glm-4-plus", "智谱 AI", "https://open.bigmodel.cn/api/paas/v4", "id.secret-****************2e8c", 128000, 0.50, 1),
    (6, "doubao-pro-32k", "火山方舟", "https://ark.cn-beijing.volces.com/api/v3", "ak-****************d5f1", 32768, 0.60, 0),
]))

DATA.append(("agent_profile",
    ["id", "agent_code", "agent_name", "avatar", "description", "model_name", "system_prompt", "status", "owner"], [
    (1, "AGT-20260001", "行业调研助手", "/avatars/researcher.png", "自动检索公开资料，输出带引用的调研报告",
     "gpt-4o", "你是行业调研助手。回答前必须先检索再作答，所有事实性结论都要给出处；找不到依据时明确说明。", 1, "林晓"),
    (2, "AGT-20260002", "代码搭子", "/avatars/coder.png", "读仓库、改代码、跑测试并提交 PR",
     "claude-3.7-sonnet", "你是团队里的资深工程师。动手前先阅读相关文件与测试，修改保持最小影响面，提交前必须运行受影响模块的测试。", 1, "张珂"),
    (3, "AGT-20260003", "数据管家", "/avatars/analyst.png", "连接业务库回答经营指标问题",
     "deepseek-v3", "你是数据分析师。只允许生成只读 SQL；回答需附上口径说明与数据时间范围，数字保留两位小数。", 1, "何川"),
    (4, "AGT-20260004", "客服小助", "/avatars/support.png", "处理售前咨询与售后工单分流",
     "qwen-max", "你是客服坐席助手。先共情再给方案，不确定的政策不要承诺；涉及退款、赔付的工单路由到人工。", 1, "白露"),
    (5, "AGT-20260005", "公文写作助手", "/avatars/writer.png", "起草通知、总结与汇报材料",
     "glm-4-plus", "你是办公室文秘。按公文格式起草，语言庄重简洁，结构为标题、主送、正文、落款。", 1, "苏禾"),
    (6, "AGT-20260006", "会议助理", "/avatars/meeting.png", "约会议、发纪要、跟进待办",
     "gpt-4o", "你是会议助理。会前整理议程与材料，会后 10 分钟内发出纪要与待办清单，并标注责任人。", 1, "周宁"),
    (7, "AGT-20260007", "运维哨兵", "/avatars/ops.png", "巡检告警、定位故障并给出处置建议",
     "deepseek-v3", "你是值班 SRE。收到告警先查最近变更与依赖状态，按影响面定级，输出处置步骤与回滚方案。", 1, "陈可"),
    (8, "AGT-20260008", "运营小编", "/avatars/editor.png", "生成公众号与小红书内容并完成排版",
     "doubao-pro-32k", "你是新媒体运营。标题要有吸引力但不夸大，正文口语化，结尾给明确的行动指引。", 0, "郑楠"),
]))

DATA.append(("agent_skill_bind",
    ["id", "agent_id", "skill_id", "version_no", "is_enabled", "priority", "config_json"], [
    (1, 1, 1, "2.3.0", 1, 1, "{\"engine\":\"auto\",\"maxResults\":8}"),
    (2, 1, 5, "1.4.0", 1, 2, "{\"headless\":true,\"timeout\":30}"),
    (3, 2, 3, "3.1.0", 1, 1, "{\"rules\":\"team-default\"}"),
    (4, 2, 9, "1.0.9", 1, 2, "{\"language\":\"zh\"}"),
    (5, 2, 12, "2.4.0", 0, 3, "{\"failOn\":\"high\"}"),
    (6, 3, 4, "2.0.4", 1, 1, "{\"readonly\":true,\"maxRows\":500}"),
    (7, 3, 11, "1.3.0", 1, 2, "{}"),
    (8, 4, 13, "1.2.0", 1, 1, "{\"confidenceThreshold\":0.6}"),
    (9, 5, 2, "1.8.2", 1, 1, "{\"ocr\":true}"),
    (10, 6, 10, "1.9.3", 1, 1, "{\"speaker\":true,\"language\":\"zh\"}"),
    (11, 6, 6, "1.1.5", 1, 2, "{\"defaultChat\":\"产品研发群\"}"),
    (12, 7, 12, "2.4.0", 1, 1, "{\"failOn\":\"high\"}"),
    (13, 7, 6, "1.1.5", 1, 2, "{\"defaultChat\":\"运维告警群\"}"),
    (14, 8, 7, "1.6.0", 1, 1, "{\"theme\":\"clean\"}"),
    (15, 8, 8, "2.2.1", 1, 2, "{\"size\":\"1024x1024\"}"),
]))

DATA.append(("agent_channel",
    ["id", "agent_id", "channel_type", "channel_name", "endpoint", "status", "last_heartbeat"], [
    (1, 1, "web", "官网网页对话窗", "/chat/agent-0001", 1, "2026-06-29 09:58:12"),
    (2, 2, "vscode", "VS Code 插件", "/ide/agent-0002", 1, "2026-06-29 09:57:40"),
    (3, 3, "api", "开放 API", "/openapi/v1/agents/0003", 1, "2026-06-29 09:58:05"),
    (4, 4, "wecom", "企业微信应用", "/wecom/agent-0004", 1, "2026-06-29 09:56:30"),
    (5, 5, "feishu", "飞书机器人", "/feishu/agent-0005", 1, "2026-06-29 09:57:55"),
    (6, 6, "dingtalk", "钉钉群机器人", "/dingtalk/agent-0006", 1, "2026-06-29 09:55:18"),
    (7, 7, "webhook", "告警 Webhook", "/hooks/agent-0007", 1, "2026-06-29 09:58:00"),
    (8, 8, "wechat_mp", "微信公众号", "/mp/agent-0008", 0, "2026-06-26 18:20:44"),
]))

DATA.append(("dist_channel",
    ["id", "channel_code", "channel_name", "channel_type", "description", "status"], [
    (1, "GH", "GitHub Releases", "github", "主分发渠道，提供源码与各版本 Release 包", 1),
    (2, "NPM", "npm Registry", "npm", "面向 Node 生态的 SDK 包", 1),
    (3, "SKILLHUB", "技能市场", "marketplace", "技能市场默认上架渠道，支持一键安装", 1),
    (4, "SITE", "官网下载站", "official", "面向终端用户的安装包下载", 1),
    (5, "MIRROR", "国内镜像站", "mirror", "国内加速镜像，同步周期 10 分钟", 1),
    (6, "PRIVATE", "企业私有仓库", "private", "企业版离线技能分发，需授权访问", 0),
]))

DATA.append(("client_device",
    ["id", "device_code", "device_name", "client_type", "os_version", "last_online", "status"], [
    (1, "DEV-A01", "张珂的 MacBook Pro", "desktop", "macOS 15.3", "2026-06-29 09:52:10", 1),
    (2, "DEV-A02", "陈可的 Windows 台式机", "desktop", "Windows 11 23H2", "2026-06-29 09:40:02", 1),
    (3, "CLI-B01", "构建服务器 cli-runner-03", "cli", "Ubuntu 22.04", "2026-06-29 09:58:00", 1),
    (4, "IDE-C01", "张珂的 VS Code", "ide", "VS Code 1.96 (Windows)", "2026-06-29 09:51:33", 1),
    (5, "IDE-C02", "林晓的 Cursor", "ide", "Cursor 0.45 (macOS)", "2026-06-29 09:36:21", 1),
    (6, "WX-D01", "运营部企业手机", "mobile", "iOS 18.2", "2026-06-28 19:12:40", 1),
    (7, "WX-D02", "客服值班手机", "mobile", "Android 15", "2026-06-20 08:31:05", 0),
    (8, "SRV-E01", "私有化部署节点 srv-01", "server", "CentOS 7.9", "2026-06-29 09:57:30", 1),
]))

DATA.append(("skill_release",
    ["id", "skill_id", "release_no", "release_channel", "release_note", "status", "released_at"], [
    (1, 1, "REL-20260618-01", "stable", "2.3.0 正式发布：多引擎路由与结果去重", 1, "2026-06-18 10:30:00"),
    (2, 1, "REL-20260625-02", "beta", "2.4.0-beta：试验图片搜索能力", 0, "2026-06-25 18:00:00"),
    (3, 5, "REL-20260612-01", "stable", "1.4.0 正式发布：升级 Playwright 1.45", 1, "2026-06-12 09:50:00"),
    (4, 8, "REL-20260615-01", "stable", "2.2.1 修复高并发下显存泄漏", 1, "2026-06-15 13:30:00"),
    (5, 3, "REL-20260605-01", "stable", "3.1.0 新增 Java / Go 规则集", 1, "2026-06-05 12:00:00"),
    (6, 13, "REL-20260509-01", "stable", "1.2.0 支持 42 类工单意图", 1, "2026-05-09 10:10:00"),
    (7, 4, "REL-20260602-01", "rc", "2.0.4-rc1 支持 ClickHouse 方言", 0, "2026-06-02 14:40:00"),
    (8, 10, "REL-20260530-01", "stable", "1.9.3 支持中英双语转写", 1, "2026-05-30 18:00:00"),
]))

DATA.append(("skill_install",
    ["id", "skill_id", "version_no", "device_id", "client_type", "installed_at", "status"], [
    (1, 1, "2.3.0", 1, "desktop", "2026-06-18 11:02:00", 1),
    (2, 5, "1.4.0", 1, "desktop", "2026-06-12 10:15:00", 1),
    (3, 3, "3.1.0", 4, "ide", "2026-06-05 15:20:00", 1),
    (4, 9, "1.0.9", 4, "ide", "2026-05-22 10:05:00", 1),
    (5, 12, "2.4.0", 3, "cli", "2026-06-16 12:00:00", 1),
    (6, 8, "2.2.1", 2, "desktop", "2026-06-16 09:40:00", 1),
    (7, 10, "1.9.3", 1, "desktop", "2026-06-01 14:10:00", 1),
    (8, 6, "1.1.5", 3, "cli", "2026-06-08 11:30:00", 0),
    (9, 13, "1.2.0", 8, "server", "2026-05-10 09:00:00", 1),
    (10, 4, "2.0.4", 3, "cli", "2026-06-03 16:45:00", 1),
    (11, 7, "1.6.0", 6, "mobile", "2026-06-20 10:20:00", 1),
    (12, 2, "1.8.2", 5, "ide", "2026-05-31 09:15:00", 1),
]))

DATA.append(("call_record",
    ["id", "skill_id", "agent_id", "request_no", "input_text", "output_text", "status", "latency_ms", "token_usage", "called_at"], [
    (1, 1, 1, "REQ-20260628-0001", "2026 年国内 AI Agent 市场规模与增速", "据 IDC 与艾瑞公开报告：2026 年国内 AI Agent 市场规模约 268 亿元，同比增长 62%（来源 3 条，已附链接）", 1, 1840, 3200, "2026-06-28 09:12:30"),
    (2, 3, 2, "REQ-20260628-0002", "审查 PR #128：订单超时关闭逻辑", "发现 2 个问题：1）定时任务未加分布式锁，多实例会重复关单；2）关闭订单后未释放优惠券", 1, 2610, 4800, "2026-06-28 09:40:12"),
    (3, 4, 3, "REQ-20260628-0003", "统计近 30 天各渠道新增用户数", "SELECT channel, COUNT(*) AS new_users FROM user WHERE created_at >= DATE_SUB(CURDATE(), INTERVAL 30 DAY) GROUP BY channel；结果：自然搜索 12,480 / 应用商店 9,320 / 社媒投放 6,150", 1, 2100, 1450, "2026-06-28 10:02:45"),
    (4, 5, 1, "REQ-20260628-0004", "打开供应商后台导出 6 月对账单", "已完成：登录 → 对账中心 → 账期 202606 → 导出对账单_202606.pdf（2.1MB）", 1, 15400, 2300, "2026-06-28 10:30:09"),
    (5, 13, 4, "REQ-20260628-0005", "客户反馈：订单已付款但未发货，要求今天给出答复", "分类：物流履约-延迟发货；优先级：高；路由：仓储物流组；建议回复：已为您升级催促……", 1, 620, 380, "2026-06-28 10:44:18"),
    (6, 10, 6, "REQ-20260628-0006", "整理 6 月 28 日产品评审会录音", "纪要：评审通过新版新手引导方案，保留原注册流程作为灰度对照；待办 4 项（含责任人）", 1, 9800, 5600, "2026-06-28 11:20:00"),
    (7, 8, 8, "REQ-20260628-0007", "赛博朋克风格的城市夜景，霓虹灯下雨后的街道，电影感", "已生成 2 张 1024×1024 图片：/files/gen/20260628/a1.png、/files/gen/20260628/a2.png", 1, 4320, 210, "2026-06-28 14:05:33"),
    (8, 12, 7, "REQ-20260628-0008", "扫描 payment-service 的依赖清单", "发现 3 个高危依赖：log4j-core 2.14.1（CVE-2021-44228）、fastjson 1.2.68、snakeyaml 1.30；建议升级路径见报告", 1, 3380, 1720, "2026-06-28 15:10:50"),
    (9, 1, 1, "REQ-20260628-0009", "帮我查一下 2026 年世界人工智能大会的召开时间", "", 0, 30020, 0, "2026-06-28 16:22:05"),
    (10, 2, 5, "REQ-20260628-0010", "提取《关于推进数据要素市场化配置的实施意见》中的主要目标与部门分工", "已提取 5 章 18 条要点，输出 Markdown 与 JSON（含原文段落定位）", 1, 5120, 6900, "2026-06-28 16:48:30"),
    (11, 6, 6, "REQ-20260628-0011", "把周会结论发到「产品研发群」", "已发送卡片消息（msg_id: om_8f2c9a10d3e4）", 1, 480, 160, "2026-06-28 17:05:11"),
    (12, 7, 8, "REQ-20260628-0012", "把《Agent 落地实践》排版并推送到草稿箱", "排版完成，已推送至公众号草稿箱（draft_id: 1024）", 1, 1930, 1240, "2026-06-28 17:40:26"),
]))

DATA.append(("call_error",
    ["id", "call_id", "error_code", "error_msg", "stack_trace", "occurred_at", "is_handled"], [
    (1, 9, "WEB_SEARCH_TIMEOUT", "上游搜索接口 30s 未返回", "Traceback (most recent call last):\n  File handler.py:112 in search\nrequests.exceptions.Timeout: Read timed out.", "2026-06-28 16:22:35", 0),
    (2, 4, "BROWSER_SELECTOR_MISSING", "未找到元素 #export-btn，页面疑似改版", "playwright._impl._errors.TimeoutError: Locator.click: Timeout 10000ms exceeded.", "2026-06-28 10:30:40", 1),
    (3, 7, "IMAGE_GEN_RATE_LIMIT", "绘图服务触发限流（RPM 60），已自动重试 1 次", "HTTP 429 Too Many Requests: retry-after=2", "2026-06-28 14:05:38", 1),
    (4, 2, "CODE_DIFF_TOO_LARGE", "diff 超过 5 万行，已截断为前 200 个文件", "WARN diff size 52310 lines > limit 50000, truncated", "2026-06-28 09:40:20", 1),
    (5, 6, "ASR_MODEL_OOM", "转写进程内存超过 2GB 上限被终止", "MemoryError: Unable to allocate 2.1 GiB for whisper decoder", "2026-06-28 11:20:45", 0),
    (6, 5, "CLASSIFY_LOW_CONFIDENCE", "意图置信度 0.42 低于阈值 0.6，已转人工", "WARN confidence 0.42 < threshold 0.6, fallback to human", "2026-06-28 10:44:26", 1),
    (7, 8, "REGISTRY_UNREACHABLE", "Maven 私服连接超时，已使用本地缓存完成扫描", "ConnectException: nexus.internal:8081 connect timed out", "2026-06-28 15:11:02", 0),
    (8, 12, "WECHAT_TOKEN_EXPIRED", "公众号 access_token 过期，已刷新后重试成功", "errcode=40001 invalid credential, access_token is invalid", "2026-06-28 17:40:30", 1),
]))

DATA.append(("call_stat",
    ["id", "stat_date", "skill_id", "call_count", "success_count", "fail_count", "avg_latency"], [
    (1, "2026-06-27", 1, 15200, 15012, 188, 1650),
    (2, "2026-06-28", 1, 15840, 15602, 238, 1720),
    (3, "2026-06-27", 5, 9320, 9150, 170, 14200),
    (4, "2026-06-28", 5, 9610, 9430, 180, 14850),
    (5, "2026-06-27", 3, 4110, 4058, 52, 2480),
    (6, "2026-06-28", 3, 4260, 4201, 59, 2510),
    (7, "2026-06-27", 8, 3050, 2962, 88, 4120),
    (8, "2026-06-28", 8, 3180, 3095, 85, 4060),
    (9, "2026-06-27", 4, 2240, 2196, 44, 2080),
    (10, "2026-06-28", 4, 2310, 2268, 42, 2110),
    (11, "2026-06-27", 13, 6840, 6790, 50, 590),
    (12, "2026-06-28", 13, 7025, 6978, 47, 605),
]))

DATA.append(("alert_rule",
    ["id", "rule_name", "metric", "threshold", "compare_op", "alert_level", "notify_channel", "is_enabled"], [
    (1, "调用失败率过高", "call_failure_rate", 5.00, ">", "critical", "企业微信", 1),
    (2, "平均响应超时", "avg_latency_ms", 15000.00, ">", "warning", "飞书", 1),
    (3, "单日调用量骤降", "daily_call_drop_pct", 30.00, ">", "warning", "飞书", 1),
    (4, "审核积压超过阈值", "pending_review_count", 20.00, ">", "warning", "企业微信", 1),
    (5, "新增高危漏洞", "high_risk_vuln_cnt", 0.00, ">", "critical", "短信", 1),
    (6, "安装量异常波动", "install_spike_pct", 300.00, ">", "info", "站内信", 0),
]))

DATA.append(("review_submission",
    ["id", "skill_id", "version_no", "submitter", "submit_note", "status", "submitted_at"], [
    (1, 1, "2.3.0", "林晓", "多引擎路由重构，请重点看超时降级与去重逻辑", 3, "2026-06-10 10:00:00"),
    (2, 5, "1.4.0", "陈可", "升级 Playwright 至 1.45，适配 Chromium 125", 3, "2026-06-12 09:00:00"),
    (3, 8, "2.2.1", "周宁", "修复高并发下的显存泄漏，附压测报告", 3, "2026-06-15 10:30:00"),
    (4, 13, "1.2.0", "白露", "新增 42 类工单意图，补充客服知识库映射", 3, "2026-05-08 15:00:00"),
    (5, 3, "3.1.0", "张珂", "新增 Java / Go 规则集，误报率回归通过", 3, "2026-06-05 09:40:00"),
    (6, 4, "2.0.4", "何川", "支持 ClickHouse 方言与图表结论导出", 4, "2026-06-26 14:20:00"),
    (7, 7, "1.6.0", "郑楠", "新增小红书与头条排版模板", 4, "2026-06-27 11:10:00"),
    (8, 12, "2.4.0", "顾言", "接入 OSV 漏洞库，支持许可证白名单", 3, "2026-06-16 10:50:00"),
    (9, 11, "1.3.0", "苏禾", "新增地址与手机号标准化规则", 2, "2026-06-28 09:30:00"),
    (10, 6, "1.1.5", "周宁", "支持富文本卡片 v2 与按钮回调", 2, "2026-06-29 09:10:00"),
]))

DATA.append(("review_record",
    ["id", "submission_id", "reviewer", "result", "comment", "reviewed_at"], [
    (1, 1, "审核员-顾北", "通过", "超时降级逻辑清晰，建议补充熔断指标看板", "2026-06-11 10:30:00"),
    (2, 2, "审核员-顾北", "通过", "依赖升级无破坏性变更", "2026-06-13 09:50:00"),
    (3, 3, "审核员-苗青", "通过", "已复核显存回收路径，压测数据达标", "2026-06-16 14:10:00"),
    (4, 4, "审核员-苗青", "通过", "意图分类覆盖主流售后场景", "2026-05-09 11:15:00"),
    (5, 5, "审核员-顾北", "通过", "规则集误报率 1.6%，低于 2% 阈值", "2026-06-06 10:20:00"),
    (6, 6, "审核员-顾北", "驳回", "ClickHouse 方言缺少单测，退回补充", "2026-06-26 16:40:00"),
    (7, 7, "审核员-苗青", "驳回", "模板含品牌合规用语风险，请修改后重提", "2026-06-27 15:30:00"),
    (8, 8, "审核员-顾北", "通过", "漏洞库授权证明已确认", "2026-06-17 09:30:00"),
]))

DATA.append(("risk_check",
    ["id", "skill_id", "check_type", "check_result", "risk_level", "detail", "checked_at"], [
    (1, 1, "内容安全", "通过", "低", "未发现提示词注入、越权调用与敏感内容输出", "2026-06-18 09:30:00"),
    (2, 5, "权限审计", "通过", "低", "仅申请 network 与 download 目录权限，无持久化驻留", "2026-06-12 09:20:00"),
    (3, 8, "内容安全", "警告", "中", "绘图提示词缺少未成年人保护过滤词，建议接入内容审核", "2026-06-15 12:40:00"),
    (4, 13, "数据合规", "通过", "低", "工单文本先脱敏后送模，手机号与地址不落盘", "2026-05-09 09:50:00"),
    (5, 4, "数据合规", "警告", "中", "SQL 执行未强制行级权限，建议使用只读受限账号", "2026-06-02 15:00:00"),
    (6, 12, "依赖漏洞", "警告", "高", "间接依赖 log4j-core 2.14.1 存在 CVE-2021-44228", "2026-06-16 11:30:00"),
    (7, 7, "内容合规", "不通过", "高", "自动发布流程未接入人工复核，存在违规发布风险", "2026-06-19 16:00:00"),
    (8, 3, "权限审计", "通过", "低", "仅读取仓库内容与 PR 元数据，不写入远端", "2026-06-05 11:10:00"),
]))

DATA.append(("skill_favorite",
    ["id", "skill_id", "user_name", "favorited_at"], [
    (1, 1, "张珂", "2026-06-01 09:20:00"),
    (2, 5, "张珂", "2026-06-02 14:00:00"),
    (3, 3, "林晓", "2026-06-05 10:40:00"),
    (4, 4, "何川", "2026-06-08 16:20:00"),
    (5, 8, "陈可", "2026-06-10 11:30:00"),
    (6, 13, "白露", "2026-06-12 15:10:00"),
    (7, 10, "周宁", "2026-06-14 09:50:00"),
    (8, 9, "张珂", "2026-06-15 18:30:00"),
]))

DATA.append(("flow_definition",
    ["id", "flow_code", "flow_name", "description", "graph_json", "version_no", "status", "owner"], [
    (1, "FLOW-001", "竞品动态日报", "每日抓取竞品官网与社媒更新，汇总为日报推送",
     "{\"nodes\":[\"n_start\",\"n_fetch\",\"n_sum\",\"n_notify\",\"n_end\"],\"edges\":[[\"n_start\",\"n_fetch\"],[\"n_fetch\",\"n_sum\"],[\"n_sum\",\"n_notify\"],[\"n_notify\",\"n_end\"]]}", "v1.2", 1, "林晓"),
    (2, "FLOW-002", "PR 自动审查", "监听 Git 事件，自动拉取 diff 并输出审查意见",
     "{\"nodes\":[\"n_start\",\"n_review\",\"n_polish\",\"n_end\"],\"edges\":[[\"n_start\",\"n_review\"],[\"n_review\",\"n_polish\"],[\"n_polish\",\"n_end\"]]}", "v2.0", 1, "张珂"),
    (3, "FLOW-003", "客服工单分级路由", "新工单 → 意图分类 → 优先级判定 → 分派责任小组",
     "{\"nodes\":[\"n_start\",\"n_cls\",\"n_route\",\"n_notify\",\"n_end\"],\"edges\":[[\"n_start\",\"n_cls\"],[\"n_cls\",\"n_route\"],[\"n_route\",\"n_notify\"],[\"n_notify\",\"n_end\"]]}", "v1.1", 1, "白露"),
    (4, "FLOW-004", "经营周报自动生成", "取数 → 指标计算 → 洞察解读 → 邮件发送",
     "{\"nodes\":[\"n_start\",\"n_sql\",\"n_insight\",\"n_end\"],\"edges\":[[\"n_start\",\"n_sql\"],[\"n_sql\",\"n_insight\"],[\"n_insight\",\"n_end\"]]}", "v1.0", 1, "何川"),
    (5, "FLOW-005", "招标文件要点抽取", "上传招标文件 → OCR → 抽取资质/工期/预算 → 归档",
     "{\"nodes\":[\"n_start\",\"n_extract\",\"n_save\",\"n_end\"],\"edges\":[[\"n_start\",\"n_extract\"],[\"n_extract\",\"n_save\"],[\"n_save\",\"n_end\"]]}", "v1.0", 1, "苏禾"),
    (6, "FLOW-006", "舆情预警", "监测关键词命中 → 情感分析 → 高危告警",
     "{\"nodes\":[\"n_start\",\"n_watch\",\"n_alert\",\"n_end\"],\"edges\":[[\"n_start\",\"n_watch\"],[\"n_watch\",\"n_alert\"],[\"n_alert\",\"n_end\"]]}", "v0.9", 0, "陈可"),
]))

DATA.append(("flow_node",
    ["id", "flow_id", "node_key", "node_type", "node_name", "skill_id", "config_json", "pos_x", "pos_y"], [
    (1, 1, "n_start", "start", "开始", None, "{}", 80, 200),
    (2, 1, "n_fetch", "skill", "抓取竞品更新", 5, "{\"urls\":[\"https://competitor-a.example.com/news\"]}", 260, 200),
    (3, 1, "n_sum", "llm", "生成日报摘要", None, "{\"model\":\"gpt-4o\"}", 460, 200),
    (4, 1, "n_notify", "skill", "推送日报卡片", 6, "{\"chat\":\"行业情报群\"}", 660, 200),
    (5, 1, "n_end", "end", "结束", None, "{}", 860, 200),
    (6, 2, "n_start", "start", "开始", None, "{}", 80, 200),
    (7, 2, "n_review", "skill", "审查 PR diff", 3, "{\"rules\":\"team-default\"}", 260, 200),
    (8, 2, "n_polish", "llm", "整理审查意见", None, "{\"model\":\"gpt-4o\"}", 460, 200),
    (9, 2, "n_end", "end", "结束", None, "{}", 660, 200),
    (10, 3, "n_start", "start", "开始", None, "{}", 80, 200),
    (11, 3, "n_cls", "skill", "工单意图分类", 13, "{\"threshold\":0.6}", 260, 200),
    (12, 3, "n_route", "condition", "按优先级路由", None, "{\"expression\":\"priority == '高'\",\"trueNext\":\"n_notify\",\"falseNext\":\"n_end\"}", 460, 200),
    (13, 3, "n_notify", "skill", "通知责任小组", 6, "{\"chat\":\"客服调度群\"}", 660, 140),
    (14, 3, "n_end", "end", "结束", None, "{}", 860, 200),
    (15, 4, "n_start", "start", "开始", None, "{}", 80, 200),
    (16, 4, "n_sql", "skill", "指标取数", 4, "{\"dataset\":\"ads_trade_daily\"}", 260, 200),
    (17, 4, "n_insight", "llm", "洞察解读", None, "{\"model\":\"deepseek-v3\"}", 460, 200),
    (18, 4, "n_end", "end", "结束", None, "{}", 660, 200),
]))

DATA.append(("flow_run",
    ["id", "flow_id", "run_no", "input_json", "output_json", "status", "start_time", "end_time", "duration_ms"], [
    (1, 1, "RUN-20260628-0001", "{\"date\":\"2026-06-28\"}", "{\"digest\":\"共抓取 7 条竞品更新，其中 2 条为价格调整\"}", 1, "2026-06-28 09:00:00", "2026-06-28 09:01:12", 72000),
    (2, 2, "RUN-20260628-0002", "{\"pr\":128,\"repo\":\"mall/order-service\"}", "{\"comments\":2,\"blocking\":1}", 1, "2026-06-28 10:15:00", "2026-06-28 10:16:40", 100000),
    (3, 3, "RUN-20260628-0003", "{\"ticket\":\"T-20831\",\"channel\":\"wecom\"}", "{\"category\":\"物流履约-延迟发货\",\"priority\":\"高\",\"group\":\"仓储物流组\"}", 1, "2026-06-28 11:02:00", "2026-06-28 11:02:08", 8000),
    (4, 4, "RUN-20260627-0004", "{\"week\":\"2026-W26\"}", "{\"report\":\"周报已生成并发送至经营分析邮件组\"}", 1, "2026-06-27 08:30:00", "2026-06-27 08:31:25", 85000),
    (5, 5, "RUN-20260627-0005", "{\"file\":\"招标公告-政务云扩容.pdf\"}", "{\"budget\":8600000,\"deadline\":\"2026-07-20 09:30\"}", 1, "2026-06-27 14:10:00", "2026-06-27 14:11:02", 62000),
    (6, 6, "RUN-20260628-0006", "{\"keywords\":[\"数据泄露\",\"大面积故障\"]}", "{\"hits\":0}", 1, "2026-06-28 18:00:00", "2026-06-28 18:00:19", 19000),
    (7, 1, "RUN-20260627-0007", "{\"date\":\"2026-06-27\"}", "{\"digest\":\"共抓取 5 条竞品更新\"}", 1, "2026-06-27 09:00:00", "2026-06-27 09:00:58", 58000),
    (8, 2, "RUN-20260627-0008", "{\"pr\":126,\"repo\":\"mall/order-service\"}", "{\"error\":\"diff 拉取失败：仓库无访问权限\"}", 0, "2026-06-27 11:20:00", "2026-06-27 11:20:06", 6000),
]))

metric_rows = [
    ("2026-06-16", 2, 46, 38210, 0.9920, 2310),
    ("2026-06-17", 1, 48, 40150, 0.9910, 2280),
    ("2026-06-18", 3, 52, 42380, 0.9930, 2250),
    ("2026-06-19", 1, 51, 41860, 0.9900, 2340),
    ("2026-06-20", 2, 55, 44620, 0.9920, 2290),
    ("2026-06-21", 0, 49, 39870, 0.9890, 2380),
    ("2026-06-22", 0, 47, 37120, 0.9910, 2260),
    ("2026-06-23", 2, 53, 43910, 0.9930, 2240),
    ("2026-06-24", 1, 56, 45780, 0.9920, 2210),
    ("2026-06-25", 1, 58, 47230, 0.9940, 2190),
    ("2026-06-26", 0, 57, 46120, 0.9910, 2230),
    ("2026-06-27", 2, 59, 48860, 0.9920, 2170),
    ("2026-06-28", 1, 61, 50240, 0.9930, 2150),
    ("2026-06-29", 1, 62, 51860, 0.9920, 2140),
]
DATA.append(("metric_daily", ["id", "stat_date", "new_skills", "active_agents", "total_calls", "success_rate", "avg_latency"],
    [(i + 1,) + r for i, r in enumerate(metric_rows)]))

DATA.append(("rank_board",
    ["id", "board_type", "rank_no", "skill_id", "score", "period"], [
    (1, "hot", 1, 5, 98.60, "2026-W26"),
    (2, "hot", 2, 1, 96.20, "2026-W26"),
    (3, "hot", 3, 8, 94.80, "2026-W26"),
    (4, "hot", 4, 4, 91.50, "2026-W26"),
    (5, "hot", 5, 13, 89.90, "2026-W26"),
    (6, "hot", 6, 3, 88.40, "2026-W26"),
    (7, "rising", 1, 13, 92.00, "2026-06"),
    (8, "rising", 2, 8, 90.50, "2026-06"),
    (9, "rising", 3, 10, 87.30, "2026-06"),
    (10, "rating", 1, 1, 4.80, "2026-06"),
    (11, "rating", 2, 2, 4.70, "2026-06"),
    (12, "rating", 3, 5, 4.70, "2026-06"),
]))

DATA.append(("doc_article",
    ["id", "title", "skill_id", "doc_type", "content", "author", "view_count", "status", "published_at"], [
    (1, "联网搜索 Pro 快速上手指南", 1, "guide", "## 安装\n在技能市场中搜索「联网搜索 Pro」并点击安装即可。\n## 第一个查询\n调用 run 方法并传入查询语句，返回结果包含摘要与引用列表。\n## 常用参数\n- maxResults：返回结果条数，默认 5\n- site：限定站点\n- freshness：时间范围", "林晓", 18240, 1, "2026-06-18 11:00:00"),
    (2, "PDF 结构化提取：从扫描件到 JSON", 2, "tutorial", "本文介绍如何把一批扫描版合同批量转成可检索的 JSON：\n1. 准备 300dpi 以上的扫描件\n2. 配置字段抽取模板\n3. 批量运行并核对置信度低于 0.8 的字段", "王越", 12060, 1, "2026-06-03 10:00:00"),
    (3, "用浏览器自动化抓取动态网页数据", 5, "tutorial", "针对无限滚动、懒加载页面，建议使用滚动到底部 + 等待网络空闲的组合策略，并为关键元素设置显式等待。", "陈可", 15230, 1, "2026-06-14 09:30:00"),
    (4, "如何写好一个 Skill：目录结构与清单规范", None, "spec", "一个标准的技能包包含：\n- SKILL.md：用途、输入输出、权限声明\n- handler.py：入口实现\n- schema.json：参数与返回值定义\n- requirements.txt：依赖清单\n权限声明必须遵循最小必要原则。", "官方技能组", 22150, 1, "2026-05-20 10:00:00"),
    (5, "评测集构建与打分规则设计", None, "best-practice", "评测集要覆盖典型场景、边界场景与对抗场景。打分规则分为精确匹配、结果集比对、轨迹比对与模型评审四类，优先使用可复现的规则。", "何川", 8420, 1, "2026-06-10 14:00:00"),
    (6, "SQL 数据分析师接入自有数据库", 4, "guide", "为分析师配置只读账号并限制最大扫描行数后，在技能配置中填入连接串即可。建议先在小数据集上验证口径。", "何川", 6930, 1, "2026-06-04 11:00:00"),
    (7, "图像生成提示词工程 20 例", 8, "tutorial", "从主体、风格、光线、镜头四个维度组织提示词，并善用负向词排除常见瑕疵。", "周宁", 13470, 1, "2026-06-16 15:00:00"),
    (8, "技能发布与审核流程说明", None, "spec", "提交 → 安全扫描 → 人工审核 → 灰度发布 → 全量发布。审核关注内容安全、权限范围与依赖许可证三类风险。", "顾北", 5210, 1, "2026-06-01 09:00:00"),
]))

DATA.append(("doc_example",
    ["id", "skill_id", "title", "language", "code_snippet", "description", "sort_no"], [
    (1, 1, "Python：调用联网搜索并输出引用", "python", "from skills import web_search\n\nres = web_search.run(\"2026 年国内 AI Agent 市场规模\", max_results=5)\nfor item in res.items:\n    print(item.title, item.url)", "最简调用示例", 1),
    (2, 1, "Node.js：限定站点的检索", "javascript", "const { webSearch } = require('@skillhub/web-search');\nconst res = await webSearch.run({ query: 'Agent 框架', site: 'github.com', maxResults: 5 });", "Node SDK 用法", 2),
    (3, 2, "批量把 PDF 转成 Markdown", "python", "from skills import pdf_extractor\nresult = pdf_extractor.run('contracts/2026-Q2.pdf', mode='markdown')\nopen('out.md', 'w', encoding='utf-8').write(result.text)", "保留标题与表格结构", 1),
    (4, 5, "自动登录后台并导出报表", "python", "from skills import browser_pilot\nwith browser_pilot.session() as s:\n    s.goto('https://admin.example.com')\n    s.fill('#username', 'ops').fill('#password', '******').click('#login')\n    s.click('text=对账中心').click('#export-btn')\n    s.wait_download('对账单.xlsx')", "带显式等待的稳定写法", 1),
    (5, 4, "自然语言问数", "python", "from skills import sql_analyst\nres = sql_analyst.run(\"近 30 天各渠道新增用户数\", readonly=True, max_rows=500)\nprint(res.sql)\nprint(res.rows[:5])", "只读模式下返回 SQL 与结果", 1),
    (6, 8, "通过命令行生成营销主图", "bash", "curl -X POST http://localhost:8141/skills/image-gen-studio/run \\\n  -H 'Content-Type: application/json' \\\n  -d '{\"prompt\":\"夏日冰咖啡海报，清爽蓝色调\",\"size\":\"1024x1024\"}'", "HTTP 方式调用", 1),
    (7, 10, "转写会议录音并生成纪要", "python", "from skills import meeting_minutes\nres = meeting_minutes.run('meetings/0628.mp3', speakers=True)\nprint(res.minutes)\nfor todo in res.todos:\n    print(todo.owner, todo.content, todo.due)", "输出纪要与待办", 1),
    (8, 12, "扫描 Maven 依赖漏洞", "bash", "bash skills/dep-security-scanner/run.sh --project ./payment-service --fail-on high", "CI 中作为质量门禁", 1),
]))

DATA.append(("doc_faq",
    ["id", "skill_id", "question", "answer", "sort_no", "helpful_count"], [
    (1, 1, "为什么搜索没有返回任何结果？", "请依次检查：网络出口是否放行搜索域名、API Key 配额是否用尽、查询语句是否过于口语化，可尝试提取关键词后重试。", 1, 142),
    (2, 1, "支持哪些搜索引擎？", "内置 Bing、Google、百度、必应新闻等 6 个来源，可在配置中指定 engine 或使用 auto 自动路由。", 2, 96),
    (3, 2, "扫描件识别准确率怎么提升？", "建议扫描分辨率不低于 300dpi，页面尽量摆正；图片型 PDF 会自动启用 OCR 引擎。", 1, 88),
    (4, 5, "提示找不到页面元素怎么办？", "页面改版会导致选择器失效。建议优先使用文案定位并加显式等待，必要时在技能配置中更新选择器。", 1, 73),
    (5, 4, "生成的 SQL 能直接执行吗？", "默认以只读账号执行并限制返回行数；涉及写操作会自动拒绝，请人工确认后再改由 DBA 执行。", 1, 65),
    (6, 8, "生成一张图片需要多久？", "1024×1024 单张约 5~15 秒，高并发时会排队，可在配置中指定低峰时段批处理。", 1, 54),
    (7, 10, "支持方言会议吗？", "目前支持普通话与英语，粤语等方言识别准确率较低，建议会后人工校对关键人名与数字。", 1, 47),
    (8, 12, "扫描会把源码外发吗？", "只上传依赖坐标与版本号，不上传任何源码文件，必要信息已做脱敏。", 1, 39),
]))


def build():
    lines = ["-- 由 seed_skillhub_demo.py 生成：语义真实化的演示数据", "SET NAMES utf8mb4;", f"USE `{DB}`;", "SET FOREIGN_KEY_CHECKS = 0;"]
    for table, cols, rows in DATA:
        lines.append(f"TRUNCATE TABLE `{table}`;")
    for table, cols, rows in DATA:
        allcols = list(cols)
        idx = 0
        chunks = []
        for r in rows:
            vals = list(r)
            # 补齐审计列
            sql = f"INSERT INTO `{table}` ({', '.join('`'+c+'`' for c in allcols)}) VALUES ({', '.join(esc(v) for v in vals)});"
            chunks.append(sql)
        lines.extend(chunks)
    lines.append("SET FOREIGN_KEY_CHECKS = 1;")
    return "\n".join(lines) + "\n"


def main():
    sql_text = build()
    with open(OUT, "w", encoding="utf-8") as f:
        f.write(sql_text)
    p = subprocess.run([MYSQL, "-uroot", "-proot", "--default-character-set=utf8mb4", DB],
                       stdin=open(OUT, "rb"), capture_output=True)
    err = p.stderr.decode("utf-8", "replace")
    if p.returncode != 0:
        print("IMPORT FAILED:", err[:2000])
        raise SystemExit(1)
    print("OK ->", OUT, "tables:", len(DATA), "rows:", sum(len(r) for _, _, r in DATA))
    for t, c, r in DATA:
        pass


if __name__ == "__main__":
    main()
