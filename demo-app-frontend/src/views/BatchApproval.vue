<template>
  <div class="batch-approval">
    <el-card>
      <div slot="header" class="card-header">
        <span>批量审批</span>
      </div>

      <el-form :model="form" label-width="120px">
        <el-form-item label="审批编号列表">
          <el-select v-model="form.tidList" multiple filterable placeholder="请选择要审批的记录" style="width: 100%;">
            <el-option v-for="item in options" :key="item.tid" :label="item.id + ' - ' + item.counterparty" :value="item.tid"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="操作类型">
          <el-radio-group v-model="form.operation">
            <el-radio label="APPROVE">审批通过</el-radio>
            <el-radio label="REJECT">审批拒绝</el-radio>
          </el-radio-group>
        </el-form-item>
        <el-form-item label="备注">
          <el-input v-model="form.remark" type="textarea" rows="3"></el-input>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="submitBatch">提交批量审批</el-button>
        </el-form-item>
      </el-form>

      <div v-if="result" style="margin-top: 30px;">
        <el-divider></el-divider>
        <el-descriptions title="批量审批结果" :column="3" border>
          <el-descriptions-item label="总数">{{ result.totalCount }}</el-descriptions-item>
          <el-descriptions-item label="成功数">
            <span style="color: #67C23A;">{{ result.successCount }}</span>
          </el-descriptions-item>
          <el-descriptions-item label="失败数">
            <span style="color: #F56C6C;">{{ result.failCount }}</span>
          </el-descriptions-item>
        </el-descriptions>
        <el-table :data="result.results" border style="margin-top: 20px;">
          <el-table-column prop="tid" label="审批编号"></el-table-column>
          <el-table-column prop="success" label="状态">
            <template slot-scope="scope">
              <el-tag :type="scope.row.success ? 'success' : 'danger'" size="small">
                {{ scope.row.success ? '成功' : '失败' }}
              </el-tag>
            </template>
          </el-table-column>
          <el-table-column prop="message" label="消息"></el-table-column>
        </el-table>
      </div>
    </el-card>
  </div>
</template>

<script>
export default {
  name: 'BatchApproval',
  data() {
    return {
      form: {
        tidList: [],
        operation: 'APPROVE',
        remark: ''
      },
      options: [],
      result: null
    }
  },
  created() {
    this.loadOptions()
  },
  methods: {
    loadOptions() {
      this.$http.get('/api/approval/list', { params: { current: 1, size: 100 } })
        .then(res => {
          this.options = res.data.records
        })
    },
    submitBatch() {
      if (this.form.tidList.length === 0) {
        this.$message.warning('请选择要审批的记录')
        return
      }
      const data = {
        ...this.form,
        operator: JSON.parse(localStorage.getItem('userInfo')).username
      }
      this.$http.post('/api/batch/approve', data)
        .then(res => {
          this.result = res.data
          this.$message.success('批量审批提交成功')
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
