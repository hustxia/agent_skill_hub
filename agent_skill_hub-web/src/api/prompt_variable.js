import request, { toPageData } from '@/utils/request'

// 模板变量接口：prompt_variable（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getPromptVariableList(params) {
  return request({
    url: '/api/demo/prompt_variable/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function getPromptVariableOptions(refTable, label, keyword) {
  return request({
    url: '/api/demo/prompt_variable/options',
    method: 'get',
    params: { refTable, label, keyword }
  })
}
export function exportPromptVariable(params) {
  return request({
    url: '/api/demo/prompt_variable/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getPromptVariableDetail(id) {
  return request({
    url: `/api/demo/prompt_variable/${id}`,
    method: 'get'
  })
}
export function createPromptVariable(data) {
  return request({
    url: '/api/demo/prompt_variable',
    method: 'post',
    data
  })
}
export function updatePromptVariable(id, data) {
  return request({
    url: '/api/demo/prompt_variable',
    method: 'put',
    data: { ...data, id }
  })
}
export function deletePromptVariable(id) {
  return request({
    url: `/api/demo/prompt_variable/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====