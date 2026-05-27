<template>
  <div class="app-container home">
    <!-- 欢迎横幅 -->
    <el-row :gutter="20">
      <el-col :span="24">
        <div class="welcome-banner">
          <h1 class="welcome-title">
            <i class="el-icon-trophy" style="color: #f5a623;"></i>
            游戏交易系统管理平台
          </h1>
          <p class="welcome-desc">基于若依框架开发的游戏虚拟商品交易平台，支持多游戏、多货币、智能推荐</p>
          <div class="version-tags">
            <el-tag type="success" size="medium">v{{ version }}</el-tag>
            <el-tag type="warning" size="medium" style="margin-left: 10px;">Spring Boot 4.x</el-tag>
            <el-tag type="info" size="medium" style="margin-left: 10px;">Vue 2.x</el-tag>
            <el-tag type="danger" size="medium" style="margin-left: 10px;">本科毕业设计</el-tag>
          </div>
        </div>
      </el-col>
    </el-row>

    <el-divider />

    <!-- 系统功能概览 -->
    <el-row :gutter="20" style="margin-bottom: 20px;">
      <el-col :xs="24" :sm="12" :md="6">
        <el-card class="feature-card" shadow="hover">
          <div class="feature-icon" style="background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);">
            <i class="el-icon-shopping-cart-full"></i>
          </div>
          <h3 class="feature-title">商城管理</h3>
          <p class="feature-desc">商品上架、订单管理、交易流水、库存监控</p>
        </el-card>
      </el-col>
      <el-col :xs="24" :sm="12" :md="6">
        <el-card class="feature-card" shadow="hover">
          <div class="feature-icon" style="background: linear-gradient(135deg, #f093fb 0%, #f5576c 100%);">
            <i class="el-icon-gamepad"></i>
          </div>
          <h3 class="feature-title">游戏联动</h3>
          <p class="feature-desc">多游戏支持、动态分类、汇率折算、实时同步</p>
        </el-card>
      </el-col>
      <el-col :xs="24" :sm="12" :md="6">
        <el-card class="feature-card" shadow="hover">
          <div class="feature-icon" style="background: linear-gradient(135deg, #4facfe 0%, #00f2fe 100%);">
            <i class="el-icon-chat-dot-round"></i>
          </div>
          <h3 class="feature-title">AI 客服</h3>
          <p class="feature-desc">智能问答、交易咨询、售后支持、24小时在线</p>
        </el-card>
      </el-col>
      <el-col :xs="24" :sm="12" :md="6">
        <el-card class="feature-card" shadow="hover">
          <div class="feature-icon" style="background: linear-gradient(135deg, #fa709a 0%, #fee140 100%);">
            <i class="el-icon-data-analysis"></i>
          </div>
          <h3 class="feature-title">推荐算法</h3>
          <p class="feature-desc">混合推荐、猜你喜欢、看了又看、买了又买</p>
        </el-card>
      </el-col>
    </el-row>

    <!-- 技术架构 -->
    <el-row :gutter="20" style="margin-bottom: 20px;">
      <el-col :xs="24" :sm="24" :md="12">
        <el-card class="tech-card">
          <div slot="header">
            <i class="el-icon-cpu"></i> 技术架构
          </div>
          <div class="tech-list">
            <div class="tech-item">
              <span class="tech-label">后端框架</span>
              <el-tag size="mini">Spring Boot 4.x</el-tag>
              <el-tag size="mini" type="success">MyBatis</el-tag>
              <el-tag size="mini" type="warning">Spring Security</el-tag>
            </div>
            <div class="tech-item">
              <span class="tech-label">前端框架</span>
              <el-tag size="mini">Vue 2.x</el-tag>
              <el-tag size="mini" type="success">Element UI</el-tag>
              <el-tag size="mini" type="warning">Vuex</el-tag>
            </div>
            <div class="tech-item">
              <span class="tech-label">数据存储</span>
              <el-tag size="mini">MySQL 8.x</el-tag>
              <el-tag size="mini" type="success">Redis</el-tag>
              <el-tag size="mini" type="warning">Druid</el-tag>
            </div>
            <div class="tech-item">
              <span class="tech-label">创新功能</span>
              <el-tag size="mini" type="danger">AI 客服</el-tag>
              <el-tag size="mini" type="danger">推荐算法</el-tag>
              <el-tag size="mini" type="danger">多货币</el-tag>
            </div>
          </div>
        </el-card>
      </el-col>
      <el-col :xs="24" :sm="24" :md="12">
        <el-card class="project-card">
          <div slot="header">
            <i class="el-icon-document"></i> 项目信息
          </div>
          <div class="project-info">
            <p><i class="el-icon-school"></i> <b>项目名称：</b>游戏虚拟商品交易平台</p>
            <p><i class="el-icon-user"></i> <b>项目类型：</b>本科毕业设计</p>
            <p><i class="el-icon-date"></i> <b>开发时间：</b>2026 年</p>
            <p><i class="el-icon-tickets"></i> <b>核心功能：</b></p>
            <ul class="feature-list">
              <li>✅ 多游戏虚拟商品交易（CSGO、LOL、原神等）</li>
              <li>✅ 动态游戏配置（分类、品质、汇率）</li>
              <li>✅ 智能推荐算法（混合推荐策略）</li>
              <li>✅ AI 智能客服（自动问答）</li>
              <li>✅ 多货币体系（游戏币↔人民币）</li>
              <li>✅ 完整交易流程（购物车→下单→支付→发货）</li>
            </ul>
          </div>
        </el-card>
      </el-col>
    </el-row>

    <!-- 系统统计 -->
    <el-row :gutter="20">
      <el-col :xs="24" :sm="8">
        <el-card class="stat-card" shadow="hover">
          <div class="stat-content">
            <div class="stat-icon" style="color: #409EFF;">
              <i class="el-icon-goods"></i>
            </div>
            <div class="stat-info">
              <div class="stat-number">1000+</div>
              <div class="stat-label">商品数量</div>
            </div>
          </div>
        </el-card>
      </el-col>
      <el-col :xs="24" :sm="8">
        <el-card class="stat-card" shadow="hover">
          <div class="stat-content">
            <div class="stat-icon" style="color: #67C23A;">
              <i class="el-icon-s-custom"></i>
            </div>
            <div class="stat-info">
              <div class="stat-number">500+</div>
              <div class="stat-label">注册用户</div>
            </div>
          </div>
        </el-card>
      </el-col>
      <el-col :xs="24" :sm="8">
        <el-card class="stat-card" shadow="hover">
          <div class="stat-content">
            <div class="stat-icon" style="color: #E6A23C;">
              <i class="el-icon-money"></i>
            </div>
            <div class="stat-info">
              <div class="stat-number">5000+</div>
              <div class="stat-label">交易订单</div>
            </div>
          </div>
        </el-card>
      </el-col>
    </el-row>
  </div>
