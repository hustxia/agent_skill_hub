import request, { toPageData } from '@/utils/request'

// 工作流节点接口：flow_node（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getFlowNodeList(params) {
  return request({
    url: '/api/demo/flow_node/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportFlowNode(params) {
  return request({
    url: '/api/demo/flow_node/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getFlowNodeDetail(id) {
  return request({
    url: `/api/demo/flow_node/${id}`,
    method: 'get'
  })
}
export function createFlowNode(data) {
  return request({
    url: '/api/demo/flow_node',
    method: 'post',
    data
  })
}
export function updateFlowNode(id, data) {
  return request({
    url: '/api/demo/flow_node',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteFlowNode(id) {
  return request({
    url: `/api/demo/flow_node/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====