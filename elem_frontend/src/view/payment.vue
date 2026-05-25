<template>
  <div class="flex flex-col h-full max-w-[1700px] mx-auto">
    <!-- 蓝色顶部导航 -->
    <TopNavigation title="在线支付"/>
    <!-- 中间支付内容区 -->
    <main class="flex-grow pt-16 pb-20 container mx-auto px-4">
      <div class="relative w-full max-w-md mx-auto mt-1">
        <!-- 订单信息标题 -->
        <div class="flex items-center mb-4">
          <span class="text-gray-400 text-lg">订单信息：</span>
        </div>

        <!-- 订单详情行（-->
        <div class="flex justify-between items-center p-3 bg-white rounded-lg shadow-sm mb-6 cursor-pointer" @click="toggleDetail">
          <div class="flex items-center">
            <span class="text-gray-700 text-lg">万家饺子（软件园E18店）</span>
            <i class="fa fa-caret-down text-gray-400 ml-2" :class="{'transform rotate-180': isDetailVisible}"></i>
          </div>
          <span class="text-red-500 text-lg font-bold">￥49</span>
        </div>

        <!-- 订单详情隐藏内容 -->
        <div class="bg-white rounded-lg shadow-sm p-3 mb-6" v-show="isDetailVisible">
          <p class="text-gray-600 text-sm">订单详情：</p>
          <p class="text-gray-600 text-sm">纯肉鲜肉（水饺） x2，玉米鲜肉（水饺） x1</p>
          <p class="text-gray-600 text-sm">打包费 ¥2.00</p>
          <p class="text-gray-600 text-sm">配送费 ￥3.00</p>
        </div>

        <!-- 支付方式 -->
        <div class=" relative w-90 h-45">
          <span class="block text-gray-500 text-lg mb-3">选择支付方式</span>
            <img src="@/view/img/alipay.png" class="absolute top-2rem  w-35 h-10 ">
            <img src="@/view/img/wechat.png" class="absolute top-6rem w-35 h-10 ">
          <i class="fa fa-check-circle absolute top-2.5rem left-21rem w-35 h-10 text-[#22c35dff] "></i>
        </div>

        <!-- 确认支付按钮 -->
        <div class="flex justify-center mt-6">
          <button class="w-16rem  mx-auto bg-green-500 text-white text-lg py-2 rounded-lg font-medium hover:bg-green-600 transition-colors" :disabled="!paymentMethod">
            确认支付
          </button>
        </div>
      </div>
    </main>
    <!--底部-->
    <BottomNavigation/>
  </div>
</template>

<script setup>
import { ref } from 'vue';

// 控制订单详情显示状态
const isDetailVisible = ref(false);

// 控制支付方式选择
const paymentMethod = ref(null);

// 切换订单详情显示/隐藏
const toggleDetail = () => {
  isDetailVisible.value = !isDetailVisible.value;
};

// 选择支付方式
const selectPayment = (method) => {
  paymentMethod.value = method;
};

import TopNavigation from "@/view/association/TopNavigation.vue";
import BottomNavigation from "@/view/association/BottomNavigation.vue";
</script>

<style scoped>
/* 图标旋转动画 */
.transform {
  transition: transform 0.3s ease;
}

/* 响应式适配 */
@media (max-width: 640px) {
  .text-lg {
    font-size: 1rem;
  }

  .px-9rem {
    padding-left: 2rem;
    padding-right: 2rem;
  }
}
</style>