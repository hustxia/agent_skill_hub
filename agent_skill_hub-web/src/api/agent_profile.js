import request, { toPageData } from '@/utils/request'

// 智能体档案接口：agent_profile（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getAgentProfileList(params) {
  return request({
    url: '/api/demo/agent_profile/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportAgentProfile(params) {
  return request({
    url: '/api/demo/agent_profile/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getAgentProfileDetail(id) {
  return request({
    url: `/api/demo/agent_profile/${id}`,
    method: 'get'
  })
}
export function createAgentProfile(data) {
  return request({
    url: '/api/demo/agent_profile',
    method: 'post',
    data
  })
}
export function updateAgentProfile(id, data) {
  return request({
    url: '/api/demo/agent_profile',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteAgentProfile(id) {
  return request({
    url: `/api/demo/agent_profile/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====