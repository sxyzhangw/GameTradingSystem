<template>
  <div class="cart-container">
    <!-- 面包屑导航 -->
    <el-breadcrumb separator="/" class="breadcrumb">
      <el-breadcrumb-item :to="{ path: '/' }">首页</el-breadcrumb-item>
      <el-breadcrumb-item>购物车</el-breadcrumb-item>
    </el-breadcrumb>

    <el-row :gutter="20">
      <!-- 购物车列表 -->
      <el-col :span="18">
        <el-card class="cart-card" shadow="never">
          <div slot="header" class="card-header">
            <span>购物车（{{ cartList.length }}）</span>
            <el-button
              type="danger"
              size="mini"
              icon="el-icon-delete"
              @click="handleClearCart"
              :disabled="cartList.length === 0"
            >清空购物车</el-button>
          </div>

          <div v-loading="loading">
            <el-empty v-if="cartList.length === 0" description="购物车是空的">
              <el-button type="primary" @click="handleGoShopping">去购物</el-button>
            </el-empty>

            <div v-else>
              <!-- 全选栏 -->
              <div class="cart-header">
                <el-checkbox
                  v-model="allChecked"
                  @change="handleCheckAll"
                >全选</el-checkbox>
                <span class="header-item header-product">商品信息</span>
                <span class="header-item header-price">单价</span>
                <span class="header-item header-quantity">数量</span>
                <span class="header-item header-subtotal">小计</span>
                <span class="header-item header-action">操作</span>
              </div>

              <!-- 购物车商品列表 -->
              <div
                v-for="item in cartList"
                :key="item.cartId"
                class="cart-item"
              >
                <el-checkbox
                  v-model="item.checked"
                  :true-label="'1'"
                  :false-label="'0'"
                  @change="handleCheckItem(item)"
                />
                <div class="item-product">
                  <img :src="item.productImage ? JSON.parse(item.productImage)[0] : '/img/default-product.png'" :alt="item.productName">
                  <div class="product-info">
                    <div class="product-name" @click="handleProductClick(item)">{{ item.productName }}</div>
                    <div class="product-meta">
                      <el-tag size="mini" type="info">{{ item.gameName }}</el-tag>
                      <el-tag size="mini" type="danger">{{ item.currencyUnit }}</el-tag>
                    </div>
                    <div class="product-status" v-if="item.productStatus !== '0'">
                      <el-tag size="mini" type="danger">已下架</el-tag>
                    </div>
                  </div>
                </div>
                <div class="item-price">¥{{ item.price }}</div>
                <div class="item-quantity">
                  <el-input-number
                    v-model="item.quantity"
                    :min="1"
                    :max="99"
                    size="mini"
                    @change="handleQuantityChange(item)"
                    :disabled="item.productStatus !== '0'"
                  />
                </div>
                <div class="item-subtotal">¥{{ (item.price * item.quantity).toFixed(2) }}</div>
                <div class="item-action">
                  <el-button
                    type="danger"
                    size="mini"
                    icon="el-icon-delete"
                    @click="handleDeleteItem(item)"
                  >删除</el-button>
                </div>
              </div>
            </div>
          </div>
        </el-card>
      </el-col>

      <!-- 结算栏 -->
      <el-col :span="6">
        <el-card class="summary-card" shadow="never">
          <div slot="header">
            <span>结算</span>
          </div>
          <div class="summary-content">
            <div class="summary-item">
              <span class="label">已选商品</span>
              <span class="value">{{ checkedCount }} 件</span>
            </div>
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
              @click="handleCheckout"
              :disabled="checkedCount === 0"
            >
              结算（{{ checkedCount }}）
            </el-button>
          </div>
        </el-card>
      </el-col>
    </el-row>
  </div>
</template>

<script>
import { listCart, delCart, updateCartQuantity, updateCartChecked, checkAll, clearCart } from "@/api/game/trade/cart";

