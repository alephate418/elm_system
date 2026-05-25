<template>
  <div class="relative w-94 h-52  mx-auto   mt-0.2rem ">
    <img :src="imageName"  :alt="altText"
         class="absolute top-0 left-7rem w-[9rem] h-[8rem] object-contain">
    <span class="absolute top-35 left-6.5rem text-black font-bold text-sm">{{name}} </span>
    <span class="absolute top-42 left-8.5rem text-gray-5 text-[0.7rem]">￥15起送 | ￥3配送</span>
    <span class="absolute top-47 left-9.5rem text-gray-5 text-[0.7rem]">{{ feature }}</span>
  </div>
</template>

<script setup>
import {defineProps,computed} from 'vue'
const props = defineProps({
  imageName: {
    type: String,
    required: true
  },
  altText:{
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