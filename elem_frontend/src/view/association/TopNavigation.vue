<template>
  <div class="p-5 text-center bg-blue h-12 text-white text-[2rem] h-[7%] fixed top-0 left-0 w-full z-10 flex items-center justify-center">
    <span class="text-white text-[1.2rem]">{{ title }}</span>
  </div>
</template>

<script setup >
//组件逻辑
defineProps({
  title:{
    type:String,
    default:'默认'
  }
})
</script>

<style scoped>

</style>