import Vue from 'vue'
import App from './App.vue'
import router from './router'
import ElementUI from 'element-ui'
import 'element-ui/lib/theme-chalk/index.css'
import axios from 'axios'

Vue.config.productionTip = false

Vue.use(ElementUI)

// 配置axios
axios.defaults.baseURL = process.env.VUE_APP_BASE_API || ''
axios.interceptors.request.use(
  config => {
    const token = localStorage.getItem('token')
    if (token) {
      config.headers['Authorization'] = 'Bearer ' + token
    }
    return config
  },
  error => {
    return Promise.reject(error)
  }
)

axios.interceptors.response.use(
  response => {
    const res = response.data
    if (res.code !== 200) {
      // 处理401未授权（token过期或无效）
      if (res.code === 401) {
        ElementUI.Message.error('登录已过期，请重新登录')
        localStorage.removeItem('token')
        localStorage.removeItem('userInfo')
        router.push('/login')
        return Promise.reject(new Error('登录已过期'))
      }
      ElementUI.Message.error(res.message || '请求失败')
      return Promise.reject(new Error(res.message || '请求失败'))
    }
    return res
  },
  error => {
    // 处理HTTP错误状态
    if (error.response) {
      const status = error.response.status
      const message = error.response.data?.message || '请求失败'
      
      if (status === 401) {
        ElementUI.Message.error('登录已过期，请重新登录')
        localStorage.removeItem('token')
        localStorage.removeItem('userInfo')
        router.push('/login')
      } else if (status === 403) {
        ElementUI.Message.error('没有权限访问该资源')
      } else if (status === 500) {
        ElementUI.Message.error('服务器错误：' + message)
      } else {
        ElementUI.Message.error(message)
      }
    } else if (error.message === 'Network Error') {
      ElementUI.Message.error('网络连接失败，请检查网络')
    } else {
      ElementUI.Message.error('请求失败：' + error.message)
    }
    return Promise.reject(error)
  }
)

Vue.prototype.$http = axios

// 全局路由守卫 - 检查token和session状态
router.beforeEach((to, from, next) => {
  const token = localStorage.getItem('token')
  const userInfo = localStorage.getItem('userInfo')
  
  // 如果是访问登录页
  if (to.path === '/login') {
    // 如果已经有token，直接跳转到首页
    if (token && userInfo) {
      next('/approval')
    } else {
      next()
    }
    return
  }
  
  // 访问其他页面需要验证token
  if (!token || !userInfo) {
    ElementUI.Message.warning('请先登录')
    next('/login')
    return
  }
  
  // 可选：验证token是否过期（前端简单检查）
  try {
    // 检查token格式是否正确（JWT应该有3部分）
    const tokenParts = token.split('.')
    if (tokenParts.length !== 3) {
      throw new Error('Invalid token format')
    }
    
    // 解码payload（处理Base64Url编码）
    const base64Url = tokenParts[1]
    const base64 = base64Url.replace(/-/g, '+').replace(/_/g, '/')
    const jsonPayload = decodeURIComponent(
      atob(base64)
        .split('')
        .map(c => '%' + ('00' + c.charCodeAt(0).toString(16)).slice(-2))
        .join('')
    )
    
    const tokenData = JSON.parse(jsonPayload)
    
    // 检查是否有exp字段
    if (!tokenData.exp) {
      throw new Error('Token has no exp field')
    }
    
    const expTime = tokenData.exp * 1000
    const currentTime = Date.now()
    
    // 如果token将在5分钟内过期，提示用户
    if (expTime - currentTime < 5 * 60 * 1000 && expTime > currentTime) {
      console.log('Token即将过期')
    }
    
    // 如果token已过期
    if (expTime < currentTime) {
      ElementUI.Message.error('登录已过期，请重新登录')
      localStorage.removeItem('token')
      localStorage.removeItem('userInfo')
      next('/login')
      return
    }
  } catch (e) {
    // token格式错误或解析失败
    console.error('Token解析错误:', e.message)
    localStorage.removeItem('token')
    localStorage.removeItem('userInfo')
    next('/login')
    return
  }
  
  next()
})

// 全局错误处理
Vue.config.errorHandler = function(err, vm, info) {
  console.error('Vue Error:', err, info)
  if (err.message && err.message.includes('401')) {
    ElementUI.Message.error('登录状态已失效，请重新登录')
    localStorage.removeItem('token')
    localStorage.removeItem('userInfo')
    router.push('/login')
  }
}

new Vue({
  router,
  render: h => h(App)
}).$mount('#app')
