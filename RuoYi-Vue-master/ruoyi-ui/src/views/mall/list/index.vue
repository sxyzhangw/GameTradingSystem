<template>
  <div class="mall-list-container">
    <!-- 猜你喜欢推荐模块 -->
    <div class="recommend-section" v-if="recommendList.length > 0">
      <div class="recommend-header">
        <div class="recommend-title">
          <i class="el-icon-star-on"></i>
          <span>猜你喜欢</span>
        </div>
      </div>
      <div class="recommend-scroll-wrapper" @mouseenter="handleMouseEnter" @mouseleave="handleMouseLeave">
        <div class="recommend-scroll" ref="recommendScroll">
          <div
            v-for="product in recommendList"
            :key="product.productId"
            class="recommend-item"
            @click="handleProductClick(product)"
          >
            <div class="recommend-image">
              <img :src="parseFirstImage(product.productImages)" :alt="product.productName">
              <div class="recommend-tag" v-if="product.salesCount > 100">
                <span>热卖</span>
              </div>
            </div>
            <div class="recommend-content">
              <div class="recommend-name" :title="product.productName">{{ product.productName }}</div>
              <div class="recommend-tags">
                <el-tag size="mini" type="info">{{ getGameName(product.gameId) }}</el-tag>
              </div>
              <div class="recommend-price">
                <span class="price-symbol">¥</span>
                <span class="price-value">{{ calculateRMBPrice(product.price, product.gameId) }}</span>
              </div>
              <div class="recommend-sales">
                <i class="el-icon-sold-out"></i> {{ product.salesCount || 0 }}人付款
              </div>
            </div>
          </div>
        </div>
        <div class="scroll-indicators" v-if="recommendList.length > 5">
          <span
            v-for="(item, index) in Math.ceil(recommendList.length / 5)"
            :key="index"
            :class="{ active: Math.floor(currentScrollIndex / 5) === index }"
            @click="scrollToPage(index)"
          ></span>
        </div>
      </div>
    </div>

    <!-- 面包屑导航 -->
    <el-breadcrumb separator="/" class="breadcrumb">
      <el-breadcrumb-item :to="{ path: '/' }">首页</el-breadcrumb-item>
      <el-breadcrumb-item>商品列表</el-breadcrumb-item>
    </el-breadcrumb>

    <!-- 顶部搜索栏 -->
    <div class="search-bar">
      <el-card shadow="never" class="search-card">
        <el-form :model="queryParams" ref="queryForm" :inline="true" class="search-form">
          <el-form-item label="游戏" prop="gameId">
            <el-select v-model="queryParams.gameId" placeholder="全部游戏" clearable @change="handleGameChange">
              <el-option
                v-for="game in gameList"
                :key="game.gameId"
                :label="game.gameName"
                :value="game.gameId"
              />
            </el-select>
          </el-form-item>

          <el-form-item label="分类" prop="categoryId">
            <el-select v-model="queryParams.categoryId" placeholder="全部分类" clearable>
              <el-option
                v-for="(category, index) in currentCategories"
                :key="index"
                :label="category"
                :value="index"
              />
            </el-select>
          </el-form-item>

          <el-form-item label="品质" prop="rarityId">
            <el-select v-model="queryParams.rarityId" placeholder="全部品质" clearable>
              <el-option
                v-for="(rarity, index) in currentRarities"
                :key="index"
                :label="rarity"
                :value="index"
              />
            </el-select>
          </el-form-item>

          <el-form-item label="关键词" prop="productName" class="search-keyword">
            <el-input
              v-model="queryParams.productName"
              placeholder="搜索商品名称、描述"
              clearable
              prefix-icon="el-icon-search"
              @keyup.enter.native="handleQuery"
            />
          </el-form-item>

          <el-form-item>
            <el-button type="primary" icon="el-icon-search" @click="handleQuery">搜索</el-button>
            <el-button icon="el-icon-refresh" @click="resetQuery">重置</el-button>
          </el-form-item>
        </el-form>
      </el-card>
    </div>

    <!-- 排序和视图切换工具栏 -->
    <div class="toolbar">
      <div class="toolbar-left">
        <span class="toolbar-label">排序：</span>
        <div class="sort-buttons">
          <el-button
            :class="{ active: sortBy === 'default' }"
            @click="handleSort('default')"
          >综合</el-button>
          <el-button
            :class="{ active: sortBy === 'sales' }"
            @click="handleSort('sales')"
          >销量</el-button>
          <el-button
            :class="{ active: sortBy === 'price-asc' }"
            @click="handleSort('price-asc')"
          >
            价格 <i class="el-icon-caret-bottom"></i>
          </el-button>
          <el-button
            :class="{ active: sortBy === 'price-desc' }"
            @click="handleSort('price-desc')"
          >
            价格 <i class="el-icon-caret-top"></i>
          </el-button>
        </div>
      </div>

      <div class="toolbar-right">
        <span class="result-count">共 <strong>{{ total }}</strong> 件商品</span>
        <el-radio-group v-model="viewMode" size="medium">
          <el-radio-button label="grid">
            <i class="el-icon-menu"></i>
          </el-radio-button>
          <el-radio-button label="list">
            <i class="el-icon-s-operation"></i>
          </el-radio-button>
        </el-radio-group>
      </div>
    </div>

    <!-- 商品列表 -->
    <div v-loading="loading" class="product-container">
      <!-- 网格视图 -->
      <div v-if="viewMode === 'grid'" class="product-grid">
        <div
          v-for="product in productList"
          :key="product.productId"
          class="product-card"
          @click="handleProductClick(product)"
        >
          <div class="product-image">
            <img :src="parseFirstImage(product.productImages)" :alt="product.productName">
            <div class="product-tag" v-if="product.productStatus === '1'">
              <span>已售罄</span>
            </div>
            <div class="product-tag sold-out" v-if="product.productStatus === '2'">
              <span>已下架</span>
            </div>
          </div>
          <div class="product-content">
            <div class="product-name">{{ product.productName }}</div>
            <div class="product-desc">{{ product.productDescription || '' }}</div>
            <div class="product-tags">
              <el-tag size="mini" type="info">{{ getGameName(product.gameId) }}</el-tag>
              <el-tag size="mini" v-if="product.categoryId !== undefined">{{ getCategoryName(product.gameId, product.categoryId) }}</el-tag>
            </div>
            <div class="product-footer">
              <div class="product-price">
                <span class="price-symbol">¥</span>
                <span class="price-value">{{ calculateRMBPrice(product.price, product.gameId) }}</span>
              </div>
              <div class="product-sales">
                <i class="el-icon-sold-out"></i> {{ product.salesCount || 0 }}人付款
              </div>
            </div>
          </div>
        </div>
      </div>

      <!-- 列表视图 -->
      <div v-if="viewMode === 'list'" class="product-list">
        <div
          v-for="product in productList"
          :key="product.productId"
          class="product-list-item"
          @click="handleProductClick(product)"
        >
          <div class="list-image">
            <img :src="parseFirstImage(product.productImages)" :alt="product.productName">
          </div>
          <div class="list-content">
            <div class="list-main">
              <div class="list-name">{{ product.productName }}</div>
              <div class="list-desc">{{ product.productDescription || '暂无描述' }}</div>
            </div>
            <div class="list-meta">
              <div class="list-tags">
                <el-tag size="mini" type="info">{{ getGameName(product.gameId) }}</el-tag>
                <el-tag size="mini" v-if="product.categoryId !== undefined">{{ getCategoryName(product.gameId, product.categoryId) }}</el-tag>
                <el-tag size="mini" type="danger" v-if="product.rarityId !== undefined">{{ getRarityName(product.gameId, product.rarityId) }}</el-tag>
              </div>
              <div class="list-info">
                <span>库存：{{ product.stockQuantity }}</span>
                <span>已售：{{ product.salesCount || 0 }}</span>
                <span>发货：{{ product.deliveryType === '1' ? '自动' : '人工' }}</span>
              </div>
            </div>
            <div class="list-footer">
              <div class="list-price">
                <span class="price-symbol">¥</span>
                <span class="price-value">{{ calculateRMBPrice(product.price, product.gameId) }}</span>
                <span class="original-price">{{ product.price }} {{ getProductCurrency(product.gameId) }}</span>
              </div>
              <el-button type="danger" size="medium" icon="el-icon-shopping-cart-2">立即购买</el-button>
            </div>
          </div>
        </div>
      </div>

      <!-- 空状态 -->
      <el-empty v-if="!loading && productList.length === 0" description="暂无商品">
        <el-button type="primary" @click="$router.push({ name: 'ProductList' })">去逛逛</el-button>
      </el-empty>
    </div>

    <!-- 分页 -->
    <pagination
      v-show="total > 0"
      :total="total"
      :page.sync="queryParams.pageNum"
      :limit.sync="queryParams.pageSize"
      @pagination="getList"
    />
  </div>
