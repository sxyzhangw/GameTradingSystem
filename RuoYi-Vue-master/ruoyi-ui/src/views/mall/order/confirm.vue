<template>
  <div class="order-confirm-container" v-loading="loading">
    <el-breadcrumb separator="/" class="breadcrumb">
      <el-breadcrumb-item :to="{ path: '/' }">首页</el-breadcrumb-item>
      <el-breadcrumb-item :to="{ path: '/game-trade/mall/list' }">商品列表</el-breadcrumb-item>
      <el-breadcrumb-item>确认订单</el-breadcrumb-item>
    </el-breadcrumb>

    <el-row :gutter="20">
      <el-col :span="16">
        <el-card class="address-card" shadow="never">
          <div slot="header">
            <span>收货信息</span>
          </div>
          <div class="address-info">
            <div class="address-detail">
              <span class="name">{{ userInfo.nickName || '未设置姓名' }}</span>
              <span class="phone">{{ userInfo.phonenumber || '未设置手机号' }}</span>
            </div>
            <div class="address-text">
              {{ userInfo.address || '请前往个人中心设置收货地址' }}
            </div>
          </div>
        </el-card>

        <el-card class="product-card" shadow="never">
          <div slot="header">
            <span>商品信息</span>
          </div>
          <div class="product-list">
            <div v-for="item in orderProducts" :key="item.cartId" class="product-item">
              <img :src="parseProductImage(item.productImage)" :alt="item.productName">
              <div class="product-info">
                <div class="product-name">{{ item.productName }}</div>
                <div class="product-meta">
                  <el-tag size="mini" type="info">{{ item.gameName }}</el-tag>
                  <el-tag size="mini" type="danger">{{ item.currencyUnit }}</el-tag>
                </div>
              </div>
              <div class="product-price">¥{{ calculateRMBPrice(item.price, item.gameId) }}</div>
              <div class="product-quantity">x{{ item.quantity }}</div>
              <div class="product-subtotal">¥{{ (calculateRMBPrice(item.price, item.gameId) * item.quantity).toFixed(2) }}</div>
            </div>
          </div>
        </el-card>

        <el-card class="message-card" shadow="never">
          <div slot="header">
            <span>买家留言</span>
          </div>
          <el-input
            v-model="buyerMessage"
            type="textarea"
            :rows="3"
            placeholder="请输入留言内容（选填）"
            maxlength="200"
            show-word-limit
          />
        </el-card>
      </el-col>

      <el-col :span="8">
        <el-card class="summary-card" shadow="never">
          <div slot="header">
            <span>订单金额</span>
          </div>
          <div class="summary-content">
            <div class="summary-item">
              <span class="label">商品总额</span>
              <span class="value">¥{{ totalPrice.toFixed(2) }}</span>
            </div>
            <div class="summary-item">
              <span class="label">平台服务费</span>
              <span class="value">¥{{ serviceFee.toFixed(2) }}</span>
            </div>
            <div class="summary-divider"></div>
            <div class="summary-item summary-total">
              <span class="label">实付金额</span>
              <span class="value total-price">¥{{ actualAmount.toFixed(2) }}</span>
            </div>
            <el-button
              type="danger"
              size="large"
              style="width: 100%; margin-top: 20px;"
              @click="handleSubmitOrder"
              :loading="submitting"
            >
              提交订单
            </el-button>
          </div>
        </el-card>
      </el-col>
    </el-row>
  </div>
</template>

<script>
import { listCart } from "@/api/game/trade/cart";
import { addOrder } from "@/api/game/trade/order";
import { getUserProfile } from "@/api/system/user";
import { listGame } from "@/api/game/info";

