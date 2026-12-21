import request, { toPageData } from '@/utils/request'

// 标签关联接口：skill_tag_rel（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSkillTagRelList(params) {
  return request({
    url: '/api/demo/skill_tag_rel/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSkillTagRel(params) {
  return request({
    url: '/api/demo/skill_tag_rel/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSkillTagRelDetail(id) {
  return request({
    url: `/api/demo/skill_tag_rel/${id}`,
    method: 'get'
  })
}
export function createSkillTagRel(data) {
  return request({
    url: '/api/demo/skill_tag_rel',
    method: 'post',
    data
  })
}
export function updateSkillTagRel(id, data) {
  return request({
    url: '/api/demo/skill_tag_rel',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSkillTagRel(id) {
  return request({
    url: `/api/demo/skill_tag_rel/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====