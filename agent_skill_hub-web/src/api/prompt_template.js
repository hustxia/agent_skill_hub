import request, { toPageData } from '@/utils/request'

// 提示词模板接口：prompt_template（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getPromptTemplateList(params) {
  return request({
    url: '/api/demo/prompt_template/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportPromptTemplate(params) {
  return request({
    url: '/api/demo/prompt_template/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getPromptTemplateDetail(id) {
  return request({
    url: `/api/demo/prompt_template/${id}`,
    method: 'get'
  })
}
export function createPromptTemplate(data) {
  return request({
    url: '/api/demo/prompt_template',
    method: 'post',
    data
  })
}
export function updatePromptTemplate(id, data) {
  return request({
    url: '/api/demo/prompt_template',
    method: 'put',
    data: { ...data, id }
  })
}
export function deletePromptTemplate(id) {
  return request({
    url: `/api/demo/prompt_template/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====