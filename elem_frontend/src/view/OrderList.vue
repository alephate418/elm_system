<template>
  <div class="flex flex-col h-full max-w-[1700px] mx-auto">
    <!-- 顶部导航栏 -->
    <header class="bg-blue text-white fixed top-0 left-0 w-full z-30 shadow-md">
      <TopNavigation title="我的订单"/>
    </header>
    
    <!-- 主内容区 -->
    <main class="flex-grow pt-16 pb-20 container mx-auto px-4">
      <!-- 加载中 -->
      <div v-if="isLoading" class="flex justify-center items-center py-20">
        <span class="text-lg text-gray-500">加载订单列表中...</span>
      </div>

      <!-- 空订单提示 -->
      <div v-else-if="orderVOList.length === 0" class="flex justify-center items-center py-20">
        <span class="text-lg text-gray-500">暂无订单记录</span>
      </div>

      <!-- 未支付订单 -->
      <section v-else class="mb-8">
        <h2 class="text-gray-500 text-lg font-medium mb-4">待付款订单：</h2>
        <!-- 无待付款订单时提示 -->
        <div v-if="unpaidOrderVOList.length === 0" class="flex justify-center items-center py-4 text-gray-500">
          暂无待付款订单
        </div>
        <div 
          v-for="(orderVO, index) in unpaidOrderVOList" 
          :key="orderVO.order.orderId" 
          class="mb-4 pb-3 border-b border-gray-100"
        >
          <div class="p-4">
            <div class="flex justify-between items-center">
              <div class="flex items-center">
                <h3 class="font-medium mr-2">{{ orderVO.businessName || '未知商家' }}</h3>
                <i
                  @click="toggleDetail(index, 'unpaid')"
                  :class="[
                    'fa',
                    unpaidDetailVisible[index] ? 'fa-caret-up text-blue-500' : 'fa-caret-down text-gray-400',
                    'cursor-pointer ml-1',
                  ]"
                ></i>
              </div>
              <div class="flex items-center space-x-3">
                <span class="text-orange-500 font-medium text-lg">¥{{ orderVO.order.orderTotal.toFixed(2) }}</span>
                <button 
                  class="bg-orange-500 text-white px-3 py-1 rounded text-sm hover:bg-orange-600 transition-colors"
                  @click="goToPayment(orderVO.order.orderId)"
                >
                  去支付
                </button>
              </div>
            </div>
            <p class="text-sm text-gray-500 mt-2">
              下单时间：{{ formatDate(orderVO.order.orderDate) }} | 订单状态：{{ getOrderStatusText(orderVO.order.orderState) }}
            </p>
          </div>

          <!-- 订单详情隐藏区 -->
          <div class="px-4 pb-4 bg-gray-50 mt-2" v-show="unpaidDetailVisible[index]">
            <div class="border-t border-gray-200 pt-3 text-sm text-gray-600">
              <!-- 订单明细列表（空时提示） -->
              <div class="mb-2">
                <p class="font-medium mb-1">订单明细：</p>
                <div v-if="orderVO.orderDetailList.length === 0" class="ml-2 text-gray-500">
                  暂无订单明细
                </div>
                <div v-else v-for="detail in orderVO.orderDetailList" :key="detail.odId || detail.foodId" class="ml-2 mb-1">
                  {{ detail.foodName || `菜品ID:${detail.foodId}` }} x {{ detail.quantity }} 
                  <span class="text-gray-500">¥{{ detail.foodPrice?.toFixed(2) || 0 }}</span>
                </div>
              </div>
              <p class="text-gray-500">配送地址: {{ orderVO.address || '未设置地址' }}</p>
              <p class="mt-1 text-gray-500">订单编号: {{ orderVO.order.orderId }}</p>
            </div>
          </div>
        </div>
      </section>

      <!-- 已支付/其他状态订单 -->
      <section v-if="paidOrderVOList.length > 0">
        <h2 class="text-gray-500 text-lg font-medium mb-4">其他订单：</h2>
        <div 
          v-for="(orderVO, index) in paidOrderVOList" 
          :key="orderVO.order.orderId" 
          class="mb-4 pb-3 border-b border-gray-100"
        >
          <div class="p-4">
            <div class="flex justify-between items-center">
              <div class="flex items-center">
                <h3 class="font-medium mr-2">{{ orderVO.businessName || '未知商家' }}</h3>
                <i
                  @click="toggleDetail(index, 'paid')"
                  :class="[
                    'fa',
                    paidDetailVisible[index] ? 'fa-caret-up text-blue-500' : 'fa-caret-down text-gray-400',
                    'cursor-pointer ml-1',
                  ]"
                ></i>
              </div>
              <div class="flex items-center space-x-3">
                <span class="text-green-500 font-medium text-lg">¥{{ orderVO.order.orderTotal.toFixed(2) }}</span>
                <span class="text-xs px-2 py-1 rounded bg-green-100 text-green-600">
                  {{ getOrderStatusText(orderVO.order.orderState) }}
                </span>
              </div>
            </div>
            <p class="text-sm text-gray-500 mt-2">
              下单时间：{{ formatDate(orderVO.order.orderDate) }} | 
              <span v-if="orderVO.order.takeTime">接单时间：{{ formatDate(orderVO.order.takeTime) }} |</span>
              <span v-if="orderVO.order.finishTime">完成时间：{{ formatDate(orderVO.order.finishTime) }}</span>
            </p>
          </div>

          <!-- 订单详情隐藏区 -->
          <div class="px-4 pb-4 bg-gray-50 mt-2" v-show="paidDetailVisible[index]">
            <div class="border-t border-gray-200 pt-3 text-sm text-gray-600">
              <!-- 订单明细列表-->
              <div class="mb-2">
                <p class="font-medium mb-1">订单明细：</p>
                <div v-if="orderVO.orderDetailList.length === 0" class="ml-2 text-gray-500">
                  暂无订单明细
                </div>
                <div v-else v-for="detail in orderVO.orderDetailList" :key="detail.odId || detail.foodId" class="ml-2 mb-1">
                  {{ detail.foodName || `菜品ID:${detail.foodId}` }} x {{ detail.quantity }} 
                  <span class="text-gray-500">¥{{ detail.foodPrice?.toFixed(2) || 0 }}</span>
                </div>
              </div>
              <p class="text-gray-500">配送地址: {{ orderVO.address || '未设置地址' }}</p>
              <p class="mt-1 text-gray-500">订单编号: {{ orderVO.order.orderId }}</p>
              <p v-if="orderVO.order.cancelReason" class="mt-1 text-red-500">取消原因: {{ orderVO.order.cancelReason }}</p>
            </div>
          </div>
        </div>
      </section>
    </main>

    <!-- 底部导航栏 -->
    <BottomNavigation/>
  </div>
