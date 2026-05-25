<template>
  <li class="flex flex-col items-center w-1/5 text-center my-2">
    <router-link :to="{ 
      path: '/BusinessList', 
      query: { categoryId: props.categoryId, categoryName: props.name } 
    }" >
      <img :src="resolvedImageUrl" :alt="altText" class="w-12 h-12">
      <span class="racking-wide text-sm text-gray-5" >{{name}}</span>
    </router-link>
  </li>
</template>

<script setup>
import { defineProps, computed } from 'vue'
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
  categoryId: {
    type: Number,
    required: true
  }
})

const resolvedImageUrl = computed(() => {
  return new URL(`../img/${props.imageName}`, import.meta.url).href
})
</script>

<style scoped>

</style>