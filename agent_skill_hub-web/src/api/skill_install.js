import request, { toPageData } from '@/utils/request'

// 技能安装接口：skill_install（经网关 /api/demo）
// <gen:begin key="api-fns">
function toPageQuery(params) {
  const { page, size, ...query } = params || {}
  return { pageNum: page || 1, pageSize: size || 10, ...query }
}
export function getSkillInstallList(params) {
  return request({
    url: '/api/demo/skill_install/page',
    method: 'post',
    data: toPageQuery(params)
  }).then(toPageData)
}
export function exportSkillInstall(params) {
  return request({
    url: '/api/demo/skill_install/export',
    method: 'post',
    data: params || {},
    responseType: 'blob'
  })
}
export function getSkillInstallDetail(id) {
  return request({
    url: `/api/demo/skill_install/${id}`,
    method: 'get'
  })
}
export function createSkillInstall(data) {
  return request({
    url: '/api/demo/skill_install',
    method: 'post',
    data
  })
}
export function updateSkillInstall(id, data) {
  return request({
    url: '/api/demo/skill_install',
    method: 'put',
    data: { ...data, id }
  })
}
export function deleteSkillInstall(id) {
  return request({
    url: `/api/demo/skill_install/${id}`,
    method: 'delete'
  })
}
// <gen:end key="api-fns">
// ===== 以下为手写区：自定义请求写在这里，重新生成不会被覆盖 =====