export default {
  name: "Cart",
  data() {
    return {
      loading: false,
      cartList: [],
      allChecked: false
    };
  },
  computed: {
    checkedCount() {
      return this.cartList.filter(item => item.checked === '1').length;
    },
    totalPrice() {
      return this.cartList
        .filter(item => item.checked === '1')
        .reduce((sum, item) => sum + (item.price * item.quantity), 0);
    },
    serviceFee() {
      return this.totalPrice * 0.05;
    },
    actualAmount() {
      return this.totalPrice + this.serviceFee;
    }
  },
  created() {
    this.getCartList();
  },
  methods: {
    /** 去购物 */
    handleGoShopping() {
      this.$router.push({ name: 'ProductList' });
    },

    /** 点击商品名称跳转详情 */
    handleProductClick(item) {
      this.$router.push({
        name: 'ProductDetail',
        query: { id: item.productId }
      });
    },

    /** 查询购物车列表 */
    getCartList() {
      this.loading = true;
      listCart().then(response => {
        this.cartList = response.rows || [];
        this.updateAllChecked();
        this.loading = false;
      }).catch(() => {
        this.loading = false;
      });
    },

    /** 全选 */
    handleCheckAll() {
      const checked = this.allChecked ? '1' : '0';
      checkAll({ checked }).then(() => {
        this.cartList.forEach(item => {
          item.checked = checked;
        });
      });
    },

    /** 单选 */
    handleCheckItem(item) {
      updateCartChecked(item).then(() => {
        this.updateAllChecked();
      });
    },

    /** 更新全选状态 */
    updateAllChecked() {
      if (this.cartList.length === 0) {
        this.allChecked = false;
      } else {
        this.allChecked = this.cartList.every(item => item.checked === '1');
      }
    },

    /** 数量变化 */
    handleQuantityChange(item) {
      updateCartQuantity(item).then(() => {
        this.$message.success('数量已更新');
      });
    },

    /** 删除商品 */
    handleDeleteItem(item) {
      this.$confirm('确定要删除该商品吗？', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(() => {
        delCart([item.cartId]).then(() => {
          this.$message.success('删除成功');
          this.getCartList();
        });
      }).catch(() => {});
    },

    /** 清空购物车 */
    handleClearCart() {
      this.$confirm('确定要清空购物车吗？', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(() => {
        clearCart().then(() => {
          this.$message.success('清空成功');
          this.getCartList();
        });
      }).catch(() => {});
    },

    /** 结算 */
    handleCheckout() {
      const checkedItems = this.cartList.filter(item => item.checked === '1');
      if (checkedItems.length === 0) {
        this.$message.warning('请选择要结算的商品');
        return;
      }

      // 跳转到确认订单页面
      this.$router.push({
        name: 'OrderConfirm',
        query: {
          cartIds: checkedItems.map(item => item.cartId).join(',')
        }
      });
    }
  }
};
</script>

<style scoped lang="scss">
.cart-container {
  padding: 20px;
  max-width: 1200px;
  margin: 0 auto;
}

.breadcrumb {
  margin-bottom: 20px;
}

.cart-card {
  .card-header {
    display: flex;
    justify-content: space-between;
    align-items: center;
  }
}

.cart-header {
  display: flex;
  align-items: center;
  padding: 12px 16px;
  background: #f5f7fa;
  border-radius: 4px;
  margin-bottom: 12px;
  font-weight: bold;
  color: #606266;

  .header-item {
    text-align: center;
  }

  .header-product {
    flex: 2;
    text-align: left;
    padding-left: 20px;
  }

  .header-price,
  .header-quantity,
  .header-subtotal {
    flex: 1;
  }

  .header-action {
    width: 80px;
  }
}

.cart-item {
  display: flex;
  align-items: center;
  padding: 16px;
  background: #fff;
  border: 1px solid #ebeef5;
  border-radius: 4px;
  margin-bottom: 12px;
  transition: all 0.3s;

  &:hover {
    box-shadow: 0 2px 8px rgba(0, 0, 0, 0.1);
  }

  .item-product {
    flex: 2;
    display: flex;
    align-items: center;
    padding-left: 12px;

    img {
      width: 80px;
      height: 80px;
      object-fit: cover;
      border-radius: 4px;
      margin-right: 12px;
    }

    .product-info {
      flex: 1;

      .product-name {
        font-size: 14px;
        color: #303133;
        margin-bottom: 8px;
        cursor: pointer;

        &:hover {
          color: #409EFF;
        }
      }

      .product-meta {
        margin-bottom: 4px;

        .el-tag {
          margin-right: 5px;
        }
      }
    }
  }

  .item-price,
  .item-quantity,
  .item-subtotal {
    flex: 1;
    text-align: center;
    font-size: 14px;
    color: #303133;
  }

  .item-subtotal {
    color: #f56c6c;
    font-weight: bold;
  }

  .item-action {
    width: 80px;
    text-align: center;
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
