<template>
  <div class="approval-flow">
    <el-card>
      <div slot="header" class="card-header">
        <span>审批流程图查询</span>
      </div>

      <el-form :inline="true">
        <el-form-item label="审批编号">
          <el-input v-model="query.tid" placeholder="请输入审批编号"></el-input>
        </el-form-item>
        <el-form-item label="最大层级">
          <el-input-number v-model="query.maxLevel" :min="1" :max="10"></el-input-number>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="queryFlow">查询</el-button>
        </el-form-item>
      </el-form>

      <div v-if="flowData.length > 0" class="flow-tree">
        <el-tree :data="flowData" :props="{ label: 'nodeName', children: 'children' }" default-expand-all>
          <span class="custom-tree-node" slot-scope="{ node, data }">
            <span>{{ data.nodeName }} ({{ data.nodeCode }})</span>
            <span>
              <el-tag :type="data.status === 'COMPLETED' ? 'success' : 'warning'" size="small" class="status-tag">
                {{ data.status === 'COMPLETED' ? '已完成' : '待处理' }}
              </el-tag>
              <span v-if="data.operator" style="margin-left: 10px; color: #909399;">{{ data.operator }}</span>
            </span>
          </span>
        </el-tree>
      </div>
      <el-empty v-else description="暂无流程数据"></el-empty>
    </el-card>
  </div>
</template>

<script>
export default {
  name: 'ApprovalFlow',
  data() {
    return {
      query: {
        tid: this.$route.query.tid || 1,
        maxLevel: 3
      },
      flowData: []
    }
  },
  created() {
    if (this.$route.query.tid) {
      this.queryFlow()
    }
  },
  methods: {
    queryFlow() {
      this.$http.get(`/api/flow/recursive/${this.query.tid}`, {
        params: { maxLevel: this.query.maxLevel }
      }).then(res => {
        this.flowData = res.data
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

.flow-tree {
  margin: 20px 0;
}

.custom-tree-node {
  flex: 1;
  display: flex;
  align-items: center;
  justify-content: space-between;
  font-size: 14px;
  padding-right: 8px;
}

.status-tag {
  margin-left: 10px;
}
</style>
