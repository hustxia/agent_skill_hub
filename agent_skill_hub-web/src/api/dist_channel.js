import request, { toPageData } from '@/utils/request'

// 分发渠道接口：dist_channel（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getDistChannelList(params) {
  return request({
    url: '/api/demo/dist_channel/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportDistChannel(params) {
  return request({
    url: '/api/demo/dist_channel/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getDistChannelDetail(id) {
  return request({
    url: `/api/demo/dist_channel/${id}`,
    method: 'get'
  })
}
export function createDistChannel(data) {
  return request({
    url: '/api/demo/dist_channel',
    method: 'post',
    data
  })
}
export function updateDistChannel(id, data) {
  return request({
    url: '/api/demo/dist_channel',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteDistChannel(id) {
  return request({
    url: `/api/demo/dist_channel/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====