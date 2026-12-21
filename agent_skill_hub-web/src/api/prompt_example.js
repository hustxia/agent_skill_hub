import request, { toPageData } from '@/utils/request'

// 模板示例接口：prompt_example（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getPromptExampleList(params) {
  return request({
    url: '/api/demo/prompt_example/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function getPromptExampleOptions(refTable, label, keyword) {
  return request({
    url: '/api/demo/prompt_example/options',
    method: 'get',
    params: { refTable, label, keyword }
  })
}
export function exportPromptExample(params) {
  return request({
    url: '/api/demo/prompt_example/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getPromptExampleDetail(id) {
  return request({
    url: `/api/demo/prompt_example/${id}`,
    method: 'get'
  })
}
export function createPromptExample(data) {
  return request({
    url: '/api/demo/prompt_example',
    method: 'post',
    data
  })
}
export function updatePromptExample(id, data) {
  return request({
    url: '/api/demo/prompt_example',
    method: 'put',
    data: { ...data, id }
  })
}
export function deletePromptExample(id) {
  return request({
    url: `/api/demo/prompt_example/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====