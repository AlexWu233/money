<template>
  <div class="home">
    <router-view />
    <van-tabbar v-model="active" route>
      <van-tabbar-item icon="records-o" to="/approval-list">审批数据</van-tabbar-item>
      <van-tabbar-item icon="cluster-o" to="/approval-flow">流程图</van-tabbar-item>
      <van-tabbar-item icon="shield-o" to="/limit-check">限额检查</van-tabbar-item>
      <van-tabbar-item icon="description" to="/approval-log">审批日志</van-tabbar-item>
      <van-tabbar-item icon="apps-o" to="/more">更多</van-tabbar-item>
    </van-tabbar>
  </div>
</template>

<script>
export default {
  name: 'Home',
  data() {
    return {
      active: 0
    }
  }
}
</script>

<style scoped>
.home {
  min-height: 100vh;
  background-color: #f5f5f5;
  padding-bottom: 50px;
}
</style>
