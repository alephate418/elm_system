import request from '@/utils/request.js'

// 登录接口
export const loginApi = (data) => {
  return request({
    url: '/user/login', // 后端登录接口地址
    method: 'POST',
    data
  })
}

export const registerApi = (data) => {
  return request({
    url: '/user/register',
    method: 'POST',
    data
  })
}