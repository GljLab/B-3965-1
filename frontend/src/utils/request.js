import axios from 'axios'
import { ElMessage } from 'element-plus'
import router from '@/router'

// 创建 axios 实例
const request = axios.create({
    baseURL: '/api',
    timeout: 10000
})

// request 拦截器
// 在发送请求前，自动加入 Authorization: Bearer token
request.interceptors.request.use(
    config => {
        const token = localStorage.getItem('token')
        if (token) {
            config.headers['Authorization'] = `Bearer ${token}`
        }
        return config
    },
    error => {
        return Promise.reject(error)
    }
)

// response 拦截器
// 自动解包 Result 结构 {code, message, data}，让业务代码直接拿到 data
request.interceptors.response.use(
    response => {
        // 如果返回的类型是文件等特殊格式
        if (response.config.responseType === 'blob') {
            return response
        }

        const res = response.data

        // 如果后台返回 401 → 未登录
        if (res.code === 401) {
            ElMessage.error(res.message || '登录异常，请重新登录')
            localStorage.removeItem('token')
            localStorage.removeItem('username')
            router.push('/login')
            return Promise.reject(new Error(res.message))
        }

        // 如果后台返回非 200 → 业务错误
        if (res.code !== 200) {
            ElMessage.error(res.message || '操作失败')
            return Promise.reject(new Error(res.message))
        }

        // 成功：直接返回 Result 里面的 data 字段
        // 这样业务代码可以写: const res = await request.get(...); res.records / res.total
        return res.data
    },
    error => {
        if (error.response && error.response.status === 401) {
            ElMessage.error('登录状态过期，请重新登录')
            localStorage.removeItem('token')
            localStorage.removeItem('username')
            router.push('/login')
        } else {
            ElMessage.error(error.message || '网络或服务器错误')
        }
        return Promise.reject(error)
    }
)

export default request
