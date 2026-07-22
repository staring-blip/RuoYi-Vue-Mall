import request from '@/utils/request'

export function listFreightRule(query) {
  return request({ url: '/mall/freightRule/list', method: 'get', params: query })
}
export function getFreightRule(ruleId) {
  return request({ url: '/mall/freightRule/' + ruleId, method: 'get' })
}
export function addFreightRule(data) {
  return request({ url: '/mall/freightRule', method: 'post', data: data })
}
export function updateFreightRule(data) {
  return request({ url: '/mall/freightRule', method: 'put', data: data })
}
export function delFreightRule(ruleId) {
  return request({ url: '/mall/freightRule/' + ruleId, method: 'delete' })
}
