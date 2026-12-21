import request, { toPageData } from '@/utils/request'

// 客户端设备接口：client_device（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getClientDeviceList(params) {
  return request({
    url: '/api/demo/client_device/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportClientDevice(params) {
  return request({
    url: '/api/demo/client_device/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getClientDeviceDetail(id) {
  return request({
    url: `/api/demo/client_device/${id}`,
    method: 'get'
  })
}
export function createClientDevice(data) {
  return request({
    url: '/api/demo/client_device',
    method: 'post',
    data
  })
}
export function updateClientDevice(id, data) {
  return request({
    url: '/api/demo/client_device',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteClientDevice(id) {
  return request({
    url: `/api/demo/client_device/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====