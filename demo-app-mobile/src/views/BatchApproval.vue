<template>
  <div class="batch-approval">
    <van-nav-bar title="批量审批" left-arrow @click-left="$router.back()" fixed placeholder />
    
    <div class="filter-bar">
      <van-dropdown-menu>
        <van-dropdown-item v-model="filterStatus" :options="statusOptions" @change="onFilterChange" />
      </van-dropdown-menu>
    </div>

    <van-pull-refresh v-model="refreshing" @refresh="onRefresh">
      <van-list
        v-model="loading"
        :finished="finished"
        finished-text="没有更多了"
        @load="onLoad"
      >
        <van-checkbox-group v-model="selectedIds">
          <van-cell-group v-for="item in list" :key="item.id" class="item-group">
            <van-cell>
              <template #title>
                <van-checkbox :name="item.id" shape="square">
                  <div class="item-info">
                    <div class="item-name">{{ item.name }}</div>
                    <div class="item-meta">
                      <span class="item-amount">¥{{ item.amount?.toFixed(2) || '0.00' }}</span>
                      <van-tag :type="getStatusType(item.status)" size="small">
                        {{ getStatusText(item.status) }}
                      </van-tag>
                    </div>
                  </div>
                </van-checkbox>
              </template>
            </van-cell>
          </van-cell-group>
        </van-checkbox-group>
      </van-list>
    </van-pull-refresh>

    <div class="empty-state" v-if="list.length === 0 && !loading">
      <van-empty description="暂无待审批数据" />
    </div>

    <div class="batch-actions" v-if="selectedIds.length > 0">
      <div class="selected-info">
        已选择 <span class="selected-count">{{ selectedIds.length }}</span> 项
      </div>
      <div class="action-buttons">
        <van-button type="danger" size="small" @click="batchReject">批量拒绝</van-button>
        <van-button type="success" size="small" @click="batchApprove">批量通过</van-button>
      </div>
    </div>

    <van-dialog
      v-model:show="showCommentDialog"
      title="审批备注"
      show-cancel-button
      @confirm="confirmBatchAction"
    >
      <van-field
        v-model="batchComment"
        type="textarea"
        placeholder="请输入审批备注（可选）"
        rows="3"
      />
    </van-dialog>
  </div>
</template>

<script>
export default {
  name: 'BatchApproval',
  data() {
    return {
      list: [],
      loading: false,
      finished: false,
      refreshing: false,
      current: 1,
      size: 10,
      selectedIds: [],
      filterStatus: '',
      statusOptions: [
        { text: '全部', value: '' },
        { text: '待审批', value: 'PENDING' },
        { text: '已通过', value: 'APPROVED' },
        { text: '已拒绝', value: 'REJECTED' }
      ],
      showCommentDialog: false,
      batchAction: '',
      batchComment: ''
    }
  },
  created() {
    this.fetchData()
  },
  methods: {
    onLoad() {
      this.fetchData()
    },
    onRefresh() {
      this.current = 1
      this.list = []
      this.finished = false
      this.selectedIds = []
      this.fetchData()
    },
    onFilterChange() {
      this.current = 1
      this.list = []
      this.finished = false
      this.selectedIds = []
      this.fetchData()
    },
    fetchData() {
      this.loading = true
      const params = {
        current: this.current,
        size: this.size
      }
      if (this.filterStatus) {
        params.status = this.filterStatus
      }
      
      this.$http.get('/api/approval/list', { params })
        .then(res => {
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
        })
        .catch(() => {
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
    batchApprove() {
      if (this.selectedIds.length === 0) {
        this.$toast.fail('请选择要审批的项目')
        return
      }
      this.batchAction = 'APPROVED'
      this.batchComment = ''
      this.showCommentDialog = true
    },
    batchReject() {
      if (this.selectedIds.length === 0) {
        this.$toast.fail('请选择要审批的项目')
        return
      }
      this.batchAction = 'REJECTED'
      this.batchComment = ''
      this.showCommentDialog = true
    },
    confirmBatchAction() {
      this.$http.post('/api/batch/approve', {
        ids: this.selectedIds,
        action: this.batchAction,
        comment: this.batchComment
      }).then(res => {
        if (res.code === 200) {
          this.$toast.success('批量审批成功')
          this.selectedIds = []
          this.onRefresh()
        } else {
          this.$toast.fail(res.message || '批量审批失败')
        }
      }).catch(() => {
        this.$toast.fail('网络错误')
      })
    }
  }
}
</script>

<style scoped>
.batch-approval {
  min-height: 100vh;
  background-color: #f5f5f5;
  padding-bottom: 80px;
}
.filter-bar {
  background: white;
}
.item-group {
  margin-bottom: 8px;
}
.item-info {
  margin-left: 8px;
}
.item-name {
  font-size: 14px;
  color: #333;
  margin-bottom: 4px;
}
.item-meta {
  display: flex;
  align-items: center;
  gap: 8px;
}
.item-amount {
  font-size: 14px;
  color: #ee0a24;
  font-weight: bold;
}
.empty-state {
  padding-top: 100px;
}
.batch-actions {
  position: fixed;
  bottom: 0;
  left: 0;
  right: 0;
  background: white;
  padding: 12px 16px;
  display: flex;
  justify-content: space-between;
  align-items: center;
  box-shadow: 0 -2px 8px rgba(0, 0, 0, 0.06);
  z-index: 100;
}
.selected-info {
  font-size: 14px;
  color: #666;
}
.selected-count {
  color: #1989fa;
  font-weight: bold;
}
.action-buttons {
  display: flex;
  gap: 8px;
}
</style>
