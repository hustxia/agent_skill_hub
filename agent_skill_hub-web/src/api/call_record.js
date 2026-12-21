import request, { toPageData } from '@/utils/request'

// 调用记录接口：call_record（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getCallRecordList(params) {
  return request({
    url: '/api/demo/call_record/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportCallRecord(params) {
  return request({
    url: '/api/demo/call_record/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getCallRecordDetail(id) {
  return request({
    url: `/api/demo/call_record/${id}`,
    method: 'get'
  })
}
export function createCallRecord(data) {
  return request({
    url: '/api/demo/call_record',
    method: 'post',
    data
  })
}
export function updateCallRecord(id, data) {
  return request({
    url: '/api/demo/call_record',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteCallRecord(id) {
  return request({
    url: `/api/demo/call_record/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====