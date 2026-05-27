<template>
  <div class="user-orders-container">
    <!-- 面包屑导航 -->
    <el-breadcrumb separator="/" class="breadcrumb">
      <el-breadcrumb-item :to="{ path: '/' }">首页</el-breadcrumb-item>
      <el-breadcrumb-item>我的订单</el-breadcrumb-item>
    </el-breadcrumb>

    <el-card class="orders-card" shadow="never">
      <!-- 订单状态选项卡 -->
      <div class="status-tabs">
        <el-button :type="activeStatus === '' ? 'primary' : ''" @click="handleStatusChange('')">全部订单</el-button>
        <el-button :type="activeStatus === '00' ? 'primary' : ''" @click="handleStatusChange('00')">待付款</el-button>
        <el-button :type="activeStatus === '01' ? 'primary' : ''" @click="handleStatusChange('01')">待发货</el-button>
        <el-button :type="activeStatus === '02' ? 'primary' : ''" @click="handleStatusChange('02')">待收货</el-button>
        <el-button :type="activeStatus === '03' ? 'primary' : ''" @click="handleStatusChange('03')">已完成</el-button>
        <el-button :type="activeStatus === '10' ? 'primary' : ''" @click="handleStatusChange('10')">已取消</el-button>
      </div>

      <!-- 订单列表 -->
      <div class="order-list" v-loading="loading">
        <div v-if="orderList.length > 0">
          <div v-for="order in orderList" :key="order.orderId" class="order-item">
            <!-- 订单头部 -->
            <div class="order-header">
              <div class="header-left">
                <span class="order-time">{{ order.createTime }}</span>
                <span class="order-no">订单号：{{ order.orderNo }}</span>
              </div>
              <div class="header-right">
                <el-tag :type="getStatusType(order.orderStatus)">{{ getStatusText(order.orderStatus) }}</el-tag>
              </div>
            </div>

            <!-- 订单商品列表 -->
            <div class="order-body">
              <div class="order-products">
                <div class="product-info">商品名称</div>
                <div class="product-price">单价</div>
                <div class="product-quantity">数量</div>
                <div class="product-subtotal">小计</div>
              </div>
              <div v-for="item in order.orderProducts" :key="item.id" class="order-product-item">
                <div class="product-info">
                  <el-image
                    :src="parseProductImage(item.productImage)"
                    fit="cover"
                    style="width: 60px; height: 60px; margin-right: 10px; vertical-align: middle; border-radius: 4px;"
                  >
                    <div slot="error" class="image-error">
                      <i class="el-icon-picture-outline"></i>
                    </div>
                  </el-image>
                  <span>{{ item.productName }}</span>
                </div>
                <div class="product-price">¥{{ item.price }}</div>
                <div class="product-quantity">x{{ item.quantity }}</div>
                <div class="product-subtotal">¥{{ item.subtotal }}</div>
              </div>
            </div>

            <!-- 订单底部 -->
            <div class="order-footer">
              <div class="footer-left">
                共 {{ order.orderProducts ? order.orderProducts.length : 0 }} 件商品
              </div>
              <div class="footer-right">
                <span class="total-label">订单总额：</span>
                <span class="total-price">¥{{ order.actualAmount }}</span>
                <div class="actions">
                  <el-button v-if="order.orderStatus === '00'" type="danger" size="small" @click="handlePay(order)">去支付</el-button>
                  <el-button v-if="order.orderStatus === '00'" size="small" @click="handleCancel(order)">取消订单</el-button>
                  <el-button v-if="order.orderStatus === '02'" type="primary" size="small" @click="handleConfirm(order)">确认收货</el-button>
                  <el-button size="small" @click="handleView(order)">查看详情</el-button>
                  <el-button v-if="order.orderStatus === '10' || order.orderStatus === '03'" type="danger" size="small" @click="handleDelete(order)">删除</el-button>
                </div>
              </div>
            </div>
          </div>
        </div>
        <el-empty v-else description="暂无订单数据" />
      </div>

      <!-- 分页 -->
      <pagination
        v-show="total > 0"
        :total="total"
        :page.sync="queryParams.pageNum"
        :limit.sync="queryParams.pageSize"
        @pagination="getList"
      />
    </el-card>
  </div>
</template>

<script>
import { listOrder, cancelOrder, confirmOrder, delOrder } from "@/api/game/trade/order";

