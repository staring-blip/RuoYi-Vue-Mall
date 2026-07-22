import request from '@/utils/request'

export function listBalanceLog(query) {
  return request({ url: '/mall/balanceLog/list', method: 'get', params: query })
}
export function getBalanceLog(logId) {
  return request({ url: '/mall/balanceLog/' + logId, method: 'get' })
}
export function addBalanceLog(data) {
  return request({ url: '/mall/balanceLog', method: 'post', data: data })
}
export function updateBalanceLog(data) {
  return request({ url: '/mall/balanceLog', method: 'put', data: data })
}
export function delBalanceLog(logId) {
  return request({ url: '/mall/balanceLog/' + logId, method: 'delete' })
}
