import request from '@/utils/request'

export function listPointsLog(query) {
  return request({ url: '/mall/pointsLog/list', method: 'get', params: query })
}
export function getPointsLog(logId) {
  return request({ url: '/mall/pointsLog/' + logId, method: 'get' })
}
export function addPointsLog(data) {
  return request({ url: '/mall/pointsLog', method: 'post', data: data })
}
export function updatePointsLog(data) {
  return request({ url: '/mall/pointsLog', method: 'put', data: data })
}
export function delPointsLog(logId) {
  return request({ url: '/mall/pointsLog/' + logId, method: 'delete' })
}
