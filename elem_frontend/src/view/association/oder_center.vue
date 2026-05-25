<template>
  <div class="relative w-100 h-14 mt-1">
    <img :src=" imageName" :alt="altText" class="img_1">
    <span class="span_1 top-1rem left-4.6rem">{{name}}</span>
    <span class="span_1 top-1rem left-22rem">￥{{price}}</span>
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
  price: {
    type: Number,
    required: true
  }
})
const resolvedImageUrl = computed(() => {
  return new URL(`../img/${props.imageName}`, import.meta.url).href
})
</script>

<style scoped>
.img_1 {
  position:absolute;
  height: 3rem;
  width: 3rem;
  top:0;
  left:0.7rem;
}
.span_1 {
  position:absolute;
  color:#656565ff; font-size:1rem;
}
</style>