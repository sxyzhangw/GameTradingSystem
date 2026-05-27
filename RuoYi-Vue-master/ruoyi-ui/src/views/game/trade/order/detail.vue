<template>
  <div class="app-container" v-loading="loading">
    <el-card shadow="never" v-if="order.orderId">
      <div slot="header" class="clearfix">
        <span>订单编号：{{ order.orderNo }}</span>
        <el-button style="float: right; padding: 3px 10px" @click="goBack">返回</el-button>
      </div>

      <!-- 订单状态 -->
      <el-descriptions title="订单状态" :column="3" border>
        <el-descriptions-item label="订单状态">
          <el-tag v-if="order.orderStatus === '00'" type="warning">待付款</el-tag>
          <el-tag v-else-if="order.orderStatus === '01'" type="primary">待发货</el-tag>
          <el-tag v-else-if="order.orderStatus === '02'" type="success">待收货</el-tag>
          <el-tag v-else-if="order.orderStatus === '03'" type="success">已完成</el-tag>
          <el-tag v-else-if="order.orderStatus === '10'" type="info">已取消</el-tag>
          <el-tag v-else-if="order.orderStatus === '12'" type="info">已退款</el-tag>
        </el-descriptions-item>
        <el-descriptions-item label="支付方式">
          <span v-if="order.paymentMethod === 'wallet'">钱包支付</span>
          <span v-else-if="order.paymentMethod === 'alipay'">支付宝</span>
          <span v-else-if="order.paymentMethod === 'wechat'">微信支付</span>
          <span v-else>未支付</span>
        </el-descriptions-item>
        <el-descriptions-item label="下单时间">{{ parseTime(order.createTime) }}</el-descriptions-item>
        <el-descriptions-item label="支付时间">{{ order.paymentTime ? parseTime(order.paymentTime) : '未支付' }}</el-descriptions-item>
        <el-descriptions-item label="发货时间">{{ order.deliveryTime ? parseTime(order.deliveryTime) : '未发货' }}</el-descriptions-item>
        <el-descriptions-item label="完成时间">{{ order.completeTime ? parseTime(order.completeTime) : '未完成' }}</el-descriptions-item>
      </el-descriptions>

      <!-- 金额信息 -->
      <el-descriptions title="金额信息" :column="3" border style="margin-top: 20px;">
        <el-descriptions-item label="商品总额">¥{{ order.totalAmount }}</el-descriptions-item>
        <el-descriptions-item label="平台服务费">¥{{ order.serviceFee }}</el-descriptions-item>
        <el-descriptions-item label="实付金额">
          <span style="color: #f56c6c; font-weight: bold;">¥{{ order.actualAmount }}</span>
        </el-descriptions-item>
      </el-descriptions>

      <!-- 商品信息 -->
      <el-table :data="order.orderProducts" style="margin-top: 20px;" border>
        <el-table-column label="商品图片" width="100">
          <template slot-scope="scope">
            <el-image
              v-if="scope.row.productImage"
              :src="parseProductImage(scope.row.productImage)"
              fit="cover"
              style="width: 60px; height: 60px; border-radius: 4px;"
            >
              <div slot="error" class="image-error">
                <i class="el-icon-picture-outline"></i>
              </div>
            </el-image>
            <span v-else>-</span>
          </template>
        </el-table-column>
        <el-table-column label="商品名称" prop="productName" />
        <el-table-column label="单价" prop="price" width="120" />
        <el-table-column label="数量" prop="quantity" width="100" />
        <el-table-column label="小计" width="120">
          <template slot-scope="scope">
            ¥{{ (scope.row.price * scope.row.quantity).toFixed(2) }}
          </template>
        </el-table-column>
        <el-table-column label="发货方式" width="120">
          <template slot-scope="scope">
            <el-tag size="small" :type="scope.row.deliveryType === '1' ? 'success' : 'warning'">
              {{ scope.row.deliveryType === '1' ? '自动发货' : '人工发货' }}
            </el-tag>
          </template>
        </el-table-column>
      </el-table>

      <!-- 买家留言 -->
      <el-descriptions title="备注信息" :column="1" border style="margin-top: 20px;">
        <el-descriptions-item label="买家留言">{{ order.buyerMessage || '无' }}</el-descriptions-item>
        <el-descriptions-item label="卖家留言">{{ order.sellerMessage || '无' }}</el-descriptions-item>
      </el-descriptions>
    </el-card>
  </div>
</template>

<script>
import { getOrder } from "@/api/game/trade/order";

export default {
  name: "AdminOrderDetail",
  data() {
    return {
      loading: false,
      order: {
        orderProducts: []
      }
    };
  },
  created() {
    this.loadData();
  },
  methods: {
    loadData() {
      const orderId = this.$route.params.orderId;
      if (!orderId) {
        this.$message.error('订单ID缺失');
        this.goBack();
        return;
      }
      this.loading = true;
      getOrder(orderId).then(response => {
        this.order = response.data || { orderProducts: [] };
        this.loading = false;
      }).catch(err => {
        this.loading = false;
        this.$message.error('加载订单详情失败：' + (err.message || '未知错误'));
      });
    },
    /** 解析商品图片路径 */
    parseProductImage(image) {
      if (!image) return '';
      try {
        const arr = JSON.parse(image);
        if (Array.isArray(arr) && arr.length > 0) image = arr[0];
      } catch (e) {}
      if (image && !image.startsWith('http://') && !image.startsWith('https://')) {
        return process.env.VUE_APP_BASE_API + image;
      }
      return image;
    },
    goBack() {
      this.$router.back();
    }
  }
};
</script>

<style scoped>
.app-container {
  padding: 20px;
}
.image-error {
  display: flex;
  justify-content: center;
  align-items: center;
  width: 100%;
  height: 100%;
  background: #f5f7fa;
  color: #909399;
  font-size: 20px;
}
</style>
