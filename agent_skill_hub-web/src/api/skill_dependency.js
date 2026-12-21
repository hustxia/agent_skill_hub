import request, { toPageData } from '@/utils/request'

// 技能依赖接口：skill_dependency（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSkillDependencyList(params) {
  return request({
    url: '/api/demo/skill_dependency/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSkillDependency(params) {
  return request({
    url: '/api/demo/skill_dependency/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSkillDependencyDetail(id) {
  return request({
    url: `/api/demo/skill_dependency/${id}`,
    method: 'get'
  })
}
export function createSkillDependency(data) {
  return request({
    url: '/api/demo/skill_dependency',
    method: 'post',
    data
  })
}
export function updateSkillDependency(id, data) {
  return request({
    url: '/api/demo/skill_dependency',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSkillDependency(id) {
  return request({
    url: `/api/demo/skill_dependency/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====