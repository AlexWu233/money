<template>
  <div class="limit-check">
    <van-nav-bar title="限额检查" fixed placeholder />
    
    <div class="check-form">
      <van-field
        v-model="checkForm.amount"
        label="金额"
        type="number"
        placeholder="请输入金额"
        :rules="[{ required: true, message: '请输入金额' }]"
      >
        <template #right-icon>
          <span class="unit">元</span>
        </template>
      </van-field>
      
      <van-field
        v-model="checkForm.type"
        label="类型"
        readonly
        placeholder="请选择类型"
        @click="showTypePicker = true"
      />
      
      <van-field
        v-model="checkForm.applicant"
        label="申请人"
        placeholder="请输入申请人"
      />
      
      <van-field
        v-model="checkForm.level"
        label="审批层级"
        readonly
        placeholder="请选择审批层级"
        @click="showLevelPicker = true"
      />
      
      <div class="check-button">
        <van-button type="primary" block round @click="doCheck" :loading="checking">
          检查限额
        </van-button>
      </div>
    </div>

    <van-popup v-model:show="showTypePicker" position="bottom">
      <van-picker
        :columns="typeColumns"
        @confirm="onTypeConfirm"
        @cancel="showTypePicker = false"
      />
    </van-popup>

    <van-popup v-model:show="showLevelPicker" position="bottom">
      <van-picker
        :columns="levelColumns"
        @confirm="onLevelConfirm"
        @cancel="showLevelPicker = false"
      />
    </van-popup>

    <van-dialog
      v-model:show="showResult"
      :title="checkResult.passed ? '检查通过' : '超出限额'"
      :message="checkResult.message"
      :confirm-button-color="checkResult.passed ? '#07c160' : '#ee0a24'"
    >
      <div class="result-detail" v-if="checkResult.limit">
        <van-cell-group>
          <van-cell title="当前限额" :value="'¥' + checkResult.limit" />
          <van-cell title="申请金额" :value="'¥' + checkResult.amount" />
          <van-cell title="剩余额度" :value="'¥' + checkResult.remaining" />
        </van-cell-group>
      </div>
    </van-dialog>
  </div>
</template>

<script>
export default {
  name: 'LimitCheck',
  data() {
    return {
      checkForm: {
        amount: '',
        type: '',
        applicant: '',
        level: ''
      },
      checking: false,
      showTypePicker: false,
      showLevelPicker: false,
      showResult: false,
      checkResult: {
        passed: false,
        message: '',
        limit: 0,
        amount: 0,
        remaining: 0
      },
      typeColumns: ['采购', '报销', '借款', '合同', '其他'],
      levelColumns: ['1', '2', '3']
    }
  },
  methods: {
    onTypeConfirm(value) {
      this.checkForm.type = value
      this.showTypePicker = false
    },
    onLevelConfirm(value) {
      this.checkForm.level = value
      this.showLevelPicker = false
    },
    doCheck() {
      if (!this.checkForm.amount) {
        this.$toast.fail('请输入金额')
        return
      }
      
      this.checking = true
      this.$http.post('/api/limit/check', {
        amount: parseFloat(this.checkForm.amount),
        type: this.checkForm.type,
        applicant: this.checkForm.applicant,
        level: this.checkForm.level ? parseInt(this.checkForm.level) : 1
      }).then(res => {
        if (res.code === 200) {
          this.checkResult = {
            passed: res.data.passed,
            message: res.data.message,
            limit: res.data.limit,
            amount: res.data.amount,
            remaining: res.data.remaining
          }
          this.showResult = true
        } else {
          this.$toast.fail(res.message || '检查失败')
        }
      }).catch(() => {
        this.$toast.fail('网络错误')
      }).finally(() => {
        this.checking = false
      })
    }
  }
}
</script>

<style scoped>
.limit-check {
  min-height: 100vh;
  background-color: #f5f5f5;
}
.check-form {
  padding: 16px;
}
.unit {
  color: #666;
  font-size: 14px;
}
.check-button {
  margin-top: 24px;
  padding: 0 16px;
}
.result-detail {
  padding: 16px 0;
}
</style>
