<template>
  <div class="app-container">
    <!-- 搜索表单 -->
    <el-form :model="queryParams" ref="queryForm" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="订单编号" prop="orderNo">
        <el-input
          v-model="queryParams.orderNo"
          placeholder="请输入订单编号"
          clearable
          size="small"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>

      <el-form-item label="订单状态" prop="orderStatus">
        <el-select v-model="queryParams.orderStatus" placeholder="请选择状态" clearable size="small">
          <el-option label="待付款" value="00" />
          <el-option label="待发货" value="01" />
          <el-option label="待收货" value="02" />
          <el-option label="已完成" value="03" />
          <el-option label="已取消" value="10" />
          <el-option label="已退款" value="12" />
        </el-select>
      </el-form-item>

      <el-form-item>
        <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <!-- 操作按钮 -->
    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5">
        <el-button
          type="danger"
          plain
          icon="el-icon-delete"
          size="mini"
          :disabled="multiple"
          @click="handleDelete"
          v-hasPermi="['trade:order:remove']"
        >删除</el-button>
      </el-col>
    </el-row>

    <!-- 订单列表 -->
    <el-table v-loading="loading" :data="orderList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="订单 ID" align="center" prop="orderId" width="80" />
      <el-table-column label="订单编号" align="center" prop="orderNo" width="180" />
      <el-table-column label="订单金额" align="center" prop="totalAmount" width="100" />
      <el-table-column label="实付金额" align="center" prop="actualAmount" width="100" />
      <el-table-column label="订单状态" align="center" prop="orderStatus" width="80">
        <template slot-scope="scope">
          <el-tag v-if="scope.row.orderStatus === '00'" type="warning">待付款</el-tag>
          <el-tag v-else-if="scope.row.orderStatus === '01'" type="primary">待发货</el-tag>
          <el-tag v-else-if="scope.row.orderStatus === '02'" type="success">待收货</el-tag>
          <el-tag v-else-if="scope.row.orderStatus === '03'" type="success">已完成</el-tag>
          <el-tag v-else-if="scope.row.orderStatus === '10'" type="info">已取消</el-tag>
          <el-tag v-else-if="scope.row.orderStatus === '12'" type="info">已退款</el-tag>
        </template>
      </el-table-column>
      <el-table-column label="支付方式" align="center" prop="paymentMethod" width="80">
        <template slot-scope="scope">
          <span v-if="scope.row.paymentMethod === 'wallet'">钱包</span>
          <span v-else-if="scope.row.paymentMethod === 'alipay'">支付宝</span>
          <span v-else-if="scope.row.paymentMethod === 'wechat'">微信</span>
        </template>
      </el-table-column>
      <el-table-column label="下单时间" align="center" prop="createTime" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.createTime, '{y}-{m}-{d} {h}:{i}:{s}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width" width="200">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-view"
            @click="handleView(scope.row)"
            v-hasPermi="['trade:order:query']"
          >查看</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-close"
            @click="handleCancel(scope.row)"
            v-if="scope.row.orderStatus === '00'"
            v-hasPermi="['trade:order:edit']"
          >取消</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-check"
            @click="handleConfirm(scope.row)"
            v-if="scope.row.orderStatus === '02'"
            v-hasPermi="['trade:order:edit']"
          >确认收货</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['trade:order:remove']"
          >删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <!-- 分页 -->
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
import { listOrder, getOrder, cancelOrder, confirmOrder, delOrder } from "@/api/game/trade/order";

export default {
  name: "Order",
  data() {
    return {
      loading: true,
      showSearch: true,
      ids: [],
      multiple: true,
      total: 0,
      orderList: [],
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        orderNo: undefined,
        orderStatus: undefined
      }
    };
  },
  created() {
    this.getList();
  },
  methods: {
    /** 查询订单列表 */
    getList() {
      this.loading = true;
      listOrder(this.queryParams).then(response => {
        this.orderList = response.rows;
        this.total = response.total;
        this.loading = false;
      });
    },
    /** 搜索按钮操作 */
    handleQuery() {
      this.queryParams.pageNum = 1;
      this.getList();
    },
    /** 重置按钮操作 */
    resetQuery() {
      this.resetForm("queryForm");
      this.handleQuery();
    },
    /** 多选框选中数据 */
    handleSelectionChange(selection) {
      this.ids = selection.map(item => item.orderId);
      this.multiple = !selection.length;
    },
    /** 查看详情 */
    handleView(row) {
      this.$router.push(`/game/trade/order/detail/${row.orderId}`);
    },
    /** 取消订单 */
    handleCancel(row) {
      this.$prompt('请输入取消原因', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        inputPattern: /.+/,
        inputErrorMessage: '原因不能为空'
      }).then(({ value }) => {
        cancelOrder(row.orderId, value).then(response => {
          this.$message.success('取消成功');
          this.getList();
        });
      }).catch(() => {});
    },
    /** 确认收货 */
    handleConfirm(row) {
      this.$confirm('是否确认收货？', '警告', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(() => {
        confirmOrder(row.orderId).then(response => {
          this.$message.success('确认成功');
          this.getList();
        });
      }).catch(() => {});
    },
    /** 删除按钮操作 */
    handleDelete(row) {
      const orderIds = row.orderId || this.ids;
      this.$confirm('是否确认删除订单编号为"' + orderIds + '"的数据项？', "警告", {
        confirmButtonText: "确定",
        cancelButtonText: "取消",
        type: "warning"
      }).then(function() {
        return delOrder(orderIds);
      }).then(() => {
        this.getList();
        this.$message.success("删除成功");
      }).catch(() => {});
    }
  }
};
</script>
