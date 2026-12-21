import request, { toPageData } from '@/utils/request'

// 审核提交接口：review_submission（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getReviewSubmissionList(params) {
  return request({
    url: '/api/demo/review_submission/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportReviewSubmission(params) {
  return request({
    url: '/api/demo/review_submission/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getReviewSubmissionDetail(id) {
  return request({
    url: `/api/demo/review_submission/${id}`,
    method: 'get'
  })
}
export function createReviewSubmission(data) {
  return request({
    url: '/api/demo/review_submission',
    method: 'post',
    data
  })
}
export function updateReviewSubmission(id, data) {
  return request({
    url: '/api/demo/review_submission',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteReviewSubmission(id) {
  return request({
    url: `/api/demo/review_submission/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====