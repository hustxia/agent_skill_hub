import request, { toPageData } from '@/utils/request'

// 榜单排名接口：rank_board（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getRankBoardList(params) {
  return request({
    url: '/api/demo/rank_board/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportRankBoard(params) {
  return request({
    url: '/api/demo/rank_board/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getRankBoardDetail(id) {
  return request({
    url: `/api/demo/rank_board/${id}`,
    method: 'get'
  })
}
export function createRankBoard(data) {
  return request({
    url: '/api/demo/rank_board',
    method: 'post',
    data
  })
}
export function updateRankBoard(id, data) {
  return request({
    url: '/api/demo/rank_board',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteRankBoard(id) {
  return request({
    url: `/api/demo/rank_board/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====