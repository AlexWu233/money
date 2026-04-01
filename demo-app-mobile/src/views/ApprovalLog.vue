<template>
  <div class="approval-log">
    <van-nav-bar title="审批日志" fixed placeholder />
    
    <van-pull-refresh v-model="refreshing" @refresh="onRefresh">
      <van-list
        v-model="loading"
        :finished="finished"
        finished-text="没有更多了"
        @load="onLoad"
      >
        <van-cell-group v-for="log in logList" :key="log.id" class="log-group">
          <van-cell>
            <template #title>
              <div class="log-header">
                <span class="log-action" :class="getActionClass(log.action)">{{ getActionText(log.action) }}</span>
                <span class="log-time">{{ formatTime(log.createTime) }}</span>
              </div>
            </template>
          </van-cell>
          <van-cell title="审批ID" :value="log.approvalId" />
          <van-cell title="操作人" :value="log.operator" />
          <van-cell title="操作前状态" :value="getStatusText(log.beforeStatus)" />
          <van-cell title="操作后状态" :value="getStatusText(log.afterStatus)" />
          <van-cell title="备注" :label="log.comment || '无'" />
        </van-cell-group>
      </van-list>
    </van-pull-refresh>

    <div class="empty-state" v-if="logList.length === 0 && !loading">
      <van-empty description="暂无日志数据" />
    </div>
  </div>
</template>

<script>
export default {
  name: 'ApprovalLog',
  data() {
    return {
      logList: [],
      loading: false,
      finished: false,
      refreshing: false,
      current: 1,
      size: 10
    }
  },
  created() {
    this.fetchLogs()
  },
  methods: {
    onLoad() {
      this.fetchLogs()
    },
    onRefresh() {
      this.current = 1
      this.logList = []
      this.finished = false
      this.fetchLogs()
    },
    fetchLogs() {
      this.loading = true
      // 使用默认tid=1获取日志数据，实际应用中应该从审批列表选择
      this.$http.get('/api/log/1')
        .then(res => {
          if (res.code === 200) {
            const records = res.data || []
            if (this.refreshing) {
              this.logList = records
              this.refreshing = false
            } else {
              this.logList.push(...records)
            }
            this.loading = false
            this.finished = true
          } else {
            this.$toast.fail(res.message || '获取日志失败')
            this.loading = false
            this.refreshing = false
          }
        }).catch(() => {
          this.$toast.fail('网络错误')
          this.loading = false
          this.refreshing = false
        })
    },
    getActionClass(action) {
      const map = {
        'SUBMIT': 'action-submit',
        'APPROVE': 'action-approve',
        'REJECT': 'action-reject',
        'RETURN': 'action-return',
        'BATCH_APPROVE': 'action-approve',
        'BATCH_REJECT': 'action-reject'
      }
      return map[action] || ''
    },
    getActionText(action) {
      const map = {
        'SUBMIT': '提交',
        'APPROVE': '通过',
        'REJECT': '拒绝',
        'RETURN': '退回',
        'BATCH_APPROVE': '批量通过',
        'BATCH_REJECT': '批量拒绝'
      }
      return map[action] || action
    },
    getStatusText(status) {
      const map = {
        'PENDING': '待审批',
        'APPROVED': '已通过',
        'REJECTED': '已拒绝',
        'RETURNED': '已退回'
      }
      return map[status] || status
    },
    formatTime(time) {
      if (!time) return '-'
      return time.replace('T', ' ')
    }
  }
}
</script>

<style scoped>
.approval-log {
  min-height: 100vh;
  background-color: #f5f5f5;
}
.log-group {
  margin-bottom: 12px;
}
.log-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  width: 100%;
}
.log-action {
  font-size: 14px;
  font-weight: bold;
  padding: 2px 8px;
  border-radius: 4px;
}
.action-submit {
  color: #1989fa;
  background-color: #e6f2ff;
}
.action-approve {
  color: #07c160;
  background-color: #e6f7ed;
}
.action-reject {
  color: #ee0a24;
  background-color: #ffe6e8;
}
.action-return {
  color: #ff976a;
  background-color: #fff2e8;
}
.log-time {
  font-size: 12px;
  color: #999;
}
.empty-state {
  padding-top: 100px;
}
</style>
