import request from '@/utils/request'

export function listProductSku(query) {
  return request({ url: '/mall/productSku/list', method: 'get', params: query })
}
export function getProductSku(skuId) {
  return request({ url: '/mall/productSku/' + skuId, method: 'get' })
}
export function addProductSku(data) {
  return request({ url: '/mall/productSku', method: 'post', data: data })
}
export function updateProductSku(data) {
  return request({ url: '/mall/productSku', method: 'put', data: data })
}
export function delProductSku(skuId) {
  return request({ url: '/mall/productSku/' + skuId, method: 'delete' })
}
