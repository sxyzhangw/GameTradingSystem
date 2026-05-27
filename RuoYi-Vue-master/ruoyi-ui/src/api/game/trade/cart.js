import request from '@/utils/request'

// 查询购物车列表
export function listCart(query) {
  return request({
    url: '/cart/list',
    method: 'get',
    params: query
  })
}

// 查询购物车详情
export function getCart(cartId) {
  return request({
    url: '/cart/' + cartId,
    method: 'get'
  })
}

// 添加到购物车
export function addToCart(data) {
  return request({
    url: '/cart',
    method: 'post',
    data: data
  })
}

// 修改购物车
export function updateCart(data) {
  return request({
    url: '/cart',
    method: 'put',
    data: data
  })
}

// 删除购物车
export function delCart(cartIds) {
  return request({
    url: '/cart/' + cartIds,
    method: 'delete'
  })
}

// 更新购物车商品数量
export function updateCartQuantity(data) {
  return request({
    url: '/cart/quantity',
    method: 'put',
    data: data
  })
}

// 更新购物车选中状态
export function updateCartChecked(data) {
  return request({
    url: '/cart/checked',
    method: 'put',
    data: data
  })
}

// 全选/取消全选
export function checkAll(data) {
  return request({
    url: '/cart/checkAll',
    method: 'put',
    data: data
  })
}

// 查询购物车商品总数
export function getCartCount() {
  return request({
    url: '/cart/count',
    method: 'get'
  })
}

// 清空购物车
export function clearCart() {
  return request({
    url: '/cart/clear',
    method: 'delete'
  })
}
