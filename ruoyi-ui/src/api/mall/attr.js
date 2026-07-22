import request from '@/utils/request'

export function listAttr(query) {
  return request({ url: '/mall/attr/list', method: 'get', params: query })
}
export function getAttr(attrId) {
  return request({ url: '/mall/attr/' + attrId, method: 'get' })
}
export function addAttr(data) {
  return request({ url: '/mall/attr', method: 'post', data: data })
}
export function updateAttr(data) {
  return request({ url: '/mall/attr', method: 'put', data: data })
}
export function delAttr(attrId) {
  return request({ url: '/mall/attr/' + attrId, method: 'delete' })
}
