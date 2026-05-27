import request from '@/utils/request'

export function getDashboardData() {
  return request({
    url: '/game/dashboard/data',
    method: 'get'
  })
}
