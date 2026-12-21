import request, { toPageData } from '@/utils/request'

// 工作流执行接口：flow_run（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getFlowRunList(params) {
  return request({
    url: '/api/demo/flow_run/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportFlowRun(params) {
  return request({
    url: '/api/demo/flow_run/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getFlowRunDetail(id) {
  return request({
    url: `/api/demo/flow_run/${id}`,
    method: 'get'
  })
}
export function createFlowRun(data) {
  return request({
    url: '/api/demo/flow_run',
    method: 'post',
    data
  })
}
export function updateFlowRun(id, data) {
  return request({
    url: '/api/demo/flow_run',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteFlowRun(id) {
  return request({
    url: `/api/demo/flow_run/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====