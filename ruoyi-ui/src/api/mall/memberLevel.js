import request from '@/utils/request'

export function listMemberLevel(query) {
  return request({ url: '/mall/memberLevel/list', method: 'get', params: query })
}
export function getMemberLevel(levelId) {
  return request({ url: '/mall/memberLevel/' + levelId, method: 'get' })
}
export function addMemberLevel(data) {
  return request({ url: '/mall/memberLevel', method: 'post', data: data })
}
export function updateMemberLevel(data) {
  return request({ url: '/mall/memberLevel', method: 'put', data: data })
}
export function delMemberLevel(levelId) {
  return request({ url: '/mall/memberLevel/' + levelId, method: 'delete' })
}
