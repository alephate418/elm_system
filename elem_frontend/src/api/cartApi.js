
import request from '@/utils/request.js'



/**
 * 查询用户在某个商家的购物车
 * @param userId 用户ID
 * @param businessId 商家ID
 */
export const getCartListApi = (userId , businessId) => {
  return request({
    url: '/cart/list',
    method: 'GET',
    params: { userId, businessId }
  })
}

/**
 * 添加商品到购物车
 * @param cart 购物车项
 */
export const addCartApi = (cart) => {
  return request({
    url: '/cart/add',
    method: 'POST',
    data: cart
  })
}

/**
 * 更新购物车数量
 * @param cartId 购物车ID
 * @param quantity 新数量
 */
export const updateCartApi = (cartId, quantity) => {
  return request({
    url: '/cart/update',
    method: 'POST',
    params: { cartId, quantity }
  })
}

/**
 * 删除购物车商品
 * @param cartId 购物车ID
 */
export const deleteCartApi = (cartId) => {
  return request({
    url: `/cart/delete/${cartId}`,
    method: 'GET'
  })
}