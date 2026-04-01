<template>
  <div class="login-container">
    <div class="login-header">
      <h1>Trae审批管理系统</h1>
      <p>移动端</p>
    </div>
    
    <div class="login-form">
      <div class="form-title">用户登录</div>
      
      <van-cell-group>
        <van-field
          v-model="loginForm.username"
          label="用户名"
          placeholder="请输入用户名"
          :error="!!errors.username"
        />
        <van-field
          v-model="loginForm.password"
          type="password"
          label="密码"
          placeholder="请输入密码"
          :error="!!errors.password"
        />
      </van-cell-group>
      
      <div class="login-button">
        <van-button 
          type="primary" 
          size="large" 
          :loading="loading"
          @click="handleLogin"
        >
          登录
        </van-button>
      </div>
      
      <div class="login-tip">
        <p>默认账号：admin / admin123</p>
      </div>
    </div>
  </div>
</template>

<script>
import { Toast } from 'vant'

export default {
  name: 'Login',
  data() {
    return {
      loading: false,
      loginForm: {
        username: 'admin',
        password: 'admin123'
      },
      errors: {
        username: '',
        password: ''
      }
    }
  },
  methods: {
    handleLogin() {
      this.errors = { username: '', password: '' }
      
      if (!this.loginForm.username) {
        this.errors.username = '请输入用户名'
        return
      }
      
      if (!this.loginForm.password) {
        this.errors.password = '请输入密码'
        return
      }
      
      this.loading = true
      this.$http.post('/api/auth/login', this.loginForm)
        .then(res => {
          localStorage.setItem('token', res.data.token)
          localStorage.setItem('userInfo', JSON.stringify({
            username: res.data.username,
            realName: res.data.realName
          }))
          Toast.success('登录成功')
          this.$router.push('/approval-list')
        })
        .finally(() => {
          this.loading = false
        })
    }
  }
}
</script>

<style scoped>
.login-container {
  min-height: 100vh;
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  padding: 60px 20px 20px;
}

.login-header {
  text-align: center;
  color: white;
  margin-bottom: 40px;
}

.login-header h1 {
  font-size: 28px;
  margin-bottom: 10px;
}

.login-header p {
  font-size: 14px;
  opacity: 0.9;
}

.login-form {
  background: white;
  border-radius: 12px;
  padding: 30px 20px;
  box-shadow: 0 4px 20px rgba(0, 0, 0, 0.1);
}

.form-title {
  font-size: 18px;
  font-weight: bold;
  text-align: center;
  margin-bottom: 20px;
  color: #333;
}

.login-button {
  margin-top: 30px;
}

.login-tip {
  margin-top: 20px;
  text-align: center;
  font-size: 12px;
  color: #999;
}
</style>
