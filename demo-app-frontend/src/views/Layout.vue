<template>
  <div class="main-container">
    <el-container>
      <el-header class="header">
        <div class="logo">Trae审批管理系统</div>
        <div class="user-info">
          <span>欢迎，{{ userInfo.realName }}</span>
          <el-button size="small" @click="logout">退出</el-button>
        </div>
      </el-header>

      <el-container>
        <el-aside width="200px" class="sidebar">
          <el-menu 
            :default-active="$route.path" 
            background-color="#304156" 
            text-color="#bfcbd9" 
            active-text-color="#409EFF"
            router
          >
            <el-menu-item index="/approval">
              <i class="el-icon-document"></i>
              <span slot="title">审批数据管理</span>
            </el-menu-item>
            <el-menu-item index="/flow">
              <i class="el-icon-share"></i>
              <span slot="title">审批流程图</span>
            </el-menu-item>
            <el-menu-item index="/limit">
              <i class="el-icon-money"></i>
              <span slot="title">限额检查</span>
            </el-menu-item>
            <el-menu-item index="/log">
              <i class="el-icon-time"></i>
              <span slot="title">审批日志</span>
            </el-menu-item>
            <el-menu-item index="/batch">
              <i class="el-icon-s-order"></i>
              <span slot="title">批量审批</span>
            </el-menu-item>
            <el-menu-item index="/group">
              <i class="el-icon-s-grid"></i>
              <span slot="title">分组管理</span>
            </el-menu-item>
          </el-menu>
        </el-aside>

        <el-main class="content">
          <router-view />
        </el-main>
      </el-container>
    </el-container>
  </div>
</template>

<script>
export default {
  name: 'Layout',
  data() {
    return {
      userInfo: JSON.parse(localStorage.getItem('userInfo') || '{}')
    }
  },
  methods: {
    logout() {
      localStorage.removeItem('token')
      localStorage.removeItem('userInfo')
      this.$router.push('/login')
    }
  }
}
</script>

<style scoped>
.main-container {
  min-height: 100vh;
}

.header {
  background: #fff;
  padding: 0 20px;
  height: 60px;
  display: flex;
  align-items: center;
  justify-content: space-between;
  box-shadow: 0 1px 4px rgba(0,0,0,0.1);
}

.logo {
  font-size: 20px;
  font-weight: bold;
  color: #409EFF;
}

.user-info {
  display: flex;
  align-items: center;
  gap: 15px;
}

.sidebar {
  background: #304156;
  min-height: calc(100vh - 60px);
}

.el-menu {
  border-right: none;
}

.content {
  padding: 20px;
  background: #f0f2f5;
  min-height: calc(100vh - 60px);
}
</style>
