import request, { toPageData } from '@/utils/request'

// 评测任务接口：eval_task（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getEvalTaskList(params) {
  return request({
    url: '/api/demo/eval_task/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function getEvalTaskOptions(refTable, label, keyword) {
  return request({
    url: '/api/demo/eval_task/options',
    method: 'get',
    params: { refTable, label, keyword }
  })
}
export function exportEvalTask(params) {
  return request({
    url: '/api/demo/eval_task/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getEvalTaskDetail(id) {
  return request({
    url: `/api/demo/eval_task/${id}`,
    method: 'get'
  })
}
export function createEvalTask(data) {
  return request({
    url: '/api/demo/eval_task',
    method: 'post',
    data
  })
}
export function updateEvalTask(id, data) {
  return request({
    url: '/api/demo/eval_task',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteEvalTask(id) {
  return request({
    url: `/api/demo/eval_task/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====