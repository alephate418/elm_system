
import request from '@/utils/request.js'

// 创建订单
export const createOrderApi = (order, details) => {
  return request({
    url: '/order/create',
    method: 'POST',
    data: { order, details }
  })
}

// 获取用户地址
export const getUserAddressApi = (userId) => {
  return request({
    url: '/address/list',
    method: 'GET',
    params: { userId }
  })
}

// 获取用户订单列表
export const getOrderListApi = (userId) => {
  return request({
    url: '/order/list/'+userId,
    method: 'GET',
    // params: { userId }
  });
};

// 其他订单相关接口（如取消订单、确认收货等）
export const cancelOrderApi = (orderId, cancelReason) => {
  return request({
    url: '/order/cancel',
    method: 'POST',
    data: { orderId, cancelReason }
  });
};