export default {
  name: "OrderConfirm",
  data() {
    return {
      loading: false,
      submitting: false,
      userInfo: {},
      orderProducts: [],
      buyerMessage: '',
      cartIds: [],
      gameList: []
    };
  },
  computed: {
    totalPrice() {
      return this.orderProducts.reduce((sum, item) => {
        const rmbPrice = this.calculateRMBPrice(item.price, item.gameId);
        return sum + (rmbPrice * item.quantity);
      }, 0);
    },
    serviceFee() {
      return this.totalPrice * 0.05;
    },
    actualAmount() {
      return this.totalPrice + this.serviceFee;
    }
  },
  created() {
    this.cartIds = this.$route.query.cartIds ? this.$route.query.cartIds.split(',').filter(id => id) : [];
    if (this.cartIds.length === 0) {
      this.$message.error('请选择要结算的商品');
      this.$router.back();
      return;
    }
    this.loadGameList();
    this.loadUserInfo();
    this.loadCartProducts();
  },
  methods: {
    loadGameList() {
      listGame().then(response => {
        this.gameList = response.rows || [];
      });
    },

    calculateRMBPrice(gameCoinPrice, gameId) {
      if (!gameCoinPrice) return 0;
      const game = this.gameList.find(g => g.gameId == gameId);
      if (!game || !game.exchangeRate) return parseFloat(gameCoinPrice);
      const rmbPrice = parseFloat(gameCoinPrice) / parseFloat(game.exchangeRate);
      return rmbPrice;
    },

    parseProductImage(image) {
      if (!image) return '';
      try {
        const arr = JSON.parse(image);
        if (Array.isArray(arr) && arr.length > 0) {
          image = arr[0];
        }
      } catch (e) {
        // 不是 JSON 格式，直接使用原值
      }
      if (image && !image.startsWith('http://') && !image.startsWith('https://')) {
        return process.env.VUE_APP_BASE_API + image;
      }
      return image;
    },

    loadUserInfo() {
      getUserProfile().then(response => {
        this.userInfo = response.data || {};
      }).catch(() => {
        this.userInfo = {};
      });
    },

    loadCartProducts() {
      this.loading = true;
      listCart().then(response => {
        const allCartItems = response.rows || [];
        this.orderProducts = allCartItems.filter(item =>
          this.cartIds.includes(String(item.cartId))
        );

        if (this.orderProducts.length === 0) {
          this.$message.error('未找到选中的商品');
          this.$router.back();
          return;
        }
        this.loading = false;
      }).catch(() => {
        this.loading = false;
        this.$message.error('加载商品信息失败');
        this.$router.back();
      });
    },

    handleSubmitOrder() {
      if (!this.orderProducts || this.orderProducts.length === 0) {
        this.$message.warning('请选择要结算的商品');
        return;
      }

      this.submitting = true;

      const orderData = {
        buyerMessage: this.buyerMessage,
        orderProducts: this.orderProducts.map(item => ({
          productId: item.productId,
          quantity: item.quantity
        }))
      };

      addOrder(orderData).then(response => {
        if (response.code === 200) {
          this.$message.success('订单创建成功');
          this.$router.push({
            name: 'UserOrders',
            query: { status: '00' }
          });
        } else {
          this.$message.error(response.msg || '订单创建失败');
          this.submitting = false;
        }
      }).catch(error => {
        this.$message.error(error.message || '订单创建失败');
        this.submitting = false;
      });
    }
  }
};
</script>

<style scoped lang="scss">
.order-confirm-container {
  padding: 20px;
  max-width: 1200px;
  margin: 0 auto;
}

.breadcrumb {
  margin-bottom: 20px;
}

.address-card,
.product-card,
.message-card,
.summary-card {
  margin-bottom: 20px;
}

.address-info {
  .address-detail {
    margin-bottom: 10px;

    .name {
      font-size: 16px;
      font-weight: bold;
      color: #303133;
      margin-right: 15px;
    }

    .phone {
      font-size: 14px;
      color: #606266;
    }
  }

  .address-text {
    font-size: 14px;
    color: #606266;
    line-height: 1.6;
  }
}

.product-list {
  .product-item {
    display: flex;
    align-items: center;
    padding: 15px 0;
    border-bottom: 1px solid #ebeef5;

    &:last-child {
      border-bottom: none;
    }

    img {
      width: 80px;
      height: 80px;
      object-fit: cover;
      border-radius: 4px;
      margin-right: 15px;
    }

    .product-info {
      flex: 1;

      .product-name {
        font-size: 14px;
        color: #303133;
        margin-bottom: 8px;
      }

      .product-meta {
        .el-tag {
          margin-right: 5px;
        }
      }
    }

    .product-price,
    .product-quantity,
    .product-subtotal {
      width: 100px;
      text-align: center;
      font-size: 14px;
      color: #606266;
    }

    .product-subtotal {
      color: #f56c6c;
      font-weight: bold;
    }
  }
}

.summary-card {
  .summary-content {
    .summary-item {
      display: flex;
      justify-content: space-between;
      margin-bottom: 16px;

      .label {
        color: #606266;
      }

      .value {
        color: #303133;
        font-weight: bold;
      }

      &.summary-total {
        .label {
          font-size: 16px;
          font-weight: bold;
        }

        .total-price {
          font-size: 24px;
          color: #f56c6c;
        }
      }
    }

    .summary-divider {
      height: 1px;
      background: #ebeef5;
      margin: 16px 0;
    }
  }
}
</style>
