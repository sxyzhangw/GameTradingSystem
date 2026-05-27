import request from '@/utils/request'

// 查询订单列表
export function listOrder(query) {
  return request({
    url: '/trade/order/list',
    method: 'get',
    params: query
  })
}

// 查询订单详细
export function getOrder(orderId) {
  return request({
    url: '/trade/order/' + orderId,
    method: 'get'
  })
}

// 别名导出：为了兼容用户端页面原本使用的 getOrderById
export const getOrderById = getOrder

// 创建订单
export function addOrder(data) {
  return request({
    url: '/trade/order',
    method: 'post',
    data: data
  })
}

// 支付订单
export function payOrder(orderId, data) {
  return request({
    url: '/trade/order/' + orderId + '/pay',
    method: 'post',
    data: data
  })
}

// 取消订单
export function cancelOrder(orderId, reason) {
  return request({
    url: '/trade/order/' + orderId + '/cancel',
    method: 'put',
    data: reason
  })
}

// 确认收货
export function confirmOrder(orderId) {
  return request({
    url: '/trade/order/' + orderId + '/confirm',
    method: 'put'
  })
}

// 删除订单
export function delOrder(orderId) {
  return request({
    url: '/trade/order/' + orderId,
    method: 'delete'
  })
}
