import request from '@/utils/request'

// 查询钱包流水列表
export function listWalletFlow(query) {
  return request({
    url: '/wallet/flow/list',
    method: 'get',
    params: query
  })
}

// 查询钱包流水详情
export function getWalletFlow(flowId) {
  return request({
    url: '/wallet/flow/' + flowId,
    method: 'get'
  })
}
