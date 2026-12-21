import request, { toPageData } from '@/utils/request'

// 技能版本接口：skill_version（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSkillVersionList(params) {
  return request({
    url: '/api/demo/skill_version/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSkillVersion(params) {
  return request({
    url: '/api/demo/skill_version/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSkillVersionDetail(id) {
  return request({
    url: `/api/demo/skill_version/${id}`,
    method: 'get'
  })
}
export function createSkillVersion(data) {
  return request({
    url: '/api/demo/skill_version',
    method: 'post',
    data
  })
}
export function updateSkillVersion(id, data) {
  return request({
    url: '/api/demo/skill_version',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSkillVersion(id) {
  return request({
    url: `/api/demo/skill_version/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====