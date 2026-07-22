import request from '@/utils/request'

export function listProductAudit(query) {
  return request({ url: '/mall/productAudit/list', method: 'get', params: query })
}
export function getProductAudit(auditId) {
  return request({ url: '/mall/productAudit/' + auditId, method: 'get' })
}
export function addProductAudit(data) {
  return request({ url: '/mall/productAudit', method: 'post', data: data })
}
export function updateProductAudit(data) {
  return request({ url: '/mall/productAudit', method: 'put', data: data })
}
export function delProductAudit(auditId) {
  return request({ url: '/mall/productAudit/' + auditId, method: 'delete' })
}
