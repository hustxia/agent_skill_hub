import request, { toPageData } from '@/utils/request'

// 技能文件接口：skill_file（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSkillFileList(params) {
  return request({
    url: '/api/demo/skill_file/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSkillFile(params) {
  return request({
    url: '/api/demo/skill_file/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSkillFileDetail(id) {
  return request({
    url: `/api/demo/skill_file/${id}`,
    method: 'get'
  })
}
export function createSkillFile(data) {
  return request({
    url: '/api/demo/skill_file',
    method: 'post',
    data
  })
}
export function updateSkillFile(id, data) {
  return request({
    url: '/api/demo/skill_file',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSkillFile(id) {
  return request({
    url: `/api/demo/skill_file/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====