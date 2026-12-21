import request, { toPageData } from '@/utils/request'

// 使用示例接口：doc_example（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getDocExampleList(params) {
  return request({
    url: '/api/demo/doc_example/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportDocExample(params) {
  return request({
    url: '/api/demo/doc_example/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getDocExampleDetail(id) {
  return request({
    url: `/api/demo/doc_example/${id}`,
    method: 'get'
  })
}
export function createDocExample(data) {
  return request({
    url: '/api/demo/doc_example',
    method: 'post',
    data
  })
}
export function updateDocExample(id, data) {
  return request({
    url: '/api/demo/doc_example',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteDocExample(id) {
  return request({
    url: `/api/demo/doc_example/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====