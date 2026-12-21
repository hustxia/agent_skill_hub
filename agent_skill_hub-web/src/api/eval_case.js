import request, { toPageData } from '@/utils/request'

// 评测用例接口：eval_case（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getEvalCaseList(params) {
  return request({
    url: '/api/demo/eval_case/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function getEvalCaseOptions(refTable, label, keyword) {
  return request({
    url: '/api/demo/eval_case/options',
    method: 'get',
    params: { refTable, label, keyword }
  })
}
export function exportEvalCase(params) {
  return request({
    url: '/api/demo/eval_case/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getEvalCaseDetail(id) {
  return request({
    url: `/api/demo/eval_case/${id}`,
    method: 'get'
  })
}
export function createEvalCase(data) {
  return request({
    url: '/api/demo/eval_case',
    method: 'post',
    data
  })
}
export function updateEvalCase(id, data) {
  return request({
    url: '/api/demo/eval_case',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteEvalCase(id) {
  return request({
    url: `/api/demo/eval_case/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====