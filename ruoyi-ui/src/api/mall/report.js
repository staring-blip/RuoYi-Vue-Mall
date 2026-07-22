import request from '@/utils/request'

export function listOrderReport(query) {
  return request({ url: '/mall/report/order/list', method: 'get', params: query })
}

export function listProductReport(query) {
  return request({ url: '/mall/report/product/list', method: 'get', params: query })
}

export function listMemberReport(query) {
  return request({ url: '/mall/report/member/list', method: 'get', params: query })
}
