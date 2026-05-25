<template>
  <div class="flex flex-col h-full max-w-[1700px] mx-auto">
    <!-- 顶部 -->
    <TopNavigation title="确认订单" @back="handleBack"/>

    <!-- 加载中 -->
    <div v-if="isLoading" class="flex justify-center items-center py-20">
      <span class="text-lg text-gray-500">加载订单信息中...</span>
    </div>

    <!-- 订单内容 -->
    <div v-else class="flex-1 overflow-y-auto pb-12">
      <!-- 配送地址 -->
      <div class="relative w-100 h-31 bg-blue mt-4">
        <span class="absolute top-[3rem] left-2 text-white text-xs">订单配送至：</span>
        <span class="absolute top-[4rem] left-2 text-white font-bold text-[1.4rem]">{{address.address}}</span>
        <i
            class="fa fa-angle-right absolute left-[23.7rem] top-[4.5rem] text-white text-10xl"
            @click="goToAddress"
        ></i>
        <span class="absolute top-[6.2rem] left-2 text-white text-xs">{{address.contactName}} {{address.contactTel}}</span>
      </div>

      <!-- 商家信息 -->
      <div class="relative w-100 h-12  mt-1">
        <span class="absolute top-[0.5rem] left-2.5 text-[#656565ff] text-[1.2rem] font-bold">{{businessInfo?.businessName}}</span>
      </div>
      <div class=" h-0.1 bg-gray-300"></div>

      <!-- 订单商品列表 -->
      <div v-if="orderDetails.length > 0">
        <oder_center
            v-for="(detail, index) in orderDetails"
            :key="detail.foodId"
            :name="`${detail.foodName} x${detail.quantity}`"
            :price="detail.foodPrice"
            :alt-text="`sp${detail.foodId}`"
            :image-name="`${detail.foodImg || 'default'}`"/>
      </div>

      <!-- 空订单提示 -->
      <div v-else class="flex justify-center items-center py-10">
        <span class="text-gray-500 text-lg">订单为空，请先添加商品到购物车</span>
      </div>

      <!-- 费用明细 -->
      <div class="relative w-100 h-14 mt-3">
        <span class="span_1 top-1rem left-0.7rem">商品总价</span>
        <span class="span_1 top-1rem left-22.4rem">￥{{goodsTotalPrice.toFixed(2)}}</span>
      </div>
      <div class="relative w-100 h-14">
        <span class="span_1 top-1rem left-0.7rem">配送费</span>
        <span class="span_1 top-1rem left-22.4rem">￥{{deliveryFee}}</span>
      </div>
      <div class="relative w-100 h-14">
        <span class="span_1 top-1rem left-0.7rem font-bold">订单总价</span>
        <span class="span_1 top-1rem left-22.4rem font-bold text-red-500">￥{{totalPrice.toFixed(2)}}</span>
      </div>
    </div>

    <div class="fixed bottom-0 left-0 right-0 bg-[#4f4f50ff] z-50 h-3rem" v-if="!isLoading">
      <span class="absolute top-[0.5rem] left-[7rem] text-white font-bold text-[1.3rem]">￥{{totalPrice.toFixed(2)}}</span>
      <router-link
          to="/Payment"
          :query="{ businessId: currentBusinessId }"
          class="pointer-events-auto"
          v-if="orderDetails.length > 0"
      >
        <div class="fixed bottom-0 right-0 bg-[#38c872ff] w-30 h-12">
          <span class="absolute top-2.3 left-1.6rem text-white font-bold text-[1.4rem]">去支付</span>
        </div>
      </router-link>
      <div v-else class="fixed bottom-0 right-0 bg-gray-500 w-30 h-12 cursor-not-allowed">
        <span class="absolute top-2.3 left-1.6rem text-white font-bold text-[1.4rem]">去支付</span>
      </div>
    </div>
  </div>
</template>

<script setup>
import 'font-awesome/css/font-awesome.min.css';
import { ref, onMounted, computed, watch } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import TopNavigation from "@/view/association/TopNavigation.vue";
import oder_center from './association/oder_center.vue';
import { useUserStore } from '@/stores/userStore.js'
import { getCartListApi } from '@/api/cartApi.js'
import { getBusinessDetailApi } from '@/api/businessApi.js'
import { getFoodListApi } from '@/api/dishApi.js'
import { getUserAddressApi } from '@/api/orderApi.js'
import { getAddressDetailApi } from '@/api/addressApi.js'

// 1. 先定义所有基础变量/路由/状态
const route = useRoute()
const router = useRouter()
const userStore = useUserStore()

// 2. 定义响应式数据
const isLoading = ref(true)
const cartList = ref([])
const foodList = ref([])
const businessInfo = ref(null)
const address = ref({
  address: '沈阳市浑南区智慧四街1-121号',
  contactName: '先生',
  contactTel: '13656785432'
})
const currentBusinessId = ref(0)

const handleBack = () => {
  router.go(-1)
}

