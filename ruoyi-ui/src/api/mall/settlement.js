import request from '@/utils/request'

export function listSettlement(query) {
  return request({ url: '/mall/settlement/list', method: 'get', params: query })
}
export function getSettlement(settlementId) {
  return request({ url: '/mall/settlement/' + settlementId, method: 'get' })
}
export function addSettlement(data) {
  return request({ url: '/mall/settlement', method: 'post', data: data })
}
export function updateSettlement(data) {
  return request({ url: '/mall/settlement', method: 'put', data: data })
}
export function delSettlement(settlementId) {
  return request({ url: '/mall/settlement/' + settlementId, method: 'delete' })
}
