import request from '@/utils/request'

export function listInvoice(query) {
  return request({ url: '/mall/invoice/list', method: 'get', params: query })
}
export function getInvoice(invoiceId) {
  return request({ url: '/mall/invoice/' + invoiceId, method: 'get' })
}
export function addInvoice(data) {
  return request({ url: '/mall/invoice', method: 'post', data: data })
}
export function updateInvoice(data) {
  return request({ url: '/mall/invoice', method: 'put', data: data })
}
export function delInvoice(invoiceId) {
  return request({ url: '/mall/invoice/' + invoiceId, method: 'delete' })
}
