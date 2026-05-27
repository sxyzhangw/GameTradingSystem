import request from '@/utils/request'

// 查询商品列表
export function listProduct(query) {
  return request({
    url: '/trade/product/list',
    method: 'get',
    params: query
  })
}

// 查询商品详细
export function getProduct(productId) {
  return request({
    url: '/trade/product/' + productId,
    method: 'get'
  })
}

// 新增商品
export function addProduct(data) {
  return request({
    url: '/trade/product',
    method: 'post',
    data: data
  })
}

// 修改商品
export function updateProduct(data) {
  return request({
    url: '/trade/product',
    method: 'put',
    data: data
  })
}

// 删除商品
export function delProduct(productId) {
  return request({
    url: '/trade/product/' + productId,
    method: 'delete'
  })
}

// 上下架商品
export function changeStatus(data) {
  return request({
    url: '/trade/product/status',
    method: 'put',
    data: data
  })
}

// 审核商品
export function auditProduct(productId, auditStatus) {
  return request({
    url: '/trade/product/audit/' + productId + '/' + auditStatus,
    method: 'put'
  })
}
