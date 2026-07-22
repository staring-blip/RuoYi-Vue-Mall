import request from '@/utils/request'

export function listExpressCompany(query) {
  return request({ url: '/mall/expressCompany/list', method: 'get', params: query })
}
export function getExpressCompany(companyId) {
  return request({ url: '/mall/expressCompany/' + companyId, method: 'get' })
}
export function addExpressCompany(data) {
  return request({ url: '/mall/expressCompany', method: 'post', data: data })
}
export function updateExpressCompany(data) {
  return request({ url: '/mall/expressCompany', method: 'put', data: data })
}
export function delExpressCompany(companyId) {
  return request({ url: '/mall/expressCompany/' + companyId, method: 'delete' })
}
