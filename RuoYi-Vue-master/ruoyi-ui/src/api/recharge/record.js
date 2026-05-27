import request from '@/utils/request'

// 查询充值记录列表
export function listRecharge(query) {
  return request({
    url: '/recharge/record/list',
    method: 'get',
    params: query
  })
}

// 查询充值记录详情
export function getRecharge(rechargeId) {
  return request({
    url: '/recharge/record/' + rechargeId,
    method: 'get'
  })
}

// 新增充值记录
export function addRecharge(data) {
  return request({
    url: '/recharge/record',
    method: 'post',
    data: data
  })
}

// 修改充值记录
export function updateRecharge(data) {
  return request({
    url: '/recharge/record',
    method: 'put',
    data: data
  })
}

// 删除充值记录
export function delRecharge(rechargeId) {
  return request({
    url: '/recharge/record/' + rechargeId,
    method: 'delete'
  })
}
