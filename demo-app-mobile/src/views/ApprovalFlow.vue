<template>
  <div class="approval-flow">
    <van-nav-bar title="审批流程图" fixed placeholder />
    
    <div class="flow-container">
      <div class="flow-node" v-for="(node, index) in flowData" :key="node.id">
        <div class="node-card" :class="getNodeClass(node)">
          <div class="node-header">
            <span class="node-level">{{ getLevelName(node.level) }}</span>
            <van-tag :type="getStatusType(node.status)">{{ getStatusText(node.status) }}</van-tag>
          </div>
          <div class="node-body">
            <div class="node-name">{{ node.name }}</div>
            <div class="node-handler" v-if="node.handler">处理人: {{ node.handler }}</div>
            <div class="node-time" v-if="node.handleTime">{{ formatTime(node.handleTime) }}</div>
          </div>
        </div>
        <div class="node-arrow" v-if="index < flowData.length - 1">
          <van-icon name="arrow-down" size="24" color="#999" />
        </div>
      </div>
    </div>

    <div class="empty-state" v-if="flowData.length === 0 && !loading">
      <van-empty description="暂无流程数据" />
    </div>

    <van-loading v-if="loading" class="loading" size="24px" vertical>加载中...</van-loading>
  </div>
</template>

<script>
export default {
  name: 'ApprovalFlow',
  data() {
    return {
      flowData: [],
      loading: false
    }
  },
  created() {
    this.fetchFlowData()
  },
  methods: {
    fetchFlowData() {
      this.loading = true
      // 使用默认tid=1获取流程数据，实际应用中应该从审批列表选择
      this.$http.get('/api/flow/1')
        .then(res => {
          if (res.code === 200) {
            this.flowData = this.flattenFlow(res.data)
          } else {
            this.$toast.fail(res.message || '获取流程数据失败')
          }
        })
        .catch(() => {
          this.$toast.fail('网络错误')
        })
        .finally(() => {
          this.loading = false
        })
    },
    flattenFlow(node, result = []) {
      if (!node) return result
      result.push({
        id: node.id,
        name: node.name,
        level: node.level,
        status: node.status,
        handler: node.handler,
        handleTime: node.handleTime
      })
      if (node.children && node.children.length > 0) {
        node.children.forEach(child => this.flattenFlow(child, result))
      }
      return result
    },
    getLevelName(level) {
      const map = {
        1: '第一层',
        2: '第二层',
        3: '第三层'
      }
      return map[level] || `第${level}层`
    },
    getStatusType(status) {
      const map = {
        'PENDING': 'warning',
        'APPROVED': 'success',
        'REJECTED': 'danger',
        'PROCESSING': 'primary'
      }
      return map[status] || 'default'
    },
    getStatusText(status) {
      const map = {
        'PENDING': '待处理',
        'APPROVED': '已通过',
        'REJECTED': '已拒绝',
        'PROCESSING': '处理中'
      }
      return map[status] || status
    },
    getNodeClass(node) {
      return {
        'node-pending': node.status === 'PENDING',
        'node-approved': node.status === 'APPROVED',
        'node-rejected': node.status === 'REJECTED',
        'node-processing': node.status === 'PROCESSING'
      }
    },
    formatTime(time) {
      if (!time) return ''
      return time.replace('T', ' ')
    }
  }
}
</script>

<style scoped>
.approval-flow {
  min-height: 100vh;
  background-color: #f5f5f5;
}
.flow-container {
  padding: 16px;
}
.flow-node {
  display: flex;
  flex-direction: column;
  align-items: center;
}
.node-card {
  width: 100%;
  background: white;
  border-radius: 8px;
  padding: 16px;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.06);
  border-left: 4px solid #999;
}
.node-pending {
  border-left-color: #ff976a;
}
.node-approved {
  border-left-color: #07c160;
}
.node-rejected {
  border-left-color: #ee0a24;
}
.node-processing {
  border-left-color: #1989fa;
}
.node-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 12px;
}
.node-level {
  font-size: 14px;
  color: #666;
  font-weight: 500;
}
.node-body {
  display: flex;
  flex-direction: column;
  gap: 8px;
}
.node-name {
  font-size: 16px;
  font-weight: bold;
  color: #333;
}
.node-handler {
  font-size: 14px;
  color: #666;
}
.node-time {
  font-size: 12px;
  color: #999;
}
.node-arrow {
  padding: 12px 0;
}
.empty-state {
  padding-top: 100px;
}
.loading {
  padding-top: 100px;
}
</style>
