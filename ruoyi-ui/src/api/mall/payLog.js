import request from '@/utils/request'

export function listPayLog(query) {
  return request({ url: '/mall/payLog/list', method: 'get', params: query })
}
export function getPayLog(logId) {
  return request({ url: '/mall/payLog/' + logId, method: 'get' })
}
export function addPayLog(data) {
  return request({ url: '/mall/payLog', method: 'post', data: data })
}
export function updatePayLog(data) {
  return request({ url: '/mall/payLog', method: 'put', data: data })
}
export function delPayLog(logId) {
  return request({ url: '/mall/payLog/' + logId, method: 'delete' })
}
