import request, { toPageData } from '@/utils/request'

// 技能资产接口：skill_asset（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSkillAssetList(params) {
  return request({
    url: '/api/demo/skill_asset/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSkillAsset(params) {
  return request({
    url: '/api/demo/skill_asset/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSkillAssetDetail(id) {
  return request({
    url: `/api/demo/skill_asset/${id}`,
    method: 'get'
  })
}
export function createSkillAsset(data) {
  return request({
    url: '/api/demo/skill_asset',
    method: 'post',
    data
  })
}
export function updateSkillAsset(id, data) {
  return request({
    url: '/api/demo/skill_asset',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSkillAsset(id) {
  return request({
    url: `/api/demo/skill_asset/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====