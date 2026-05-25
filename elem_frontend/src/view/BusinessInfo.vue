<template>
  <!-- 模板部分保持不变 -->
  <div class="flex flex-col h-full max-w-[1700px] mx-auto">
    <!--顶部固定 -->
    <TopNavigation :title="businessInfo?.businessName || '商家信息'"/>
    
    <!--中间部分：加载状态 + 动态内容 -->
    <div class="mt-[15%] flex-1 overflow-y-auto pb-12">
      <!-- 加载中 -->
      <div v-if="isLoading" class="flex justify-center items-center py-20">
        <span class="text-lg text-gray-500">加载商家信息中...</span>
      </div>

      <!-- 商家信息 + 菜品列表 -->
      <div v-else-if="businessInfo && foodList.length > 0">
        <!-- 商家头部信息 -->
        <BusinessIfo_big
          :feature="businessInfo.businessExplain || '暂无分类'"
          :name="businessInfo.businessName"
          :alt-text="`sj${businessInfo.businessId}`"
          :image-name="`${businessInfo.businessImg || 'default'}`"/>
        
        <!-- 动态菜品列表 -->
        <div v-for="(food, index) in foodList" :key="food.foodId">
          <BusinessInfo_center 
            :name2="food.foodExplain || ''"
            :name1="food.foodName"
            :alt-text="`sp${food.foodId}`"
            :image-name="`${food.foodImg || 'default'}`"
            :badge-number="getCartQuantity(food.foodId).toString()"
            :price="food.foodPrice"
            :dish-id="food.foodId"
            @add="handleAddCart(food)"
            @minus="handleMinusCart(food.foodId)"/>
        </div>
      </div>

      <!-- 空数据提示 -->
      <div v-else class="flex justify-center items-center py-20">
        <span class="text-lg text-gray-500">暂无菜品数据</span>
      </div>
    </div>

    <!-- 购物车部分：动态计算价格 -->
    <div class="fixed bottom-0 left-0 right-0 bg-[#4f4f50ff] z-50 h-3rem">
      <div class="text-container" style="position: absolute; top:0.9rem; left:6.3rem; transform: translate(-50%, -50%); color: white; font-size: 1rem; font-weight: bold;">
        ￥{{totalPrice.toFixed(2)}}
      </div>
      <div class="text-container text-gray-4" style="position: absolute; top:1.9rem; left:6.4rem; transform: translate(-50%, -50%); font-size: 0.6rem;">
        另需配送费{{businessInfo?.deliveryPrice || 3}}元
      </div>
      <div class="cart-icon-container"
           style="width: 3.6rem;height: 3.6rem;
           box-sizing: border-box;
           border: 1.6vw solid #444;
           border-radius: 50%;background-color: #3190E8;
           display: flex;justify-content: center;
           align-items: center;margin-top: -1rem;
           margin-left: 0.8rem;position: relative;">
        <i class="fa fa-shopping-cart" style="color: white; font-size: 1.5rem;"></i>
        <div style="position: absolute;top: -0.5rem;right: -2px;
        background-color: #fd0000ff;color: white;border-radius: 50%;
        width: 1rem;height: 1rem;font-size: 0.6rem;
        display: flex;justify-content: center;align-items: center;">
          {{totalCount}}
        </div>
      </div>


      <div 
        class="fixed bottom-0 right-0 bg-[#38c872ff] w-30 h-12"
        @click="goToOrder"
        v-if="totalCount > 0">
        <span class="absolute top-2.3 left-1.6rem text-white font-bold text-[1.4rem]">去结算</span>
      </div>
      <div v-else class="fixed bottom-0 right-0 bg-gray-500 w-30 h-12 cursor-not-allowed">
        <span class="absolute top-2.3 left-1.6rem text-white font-bold text-[1.4rem]">去结算</span>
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
import BusinessIfo_big from "@/view/association/BusinessIfo_big.vue";
import BusinessInfo_center from "@/view/association/BusinessInfo_center.vue";
import { getBusinessDetailApi } from '@/api/businessApi.js'
import { getFoodListApi } from '@/api/dishApi.js'
import { getCartListApi, addCartApi, updateCartApi, deleteCartApi } from '@/api/cartApi.js'
import { useUserStore } from '@/stores/userStore.js'

// 路由/导航
const route = useRoute()
const router = useRouter()

// 用户状态（组合式Pinia）
const userStore = useUserStore()

// 响应式数据
const isLoading = ref(true)
const businessInfo = ref(null)
const foodList = ref([])
const cartList = ref([]) // 后端返回的购物车列表

// 当前商家ID
const currentBusinessId = computed(() => {
  return Number(route.params.businessId)
})

const goToOrder = () => {
  if (!currentBusinessId.value || currentBusinessId.value <= 0) {
    ElMessage.error('当前商家ID无效！');
    return;
  }

  router.push({
    path: '/Order',
    query: { businessId: currentBusinessId.value + '' } // 转字符串，避免类型问题
  });
};
// 快捷获取userId
const userId = computed(() => userStore.userInfo.userId)

// 计算属性：购物车总数量
const totalCount = computed(() => {
  return cartList.value.reduce((sum, item) => sum + item.quantity, 0)
})

