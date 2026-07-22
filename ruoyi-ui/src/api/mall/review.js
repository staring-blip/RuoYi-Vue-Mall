import request from '@/utils/request'

export function listReview(query) {
  return request({ url: '/mall/review/list', method: 'get', params: query })
}
export function getReview(reviewId) {
  return request({ url: '/mall/review/' + reviewId, method: 'get' })
}
export function addReview(data) {
  return request({ url: '/mall/review', method: 'post', data: data })
}
export function updateReview(data) {
  return request({ url: '/mall/review', method: 'put', data: data })
}
export function delReview(reviewId) {
  return request({ url: '/mall/review/' + reviewId, method: 'delete' })
}
