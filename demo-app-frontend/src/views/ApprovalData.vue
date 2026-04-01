<template>
  <div class="approval-data">
    <el-card>
      <div slot="header" class="card-header">
        <span>审批数据列表</span>
      </div>
      
      <el-form :inline="true" :model="searchForm" class="search-form">
        <el-form-item label="审批编号">
          <el-input v-model="searchForm.tid" placeholder="审批编号" clearable></el-input>
        </el-form-item>
        <el-form-item label="交易编号">
          <el-input v-model="searchForm.id" placeholder="交易编号" clearable></el-input>
        </el-form-item>
        <el-form-item label="资金流向">
          <el-select v-model="searchForm.cashDirection" placeholder="全部" clearable>
            <el-option label="流入" value="IN"></el-option>
            <el-option label="流出" value="OUT"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="状态">
          <el-select v-model="searchForm.status" placeholder="全部" clearable>
            <el-option label="待审批" value="PENDING"></el-option>
            <el-option label="已审批" value="APPROVED"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="search">查询</el-button>
          <el-button @click="reset">重置</el-button>
        </el-form-item>
      </el-form>

      <el-table :data="tableData" border v-loading="loading" style="width: 100%" height="500">
        <el-table-column prop="tid" label="审批编号" width="100" fixed></el-table-column>
        <el-table-column prop="nid" label="节点编号" width="100"></el-table-column>
        <el-table-column prop="id" label="交易编号" width="120"></el-table-column>
        <el-table-column prop="ty" label="交易方向" width="100">
          <template slot-scope="scope">
            <el-tag :type="scope.row.ty === 'BUY' ? 'success' : 'danger'" size="small">{{ scope.row.ty }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="orDate" label="交易日期" width="120"></el-table-column>
        <el-table-column prop="cashDirection" label="资金流向" width="100">
          <template slot-scope="scope">
            <span :class="scope.row.cashDirection === 'IN' ? 'green-text' : 'red-text'">
              {{ scope.row.cashDirection === 'IN' ? '流入' : '流出' }}
            </span>
          </template>
        </el-table-column>
        <el-table-column prop="counterparty" label="交易对手" width="150"></el-table-column>
        <el-table-column prop="market" label="市场" width="100"></el-table-column>
        <el-table-column prop="bond" label="债券" width="150"></el-table-column>
        <el-table-column prop="amount" label="金额" width="150">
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
        <el-table-column prop="groupCode" label="分组" width="120"></el-table-column>
        <el-table-column prop="internalCode" label="内证" width="150"></el-table-column>
        <el-table-column prop="createTime" label="创建时间" width="180">
          <template slot-scope="scope">
            {{ formatTime(scope.row.createTime) }}
          </template>
        </el-table-column>
        <el-table-column label="操作" width="150" fixed="right">
          <template slot-scope="scope">
            <el-button type="text" @click="viewFlow(scope.row.tid)">查看流程</el-button>
            <el-button type="text" @click="viewLog(scope.row.tid)">查看日志</el-button>
          </template>
        </el-table-column>
      </el-table>

      <el-pagination 
        class="pagination" 
        @size-change="handleSizeChange" 
        @current-change="handleCurrentChange"
        :current-page="page.current" 
        :page-sizes="[10, 20, 50]" 
        :page-size="page.size"
        layout="total, sizes, prev, pager, next, jumper" 
        :total="page.total">
      </el-pagination>
    </el-card>
  </div>
</template>

<script>
export default {
  name: 'ApprovalData',
  data() {
    return {
      loading: false,
      tableData: [],
      searchForm: {
        tid: '',
        id: '',
        cashDirection: '',
        status: ''
      },
      page: {
        current: 1,
        size: 10,
        total: 0
      }
    }
  },
  created() {
    this.loadData()
  },
  methods: {
    loadData() {
      this.loading = true
      const params = {
        current: this.page.current,
        size: this.page.size,
        ...this.searchForm
      }
      this.$http.get('/api/approval/list', { params })
        .then(res => {
          this.tableData = res.data.records
          this.page.total = res.data.total
        })
        .finally(() => {
          this.loading = false
        })
    },
    search() {
      this.page.current = 1
      this.loadData()
    },
    reset() {
      this.searchForm = { tid: '', id: '', cashDirection: '', status: '' }
      this.search()
    },
    handleSizeChange(val) {
      this.page.size = val
      this.loadData()
    },
    handleCurrentChange(val) {
      this.page.current = val
      this.loadData()
    },
    formatAmount(amount) {
      if (!amount) return '-'
      return '¥' + parseFloat(amount).toLocaleString('zh-CN', { minimumFractionDigits: 2 })
    },
    formatTime(time) {
      if (!time) return '-'
      return time
    },
    viewFlow(tid) {
      this.$router.push({ path: '/flow', query: { tid } })
    },
    viewLog(tid) {
      this.$router.push({ path: '/log', query: { tid } })
    }
  }
}
</script>

<style scoped>
.search-form {
  margin-bottom: 20px;
}

.pagination {
  margin-top: 20px;
  text-align: right;
}

.card-header {
  font-size: 16px;
  font-weight: bold;
}
</style>
