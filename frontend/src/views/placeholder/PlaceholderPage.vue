<template>
  <div class="placeholder-page">
    <el-empty description="该模块正在开发中，敬请期待...">
      <el-button type="primary" @click="$router.push('/user/list')">返回用户列表</el-button>
    </el-empty>
  </div>
</template>

<script setup>
// 占位页面 - 用于未开发的菜单模块
</script>

<style scoped>
.placeholder-page {
  display: flex;
  justify-content: center;
  align-items: center;
  min-height: 60vh;
}
</style>
