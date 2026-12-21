import request, { toPageData } from '@/utils/request'

// 智能体技能绑定接口：agent_skill_bind（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getAgentSkillBindList(params) {
  return request({
    url: '/api/demo/agent_skill_bind/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportAgentSkillBind(params) {
  return request({
    url: '/api/demo/agent_skill_bind/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getAgentSkillBindDetail(id) {
  return request({
    url: `/api/demo/agent_skill_bind/${id}`,
    method: 'get'
  })
}
export function createAgentSkillBind(data) {
  return request({
    url: '/api/demo/agent_skill_bind',
    method: 'post',
    data
  })
}
export function updateAgentSkillBind(id, data) {
  return request({
    url: '/api/demo/agent_skill_bind',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteAgentSkillBind(id) {
  return request({
    url: `/api/demo/agent_skill_bind/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====