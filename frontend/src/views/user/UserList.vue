<template>
  <div>
    <!-- 筛选区域 -->
    <el-card class="filter-card" shadow="hover">
      <el-form :model="queryForm" inline>
        <el-form-item label="账号">
          <el-input v-model="queryForm.accountNumber" placeholder="请输入账号" clearable style="width:150px" />
        </el-form-item>
        <el-form-item label="用户名">
          <el-input v-model="queryForm.username" placeholder="请输入用户名" clearable style="width:150px" />
        </el-form-item>
        <el-form-item label="真实姓名">
          <el-input v-model="queryForm.realName" placeholder="请输入真实姓名" clearable style="width:150px" />
        </el-form-item>
        <el-form-item label="账户类型">
          <el-select v-model="queryForm.accountType" placeholder="全部" clearable style="width:120px">
            <el-option label="真实" value="真实" />
            <el-option label="模拟" value="模拟" />
            <el-option label="代理" value="代理" />
          </el-select>
        </el-form-item>
        <el-form-item label="账户状态">
          <el-select v-model="queryForm.accountStatus" placeholder="全部" clearable style="width:120px">
            <el-option label="正常" value="正常" />
            <el-option label="冻结" value="冻结" />
            <el-option label="禁用" value="禁用" />
            <el-option label="归档" value="归档" />
          </el-select>
        </el-form-item>
        <el-form-item label="注册时间">
          <el-date-picker v-model="registrationTimeRange" type="datetimerange" range-separator="至"
            start-placeholder="开始时间" end-placeholder="结束时间" value-format="YYYY-MM-DD HH:mm:ss"
            style="width:340px" />
        </el-form-item>
        <el-form-item label="开户时间">
          <el-date-picker v-model="openingTimeRange" type="datetimerange" range-separator="至"
            start-placeholder="开始时间" end-placeholder="结束时间" value-format="YYYY-MM-DD HH:mm:ss"
            style="width:340px" />
        </el-form-item>
        <el-form-item label="关键词">
          <el-input v-model="queryForm.keyword" placeholder="搜索账号/姓名/邮箱/电话" clearable style="width:200px" />
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="handleSearch" :icon="Search">搜索</el-button>
          <el-button @click="handleReset" :icon="Refresh">重置</el-button>
        </el-form-item>
      </el-form>
    </el-card>

    <!-- 用户列表表格 -->
    <el-card class="table-card" shadow="hover">
      <el-table :data="tableData" v-loading="loading" border stripe style="width:100%" max-height="600"
        :header-cell-style="{ background:'#f5f7fa', color:'#606266', fontWeight:'bold' }">
        <el-table-column type="index" label="序号" width="60" fixed="left" align="center" />
        <el-table-column prop="accountNumber" label="账号" width="90" fixed="left" align="center" />
        <el-table-column prop="username" label="用户名" width="100" align="center" />
        <el-table-column prop="realName" label="真实姓名" width="90" align="center" />
        <el-table-column prop="email" label="邮箱" width="180" align="center" show-overflow-tooltip />
        <el-table-column prop="phone" label="电话号码" width="150" align="center" />
        <el-table-column prop="idType" label="证件类型" width="90" align="center">
          <template #default="{ row }">
            <span v-if="row.idType">（{{ row.idType }}）</span>
            <span v-else style="color:#c0c4cc">—</span>
          </template>
        </el-table-column>
        <el-table-column prop="idNumber" label="证件号" width="140" align="center" show-overflow-tooltip />
        <el-table-column prop="dateOfBirth" label="出生年月" width="110" align="center" />
        <el-table-column prop="nationality" label="国籍" width="100" align="center" />
        <el-table-column prop="city" label="城市" width="80" align="center" />
        <el-table-column prop="state" label="洲" width="80" align="center" />
        <el-table-column prop="district" label="县" width="80" align="center" />
        <el-table-column prop="streetHouseNumber" label="街道门牌号" width="140" align="center" show-overflow-tooltip />
        <el-table-column prop="accountType" label="账户类型" width="90" align="center">
          <template #default="{ row }">
            <el-tag :type="accountTypeTag(row.accountType)" size="small">{{ row.accountType }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="accountStatus" label="账户状态" width="90" align="center">
          <template #default="{ row }">
            <el-tag :type="statusTag(row.accountStatus)" size="small" :effect="row.accountStatus === '冻结' ? 'dark' : 'light'">
              {{ row.accountStatus }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="leverageRatio" label="杠杆倍数" width="90" align="center" />
        <el-table-column prop="netAssetValue" label="净值" width="120" align="right">
          <template #default="{ row }">{{ formatMoney(row.netAssetValue) }}</template>
        </el-table-column>
        <el-table-column prop="availableMargin" label="可用保证金" width="120" align="right">
          <template #default="{ row }">{{ formatMoney(row.availableMargin) }}</template>
        </el-table-column>
        <el-table-column prop="currentBalance" label="当前余额" width="120" align="right">
          <template #default="{ row }">{{ formatMoney(row.currentBalance) }}</template>
        </el-table-column>
        <el-table-column prop="affiliatedAgent" label="所属代理" width="110" align="center">
          <template #default="{ row }">{{ row.affiliatedAgent || '—' }}</template>
        </el-table-column>
        <el-table-column prop="invitationCode" label="邀请码" width="90" align="center" />
        <el-table-column prop="registrationTime" label="注册时间" width="160" align="center" />
        <el-table-column prop="accountOpeningTime" label="开户时间" width="160" align="center">
          <template #default="{ row }">{{ row.accountOpeningTime || '—' }}</template>
        </el-table-column>
        <el-table-column prop="lastLoginTime" label="最后登录时间" width="160" align="center" />
        <el-table-column label="操作" width="260" fixed="right" align="center">
          <template #default="{ row }">
            <div class="action-buttons">
              <el-button type="primary" size="small" link @click="handleEdit(row)">编辑</el-button>
              <el-button type="info" size="small" link @click="handleViewFlow(row)">流水</el-button>
              <el-button v-if="row.accountStatus !== '冻结'" type="warning" size="small" link @click="handleFreeze(row)">冻结</el-button>
              <el-button v-else type="success" size="small" link @click="handleUnfreeze(row)">解冻</el-button>
              <el-button type="danger" size="small" link @click="handleUnbindCard(row)">解绑卡</el-button>
            </div>
          </template>
        </el-table-column>
      </el-table>

      <!-- 分页 -->
      <div class="pagination-wrap">
        <el-pagination v-model:current-page="queryForm.pageNum" v-model:page-size="queryForm.pageSize"
          :page-sizes="[10, 20, 50, 100]" :total="total" background
          layout="total, sizes, prev, pager, next, jumper" @size-change="fetchData" @current-change="fetchData" />
      </div>
    </el-card>

    <!-- 编辑弹窗 -->
    <el-dialog v-model="editDialogVisible" title="编辑用户" width="650px" destroy-on-close>
      <el-form :model="editForm" label-width="100px">
        <el-form-item label="账号">
          <el-input v-model="editForm.accountNumber" disabled />
        </el-form-item>
        <el-form-item label="用户名">
          <el-input v-model="editForm.username" />
        </el-form-item>
        <el-form-item label="真实姓名">
          <el-input v-model="editForm.realName" />
        </el-form-item>
        <el-form-item label="邮箱">
          <el-input v-model="editForm.email" />
        </el-form-item>
        <el-form-item label="电话号码">
          <el-input v-model="editForm.phone" />
        </el-form-item>
        <el-form-item label="国籍">
          <el-input v-model="editForm.nationality" />
        </el-form-item>
        <el-form-item label="城市">
          <el-input v-model="editForm.city" />
        </el-form-item>
        <el-form-item label="账户类型">
          <el-select v-model="editForm.accountType" style="width:100%">
            <el-option label="真实" value="真实" />
            <el-option label="模拟" value="模拟" />
            <el-option label="代理" value="代理" />
          </el-select>
        </el-form-item>
        <el-form-item label="杠杆倍数">
          <el-select v-model="editForm.leverageRatio" style="width:100%">
            <el-option label="1:50" value="1:50" />
            <el-option label="1:100" value="1:100" />
            <el-option label="1:200" value="1:200" />
            <el-option label="1:500" value="1:500" />
          </el-select>
        </el-form-item>

        <el-divider content-position="left">调整余额</el-divider>
        <el-form-item label="当前余额">
          <span style="font-weight:600;color:#409eff">{{ formatMoney(editForm.currentBalance) }}</span>
        </el-form-item>
        <el-form-item label="调整金额">
          <el-input-number v-model="adjustForm.amount" :precision="2" :step="100" style="width:100%" />
        </el-form-item>
        <el-form-item label="流水类型">
          <el-select v-model="adjustForm.flowType" placeholder="请选择" style="width:100%">
            <el-option label="充值" value="充值" />
            <el-option label="提现" value="提现" />
            <el-option label="调账" value="调账" />
            <el-option label="手续费" value="手续费" />
            <el-option label="其他" value="其他" />
          </el-select>
        </el-form-item>
        <el-form-item label="操作原因">
          <el-input v-model="adjustForm.reason" type="textarea" :rows="2" placeholder="请输入操作原因（必填）" />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="editDialogVisible = false">取消</el-button>
        <el-button type="warning" @click="submitAdjustBalance" :loading="adjustLoading">调整余额</el-button>
        <el-button type="primary" @click="submitEdit" :loading="submitLoading">保存编辑</el-button>
      </template>
    </el-dialog>

    <!-- 流水记录弹窗 -->
    <el-dialog v-model="flowDialogVisible" :title="`资金流水 - ${flowUserName}`" width="900px" destroy-on-close>
      <el-table :data="flowData" v-loading="flowLoading" border stripe max-height="500"
        :header-cell-style="{ background:'#f5f7fa', color:'#606266', fontWeight:'bold' }">
        <el-table-column type="index" label="序号" width="60" align="center" />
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
        <el-table-column prop="reason" label="备注" min-width="140" show-overflow-tooltip />
        <el-table-column prop="createTime" label="操作时间" width="160" align="center" />
      </el-table>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { Search, Refresh } from '@element-plus/icons-vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { getUserList, updateUser, freezeUser, unfreezeUser, unbindCard } from '../../api/user'
import { getUserFlows, adjustBalance } from '../../api/fundFlow'

// ========== 查询参数 ==========
const queryForm = reactive({
  accountNumber: '',
  username: '',
  realName: '',
  accountType: '',
  accountStatus: '',
  registrationTimeStart: '',
  registrationTimeEnd: '',
  accountOpeningTimeStart: '',
  accountOpeningTimeEnd: '',
  keyword: '',
  pageNum: 1,
  pageSize: 10
})

const registrationTimeRange = ref(null)
const openingTimeRange = ref(null)
const tableData = ref([])
const total = ref(0)
const loading = ref(false)

// ========== 编辑相关 ==========
const editDialogVisible = ref(false)
const submitLoading = ref(false)
const editForm = reactive({
  id: null,
  accountNumber: '',
  username: '',
  realName: '',
  email: '',
  phone: '',
  nationality: '',
  city: '',
  accountType: '',
  leverageRatio: '',
  currentBalance: null
})

const adjustForm = reactive({
  amount: 0,
  flowType: '调账',
  reason: ''
})
const adjustLoading = ref(false)

const flowDialogVisible = ref(false)
const flowLoading = ref(false)
const flowData = ref([])
const flowUserName = ref('')

// ========== 数据获取 ==========
async function fetchData() {
  // 处理时间范围
  if (registrationTimeRange.value && registrationTimeRange.value.length === 2) {
    queryForm.registrationTimeStart = registrationTimeRange.value[0]
    queryForm.registrationTimeEnd = registrationTimeRange.value[1]
  } else {
    queryForm.registrationTimeStart = ''
    queryForm.registrationTimeEnd = ''
  }
  if (openingTimeRange.value && openingTimeRange.value.length === 2) {
    queryForm.accountOpeningTimeStart = openingTimeRange.value[0]
    queryForm.accountOpeningTimeEnd = openingTimeRange.value[1]
  } else {
    queryForm.accountOpeningTimeStart = ''
    queryForm.accountOpeningTimeEnd = ''
  }

  loading.value = true
  try {
    const res = await getUserList(queryForm)
    tableData.value = res.records
    total.value = Number(res.total)
  } catch (e) {
    // 错误已在拦截器处理
  } finally {
    loading.value = false
  }
}

// ========== 搜索 & 重置 ==========
function handleSearch() {
  queryForm.pageNum = 1
  fetchData()
}

function handleReset() {
  Object.assign(queryForm, {
    accountNumber: '', username: '', realName: '',
    accountType: '', accountStatus: '',
    registrationTimeStart: '', registrationTimeEnd: '',
    accountOpeningTimeStart: '', accountOpeningTimeEnd: '',
    keyword: '', pageNum: 1, pageSize: 10
  })
  registrationTimeRange.value = null
  openingTimeRange.value = null
  fetchData()
}

// ========== 编辑操作 ==========
function handleEdit(row) {
  Object.assign(editForm, {
    id: row.id,
    accountNumber: row.accountNumber,
    username: row.username,
    realName: row.realName,
    email: row.email,
    phone: row.phone,
    nationality: row.nationality,
    city: row.city,
    accountType: row.accountType,
    leverageRatio: row.leverageRatio,
    currentBalance: row.currentBalance
  })
  adjustForm.amount = 0
  adjustForm.flowType = '调账'
  adjustForm.reason = ''
  editDialogVisible.value = true
}

async function submitEdit() {
  submitLoading.value = true
  try {
    await updateUser(editForm.id, editForm)
    ElMessage.success('用户信息已更新')
    editDialogVisible.value = false
    fetchData()
  } catch (e) {
    // 错误已在拦截器处理
  } finally {
    submitLoading.value = false
  }
}

// ========== 冻结 / 解冻 ==========
async function handleFreeze(row) {
  try {
    await ElMessageBox.confirm(`确认冻结用户「${row.realName}」(${row.accountNumber})？`, '冻结确认', { type: 'warning' })
    await freezeUser(row.id)
    ElMessage.success('用户已冻结')
    fetchData()
  } catch (e) {
    if (e !== 'cancel') { /* 错误已在拦截器处理 */ }
  }
}

async function handleUnfreeze(row) {
  try {
    await ElMessageBox.confirm(`确认解冻用户「${row.realName}」(${row.accountNumber})？`, '解冻确认', { type: 'info' })
    await unfreezeUser(row.id)
    ElMessage.success('用户已解冻')
    fetchData()
  } catch (e) {
    if (e !== 'cancel') { /* 错误已在拦截器处理 */ }
  }
}

// ========== 解绑卡 ==========
async function handleUnbindCard(row) {
  try {
    await ElMessageBox.confirm(`确认为用户「${row.realName}」解绑银行卡？`, '解绑确认', { type: 'warning' })
    await unbindCard(row.id)
    ElMessage.success('已解绑银行卡')
    fetchData()
  } catch (e) {
    if (e !== 'cancel') { /* 错误已在拦截器处理 */ }
  }
}

// ========== 流水查看 ==========
async function handleViewFlow(row) {
  flowUserName.value = `${row.realName || row.username}(${row.accountNumber})`
  flowDialogVisible.value = true
  flowLoading.value = true
  try {
    const res = await getUserFlows(row.id)
    flowData.value = res
  } catch (e) {
  } finally {
    flowLoading.value = false
  }
}

// ========== 调整余额 ==========
async function submitAdjustBalance() {
  if (!adjustForm.amount || adjustForm.amount === 0) {
    ElMessage.warning('请输入调整金额')
    return
  }
  if (!adjustForm.flowType) {
    ElMessage.warning('请选择流水类型')
    return
  }
  if (!adjustForm.reason || !adjustForm.reason.trim()) {
    ElMessage.warning('请填写操作原因')
    return
  }

  try {
    await ElMessageBox.confirm(
      `确认调整余额？\n调整金额: ${adjustForm.amount >= 0 ? '+' : ''}${adjustForm.amount}\n当前余额: ${formatMoney(editForm.currentBalance)}`,
      '调整确认',
      { type: 'warning' }
    )
  } catch (e) {
    return
  }

  adjustLoading.value = true
  try {
    await adjustBalance(editForm.id, {
      amount: adjustForm.amount,
      flowType: adjustForm.flowType,
      reason: adjustForm.reason
    })
    ElMessage.success('余额调整成功')
    editDialogVisible.value = false
    fetchData()
  } catch (e) {
  } finally {
    adjustLoading.value = false
  }
}

// ========== 工具函数 ==========
function formatMoney(val) {
  if (val == null) return '—'
  return Number(val).toLocaleString('en-US', { minimumFractionDigits: 2, maximumFractionDigits: 2 })
}

function statusTag(status) {
  const map = { '正常': 'success', '冻结': 'warning', '禁用': 'danger', '归档': 'info' }
  return map[status] || 'info'
}

function accountTypeTag(type) {
  const map = { '真实': '', '模拟': 'warning', '代理': 'success' }
  return map[type] || 'info'
}

function flowTypeTag(type) {
  const map = { '充值': 'success', '提现': 'danger', '调账': 'warning', '手续费': 'info', '其他': 'info', '期初余额': '' }
  return map[type] || 'info'
}

// ========== 初始化 ==========
onMounted(() => {
  fetchData()
})
</script>

<style scoped>
.action-buttons {
  display: flex;
  justify-content: center;
  gap: 2px;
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
