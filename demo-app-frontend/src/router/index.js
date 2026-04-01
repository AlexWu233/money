import Vue from 'vue'
import VueRouter from 'vue-router'
import Login from '@/views/Login.vue'
import Layout from '@/views/Layout.vue'
import ApprovalData from '@/views/ApprovalData.vue'
import ApprovalFlow from '@/views/ApprovalFlow.vue'
import LimitCheck from '@/views/LimitCheck.vue'
import ApprovalLog from '@/views/ApprovalLog.vue'
import BatchApproval from '@/views/BatchApproval.vue'
import GroupManage from '@/views/GroupManage.vue'

Vue.use(VueRouter)

const routes = [
  {
    path: '/login',
    name: 'Login',
    component: Login
  },
  {
    path: '/',
    component: Layout,
    redirect: '/approval',
    children: [
      {
        path: 'approval',
        name: 'ApprovalData',
        component: ApprovalData,
        meta: { title: '审批数据管理' }
      },
      {
        path: 'flow',
        name: 'ApprovalFlow',
        component: ApprovalFlow,
        meta: { title: '审批流程图' }
      },
      {
        path: 'limit',
        name: 'LimitCheck',
        component: LimitCheck,
        meta: { title: '限额检查' }
      },
      {
        path: 'log',
        name: 'ApprovalLog',
        component: ApprovalLog,
        meta: { title: '审批日志' }
      },
      {
        path: 'batch',
        name: 'BatchApproval',
        component: BatchApproval,
        meta: { title: '批量审批' }
      },
      {
        path: 'group',
        name: 'GroupManage',
        component: GroupManage,
        meta: { title: '分组管理' }
      }
    ]
  }
]

const router = new VueRouter({
  mode: 'history',
  base: process.env.BASE_URL,
  routes
})

router.beforeEach((to, from, next) => {
  const token = localStorage.getItem('token')
  if (to.path !== '/login' && !token) {
    next('/login')
  } else {
    next()
  }
})

export default router
