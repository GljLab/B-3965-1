<template>
  <div class="layout">
    <!-- 左侧深色导航栏 -->
    <div class="sidebar-wrapper">
    <aside class="sidebar">
      <div class="logo">MT5 管理系统</div>
      <el-menu
        :default-active="activeMenu"
        :default-openeds="['user']"
        :unique-opened="false"
        router
        text-color="#bfcbd9"
        active-text-color="#ffffff"
      >
        <!-- 用户管理（默认展开） -->
        <el-sub-menu index="user">
          <template #title>
            <el-icon><User /></el-icon>
            <span>用户管理</span>
          </template>
          <el-menu-item index="/user/list">
            <el-icon><List /></el-icon>用户列表
          </el-menu-item>
          <el-menu-item index="/user/auth">
            <el-icon><Stamp /></el-icon>开户认证
          </el-menu-item>
          <el-menu-item index="/user/freeze">
            <el-icon><Lock /></el-icon>用户冻结
          </el-menu-item>
          <el-menu-item index="/user/bindcard">
            <el-icon><CreditCard /></el-icon>绑卡申请
          </el-menu-item>
          <el-menu-item index="/user/invite">
            <el-icon><Share /></el-icon>邀请记录
          </el-menu-item>
        </el-sub-menu>

        <!-- 财务管理 -->
        <el-sub-menu index="finance">
          <template #title>
            <el-icon><Money /></el-icon>
            <span>财务管理</span>
          </template>
          <el-menu-item index="/finance">财务总览</el-menu-item>
          <el-menu-item index="/finance/fund-flow">
            <el-icon><Tickets /></el-icon>资金流水
          </el-menu-item>
        </el-sub-menu>

        <!-- 交易管理 -->
        <el-sub-menu index="trade">
          <template #title>
            <el-icon><TrendCharts /></el-icon>
            <span>交易管理</span>
          </template>
          <el-menu-item index="/trade">交易总览</el-menu-item>
        </el-sub-menu>

        <!-- 代理管理 -->
        <el-sub-menu index="agent-mgmt">
          <template #title>
            <el-icon><Avatar /></el-icon>
            <span>代理管理</span>
          </template>
          <el-menu-item index="/agent">代理总览</el-menu-item>
        </el-sub-menu>

        <!-- 结算管理 -->
        <el-sub-menu index="settlement">
          <template #title>
            <el-icon><Wallet /></el-icon>
            <span>结算管理</span>
          </template>
          <el-menu-item index="/settlement">结算总览</el-menu-item>
        </el-sub-menu>

        <!-- 营销管理 -->
        <el-sub-menu index="marketing">
          <template #title>
            <el-icon><Promotion /></el-icon>
            <span>营销管理</span>
          </template>
          <el-menu-item index="/marketing">营销总览</el-menu-item>
        </el-sub-menu>

        <!-- Banner管理 -->
        <el-sub-menu index="banner">
          <template #title>
            <el-icon><Picture /></el-icon>
            <span>Banner管理</span>
          </template>
          <el-menu-item index="/banner">Banner总览</el-menu-item>
        </el-sub-menu>

        <!-- 菜单管理 -->
        <el-sub-menu index="menu-mgmt">
          <template #title>
            <el-icon><Menu /></el-icon>
            <span>菜单管理</span>
          </template>
          <el-menu-item index="/menu">菜单总览</el-menu-item>
        </el-sub-menu>

        <!-- 权限管控 -->
        <el-sub-menu index="permission">
          <template #title>
            <el-icon><Key /></el-icon>
            <span>权限管控</span>
          </template>
          <el-menu-item index="/permission">权限总览</el-menu-item>
        </el-sub-menu>

        <!-- 角色管理 -->
        <el-sub-menu index="role">
          <template #title>
            <el-icon><UserFilled /></el-icon>
            <span>角色管理</span>
          </template>
          <el-menu-item index="/role">角色总览</el-menu-item>
        </el-sub-menu>

        <!-- 系统配置 -->
        <el-sub-menu index="system">
          <template #title>
            <el-icon><Setting /></el-icon>
            <span>系统配置</span>
          </template>
          <el-menu-item index="/system">系统总览</el-menu-item>
        </el-sub-menu>
      </el-menu>
    </aside>
    </div>

    <!-- 右侧内容区 -->
    <div class="main-container">
      <header class="header">
        <span class="page-title">{{ currentTitle }}</span>
        <el-dropdown trigger="click" @command="handleCommand">
          <span class="user-dropdown">
            <el-icon><UserFilled /></el-icon>
            {{ displayName }}
            <el-icon class="el-icon--right"><ArrowDown /></el-icon>
          </span>
          <template #dropdown>
            <el-dropdown-menu>
              <el-dropdown-item command="logout">
                <el-icon><SwitchButton /></el-icon>退出登录
              </el-dropdown-item>
            </el-dropdown-menu>
          </template>
        </el-dropdown>
      </header>
      <main class="content">
        <router-view />
      </main>
    </div>
  </div>
</template>

<script setup>
import { computed } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { ElMessageBox, ElMessage } from 'element-plus'

const route = useRoute()
const router = useRouter()

// 当前激活的菜单项
const activeMenu = computed(() => route.path)

// 当前页面标题
const currentTitle = computed(() => route.meta.title || 'MT5 管理系统')

// 显示用户名
const displayName = computed(() => localStorage.getItem('username') || '管理员')

// 下拉菜单命令
function handleCommand(command) {
  if (command === 'logout') {
    ElMessageBox.confirm('确定要退出登录吗？', '退出确认', {
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      type: 'warning'
    }).then(() => {
      localStorage.removeItem('token')
      localStorage.removeItem('username')
      ElMessage.success('已退出登录')
      router.push('/login')
    }).catch(() => {})
  }
}
</script>

<style scoped>
.layout {
  display: flex;
  height: 100vh;
  overflow: hidden;
}
.sidebar-wrapper {
  flex-shrink: 0;
}
.user-dropdown {
  display: flex;
  align-items: center;
  gap: 6px;
  cursor: pointer;
  color: #606266;
  font-size: 13px;
  padding: 4px 10px;
  border-radius: 4px;
  transition: background 0.2s;
}
.user-dropdown:hover {
  background: #f0f2f5;
}
</style>