export default {
  name: "UserOrders",
  data() {
    return {
      loading: false,
      orderList: [],
      total: 0,
      activeStatus: '',
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        orderStatus: undefined
      }
    };
  },
  created() {
    this.activeStatus = this.$route.query.status || '';
    this.queryParams.orderStatus = this.activeStatus;
    this.getList();
  },
  watch: {
    '$route.query.refresh': {
      handler() {
        this.getList();
      }
    }
  },

  methods: {
    /** 解析商品图片路径 */
    parseProductImage(image) {
      if (!image) return '';
      // 兼容 JSON 数组格式
      try {
        const arr = JSON.parse(image);
        if (Array.isArray(arr) && arr.length > 0) {
          image = arr[0];
        }
      } catch (e) {
        // 不是 JSON 格式，直接使用原值
      }
      // 若依框架图片路径处理：相对路径自动拼接基础路径
      if (image && !image.startsWith('http://') && !image.startsWith('https://')) {
        return process.env.VUE_APP_BASE_API + image;
      }
      return image;
    },

    /** 获取订单列表 */
    getList() {
      this.loading = true;
      this.queryParams.orderStatus = this.activeStatus;
      listOrder(this.queryParams).then(response => {
        this.orderList = response.rows || [];
        this.total = response.total || 0;
        this.loading = false;
      }).catch(() => {
        this.loading = false;
      });
    },

    /** 切换订单状态 */
    handleStatusChange(status) {
      this.activeStatus = status;
      this.queryParams.pageNum = 1;
      this.getList();
    },

    /** 去支付 */
    handlePay(order) {
      this.$router.push({
        name: 'Pay',
        query: { orderId: order.orderId }
      });
    },

    /** 取消订单 */
    handleCancel(order) {
      this.$prompt('请输入取消原因', '取消订单', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        inputPattern: /.+/,
        inputErrorMessage: '原因不能为空'
      }).then(({ value }) => {
        cancelOrder(order.orderId, value).then(() => {
          this.$message.success('取消成功');
          this.getList();
        });
      }).catch(() => {});
    },

    /** 确认收货 */
    handleConfirm(order) {
      this.$confirm('确认已收到商品吗？', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(() => {
        confirmOrder(order.orderId).then(() => {
          this.$message.success('确认收货成功');
          this.getList();
        });
      }).catch(() => {});
    },

    /** 查看详情 */
    handleView(order) {
      this.$router.push({
        name: 'OrderDetail',
        query: { id: order.orderId }
      });
    },

    /** 删除订单 */
    handleDelete(order) {
      this.$confirm('确定要删除该订单吗？', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(() => {
        delOrder([order.orderId]).then(() => {
          this.$message.success('删除成功');
          this.getList();
        });
      }).catch(() => {});
    },

    /** 获取状态类型 */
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

    /** 获取状态文本 */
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
    }
  }
};
</script>

<style scoped lang="scss">
.user-orders-container {
  padding: 20px;
}

.breadcrumb {
  margin-bottom: 20px;
}

.orders-card {
  .status-tabs {
    margin-bottom: 20px;
    padding-bottom: 20px;
    border-bottom: 1px solid #ebeef5;

    .el-button {
      margin-right: 10px;
    }
  }
}

.order-list {
  .order-item {
    border: 1px solid #ebeef5;
    border-radius: 4px;
    margin-bottom: 20px;
    overflow: hidden;

    .order-header {
      display: flex;
      justify-content: space-between;
      align-items: center;
      padding: 12px 20px;
      background: #f5f7fa;
      border-bottom: 1px solid #ebeef5;

      .header-left {
        .order-time {
          color: #909399;
          margin-right: 20px;
        }

        .order-no {
          color: #606266;
        }
      }
    }

    .order-body {
      padding: 20px;

      .order-products {
        display: flex;
        align-items: center;
        padding: 10px 0;
        border-bottom: 1px solid #ebeef5;
        font-weight: bold;
        color: #909399;
        font-size: 12px;

        .product-info {
          flex: 2;
        }

        .product-price,
        .product-quantity,
        .product-subtotal {
          flex: 1;
          text-align: center;
        }
      }

      .order-product-item {
        display: flex;
        align-items: center;
        padding: 15px 0;
        border-bottom: 1px solid #f0f0f0;
        font-size: 14px;

        &:last-child {
          border-bottom: none;
        }

        .product-info {
          flex: 2;
          display: flex;
          align-items: center;
          color: #303133;
        }

        .product-price,
        .product-quantity,
        .product-subtotal {
          flex: 1;
          text-align: center;
          color: #606266;
        }

        .product-subtotal {
          color: #f56c6c;
          font-weight: bold;
        }
      }
    }

    .order-footer {
      display: flex;
      justify-content: space-between;
      align-items: center;
      padding: 12px 20px;
      background: #fafafa;
      border-top: 1px solid #ebeef5;

      .footer-left {
        color: #606266;
      }

      .footer-right {
        display: flex;
        align-items: center;

        .total-label {
          margin-right: 5px;
          color: #606266;
        }

        .total-price {
          color: #f56c6c;
          font-size: 18px;
          font-weight: bold;
          margin-right: 20px;
        }

        .actions {
          .el-button {
            margin-left: 10px;
          }
        }
      }
    }
  }
}

.image-error {
  display: flex;
  align-items: center;
  justify-content: center;
  width: 100%;
  height: 100%;
  background: #f5f7fa;
  color: #909399;
  font-size: 20px;
}
</style>
