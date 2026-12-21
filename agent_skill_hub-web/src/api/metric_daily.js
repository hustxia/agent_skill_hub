import request, { toPageData } from '@/utils/request'

// 每日指标接口：metric_daily（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getMetricDailyList(params) {
  return request({
    url: '/api/demo/metric_daily/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportMetricDaily(params) {
  return request({
    url: '/api/demo/metric_daily/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getMetricDailyDetail(id) {
  return request({
    url: `/api/demo/metric_daily/${id}`,
    method: 'get'
  })
}
export function createMetricDaily(data) {
  return request({
    url: '/api/demo/metric_daily',
    method: 'post',
    data
  })
}
export function updateMetricDaily(id, data) {
  return request({
    url: '/api/demo/metric_daily',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteMetricDaily(id) {
  return request({
    url: `/api/demo/metric_daily/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====