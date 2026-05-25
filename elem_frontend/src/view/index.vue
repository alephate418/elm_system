<template>
  <div class="flex flex-col h-full max-w-[1700px] mx-auto">
    <div class="p-6 bg-blue text-white text-[0.5rem] h-[10%] relative flex items-center justify-center" style="position: fixed; top: 0; left: 0; right: 0; z-index: 10;">
      <i class="fa fa-map-marker mr-8 absolute left-0.8rem top-0.6rem transform -translate-y-1/2" style="color: white; font-size: 1rem"></i>
      <span class="absolute top--0.5rem left-2 transform translate-y-1/4 text-[1rem] ml-4" style="color: white;">云南大学呈贡校区力行楼 <i class="fa fa-caret-down"></i></span>
      <div class="w-3/4 mt-4 flex justify-center">
        <div class="relative w-full max-w-md">
          <i class="fa fa-search absolute text-gray" style="left: 1rem; top: 50%; transform: translateY(-50%); font-size: 0.5rem;"></i>
          <input type="text" class="text-center p-1 w-full h-5 pl-8" style="font-size: 0.5rem;" placeholder="搜索饿了么商家、商品名称">
        </div>
      </div>
    </div>
    <div class="mt-[18%]">
      <ul class="flex items-center flex-wrap justify-center">
        <Index_icon name="美食" altText="dcfl01" imageName="dcfl01.png" :categoryId="1"/>
        <Index_icon name="早餐" altText="dcfl02" imageName="dcfl02.png" :categoryId="2"/>
        <Index_icon name="跑腿代购" altText="dcfl03" imageName="dcfl03.png" :categoryId="3"/>
        <Index_icon name="汉堡披萨" altText="dcfl04" imageName="dcfl04.png" :categoryId="4"/>
        <Index_icon name="甜品饮品" altText="dcfl05" imageName="dcfl05.png" :categoryId="5"/>
        <Index_icon name="速食简餐" altText="dcfl06" imageName="dcfl06.png" :categoryId="6"/>
        <Index_icon name="地方小吃" altText="dcfl07" imageName="dcfl07.png" :categoryId="7"/>
        <Index_icon name="米粉面馆" altText="dcfl08" imageName="dcfl08.png" :categoryId="8"/>
        <Index_icon name="包子粥铺" altText="dcfl09" imageName="dcfl09.png" :categoryId="9"/>
        <Index_icon name="炸鸡炸串" altText="dcfl10" imageName="dcfl10.png" :categoryId="10"/>
      </ul>
    </div>
    <div class="relative w-94 h-26 mx-auto mt-4">
      <img src="@/view/img/index_banner.png" alt="banner" class="w-full h-full object-cover">
      <span class="absolute top-[0.5em] left-5 text-black font-bold text-lg">品质套餐</span>
      <span class="absolute top-[2.8em] left-5 text-gray-5 text-sm">搭配齐全吃得好</span>
      <span class="absolute top-[5.5em] left-5 text-[#C79060] font-bold text-xs">立即抢购 ></span>
    </div>
    <div class="relative w-94 h-9 mx-auto mt-2 bg-[#FEEDC1] flex items-center px-4">
      <img src="@/view/img/super_member.png" alt="super_member" class="h-5 mr-2">
      <span class="text-[#644F1B] text-sm font-bold">超级会员 · </span>
      <span class="text-[#644F1B] text-xs ml-2">每月享超值权益</span>
      <span class="text-[#644F1B] text-0.8rem ml-22">立即开通 ></span>
    </div>
    <div class="flex items-center justify-center my-8">
      <div class="w-[15vw] h-0.2 bg-gray-300"></div>
      <span class="mx-4 text-black">推荐商家</span>
      <div class="w-[15vw] h-0.2 bg-gray-300"></div>
    </div>
    <div class="relative w-full max-w-2xl mx-auto mt--7 flex justify-between items-center px-4"> <!-- 优化布局为flex -->
      <div class="flex items-center space-x-4">
        <span class="text-gray-5 flex items-center">
          综合排序<i class="fa fa-caret-down ml-1"></i>
        </span>
        <span class="text-gray-5">距离最近</span>
        <span class="text-gray-5">销量最高</span>
      </div>
      <span class="text-gray-5 flex items-center">
        筛选<i class="fa fa-filter ml-1"></i>
      </span>
    </div>
    <!-- 中间部分 -->
    <Index_business feature="各种饺子" name="万家饺子 （软件园E18店）" alt-text="sj01" image-name="sj01.png"/>
    <div class=" h-0.1 bg-gray-300"></div>
    <Index_business feature="各种豆腐" name="小锅饭豆腐馆 （全运店）" alt-text="sj02" image-name="sj02.png"/>
    <div class=" h-0.1 bg-gray-300"></div>
    <Index_business feature="炸鸡汉堡" name="麦当劳麦乐送 （全运路店）" alt-text="sj03" image-name="sj03.png"/>
    <div class=" h-0.1 bg-gray-300"></div>
    <Index_business feature="各种拌饭" name="米村拌饭 （浑南店）" alt-text="sj04" image-name="sj04.png"/>
    <div class=" h-0.1 bg-gray-300"></div>
    <Index_business feature="各种炸串" name="申记串道 （中海康城店）" alt-text="sj05" image-name="sj05.png"/>
    <div class=" h-0.1 bg-gray-300"></div>

    <!--底部导航栏-->
    <BottomNavigation/>
  </div>
</template>

<script setup>
import 'font-awesome/css/font-awesome.min.css';
import BottomNavigation from "@/view/association/BottomNavigation.vue";
import Index_icon from "@/view/association/index_icon.vue";
import Index_business from "@/view/association/Index_business.vue";
</script>
