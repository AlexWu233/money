<template>
  <div class="limit-check">
    <el-card>
      <div slot="header" class="card-header">
        <span>限额检查</span>
      </div>

      <el-form :model="form" label-width="120px" style="max-width: 500px;">
        <el-form-item label="限额类型">
          <el-select v-model="form.limitType" placeholder="请选择">
            <el-option label="日限额" value="DAILY"></el-option>
            <el-option label="单笔限额" value="SINGLE"></el-option>
            <el-option label="月限额" value="MONTHLY"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="限额编码">
          <el-select v-model="form.limitCode" placeholder="请选择">
            <el-option label="日交易限额" value="DAILY_TRADE"></el-option>
            <el-option label="单笔交易限额" value="SINGLE_TRADE"></el-option>
            <el-option label="月交易限额" value="MONTHLY_TRADE"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="交易金额">
          <el-input-number v-model="form.tradeAmount" :min="0" :precision="2" style="width: 100%;"></el-input-number>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="checkLimit">检查限额</el-button>
        </el-form-item>
      </el-form>

      <div v-if="result" style="margin-top: 30px;">
        <el-divider></el-divider>
        <el-descriptions title="检查结果" :column="2" border>
          <el-descriptions-item label="检查结果">
            <el-tag :type="result.pass ? 'success' : 'danger'" size="medium">
              {{ result.pass ? '通过' : '不通过' }}
            </el-tag>
          </el-descriptions-item>
          <el-descriptions-item label="检查消息">{{ result.message }}</el-descriptions-item>
          <el-descriptions-item label="限额金额">{{ formatAmount(result.limitAmount) }}</el-descriptions-item>
          <el-descriptions-item label="已用金额">{{ formatAmount(result.usedAmount) }}</el-descriptions-item>
          <el-descriptions-item label="可用金额">{{ formatAmount(result.availableAmount) }}</el-descriptions-item>
          <el-descriptions-item label="交易金额">{{ formatAmount(result.tradeAmount) }}</el-descriptions-item>
        </el-descriptions>
      </div>
    </el-card>
  </div>
</template>

<script>
export default {
  name: 'LimitCheck',
  data() {
    return {
      form: {
        limitType: 'SINGLE',
        limitCode: 'SINGLE_TRADE',
        tradeAmount: 100000
      },
      result: null
    }
  },
  methods: {
    checkLimit() {
      this.$http.post('/api/limit/check', this.form)
        .then(res => {
          this.result = res.data
        })
    },
    formatAmount(amount) {
      if (!amount) return '-'
      return '¥' + parseFloat(amount).toLocaleString('zh-CN', { minimumFractionDigits: 2 })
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
