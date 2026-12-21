import request, { toPageData } from '@/utils/request'

// 智能体渠道接口：agent_channel（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getAgentChannelList(params) {
  return request({
    url: '/api/demo/agent_channel/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportAgentChannel(params) {
  return request({
    url: '/api/demo/agent_channel/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getAgentChannelDetail(id) {
  return request({
    url: `/api/demo/agent_channel/${id}`,
    method: 'get'
  })
}
export function createAgentChannel(data) {
  return request({
    url: '/api/demo/agent_channel',
    method: 'post',
    data
  })
}
export function updateAgentChannel(id, data) {
  return request({
    url: '/api/demo/agent_channel',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteAgentChannel(id) {
  return request({
    url: `/api/demo/agent_channel/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====