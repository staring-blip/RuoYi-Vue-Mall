import request from '@/utils/request'

export function listFreightTemplate(query) {
  return request({ url: '/mall/freightTemplate/list', method: 'get', params: query })
}
export function getFreightTemplate(templateId) {
  return request({ url: '/mall/freightTemplate/' + templateId, method: 'get' })
}
export function addFreightTemplate(data) {
  return request({ url: '/mall/freightTemplate', method: 'post', data: data })
}
export function updateFreightTemplate(data) {
  return request({ url: '/mall/freightTemplate', method: 'put', data: data })
}
export function delFreightTemplate(templateId) {
  return request({ url: '/mall/freightTemplate/' + templateId, method: 'delete' })
}
