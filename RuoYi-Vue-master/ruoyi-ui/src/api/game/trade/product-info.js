import request from '@/utils/request'

// 查询商品信息列表
export function listProduct(query) {
  return request({
    url: '/product/info/list',
    method: 'get',
    params: query
  })
}

// 查询商品信息详细
export function getProduct(productId) {
  return request({
    url: '/product/info/' + productId,
    method: 'get'
  })
}

// 新增商品信息
export function addProduct(data) {
  return request({
    url: '/product/info',
    method: 'post',
    data: data
  })
}

// 修改商品信息
export function updateProduct(data) {
  return request({
    url: '/product/info',
    method: 'put',
    data: data
  })
}

// 删除商品信息
export function delProduct(productId) {
  return request({
    url: '/product/info/' + productId,
    method: 'delete'
  })
}

// 审核商品
export function auditProduct(productId, auditStatus) {
  return request({
    url: '/product/info/audit/' + productId + '/' + auditStatus,
    method: 'put'
  })
}
