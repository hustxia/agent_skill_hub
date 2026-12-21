import request, { toPageData } from '@/utils/request'

// 评测结果接口：eval_result（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getEvalResultList(params) {
  return request({
    url: '/api/demo/eval_result/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function getEvalResultOptions(refTable, label, keyword) {
  return request({
    url: '/api/demo/eval_result/options',
    method: 'get',
    params: { refTable, label, keyword }
  })
}
export function exportEvalResult(params) {
  return request({
    url: '/api/demo/eval_result/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getEvalResultDetail(id) {
  return request({
    url: `/api/demo/eval_result/${id}`,
    method: 'get'
  })
}
export function createEvalResult(data) {
  return request({
    url: '/api/demo/eval_result',
    method: 'post',
    data
  })
}
export function updateEvalResult(id, data) {
  return request({
    url: '/api/demo/eval_result',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteEvalResult(id) {
  return request({
    url: `/api/demo/eval_result/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====