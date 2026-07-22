import request from '@/utils/request'

export function listAfterSale(query) {
  return request({ url: '/mall/afterSale/list', method: 'get', params: query })
}
export function getAfterSale(afterSaleId) {
  return request({ url: '/mall/afterSale/' + afterSaleId, method: 'get' })
}
export function addAfterSale(data) {
  return request({ url: '/mall/afterSale', method: 'post', data: data })
}
export function updateAfterSale(data) {
  return request({ url: '/mall/afterSale', method: 'put', data: data })
}
export function delAfterSale(afterSaleId) {
  return request({ url: '/mall/afterSale/' + afterSaleId, method: 'delete' })
}
