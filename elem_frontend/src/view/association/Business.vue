<template>
  <!-- 外层容器：统一间距+约束宽度 -->
  <div class="business-card">
    <!-- 商家项容器：Flex布局分离图片和文字 -->
    <div class="business-item">
      <!-- 动态跳转：拼接商家ID参数 -->
      <router-link
          :to="`/business/detail/${businessId}`"
          class="business-link"
      >

        <div class="img-wrapper">
          <img :src="imageName" :alt="altText" class="business-img" />

          <div v-if="badgeNumber || badgeNumber === 0" class="badge">
            <i class="fa fa-circle badge-icon"></i>
            <span class="badge-num">{{ badgeNumber }}</span>
          </div>
        </div>

        <div class="text-area">
          <span class="name">{{ name }}</span>
          <span class="delivery">{{ delivery }}</span>
          <span class="category">{{ category }}</span>
        </div>
      </router-link>
    </div>
  </div>
</template>

<script setup>
import { defineProps } from 'vue'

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
  delivery: {
    type: String,
    required: true
  },
  category: {
    type: String,
    required: true
  },
  badgeNumber: {
    type: [String, Number],
    default: undefined
  },
  businessId: {
    type: Number,
    required: true
  }
})
</script>

<style scoped>
/* 外层容器：统一间距+最大宽度 */
.business-card {
  width: 100%;
  box-sizing: border-box;
  padding: 14px 14px;
}
.business-item {
  width: 100%;
}

/* 跳转链接：Flex布局，占满容器，去除默认样式 */
.business-link {
  display: flex;
  align-items: flex-start;
  gap: 12px; /* 图片和文字的间距 */
  text-decoration: none;
  color: #333;
  width: 100%;
}


.img-wrapper {
  position: relative;
  width: 80px;
  height: 80px;
  flex-shrink: 0;
  border-radius: 6px;
  overflow: hidden;
}

/* 商家图片：约束尺寸+保持比例 */
.business-img {
  width: 100%;
  height: 100%;
  object-fit: cover;
}

/* 数字徽章：定位在图片右上角 */
.badge {
  position: absolute;
  top: 2px;
  right: 2px;
  display: flex;
  align-items: center;
  justify-content: center;
}
.badge-icon {
  font-size: 18px;
  color: red;
  position: relative;
  z-index: 1;
}

/* 徽章数字：居中在圆形上 */
.badge-num {
  position: absolute;
  font-size: 10px;
  color: white;
  z-index: 2;
  width: 100%;
  text-align: center;
  line-height: 1;
}

/* 文字区域：垂直排版，占满剩余宽度 */
.text-area {
  flex: 1; /* 占满图片外的剩余宽度 */
  display: flex;
  flex-direction: column;
  gap: 4px; /* 文字行间距 */
  padding: 4px 0;
}

/* 商家名称：加粗+字号 */
.name {
  font-size: 16px;
  font-weight: bold;
  color: #333;
  line-height: 1.2;
}

/* 配送/分类信息：小号灰色字 */
.delivery, .category {
  font-size: 12px;
  color: #999;
  line-height: 1.2;
}

/* 响应式适配：小屏幕缩小图片 */
@media (max-width: 768px) {
  .img-wrapper {
    width: 60px;
    height: 60px;
  }

  .name {
    font-size: 14px;
  }

  .delivery, .category {
    font-size: 11px;
  }
}
</style>