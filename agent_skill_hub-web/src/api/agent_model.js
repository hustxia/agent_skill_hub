import request, { toPageData } from '@/utils/request'

// 模型配置接口：agent_model（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getAgentModelList(params) {
  return request({
    url: '/api/demo/agent_model/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportAgentModel(params) {
  return request({
    url: '/api/demo/agent_model/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getAgentModelDetail(id) {
  return request({
    url: `/api/demo/agent_model/${id}`,
    method: 'get'
  })
}
export function createAgentModel(data) {
  return request({
    url: '/api/demo/agent_model',
    method: 'post',
    data
  })
}
export function updateAgentModel(id, data) {
  return request({
    url: '/api/demo/agent_model',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteAgentModel(id) {
  return request({
    url: `/api/demo/agent_model/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====