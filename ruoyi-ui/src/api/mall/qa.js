import request from '@/utils/request'

export function listQa(query) {
  return request({ url: '/mall/qa/list', method: 'get', params: query })
}
export function getQa(qaId) {
  return request({ url: '/mall/qa/' + qaId, method: 'get' })
}
export function addQa(data) {
  return request({ url: '/mall/qa', method: 'post', data: data })
}
export function updateQa(data) {
  return request({ url: '/mall/qa', method: 'put', data: data })
}
export function delQa(qaId) {
  return request({ url: '/mall/qa/' + qaId, method: 'delete' })
}
