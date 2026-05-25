<template>
  <div class="flex flex-col h-full max-w-[1700px] mx-auto">
    <!-- 顶部导航 -->
    <TopNavigation title="地址管理" @back="handleBack"/>

    <!-- 地址列表 -->
    <div class="flex-1 overflow-y-auto mt-16 pb-12">
      <!-- 加载中 -->
      <div v-if="isLoading" class="flex justify-center items-center py-20">
        <span class="text-lg text-gray-500">加载地址中...</span>
      </div>

      <!-- 地址列表 -->
      <div v-else-if="addressList.length > 0" class="space-y-3 px-2">
        <div 
          v-for="(addr, index) in addressList" 
          :key="addr.daId"
          class="bg-white p-3 rounded-md border border-gray-200 relative"
          @click="selectAddress(addr)"
        >
          <!-- 地址信息 -->
          <div class="font-bold">{{addr.contactName}} {{addr.contactTel}}</div>
          <div class="text-gray-600 mt-1">{{addr.address}}</div>
          
          <!-- 操作按钮 -->
          <div class="absolute right-2 top-2 flex space-x-2">
            <button @click.stop="goToEdit(addr.daId)" class="text-blue-500">
              <i class="fa fa-pencil"></i>
            </button>
            <button @click.stop="deleteAddress(addr.daId)" class="text-red-500">
              <i class="fa fa-times"></i>
            </button>
          </div>
        </div>
      </div>

      <!-- 空地址提示 -->
      <div v-else class="flex justify-center items-center py-20">
        <span class="text-gray-500 text-lg">暂无配送地址</span>
      </div>

      <!-- 新增地址按钮 -->
      <button 
        class="fixed bottom-16 left-0 right-0 mx-auto w-90 bg-blue-500 text-white py-2 rounded-md flex items-center justify-center"
        @click="goToAdd"
      >
        <i class="fa fa-plus mr-2"></i>新增收货地址
      </button>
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
import { useUserStore } from '@/stores/userStore'
import { getUserAddressApi, deleteAddressApi } from '@/api/addressApi'

// 路由/导航
const router = useRouter()
const route = useRoute()

// 用户状态
const userStore = useUserStore()

// 响应式数据
const isLoading = ref(true)
const addressList = ref([])

// 返回上一页
const handleBack = () => {
  router.go(-1)
}

// 加载用户地址列表
const fetchAddressList = async () => {
  if (!userStore.isLogin || !userStore.userInfo.userId) {
    ElMessage.warning('请先登录')
    router.push('/login')
    return
  }
  try {
    isLoading.value = true
    const res = await getUserAddressApi(userStore.userInfo.userId)
    if (res.code === 200) {
      addressList.value = res.data || []
    } else {
      ElMessage.warning(res.msg || '加载地址失败')
    }
  } catch (error) {
    console.error('加载地址失败：', error)
    ElMessage.error('网络异常，加载地址失败')
  } finally {
    isLoading.value = false
  }
}

// 选择地址
const selectAddress = (addr) => {
  // 解析原跳转地址的参数
  const redirectPath = route.query.redirect;
  const redirectRoute = router.resolve(redirectPath || '/Order');
  
  // 拼接参数：保留原有的businessId，新增selectedAddressId
  const queryParams = {
    ...redirectRoute.query, // 保留businessId等原有参数
    selectedAddressId: addr.daId + '' // 新增选中的地址ID
  };

  // 跳转回订单页，携带所有参数
  router.push({
    path: redirectRoute.path,
    query: queryParams
  });
};

// 跳转新增地址页
const goToAdd = () => {
  router.push({
    path: '/AddressAdd',
    query: { redirect: route.fullPath }
  })
}

// 跳转编辑地址页
const goToEdit = (addressId) => {
    console.log(addressId)
  router.push({
    path: '/AddressEdit',
    query: { addressId, redirect: route.fullPath }
  })
}

// 删除地址
const deleteAddress = async (addressId) => {
  try {
    console.log(addressId)
    const res = await deleteAddressApi(addressId, userStore.userInfo.userId)
    if (res.code === 200) {
      ElMessage.success('地址删除成功')
      // 重新加载地址列表
      fetchAddressList()
    } else {
      ElMessage.error(res.msg || '地址删除失败')
    }
  } catch (error) {
    console.error('删除地址失败：', error)
    ElMessage.error('网络异常，删除地址失败')
  }
}

// 初始化
onMounted(() => {
  userStore.initUserState()
  if (userStore.isLogin) {
    fetchAddressList()
  } else {
    router.push('/login')
  }
})
</script>

<style scoped>
.space-y-3 > * + * {
  margin-top: 0.75rem;
}
</style>