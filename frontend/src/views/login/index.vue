<template>
  <div class="login-container">
    <div class="login-card">
      <div class="logo-area">
        <el-icon class="logo-icon"><Platform /></el-icon>
        <span class="logo-text">MT5 Admin</span>
      </div>

      <div class="toggle-container">
        <span :class="['toggle-btn', { active: isLogin }]" @click="isLogin = true">登录</span>
        <span class="toggle-divider">/</span>
        <span :class="['toggle-btn', { active: !isLogin }]" @click="isLogin = false">注册</span>
      </div>

      <!-- 登录表单 -->
      <el-form
        v-if="isLogin"
        ref="loginFormRef"
        :model="loginForm"
        :rules="rules"
        class="auth-form"
        @keyup.enter="handleLogin"
      >
        <el-form-item prop="username">
          <el-input
            v-model="loginForm.username"
            placeholder="测试账号: admin"
            prefix-icon="User"
            size="large"
          />
        </el-form-item>
        <el-form-item prop="password">
          <el-input
            v-model="loginForm.password"
            type="password"
            placeholder="测试密码: 123456"
            prefix-icon="Lock"
            size="large"
            show-password
          />
        </el-form-item>
        <el-button
          type="primary"
          class="submit-btn"
          size="large"
          :loading="loading"
          @click="handleLogin"
        >
          登 录
        </el-button>
      </el-form>

      <!-- 注册表单 -->
      <el-form
        v-else
        ref="registerFormRef"
        :model="registerForm"
        :rules="rules"
        class="auth-form"
        @keyup.enter="handleRegister"
      >
        <el-form-item prop="username">
          <el-input
            v-model="registerForm.username"
            placeholder="设置管理员账号"
            prefix-icon="User"
            size="large"
          />
        </el-form-item>
        <el-form-item prop="password">
          <el-input
            v-model="registerForm.password"
            type="password"
            placeholder="设置密码"
            prefix-icon="Lock"
            size="large"
            show-password
          />
        </el-form-item>
        <el-button
          type="success"
          class="submit-btn register-btn"
          size="large"
          :loading="loading"
          @click="handleRegister"
        >
          注 册
        </el-button>
      </el-form>
      
      <div class="tips">
        <p>推荐使用 Chrome 或 Edge 浏览器</p>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, reactive } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import axios from 'axios'

const router = useRouter()
const isLogin = ref(true)
const loading = ref(false)
const loginFormRef = ref(null)
const registerFormRef = ref(null)

const loginForm = reactive({ username: '', password: '' })
const registerForm = reactive({ username: '', password: '' })

const rules = {
  username: [{ required: true, message: '账号不能为空', trigger: 'blur' }],
  password: [{ required: true, message: '密码不能为空', trigger: 'blur' }]
}

// 统一请求实例 (Login 页面为了避免还未拿到 token 报错，暂时直接用内部 axios)
const request = axios.create({ baseURL: '/api', timeout: 5000 })

const handleLogin = async () => {
  if (!loginFormRef.value) return
  await loginFormRef.value.validate(async (valid) => {
    if (valid) {
      loading.value = true
      try {
        const { data: res } = await request.post('/admin/login', loginForm)
        if (res.code === 200) {
          ElMessage.success('登录成功')
          localStorage.setItem('token', res.data.token)
          localStorage.setItem('username', res.data.username)
          router.push('/')
        } else {
          ElMessage.error(res.message || '登录失败')
        }
      } catch (error) {
        ElMessage.error('网络错误或服务器异常')
      } finally {
        loading.value = false
      }
    }
  })
}

const handleRegister = async () => {
  if (!registerFormRef.value) return
  await registerFormRef.value.validate(async (valid) => {
    if (valid) {
      loading.value = true
      try {
        const { data: res } = await request.post('/admin/register', registerForm)
        if (res.code === 200) {
          ElMessage.success('注册成功，请登录')
          isLogin.value = true
          loginForm.username = registerForm.username
          loginForm.password = registerForm.password
        } else {
          ElMessage.error(res.message || '注册失败')
        }
      } catch (error) {
        ElMessage.error('网络错误或服务器异常')
      } finally {
        loading.value = false
      }
    }
  })
}
</script>

<style scoped>
.login-container {
  min-height: 100vh;
  display: flex;
  align-items: center;
  justify-content: center;
  background: linear-gradient(135deg, #1d1e2c 0%, #303142 100%);
}

.login-card {
  width: 400px;
  background: rgba(255, 255, 255, 0.95);
  border-radius: 12px;
  padding: 40px;
  box-shadow: 0 8px 24px rgba(0, 0, 0, 0.2);
  backdrop-filter: blur(10px);
}

.logo-area {
  text-align: center;
  margin-bottom: 30px;
}

.logo-icon {
  font-size: 48px;
  color: #409eff;
  margin-bottom: 10px;
}

.logo-text {
  display: block;
  font-size: 24px;
  font-weight: 700;
  color: #303133;
  letter-spacing: 1px;
}

.toggle-container {
  text-align: center;
  margin-bottom: 30px;
  font-size: 16px;
}

.toggle-btn {
  cursor: pointer;
  color: #909399;
  transition: all 0.3s;
  font-weight: 500;
}

.toggle-btn:hover {
  color: #409eff;
}

.toggle-btn.active {
  color: #303133;
  font-size: 18px;
  font-weight: 600;
  border-bottom: 2px solid #409eff;
  padding-bottom: 2px;
}

.toggle-divider {
  margin: 0 15px;
  color: #dcdfe6;
}

.submit-btn {
  width: 100%;
  margin-top: 10px;
  border-radius: 6px;
  font-weight: 500;
}

.register-btn {
  background-color: #67c23a;
  border-color: #67c23a;
}

.register-btn:hover {
  background-color: #85ce61;
  border-color: #85ce61;
}

.tips {
  margin-top: 25px;
  text-align: center;
  color: #909399;
  font-size: 12px;
}
</style>
