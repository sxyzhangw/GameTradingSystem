<template>
  <div class="order-detail-container" v-loading="loading">
    <el-breadcrumb separator="/" class="breadcrumb">
      <el-breadcrumb-item :to="{ path: '/' }">首页</el-breadcrumb-item>
      <el-breadcrumb-item :to="{ name: 'UserOrders' }">我的订单</el-breadcrumb-item>
      <el-breadcrumb-item>订单详情</el-breadcrumb-item>
    </el-breadcrumb>

    <el-card class="detail-card" shadow="never">
      <div class="section">
        <div class="section-title">订单信息</div>
        <el-row :gutter="20">
          <el-col :span="12">
            <div class="info-item">
              <span class="info-label">订单编号：</span>
              <span class="info-value">{{ order.orderNo }}</span>
            </div>
          </el-col>
          <el-col :span="12">
            <div class="info-item">
              <span class="info-label">订单状态：</span>
              <el-tag :type="getStatusType(order.orderStatus)">{{ getStatusText(order.orderStatus) }}</el-tag>
            </div>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="12">
            <div class="info-item">
              <span class="info-label">创建时间：</span>
              <span class="info-value">{{ order.createTime }}</span>
            </div>
          </el-col>
          <el-col :span="12">
            <div class="info-item" v-if="order.paymentTime">
              <span class="info-label">支付时间：</span>
              <span class="info-value">{{ order.paymentTime }}</span>
            </div>
          </el-col>
        </el-row>
      </div>

      <div class="section">
        <div class="section-title">商品信息</div>
        <div v-for="item in order.orderProducts" :key="item.id" class="product-item">
          <el-image
            :src="parseProductImage(item.productImage)"
            fit="cover"
            style="width: 80px; height: 80px; margin-right: 15px; border-radius: 4px;"
          >
            <div slot="error" class="image-error">
              <i class="el-icon-picture-outline"></i>
              <span>无图片</span>
            </div>
          </el-image>
          <div class="product-info">
            <div class="product-name">{{ item.productName }}</div>
            <div class="product-meta">
              <span>单价：¥{{ item.price }}</span>
              <span>数量：x{{ item.quantity }}</span>
            </div>
          </div>
          <div class="product-subtotal">小计：¥{{ item.subtotal }}</div>
        </div>
        <div v-if="!order.orderProducts || order.orderProducts.length === 0" class="no-products">
          暂无商品信息
        </div>
      </div>

      <div class="section">
        <div class="section-title">订单金额</div>
        <el-row :gutter="20">
          <el-col :span="24">
            <div class="amount-item">
              <span class="amount-label">商品总额：</span>
              <span class="amount-value">¥{{ order.totalAmount }}</span>
            </div>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="24">
            <div class="amount-item">
              <span class="amount-label">平台服务费：</span>
              <span class="amount-value">¥{{ order.serviceFee }}</span>
            </div>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="24">
            <div class="amount-item total">
              <span class="amount-label">实付金额：</span>
              <span class="amount-value">¥{{ order.actualAmount }}</span>
            </div>
          </el-col>
        </el-row>
      </div>

      <div class="section" v-if="order.paymentMethod">
        <div class="section-title">支付信息</div>
        <el-row :gutter="20">
          <el-col :span="12">
            <div class="info-item">
              <span class="info-label">支付方式：</span>
              <span class="info-value">{{ getPaymentText(order.paymentMethod) }}</span>
            </div>
          </el-col>
        </el-row>
      </div>

      <div class="section" v-if="order.buyerMessage">
        <div class="section-title">买家留言</div>
        <div class="message-content">{{ order.buyerMessage }}</div>
      </div>

      <div class="section action-buttons">
        <el-button v-if="order.orderStatus === '00'" type="danger" @click="handlePay">去支付</el-button>
        <el-button v-if="order.orderStatus === '00'" @click="handleCancel">取消订单</el-button>
        <el-button v-if="order.orderStatus === '02'" type="primary" @click="handleConfirm">确认收货</el-button>
        <el-button @click="handleBack">返回订单列表</el-button>
      </div>
    </el-card>
  </div>
</template>

<script>
import { getOrderById, cancelOrder, confirmOrder } from "@/api/game/trade/order";

export default {
  name: "OrderDetail",
  data() {
    return {
      loading: false,
      orderId: null,
      order: {}
    };
  },
  created() {
    this.orderId = this.$route.query.id;
    if (this.orderId) {
      this.loadOrderDetail();
    }
  },
  methods: {
    loadOrderDetail() {
      this.loading = true;
      getOrderById(this.orderId).then(response => {
        this.order = response.data || {};
        this.loading = false;
      }).catch(() => {
        this.loading = false;
        this.$message.error('加载订单详情失败');
      });
    },

    parseProductImage(image) {
      if (!image) return '';
      try {
        const arr = JSON.parse(image);
        if (Array.isArray(arr) && arr.length > 0) {
          image = arr[0];
        }
      } catch (e) {}
      if (image && !image.startsWith('http://') && !image.startsWith('https://')) {
        return process.env.VUE_APP_BASE_API + image;
      }
      return image;
    },

    getStatusType(status) {
      const typeMap = {
        '00': 'warning',
        '01': '',
        '02': 'primary',
        '03': 'success',
        '10': 'info',
        '11': 'warning',
        '12': 'danger'
      };
      return typeMap[status] || '';
    },

    getStatusText(status) {
      const textMap = {
        '00': '待付款',
        '01': '待发货',
        '02': '待收货',
        '03': '已完成',
        '10': '已取消',
        '11': '退款中',
        '12': '已退款'
      };
      return textMap[status] || '未知';
    },

    getPaymentText(method) {
      const textMap = {
        'wallet': '钱包支付',
        'alipay': '支付宝',
        'wechat': '微信支付'
      };
      return textMap[method] || '未知';
    },

    handlePay() {
      this.$router.push({
        name: 'Pay',
        query: { orderId: this.orderId }
      });
    },

    handleCancel() {
      this.$prompt('请输入取消原因', '取消订单', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        inputPattern: /.+/,
        inputErrorMessage: '原因不能为空'
      }).then(({ value }) => {
        cancelOrder(this.orderId, value).then(() => {
          this.$message.success('取消成功');
          this.loadOrderDetail();
        });
      }).catch(() => {});
    },

    handleConfirm() {
      this.$confirm('确认已收到商品吗？', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(() => {
        confirmOrder(this.orderId).then(() => {
          this.$message.success('确认收货成功');
          this.loadOrderDetail();
        });
      }).catch(() => {});
    },

    handleBack() {
      this.$router.push({ name: 'UserOrders' });
    }
  }
};
</script>

