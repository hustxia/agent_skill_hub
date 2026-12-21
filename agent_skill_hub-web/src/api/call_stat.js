import request, { toPageData } from '@/utils/request'

// 调用统计接口：call_stat（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getCallStatList(params) {
  return request({
    url: '/api/demo/call_stat/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportCallStat(params) {
  return request({
    url: '/api/demo/call_stat/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getCallStatDetail(id) {
  return request({
    url: `/api/demo/call_stat/${id}`,
    method: 'get'
  })
}
export function createCallStat(data) {
  return request({
    url: '/api/demo/call_stat',
    method: 'post',
    data
  })
}
export function updateCallStat(id, data) {
  return request({
    url: '/api/demo/call_stat',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteCallStat(id) {
  return request({
    url: `/api/demo/call_stat/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====