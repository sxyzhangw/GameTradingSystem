import request from '@/utils/request'

export function getMyWallet() {
  return request({
    url: '/wallet/manage/my',
    method: 'get'
  })
}

export function listWallet(query) {
  return request({
    url: '/wallet/manage/list',
    method: 'get',
    params: query
  })
}

export function recharge(amount) {
  return request({
    url: '/wallet/manage/recharge',
    method: 'post',
    data: amount
  })
}

export function setPayPassword(oldPassword, newPassword) {
  return request({
    url: '/wallet/manage/setPayPassword',
    method: 'post',
    data: { oldPassword, newPassword }
  })
}

export function checkBalance(amount) {
  return request({
    url: '/wallet/manage/check/' + amount,
    method: 'get'
  })
}
