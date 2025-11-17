<template>
  <div class="statistics page-container">
    <h2 class="page-title">
      <el-icon class="title-icon"><DataAnalysis /></el-icon>
      库存统计
    </h2>
    <el-card class="table-card">
      <template #header>
        <div class="card-header">
          <span class="card-title">库存明细</span>
        </div>
      </template>
      <el-table 
        :data="inventory" 
        stripe 
        style="width: 100%"
        :default-sort="{ prop: 'currentStock', order: 'descending' }"
        v-loading="loading"
      >
        <el-table-column prop="componentName" label="元器件名称" min-width="150" />
        <el-table-column prop="componentModel" label="型号" min-width="120" />
        <el-table-column prop="totalIn" label="总入库" width="120" align="center">
          <template #default="{ row }">
            <el-tag type="info" size="small">{{ row.totalIn }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="totalOut" label="总取用" width="120" align="center">
          <template #default="{ row }">
            <el-tag type="warning" size="small">{{ row.totalOut }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="currentStock" label="当前库存" width="120" align="center" sortable>
          <template #default="{ row }">
            <el-tag 
              :type="row.currentStock > 10 ? 'success' : row.currentStock > 0 ? 'warning' : 'danger'"
              size="small"
              effect="dark"
            >
              {{ row.currentStock }}
            </el-tag>
          </template>
        </el-table-column>
      </el-table>
    </el-card>
    
    <el-card class="chart-card">
      <template #header>
        <div class="card-header">
          <span class="card-title">库存统计图表</span>
        </div>
      </template>
      <div ref="chartRef" class="chart-container"></div>
    </el-card>
  </div>
</template>

<script setup>
import { ref, onMounted, nextTick } from 'vue'
import { DataAnalysis } from '@element-plus/icons-vue'
import * as echarts from 'echarts'
import api from '../utils/api'

const inventory = ref([])
const chartRef = ref(null)
const loading = ref(false)

onMounted(async () => {
  loading.value = true
  try {
    inventory.value = await api.get('/stock/statistics/inventory')
    await nextTick()
    initChart()
  } catch (error) {
    console.error('加载统计数据失败:', error)
  } finally {
    loading.value = false
  }
})

const initChart = () => {
  if (!chartRef.value) return
  
  const chart = echarts.init(chartRef.value)
  const option = {
    title: {
      text: '库存统计',
      left: 'center',
      textStyle: {
        fontSize: 18,
        fontWeight: 600,
        color: '#303133'
      }
    },
    tooltip: {
      trigger: 'axis',
      axisPointer: {
        type: 'shadow'
      },
      backgroundColor: 'rgba(255, 255, 255, 0.95)',
      borderColor: '#e4e7ed',
      borderWidth: 1,
      textStyle: {
        color: '#303133'
      }
    },
    grid: {
      left: '3%',
      right: '4%',
      bottom: '3%',
      containLabel: true
    },
    xAxis: {
      type: 'category',
      data: inventory.value.map(item => item.componentName),
      axisLabel: {
        rotate: 45,
        interval: 0
      }
    },
    yAxis: {
      type: 'value',
      name: '数量'
    },
    series: [
      {
        name: '当前库存',
        type: 'bar',
        data: inventory.value.map(item => item.currentStock),
        itemStyle: {
          color: new echarts.graphic.LinearGradient(0, 0, 0, 1, [
            { offset: 0, color: '#667eea' },
            { offset: 1, color: '#764ba2' }
          ]),
          borderRadius: [8, 8, 0, 0]
        },
        emphasis: {
          itemStyle: {
            color: new echarts.graphic.LinearGradient(0, 0, 0, 1, [
              { offset: 0, color: '#764ba2' },
              { offset: 1, color: '#667eea' }
            ])
          }
        },
        label: {
          show: true,
          position: 'top',
          color: '#606266'
        }
      }
    ]
  }
  chart.setOption(option)
  
  // 响应式调整
  window.addEventListener('resize', () => {
    chart.resize()
  })
}
</script>

<style scoped>
.statistics {
  animation: fadeIn 0.5s ease-in;
}

.page-title {
  display: flex;
  align-items: center;
  gap: var(--spacing-sm);
}

.title-icon {
  font-size: 24px;
  color: var(--primary-color);
}

.table-card {
  margin-bottom: var(--spacing-lg);
}

.chart-card {
  margin-top: var(--spacing-lg);
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.card-title {
  font-size: 16px;
  font-weight: 600;
  color: var(--text-primary);
}

.chart-container {
  width: 100%;
  height: 450px;
  min-height: 400px;
}

:deep(.el-table) {
  font-size: 14px;
}

:deep(.el-table th) {
  background-color: var(--bg-light) !important;
  font-weight: 600;
}

:deep(.el-table__row:hover > td) {
  background-color: #f0f9ff !important;
}

:deep(.el-tag) {
  font-weight: 500;
  padding: 4px 12px;
}
</style>

