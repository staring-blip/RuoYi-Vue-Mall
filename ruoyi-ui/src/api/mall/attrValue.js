import request from '@/utils/request'

export function listAttrValue(query) {
  return request({ url: '/mall/attrValue/list', method: 'get', params: query })
}
export function getAttrValue(valueId) {
  return request({ url: '/mall/attrValue/' + valueId, method: 'get' })
}
export function addAttrValue(data) {
  return request({ url: '/mall/attrValue', method: 'post', data: data })
}
export function updateAttrValue(data) {
  return request({ url: '/mall/attrValue', method: 'put', data: data })
}
export function delAttrValue(valueId) {
  return request({ url: '/mall/attrValue/' + valueId, method: 'delete' })
}
