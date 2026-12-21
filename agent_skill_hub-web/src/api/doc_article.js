import request, { toPageData } from '@/utils/request'

// 技能文档接口：doc_article（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getDocArticleList(params) {
  return request({
    url: '/api/demo/doc_article/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportDocArticle(params) {
  return request({
    url: '/api/demo/doc_article/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getDocArticleDetail(id) {
  return request({
    url: `/api/demo/doc_article/${id}`,
    method: 'get'
  })
}
export function createDocArticle(data) {
  return request({
    url: '/api/demo/doc_article',
    method: 'post',
    data
  })
}
export function updateDocArticle(id, data) {
  return request({
    url: '/api/demo/doc_article',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteDocArticle(id) {
  return request({
    url: `/api/demo/doc_article/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====