<template>
  <div class="app-container">
    <el-card class="box-card">
      <div slot="header" class="clearfix">
        <span>我的钱包</span>
      </div>

      <el-row :gutter="20">
        <el-col :span="8">
          <div class="wallet-info">
            <div class="info-label">可用余额</div>
            <div class="info-value">¥ {{ wallet.balance || 0 }}</div>
          </div>
        </el-col>

        <el-col :span="8">
          <div class="wallet-info">
            <div class="info-label">冻结余额</div>
            <div class="info-value">¥ {{ wallet.frozenBalance || 0 }}</div>
          </div>
        </el-col>

        <el-col :span="8">
          <div class="wallet-info">
            <div class="info-label">累计充值</div>
            <div class="info-value">¥ {{ wallet.totalRecharge || 0 }}</div>
          </div>
        </el-col>
      </el-row>

      <el-row :gutter="20" style="margin-top: 20px;">
        <el-col :span="8">
          <div class="wallet-info">
            <div class="info-label">累计消费</div>
            <div class="info-value">¥ {{ wallet.totalConsumption || 0 }}</div>
          </div>
        </el-col>

        <el-col :span="8">
          <div class="wallet-info">
            <div class="info-label">钱包状态</div>
            <div class="info-value">
              <el-tag :type="wallet.status === '0' ? 'success' : 'danger'">
                {{ wallet.status === '0' ? '正常' : '冻结' }}
              </el-tag>
            </div>
          </div>
        </el-col>

        <el-col :span="8">
          <div class="wallet-info">
            <div class="info-label">支付密码</div>
            <div class="info-value">
              <el-tag :type="hasPayPwd ? 'success' : 'warning'" style="cursor: pointer;" @click="handleSetPassword">
                {{ hasPayPwd ? '已设置' : '未设置' }}
              </el-tag>
            </div>
          </div>
        </el-col>
      </el-row>

      <div style="margin-top: 30px; text-align: center;">
        <el-button
          type="primary"
          size="large"
          icon="el-icon-plus"
          @click="handleRecharge"
          v-hasPermi="['wallet:manage:recharge']"
        >充值</el-button>

        <el-button
          type="success"
          size="large"
          icon="el-icon-refresh"
          @click="refreshWallet"
        >刷新</el-button>
      </div>
    </el-card>

    <el-dialog title="钱包充值" :visible.sync="rechargeVisible" width="500px">
      <el-form ref="rechargeForm" :model="rechargeForm" label-width="80px">
        <el-form-item label="充值金额">
          <el-input-number
            v-model="rechargeForm.amount"
            :min="1"
            :max="10000"
            :precision="2"
            :step="10"
            placeholder="请输入充值金额"
          />
        </el-form-item>

        <el-form-item label="获得三角券">
          <span style="font-size: 18px; color: #f56c6c; font-weight: bold;">
            {{ rechargeForm.amount * 10 }}
          </span>
          <span style="color: #999;">（1 元 = 10 三角券）</span>
        </el-form-item>
      </el-form>

      <div slot="footer" class="dialog-footer">
        <el-button @click="rechargeVisible = false">取 消</el-button>
        <el-button type="primary" @click="submitRecharge">确 定</el-button>
      </div>
    </el-dialog>

    <el-dialog :title="hasPayPwd ? '修改支付密码' : '设置支付密码'" :visible.sync="passwordVisible" width="500px">
      <el-form ref="passwordForm" :model="passwordForm" :rules="passwordRules" label-width="100px">
        <el-form-item label="原密码" prop="oldPassword" v-if="hasPayPwd">
          <el-input v-model="passwordForm.oldPassword" type="password" placeholder="请输入原支付密码" show-password maxlength="6" />
        </el-form-item>
        <el-form-item label="新密码" prop="newPassword">
          <el-input v-model="passwordForm.newPassword" type="password" placeholder="请输入 6 位数字支付密码" show-password maxlength="6" />
        </el-form-item>
        <el-form-item label="确认密码" prop="confirmPassword">
          <el-input v-model="passwordForm.confirmPassword" type="password" placeholder="请再次输入新密码" show-password maxlength="6" />
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button @click="passwordVisible = false">取 消</el-button>
        <el-button type="primary" @click="submitPassword">确 定</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import { getMyWallet, recharge, setPayPassword } from "@/api/game/trade/wallet";

export default {
  name: "Wallet",
  data() {
    const equalToPassword = (rule, value, callback) => {
      if (this.passwordForm.newPassword !== value) {
        callback(new Error("两次输入的密码不一致"));
      } else {
        callback();
      }
    };
    const validatePayPassword = (rule, value, callback) => {
      if (!/^\d{6}$/.test(value)) {
        callback(new Error("支付密码必须为 6 位纯数字"));
      } else {
        callback();
      }
    };
    return {
      loading: true,
      rechargeVisible: false,
      passwordVisible: false,
      hasPayPwd: false,
      wallet: {
        balance: 0,
        frozenBalance: 0,
        totalRecharge: 0,
        totalConsumption: 0,
        status: '0'
      },
      rechargeForm: {
        amount: 10
      },
      passwordForm: {
        oldPassword: '',
        newPassword: '',
        confirmPassword: ''
      },
      passwordRules: {
        oldPassword: [
          { required: true, message: '请输入原支付密码', trigger: 'blur' },
          { pattern: /^\d{6}$/, message: '支付密码必须为 6 位数字', trigger: 'blur' }
        ],
        newPassword: [
          { required: true, message: '请输入新支付密码', trigger: 'blur' },
          { validator: validatePayPassword, trigger: 'blur' }
        ],
        confirmPassword: [
          { required: true, message: '请确认新密码', trigger: 'blur' },
          { validator: equalToPassword, trigger: 'blur' }
        ]
      }
    };
  },
  created() {
    this.getWallet();
  },
  methods: {
    getWallet() {
      getMyWallet().then(response => {
        this.wallet = response.data;
        this.hasPayPwd = response.data && response.data.payPassword;
      });
    },

    refreshWallet() {
      this.getWallet();
      this.$message.success('刷新成功');
    },

    handleRecharge() {
      this.rechargeForm.amount = 10;
      this.rechargeVisible = true;
    },

    submitRecharge() {
      if (this.rechargeForm.amount <= 0) {
        this.$message.error('充值金额必须大于 0');
        return;
      }

      recharge(this.rechargeForm.amount).then(response => {
        this.$message.success('充值成功');
        this.rechargeVisible = false;
        this.getWallet();
      });
    },

    handleSetPassword() {
      this.passwordForm = {
        oldPassword: '',
        newPassword: '',
        confirmPassword: ''
      };
      this.passwordVisible = true;
      this.$nextTick(() => {
        this.$refs.passwordForm && this.$refs.passwordForm.clearValidate();
      });
    },

    submitPassword() {
      this.$refs.passwordForm.validate(valid => {
        if (valid) {
          const oldPwd = this.hasPayPwd ? this.passwordForm.oldPassword : '';
          setPayPassword(oldPwd, this.passwordForm.newPassword).then(() => {
            this.$message.success(this.hasPayPwd ? '修改成功' : '设置成功');
            this.passwordVisible = false;
            this.getWallet();
          });
        }
      });
    }
  }
};
</script>

<style scoped>
.wallet-info {
  text-align: center;
  padding: 20px;
  background: #f5f7fa;
  border-radius: 4px;
}

.info-label {
  font-size: 14px;
  color: #909399;
  margin-bottom: 10px;
}

.info-value {
  font-size: 24px;
  color: #303133;
  font-weight: bold;
}
</style>