const fetchCartList = async () => {
  if (!userStore.isLogin || !userStore.userInfo.userId || !currentBusinessId.value) {
    cartList.value = []
    return
  }
  try {
    const res = await getCartListApi(userStore.userInfo.userId, currentBusinessId.value)
    if (res.code === 200) {
      cartList.value = res.data || []
    } else {
      ElMessage.warning(res.msg || '加载购物车失败')
    }
  } catch (error) {
    console.error('加载购物车失败：', error)
    ElMessage.error('网络异常，加载购物车失败')
  }
}

const fetchFoodList = async () => {
  if (!currentBusinessId.value) return
  try {
    const res = await getFoodListApi(currentBusinessId.value)
    if (res.code === 200) {
      foodList.value = res.data || []
    } else {
      ElMessage.warning(res.msg || '加载菜品列表失败')
    }
  } catch (error) {
    console.error('加载菜品列表失败：', error)
    ElMessage.error('网络异常，加载菜品列表失败')
  }
}

const fetchBusinessDetail = async () => {
  if (!currentBusinessId.value) return
  try {
    const res = await getBusinessDetailApi(currentBusinessId.value)
    if (res.code === 200) {
      businessInfo.value = res.data
    } else {
      ElMessage.warning(res.msg || '获取商家信息失败')
    }
  } catch (error) {
    console.error('获取商家详情失败：', error)
    ElMessage.error('网络异常，获取商家信息失败')
  }
}

const fetchUserAddress = async () => {
  if (!userStore.isLogin || !userStore.userInfo.userId) return
  try {
    const res = await getUserAddressApi(userStore.userInfo.userId)
    if (res.code === 200 && res.data.length > 0) {
      address.value = res.data[0]
    }
  } catch (error) {
    console.error('加载配送地址失败：', error)
  }
}

// 4. 定义 initOrderData
const initOrderData = async () => {
  isLoading.value = true

  if (!userStore.isLogin) {
    ElMessage.warning('请先登录')
    router.push('/login')
    isLoading.value = false
    return
  }

  if (!currentBusinessId.value) {
    ElMessage.warning('订单信息异常')
    router.go(-1)
    isLoading.value = false
    return
  }

  await Promise.all([
    fetchCartList(),
    fetchFoodList(),
    fetchBusinessDetail(),
    fetchUserAddress()
  ])

  if (cartList.value.length === 0) {
    ElMessage.info('购物车为空，无法创建订单')
  }

  isLoading.value = false
}

const goToAddress = () => {
  if (!currentBusinessId.value) {
    ElMessage.warning('商家信息异常，无法选择地址')
    return
  }
  const currentPath = router.resolve({
    path: '/Order',
    query: { businessId: currentBusinessId.value }
  }).fullPath;

  router.push({
    path: '/Address',
    query: { redirect: currentPath }
  });
};

// 6. 定义计算属性
const orderDetails = computed(() => {
  return cartList.value.map(cartItem => {
    const food = foodList.value.find(f => f.foodId === cartItem.foodId)
    return {
      foodId: cartItem.foodId,
      foodName: food?.foodName || '未知菜品',
      foodImg: food?.foodImg,
      quantity: cartItem.quantity,
      foodPrice: food?.foodPrice || 0,
      subtotal: (food?.foodPrice || 0) * cartItem.quantity
    }
  })
})

const goodsTotalPrice = computed(() => {
  return orderDetails.value.reduce((sum, item) => sum + item.subtotal, 0)
})

const deliveryFee = computed(() => {
  return businessInfo.value?.deliveryPrice || 3
})

const totalPrice = computed(() => {
  return goodsTotalPrice.value + deliveryFee.value
})

watch(
    () => route.query,
    async (newQuery) => {
      // 处理 businessId
      const bizId = Number(newQuery.businessId)
      if (!isNaN(bizId) && bizId > 0) {
        currentBusinessId.value = bizId
        if (userStore.isLogin) {
          await initOrderData() // 此时 initOrderData 已定义
        }
      }

      // 处理地址ID
      const addressId = Number(newQuery.selectedAddressId)
      if (!isNaN(addressId) && addressId > 0 && userStore.isLogin) {
        try {
          const res = await getAddressDetailApi(addressId)
          if (res.code === 200) {
            address.value = {
              address: res.data.address,
              contactName: res.data.contactName,
              contactTel: res.data.contactTel
            }
          } else {
            ElMessage.warning('加载选中地址失败，使用默认地址')
          }
        } catch (error) {
          console.error('加载选中地址失败：', error)
          ElMessage.warning('加载选中地址失败，使用默认地址')
        }
      }
    },
    { immediate: true, deep: true }
)

onMounted(() => {
  userStore.initUserState()

  const initBizId = Number(route.query.businessId) || Number(route.params.businessId)
  if (!isNaN(initBizId) && initBizId > 0) {
    currentBusinessId.value = initBizId
  }

  if (userStore.isLogin) {
    initOrderData()
  }
})
</script>

<style scoped>
/* 样式不变 */
.span_1 {
  position:absolute;
  color:#656565ff; font-size:1rem;
}
.pointer-events-auto {
  pointer-events: auto;
}
.cursor-not-allowed {
  cursor: not-allowed;
}
</style>