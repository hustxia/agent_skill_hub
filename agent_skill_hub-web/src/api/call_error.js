import request, { toPageData } from '@/utils/request'

// 调用异常接口：call_error（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getCallErrorList(params) {
  return request({
    url: '/api/demo/call_error/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportCallError(params) {
  return request({
    url: '/api/demo/call_error/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getCallErrorDetail(id) {
  return request({
    url: `/api/demo/call_error/${id}`,
    method: 'get'
  })
}
export function createCallError(data) {
  return request({
    url: '/api/demo/call_error',
    method: 'post',
    data
  })
}
export function updateCallError(id, data) {
  return request({
    url: '/api/demo/call_error',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteCallError(id) {
  return request({
    url: `/api/demo/call_error/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====