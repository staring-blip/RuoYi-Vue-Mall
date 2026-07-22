import request from '@/utils/request'

export function listOrderItem(query) {
  return request({ url: '/mall/orderItem/list', method: 'get', params: query })
}
export function getOrderItem(itemId) {
  return request({ url: '/mall/orderItem/' + itemId, method: 'get' })
}
export function addOrderItem(data) {
  return request({ url: '/mall/orderItem', method: 'post', data: data })
}
export function updateOrderItem(data) {
  return request({ url: '/mall/orderItem', method: 'put', data: data })
}
export function delOrderItem(itemId) {
  return request({ url: '/mall/orderItem/' + itemId, method: 'delete' })
}
