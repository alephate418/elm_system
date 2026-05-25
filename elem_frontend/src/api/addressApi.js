
import request from '@/utils/request'


// 获取用户地址列表
export const getUserAddressApi = (userId) => {
  return request({
    url: '/address/list',
    method: 'GET',
    params: { userId }
  })
}

// 获取地址详情
export const getAddressDetailApi = (addressId) => {
  return request({
    url: `/address/detail/${addressId}`,
    method: 'GET'
  })
}

// 新增地址
export const addAddressApi = (data) => {
  return request({
    url: '/address/add',
    method: 'POST',
    data
  })
}

// 更新地址
export const updateAddressApi = (data) => {
  return request({
    url: '/address/update',
    method: 'POST',
    data
  })
}

// 删除地址
export const deleteAddressApi = (addressId, userId) => {
  return request({
    url: `/address/${addressId}`,
    method: 'DELETE',
    params: { userId }
  })
}