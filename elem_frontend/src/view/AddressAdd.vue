<template>
  <div class="flex flex-col h-full max-w-[1700px] mx-auto">
    <!-- 顶部导航 -->
    <TopNavigation title="新增地址" @back="handleBack"/>

    <!-- 表单内容 -->
    <div class="flex-1 overflow-y-auto mt-16 px-2 pb-12">
      <div class="space-y-4 mt-4">
        <!-- 联系人 -->
        <div>
          <label class="block text-gray-700 mb-1">联系人 <span class="text-red-500">*</span></label>
          <input 
            v-model="form.contactName" 
            type="text" 
            class="w-full p-2 border border-gray-300 rounded"
            placeholder="请输入联系人"
          >
        </div>

        <!-- 新增：联系人性别 -->
        <div>
          <label class="block text-gray-700 mb-1">性别 <span class="text-red-500">*</span></label>
          <div class="flex space-x-6 mt-1">
            <label class="flex items-center cursor-pointer">
              <input 
                v-model="form.contactSex" 
                type="radio" 
                value="1" 
                class="mr-2"
              > 
              <span>男</span>
            </label>
            <label class="flex items-center cursor-pointer">
              <input 
                v-model="form.contactSex" 
                type="radio" 
                value="2" 
                class="mr-2"
              > 
              <span>女</span>
            </label>
          </div>
        </div>

        <!-- 手机号 -->
        <div>
          <label class="block text-gray-700 mb-1">手机号 <span class="text-red-500">*</span></label>
          <input 
            v-model="form.contactTel" 
            type="tel" 
            class="w-full p-2 border border-gray-300 rounded"
            placeholder="请输入手机号"
          >
        </div>

        <!-- 地址 -->
        <div>
          <label class="block text-gray-700 mb-1">详细地址 <span class="text-red-500">*</span></label>
          <textarea 
            v-model="form.address" 
            class="w-full p-2 border border-gray-300 rounded"
            rows="3"
            placeholder="请输入详细地址"
          ></textarea>
        </div>

        <!-- 新增：是否默认地址 -->
        <div class="mt-2">
          <label class="flex items-center cursor-pointer">
            <input 
              v-model="form.isDefault" 
              type="checkbox" 
              class="mr-2"
              true-value="1"
              false-value="0"
            > 
            <span>设为默认地址</span>
          </label>
        </div>

        <!-- 保存按钮 -->
        <button 
          class="w-full bg-blue-500 text-white py-2 rounded mt-6"
          @click="saveAddress"
          :disabled="!form.contactName || !form.contactSex || !form.contactTel || !form.address"
        >
          保存地址
        </button>
      </div>
    </div>

    <!-- 底部导航 -->
    <BottomNavigation/>
  </div>
</template>

<script setup>
import { ref } from 'vue'
import { useRouter, useRoute } from 'vue-router'
import { ElMessage } from 'element-plus'
import TopNavigation from "@/view/association/TopNavigation.vue";
import BottomNavigation from "@/view/association/BottomNavigation.vue";
import { useUserStore } from '@/stores/userStore.js'
import { addAddressApi } from '@/api/addressApi.js'

// 路由/导航
const router = useRouter()
const route = useRoute()

// 用户状态
const userStore = useUserStore()

// 表单数据
const form = ref({
  contactName: '',
  contactSex: '',
  contactTel: '',
  address: '',
  userId: userStore.userInfo.userId || '',
  isDefault: 0, // 是否默认（0=否，1=是）
  delTag: 1,    // 新增：删除标记
  daId: 0       // 新增：地址ID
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

// 保存地址
const saveAddress = async () => {
  // 强化校验：新增性别校验
  if (!form.value.contactName) {
    ElMessage.warning('请填写联系人')
    return
  }
  if (!form.value.contactSex) {
    ElMessage.warning('请选择性别')
    return
  }
  if (!form.value.contactTel) {
    ElMessage.warning('请填写手机号')
    return
  }
  if (!form.value.address) {
    ElMessage.warning('请填写详细地址')
    return
  }

  try {
    // 确保userId正确赋值
    form.value.userId = userStore.userInfo.userId
    // 调用新增接口
    const res = await addAddressApi(form.value)
    if (res.code === 200) {
      ElMessage.success('地址新增成功')
      // 跳回原地址
      handleBack();
    } else {
      ElMessage.error(res.msg || '地址新增失败')
    }
  } catch (error) {
    console.error('新增地址失败：', error)
    ElMessage.error('网络异常，新增地址失败')
  }
}
</script>

<style scoped>

input[type="radio"], input[type="checkbox"] {
  accent-color: #1677ff; /* 适配蓝色主题 */
}
.space-y-4 > * + * {
  margin-top: 1rem;
}
</style>