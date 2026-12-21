import request, { toPageData } from '@/utils/request'

// 告警规则接口：alert_rule（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getAlertRuleList(params) {
  return request({
    url: '/api/demo/alert_rule/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportAlertRule(params) {
  return request({
    url: '/api/demo/alert_rule/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getAlertRuleDetail(id) {
  return request({
    url: `/api/demo/alert_rule/${id}`,
    method: 'get'
  })
}
export function createAlertRule(data) {
  return request({
    url: '/api/demo/alert_rule',
    method: 'post',
    data
  })
}
export function updateAlertRule(id, data) {
  return request({
    url: '/api/demo/alert_rule',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteAlertRule(id) {
  return request({
    url: `/api/demo/alert_rule/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====