// 计算属性：购物车总价
const totalPrice = computed(() => {
  return cartList.value.reduce((sum, cartItem) => {
    const food = foodList.value.find(f => f.foodId === cartItem.foodId)
    return sum + (food?.foodPrice || 0) * cartItem.quantity
  }, 0)
})

// 获取某个菜品在购物车中的数量
const getCartQuantity = (foodId) => {
  const cartItem = cartList.value.find(item => item.foodId === foodId)
  return cartItem?.quantity || 0
}

// 加载购物车列表
const fetchCartList = async () => {
  if (!userId.value || !currentBusinessId.value || isNaN(currentBusinessId.value)) {
    cartList.value = []
    return
  }

  try {
    const res = await getCartListApi(userId.value, currentBusinessId.value)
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

// 获取商家详情
const fetchBusinessDetail = async () => {
  if (!currentBusinessId.value || isNaN(currentBusinessId.value)) return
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

// 获取菜品列表
const fetchFoodList = async () => {
  if (!currentBusinessId.value || isNaN(currentBusinessId.value)) return
  try {
    const res = await getFoodListApi(currentBusinessId.value)
    if (res.code === 200) {
      foodList.value = res.data || []
    } else {
      ElMessage.warning(res.msg || '获取菜品列表失败')
    }
  } catch (error) {
    console.error('获取菜品列表失败：', error)
    const err = error
    if (err.response?.status === 404) {
      ElMessage.error('菜品接口不存在，请检查后端路径配置')
    } else {
      ElMessage.error('网络异常，获取菜品列表失败')
    }
  }
}

// 添加商品到购物车
const handleAddCart = async (food) => {
  // 前置校验：确保登录
  if (!userStore.isLogin || !userId.value) {
    ElMessage.warning('请先登录')
    router.push('/login')
    return
  }

  // 查找该菜品是否已在购物车中
  const existingCartItem = cartList.value.find(item => item.foodId === food.foodId)
  
  try {
    if (existingCartItem) {
      // 已存在：更新数量
      const newQuantity = existingCartItem.quantity + 1
      const res = await updateCartApi(existingCartItem.cartId, newQuantity)
      if (res.code === 200) {
        // 更新本地购物车
        existingCartItem.quantity = newQuantity
        ElMessage.success(`已添加${food.foodName}到购物车`)
      } else {
        ElMessage.error(res.msg || '更新购物车失败')
      }
    } else {
      // 不存在：新增购物车项
      const cartItem = {
        userId: userId.value,
        businessId: currentBusinessId.value,
        foodId: food.foodId,
        quantity: 1,
        delTag: 1 // 正常状态
      }
      const res = await addCartApi(cartItem)
      if (res.code === 200) {
        // 重新加载购物车列表
        await fetchCartList()
        ElMessage.success(`已添加${food.foodName}到购物车`)
      } else {
        ElMessage.error(res.msg || '添加购物车失败')
      }
    }
  } catch (error) {
    console.error('操作购物车失败：', error)
    ElMessage.error('网络异常，操作购物车失败')
  }
}

// 减少购物车数量
const handleMinusCart = async (foodId) => {
  // 前置校验：确保登录
  if (!userStore.isLogin || !userId.value) {
    ElMessage.warning('请先登录')
    router.push('/login')
    return
  }

  const cartItem = cartList.value.find(item => item.foodId === foodId)
  if (!cartItem) return

  try {
    if (cartItem.quantity === 1) {
      const res = await deleteCartApi(cartItem.cartId)
      if (res.code === 200) {
        // 从本地列表移除
        cartList.value = cartList.value.filter(item => item.foodId !== foodId)
        ElMessage.success('已从购物车移除')
      } else {
        ElMessage.error(res.msg || '删除购物车项失败')
      }
    } else {
      const newQuantity = cartItem.quantity - 1
      const res = await updateCartApi(cartItem.cartId, newQuantity)
      if (res.code === 200) {
        cartItem.quantity = newQuantity
      } else {
        ElMessage.error(res.msg || '更新购物车失败')
      }
    }
  } catch (error) {
    console.error('操作购物车失败：', error)
    ElMessage.error('网络异常，操作购物车失败')
  }
}

// 初始化数据
const initData = async () => {
  isLoading.value = true
  
  // 加载商家和菜品
  await Promise.all([
    fetchBusinessDetail(),
    fetchFoodList()
  ])

  if (userStore.isLogin && userId.value) {
    await fetchCartList()
  }
  
  isLoading.value = false
}

// 监听用户登录状态变化
watch(
  () => [userStore.isLogin, userId.value], // 监听isLogin和userId变化
  ([isLogin, userId]) => {
    if (isLogin && userId && currentBusinessId.value) {
      fetchCartList() // 用户登录状态/ID变化后重新加载购物车
    } else {
      cartList.value = [] // 未登录时清空购物车
    }
  },
  { immediate: true, deep: true }
)

// 监听路由参数变化
watch(
  () => route.params.businessId,
  () => {
    if (userStore.isLogin) { // 确保登录后再初始化
      initData()
    }
  },
  { immediate: false }
)

// 页面挂载：先初始化用户状态，再加载数据
onMounted(async () => {
  userStore.initUserState()

  initData()
})
</script>

<style scoped>
.pointer-events-auto {
  pointer-events: auto;
}
.cursor-not-allowed {
  cursor: not-allowed;
}
</style>