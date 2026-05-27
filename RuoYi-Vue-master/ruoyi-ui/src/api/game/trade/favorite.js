import request from '@/utils/request'

// 查询收藏列表
export function listFavorite(query) {
  return request({
    url: '/product/favorite/list',
    method: 'get',
    params: query
  })
}

// 收藏商品
export function addFavorite(data) {
  return request({
    url: '/product/favorite',
    method: 'post',
    data: data
  })
}

// 取消收藏
export function removeFavorite(favoriteId) {
  return request({
    url: '/product/favorite/' + favoriteId,
    method: 'delete'
  })
}

// 批量取消收藏
export function batchRemoveFavorite(favoriteIds) {
  return request({
    url: '/product/favorite/' + favoriteIds.join(','),
    method: 'delete'
  })
}
