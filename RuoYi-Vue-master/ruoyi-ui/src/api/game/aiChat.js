import request from '@/utils/request'

export function sendAiMessage(message) {
  return request({
    url: '/ai/chat/send',
    method: 'post',
    data: { message }
  })
}
