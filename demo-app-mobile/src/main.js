import Vue from 'vue'
import App from './App.vue'
import router from './router'
import {
  Button,
  Field,
  Form,
  Cell,
  CellGroup,
  NavBar,
  Tabbar,
  TabbarItem,
  List,
  Card,
  Tag,
  Dialog,
  Toast,
  PullRefresh,
  Popup,
  Picker,
  DatetimePicker,
  Empty,
  Divider,
  Loading,
  Checkbox,
  CheckboxGroup,
  SwipeCell,
  Radio,
  RadioGroup,
  DropdownMenu,
  DropdownItem,
  Icon
} from 'vant'
import 'vant/lib/index.css'
import axios from 'axios'

Vue.config.productionTip = false

Vue.use(Button)
Vue.use(Field)
Vue.use(Form)
Vue.use(Cell)
Vue.use(CellGroup)
Vue.use(NavBar)
Vue.use(Tabbar)
Vue.use(TabbarItem)
Vue.use(List)
Vue.use(Card)
Vue.use(Tag)
Vue.use(Dialog)
Vue.use(Toast)
Vue.use(PullRefresh)
Vue.use(Popup)
Vue.use(Picker)
Vue.use(DatetimePicker)
Vue.use(Empty)
Vue.use(Divider)
Vue.use(Loading)
Vue.use(Checkbox)
Vue.use(CheckboxGroup)
Vue.use(SwipeCell)
Vue.use(Radio)
Vue.use(RadioGroup)
Vue.use(DropdownMenu)
Vue.use(DropdownItem)
Vue.use(Icon)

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
      if (res.code === 401) {
        Toast.fail('登录已过期，请重新登录')
        localStorage.removeItem('token')
        localStorage.removeItem('userInfo')
        router.push('/login')
        return Promise.reject(new Error('登录已过期'))
      }
      Toast.fail(res.message || '请求失败')
      return Promise.reject(new Error(res.message || '请求失败'))
    }
    return res
  },
  error => {
    if (error.response) {
      const status = error.response.status
      const message = error.response.data?.message || '请求失败'
      
      if (status === 401) {
        Toast.fail('登录已过期，请重新登录')
        localStorage.removeItem('token')
        localStorage.removeItem('userInfo')
        router.push('/login')
      } else if (status === 403) {
        Toast.fail('没有权限访问该资源')
      } else if (status === 500) {
        Toast.fail('服务器错误：' + message)
      } else {
        Toast.fail(message)
      }
    } else if (error.message === 'Network Error') {
      Toast.fail('网络连接失败，请检查网络')
    } else {
      Toast.fail('请求失败：' + error.message)
    }
    return Promise.reject(error)
  }
)

Vue.prototype.$http = axios
Vue.prototype.$dialog = Dialog
Vue.prototype.$toast = Toast

router.beforeEach((to, from, next) => {
  const token = localStorage.getItem('token')
  const userInfo = localStorage.getItem('userInfo')
  
  if (to.path === '/login') {
    if (token && userInfo) {
      next('/approval-list')
    } else {
      next()
    }
    return
  }
  
  if (!token || !userInfo) {
    Toast('请先登录')
    next('/login')
    return
  }
  
  try {
    const tokenParts = token.split('.')
    if (tokenParts.length !== 3) {
      throw new Error('Invalid token format')
    }
    
    const base64Url = tokenParts[1]
    const base64 = base64Url.replace(/-/g, '+').replace(/_/g, '/')
    const jsonPayload = decodeURIComponent(
      atob(base64)
        .split('')
        .map(c => '%' + ('00' + c.charCodeAt(0).toString(16)).slice(-2))
        .join('')
    )
    
    const tokenData = JSON.parse(jsonPayload)
    
    if (!tokenData.exp) {
      throw new Error('Token has no exp field')
    }
    
    const expTime = tokenData.exp * 1000
    const currentTime = Date.now()
    
    if (expTime < currentTime) {
      Toast.fail('登录已过期，请重新登录')
      localStorage.removeItem('token')
      localStorage.removeItem('userInfo')
      next('/login')
      return
    }
  } catch (e) {
    localStorage.removeItem('token')
    localStorage.removeItem('userInfo')
    next('/login')
    return
  }
  
  next()
})

new Vue({
  router,
  render: h => h(App)
}).$mount('#app')
