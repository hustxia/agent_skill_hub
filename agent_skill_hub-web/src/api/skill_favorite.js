import request, { toPageData } from '@/utils/request'

// 技能收藏接口：skill_favorite（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSkillFavoriteList(params) {
  return request({
    url: '/api/demo/skill_favorite/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSkillFavorite(params) {
  return request({
    url: '/api/demo/skill_favorite/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSkillFavoriteDetail(id) {
  return request({
    url: `/api/demo/skill_favorite/${id}`,
    method: 'get'
  })
}
export function createSkillFavorite(data) {
  return request({
    url: '/api/demo/skill_favorite',
    method: 'post',
    data
  })
}
export function updateSkillFavorite(id, data) {
  return request({
    url: '/api/demo/skill_favorite',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSkillFavorite(id) {
  return request({
    url: `/api/demo/skill_favorite/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====