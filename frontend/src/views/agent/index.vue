<template>
  <div class="page-container">
    <el-card shadow="hover" style="margin-bottom: 20px;">
      <el-button type="primary" @click="handleAdd">新增代理总览</el-button>
      <el-button type="success" @click="fetchData">刷新刷新</el-button>
    </el-card>

    <el-card shadow="hover">
      <el-table :data="tableData" v-loading="loading" border stripe>
        <el-table-column type="index" label="序号" width="60" align="center" />
        <el-table-column prop="agentName" label="代理名称" align="center" />
        <el-table-column prop="level" label="代理级别" align="center" />
        <el-table-column prop="commission" label="佣金比例" align="center" />
        <el-table-column prop="createTime" label="创建时间" width="160" align="center" />
        <el-table-column label="操作" width="180" align="center" fixed="right">
          <template #default="{ row }">
            <el-button type="primary" link size="small" @click="handleEdit(row)">编辑</el-button>
            <el-button type="danger" link size="small" @click="handleDelete(row)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>
      <div style="margin-top: 15px; display: flex; justify-content: flex-end;">
         <el-pagination v-model:current-page="pageNum" v-model:page-size="pageSize" background 
            layout="prev, pager, next" :total="total" @current-change="fetchData" />
      </div>
    </el-card>

    <!-- 弹窗 -->
    <el-dialog :title="isEdit ? '编辑' : '新增'" v-model="dialogVisible" width="500px">
      <el-form :model="form" label-width="100px">
        <el-form-item label="代理名称" prop="agentName">
          <el-input v-model="form.agentName" placeholder="请输入代理名称" />
        </el-form-item>
        <el-form-item label="代理级别" prop="level">
          <el-input v-model="form.level" placeholder="请输入代理级别" />
        </el-form-item>
        <el-form-item label="佣金比例" prop="commission">
          <el-input v-model="form.commission" placeholder="请输入佣金比例" />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="submitForm">确认</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import request from '@/utils/request'

const path = '/agent'
const tableData = ref([])
const loading = ref(false)
const pageNum = ref(1)
const pageSize = ref(10)
const total = ref(0)
const dialogVisible = ref(false)
const isEdit = ref(false)
const form = ref({ id: null, agentName: '',
  level: '',
  commission: '',
   })

async function fetchData() {
  loading.value = true
  try {
    const res = await request.get(path + `?pageNum=${pageNum.value}&pageSize=${pageSize.value}`)
    tableData.value = res.records
    total.value = res.total
  } catch (e) { ElMessage.error('查询失败') }
  loading.value = false
}

function handleAdd() {
  isEdit.value = false
  form.value = { id: null, agentName: '',
  level: '',
  commission: '',
   }
  dialogVisible.value = true
}

function handleEdit(row) {
  isEdit.value = true
  form.value = { ...row }
  dialogVisible.value = true
}

async function handleDelete(row) {
  try {
    await ElMessageBox.confirm('确认删除吗？', '提示', { type: 'warning' })
    await request.delete(`${path}/${row.id}`)
    ElMessage.success('删除成功')
    fetchData()
  } catch(e) {}
}

async function submitForm() {
  try {
    if (isEdit.value) {
      await request.put(`${path}/${form.value.id}`, form.value)
      ElMessage.success('修改成功')
    } else {
      await request.post(path, form.value)
      ElMessage.success('新增成功')
    }
    dialogVisible.value = false
    fetchData()
  } catch (e) { ElMessage.error('操作失败') }
}

onMounted(() => fetchData())
</script>
