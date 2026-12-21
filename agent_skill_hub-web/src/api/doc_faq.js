import request, { toPageData } from '@/utils/request'

// 常见问题接口：doc_faq（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getDocFaqList(params) {
  return request({
    url: '/api/demo/doc_faq/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportDocFaq(params) {
  return request({
    url: '/api/demo/doc_faq/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getDocFaqDetail(id) {
  return request({
    url: `/api/demo/doc_faq/${id}`,
    method: 'get'
  })
}
export function createDocFaq(data) {
  return request({
    url: '/api/demo/doc_faq',
    method: 'post',
    data
  })
}
export function updateDocFaq(id, data) {
  return request({
    url: '/api/demo/doc_faq',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteDocFaq(id) {
  return request({
    url: `/api/demo/doc_faq/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====