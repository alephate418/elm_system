
import request from '@/utils/request.js'


// 获取商家菜品列表
export const getFoodListApi = (businessId) => {
  return request({
    url: `/food/list/${businessId}`, // 动态拼接商家ID到路径中
    method: 'GET'
  })
}