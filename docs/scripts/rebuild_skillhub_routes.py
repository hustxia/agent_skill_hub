# -*- coding: utf-8 -*-
"""按 11 个业务域重建 agent_skill_hub 的 sys_menu 与前端 gen-routes.js。

- 数据源：skillhub_tables.json（域 → 表设计）+ gen_platform.gen_table（类名/中文标题）
- 幂等：先清掉旧 /agent_skill_hub* 菜单再重建；gen-routes.js 先备份再写
"""
import datetime
import json
import os
import shutil
import subprocess

MYSQL = r"C:/Program Files/MySQL/MySQL Server 8.0/bin/mysql.exe"
DB = "agent_skill_hub"
WEB = r"D:/workspace/xyh-devbranch/codegen-demo-target/agent_skill_hub-web"
ROUTE = os.path.join(WEB, "src", "router", "gen-routes.js")
DESIGN = r"D:/workspace/xyh-devbranch/skillhub_tables.json"
PROJECT_ID = 2134829339657674753
DOMAIN_ICONS = {
    "skill": "MagicStick", "prompt": "EditPen", "eval": "DataLine", "agent": "Avatar",
    "flow": "Share", "dist": "Promotion", "call": "Monitor", "review": "Stamp",
    "taxonomy": "Collection", "docs": "Document", "analytics": "TrendCharts",
}


def q(sql):
    out = subprocess.check_output(
        [MYSQL, "-uroot", "-proot", "-N", "-B", "--default-character-set=utf8mb4", "-e", sql],
        stderr=subprocess.DEVNULL).decode("utf-8")
    return [line.split("\t") for line in out.strip().splitlines() if line.strip()]


def esc(s):
    return s.replace("\\", "\\\\").replace("'", "''")


def main():
    design = json.load(open(DESIGN, encoding="utf-8"))
    rows = q("SELECT table_name, class_name, table_comment FROM gen_platform.gen_table "
             "WHERE project_id=%d AND deleted=0" % PROJECT_ID)
    meta = {r[0]: (r[1], r[2]) for r in rows}

    missing = [t["tableName"] for d in design["domains"] for t in d["tables"] if t["tableName"] not in meta]
    if missing:
        raise SystemExit("gen_table 缺少表: %s" % missing)

    sys_name = design["systemName"]
    db_esc = esc(sys_name)

    # ---------- 1) sys_menu：清理旧业务菜单 → 插根 → 10+1 域 → 页面 ----------
    sql_lines = [
        "SET NAMES utf8mb4;",
        "DELETE FROM %s.sys_menu WHERE path LIKE '/agent_skill_hub%%';" % DB,
        "DELETE FROM %s.sys_menu WHERE parent_id=0 AND name='%s' AND type=1;" % (DB, db_esc),
        "INSERT INTO %s.sys_menu (parent_id,name,path,component,perms,type,sort,status,deleted) "
        "VALUES (0,'%s','/agent_skill_hub',NULL,NULL,1,0,1,0);" % (DB, db_esc),
        "SET @root = LAST_INSERT_ID();",
    ]
    for i, dom in enumerate(design["domains"], 1):
        dpath = "/agent_skill_hub/%s" % dom["code"]
        sql_lines.append(
            "INSERT INTO %s.sys_menu (parent_id,name,path,component,perms,type,sort,status,deleted) "
            "VALUES (@root,'%s','%s',NULL,NULL,1,%d,1,0);" % (DB, esc(dom["name"]), dpath, i))
        sql_lines.append("SET @dom%d = LAST_INSERT_ID();" % i)
    for i, dom in enumerate(design["domains"], 1):
        for j, t in enumerate(dom["tables"], 1):
            tn = t["tableName"]
            pth = "/agent_skill_hub/%s/%s/list" % (dom["code"], tn)
            perm = "%s:%s:list" % (DB, tn)
            sql_lines.append(
                "INSERT INTO %s.sys_menu (parent_id,name,path,component,perms,type,sort,status,deleted) "
                "VALUES (@dom%d,'%s','%s',NULL,'%s',2,%d,1,0);" % (DB, i, tn, pth, perm, j))

    sql_file = r"D:/workspace/xyh-devbranch/skillhub_menu_rebuild.sql"
    with open(sql_file, "w", encoding="utf-8") as f:
        f.write("\n".join(sql_lines) + "\n")
    subprocess.check_call(
        [MYSQL, "-uroot", "-proot", "--default-character-set=utf8mb4"],
        stdin=open(sql_file, "rb"), stdout=subprocess.DEVNULL, stderr=subprocess.DEVNULL)
    print("sys_menu 重建完成 ->", sql_file)

    # ---------- 2) gen-routes.js ----------
    head = """/* eslint-disable */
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
    meta: { title: '%s', i18nKey: 'menu.agent_skill_hub' },
    children: [
""" % sys_name

    lines = []
    domains = design["domains"]
    for i, dom in enumerate(domains):
        code = dom["code"]
        lines.append("      {")
        lines.append("        path: '%s'," % code)
        lines.append("        component: GroupView,")
        lines.append("        meta: { title: '%s', i18nKey: 'menu.agent_skill_hub.%s', icon: '%s' }," % (dom["name"], code, DOMAIN_ICONS.get(code, 'Menu')))
        lines.append("        children: [")
        tables = dom["tables"]
        for j, t in enumerate(tables):
            tn = t["tableName"]
            cls, comment = meta[tn]
            lines.append("          {")
            lines.append("            path: '%s/list'," % tn)
            lines.append("            name: '%s'," % cls)
            lines.append("            component: () => import('@/views/%s/index.vue')," % tn)
            lines.append("            meta: { title: '%s', i18nKey: 'menu.agent_skill_hub.%s.%s' }" % (comment, code, tn))
            lines.append("          }" + ("," if j < len(tables) - 1 else ""))
        lines.append("        ]")
        lines.append("      }" + ("," if i < len(domains) - 1 else ""))
    tail = """    ]
  },
]
"""

    ts = datetime.datetime.now().strftime("%Y%m%d_%H%M%S")
    bak = ROUTE + ".bak-" + ts
    shutil.copy2(ROUTE, bak)
    content = head + "\n".join(lines) + "\n" + tail
    with open(ROUTE, "w", encoding="utf-8") as f:
        f.write(content)
    print("域数: %d, 页面数: %d" % (len(domains), sum(len(d["tables"]) for d in domains)))
    print("备份:", bak)
    print("写入:", ROUTE)


if __name__ == "__main__":
    main()
