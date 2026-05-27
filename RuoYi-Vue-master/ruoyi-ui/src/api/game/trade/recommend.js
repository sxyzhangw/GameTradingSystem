import request from '@/utils/request'

// 猜你喜欢（首页推荐）
export function recommendForYou(limit) {
  return request({
    url: '/game/recommend/forYou',
    method: 'get',
    params: { limit }
  })
}

// 看了又看（商品详情页推荐）
export function recommendSimilar(productId, limit) {
  return request({
    url: '/game/recommend/similar',
    method: 'get',
    params: { productId, limit }
  })
}

// 买了又买（购物车/订单确认页推荐）
export function recommendBoughtTogether(gameId, excludeProductId, limit) {
  return request({
    url: '/game/recommend/boughtTogether',
    method: 'get',
    params: { gameId, excludeProductId, limit }
  })
}
