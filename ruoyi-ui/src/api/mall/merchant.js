import request from '@/utils/request'

export function listMerchant(query) {
  return request({ url: '/mall/merchant/list', method: 'get', params: query })
}
export function getMerchant(merchantId) {
  return request({ url: '/mall/merchant/' + merchantId, method: 'get' })
}
export function addMerchant(data) {
  return request({ url: '/mall/merchant', method: 'post', data: data })
}
export function updateMerchant(data) {
  return request({ url: '/mall/merchant', method: 'put', data: data })
}
export function delMerchant(merchantId) {
  return request({ url: '/mall/merchant/' + merchantId, method: 'delete' })
}
