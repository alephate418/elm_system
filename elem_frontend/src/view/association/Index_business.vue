<template>
  <div class="relative w-94 h-35 mx-auto mt-2 ">
    <img :src="resolvedImageUrl" :alt="altText"
         class="absolute top-0 left-0 w-[4rem] h-[4rem] object-contain">
    <span class="absolute top-0 left-4.5rem text-black font-bold text-sm">{{name}}</span>
    <span class="absolute top-1 left-18rem bg-blue-4 text-white text-[0.5rem] px-2 py-0.1 rounded-10% font-medium">
      蜂鸟准时达</span>
    <span class="absolute top-0 left-21.7rem text-gray font-bold text-sm">:</span>
    <span class="absolute top-6 left-4.5rem text-gray-5 text-[0.7rem]">
        <i class="fa fa-star mr-1" style="color:#fcc60e"></i>
        <i class="fa fa-star mr-1" style="color:#fcc60e"></i>
        <i class="fa fa-star mr-1" style="color:#fcc60e"></i>
        <i class="fa fa-star mr-1" style="color:#fcc60e"></i>
        <i class="fa fa-star mr-1" style="color:#fcc60e"></i>
        4.9 月售345单</span>
    <span class="absolute top-11 left-4.5rem text-gray-5 text-[0.7rem]">￥15起送 | ￥3配送</span>
    <span class="absolute top-11 left-16.6rem text-gray-5 text-[0.7rem]">3.22km | 30分钟</span>
    <span class="absolute top-16.5 left-4.5rem text-gray-500 text-[0.5rem] border border-gray-3 rounded px-0.5 py--1">{{feature}}</span>
    <span class="absolute top-21 left-4.5rem bg-[#6fbb45ff]  text-white text-[0.6rem] px-0.5 py--1 rounded-10% font-medium">新</span>
    <span class="absolute top-27 left-4.5rem bg-[#ef874eff]  text-white text-[0.6rem] px-0.5 py--1 rounded-10% font-medium">特</span>
    <span class="absolute top-21 left-6rem text-gray-5 text-[0.7rem]">饿了么新用户首单立减9元</span>
    <span class="absolute top-27 left-6rem text-gray-5 text-[0.7rem]">特价商品5元起</span>
    <span class="absolute top-21 left-19.3rem text-gray-4 text-[0.5rem]">两个活动
        <i class="fa fa-caret-down"></i>
      </span>
  </div>
</template>

<script setup>
import { defineProps,computed }from 'vue'
const props = defineProps({
  imageName: {
    type: String,
    required: true
  },
  altText: {
    type: String,
    required: true
  },
  name: {
    type: String,
    required: true
  },
  feature: {
    type: String,
    required: true
  }
})

const resolvedImageUrl = computed(() => {
  return new URL(`../img/${props.imageName}`, import.meta.url).href
})
</script>

<style scoped>

</style>