
import { defineStore } from 'pinia'
import { ref } from 'vue'

export const useUserStore = defineStore('user', () => {
  // 用户信息状态
  const userInfo = ref({ userId: '' })
  // 是否登录
  const isLogin = ref(false)

  // 登录成功后保存用户信息
  const setUserInfo = (data) => {
    userInfo.value = data
    isLogin.value = !!data.token
    // 持久化存储到本地
    localStorage.setItem('userInfo', JSON.stringify(data))
    localStorage.setItem('isLogin', String(!!data.token))
  }

  // 退出登录
  const logout = () => {
    userInfo.value = { userId: '' }
    isLogin.value = false
    localStorage.removeItem('userInfo')
    localStorage.removeItem('isLogin')
  }

  // 初始化：页面刷新时从本地恢复状态
  const initUserState = () => {
    try {
      const savedUser = localStorage.getItem('userInfo')
      const savedIsLogin = localStorage.getItem('isLogin')
      if (savedUser && savedIsLogin === 'true') {
        userInfo.value = JSON.parse(savedUser)
        isLogin.value = true
      }
    } catch (e) {
      console.error('恢复用户状态失败：', e)
      localStorage.clear() // 清除损坏的存储
    }
  }

  return { userInfo, isLogin, setUserInfo, logout, initUserState }
})