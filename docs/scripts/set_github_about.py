"""设置 GitHub 仓库的 About 描述与 Topics（提升搜索与发现曝光）。

用法：
    GH_TOKEN=github_pat_xxx python docs/scripts/set_github_about.py

Token 只从环境变量读取，不写入任何文件。所需权限：Fine-grained token 的
Contents(write) + Metadata(read)，或 classic token 的 public_repo。
"""
import json
import os
import sys
import urllib.error
import urllib.request

TOKEN = os.environ.get("GH_TOKEN", "").strip()
if not TOKEN:
    sys.exit("请先设置 GH_TOKEN 环境变量（GitHub Personal Access Token）")

REPO = "hustxia/agent_skill_hub"
API = "https://api.github.com"

# About 描述：前 160 字符会出现在 GitHub 搜索结果里，关键词前置
DESCRIPTION = (
    "AI Agent skill hub — manage skills, prompts, evals, agent orchestration, "
    "distribution and runtime analytics in one place. Spring Boot 3 + Vue 3 "
    "full-stack admin dashboard, 11 domains / 39 pages / 39 tables."
)

# Topics：GitHub 内部搜索与"相关仓库"推荐的主要入口，最多 20 个
TOPICS = [
    "ai-agent", "agent-skills", "skills-marketplace", "prompt-engineering",
    "agent-evaluation", "llm-ops", "ai-agents", "workflow-orchestration",
    "observability", "admin-dashboard", "spring-boot", "springboot",
    "vue3", "vite", "element-plus", "mybatis-plus", "mysql",
    "codegen", "low-code", "developer-tools",
]


def call(method, path, payload=None):
    data = json.dumps(payload).encode("utf-8") if payload is not None else None
    req = urllib.request.Request(API + path, data=data, method=method)
    req.add_header("Authorization", "Bearer " + TOKEN)
    req.add_header("Accept", "application/vnd.github+json")
    req.add_header("X-GitHub-Api-Version", "2022-11-28")
    req.add_header("User-Agent", "skillhub-about-setter")
    if data is not None:
        req.add_header("Content-Type", "application/json; charset=utf-8")
    try:
        with urllib.request.urlopen(req, timeout=30) as resp:
            body = resp.read().decode("utf-8")
            return json.loads(body) if body else {}
    except urllib.error.HTTPError as e:
        detail = e.read().decode("utf-8", "replace")
        sys.exit(f"HTTP {e.code} {method} {path}: {detail[:500]}")


def main():
    print("=== 设置 About 描述 ===")
    repo = call("PATCH", "/repos/" + REPO, {
        "description": DESCRIPTION,
        "homepage": "https://github.com/hustxia/agent_skill_hub",
        "has_issues": True,
        "has_wiki": True,
    })
    print("description:", repo.get("description"))

    print("=== 设置 Topics ===")
    result = call("PUT", "/repos/" + REPO + "/topics", {"names": TOPICS})
    print("topics:", result.get("names"))

    print("=== 验证 ===")
    verify = call("GET", "/repos/" + REPO)
    print("description:", verify.get("description"))
    print("topics:", verify.get("topics"))
    print("license:", (verify.get("license") or {}).get("spdx_id"))


if __name__ == "__main__":
    main()
