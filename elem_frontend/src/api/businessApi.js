
import request from '@/utils/request.js'

// 新增：支持传入分类ID筛选
export const getBusinessListApi = (categoryId) => {
  return request({
    url: '/business/list/' + categoryId,
    method: 'GET',
  })
}

// 获取商家详情接口（核心：getBusinessDetailApi）
export const getBusinessDetailApi = (businessId) => {
  return request({
    url: `/business/detail/${businessId}`, // 动态拼接商家ID
    method: 'GET'
  })
}