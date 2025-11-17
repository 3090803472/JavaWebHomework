<template>
  <div class="component-type-management page-container">
    <h2 class="page-title">
      <el-icon class="title-icon"><Box /></el-icon>
      元器件类型管理
    </h2>
    <el-card>
      <template #header>
        <div class="card-header">
          <span class="card-title">元器件类型列表</span>
          <el-button type="primary" @click="handleAdd" :icon="Plus">
            新增元器件类型
          </el-button>
        </div>
      </template>
      <el-table :data="componentTypes" stripe v-loading="loading" style="width: 100%">
        <el-table-column prop="id" label="ID" width="80" align="center" />
        <el-table-column prop="name" label="名称" min-width="120" />
        <el-table-column prop="model" label="型号" min-width="120" />
        <el-table-column prop="supplierName" label="供应商" min-width="150" />
        <el-table-column prop="unitPrice" label="单价" width="120" align="right">
          <template #default="{ row }">
            <span class="price-text">¥{{ row.unitPrice?.toFixed(2) || '0.00' }}</span>
          </template>
        </el-table-column>
        <el-table-column label="操作" width="180" align="center" fixed="right">
          <template #default="{ row }">
            <el-button size="small" @click="handleEdit(row)" :icon="Edit" circle />
            <el-button size="small" type="danger" @click="handleDelete(row)" :icon="Delete" circle />
          </template>
        </el-table-column>
      </el-table>
    </el-card>

    <el-dialog v-model="dialogVisible" :title="dialogTitle" width="650px" class="form-dialog">
      <el-form :model="form" :rules="rules" ref="formRef" label-width="120px">
        <el-form-item label="名称" prop="name">
          <el-input v-model="form.name" size="large" />
        </el-form-item>
        <el-form-item label="型号" prop="model">
          <el-input v-model="form.model" size="large" />
        </el-form-item>
        <el-form-item label="供应商" prop="supplierId">
          <el-select v-model="form.supplierId" placeholder="请选择供应商" style="width: 100%" size="large">
            <el-option
              v-for="supplier in suppliers"
              :key="supplier.id"
              :label="supplier.name"
              :value="supplier.id"
            />
          </el-select>
        </el-form-item>
        <el-form-item label="单价" prop="unitPrice">
          <el-input-number 
            v-model="form.unitPrice" 
            :min="0" 
            :precision="2" 
            style="width: 100%" 
            size="large"
            controls-position="right"
          />
        </el-form-item>
        <el-form-item label="图片" prop="image">
          <el-input v-model="form.image" placeholder="图片URL" size="large" />
        </el-form-item>
        <el-form-item label="参数" prop="parameters">
          <el-input 
            v-model="form.parameters" 
            type="textarea" 
            :rows="3" 
            placeholder="JSON格式参数" 
            size="large"
          />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="dialogVisible = false" size="large">取消</el-button>
        <el-button type="primary" @click="handleSubmit" size="large">确定</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { Box, Plus, Edit, Delete } from '@element-plus/icons-vue'
import api from '../../utils/api'

const componentTypes = ref([])
const suppliers = ref([])
const dialogVisible = ref(false)
const dialogTitle = ref('新增元器件类型')
const isEdit = ref(false)
const formRef = ref(null)
const loading = ref(false)

const form = reactive({
  id: null,
  name: '',
  model: '',
  supplierId: null,
  unitPrice: 0,
  image: '',
  parameters: ''
})

const rules = {
  name: [{ required: true, message: '请输入名称', trigger: 'blur' }],
  model: [{ required: true, message: '请输入型号', trigger: 'blur' }],
  supplierId: [{ required: true, message: '请选择供应商', trigger: 'change' }]
}

onMounted(() => {
  loadData()
})

const loadData = async () => {
  loading.value = true
  try {
    const [types, supps] = await Promise.all([
      api.get('/component-types'),
      api.get('/suppliers')
    ])
    componentTypes.value = types.map(type => {
      const supplier = supps.find(s => s.id === type.supplierId)
      return { ...type, supplierName: supplier?.name || '' }
    })
    suppliers.value = supps
  } catch (error) {
    ElMessage.error('加载数据失败')
  } finally {
    loading.value = false
  }
}

const handleAdd = () => {
  isEdit.value = false
  dialogTitle.value = '新增元器件类型'
  resetForm()
  dialogVisible.value = true
}

const handleEdit = (row) => {
  isEdit.value = true
  dialogTitle.value = '编辑元器件类型'
  Object.assign(form, { ...row })
  dialogVisible.value = true
}

const handleDelete = async (row) => {
  try {
    await ElMessageBox.confirm('确定要删除该元器件类型吗？', '提示', {
      type: 'warning'
    })
    await api.delete(`/component-types/${row.id}`)
    ElMessage.success('删除成功')
    loadData()
  } catch (error) {
    if (error !== 'cancel') {
      ElMessage.error(error.message || '删除失败')
    }
  }
}

const handleSubmit = async () => {
  if (!formRef.value) return
  
  await formRef.value.validate(async (valid) => {
    if (valid) {
      try {
        if (isEdit.value) {
          await api.put(`/component-types/${form.id}`, form)
          ElMessage.success('更新成功')
        } else {
          await api.post('/component-types', form)
          ElMessage.success('创建成功')
        }
        dialogVisible.value = false
        loadData()
      } catch (error) {
        ElMessage.error(error.message || '操作失败')
      }
    }
  })
}

const resetForm = () => {
  Object.assign(form, {
    id: null,
    name: '',
    model: '',
    supplierId: null,
    unitPrice: 0,
    image: '',
    parameters: ''
  })
  formRef.value?.resetFields()
}
</script>

<style scoped>
.component-type-management {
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

.price-text {
  font-weight: 600;
  color: var(--primary-color);
}

:deep(.el-table) {
  font-size: 14px;
}

:deep(.el-button.is-circle) {
  padding: 8px;
}

:deep(.el-dialog__body) {
  padding: var(--spacing-lg) !important;
}
</style>

