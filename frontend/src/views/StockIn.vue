<template>
  <div class="stock-in page-container">
    <h2 class="page-title">
      <el-icon class="title-icon"><Plus /></el-icon>
      入库操作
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
              :label="`${type.name} (${type.model})`"
              :value="type.id"
            />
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
        <el-form-item label="采购日期" prop="purchaseDate">
          <el-date-picker
            v-model="form.purchaseDate"
            type="date"
            placeholder="选择日期"
            size="large"
            style="width: 100%"
            format="YYYY-MM-DD"
            value-format="YYYY-MM-DD"
          />
        </el-form-item>
        <el-form-item label="采购人" prop="purchaser">
          <el-input 
            v-model="form.purchaser" 
            placeholder="请输入采购人姓名"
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
import { Plus, Check, RefreshLeft } from '@element-plus/icons-vue'
import api from '../utils/api'
import { useAuthStore } from '../stores/auth'

const authStore = useAuthStore()
const formRef = ref(null)
const loading = ref(false)
const componentTypes = ref([])

const form = reactive({
  componentTypeId: null,
  quantity: 1,
  purchaseDate: new Date().toISOString().split('T')[0],
  purchaser: authStore.user?.username || ''
})

const rules = {
  componentTypeId: [{ required: true, message: '请选择元器件类型', trigger: 'change' }],
  quantity: [{ required: true, message: '请输入数量', trigger: 'blur' }],
  purchaseDate: [{ required: true, message: '请选择采购日期', trigger: 'change' }],
  purchaser: [{ required: true, message: '请输入采购人', trigger: 'blur' }]
}

onMounted(async () => {
  try {
    componentTypes.value = await api.get('/component-types')
  } catch (error) {
    ElMessage.error('加载元器件类型失败')
  }
})

const handleSubmit = async () => {
  if (!formRef.value) return
  
  await formRef.value.validate(async (valid) => {
    if (valid) {
      loading.value = true
      try {
        await api.post('/stock/in', {
          componentTypeId: form.componentTypeId,
          quantity: form.quantity,
          purchaseDate: form.purchaseDate,
          purchaser: form.purchaser
        })
        ElMessage.success('入库成功')
        handleReset()
      } catch (error) {
        ElMessage.error(error.message || '入库失败')
      } finally {
        loading.value = false
      }
    }
  })
}

const handleReset = () => {
  formRef.value?.resetFields()
  form.purchaseDate = new Date().toISOString().split('T')[0]
  form.purchaser = authStore.user?.username || ''
}
</script>

<style scoped>
.stock-in {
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
</style>