</template>

<script>
export default {
  name: "Index",
  data() {
    return {
      version: process.env.VUE_APP_VERSION || '1.0.0'
    }
  }
}
</script>

<style scoped lang="scss">
.home {
  padding: 20px;
}

.welcome-banner {
  background: linear-gradient(135deg, #1a1a2e 0%, #16213e 50%, #0f3460 100%);
  padding: 40px;
  border-radius: 12px;
  text-align: center;
  color: #fff;
  box-shadow: 0 4px 20px rgba(0, 0, 0, 0.15);

  .welcome-title {
    font-size: 32px;
    margin-bottom: 15px;
    font-weight: 600;
    letter-spacing: 2px;
  }

  .welcome-desc {
    font-size: 16px;
    color: #b8c5d6;
    margin-bottom: 20px;
  }

  .version-tags {
    display: flex;
    justify-content: center;
    flex-wrap: wrap;
    gap: 10px;
  }
}

.feature-card {
  text-align: center;
  padding: 20px 0;
  border-radius: 12px;
  transition: all 0.3s;
  cursor: pointer;

  &:hover {
    transform: translateY(-5px);
  }

  .feature-icon {
    width: 60px;
    height: 60px;
    border-radius: 50%;
    display: flex;
    align-items: center;
    justify-content: center;
    margin: 0 auto 15px;

    i {
      font-size: 28px;
      color: #fff;
    }
  }

  .feature-title {
    font-size: 18px;
    color: #303133;
    margin-bottom: 10px;
    font-weight: 600;
  }

  .feature-desc {
    font-size: 13px;
    color: #909399;
    line-height: 1.6;
  }
}

.tech-card, .project-card {
  border-radius: 12px;

  ::v-deep .el-card__header {
    font-size: 16px;
    font-weight: 600;
    color: #303133;

    i {
      margin-right: 8px;
      color: #409EFF;
    }
  }
}

.tech-list {
  .tech-item {
    display: flex;
    align-items: center;
    padding: 12px 0;
    border-bottom: 1px solid #f0f0f0;

    &:last-child {
      border-bottom: none;
    }

    .tech-label {
      width: 80px;
      color: #606266;
      font-size: 14px;
      flex-shrink: 0;
    }

    .el-tag {
      margin-right: 8px;
    }
  }
}

.project-info {
  p {
    margin-bottom: 12px;
    color: #606266;
    font-size: 14px;
    line-height: 1.8;

    i {
      color: #409EFF;
      margin-right: 8px;
    }
  }

  .feature-list {
    list-style: none;
    padding: 0;
    margin-top: 10px;

    li {
      padding: 6px 0;
      color: #606266;
      font-size: 13px;
    }
  }
}

.stat-card {
  border-radius: 12px;

  .stat-content {
    display: flex;
    align-items: center;
    padding: 10px 0;

    .stat-icon {
      width: 50px;
      height: 50px;
      border-radius: 50%;
      background: #f5f7fa;
      display: flex;
      align-items: center;
      justify-content: center;
      margin-right: 15px;

      i {
        font-size: 24px;
      }
    }

    .stat-info {
      .stat-number {
        font-size: 28px;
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
