 <template>
  <div class="pay-container">
    <!-- 面包屑导航 -->
    <el-breadcrumb separator="/" class="breadcrumb">
      <el-breadcrumb-item :to="{ path: '/' }">首页</el-breadcrumb-item>
      <el-breadcrumb-item :to="{ path: '/game-trade/mall/list' }">商品列表</el-breadcrumb-item>
      <el-breadcrumb-item>支付</el-breadcrumb-item>
    </el-breadcrumb>

    <el-card class="pay-card" shadow="never">
      <div slot="header">
        <span>订单支付</span>
      </div>

      <div v-loading="loading" class="pay-content">
        <!-- 订单信息 -->
        <div class="order-info">
          <div class="info-item">
            <span class="label">订单编号：</span>
            <span class="value">{{ orderInfo.orderNo }}</span>
          </div>
          <div class="info-item">
            <span class="label">下单时间：</span>
            <span class="value">{{ orderInfo.createTime }}</span>
          </div>
          <div class="info-item">
            <span class="label">订单状态：</span>
            <el-tag type="warning">待支付</el-tag>
          </div>
        </div>

        <el-divider></el-divider>

        <!-- 支付金额 -->
        <div class="pay-amount">
          <div class="amount-label">支付金额</div>
          <div class="amount-value">
            <span class="symbol">¥</span>
            <span class="number">{{ orderInfo.actualAmount }}</span>
          </div>
        </div>

        <el-divider></el-divider>

        <!-- 支付方式选择 -->
        <div class="payment-methods">
          <div class="method-title">选择支付方式</div>
          <div class="method-list">
            <div
              class="method-item"
              :class="{ active: selectedMethod === 'wallet' }"
              @click="selectedMethod = 'wallet'"
            >
              <div class="method-icon">
                <i class="el-icon-wallet"></i>
              </div>
              <div class="method-info">
                <div class="method-name">钱包支付</div>
                <div class="method-desc">使用钱包余额支付</div>
              </div>
              <div class="method-balance">
                余额：¥{{ walletBalance.toFixed(2) }}
              </div>
            </div>

            <div
              class="method-item"
              :class="{ active: selectedMethod === 'alipay' }"
              @click="selectedMethod = 'alipay'"
            >
              <div class="method-icon alipay">
                <i class="el-icon-money"></i>
              </div>
              <div class="method-info">
                <div class="method-name">支付宝</div>
                <div class="method-desc">推荐使用支付宝扫码支付</div>
              </div>
            </div>

            <div
              class="method-item"
              :class="{ active: selectedMethod === 'wechat' }"
              @click="selectedMethod = 'wechat'"
            >
              <div class="method-icon wechat">
                <i class="el-icon-chat-dot-round"></i>
              </div>
              <div class="method-info">
                <div class="method-name">微信支付</div>
                <div class="method-desc">使用微信扫码支付</div>
              </div>
            </div>
          </div>
        </div>

        <!-- 钱包支付密码输入 -->
        <div v-if="selectedMethod === 'wallet'" class="password-section">
          <el-form :model="passwordForm" :rules="passwordRules" ref="passwordForm">
            <el-form-item label="支付密码" prop="payPassword">
              <el-input
                v-model="passwordForm.payPassword"
                type="password"
                placeholder="请输入支付密码"
                show-password
                maxlength="6"
              />
            </el-form-item>
          </el-form>
        </div>

        <!-- 倒计时 -->
        <div class="countdown-section">
          <el-alert
            title="请在 15 分钟内完成支付，超时订单将自动取消"
            type="warning"
            :closable="false"
            show-icon
          >
            <template slot="default">
              剩余时间：<span class="countdown-time">{{ countdownText }}</span>
            </template>
          </el-alert>
        </div>

        <!-- 支付按钮 -->
        <div class="pay-actions">
          <el-button size="large" @click="handleCancel">取消支付</el-button>
          <el-button
            type="danger"
            size="large"
            @click="handlePay"
            :disabled="paying || !selectedMethod"
          >
            {{ paying ? '支付中...' : '确认支付' }}
          </el-button>
        </div>
      </div>
    </el-card>
  </div>
</template>

<script>
import { getMyWallet } from "@/api/game/trade/wallet";
import { getOrderById, payOrder } from "@/api/game/trade/order";

