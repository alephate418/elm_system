<template>
  <div class="flex flex-col h-full max-w-[1700px] mx-auto">
    <div class="p-4 text-center bg-blue text-white text-[3rem] h-[7%] flex items-center justify-center">用户登录</div>
    <div class="grow px-4">
      <!-- 手机号码输入框 -->
      <div class="p-2 mt-6 mb-2">
        <label class="w-24 inline-block text-lg">手机号码：</label>
        <input 
          v-model="form.phone" 
          type="text" 
          class="outline-none border border-gray-300 rounded px-3 py-2 w-[60%] mt-1" 
          placeholder="请输入11位手机号码"
        >
        <span class="text-red-500 text-sm ml-2" v-if="phoneError">{{ phoneError }}</span>
      </div>

      <!-- 密码输入框 -->
      <div class="p-2 mt-4 mb-2">
        <label class="w-24 inline-block text-lg">密码：</label>
        <input 
          v-model="form.password" 
          type="password" 
          class="outline-none border border-gray-300 rounded px-3 py-2 w-[60%] mt-1" 
          placeholder="请输入密码"
        >
        <span class="text-red-500 text-sm ml-2" v-if="pwdError">{{ pwdError }}</span>
      </div>

      <!-- 登录按钮 -->
      <div class="p-2 flex justify-center mt-8">
        <button 
          @click="handleLogin" 
          class="bg-green-500 hover:bg-green-600 text-white p-3 rounded w-[90%] text-lg transition"
          :disabled="isLoading"
        >
          <span v-if="isLoading">登录中...</span>
          <span v-else>登录</span>
        </button>
      </div>

      <!-- 注册按钮 -->
      <div class="p-2 flex justify-center mt-4">
        <router-link to="/register" class="w-[90%]">
          <button class="bg-gray-500 hover:bg-gray-600 text-white p-3 rounded w-full text-lg transition">
            注册
          </button>
        </router-link>
      </div>
    </div>

    <!-- 底部导航栏 -->
    <BottomNavigation/>
  </div>
</template>

<script setup>
import { ref, computed, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import BottomNavigation from "@/view/association/BottomNavigation.vue";
import { loginApi } from '@/api/userApi.js'

import { useUserStore } from '@/stores/userStore.js'

// 路由实例
const router = useRouter()
let userStore

// 表单数据
const form = ref({
  phone: '',
  password: ''
})

// 加载状态
const isLoading = ref(false)

// 表单验证错误信息
const phoneError = ref('')
const pwdError = ref('')

// 验证手机号码
const validatePhone = () => {
  const reg = /^1[3-9]\d{9}$/
  if (!form.value.phone) {
    phoneError.value = '请输入手机号码'
    return false
  }
  if (!reg.test(form.value.phone)) {
    phoneError.value = '请输入正确的11位手机号码'
    return false
  }
  phoneError.value = ''
  return true
}

// 验证密码
const validatePwd = () => {
  if (!form.value.password) {
    pwdError.value = '请输入密码'
    return false
  }
  if (form.value.password.length < 6) {
    pwdError.value = '密码长度不能少于6位'
    return false
  }
  pwdError.value = ''
  return true
}

// 登录处理函数
const handleLogin = async () => {
  userStore = useUserStore()
  
  // 先做表单验证
  const isPhoneValid = validatePhone()
  const isPwdValid = validatePwd()
  if (!isPhoneValid || !isPwdValid) return

  try {
    isLoading.value = true
    // 调用登录接口
    const res = await loginApi({
      userId: form.value.phone,
      password: form.value.password
    })

    // 登录成功：保存用户信息到Pinia
    userStore.setUserInfo({
      userId: form.value.phone,
      token: res.token || '' // 兼容后端无token的情况
    })

    if (res.code === 200) { 
      // 登录成功：保存用户信息到Pinia
      userStore.setUserInfo({
        userId: form.value.phone,
        token: res.data?.userId || res.userId || '' // 兼容不同的返回结构
      })

      ElMessage.success(res.msg || '登录成功！')
      // 跳转到首页或之前的页面
      router.push('/index')
    } 
    // 2. 业务错误
    else if (res.code === 400 || res.code === 401 || res.code === 50001) {
      ElMessage.error(res.msg || '手机号或密码错误！')
    }
    else {
      ElMessage.warning(res.msg || '登录失败，请检查账号状态！')
    }
  } catch (error) {
    console.error('登录失败：', error)
    ElMessage.error('手机号或密码错误！')
  } finally {
    isLoading.value = false
  }
}

// 页面初始化时恢复用户状态
onMounted(() => {
  userStore = useUserStore()
  userStore.initUserState()
  // 如果已登录，直接跳首页
  if (userStore.isLogin) {
    router.push('/index')
  }
})

import { watch } from 'vue'
// 实时验证手机号
watch(() => form.value.phone, (val) => {
  if (val) validatePhone()
})
// 实时验证密码
watch(() => form.value.password, (val) => {
  if (val) validatePwd()
})
</script>


<style scoped>

.bg-blue {
  background-color: #1677ff;
}
.bg-green-500 {
  background-color: #52c41a;
}
.bg-green-600 {
  background-color: #389e0d;
}
.bg-gray-500 {
  background-color: #8c8c8c;
}
.bg-gray-600 {
  background-color: #737373;
}
.text-red-500 {
  color: #ff4d4f;
}
</style>