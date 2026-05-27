<template>
  <div class="dashboard-container">
    <!-- 实时数据卡片（顶部） -->
    <el-row :gutter="20">
      <el-col :span="6">
        <el-card shadow="hover" class="stat-card">
          <div class="stat-content">
            <div class="stat-icon order-icon"><i class="el-icon-s-order"></i></div>
            <div class="stat-info">
              <div class="stat-value">{{ dashboardData.todayOrderCount || 0 }}</div>
              <div class="stat-label">今日订单</div>
            </div>
          </div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card shadow="hover" class="stat-card">
          <div class="stat-content">
            <div class="stat-icon sales-icon"><i class="el-icon-money"></i></div>
            <div class="stat-info">
              <div class="stat-value">¥{{ dashboardData.todaySalesAmount || 0 }}</div>
              <div class="stat-label">今日交易额</div>
            </div>
          </div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card shadow="hover" class="stat-card">
          <div class="stat-content">
            <div class="stat-icon user-icon"><i class="el-icon-user"></i></div>
            <div class="stat-info">
              <div class="stat-value">{{ dashboardData.totalUserCount || 0 }}</div>
              <div class="stat-label">总用户数</div>
            </div>
          </div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card shadow="hover" class="stat-card">
          <div class="stat-content">
            <div class="stat-icon product-icon"><i class="el-icon-goods"></i></div>
            <div class="stat-info">
              <div class="stat-value">{{ dashboardData.totalProductCount || 0 }}</div>
              <div class="stat-label">总商品数</div>
            </div>
          </div>
        </el-card>
      </el-col>
    </el-row>

    <!-- 趋势分析图表（中部） -->
    <el-row :gutter="20" style="margin-top: 20px;">
      <el-col :span="12">
        <el-card shadow="always">
          <div slot="header"><span><i class="el-icon-trend-charts"></i> 近7日销售额趋势</span></div>
          <div ref="salesTrendChart" style="width: 100%; height: 350px;"></div>
        </el-card>
      </el-col>
      <el-col :span="12">
        <el-card shadow="always">
          <div slot="header"><span><i class="el-icon-pie-chart"></i> 订单状态分布</span></div>
          <div ref="statusPieChart" style="width: 100%; height: 350px;"></div>
        </el-card>
      </el-col>
    </el-row>

    <!-- 分布统计图表（底部） -->
    <el-row :gutter="20" style="margin-top: 20px;">
      <el-col :span="12">
        <el-card shadow="always">
          <div slot="header"><span><i class="el-icon-data-analysis"></i> 品类交易占比</span></div>
          <div ref="categoryBarChart" style="width: 100%; height: 350px;"></div>
        </el-card>
      </el-col>
      <el-col :span="12">
        <el-card shadow="always">
          <div slot="header"><span><i class="el-icon-medal"></i> 热销商品 TOP 10</span></div>
          <el-table :data="dashboardData.topProducts" size="small" stripe border height="350">
            <el-table-column type="index" label="排名" width="60" align="center">
              <template slot-scope="scope">
                <el-tag v-if="scope.$index < 3" :type="scope.$index === 0 ? 'danger' : scope.$index === 1 ? 'warning' : 'success'" size="mini">
                  {{ scope.$index + 1 }}
                </el-tag>
                <span v-else style="color: #909399;">{{ scope.$index + 1 }}</span>
              </template>
            </el-table-column>
            <el-table-column prop="productName" label="商品名称" align="center" show-overflow-tooltip />
            <el-table-column prop="salesCount" label="销量" width="100" align="center">
              <template slot-scope="scope">
                <el-tag type="info">{{ scope.row.salesCount }} 件</el-tag>
              </template>
            </el-table-column>
          </el-table>
        </el-card>
      </el-col>
    </el-row>
  </div>
</template>

<script>
import * as echarts from 'echarts';
import { getDashboardData } from "@/api/game/dashboard";

