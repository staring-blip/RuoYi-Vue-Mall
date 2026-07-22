import request from '@/utils/request'

export function getDashboardStats() {
  return request({ url: '/mall/dashboard/stats', method: 'get' })
}
