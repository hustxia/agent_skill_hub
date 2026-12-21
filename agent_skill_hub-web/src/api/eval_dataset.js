import request, { toPageData } from '@/utils/request'

// 评测集接口：eval_dataset（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getEvalDatasetList(params) {
  return request({
    url: '/api/demo/eval_dataset/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportEvalDataset(params) {
  return request({
    url: '/api/demo/eval_dataset/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getEvalDatasetDetail(id) {
  return request({
    url: `/api/demo/eval_dataset/${id}`,
    method: 'get'
  })
}
export function createEvalDataset(data) {
  return request({
    url: '/api/demo/eval_dataset',
    method: 'post',
    data
  })
}
export function updateEvalDataset(id, data) {
  return request({
    url: '/api/demo/eval_dataset',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteEvalDataset(id) {
  return request({
    url: `/api/demo/eval_dataset/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====