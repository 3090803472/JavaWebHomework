<template>
  <div class="dashboard page-container">
    <h2 class="page-title">欢迎使用电子物料管理系统</h2>
    <el-row :gutter="20" class="stats-row">
      <el-col :xs="24" :sm="12" :md="6" v-for="(stat, index) in stats" :key="index">
        <el-card class="stat-card" shadow="hover">
          <div class="stat-item">
            <div class="stat-icon-wrapper" :style="{ background: stat.color }">
              <el-icon :size="28" class="stat-icon">
                <component :is="stat.icon" />
              </el-icon>
            </div>
            <div class="stat-content">
              <div class="stat-value">{{ stat.value }}</div>
              <div class="stat-label">{{ stat.label }}</div>
            </div>
          </div>
        </el-card>
      </el-col>
    </el-row>
  </div>
</template>

<script setup>
import { ref, computed, onMounted } from 'vue'
import { Box, Shop, TrendCharts, User } from '@element-plus/icons-vue'
import api from '../utils/api'

const componentTypesCount = ref(0)
const suppliersCount = ref(0)
const totalStock = ref(0)
const usersCount = ref(0)

const stats = computed(() => [
  {
    label: '元器件类型',
    value: componentTypesCount.value,
    icon: Box,
    color: 'linear-gradient(135deg, #667eea 0%, #764ba2 100%)'
  },
  {
    label: '供应商',
    value: suppliersCount.value,
    icon: Shop,
    color: 'linear-gradient(135deg, #f093fb 0%, #f5576c 100%)'
  },
  {
    label: '总库存量',
    value: totalStock.value,
    icon: TrendCharts,
    color: 'linear-gradient(135deg, #4facfe 0%, #00f2fe 100%)'
  },
  {
    label: '用户数',
    value: usersCount.value,
    icon: User,
    color: 'linear-gradient(135deg, #43e97b 0%, #38f9d7 100%)'
  }
])

onMounted(async () => {
  try {
    const [types, suppliers, inventory, users] = await Promise.all([
      api.get('/component-types'),
      api.get('/suppliers'),
      api.get('/stock/statistics/inventory'),
      api.get('/users')
    ])
    
    componentTypesCount.value = types?.length || 0
    suppliersCount.value = suppliers?.length || 0
    totalStock.value = inventory?.reduce((sum, item) => sum + (item.currentStock || 0), 0) || 0
    usersCount.value = users?.length || 0
  } catch (error) {
    console.error('加载数据失败:', error)
  }
})
</script>

<style scoped>
.dashboard {
  animation: fadeIn 0.5s ease-in;
}

@keyframes fadeIn {
  from {
    opacity: 0;
    transform: translateY(10px);
  }
  to {
    opacity: 1;
    transform: translateY(0);
  }
}

.stats-row {
  margin-top: var(--spacing-lg);
}

.stat-card {
  transition: all 0.3s ease;
  cursor: pointer;
  height: 100%;
}

.stat-card:hover {
  transform: translateY(-4px);
}

.stat-item {
  display: flex;
  align-items: center;
  gap: var(--spacing-md);
  padding: var(--spacing-sm) 0;
}

.stat-icon-wrapper {
  width: 64px;
  height: 64px;
  border-radius: var(--radius-lg);
  display: flex;
  align-items: center;
  justify-content: center;
  flex-shrink: 0;
  box-shadow: var(--shadow-md);
}

.stat-icon {
  color: white;
}

.stat-content {
  flex: 1;
  display: flex;
  flex-direction: column;
  gap: var(--spacing-xs);
}

.stat-value {
  font-size: 32px;
  font-weight: 700;
  color: var(--text-primary);
  line-height: 1.2;
}

.stat-label {
  font-size: 14px;
  color: var(--text-secondary);
  font-weight: 500;
}

@media (max-width: 768px) {
  .stat-item {
    flex-direction: column;
    text-align: center;
  }
  
  .stat-value {
    font-size: 28px;
  }
}
</style>

