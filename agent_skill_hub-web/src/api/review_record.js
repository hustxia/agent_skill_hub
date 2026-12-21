import request, { toPageData } from '@/utils/request'

// 审核记录接口：review_record（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getReviewRecordList(params) {
  return request({
    url: '/api/demo/review_record/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportReviewRecord(params) {
  return request({
    url: '/api/demo/review_record/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getReviewRecordDetail(id) {
  return request({
    url: `/api/demo/review_record/${id}`,
    method: 'get'
  })
}
export function createReviewRecord(data) {
  return request({
    url: '/api/demo/review_record',
    method: 'post',
    data
  })
}
export function updateReviewRecord(id, data) {
  return request({
    url: '/api/demo/review_record',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteReviewRecord(id) {
  return request({
    url: `/api/demo/review_record/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====