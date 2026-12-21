import request, { toPageData } from '@/utils/request'

// 技能发布接口：skill_release（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSkillReleaseList(params) {
  return request({
    url: '/api/demo/skill_release/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSkillRelease(params) {
  return request({
    url: '/api/demo/skill_release/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSkillReleaseDetail(id) {
  return request({
    url: `/api/demo/skill_release/${id}`,
    method: 'get'
  })
}
export function createSkillRelease(data) {
  return request({
    url: '/api/demo/skill_release',
    method: 'post',
    data
  })
}
export function updateSkillRelease(id, data) {
  return request({
    url: '/api/demo/skill_release',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSkillRelease(id) {
  return request({
    url: `/api/demo/skill_release/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====