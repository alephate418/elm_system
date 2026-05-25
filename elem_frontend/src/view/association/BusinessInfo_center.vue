<template>
  <div class="relative w-94 h-23  mt-2 mx-auto">
    <img :src="imageName" :alt="altText" class="img_1">
    <span class="span_1">{{name1}}</span>
    <span class="span_2">{{name2}}</span>
    <!-- 动态价格 -->
    <span class="span_3">￥{{price}}</span>
    
    <!-- 减号按钮：有数量时显示 -->
    <div v-if="badgeNumber !== undefined && Number(badgeNumber) > 0">
      <i class="fa fa-minus-circle absolute top-7 left-19rem"
         style="color:#989898;font-size: 1.4rem;cursor: pointer;"
         @click="emit('minus', dishId)"></i>
      <span class="absolute top-7 left-21rem text-black text-[0.9rem]">{{badgeNumber}}</span>
    </div>
    
    <!-- 加号按钮 -->
    <i class="fa fa-plus-circle absolute top-7 left-22rem"
       style="color:#0096ed;font-size: 1.4rem;cursor: pointer;"
       @click="emit('add')"></i>
  </div>
</template>

<script setup>
import { defineProps, computed, defineEmits } from 'vue'

// 定义事件
const emit = defineEmits(['add', 'minus'])

const props = defineProps({
  imageName: {
    type: String,
    required: true
  },
  altText: {
    type: String,
    required: true
  },
  name1: {
    type: String,
    required: true
  },
  name2: {
    type: String,
    required: true
  },
  badgeNumber: {
    type: String,
    default: undefined
  },
  // 新增：菜品价格
  price: {
    type: Number,
    required: true
  },
  // 新增：菜品ID
  dishId: {
    type: Number,
    required: true
  }
})

const resolvedImageUrl = computed(() => {
  return new URL(`../img/${props.imageName}`, import.meta.url).href
})

// 暴露添加事件（传递菜品信息）
const handleAdd = () => {
  emit('add')
}
</script>

<style scoped>
.img_1{
  position:absolute;
  top:0; left:0; width:4.5rem; height:4.5rem;
  object-fit:contain;
}
.span_1{
  position:absolute;
  top:0.3rem; left:5rem; color:black;
  font-weight:bold;
  font-size:0.875rem;
}
.span_2{
  position:absolute;
  top:2rem; left:5rem; color:gray;
  font-size:0.7rem;
}
.span_3{
  position:absolute;
  top:3.5rem; left:5rem; color:gray; font-size:0.7rem;
}
/* 鼠标悬浮效果 */
i:hover {
  opacity: 0.8;
}
</style>