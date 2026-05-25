<template>
  <div class="flex flex-col h-full max-w-[1700px] mx-auto">
    <!-- 蓝色部分固定在顶部 -->
    <div class="p-5 text-center bg-blue h-15 text-white text-[2rem] h-[7%] fixed top-0 left-0 w-full z-10 flex items-center justify-center">
      用户注册
    </div>

    <!-- 中间部分：允许滚动 -->
    <div class="flex-1 overflow-y-auto mt-[7%] mb-[7%] p-4">
      <!-- 手机号码 -->
      <div class="p-2 mt-6 mb-2">
        <label class="w-24 inline-block text-lg">手机号码：</label>
        <input 
          v-model="form.phone" 
          type="text" 
          class="outline-none border border-gray-300 rounded px-3 py-2 w-[60%] mt-1" 
          placeholder="请输入11位手机号码"
          @input="validatePhone"
        >
        <span class="text-red-500 text-sm ml-2" v-if="phoneError">{{ phoneError }}</span>
      </div>

      <!-- 密码 -->
      <div class="p-2 mt-4 mb-2">
        <label class="w-24 inline-block text-lg">密码：</label>
        <input 
          v-model="form.password" 
          type="password" 
          class="outline-none border border-gray-300 rounded px-3 py-2 w-[60%] mt-1" 
          placeholder="请输入6位以上密码"
          @input="validatePwd"
        >
        <span class="text-red-500 text-sm ml-2" v-if="pwdError">{{ pwdError }}</span>
      </div>

      <!-- 确认密码 -->
      <div class="p-2 mt-4 mb-2">
        <label class="w-24 inline-block text-lg">确认密码：</label>
        <input 
          v-model="form.confirmPassword" 
          type="password" 
          class="outline-none border border-gray-300 rounded px-3 py-2 w-[60%] mt-1" 
          placeholder="请再次输入密码"
          @input="validateConfirmPwd"
        >
        <span class="text-red-500 text-sm ml-2" v-if="confirmPwdError">{{ confirmPwdError }}</span>
      </div>

      <!-- 用户姓名 -->
      <div class="p-2 mt-4 mb-2">
        <label class="w-24 inline-block text-lg">用户姓名：</label>
        <input 
          v-model="form.userName" 
          type="text" 
          class="outline-none border border-gray-300 rounded px-3 py-2 w-[60%] mt-1" 
          placeholder="请输入真实姓名"
          @input="validateUserName"
        >
        <span class="text-red-500 text-sm ml-2" v-if="userNameError">{{ userNameError }}</span>
      </div>

      <!-- 性别 -->
      <div class="p-2 mt-4 mb-2 flex items-center">
        <label class="w-24 inline-block text-lg mr-2">性别：</label>
        <input 
          type="radio" 
          name="sex" 
          value="1" 
          v-model="form.sex" 
          class="mr-2" 
          style="width:6vw;height: 3.2vw;"
        >男
        <input 
          type="radio" 
          name="sex" 
          value="2" 
          v-model="form.sex" 
          class="ml-4 mr-2" 
          style="width:6vw;height: 3.2vw;"
        >女
      </div>

      <!-- 注册按钮 -->
      <div class="p-2 mt-8 flex justify-center">
        <button 
          @click="handleRegister" 
          class="bg-green-500 hover:bg-green-600 text-white p-3 rounded w-[90%] text-lg transition"
          :disabled="isLoading"
        >
          <span v-if="isLoading">注册中...</span>
          <span v-else>注册</span>
        </button>
      </div>

      <!-- 返回登录 -->
      <div class="p-2 mt-4 flex justify-center">
        <router-link to="/login" class="text-blue-500 text-lg">
          已有账号？立即登录
        </router-link>
      </div>
    </div>

    <!--底部导航栏-->
    <BottomNavigation/>
  </div>
</template>

<script setup>
import { ref } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import BottomNavigation from "@/view/association/BottomNavigation.vue";
import { registerApi } from '@/api/userApi.js'

// 路由实例
const router = useRouter()

// 表单数据
const form = ref({
  phone: '',
  password: '',
  confirmPassword: '',
  userName: '',
  sex: 'male' // 默认选中男
})

// 加载状态
const isLoading = ref(false)

// 表单验证错误信息
const phoneError = ref('')
const pwdError = ref('')
const confirmPwdError = ref('')
const userNameError = ref('')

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
  // 可选：密码强度验证
  // const strongReg = /^(?=.*[a-zA-Z])(?=.*\d).{6,}$/
  // if (!strongReg.test(form.value.password)) {
  //   pwdError.value = '密码需包含字母和数字'
  //   return false
  // }
  pwdError.value = ''
  return true
}

// 验证确认密码
const validateConfirmPwd = () => {
  if (!form.value.confirmPassword) {
    confirmPwdError.value = '请输入确认密码'
    return false
  }
  if (form.value.confirmPassword !== form.value.password) {
    confirmPwdError.value = '两次输入的密码不一致'
    return false
  }
  confirmPwdError.value = ''
  return true
}

// 验证用户姓名
const validateUserName = () => {
  if (!form.value.userName) {
    userNameError.value = '请输入用户姓名'
    return false
  }
  if (form.value.userName.length > 20) {
    userNameError.value = '姓名长度不能超过20位'
    return false
  }
  userNameError.value = ''
  return true
}

// 表单整体验证
const validateForm = () => {
  const isPhoneValid = validatePhone()
  const isPwdValid = validatePwd()
  const isConfirmPwdValid = validateConfirmPwd()
  const isUserNameValid = validateUserName()
  return isPhoneValid && isPwdValid && isConfirmPwdValid && isUserNameValid
}

// 注册处理函数
const handleRegister = async () => {
  // 表单整体验证
  if (!validateForm()) return

  try {
    isLoading.value = true
    // 调用注册接口
    const res = await registerApi({
      userId: form.value.phone,
      password: form.value.password,
      confirmPassword: form.value.confirmPassword,
      userName: form.value.userName,
      userSex: form.value.sex
    })

    // 根据返回码判断结果
    if (res.code === 200 || res.code === 0) {
      ElMessage.success(res.msg || '注册成功！即将跳转到登录页')
      // 注册成功后跳转到登录页
      setTimeout(() => {
        router.push('/login')
      }, 1500)
    } else if (res.code === 400 || res.code === 50001) {
      // 手机号已注册等业务错误
      ElMessage.error(res.msg || '注册失败，该手机号已被注册')
    } else {
      ElMessage.warning(res.msg || '注册失败，请稍后重试')
    }
  } catch (error) {
    console.error('注册失败：', error)
    const err = error
    // 网络错误
    if (!err.response) {
      ElMessage.error('网络异常，请检查网络连接')
    } 
    // 服务器错误
    else if (err.response.status >= 500) {
      ElMessage.error('服务器内部错误，请稍后重试')
    } 
    // 其他错误
    else {
      ElMessage.error('注册失败，未知错误')
    }
  } finally {
    isLoading.value = false
  }
}
</script>

<style scoped>
/* 样式优化 */
.bg-blue {
  background-color: #1677ff;
}
.bg-green-500 {
  background-color: #52c41a;
}
.bg-green-600 {
  background-color: #389e0d;
}
.text-red-500 {
  color: #ff4d4f;
}
.text-blue-500 {
  color: #1677ff;
}
/* 禁用按钮样式 */
button:disabled {
  background-color: #a3d987;
  cursor: not-allowed;
}
</style>