</template>

<script setup>
import { ref, computed, onMounted } from 'vue';
import { useRouter } from 'vue-router';
import { ElMessage } from 'element-plus';
import TopNavigation from "@/view/association/TopNavigation.vue";
import BottomNavigation from "@/view/association/BottomNavigation.vue";
import { useUserStore } from '@/stores/userStore.js';
import { getOrderListApi } from '@/api/orderApi.js';

// 路由
const router = useRouter();
// 用户状态
const userStore = useUserStore();

// ---------------------- 响应式数据 ----------------------
const isLoading = ref(true);
const orderVOList = ref([]);
const unpaidDetailVisible = ref([]);
const paidDetailVisible = ref([]);

// 筛选未支付订单（仅状态1）
const unpaidOrderVOList = computed(() => {
  return orderVOList.value.filter(vo => vo.order.orderState === 1);
});

// 筛选其他状态订单（仅状态≠1）
const paidOrderVOList = computed(() => {
  return orderVOList.value.filter(vo => vo.order.orderState !== 1);
});

// ---------------------- 方法定义 ----------------------
// 格式化时间
const formatDate = (dateStr) => {
  if (!dateStr) return '';
  return dateStr.replace(/\.\d+/, '').substring(0, 16);
};

// 获取订单状态文本
const getOrderStatusText = (state) => {
  const statusMap = {
    0: '已完成',
    1: '待付款',
    2: '待接单',
    3: '待配送',
    4: '已完成',
    5: '已取消'
  };
  return statusMap[state] || '未知状态';
};

// 切换详情显示
const toggleDetail = (index, type) => {
  if (type === 'unpaid') {
    unpaidDetailVisible.value[index] = !unpaidDetailVisible.value[index];
  } else {
    paidDetailVisible.value[index] = !paidDetailVisible.value[index];
  }
};

// 去支付
const goToPayment = (orderId) => {
  router.push({
    path: '/Payment',
    query: { orderId }
  });
};

// 加载订单列表
const fetchOrderList = async () => {
  if (!userStore.isLogin || !userStore.userInfo.userId) {
    ElMessage.warning('请先登录');
    router.push('/login');
    isLoading.value = false;
    return;
  }

  try {
    isLoading.value = true;
    const res = await getOrderListApi(userStore.userInfo.userId);
    if (res.code === 200) {
      orderVOList.value = res.data || [];
      // 数据加载后重新初始化展开状态
      unpaidDetailVisible.value = unpaidOrderVOList.value.map(() => false);
      paidDetailVisible.value = paidOrderVOList.value.map(() => false);
      console.log('订单数据加载成功：', orderVOList.value); // 调试用
    } else {
      ElMessage.warning(res.msg || '加载订单列表失败');
    }
  } catch (error) {
    console.error('加载订单列表失败：', error);
    ElMessage.error('网络异常，加载订单列表失败');
  } finally {
    isLoading.value = false;
  }
};

// ---------------------- 初始化 ----------------------
onMounted(() => {
  userStore.initUserState();
  // 确保用户状态初始化完成后再加载订单
  setTimeout(() => {
    if (userStore.isLogin) {
      fetchOrderList();
    } else {
      router.push('/login');
    }
  }, 100); // 轻微延迟，避免用户状态未初始化
});
</script>

<style scoped>
/* 响应式适配 */
@media (max-width: 640px) {
  .text-lg {
    font-size: 1rem;
  }

  .space-x-3 {
    gap: 1px;
  }

  .px-3 {
    padding-left: 6px;
    padding-right: 6px;
  }
}

/* 状态标签样式 */
.text-xs {
  font-size: 0.75rem;
}
.px-2 {
  padding-left: 0.5rem;
  padding-right: 0.5rem;
}
.py-1 {
  padding-top: 0.25rem;
  padding-bottom: 0.25rem;
}
.rounded {
  border-radius: 0.25rem;
}
.bg-green-100 {
  background-color: #dcfce7;
}
.text-green-600 {
  color: #16a34a;
}
</style>