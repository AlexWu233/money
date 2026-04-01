import Vue from 'vue'
import VueRouter from 'vue-router'
import Login from '@/views/Login.vue'
import Home from '@/views/Home.vue'
import ApprovalList from '@/views/ApprovalList.vue'
import ApprovalFlow from '@/views/ApprovalFlow.vue'
import LimitCheck from '@/views/LimitCheck.vue'
import ApprovalLog from '@/views/ApprovalLog.vue'
import More from '@/views/More.vue'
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
    component: Home,
    redirect: '/approval-list',
    children: [
      {
        path: 'approval-list',
        name: 'ApprovalList',
        component: ApprovalList,
        meta: { title: '审批数据' }
      },
      {
        path: 'approval-flow',
        name: 'ApprovalFlow',
        component: ApprovalFlow,
        meta: { title: '审批流程' }
      },
      {
        path: 'limit-check',
        name: 'LimitCheck',
        component: LimitCheck,
        meta: { title: '限额检查' }
      },
      {
        path: 'approval-log',
        name: 'ApprovalLog',
        component: ApprovalLog,
        meta: { title: '审批日志' }
      },
      {
        path: 'more',
        name: 'More',
        component: More,
        meta: { title: '更多' }
      },
      {
        path: 'batch-approval',
        name: 'BatchApproval',
        component: BatchApproval,
        meta: { title: '批量审批' }
      },
      {
        path: 'group-manage',
        name: 'GroupManage',
        component: GroupManage,
        meta: { title: '分组管理' }
      }
    ]
  }
]

const router = new VueRouter({
  mode: 'hash',
  base: process.env.BASE_URL,
  routes
})

export default router
