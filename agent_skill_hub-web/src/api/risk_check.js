import request, { toPageData } from '@/utils/request'

// 合规检查接口：risk_check（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getRiskCheckList(params) {
  return request({
    url: '/api/demo/risk_check/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportRiskCheck(params) {
  return request({
    url: '/api/demo/risk_check/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getRiskCheckDetail(id) {
  return request({
    url: `/api/demo/risk_check/${id}`,
    method: 'get'
  })
}
export function createRiskCheck(data) {
  return request({
    url: '/api/demo/risk_check',
    method: 'post',
    data
  })
}
export function updateRiskCheck(id, data) {
  return request({
    url: '/api/demo/risk_check',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteRiskCheck(id) {
  return request({
    url: `/api/demo/risk_check/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====