</template>

<script>
import { listProduct } from "@/api/game/trade/product-info";
import { listGame } from "@/api/game/info";
import { recommendForYou } from "@/api/game/trade/recommend";

export default {
  name: "MallList",
  data() {
    return {
      loading: false,
      productList: [],
      gameList: [],
      total: 0,
      viewMode: 'grid',
      sortBy: 'default',
      currentCategories: [],
      currentRarities: [],
      recommendList: [],
      currentScrollIndex: 0,
      scrollTimer: null,
      isHovering: false,
      queryParams: {
        pageNum: 1,
        pageSize: 20,
        productName: undefined,
        gameId: undefined,
        categoryId: undefined,
        rarityId: undefined,
        productStatus: '0',
        params: {
          sortBy: undefined
        }
      }
    };
  },
  created() {
    this.getGameList();
    this.getList();
    this.getRecommendList();
  },
  mounted() {
    this.startAutoScroll();
  },
  beforeDestroy() {
    this.stopAutoScroll();
  },
  methods: {
    /** 查询推荐商品列表 */
    getRecommendList() {
      recommendForYou(10).then(response => {
        this.recommendList = response.data || response.rows || [];
        console.log('推荐商品列表:', this.recommendList);
        // 如果推荐列表为空，显示热门商品作为降级方案
        if (this.recommendList.length === 0 && this.productList.length > 0) {
          this.recommendList = this.productList.slice(0, 10);
        }
      }).catch(error => {
        console.error('获取推荐商品失败:', error);
        // 出错时也显示热门商品
        if (this.productList.length > 0) {
          this.recommendList = this.productList.slice(0, 10);
        }
      });
    },

    /** 开始自动滚动 */
    startAutoScroll() {
      this.scrollTimer = setInterval(() => {
        if (!this.isHovering && this.recommendList.length > 5) {
          this.currentScrollIndex = (this.currentScrollIndex + 1) % this.recommendList.length;
          this.scrollToCurrentIndex();
        }
      }, 3000);
    },

    /** 停止自动滚动 */
    stopAutoScroll() {
      if (this.scrollTimer) {
        clearInterval(this.scrollTimer);
        this.scrollTimer = null;
      }
    },

    /** 滚动到当前索引 */
    scrollToCurrentIndex() {
      const scrollContainer = this.$refs.recommendScroll;
      if (scrollContainer && this.recommendList.length > 0) {
        const itemWidth = 195;
        const scrollLeft = this.currentScrollIndex * itemWidth;
        const maxScroll = scrollContainer.scrollWidth - scrollContainer.clientWidth;
        scrollContainer.scrollTo({
          left: Math.min(scrollLeft, maxScroll),
          behavior: 'smooth'
        });
      }
    },

    /** 滚动到指定页面 */
    scrollToPage(pageIndex) {
      const itemsPerPage = 5;
      this.currentScrollIndex = pageIndex * itemsPerPage;
      this.scrollToCurrentIndex();
    },

    /** 鼠标悬停处理 */
    handleMouseEnter() {
      this.isHovering = true;
    },

    /** 鼠标离开处理 */
    handleMouseLeave() {
      this.isHovering = false;
    },

    /** 查询游戏列表 */
    getGameList() {
      listGame({ status: '0' }).then(response => {
        this.gameList = response.rows || [];
      });
    },

    /** 查询商品列表 */
    getList() {
      this.loading = true;
      listProduct(this.queryParams).then(response => {
        this.productList = response.rows;
        this.total = response.total;
        this.loading = false;
        // 商品列表加载完成后，如果没有推荐数据，使用商品列表数据
        if (this.recommendList.length === 0 && this.productList.length > 0) {
          this.recommendList = this.productList.slice(0, 10);
        }
      });
    },

    /** 游戏切换 */
    handleGameChange(gameId) {
      const game = this.gameList.find(g => g.gameId == gameId);
      if (game) {
        try {
          this.currentCategories = JSON.parse(game.productCategories || '[]');
          this.currentRarities = JSON.parse(game.productRarities || '[]');
        } catch (e) {
          this.currentCategories = [];
          this.currentRarities = [];
        }
      }
      this.queryParams.categoryId = undefined;
      this.queryParams.rarityId = undefined;
      this.handleQuery();
    },

    /** 排序 */
    handleSort(type) {
      this.sortBy = type;
      this.queryParams.pageNum = 1;

      if (type === 'default') {
        this.queryParams.params.sortBy = undefined;
      } else {
        this.queryParams.params.sortBy = type;
      }

      this.getList();
    },

    /** 搜索 */
    handleQuery() {
      this.queryParams.pageNum = 1;
      this.getList();
    },

    /** 重置 */
    resetQuery() {
      this.queryParams = {
        pageNum: 1,
        pageSize: 20,
        productName: undefined,
        gameId: undefined,
        categoryId: undefined,
        rarityId: undefined,
        productStatus: '0',
        params: {
          sortBy: undefined
        }
      };
      this.currentCategories = [];
      this.currentRarities = [];
      this.sortBy = 'default';
      this.handleQuery();
    },

    /** 点击商品 */
    handleProductClick(product) {
      this.$router.push({
        name: 'ProductDetail',
        query: { id: product.productId }
      });
    },

    /** 获取游戏名称 */
    getGameName(gameId) {
      const game = this.gameList.find(g => g.gameId == gameId);
      return game ? game.gameName : '未知';
    },

    /** 获取分类名称 */
    getCategoryName(gameId, categoryId) {
      const game = this.gameList.find(g => g.gameId == gameId);
      if (!game || !game.productCategories) return categoryId;
      try {
        const categories = JSON.parse(game.productCategories);
        return categories[categoryId] || categoryId;
      } catch (e) {
        return categoryId;
      }
    },

    /** 获取品质名称 */
    getRarityName(gameId, rarityId) {
      const game = this.gameList.find(g => g.gameId == gameId);
      if (!game || !game.productRarities) return rarityId;
      try {
        const rarities = JSON.parse(game.productRarities);
        return rarities[rarityId] || rarityId;
      } catch (e) {
        return rarityId;
      }
    },

    /** 获取商品货币 */
    getProductCurrency(gameId) {
      const game = this.gameList.find(g => g.gameId == gameId);
      if (!game) return '游戏币';
      return game.currencyUnit || '游戏币';
    },

    /** 计算人民币价格 */
    calculateRMBPrice(gameCoinPrice, gameId) {
      if (!gameCoinPrice) return '0.00';
      const game = this.gameList.find(g => g.gameId == gameId);
      if (!game || !game.exchangeRate) return gameCoinPrice;
      const rmbPrice = (parseFloat(gameCoinPrice) / parseFloat(game.exchangeRate)).toFixed(2);
      return rmbPrice;
    },

    /** 解析第一张图片 */
    parseFirstImage(images) {
      if (!images) return '/img/default-product.png';
      try {
        const arr = JSON.parse(images);
        if (Array.isArray(arr) && arr.length > 0) {
          return arr[0].startsWith('http') ? arr[0] : process.env.VUE_APP_BASE_API + arr[0];
        }
        return '/img/default-product.png';
      } catch (e) {
        return typeof images === 'string' ? (images.startsWith('http') ? images : process.env.VUE_APP_BASE_API + images) : '/img/default-product.png';
      }
    }
  }
};
</script>

