<template>
  <div class="more">
    <van-nav-bar title="更多" fixed placeholder />
    
    <div class="more-content">
      <van-cell-group>
        <van-cell title="批量审批" is-link to="/batch-approval">
          <template #icon>
            <van-icon name="records" class="cell-icon" color="#1989fa" />
          </template>
        </van-cell>
        <van-cell title="分组管理" is-link to="/group-manage">
          <template #icon>
            <van-icon name="cluster-o" class="cell-icon" color="#07c160" />
          </template>
        </van-cell>
      </van-cell-group>

      <van-cell-group class="logout-group">
        <van-cell title="退出登录" is-link @click="logout">
          <template #icon>
            <van-icon name="logout" class="cell-icon" color="#ee0a24" />
          </template>
        </van-cell>
      </van-cell-group>
    </div>
  </div>
</template>

<script>
export default {
  name: 'More',
  methods: {
    logout() {
      this.$dialog.confirm({
        title: '确认退出',
        message: '确定要退出登录吗？'
      }).then(() => {
        localStorage.removeItem('token')
        this.$router.replace('/login')
      }).catch(() => {})
    }
  }
}
</script>

<style scoped>
.more {
  min-height: 100vh;
  background-color: #f5f5f5;
}
.more-content {
  padding-top: 16px;
}
.cell-icon {
  font-size: 20px;
  margin-right: 8px;
}
.logout-group {
  margin-top: 16px;
}
</style>
