<template>
  <div class="group-manage">
    <van-nav-bar title="分组管理" left-arrow @click-left="$router.back()" fixed placeholder />
    
    <van-pull-refresh v-model="refreshing" @refresh="onRefresh">
      <van-list
        v-model="loading"
        :finished="finished"
        finished-text="没有更多了"
        @load="onLoad"
      >
        <van-swipe-cell v-for="group in groupList" :key="group.id">
          <van-cell :title="group.name" :label="group.description || '暂无描述'">
            <template #value>
              <van-tag type="primary">{{ group.memberCount || 0 }} 人</van-tag>
            </template>
          </van-cell>
          <template #right>
            <van-button square type="primary" text="编辑" @click="editGroup(group)" />
            <van-button square type="danger" text="删除" @click="deleteGroup(group)" />
          </template>
        </van-swipe-cell>
      </van-list>
    </van-pull-refresh>

    <div class="empty-state" v-if="groupList.length === 0 && !loading">
      <van-empty description="暂无分组数据" />
    </div>

    <van-button 
      class="add-button" 
      icon="plus" 
      type="primary" 
      round 
      block 
      @click="showAddDialog = true"
    >
      新建分组
    </van-button>

    <van-dialog
      v-model:show="showAddDialog"
      title="新建分组"
      show-cancel-button
      @confirm="confirmAdd"
    >
      <van-field
        v-model="newGroup.name"
        label="分组名称"
        placeholder="请输入分组名称"
        :rules="[{ required: true, message: '请输入分组名称' }]"
      />
      <van-field
        v-model="newGroup.description"
        label="描述"
        type="textarea"
        placeholder="请输入分组描述（可选）"
        rows="2"
      />
    </van-dialog>

    <van-dialog
      v-model:show="showEditDialog"
      title="编辑分组"
      show-cancel-button
      @confirm="confirmEdit"
    >
      <van-field
        v-model="editGroupData.name"
        label="分组名称"
        placeholder="请输入分组名称"
        :rules="[{ required: true, message: '请输入分组名称' }]"
      />
      <van-field
        v-model="editGroupData.description"
        label="描述"
        type="textarea"
        placeholder="请输入分组描述（可选）"
        rows="2"
      />
    </van-dialog>
  </div>
</template>

<script>
export default {
  name: 'GroupManage',
  data() {
    return {
      groupList: [],
      loading: false,
      finished: false,
      refreshing: false,
      current: 1,
      size: 10,
      showAddDialog: false,
      showEditDialog: false,
      newGroup: {
        name: '',
        description: ''
      },
      editGroupData: {
        id: null,
        name: '',
        description: ''
      }
    }
  },
  created() {
    this.fetchGroups()
  },
  methods: {
    onLoad() {
      this.fetchGroups()
    },
    onRefresh() {
      this.current = 1
      this.groupList = []
      this.finished = false
      this.fetchGroups()
    },
    fetchGroups() {
      this.loading = true
      this.$http.get('/api/group/list', {
        params: {
          current: this.current,
          size: this.size
        }
      }).then(res => {
        if (res.code === 200) {
          const records = res.data.records || []
          if (this.refreshing) {
            this.groupList = records
            this.refreshing = false
          } else {
            this.groupList.push(...records)
          }
          this.current++
          this.loading = false
          if (records.length < this.size) {
            this.finished = true
          }
        } else {
          this.$toast.fail(res.message || '获取分组失败')
          this.loading = false
          this.refreshing = false
        }
      }).catch(() => {
        this.$toast.fail('网络错误')
        this.loading = false
        this.refreshing = false
      })
    },
    confirmAdd() {
      if (!this.newGroup.name.trim()) {
        this.$toast.fail('请输入分组名称')
        return
      }
      this.$http.post('/api/group/create', this.newGroup)
        .then(res => {
          if (res.code === 200) {
            this.$toast.success('创建成功')
            this.newGroup = { name: '', description: '' }
            this.onRefresh()
          } else {
            this.$toast.fail(res.message || '创建失败')
          }
        })
        .catch(() => {
          this.$toast.fail('网络错误')
        })
    },
    editGroup(group) {
      this.editGroupData = {
        id: group.id,
        name: group.name,
        description: group.description || ''
      }
      this.showEditDialog = true
    },
    confirmEdit() {
      if (!this.editGroupData.name.trim()) {
        this.$toast.fail('请输入分组名称')
        return
      }
      this.$http.post(`/api/group/update/${this.editGroupData.id}`, {
        name: this.editGroupData.name,
        description: this.editGroupData.description
      }).then(res => {
        if (res.code === 200) {
          this.$toast.success('更新成功')
          this.onRefresh()
        } else {
          this.$toast.fail(res.message || '更新失败')
        }
      }).catch(() => {
        this.$toast.fail('网络错误')
      })
    },
    deleteGroup(group) {
      this.$dialog.confirm({
        title: '确认删除',
        message: `确定要删除分组 "${group.name}" 吗？`
      }).then(() => {
        this.$http.post(`/api/group/delete/${group.id}`)
          .then(res => {
            if (res.code === 200) {
              this.$toast.success('删除成功')
              this.onRefresh()
            } else {
              this.$toast.fail(res.message || '删除失败')
            }
          })
          .catch(() => {
            this.$toast.fail('网络错误')
          })
      }).catch(() => {})
    }
  }
}
</script>

<style scoped>
.group-manage {
  min-height: 100vh;
  background-color: #f5f5f5;
  padding-bottom: 80px;
}
.empty-state {
  padding-top: 100px;
}
.add-button {
  position: fixed;
  bottom: 16px;
  left: 16px;
  right: 16px;
}
</style>
