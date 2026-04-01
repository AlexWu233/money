<template>
  <div class="approval-list">
    <van-nav-bar title="审批数据" fixed placeholder />
    
    <van-pull-refresh v-model="refreshing" @refresh="onRefresh">
      <van-list
        v-model="loading"
        :finished="finished"
        finished-text="没有更多了"
        @load="onLoad"
      >
        <van-card
          v-for="item in list"
          :key="item.id"
          :title="item.name"
          :desc="item.description || '暂无描述'"
        >
          <template #tags>
            <van-tag :type="getStatusType(item.status)" class="status-tag">
              {{ getStatusText(item.status) }}
            </van-tag>
            <van-tag type="primary" plain class="type-tag">{{ item.type }}</van-tag>
          </template>
          <template #price>
            <span class="amount">¥{{ item.amount?.toFixed(2) || '0.00' }}</span>
          </template>
          <template #num>
            <span class="time">{{ formatTime(item.createTime) }}</span>
          </template>
          <template #footer>
            <van-button size="mini" type="primary" @click="viewDetail(item)">查看</van-button>
            <van-button size="mini" type="warning" @click="approve(item)" v-if="item.status === 'PENDING'">审批</van-button>
          </template>
        </van-card>
      </van-list>
    </van-pull-refresh>

    <van-popup v-model:show="showDetail" position="bottom" round :style="{ height: '70%' }">
      <van-nav-bar title="审批详情" left-arrow @click-left="showDetail = false" />
      <div class="detail-content" v-if="currentItem">
        <van-cell-group>
          <van-cell title="ID" :value="currentItem.id" />
          <van-cell title="名称" :value="currentItem.name" />
          <van-cell title="类型" :value="currentItem.type" />
          <van-cell title="金额" :value="'¥' + (currentItem.amount?.toFixed(2) || '0.00')" />
          <van-cell title="状态">
            <template #value>
              <van-tag :type="getStatusType(currentItem.status)">{{ getStatusText(currentItem.status) }}</van-tag>
            </template>
          </van-cell>
          <van-cell title="申请人" :value="currentItem.applicant" />
          <van-cell title="审批人" :value="currentItem.approver" />
          <van-cell title="描述" :label="currentItem.description || '暂无描述'" />
          <van-cell title="创建时间" :value="formatTime(currentItem.createTime)" />
          <van-cell title="更新时间" :value="formatTime(currentItem.updateTime)" />
        </van-cell-group>
      </div>
    </van-popup>

    <van-dialog
      v-model:show="showApproveDialog"
      title="审批操作"
      show-cancel-button
      @confirm="confirmApprove"
    >
      <van-radio-group v-model="approveAction" direction="horizontal" class="approve-radio">
        <van-radio name="APPROVED">通过</van-radio>
        <van-radio name="REJECTED">拒绝</van-radio>
      </van-radio-group>
      <van-field
        v-model="approveComment"
        label="备注"
        type="textarea"
        placeholder="请输入审批备注"
        rows="3"
      />
    </van-dialog>
  </div>
</template>

<script>
export default {
  name: 'ApprovalList',
  data() {
    return {
      list: [],
      loading: false,
      finished: false,
      refreshing: false,
      current: 1,
      size: 10,
      showDetail: false,
      currentItem: null,
      showApproveDialog: false,
      approveAction: 'APPROVED',
      approveComment: ''
    }
  },
  methods: {
    onLoad() {
      this.fetchData()
    },
    onRefresh() {
      this.current = 1
      this.list = []
      this.finished = false
      this.fetchData()
    },
    fetchData() {
      this.$http.get('/api/approval/list', {
        params: {
          current: this.current,
          size: this.size
        }
      }).then(res => {
        if (res.code === 200) {
          const records = res.data.records || []
          if (this.refreshing) {
            this.list = records
            this.refreshing = false
          } else {
            this.list.push(...records)
          }
          this.current++
          this.loading = false
          if (records.length < this.size) {
            this.finished = true
          }
        } else {
          this.$toast.fail(res.message || '获取数据失败')
          this.loading = false
          this.refreshing = false
        }
      }).catch(() => {
        this.$toast.fail('网络错误')
        this.loading = false
        this.refreshing = false
      })
    },
    getStatusType(status) {
      const map = {
        'PENDING': 'warning',
        'APPROVED': 'success',
        'REJECTED': 'danger'
      }
      return map[status] || 'default'
    },
    getStatusText(status) {
      const map = {
        'PENDING': '待审批',
        'APPROVED': '已通过',
        'REJECTED': '已拒绝'
      }
      return map[status] || status
    },
    formatTime(time) {
      if (!time) return '-'
      return time.replace('T', ' ')
    },
    viewDetail(item) {
      this.currentItem = item
      this.showDetail = true
    },
    approve(item) {
      this.currentItem = item
      this.approveAction = 'APPROVED'
      this.approveComment = ''
      this.showApproveDialog = true
    },
    confirmApprove() {
      this.$http.post('/api/batch/approve', {
        ids: [this.currentItem.id],
        action: this.approveAction,
        comment: this.approveComment
      }).then(res => {
        if (res.code === 200) {
          this.$toast.success('审批成功')
          this.onRefresh()
        } else {
          this.$toast.fail(res.message || '审批失败')
        }
      }).catch(() => {
        this.$toast.fail('网络错误')
      })
    }
  }
}
</script>

<style scoped>
.approval-list {
  min-height: 100vh;
  background-color: #f5f5f5;
}
.status-tag {
  margin-right: 8px;
}
.type-tag {
  margin-right: 8px;
}
.amount {
  color: #ee0a24;
  font-size: 16px;
  font-weight: bold;
}
.time {
  color: #999;
  font-size: 12px;
}
.detail-content {
  padding: 10px 0;
}
.approve-radio {
  padding: 20px;
  justify-content: center;
}
</style>
