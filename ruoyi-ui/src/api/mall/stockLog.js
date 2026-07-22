import request from '@/utils/request'

export function listStockLog(query) {
  return request({ url: '/mall/stockLog/list', method: 'get', params: query })
}
export function getStockLog(logId) {
  return request({ url: '/mall/stockLog/' + logId, method: 'get' })
}
export function addStockLog(data) {
  return request({ url: '/mall/stockLog', method: 'post', data: data })
}
export function updateStockLog(data) {
  return request({ url: '/mall/stockLog', method: 'put', data: data })
}
export function delStockLog(logId) {
  return request({ url: '/mall/stockLog/' + logId, method: 'delete' })
}
