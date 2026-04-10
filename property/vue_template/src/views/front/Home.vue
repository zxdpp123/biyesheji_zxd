<template>
  <div class="home-container">
    <!-- 顶部导航栏 -->
    <nav-header></nav-header>
    
    <!-- 主要内容区 -->
    <div class="main-content">
      <!-- 轮播图组件 -->
      <carousel-section style="background-color: #f5f7fa;"></carousel-section>

      <!-- 滚动公告 -->
      <scroll-notice></scroll-notice>

      <!-- 新闻资讯区域 -->
      <div class="news-section">
        <h2 class="section-title">新闻资讯</h2>
        <news-cards></news-cards>
      </div>

      <!-- 快捷入口区域 -->
      <div class="quick-entry">
        <h2 class="section-title">快捷入口</h2>
        <quick-entry-buttons></quick-entry-buttons>
      </div>
    </div>

    <!-- 页脚 -->
    <page-footer></page-footer>
  </div>
</template>

<script>
import NavHeader from '@/components/front/NavHeader.vue'
import CarouselSection from '@/components/front/CarouselSection.vue'
import ScrollNotice from '@/components/front/ScrollNotice.vue'
import NewsCards from '@/components/front/NewsCards.vue'
import QuickEntryButtons from '@/components/front/QuickEntryButtons.vue'
import PageFooter from '@/components/front/PageFooter.vue'

export default {
  name: 'Home',
  components: {
    NavHeader,
    CarouselSection,
    ScrollNotice,
    NewsCards,
    QuickEntryButtons,
    PageFooter
  }
}
</script>

<style scoped>
.home-container {
  min-height: 100vh;
  width: 100vw;
  text-align: center;
  background-color: #f5f7fa;
}

.main-content {
  flex: 1;
  padding: 20px 0;
  max-width: 1160px;
  margin: 0 auto;
  text-align: center;
}

.section-title {
  font-size: 24px;
  color: #333;
  margin: 30px 0 20px;
  padding-left: 10px;
  border-left: 4px solid #409EFF;
}

/* 所有主要内容区域的通用样式 */
.news-section, 
.quick-entry, 
.scroll-notice {
  width: 100%;
  margin-left: auto;
  margin-right: auto;
  padding-left: 20px;
  padding-right: 20px;
  box-sizing: border-box;
}

.news-section {
  margin: 30px 0;
  padding: 20px;
  text-align: center;
  border-radius: 8px;
  background-color: #ffffff;
}

.quick-entry {
  margin: 30px 0;
  padding: 20px;
  border-radius: 8px;
  background-color: #ffffff;
}
</style> 