<template>
  <div class="group-manage">
    <el-card>
      <div slot="header" class="card-header">
        <span>分组列表</span>
      </div>

      <el-row :gutter="20">
        <el-col :span="6" v-for="group in groupList" :key="group.id">
          <el-card :body-style="{ padding: '20px' }" style="margin-bottom: 20px; cursor: pointer;"
            @click.native="viewGroupDetail(group.groupCode)">
            <div style="display: flex; justify-content: space-between; align-items: center;">
              <div>
                <h3>{{ group.groupName }}</h3>
                <p style="color: #909399; margin-top: 10px;">编码：{{ group.groupCode }}</p>
                <p style="color: #409EFF; margin-top: 5px;">数据量：{{ group.dataCount }}条</p>
              </div>
              <i class="el-icon-arrow-right" style="color: #C0C4CC;"></i>
            </div>
          </el-card>
        </el-col>
      </el-row>
    </el-card>

    <el-card v-if="groupDetail" style="margin-top: 20px;">
      <div slot="header" class="card-header">
        <span>{{ groupDetail.groupInfo.groupName }} - 明细数据</span>
      </div>
      <el-table :data="groupDetail.approvalData" border>
        <el-table-column prop="tid" label="审批编号" width="100"></el-table-column>
        <el-table-column prop="id" label="交易编号" width="120"></el-table-column>
        <el-table-column prop="ty" label="交易方向" width="100">
          <template slot-scope="scope">
            <el-tag :type="scope.row.ty === 'BUY' ? 'success' : 'danger'" size="small">{{ scope.row.ty }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="cashDirection" label="资金流向" width="100">
          <template slot-scope="scope">
            <span :class="scope.row.cashDirection === 'IN' ? 'green-text' : 'red-text'">
              {{ scope.row.cashDirection === 'IN' ? '流入' : '流出' }}
            </span>
          </template>
        </el-table-column>
        <el-table-column prop="counterparty" label="交易对手"></el-table-column>
        <el-table-column prop="amount" label="金额" width="120">
          <template slot-scope="scope">
            {{ formatAmount(scope.row.amount) }}
          </template>
        </el-table-column>
        <el-table-column prop="status" label="状态" width="100">
          <template slot-scope="scope">
            <el-tag :type="scope.row.status === 'APPROVED' ? 'success' : 'warning'" size="small">
              {{ scope.row.status === 'APPROVED' ? '已审批' : '待审批' }}
            </el-tag>
          </template>
        </el-table-column>
      </el-table>
    </el-card>
  </div>
</template>

<script>
export default {
  name: 'GroupManage',
  data() {
    return {
      groupList: [],
      groupDetail: null
    }
  },
  created() {
    this.loadGroupList()
  },
  methods: {
    loadGroupList() {
      this.$http.get('/api/group/list')
        .then(res => {
          this.groupList = res.data
        })
    },
    viewGroupDetail(groupCode) {
      this.$http.get(`/api/group/linkage/${groupCode}`)
        .then(res => {
          this.groupDetail = res.data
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