<style scoped lang="scss">
.mall-list-container {
  padding: 20px;
  background: #f5f5f5;
  min-height: calc(100vh - 84px);
}

// ==================== 猜你喜欢推荐模块样式 ====================
.recommend-section {
  background: linear-gradient(135deg, #fff 0%, #fafafa 100%);
  border-radius: 12px;
  padding: 24px;
  margin-bottom: 20px;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.08);
  border: 1px solid #f0f0f0;

  .recommend-header {
    display: flex;
    justify-content: space-between;
    align-items: center;
    margin-bottom: 20px;
    padding-bottom: 15px;
    border-bottom: 2px solid #f5f5f5;

    .recommend-title {
      display: flex;
      align-items: center;
      font-size: 22px;
      font-weight: bold;

      i {
        color: #ff4d4f;
        margin-right: 10px;
        font-size: 24px;
        animation: pulse 2s infinite;
      }

      span {
        background: linear-gradient(135deg, #ff6b6b 0%, #ff4d4f 100%);
        -webkit-background-clip: text;
        -webkit-text-fill-color: transparent;
        background-clip: text;
      }
    }

    .recommend-subtitle {
      font-size: 13px;
      color: #999;
      font-style: italic;
    }
  }

  .recommend-scroll-wrapper {
    position: relative;

    .recommend-scroll {
      display: flex;
      gap: 15px;
      overflow-x: auto;
      scroll-behavior: smooth;
      padding-bottom: 15px;
      scroll-snap-type: x mandatory;

      &::-webkit-scrollbar {
        height: 8px;
      }

      &::-webkit-scrollbar-track {
        background: #f5f5f5;
        border-radius: 4px;
      }

      &::-webkit-scrollbar-thumb {
        background: linear-gradient(135deg, #ff6b6b, #ff4d4f);
        border-radius: 4px;

        &:hover {
          background: linear-gradient(135deg, #ff4d4f, #ff3333);
        }
      }

      .recommend-item {
        flex-shrink: 0;
        width: 180px;
        background: #fff;
        border-radius: 10px;
        overflow: hidden;
        cursor: pointer;
        transition: all 0.3s cubic-bezier(0.4, 0, 0.2, 1);
        border: 2px solid #f0f0f0;
        scroll-snap-align: start;

        &:hover {
          transform: translateY(-8px) scale(1.02);
          box-shadow: 0 8px 24px rgba(255, 77, 79, 0.2);
          border-color: #ff4d4f;

          .recommend-image img {
            transform: scale(1.1);
          }

          .recommend-name {
            color: #ff4d4f;
          }
        }

        .recommend-image {
          position: relative;
          width: 100%;
          height: 180px;
          background: linear-gradient(135deg, #f5f5f5 0%, #e8e8e8 100%);
          overflow: hidden;

          img {
            width: 100%;
            height: 100%;
            object-fit: cover;
            transition: transform 0.4s cubic-bezier(0.4, 0, 0.2, 1);
          }

          .recommend-tag {
            position: absolute;
            top: 8px;
            right: 8px;
            background: linear-gradient(135deg, #ff6b6b, #ff4d4f);
            color: #fff;
            padding: 4px 8px;
            border-radius: 12px;
            font-size: 11px;
            font-weight: bold;
            box-shadow: 0 2px 8px rgba(255, 77, 79, 0.3);
            animation: bounce 2s infinite;
          }
        }

        .recommend-content {
          padding: 12px;

          .recommend-name {
            font-size: 13px;
            color: #333;
            margin-bottom: 8px;
            overflow: hidden;
            text-overflow: ellipsis;
            white-space: nowrap;
            font-weight: 500;
            transition: color 0.3s;
          }

          .recommend-tags {
            margin-bottom: 8px;

            .el-tag {
              font-size: 11px;
            }
          }

          .recommend-price {
            margin-bottom: 6px;

            .price-symbol {
              font-size: 12px;
              color: #ff4d4f;
              font-weight: bold;
            }

            .price-value {
              font-size: 18px;
              color: #ff4d4f;
              font-weight: bold;
            }
          }

          .recommend-sales {
            font-size: 11px;
            color: #999;

            i {
              margin-right: 3px;
            }
          }
        }
      }
    }

    .scroll-indicators {
      display: flex;
      justify-content: center;
      gap: 8px;
      margin-top: 15px;

      span {
        width: 8px;
        height: 8px;
        border-radius: 50%;
        background: #ddd;
        transition: all 0.3s cubic-bezier(0.4, 0, 0.2, 1);
        cursor: pointer;

        &:hover {
          background: #ff6b6b;
          transform: scale(1.2);
        }

        &.active {
          background: linear-gradient(135deg, #ff6b6b, #ff4d4f);
          width: 24px;
          border-radius: 4px;
          box-shadow: 0 2px 8px rgba(255, 77, 79, 0.3);
        }
      }
    }
  }
}

// 动画效果
@keyframes pulse {
  0%, 100% {
    transform: scale(1);
  }
  50% {
    transform: scale(1.1);
  }
}

@keyframes bounce {
  0%, 100% {
    transform: translateY(0);
  }
  50% {
    transform: translateY(-3px);
  }
}

.breadcrumb {
  background: #fff;
  padding: 12px 20px;
  border-radius: 4px;
  margin-bottom: 15px;
}

.search-bar {
  margin-bottom: 15px;

  .search-card {
    ::v-deep .el-card__body {
      padding: 15px 20px;
    }
  }

  .search-form {
    ::v-deep .el-form-item {
      margin-bottom: 0;
      margin-right: 15px;
    }

    .search-keyword {
      ::v-deep .el-input {
        width: 300px;
      }
    }
  }
}

.toolbar {
  display: flex;
  justify-content: space-between;
  align-items: center;
  background: #fff;
  padding: 12px 20px;
  border-radius: 4px;
  margin-bottom: 15px;

  .toolbar-left {
    display: flex;
    align-items: center;

    .toolbar-label {
      color: #606266;
      margin-right: 10px;
      font-size: 14px;
    }

    .sort-buttons {
      display: flex;
      gap: 5px;

      .el-button {
        padding: 8px 16px;
        border: 1px solid #dcdfe6;
        background: #fff;
        color: #606266;

        &:hover {
          color: #ff4d4f;
          border-color: #ff4d4f;
        }

        &.active {
          color: #ff4d4f;
          border-color: #ff4d4f;
          background: #fff1f0;
        }
      }
    }
  }

  .toolbar-right {
    display: flex;
    align-items: center;
    gap: 15px;

    .result-count {
      color: #909399;
      font-size: 14px;

      strong {
        color: #ff4d4f;
        font-size: 16px;
      }
    }
  }
}

.product-container {
  min-height: 400px;
}

.product-grid {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(240px, 1fr));
  gap: 15px;
  margin-bottom: 20px;
}

.product-card {
  background: #fff;
  border-radius: 8px;
  overflow: hidden;
  cursor: pointer;
  transition: all 0.3s;
  border: 1px solid #f0f0f0;

  &:hover {
    box-shadow: 0 4px 16px rgba(0, 0, 0, 0.12);
    border-color: #ff4d4f;

    .product-image img {
      transform: scale(1.05);
    }
  }

  .product-image {
    position: relative;
    width: 100%;
    padding-top: 100%;
    background: #f5f5f5;
    overflow: hidden;

    img {
      position: absolute;
      top: 0;
      left: 0;
      width: 100%;
      height: 100%;
      object-fit: cover;
      transition: transform 0.3s;
    }

    .product-tag {
      position: absolute;
      top: 10px;
      left: 10px;
      background: linear-gradient(135deg, #ff6b6b, #ff4d4f);
      color: #fff;
      padding: 4px 10px;
      border-radius: 4px;
      font-size: 12px;
      font-weight: bold;

      &.sold-out {
        background: linear-gradient(135deg, #999, #666);
      }
    }
  }

  .product-content {
    padding: 12px;

    .product-name {
      font-size: 14px;
      color: #333;
      margin-bottom: 8px;
      overflow: hidden;
      text-overflow: ellipsis;
      white-space: nowrap;
      font-weight: 500;
    }

    .product-desc {
      font-size: 12px;
      color: #999;
      margin-bottom: 8px;
      overflow: hidden;
      text-overflow: ellipsis;
      white-space: nowrap;
    }

    .product-tags {
      margin-bottom: 10px;

      .el-tag {
        margin-right: 5px;
      }
    }

    .product-footer {
      display: flex;
      justify-content: space-between;
      align-items: center;

      .product-price {
        .price-symbol {
          font-size: 12px;
          color: #ff4d4f;
        }

        .price-value {
          font-size: 20px;
          color: #ff4d4f;
          font-weight: bold;
        }
      }

      .product-sales {
        font-size: 12px;
        color: #999;
      }
    }
  }
}

.product-list {
  .product-list-item {
    display: flex;
    background: #fff;
    border-radius: 8px;
    overflow: hidden;
    margin-bottom: 15px;
    cursor: pointer;
    transition: all 0.3s;
    border: 1px solid #f0f0f0;

    &:hover {
      box-shadow: 0 4px 16px rgba(0, 0, 0, 0.12);
      border-color: #ff4d4f;

      .list-image img {
        transform: scale(1.05);
      }
    }

    .list-image {
      width: 200px;
      height: 200px;
      flex-shrink: 0;
      background: #f5f5f5;
      overflow: hidden;

      img {
        width: 100%;
        height: 100%;
        object-fit: cover;
        transition: transform 0.3s;
      }
    }

    .list-content {
      flex: 1;
      padding: 15px 20px;
      display: flex;
      flex-direction: column;
      justify-content: space-between;

      .list-main {
        margin-bottom: 10px;

        .list-name {
          font-size: 16px;
          color: #333;
          margin-bottom: 8px;
          font-weight: 500;
        }

        .list-desc {
          font-size: 13px;
          color: #666;
          overflow: hidden;
          text-overflow: ellipsis;
          display: -webkit-box;
          -webkit-line-clamp: 2;
          -webkit-box-orient: vertical;
        }
      }

      .list-meta {
        margin-bottom: 15px;

        .list-tags {
          margin-bottom: 8px;

          .el-tag {
            margin-right: 5px;
          }
        }

        .list-info {
          span {
            font-size: 12px;
            color: #999;
            margin-right: 15px;
          }
        }
      }

      .list-footer {
        display: flex;
        justify-content: space-between;
        align-items: center;

        .list-price {
          .price-symbol {
            font-size: 14px;
            color: #ff4d4f;
          }

          .price-value {
            font-size: 28px;
            color: #ff4d4f;
            font-weight: bold;
          }

          .original-price {
            font-size: 13px;
            color: #999;
            margin-left: 8px;
            text-decoration: line-through;
          }
        }
      }
    }
  }
}
</style>
