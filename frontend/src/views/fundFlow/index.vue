<template>
  <div>
    <!-- 筛选区域 -->
    <el-card class="filter-card" shadow="hover">
      <el-form :model="queryForm" inline>
        <el-form-item label="用户账号">
          <el-input v-model="queryForm.accountNumber" placeholder="请输入用户账号" clearable style="width:150px" />
        </el-form-item>
        <el-form-item label="用户名">
          <el-input v-model="queryForm.username" placeholder="请输入用户名" clearable style="width:150px" />
        </el-form-item>
        <el-form-item label="流水类型">
          <el-select v-model="queryForm.flowType" placeholder="全部" clearable style="width:120px">
            <el-option label="充值" value="充值" />
            <el-option label="提现" value="提现" />
            <el-option label="调账" value="调账" />
            <el-option label="手续费" value="手续费" />
            <el-option label="其他" value="其他" />
            <el-option label="期初余额" value="期初余额" />
          </el-select>
        </el-form-item>
        <el-form-item label="时间范围">
          <el-date-picker v-model="timeRange" type="datetimerange" range-separator="至"
            start-placeholder="开始时间" end-placeholder="结束时间" value-format="YYYY-MM-DD HH:mm:ss"
            style="width:340px" />
        </el-form-item>
        <el-form-item label="金额区间">
          <el-input v-model="queryForm.amountMin" placeholder="最小" style="width:100px" />
          <span style="margin:0 4px">-</span>
          <el-input v-model="queryForm.amountMax" placeholder="最大" style="width:100px" />
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="handleSearch" :icon="Search">搜索</el-button>
          <el-button @click="handleReset" :icon="Refresh">重置</el-button>
        </el-form-item>
      </el-form>
    </el-card>

    <!-- 统计区域 -->
    <el-card shadow="hover" style="margin-bottom:16px">
      <div class="stats-row">
        <div class="stat-item">
          <div class="stat-label">总笔数</div>
          <div class="stat-value">{{ stats.totalCount || 0 }}</div>
        </div>
        <div class="stat-item income">
          <div class="stat-label">总收入</div>
          <div class="stat-value">{{ formatMoney(stats.totalIncome) }}</div>
        </div>
        <div class="stat-item expense">
          <div class="stat-label">总支出</div>
          <div class="stat-value">{{ formatMoney(stats.totalExpense) }}</div>
        </div>
        <div class="stat-item" :class="{ income: Number(stats.netChange) >= 0, expense: Number(stats.netChange) < 0 }">
          <div class="stat-label">净变化</div>
          <div class="stat-value">{{ formatMoney(stats.netChange) }}</div>
        </div>
      </div>
    </el-card>

    <!-- 操作按钮 -->
    <el-card shadow="hover" style="margin-bottom:16px">
      <el-button type="success" @click="handleExport" :icon="Download">导出Excel</el-button>
      <el-button type="warning" @click="handleBatchAdjust" :icon="Upload">批量调账</el-button>
      <el-button type="info" @click="handleInit" :icon="MagicStick">初始化历史数据</el-button>
    </el-card>

    <!-- 流水列表 -->
    <el-card class="table-card" shadow="hover">
      <el-table :data="tableData" v-loading="loading" border stripe style="width:100%" max-height="600"
        :header-cell-style="{ background:'#f5f7fa', color:'#606266', fontWeight:'bold' }">
        <el-table-column type="index" label="序号" width="60" fixed="left" align="center" />
        <el-table-column prop="accountNumber" label="用户账号" width="100" align="center" />
        <el-table-column prop="username" label="用户名" width="100" align="center" />
        <el-table-column prop="flowType" label="流水类型" width="100" align="center">
          <template #default="{ row }">
            <el-tag :type="flowTypeTag(row.flowType)" size="small">{{ row.flowType }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="amount" label="变动金额" width="130" align="right">
          <template #default="{ row }">
            <span :class="{ 'amount-income': row.amount >= 0, 'amount-expense': row.amount < 0 }">
              {{ row.amount >= 0 ? '+' : '' }}{{ formatMoney(row.amount) }}
            </span>
          </template>
        </el-table-column>
        <el-table-column prop="balanceBefore" label="变动前余额" width="130" align="right">
          <template #default="{ row }">{{ formatMoney(row.balanceBefore) }}</template>
        </el-table-column>
        <el-table-column prop="balanceAfter" label="变动后余额" width="130" align="right">
          <template #default="{ row }">{{ formatMoney(row.balanceAfter) }}</template>
        </el-table-column>
        <el-table-column prop="operator" label="操作人" width="100" align="center" />
        <el-table-column prop="reason" label="备注" min-width="160" align="left" show-overflow-tooltip />
        <el-table-column prop="createTime" label="操作时间" width="160" align="center" />
      </el-table>

      <div class="pagination-wrap">
        <el-pagination v-model:current-page="queryForm.pageNum" v-model:page-size="queryForm.pageSize"
          :page-sizes="[10, 20, 50, 100]" :total="total" background
          layout="total, sizes, prev, pager, next, jumper" @size-change="fetchData" @current-change="fetchData" />
      </div>
    </el-card>

    <!-- 批量调账弹窗 -->
    <el-dialog v-model="batchDialogVisible" title="批量调账" width="500px" destroy-on-close>
      <div style="margin-bottom:16px">
        <el-button type="primary" size="small" @click="handleDownloadTemplate">下载模板</el-button>
        <span style="margin-left:8px;color:#909399;font-size:12px">请按模板格式填写后上传</span>
      </div>
      <el-upload ref="uploadRef" :auto-upload="false" :limit="1" accept=".xlsx,.xls"
        :on-change="handleFileChange" :on-remove="handleFileRemove">
        <el-button type="primary">选择文件</el-button>
        <template #tip>
          <div style="color:#909399;font-size:12px">只能上传 xlsx/xls 文件</div>
        </template>
      </el-upload>
      <template #footer>
        <el-button @click="batchDialogVisible = false">取消</el-button>
        <el-button type="primary" @click="submitBatchAdjust" :loading="batchLoading" :disabled="!batchFile">确认上传</el-button>
      </template>
    </el-dialog>

    <!-- 批量调账结果弹窗 -->
    <el-dialog v-model="batchResultVisible" title="批量调账结果" width="600px">
      <el-table :data="batchResults" border stripe max-height="400">
        <el-table-column prop="accountNumber" label="用户账号" width="120" align="center" />
        <el-table-column label="结果" width="80" align="center">
          <template #default="{ row }">
            <el-tag :type="row.success ? 'success' : 'danger'" size="small">{{ row.success ? '成功' : '失败' }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="message" label="说明" min-width="200" show-overflow-tooltip />
      </el-table>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { Search, Refresh, Download, Upload, MagicStick } from '@element-plus/icons-vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { getFundFlowList, getFundFlowStats, batchAdjust, initHistoricalData, exportFundFlow, downloadTemplate } from '../../api/fundFlow'

const queryForm = reactive({
  accountNumber: '',
  username: '',
  flowType: '',
  timeStart: '',
  timeEnd: '',
  amountMin: '',
  amountMax: '',
  pageNum: 1,
  pageSize: 10
})

const timeRange = ref(null)
const tableData = ref([])
const total = ref(0)
const loading = ref(false)
const stats = ref({})

const batchDialogVisible = ref(false)
const batchResultVisible = ref(false)
const batchLoading = ref(false)
const batchFile = ref(null)
const batchResults = ref([])

async function fetchData() {
  if (timeRange.value && timeRange.value.length === 2) {
    queryForm.timeStart = timeRange.value[0]
    queryForm.timeEnd = timeRange.value[1]
  } else {
    queryForm.timeStart = ''
    queryForm.timeEnd = ''
  }

  loading.value = true
  try {
    const [listRes, statsRes] = await Promise.all([
      getFundFlowList(queryForm),
      getFundFlowStats(queryForm)
    ])
    tableData.value = listRes.records
    total.value = Number(listRes.total)
    stats.value = statsRes
  } catch (e) {
  } finally {
    loading.value = false
  }
}

function handleSearch() {
  queryForm.pageNum = 1
  fetchData()
}

function handleReset() {
  Object.assign(queryForm, {
    accountNumber: '', username: '', flowType: '',
    timeStart: '', timeEnd: '', amountMin: '', amountMax: '',
    pageNum: 1, pageSize: 10
  })
  timeRange.value = null
  fetchData()
}

async function handleExport() {
  try {
    const params = { ...queryForm }
    if (timeRange.value && timeRange.value.length === 2) {
      params.timeStart = timeRange.value[0]
      params.timeEnd = timeRange.value[1]
    }
    const response = await exportFundFlow(params)
    const blob = new Blob([response.data], { type: 'application/vnd.openxmlformats-officedocument.spreadsheetml.sheet' })
    const link = document.createElement('a')
    link.href = URL.createObjectURL(blob)
    link.download = '资金流水.xlsx'
    link.click()
    URL.revokeObjectURL(link.href)
    ElMessage.success('导出成功')
  } catch (e) {
    ElMessage.error('导出失败')
  }
}

function handleBatchAdjust() {
  batchFile.value = null
  batchDialogVisible.value = true
}

function handleFileChange(file) {
  batchFile.value = file.raw
}

function handleFileRemove() {
  batchFile.value = null
}

async function handleDownloadTemplate() {
  try {
    const response = await downloadTemplate()
    const blob = new Blob([response.data], { type: 'application/vnd.openxmlformats-officedocument.spreadsheetml.sheet' })
    const link = document.createElement('a')
    link.href = URL.createObjectURL(blob)
    link.download = '批量调账模板.xlsx'
    link.click()
    URL.revokeObjectURL(link.href)
  } catch (e) {
    ElMessage.error('下载模板失败')
  }
}

async function submitBatchAdjust() {
  if (!batchFile.value) {
    ElMessage.warning('请先选择文件')
    return
  }
  batchLoading.value = true
  try {
    const results = await batchAdjust(batchFile.value)
    batchResults.value = results
    batchDialogVisible.value = false
    batchResultVisible.value = true
    fetchData()
  } catch (e) {
    ElMessage.error('批量调账失败')
  } finally {
    batchLoading.value = false
  }
}

async function handleInit() {
  try {
    await ElMessageBox.confirm('确认初始化历史数据？将为每个有余额的用户生成"期初余额"流水记录。', '初始化确认', { type: 'warning' })
    const res = await initHistoricalData()
    ElMessage.success(`初始化完成，共处理 ${res.initializedCount} 条记录`)
    fetchData()
  } catch (e) {
    if (e !== 'cancel') {
    }
  }
}

function formatMoney(val) {
  if (val == null) return '—'
  return Number(val).toLocaleString('en-US', { minimumFractionDigits: 2, maximumFractionDigits: 2 })
}

function flowTypeTag(type) {
  const map = { '充值': 'success', '提现': 'danger', '调账': 'warning', '手续费': 'info', '其他': 'info', '期初余额': '' }
  return map[type] || 'info'
}

onMounted(() => {
  fetchData()
})
</script>

<style scoped>
.stats-row {
  display: flex;
  gap: 40px;
  justify-content: center;
  padding: 10px 0;
}

.stat-item {
  text-align: center;
  min-width: 120px;
}

.stat-label {
  font-size: 13px;
  color: #909399;
  margin-bottom: 6px;
}

.stat-value {
  font-size: 22px;
  font-weight: 700;
  color: #303133;
}

.stat-item.income .stat-value {
  color: #67c23a;
}

.stat-item.expense .stat-value {
  color: #f56c6c;
}

.amount-income {
  color: #67c23a;
  font-weight: 600;
}

.amount-expense {
  color: #f56c6c;
  font-weight: 600;
}
</style>