export default {
  name: "GameDashboard",
  data() {
    return {
      loading: false,
      salesTrendChart: null,
      statusPieChart: null,
      categoryBarChart: null,
      dashboardData: {
        todayOrderCount: 0,
        todaySalesAmount: 0,
        totalUserCount: 0,
        totalProductCount: 0,
        orderTrend: [],
        orderStatusDistribution: [],
        categoryDistribution: [],
        topProducts: []
      }
    };
  },
  created() {
    this.fetchData();
  },
  mounted() {
    this.$nextTick(() => {
      this.initSalesTrendChart();
      this.initStatusPieChart();
      this.initCategoryBarChart();
    });
  },
  beforeDestroy() {
    if (this.salesTrendChart) this.salesTrendChart.dispose();
    if (this.statusPieChart) this.statusPieChart.dispose();
    if (this.categoryBarChart) this.categoryBarChart.dispose();
    window.removeEventListener('resize', this.resizeCharts);
  },
  methods: {
    fetchData() {
      this.loading = true;
      getDashboardData().then(response => {
        this.dashboardData = response.data;
        this.loading = false;
        this.updateAllCharts();
      }).catch(() => {
        this.loading = false;
      });
    },
    initSalesTrendChart() {
      this.salesTrendChart = echarts.init(this.$refs.salesTrendChart);
      this.updateSalesTrendChart();
    },
    initStatusPieChart() {
      this.statusPieChart = echarts.init(this.$refs.statusPieChart);
      this.updateStatusPieChart();
    },
    initCategoryBarChart() {
      this.categoryBarChart = echarts.init(this.$refs.categoryBarChart);
      this.updateCategoryBarChart();
    },
    updateAllCharts() {
      this.updateSalesTrendChart();
      this.updateStatusPieChart();
      this.updateCategoryBarChart();
    },
    updateSalesTrendChart() {
      if (!this.salesTrendChart || !this.dashboardData.orderTrend || this.dashboardData.orderTrend.length === 0) return;

      const dates = this.dashboardData.orderTrend.map(item => item.date);
      const amounts = this.dashboardData.orderTrend.map(item => parseFloat(item.salesAmount));

      this.salesTrendChart.setOption({
        tooltip: { trigger: 'axis', formatter: '{b}<br/>销售额：¥{c}' },
        grid: { left: '3%', right: '4%', bottom: '3%', containLabel: true },
        xAxis: { type: 'category', data: dates, boundaryGap: false, axisLine: { lineStyle: { color: '#909399' } } },
        yAxis: { type: 'value', axisLabel: { formatter: '¥{value}' }, splitLine: { lineStyle: { type: 'dashed' } } },
        series: [{
          name: '销售额',
          type: 'line',
          data: amounts,
          smooth: true,
          symbol: 'circle',
          symbolSize: 8,
          lineStyle: { color: '#67C23A', width: 3 },
          itemStyle: { color: '#67C23A' },
          areaStyle: {
            color: {
              type: 'linear', x: 0, y: 0, x2: 0, y2: 1,
              colorStops: [
                { offset: 0, color: 'rgba(103, 194, 58, 0.3)' },
                { offset: 1, color: 'rgba(103, 194, 58, 0.05)' }
              ]
            }
          }
        }]
      });
    },
    updateStatusPieChart() {
      if (!this.statusPieChart || !this.dashboardData.orderStatusDistribution || this.dashboardData.orderStatusDistribution.length === 0) return;

      const statusMap = { '00': '待付款', '01': '已付款', '02': '已发货', '03': '已完成', '04': '已取消' };
      const colorMap = { '00': '#E6A23C', '01': '#409EFF', '02': '#67C23A', '03': '#67C23A', '04': '#F56C6C' };

      const data = this.dashboardData.orderStatusDistribution.map(item => ({
        name: statusMap[item.status] || item.status,
        value: parseInt(item.count),
        itemStyle: { color: colorMap[item.status] || '#909399' }
      }));

      this.statusPieChart.setOption({
        tooltip: { trigger: 'item', formatter: '{b}: {c} ({d}%)' },
        legend: { orient: 'vertical', left: 'left' },
        series: [{
          name: '订单状态',
          type: 'pie',
          radius: ['40%', '70%'],
          avoidLabelOverlap: false,
          itemStyle: { borderRadius: 10, borderColor: '#fff', borderWidth: 2 },
          label: { show: true, formatter: '{b}: {d}%' },
          emphasis: { label: { show: true, fontSize: '16', fontWeight: 'bold' } },
          data: data
        }]
      });
    },
    updateCategoryBarChart() {
      if (!this.categoryBarChart || !this.dashboardData.categoryDistribution || this.dashboardData.categoryDistribution.length === 0) return;

      const categories = this.dashboardData.categoryDistribution.map(item => item.categoryName);
      const counts = this.dashboardData.categoryDistribution.map(item => parseInt(item.productCount));

      this.categoryBarChart.setOption({
        tooltip: { trigger: 'axis', axisPointer: { type: 'shadow' } },
        grid: { left: '3%', right: '4%', bottom: '3%', containLabel: true },
        xAxis: { type: 'category', data: categories, axisLabel: { interval: 0, rotate: 30 } },
        yAxis: { type: 'value', axisLabel: { formatter: '{value} 件' }, splitLine: { lineStyle: { type: 'dashed' } } },
        series: [{
          name: '商品数量',
          type: 'bar',
          data: counts,
          barWidth: '50%',
          itemStyle: {
            color: new echarts.graphic.LinearGradient(0, 0, 0, 1, [
              { offset: 0, color: '#83bff6' },
              { offset: 0.5, color: '#188df0' },
              { offset: 1, color: '#188df0' }
            ]),
            borderRadius: [5, 5, 0, 0]
          }
        }]
      });
    },
    resizeCharts() {
      if (this.salesTrendChart) this.salesTrendChart.resize();
      if (this.statusPieChart) this.statusPieChart.resize();
      if (this.categoryBarChart) this.categoryBarChart.resize();
    }
  },
  watch: {
    dashboardData: {
      handler() {
        this.$nextTick(() => {
          this.updateAllCharts();
        });
      },
      deep: true
    }
  }
};
</script>

<style scoped lang="scss">
.dashboard-container {
  padding: 20px;
  background-color: #f0f2f5;
}

.stat-card {
  margin-bottom: 20px;

  .stat-content {
    display: flex;
    align-items: center;

    .stat-icon {
      font-size: 48px;
      margin-right: 20px;
      padding: 10px;
      border-radius: 50%;

      &.order-icon { color: #409EFF; background: #ecf5ff; }
      &.sales-icon { color: #67C23A; background: #f0f9eb; }
      &.user-icon { color: #E6A23C; background: #fdf6ec; }
      &.product-icon { color: #F56C6C; background: #fef0f0; }
    }

    .stat-info {
      .stat-value {
        font-size: 24px;
        font-weight: bold;
        color: #303133;
      }
      .stat-label {
        font-size: 14px;
        color: #909399;
        margin-top: 5px;
      }
    }
  }
}
</style>
