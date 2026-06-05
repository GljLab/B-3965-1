import request from '@/utils/request'

export function getFundFlowList(params) {
  return request.get('/fund-flow', { params })
}

export function getFundFlowStats(params) {
  return request.get('/fund-flow/stats', { params })
}

export function getUserFlows(userId) {
  return request.get(`/fund-flow/user/${userId}`)
}

export function adjustBalance(userId, data) {
  return request.post(`/users/${userId}/adjust-balance`, data)
}

export function batchAdjust(file) {
  const formData = new FormData()
  formData.append('file', file)
  return request.post('/fund-flow/batch-adjust', formData, {
    headers: { 'Content-Type': 'multipart/form-data' }
  })
}

export function initHistoricalData() {
  return request.post('/fund-flow/init')
}

export function exportFundFlow(params) {
  return request.get('/fund-flow/export', { params, responseType: 'blob' })
}

export function downloadTemplate() {
  return request.get('/fund-flow/template', { responseType: 'blob' })
}
