import request from '@/utils/request'

export function listOrderConfig(query) {
  return request({ url: '/mall/orderConfig/list', method: 'get', params: query })
}
export function getOrderConfig(configId) {
  return request({ url: '/mall/orderConfig/' + configId, method: 'get' })
}
export function addOrderConfig(data) {
  return request({ url: '/mall/orderConfig', method: 'post', data: data })
}
export function updateOrderConfig(data) {
  return request({ url: '/mall/orderConfig', method: 'put', data: data })
}
export function delOrderConfig(configId) {
  return request({ url: '/mall/orderConfig/' + configId, method: 'delete' })
}
