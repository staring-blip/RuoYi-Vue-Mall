import request from '@/utils/request'

export function listProductType(query) {
  return request({
    url: '/mall/productType/list',
    method: 'get',
    params: query
  })
}

export function getProductType(typeId) {
  return request({
    url: '/mall/productType/' + typeId,
    method: 'get'
  })
}

export function addProductType(data) {
  return request({
    url: '/mall/productType',
    method: 'post',
    data: data
  })
}

export function updateProductType(data) {
  return request({
    url: '/mall/productType',
    method: 'put',
    data: data
  })
}

export function delProductType(typeId) {
  return request({
    url: '/mall/productType/' + typeId,
    method: 'delete'
  })
}
