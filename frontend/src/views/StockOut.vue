<template>
  <div class="stock-out page-container">
    <h2 class="page-title">
      <el-icon class="title-icon"><Minus /></el-icon>
      取用操作
    </h2>
    <el-card class="form-card">
      <el-form :model="form" :rules="rules" ref="formRef" label-width="120px" class="stock-form">
        <el-form-item label="元器件类型" prop="componentTypeId">
          <el-select 
            v-model="form.componentTypeId" 
            placeholder="请选择元器件类型" 
            size="large"
            style="width: 100%"
            clearable
          >
            <el-option
              v-for="type in componentTypes"
              :key="type.id"
              :label="`${type.name} (${type.model}) - 库存: ${getStock(type.id)}`"
              :value="type.id"
            >
              <span>{{ type.name }} ({{ type.model }})</span>
              <el-tag 
                :type="getStock(type.id) > 0 ? 'success' : 'danger'" 
                size="small" 
                style="margin-left: 8px"
              >
                库存: {{ getStock(type.id) }}
              </el-tag>
            </el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="数量" prop="quantity">
          <el-input-number 
            v-model="form.quantity" 
            :min="1" 
            size="large"
            style="width: 100%" 
            controls-position="right"
          />
        </el-form-item>
        <el-form-item label="取用日期" prop="takeDate">
          <el-date-picker
            v-model="form.takeDate"
            type="date"
            placeholder="选择日期"
            size="large"
            style="width: 100%"
            format="YYYY-MM-DD"
            value-format="YYYY-MM-DD"
          />
        </el-form-item>
        <el-form-item label="取用人" prop="taker">
          <el-input 
            v-model="form.taker" 
            placeholder="请输入取用人姓名"
            size="large"
            clearable
          />
        </el-form-item>
        <el-form-item>
          <el-button 
            type="primary" 
            @click="handleSubmit" 
            :loading="loading"
            size="large"
            class="submit-btn"
          >
            <el-icon v-if="!loading"><Check /></el-icon>
            {{ loading ? '提交中...' : '提交' }}
          </el-button>
          <el-button 
            @click="handleReset"
            size="large"
            class="reset-btn"
          >
            <el-icon><RefreshLeft /></el-icon>
            重置
          </el-button>
        </el-form-item>
      </el-form>
    </el-card>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { ElMessage } from 'element-plus'
import { Minus, Check, RefreshLeft } from '@element-plus/icons-vue'
import api from '../utils/api'
import { useAuthStore } from '../stores/auth'

const authStore = useAuthStore()
const formRef = ref(null)
const loading = ref(false)
const componentTypes = ref([])
const inventory = ref([])

const form = reactive({
  componentTypeId: null,
  quantity: 1,
  takeDate: new Date().toISOString().split('T')[0],
  taker: authStore.user?.username || ''
})

const rules = {
  componentTypeId: [{ required: true, message: '请选择元器件类型', trigger: 'change' }],
  quantity: [{ required: true, message: '请输入数量', trigger: 'blur' }],
  takeDate: [{ required: true, message: '请选择取用日期', trigger: 'change' }],
  taker: [{ required: true, message: '请输入取用人', trigger: 'blur' }]
}

onMounted(async () => {
  try {
    const [types, inv] = await Promise.all([
      api.get('/component-types'),
      api.get('/stock/statistics/inventory')
    ])
    componentTypes.value = types
    inventory.value = inv
  } catch (error) {
    ElMessage.error('加载数据失败')
  }
})

const getStock = (id) => {
  const item = inventory.value.find(i => i.componentTypeId === id)
  return item ? item.currentStock : 0
}

const handleSubmit = async () => {
  if (!formRef.value) return
  
  await formRef.value.validate(async (valid) => {
    if (valid) {
      loading.value = true
      try {
        await api.post('/stock/out', {
          componentTypeId: form.componentTypeId,
          quantity: form.quantity,
          takeDate: form.takeDate,
          taker: form.taker
        })
        ElMessage.success('取用成功')
        // 刷新库存数据
        inventory.value = await api.get('/stock/statistics/inventory')
        handleReset()
      } catch (error) {
        ElMessage.error(error.message || '取用失败')
      } finally {
        loading.value = false
      }
    }
  })
}

const handleReset = () => {
  formRef.value?.resetFields()
  form.takeDate = new Date().toISOString().split('T')[0]
  form.taker = authStore.user?.username || ''
}
</script>

<style scoped>
.stock-out {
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

.form-card {
  max-width: 700px;
  margin: 0 auto;
}

.stock-form {
  padding: var(--spacing-md) 0;
}

.submit-btn,
.reset-btn {
  min-width: 120px;
  margin-right: var(--spacing-md);
}

.submit-btn {
  background: linear-gradient(135deg, var(--primary-color) 0%, var(--primary-hover) 100%);
  border: none;
}

.submit-btn:hover {
  transform: translateY(-2px);
  box-shadow: var(--shadow-md);
}

.reset-btn {
  border-color: var(--border-color);
}

.reset-btn:hover {
  border-color: var(--primary-color);
  color: var(--primary-color);
}

:deep(.el-form-item__label) {
  font-weight: 500;
  color: var(--text-primary);
}

:deep(.el-input__wrapper),
:deep(.el-select .el-input__wrapper) {
  transition: all 0.3s ease;
}

:deep(.el-input__wrapper:hover),
:deep(.el-select .el-input__wrapper:hover) {
  box-shadow: var(--shadow-md) !important;
}

:deep(.el-input-number) {
  width: 100%;
}

:deep(.el-input-number__decrease),
:deep(.el-input-number__increase) {
  background-color: var(--bg-light);
  border-color: var(--border-color);
}

:deep(.el-input-number__decrease:hover),
:deep(.el-input-number__increase:hover) {
  color: var(--primary-color);
}

:deep(.el-select-dropdown__item) {
  display: flex;
  justify-content: space-between;
  align-items: center;
}
</style>

