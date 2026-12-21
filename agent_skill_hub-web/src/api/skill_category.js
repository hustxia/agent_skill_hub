import request, { toPageData } from '@/utils/request'

// 技能分类接口：skill_category（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSkillCategoryList(params) {
  return request({
    url: '/api/demo/skill_category/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSkillCategory(params) {
  return request({
    url: '/api/demo/skill_category/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSkillCategoryDetail(id) {
  return request({
    url: `/api/demo/skill_category/${id}`,
    method: 'get'
  })
}
export function createSkillCategory(data) {
  return request({
    url: '/api/demo/skill_category',
    method: 'post',
    data
  })
}
export function updateSkillCategory(id, data) {
  return request({
    url: '/api/demo/skill_category',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSkillCategory(id) {
  return request({
    url: `/api/demo/skill_category/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====