import request from '@/utils/request'

// 查询游戏列表
export function listGame(query) {
  return request({
    url: '/game/info/list',
    method: 'get',
    params: query
  })
}

// 查询游戏详细
export function getGame(gameId) {
  return request({
    url: '/game/info/' + gameId,
    method: 'get'
  })
}

// 新增游戏
export function addGame(data) {
  return request({
    url: '/game/info',
    method: 'post',
    data: data
  })
}

// 修改游戏
export function updateGame(data) {
  return request({
    url: '/game/info',
    method: 'put',
    data: data
  })
}

// 删除游戏
export function delGame(gameId) {
  return request({
    url: '/game/info/' + gameId,
    method: 'delete'
  })
}
