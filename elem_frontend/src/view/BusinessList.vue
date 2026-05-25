<template>
  <div class="flex flex-col h-full max-w-[1700px] mx-auto">
    <!-- 顶部导航：显示当前分类名称 -->
    <TopNavigation :title="currentCategoryName || '商家列表'"/>
    
    <!--中间部分-->
    <div class="mt-[13%] flex-1">
      <!-- 加载中 -->
      <div v-if="isLoading" class="flex justify-center items-center py-10">
        <span class="text-lg text-gray-500">加载中...</span>
      </div>

      <!-- 空数据提示 -->
      <div v-else-if="businessList.length === 0" class="flex justify-center items-center py-10">
        <span class="text-lg text-gray-500">暂无{{ currentCategoryName || '该分类' }}的商家数据</span>
      </div>

      <!-- 商家列表 -->
      <div v-else>
        <div 
          v-for="(item, index) in businessList" 
          :key="item.businessId" 
          class="border-b border-gray-300 last:border-0"
        >
          <Business
            :category="item.businessExplain || '暂无分类'"
            :delivery="`￥${item.starPrice || 0}起送 | ￥${item.deliveryPrice || 0}配送`"
            :name="item.businessName"
            :alt-text="`sj${item.businessId}`"
            :imageName="`${item.businessImg || 'default'}`" 
            :badgeNumber="item.orderNum || ''"
            :businessId="item.businessId"
          />
        </div>
      </div>
    </div>

    <!--底部导航栏-->
    <BottomNavigation/>
  </div>
</template>

<script setup>
import { ref, onMounted, watch } from 'vue'
import { useRouter, useRoute } from 'vue-router'
import { ElMessage } from 'element-plus'
import TopNavigation from "@/view/association/TopNavigation.vue";
import Business from './association/Business.vue'
import BottomNavigation from "@/view/association/BottomNavigation.vue";
import { getBusinessListApi } from '@/api/businessApi.js'

// 路由相关
const router = useRouter()
const route = useRoute()

// 响应式数据
const isLoading = ref(true)
const businessList = ref([])
// 当前分类信息
const currentCategoryId = ref()
const currentCategoryName = ref('')

// 获取商家列表（支持分类筛选）
const fetchBusinessList = async (categoryId) => {
  try {
    isLoading.value = true
    const res = await getBusinessListApi(categoryId)
    
    if (res.code === 200) {
      businessList.value = res.data || []
    } else {
      ElMessage.warning(res.msg || '获取商家列表失败')
      businessList.value = []
    }
  } catch (error) {
    console.error('获取商家列表出错：', error)
    ElMessage.error('网络异常，获取商家列表失败')
    businessList.value = []
  } finally {
    isLoading.value = false
  }
}

// 初始化：获取路由参数并加载数据
const initData = () => {
  // 从路由参数中获取分类ID和名称
  const categoryId = route.query.categoryId
  const categoryName = route.query.categoryName
  
  if (categoryId) {
    currentCategoryId.value = Number(categoryId)
    currentCategoryName.value = categoryName || ''
    // 加载对应分类的商家
    fetchBusinessList(Number(categoryId))
  } else {
    // 无分类参数：加载全部商家
    currentCategoryId.value = undefined
    currentCategoryName.value = ''
    fetchBusinessList()
  }
}

// 监听路由参数变化（支持页面内切换分类）
watch(
  () => route.query,
  () => {
    initData()
  },
  { immediate: true } // 立即执行
)

// 页面挂载时初始化
onMounted(() => {
  initData()
})
</script>

<style scoped>
.border-b {
  border-bottom-width: 0.1rem;
}
.last\:border-0:last-child {
  border-bottom-width: 0;
}
</style>