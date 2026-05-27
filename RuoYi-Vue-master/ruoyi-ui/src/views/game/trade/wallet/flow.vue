<template>
  <div class="app-container">
    <!-- 搜索区域 -->
    <el-form :model="queryParams" ref="queryForm" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="流水类型" prop="flowType">
        <el-select v-model="queryParams.flowType" placeholder="请选择类型" clearable size="small">
          <el-option label="充值" value="01"/>
          <el-option label="消费" value="02"/>
          <el-option label="提现" value="03"/>
          <el-option label="退款" value="04"/>
        </el-select>
      </el-form-item>
      <el-form-item label="流水时间">
        <el-date-picker
          v-model="dateRange"
          size="small"
          style="width: 240px"
          value-format="yyyy-MM-dd"
          type="daterange"
          range-separator="-"
          start-placeholder="开始日期"
          end-placeholder="结束日期"
        ></el-date-picker>
      </el-form-item>
      <el-form-item>
        <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <!-- 统计卡片 -->
    <el-row :gutter="20" style="margin-bottom: 20px;">
      <el-col :span="6">
        <el-card shadow="hover" class="stat-card income">
          <div class="stat-content">
            <div class="stat-icon"><i class="el-icon-top"></i></div>
            <div class="stat-info">
              <div class="stat-label">总收入</div>
              <div class="stat-value">¥{{ totalIncome }}</div>
            </div>
          </div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card shadow="hover" class="stat-card expense">
          <div class="stat-content">
            <div class="stat-icon"><i class="el-icon-bottom"></i></div>
            <div class="stat-info">
              <div class="stat-label">总支出</div>
              <div class="stat-value">¥{{ totalExpense }}</div>
            </div>
          </div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card shadow="hover" class="stat-card count">
          <div class="stat-content">
            <div class="stat-icon"><i class="el-icon-document"></i></div>
            <div class="stat-info">
              <div class="stat-label">流水笔数</div>
              <div class="stat-value">{{ total }} 笔</div>
            </div>
          </div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card shadow="hover" :class="['stat-card', netIncome >= 0 ? 'surplus' : 'deficit']">
          <div class="stat-content">
            <div class="stat-icon"><i :class="netIncome >= 0 ? 'el-icon-top' : 'el-icon-bottom'"></i></div>
            <div class="stat-info">
              <div class="stat-label">净收入</div>
              <div class="stat-value">¥{{ netIncome }}</div>
            </div>
          </div>
        </el-card>
      </el-col>
    </el-row>

    <!-- 流水表格 -->
    <el-table v-loading="loading" :data="flowList" stripe>
      <el-table-column label="流水类型" align="center" prop="flowType" width="100">
        <template slot-scope="scope">
          <el-tag v-if="scope.row.flowType === '01'" type="success">充值</el-tag>
          <el-tag v-else-if="scope.row.flowType === '02'" type="danger">消费</el-tag>
          <el-tag v-else-if="scope.row.flowType === '03'" type="warning">提现</el-tag>
          <el-tag v-else-if="scope.row.flowType === '04'" type="info">退款</el-tag>
          <span v-else>{{ scope.row.flowType }}</span>
        </template>
      </el-table-column>
      <el-table-column label="变动金额" align="center" prop="amount" width="120">
        <template slot-scope="scope">
          <span :style="{ color: scope.row.flowType === '01' ? '#67c23a' : '#f56c6c', fontWeight: 'bold', fontSize: '16px' }">
            {{ scope.row.flowType === '01' ? '+' : '-' }}¥{{ scope.row.amount }}
          </span>
        </template>
      </el-table-column>
      <el-table-column label="变动前余额" align="center" prop="balanceBefore" width="120">
        <template slot-scope="scope">
          <span>¥{{ scope.row.balanceBefore }}</span>
        </template>
      </el-table-column>
      <el-table-column label="变动后余额" align="center" prop="balanceAfter" width="120">
        <template slot-scope="scope">
          <span>¥{{ scope.row.balanceAfter }}</span>
        </template>
      </el-table-column>
      <el-table-column label="关联订单" align="center" prop="relatedOrder" width="180">
        <template slot-scope="scope">
          <span>{{ scope.row.relatedOrder || '-' }}</span>
        </template>
      </el-table-column>
      <el-table-column label="流水描述" align="center" prop="flowDescription" min-width="150">
        <template slot-scope="scope">
          <span>{{ scope.row.flowDescription || '-' }}</span>
        </template>
      </el-table-column>
      <el-table-column label="流水时间" align="center" prop="createTime" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.createTime, '{y}-{m}-{d} {h}:{i}:{s}') }}</span>
        </template>
      </el-table-column>
    </el-table>

    <pagination
      v-show="total>0"
      :total="total"
      :page.sync="queryParams.pageNum"
      :limit.sync="queryParams.pageSize"
      @pagination="getList"
    />
  </div>
</template>

<script>
import { listWalletFlow } from "@/api/game/walletFlow";

export default {
  name: "WalletFlow",
  data() {
    return {
      loading: true,
      showSearch: true,
      total: 0,
      flowList: [],
      dateRange: [],
      totalIncome: 0,
      totalExpense: 0,
      netIncome: 0,
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        flowType: undefined
      }
    };
  },
  created() {
    this.getList();
  },
  methods: {
    getList() {
      this.loading = true;
      listWalletFlow(this.addDateRange(this.queryParams, this.dateRange)).then(response => {
        this.flowList = response.rows;
        this.total = response.total;
        this.calculateStats();
        this.loading = false;
      });
    },
    calculateStats() {
      this.totalIncome = 0;
      this.totalExpense = 0;
      this.flowList.forEach(item => {
        if (item.flowType === '01') {
          this.totalIncome += parseFloat(item.amount);
        } else {
          this.totalExpense += parseFloat(item.amount);
        }
      });
      this.netIncome = this.totalIncome - this.totalExpense;
    },
    handleQuery() {
      this.queryParams.pageNum = 1;
      this.getList();
    },
    resetQuery() {
      this.dateRange = [];
      this.resetForm("queryForm");
      this.handleQuery();
    }
  }
};
</script>

<style scoped>
.stat-card {
  margin-bottom: 10px;
}

.stat-content {
  display: flex;
  align-items: center;
}

.stat-icon {
  font-size: 40px;
  margin-right: 15px;
  padding: 10px;
  border-radius: 50%;
}

.income .stat-icon {
  color: #67c23a;
  background: #f0f9eb;
}

.expense .stat-icon {
  color: #f56c6c;
  background: #fef0f0;
}

.count .stat-icon {
  color: #409eff;
  background: #ecf5ff;
}

.surplus .stat-icon {
  color: #67c23a;
  background: #f0f9eb;
}

.deficit .stat-icon {
  color: #f56c6c;
  background: #fef0f0;
}

.deficit .stat-value {
  color: #f56c6c;
}

.stat-info {
  flex: 1;
}

.stat-label {
  font-size: 14px;
  color: #909399;
  margin-bottom: 5px;
}

.stat-value {
  font-size: 22px;
  font-weight: bold;
  color: #303133;
}
</style>
