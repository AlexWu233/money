<template>
  <div class="approval-log">
    <el-card>
      <div slot="header" class="card-header">
        <span>审批日志查询</span>
      </div>

      <el-form :inline="true">
        <el-form-item label="审批编号">
          <el-input v-model="query.tid" placeholder="请输入审批编号"></el-input>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="queryLog">查询</el-button>
        </el-form-item>
      </el-form>

      <el-timeline v-if="logData.length > 0">
        <el-timeline-item v-for="(log, index) in logData" :key="log.id"
          :type="index === 0 ? 'primary' : ''"
          :timestamp="log.operationTime">
          <h4>{{ log.operation }}</h4>
          <p>操作人：{{ log.operator }}</p>
          <p>备注：{{ log.remark }}</p>
        </el-timeline-item>
      </el-timeline>
      <el-empty v-else description="暂无日志数据"></el-empty>
    </el-card>
  </div>
</template>

<script>
export default {
  name: 'ApprovalLog',
  data() {
    return {
      query: {
        tid: this.$route.query.tid || 1
      },
      logData: []
    }
  },
  created() {
    if (this.$route.query.tid) {
      this.queryLog()
    }
  },
  methods: {
    queryLog() {
      this.$http.get(`/api/log/${this.query.tid}`)
        .then(res => {
          this.logData = res.data
        })
    }
  }
}
</script>

<style scoped>
.card-header {
  font-size: 16px;
  font-weight: bold;
}
</style>
