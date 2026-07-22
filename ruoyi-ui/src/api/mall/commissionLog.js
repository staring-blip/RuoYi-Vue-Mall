import request from '@/utils/request'

export function listCommissionLog(query) {
  return request({ url: '/mall/commissionLog/list', method: 'get', params: query })
}
export function getCommissionLog(logId) {
  return request({ url: '/mall/commissionLog/' + logId, method: 'get' })
}
export function addCommissionLog(data) {
  return request({ url: '/mall/commissionLog', method: 'post', data: data })
}
export function updateCommissionLog(data) {
  return request({ url: '/mall/commissionLog', method: 'put', data: data })
}
export function delCommissionLog(logId) {
  return request({ url: '/mall/commissionLog/' + logId, method: 'delete' })
}
