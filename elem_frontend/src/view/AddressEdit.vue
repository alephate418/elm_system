<template>
  <div class="flex flex-col h-full max-w-[1700px] mx-auto">
    <!-- 顶部导航 -->
    <TopNavigation title="编辑地址" @back="handleBack"/>

    <!-- 表单内容 -->
    <div class="flex-1 overflow-y-auto mt-16 px-2 pb-12">
      <div v-if="isLoading" class="flex justify-center items-center py-20">
        <span class="text-lg text-gray-500">加载地址中...</span>
      </div>

      <div v-else class="space-y-4 mt-4">
        <!-- 联系人 -->
        <div>
          <label class="block text-gray-700 mb-1">联系人</label>
          <input 
            v-model="form.contactName" 
            type="text" 
            class="w-full p-2 border border-gray-300 rounded"
          >
        </div>

        <!-- 手机号 -->
        <div>
          <label class="block text-gray-700 mb-1">手机号</label>
          <input 
            v-model="form.contactTel" 
            type="tel" 
            class="w-full p-2 border border-gray-300 rounded"
          >
        </div>

        <!-- 地址 -->
        <div>
          <label class="block text-gray-700 mb-1">详细地址</label>
          <textarea 
            v-model="form.address" 
            class="w-full p-2 border border-gray-300 rounded"
            rows="3"
          ></textarea>
        </div>

        <!-- 保存按钮 -->
        <button 
          class="w-full bg-blue-500 text-white py-2 rounded mt-6"
          @click="updateAddress"
          :disabled="!form.contactName || !form.contactTel || !form.address"
        >
          保存修改
        </button>
      </div>
    </div>

    <!-- 底部导航 -->
    <BottomNavigation/>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRouter, useRoute } from 'vue-router'
import { ElMessage } from 'element-plus'
import TopNavigation from "@/view/association/TopNavigation.vue";
import BottomNavigation from "@/view/association/BottomNavigation.vue";
import { useUserStore } from '@/stores/userStore.js'
import { getAddressDetailApi, updateAddressApi } from '@/api/addressApi.js'

// 路由/导航
const router = useRouter()
const route = useRoute()

// 用户状态
const userStore = useUserStore()

// 响应式数据
const isLoading = ref(true)
const form = ref({
  addressId: 0,
  contactName: '',
  contactTel: '',
  address: '',
  userId: ''
})

// 返回上一页
const handleBack = () => {
  const redirectPath = route.query.redirect;
  if (redirectPath) {
    router.push(redirectPath); // 直接跳转回原地址
  } else {
    router.push('/Address');
  }
};

// 加载地址详情
const fetchAddressDetail = async () => {
  const addressId = Number(route.query.addressId)
  if (!addressId) {
    ElMessage.error('地址ID无效')
    handleBack()
    return
  }
  try {
    const res = await getAddressDetailApi(addressId)
    if (res.code === 200) {
      form.value = res.data
      form.value.userId = userStore.userInfo.userId
    } else {
      ElMessage.error(res.msg || '加载地址详情失败')
      handleBack()
    }
  } catch (error) {
    console.error('加载地址详情失败：', error)
    ElMessage.error('网络异常，加载地址详情失败')
    handleBack()
  } finally {
    isLoading.value = false
  }
}

// 更新地址
const updateAddress = async () => {
  if (!form.value.contactName || !form.value.contactTel || !form.value.address) {
    ElMessage.warning('请填写完整地址信息')
    return
  }
  try {
    const res = await updateAddressApi(form.value)
    if (res.code === 200) {
      ElMessage.success('地址修改成功')
      handleBack()
    } else {
      ElMessage.error(res.msg || '地址修改失败')
    }
  } catch (error) {
    console.error('修改地址失败：', error)
    ElMessage.error('网络异常，修改地址失败')
  }
}

// 初始化
onMounted(() => {
  userStore.initUserState()
  if (userStore.isLogin) {
    fetchAddressDetail()
  } else {
    router.push('/login')
  }
})
</script>