<template>
  <div class="supplier-management page-container">
    <h2 class="page-title">
      <el-icon class="title-icon"><Shop /></el-icon>
      供应商管理
    </h2>
    <el-card>
      <template #header>
        <div class="card-header">
          <span class="card-title">供应商列表</span>
          <el-button type="primary" @click="handleAdd" :icon="Plus">
            新增供应商
          </el-button>
        </div>
      </template>
      <el-table :data="suppliers" stripe v-loading="loading" style="width: 100%">
        <el-table-column prop="id" label="ID" width="80" align="center" />
        <el-table-column prop="name" label="供应商名称" min-width="150" />
        <el-table-column prop="address" label="地址" min-width="200" />
        <el-table-column prop="phone" label="电话" min-width="130" />
        <el-table-column label="操作" width="180" align="center" fixed="right">
          <template #default="{ row }">
            <el-button size="small" @click="handleEdit(row)" :icon="Edit" circle />
            <el-button size="small" type="danger" @click="handleDelete(row)" :icon="Delete" circle />
          </template>
        </el-table-column>
      </el-table>
    </el-card>

    <el-dialog v-model="dialogVisible" :title="dialogTitle" width="550px" class="form-dialog">
      <el-form :model="form" :rules="rules" ref="formRef" label-width="100px">
        <el-form-item label="供应商名称" prop="name">
          <el-input v-model="form.name" size="large" />
        </el-form-item>
        <el-form-item label="地址" prop="address">
          <el-input v-model="form.address" size="large" />
        </el-form-item>
        <el-form-item label="电话" prop="phone">
          <el-input v-model="form.phone" size="large" />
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
import { Shop, Plus, Edit, Delete } from '@element-plus/icons-vue'
import api from '../../utils/api'

const suppliers = ref([])
const dialogVisible = ref(false)
const dialogTitle = ref('新增供应商')
const isEdit = ref(false)
const formRef = ref(null)
const loading = ref(false)

const form = reactive({
  id: null,
  name: '',
  address: '',
  phone: ''
})

const rules = {
  name: [{ required: true, message: '请输入供应商名称', trigger: 'blur' }]
}

onMounted(() => {
  loadSuppliers()
})

const loadSuppliers = async () => {
  loading.value = true
  try {
    suppliers.value = await api.get('/suppliers')
  } catch (error) {
    ElMessage.error('加载供应商列表失败')
  } finally {
    loading.value = false
  }
}

const handleAdd = () => {
  isEdit.value = false
  dialogTitle.value = '新增供应商'
  resetForm()
  dialogVisible.value = true
}

const handleEdit = (row) => {
  isEdit.value = true
  dialogTitle.value = '编辑供应商'
  Object.assign(form, { ...row })
  dialogVisible.value = true
}

const handleDelete = async (row) => {
  try {
    await ElMessageBox.confirm('确定要删除该供应商吗？', '提示', {
      type: 'warning'
    })
    await api.delete(`/suppliers/${row.id}`)
    ElMessage.success('删除成功')
    loadSuppliers()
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
          await api.put(`/suppliers/${form.id}`, form)
          ElMessage.success('更新成功')
        } else {
          await api.post('/suppliers', form)
          ElMessage.success('创建成功')
        }
        dialogVisible.value = false
        loadSuppliers()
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
    address: '',
    phone: ''
  })
  formRef.value?.resetFields()
}
</script>

<style scoped>
.supplier-management {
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

