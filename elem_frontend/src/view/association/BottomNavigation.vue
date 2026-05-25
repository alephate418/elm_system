<script setup>

</script>

<template>
  <div class="fixed bottom-0 left-0 right-0 bg-white border-t border-gray-200 z-50">
    <div class="flex justify-around py-2">
      <div class="flex flex-col items-center">
        <router-link to="/index" class="flex flex-col items-center text-gray-500 hover:text-blue-500 transition-colors">
          <i class="fa fa-home text-lg"></i>
          <span class="text-xs mt-1">首页</span>
        </router-link>
      </div>
      <div class="flex flex-col items-center text-gray-500">

        <i class="fa fa-compass text-lg"></i>
        <span class="text-xs mt-1 ">发现</span>
      </div>
      <div class="flex flex-col items-center">
        <router-link to="/OrderList" class="flex flex-col items-center text-gray-500 hover:text-blue-500 transition-colors">
          <i class="fa fa-file-text-o text-lg"></i>
          <span class="text-xs mt-1">订单</span>
        </router-link>
      </div>
      <div class="flex flex-col items-center text-gray-500">
        <i class="fa fa-user-o text-lg"></i>
        <span class="text-xs mt-1 ">我的</span>
      </div>
    </div>
  </div>
</template>

<style scoped>

</style>