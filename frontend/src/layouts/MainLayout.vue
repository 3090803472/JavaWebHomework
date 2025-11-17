<template>
  <el-container class="layout-container">
    <el-header class="layout-header">
      <div class="header-content">
        <div class="header-left">
          <h2 class="header-title">
            <el-icon class="title-icon"><Box /></el-icon>
            电子物料管理系统
          </h2>
        </div>
        <div class="user-info">
          <el-avatar :size="36" class="user-avatar">
            {{ authStore.user?.username?.charAt(0).toUpperCase() }}
          </el-avatar>
          <div class="user-details">
            <span class="username">{{ authStore.user?.username }}</span>
            <span class="user-role">{{ authStore.user?.role === 'ADMIN' ? '管理员' : '普通用户' }}</span>
          </div>
          <el-button type="text" class="logout-btn" @click="handleLogout">
            <el-icon><SwitchButton /></el-icon>
            退出
          </el-button>
        </div>
      </div>
    </el-header>
    <el-container>
      <el-aside width="220px" class="layout-aside">
        <el-menu
          :default-active="activeMenu"
          router
          class="sidebar-menu"
          :collapse="false"
        >
          <el-menu-item index="/dashboard">
            <el-icon><House /></el-icon>
            <template #title>首页</template>
          </el-menu-item>
          <el-menu-item index="/stock-in">
            <el-icon><Plus /></el-icon>
            <template #title>入库操作</template>
          </el-menu-item>
          <el-menu-item index="/stock-out">
            <el-icon><Minus /></el-icon>
            <template #title>取用操作</template>
          </el-menu-item>
          <el-menu-item index="/statistics">
            <el-icon><DataAnalysis /></el-icon>
            <template #title>库存统计</template>
          </el-menu-item>
          <el-divider v-if="authStore.user?.role === 'ADMIN'" />
          <el-menu-item v-if="authStore.user?.role === 'ADMIN'" index="/admin/users">
            <el-icon><User /></el-icon>
            <template #title>用户管理</template>
          </el-menu-item>
          <el-menu-item v-if="authStore.user?.role === 'ADMIN'" index="/admin/suppliers">
            <el-icon><Shop /></el-icon>
            <template #title>供应商管理</template>
          </el-menu-item>
          <el-menu-item v-if="authStore.user?.role === 'ADMIN'" index="/admin/component-types">
            <el-icon><Box /></el-icon>
            <template #title>元器件类型管理</template>
          </el-menu-item>
        </el-menu>
      </el-aside>
      <el-main class="layout-main">
        <div class="main-content">
          <router-view />
        </div>
      </el-main>
    </el-container>
  </el-container>
</template>

<script setup>
import { computed } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { useAuthStore } from '../stores/auth'
import { House, Plus, Minus, DataAnalysis, User, Shop, Box, SwitchButton } from '@element-plus/icons-vue'

const route = useRoute()
const router = useRouter()
const authStore = useAuthStore()

const activeMenu = computed(() => route.path)

const handleLogout = () => {
  authStore.clearAuth()
  router.push('/login')
}
</script>

<style scoped>
.layout-container {
  height: 100vh;
  background-color: var(--bg-color);
}

.layout-header {
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  box-shadow: var(--shadow-md);
  padding: 0;
  height: 64px !important;
  border-bottom: none;
}

.header-content {
  display: flex;
  justify-content: space-between;
  align-items: center;
  height: 100%;
  padding: 0 var(--spacing-lg);
  color: white;
}

.header-left {
  display: flex;
  align-items: center;
}

.header-title {
  display: flex;
  align-items: center;
  gap: var(--spacing-sm);
  color: white;
  margin: 0;
  font-size: 20px;
  font-weight: 600;
  letter-spacing: 1px;
}

.title-icon {
  font-size: 24px;
}

.user-info {
  display: flex;
  align-items: center;
  gap: var(--spacing-md);
  background: rgba(255, 255, 255, 0.15);
  padding: var(--spacing-sm) var(--spacing-md);
  border-radius: var(--radius-lg);
  backdrop-filter: blur(10px);
}

.user-avatar {
  background: linear-gradient(135deg, rgba(255, 255, 255, 0.3) 0%, rgba(255, 255, 255, 0.1) 100%);
  color: white;
  font-weight: 600;
}

.user-details {
  display: flex;
  flex-direction: column;
  gap: 2px;
}

.username {
  font-weight: 600;
  font-size: 14px;
  color: white;
}

.user-role {
  font-size: 12px;
  color: rgba(255, 255, 255, 0.8);
}

.logout-btn {
  color: white !important;
  padding: var(--spacing-xs) var(--spacing-sm) !important;
  border-radius: var(--radius-md);
  transition: all 0.3s ease;
  display: flex;
  align-items: center;
  gap: var(--spacing-xs);
}

.logout-btn:hover {
  background: rgba(255, 255, 255, 0.2) !important;
}

.layout-aside {
  background-color: var(--bg-white);
  box-shadow: var(--shadow-sm);
  border-right: 1px solid var(--border-lighter);
}

.sidebar-menu {
  height: 100%;
  border-right: none;
  padding: var(--spacing-md) 0;
}

.layout-main {
  padding: var(--spacing-lg);
  background-color: var(--bg-color);
  overflow-y: auto;
}

.main-content {
  max-width: 1400px;
  margin: 0 auto;
}

:deep(.el-menu-item) {
  height: 48px;
  line-height: 48px;
  margin: var(--spacing-xs) var(--spacing-sm);
  border-radius: var(--radius-md);
}

:deep(.el-menu-item.is-active) {
  background: linear-gradient(90deg, rgba(102, 126, 234, 0.15) 0%, rgba(118, 75, 162, 0.1) 100%) !important;
  color: #667eea !important;
}

:deep(.el-divider) {
  margin: var(--spacing-md) var(--spacing-sm) !important;
  border-color: var(--border-lighter);
}
</style>

