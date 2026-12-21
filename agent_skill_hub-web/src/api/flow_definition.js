import request, { toPageData } from '@/utils/request'

// 工作流定义接口：flow_definition（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getFlowDefinitionList(params) {
  return request({
    url: '/api/demo/flow_definition/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportFlowDefinition(params) {
  return request({
    url: '/api/demo/flow_definition/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getFlowDefinitionDetail(id) {
  return request({
    url: `/api/demo/flow_definition/${id}`,
    method: 'get'
  })
}
export function createFlowDefinition(data) {
  return request({
    url: '/api/demo/flow_definition',
    method: 'post',
    data
  })
}
export function updateFlowDefinition(id, data) {
  return request({
    url: '/api/demo/flow_definition',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteFlowDefinition(id) {
  return request({
    url: `/api/demo/flow_definition/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====