import request from '@/utils/request'

export function listDistributor(query) {
  return request({ url: '/mall/distributor/list', method: 'get', params: query })
}
export function getDistributor(distributorId) {
  return request({ url: '/mall/distributor/' + distributorId, method: 'get' })
}
export function addDistributor(data) {
  return request({ url: '/mall/distributor', method: 'post', data: data })
}
export function updateDistributor(data) {
  return request({ url: '/mall/distributor', method: 'put', data: data })
}
export function delDistributor(distributorId) {
  return request({ url: '/mall/distributor/' + distributorId, method: 'delete' })
}