export default {
  name: "Pay",
  data() {
    return {
      loading: false,
      paying: false,
      orderId: '',
      orderInfo: {
        orderNo: '',
        actualAmount: 0,
        createTime: ''
      },
      selectedMethod: 'wallet',
      walletBalance: 0,
      countdown: 900,
      countdownTimer: null,
      passwordForm: {
        payPassword: ''
      },
      passwordRules: {
        payPassword: [
          { required: true, message: '请输入支付密码', trigger: 'blur' },
          { min: 6, max: 6, message: '支付密码为 6 位数字', trigger: 'blur' }
        ]
      }
    };
  },
  computed: {
    countdownText() {
      const minutes = Math.floor(this.countdown / 60);
      const seconds = this.countdown % 60;
      return `${String(minutes).padStart(2, '0')}:${String(seconds).padStart(2, '0')}`;
    }
  },
  created() {
    this.orderId = this.$route.query.orderId;
    if (!this.orderId) {
      this.$message.error('订单 ID 不能为空');
      this.$router.back();
      return;
    }

    this.loadOrderInfo();
    this.loadWalletBalance();
    this.startCountdown();
  },
  beforeDestroy() {
    if (this.countdownTimer) {
      clearInterval(this.countdownTimer);
    }
  },
  methods: {
    /** 加载订单信息 */
    loadOrderInfo() {
      this.loading = true;
      getOrderById(this.orderId).then(response => {
        this.orderInfo = response.data || {};
        this.loading = false;
      }).catch(() => {
        this.$message.error('加载订单信息失败');
        this.loading = false;
        this.$router.back();
      });
    },

    /** 加载钱包余额 */
    loadWalletBalance() {
      getMyWallet().then(response => {
        this.walletBalance = response.data ? response.data.balance : 0;
      }).catch(() => {
        this.walletBalance = 0;
      });
    },

    /** 开始倒计时 */
    startCountdown() {
      this.countdownTimer = setInterval(() => {
        if (this.countdown > 0) {
          this.countdown--;
        } else {
          clearInterval(this.countdownTimer);
          this.$message.error('支付超时，订单已取消');
          this.$router.push({ name: 'UserOrders' });
        }
      }, 1000);
    },

    /** 取消支付 */
    handleCancel() {
      this.$confirm('确定要取消支付吗？', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '继续支付',
        type: 'warning'
      }).then(() => {
        this.$router.push({ name: 'UserOrders' });
      }).catch(() => {});
    },

    /** 确认支付 */
    handlePay() {
      if (!this.selectedMethod) {
        this.$message.warning('请选择支付方式');
        return;
      }

      if (this.selectedMethod !== 'wallet' && this.selectedMethod !== 'alipay' && this.selectedMethod !== 'wechat') {
        this.$message.warning('暂不支持该支付方式');
        return;
      }

      if (this.selectedMethod === 'wallet') {
        this.$refs.passwordForm.validate(valid => {
          if (valid) {
            this.submitPayment();
          }
        });
      } else {
        this.$message.warning('支付宝和微信支付功能暂未开放');
      }
    },

    /** 提交支付 */
        submitPayment() {
          this.paying = true;

          if (this.selectedMethod === 'wallet' && this.walletBalance < this.orderInfo.actualAmount) {
            this.$message.warning('钱包余额不足，请先充值');
            this.paying = false;
            return;
          }

          const payData = {
            paymentMethod: this.selectedMethod,
            payPassword: this.selectedMethod === 'wallet' ? this.passwordForm.payPassword : ''
          };

          payOrder(this.orderId, payData).then(response => {
            if (response.code === 200) {
              this.$message.success('支付成功');

              if (this.countdownTimer) {
                clearInterval(this.countdownTimer);
              }

              // 跳转时带上时间戳，强制刷新订单列表
              this.$router.push({
                name: 'UserOrders',
                query: { refresh: new Date().getTime() }
              });
            } else {
              this.$message.error(response.msg || '支付失败');
              this.paying = false;
            }
          }).catch(error => {
            this.$message.error(error.message || '支付失败');
            this.paying = false;
          });
        }
  }
};
</script>

<style scoped lang="scss">
.pay-container {
  padding: 20px;
  max-width: 800px;
  margin: 0 auto;
}

.breadcrumb {
  margin-bottom: 20px;
}

.pay-card {
  .pay-content {
    .order-info {
      .info-item {
        display: flex;
        margin-bottom: 12px;

        .label {
          color: #909399;
          min-width: 100px;
        }

        .value {
          color: #303133;
        }
      }
    }

    .pay-amount {
      text-align: center;
      padding: 30px 0;

      .amount-label {
        font-size: 16px;
        color: #606266;
        margin-bottom: 16px;
      }

      .amount-value {
        .symbol {
          font-size: 24px;
          color: #f56c6c;
        }

        .number {
          font-size: 48px;
          font-weight: bold;
          color: #f56c6c;
        }
      }
    }

    .payment-methods {
      .method-title {
        font-size: 16px;
        color: #303133;
        margin-bottom: 16px;
        font-weight: bold;
      }

      .method-list {
        display: flex;
        flex-direction: column;
        gap: 12px;

        .method-item {
          display: flex;
          align-items: center;
          padding: 16px;
          border: 2px solid #ebeef5;
          border-radius: 8px;
          cursor: pointer;
          transition: all 0.3s;

          &:hover {
            border-color: #409EFF;
          }

          &.active {
            border-color: #409EFF;
            background: #ecf5ff;
          }

          .method-icon {
            width: 48px;
            height: 48px;
            display: flex;
            align-items: center;
            justify-content: center;
            background: #409EFF;
            color: #fff;
            font-size: 24px;
            border-radius: 8px;
            margin-right: 16px;

            &.alipay {
              background: #1677FF;
            }

            &.wechat {
              background: #07C160;
            }
          }

          .method-info {
            flex: 1;

            .method-name {
              font-size: 16px;
              color: #303133;
              margin-bottom: 4px;
            }

            .method-desc {
              font-size: 12px;
              color: #909399;
            }
          }

          .method-balance {
            color: #909399;
            font-size: 14px;
          }
        }
      }
    }

    .password-section {
      margin-top: 20px;
      padding: 20px;
      background: #f5f7fa;
      border-radius: 8px;
    }

    .countdown-section {
      margin-top: 20px;

      .countdown-time {
        color: #f56c6c;
        font-weight: bold;
        font-size: 16px;
      }
    }

    .pay-actions {
      display: flex;
      justify-content: flex-end;
      gap: 12px;
      margin-top: 30px;
      padding-top: 20px;
      border-top: 1px solid #ebeef5;
    }
  }
}
</style>
