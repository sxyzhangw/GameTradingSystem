<template>
  <div class="product-detail-container" v-loading="loading">
    <!-- 面包屑导航 -->
    <el-breadcrumb separator="/" class="breadcrumb">
      <el-breadcrumb-item :to="{ path: '/' }">首页</el-breadcrumb-item>
      <el-breadcrumb-item :to="{ path: '/game-trade/mall/list' }">商品列表</el-breadcrumb-item>
      <el-breadcrumb-item>商品详情</el-breadcrumb-item>
    </el-breadcrumb>

    <!-- 主要内容区 -->
    <div class="main-content">
      <!-- 左侧图片画廊 -->
      <div class="product-gallery">
        <div class="main-image">
          <el-image :src="parseProductImage(mainImageUrl)" fit="contain" style="width: 100%; height: 100%;">
            <div slot="error" class="image-slot">
              <i class="el-icon-picture-outline"></i>
            </div>
          </el-image>
        </div>
        <div class="thumbnail-list" v-if="productImages.length > 1">
          <div
            v-for="(img, index) in productImages"
            :key="index"
            class="thumbnail"
            :class="{ active: currentImage === index }"
            @click="currentImage = index"
          >
            <el-image :src="parseProductImage(img)" fit="cover" style="width: 100%; height: 100%;" />
          </div>
        </div>
      </div>

      <!-- 右侧商品信息 -->
      <div class="product-info">
        <h1 class="product-title">{{ product.productName }}</h1>

        <div class="product-promo">
          <el-tag size="medium" type="danger" effect="dark">热卖</el-tag>
          <el-tag size="medium" type="warning" effect="dark" style="margin-left: 8px;">官方认证</el-tag>
        </div>

        <div class="product-price-section">
          <div class="price-row">
            <span class="price-label">促销价</span>
            <div class="price-value">
              <span class="price-symbol">¥</span>
              <span class="price-number">{{ calculateRMBPrice(product.price, product.gameId) }}</span>
              <span class="price-unit">元</span>
            </div>
          </div>
          <div class="price-row original">
            <span class="price-label">原价</span>
            <span class="original-price">{{ product.price }} {{ getProductCurrency(product.gameId) }}</span>
            <el-tag size="mini" type="success" style="margin-left: 10px;">
              汇率 {{ getExchangeRate(product.gameId) }}
            </el-tag>
          </div>
        </div>

        <el-divider></el-divider>

        <div class="product-meta-list">
          <div class="meta-item">
            <span class="meta-label">游戏</span>
            <span class="meta-value">{{ getGameName(product.gameId) }}</span>
          </div>
          <div class="meta-item">
            <span class="meta-label">分类</span>
            <span class="meta-value">{{ getCategoryName(product.gameId, product.categoryId) }}</span>
          </div>
          <div class="meta-item">
            <span class="meta-label">品质</span>
            <el-tag size="small" type="danger">{{ getRarityName(product.gameId, product.rarityId) }}</el-tag>
          </div>
          <div class="meta-item">
            <span class="meta-label">发货</span>
            <el-tag size="small" :type="product.deliveryType === '1' ? 'success' : 'warning'">
              {{ product.deliveryType === '1' ? '自动发货' : '人工发货' }}
            </el-tag>
          </div>
          <div class="meta-item">
            <span class="meta-label">库存</span>
            <span class="meta-value">{{ product.stockQuantity }} 件</span>
          </div>
          <div class="meta-item">
            <span class="meta-label">销量</span>
            <span class="meta-value">{{ product.salesCount || 0 }} 件</span>
          </div>
          <div class="meta-item">
            <span class="meta-label">卖家</span>
            <span class="meta-value">{{ product.sellerNickname }}</span>
          </div>
        </div>

        <el-divider></el-divider>

        <div class="product-actions">
          <el-button type="danger" size="large" icon="el-icon-shopping-cart-2" @click="handleBuyNow">立即购买</el-button>
          <el-button type="primary" size="large" icon="el-icon-shopping-cart-full" @click="handleAddToCart">加入购物车</el-button>
          <el-button size="large" :type="isFavorite ? 'warning' : ''" icon="el-icon-star-on" @click="handleToggleFavorite">
            {{ isFavorite ? '已收藏' : '收藏' }}
          </el-button>
        </div>

        <div class="product-services">
          <div class="service-item">
            <i class="el-icon-circle-check"></i>
            <span>官方保障</span>
          </div>
          <div class="service-item">
            <i class="el-icon-circle-check"></i>
            <span>快速发货</span>
          </div>
          <div class="service-item">
            <i class="el-icon-circle-check"></i>
            <span>售后无忧</span>
          </div>
        </div>
      </div>
    </div>

    <!-- 看了又看推荐模块 -->
    <div class="recommend-section" v-if="recommendProducts.length > 0">
      <div class="recommend-header">
        <h2 class="recommend-title">
          <i class="el-icon-star-on"></i>
          看了又看
        </h2>
        <span class="recommend-subtitle">为您推荐相似商品</span>
      </div>
      <div class="recommend-grid">
        <div
          v-for="product in recommendProducts"
          :key="product.productId"
          class="recommend-card"
          @click="handleProductClick(product)"
        >
          <div class="recommend-image">
            <img :src="parseFirstImage(product.productImages)" :alt="product.productName">
          </div>
          <div class="recommend-content">
            <div class="recommend-name">{{ product.productName }}</div>
            <div class="recommend-meta">
              <el-tag size="mini" type="info">{{ getGameName(product.gameId) }}</el-tag>
              <el-tag size="mini" v-if="product.categoryId !== undefined">{{ getCategoryName(product.gameId, product.categoryId) }}</el-tag>
            </div>
            <div class="recommend-footer">
              <div class="recommend-price">
                <span class="price-symbol">¥</span>
                <span class="price-value">{{ calculateRMBPrice(product.price, product.gameId) }}</span>
              </div>
              <div class="recommend-sales">已售 {{ product.salesCount || 0 }}</div>
            </div>
          </div>
        </div>
      </div>
    </div>

    <!-- Tab 切换区域 -->
    <div class="detail-tabs">
      <el-tabs v-model="activeTab" type="border-card">
        <el-tab-pane label="商品详情" name="detail">
          <div class="detail-content" v-html="product.productDescription || '暂无详情'"></div>
        </el-tab-pane>

        <el-tab-pane label="规格参数" name="specs">
          <el-table :data="specsData" border stripe>
            <el-table-column prop="name" label="参数名称" width="200"></el-table-column>
            <el-table-column prop="value" label="参数值"></el-table-column>
          </el-table>
        </el-tab-pane>

        <el-tab-pane label="售后保障" name="service">
          <div class="service-content">
            <h3>售后服务政策</h3>
            <ul>
              <li>✅ 7天无理由退换货（未使用商品）</li>
              <li>✅ 商品质量问题免费退换</li>
              <li>✅ 虚拟商品一经发货不支持退换</li>
              <li>✅ 24小时在线客服支持</li>
              <li>✅ 交易资金安全保障</li>
            </ul>
          </div>
        </el-tab-pane>
      </el-tabs>
    </div>
  </div>
</template>

<script>
import { getProduct } from "@/api/game/trade/product-info";
import { addToCart } from "@/api/game/trade/cart";
import { listGame } from "@/api/game/info";
import { addFavorite, removeFavorite, listFavorite } from "@/api/game/trade/favorite";
import { recommendSimilar } from "@/api/game/trade/recommend";

export default {
  name: "ProductDetail",
  data() {
    return {
      loading: false,
      productId: null,
      product: {},
      isFavorite: false,
      currentImage: 0,
      productImages: [],
      gameList: [],
      favoriteId: null,
      activeTab: 'detail',
      recommendProducts: []
    };
  },
  computed: {
    mainImageUrl() {
      if (this.productImages.length > 0) {
        return this.productImages[this.currentImage];
      }
      return '';
    },
    specsData() {
      return [
        { name: '商品名称', value: this.product.productName || '-' },
        { name: '所属游戏', value: this.getGameName(this.product.gameId) },
        { name: '商品分类', value: this.getCategoryName(this.product.gameId, this.product.categoryId) },
        { name: '商品品质', value: this.getRarityName(this.product.gameId, this.product.rarityId) },
        { name: '发货方式', value: this.product.deliveryType === '1' ? '自动发货' : '人工发货' },
        { name: '库存数量', value: this.product.stockQuantity + ' 件' },
        { name: '累计销量', value: (this.product.salesCount || 0) + ' 件' }
      ];
    }
  },
  created() {
    this.productId = this.$route.query.id;
    if (this.productId) {
      this.loadGameList();
      this.loadProductDetail();
    }
  },
  methods: {
    loadGameList() {
      listGame().then(response => {
        this.gameList = response.rows || [];
      });
    },

    loadProductDetail() {
      this.loading = true;
      getProduct(this.productId).then(response => {
        this.product = response.data || {};
        this.productImages = this.parseProductImages(this.product.productImages);
        this.loading = false;
        this.queryFavoriteStatusFromServer();
        this.loadRecommendProducts();
      }).catch(() => {
        this.loading = false;
        this.$message.error('加载商品详情失败');
      });
    },

    queryFavoriteStatusFromServer() {
      listFavorite({ productId: this.productId, pageNum: 1, pageSize: 1 }).then(response => {
        if (response.rows && response.rows.length > 0) {
          const item = response.rows[0];
          if (item.favoriteId && typeof item.favoriteId === 'number') {
            this.isFavorite = true;
            this.favoriteId = item.favoriteId;
            const favorites = JSON.parse(localStorage.getItem('userFavorites') || '{}');
            favorites[this.productId] = item.favoriteId;
            localStorage.setItem('userFavorites', JSON.stringify(favorites));
          }
        } else {
          this.isFavorite = false;
          this.favoriteId = null;
          const favorites = JSON.parse(localStorage.getItem('userFavorites') || '{}');
          delete favorites[this.productId];
          localStorage.setItem('userFavorites', JSON.stringify(favorites));
        }
      }).catch(() => {
        this.isFavorite = false;
        this.favoriteId = null;
      });
    },

    parseProductImages(images) {
      if (!images) return [];
      try {
        return JSON.parse(images);
      } catch (e) {
        return typeof images === 'string' ? [images] : [];
      }
    },

    parseProductImage(image) {
      if (!image) return '';
      if (image.startsWith('http://') || image.startsWith('https://')) {
        return image;
      }
      return process.env.VUE_APP_BASE_API + image;
    },

    handleAddToCart() {
      if (!this.productId) {
        this.$message.error('商品信息异常');
        return;
      }
      addToCart({ productId: this.productId, quantity: 1 }).then(response => {
        this.$message[response.code === 200 ? 'success' : 'error'](response.msg || (response.code === 200 ? '加入购物车成功' : '加入购物车失败'));
      }).catch(error => {
        this.$message.error(error.message || '加入购物车失败');
      });
    },

    handleBuyNow() {
      if (!this.productId) {
        this.$message.error('商品信息异常');
        return;
      }
      addToCart({ productId: this.productId, quantity: 1 }).then(response => {
        if (response.code === 200 && response.data) {
          this.$router.push({ name: 'OrderConfirm', query: { cartIds: String(response.data) } });
        } else {
          this.$message.error(response.msg || '立即购买失败');
        }
      }).catch(error => {
        this.$message.error(error.message || '立即购买失败');
      });
    },

    handleToggleFavorite() {
      if (this.isFavorite) {
        this.$confirm('确定要取消收藏该商品吗？', '提示', {
          confirmButtonText: '确定',
          cancelButtonText: '取消',
          type: 'warning'
        }).then(() => { this.removeFavoriteAction(); }).catch(() => {});
      } else {
        this.addFavoriteAction();
      }
    },

    addFavoriteAction() {
      addFavorite({ productId: this.productId }).then(response => {
        if (response.code === 200) {
          this.isFavorite = true;
          this.queryFavoriteStatusFromServer();
          this.$message.success('收藏成功');
        } else {
          this.$message.error(response.msg || '收藏失败');
        }
      }).catch(() => {
        this.$message.error('收藏失败');
      });
    },

    removeFavoriteAction() {
      listFavorite({ productId: this.productId, pageNum: 1, pageSize: 1 }).then(response => {
        if (response.rows && response.rows.length > 0) {
          const fid = response.rows[0].favoriteId;
          if (fid && typeof fid === 'number') {
            this.executeRemoveFavorite(fid);
          } else {
            this.$message.error('收藏记录异常');
          }
        } else {
          this.isFavorite = false;
          this.favoriteId = null;
          const favorites = JSON.parse(localStorage.getItem('userFavorites') || '{}');
          delete favorites[this.productId];
          localStorage.setItem('userFavorites', JSON.stringify(favorites));
          this.$message.success('已取消收藏');
        }
      }).catch(() => {
        this.$message.error('查询收藏记录失败');
      });
    },

    executeRemoveFavorite(favoriteId) {
      removeFavorite(favoriteId).then(response => {
        if (response.code === 200) {
          this.isFavorite = false;
          this.favoriteId = null;
          const favorites = JSON.parse(localStorage.getItem('userFavorites') || '{}');
          delete favorites[this.productId];
          localStorage.setItem('userFavorites', JSON.stringify(favorites));
          this.$message.success('已取消收藏');
        } else {
          this.$message.error(response.msg || '取消收藏失败');
        }
      }).catch(() => {
        this.$message.error('取消收藏失败');
      });
    },

    getGameName(gameId) {
      const game = this.gameList.find(g => g.gameId == gameId);
      return game ? game.gameName : '未知';
    },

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

    getProductCurrency(gameId) {
      const game = this.gameList.find(g => g.gameId == gameId);
      if (!game) return '游戏币';
      return game.currencyUnit || '游戏币';
    },

    getExchangeRate(gameId) {
      const game = this.gameList.find(g => g.gameId == gameId);
      if (!game || !game.exchangeRate) return '-';
      return `1元 = ${game.exchangeRate} ${game.currencyUnit || '游戏币'}`;
    },

    calculateRMBPrice(gameCoinPrice, gameId) {
      if (!gameCoinPrice) return '0.00';
      const game = this.gameList.find(g => g.gameId == gameId);
      if (!game || !game.exchangeRate) return gameCoinPrice;
      const rmbPrice = (parseFloat(gameCoinPrice) / parseFloat(game.exchangeRate)).toFixed(2);
      return rmbPrice;
    },

    loadRecommendProducts() {
      if (!this.productId) return;
      recommendSimilar(this.productId, 6).then(response => {
        this.recommendProducts = response.data || [];
      }).catch(() => {
        this.recommendProducts = [];
      });
    },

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
    },

    handleProductClick(product) {
      this.$router.push({
        name: 'ProductDetail',
        query: { id: product.productId }
      });
    }
  }
};
</script>

<style scoped lang="scss">
.product-detail-container {
  padding: 20px;
  background: #f5f5f5;
  min-height: calc(100vh - 84px);
}

.breadcrumb {
  background: #fff;
  padding: 12px 20px;
  border-radius: 4px;
  margin-bottom: 15px;
}

.main-content {
  display: flex;
  gap: 20px;
  margin-bottom: 20px;
}

.product-gallery {
  width: 500px;
  flex-shrink: 0;
  background: #fff;
  padding: 20px;
  border-radius: 8px;

  .main-image {
    width: 100%;
    height: 500px;
    background: #f5f5f5;
    border-radius: 8px;
    overflow: hidden;
    margin-bottom: 15px;
    display: flex;
    align-items: center;
    justify-content: center;

    .el-image {
      width: 100%;
      height: 100%;
    }

    .image-slot {
      display: flex;
      justify-content: center;
      align-items: center;
      width: 100%;
      height: 100%;
      color: #909399;
      font-size: 60px;
    }
  }

  .thumbnail-list {
    display: flex;
    gap: 10px;
    overflow-x: auto;

    &::-webkit-scrollbar {
      height: 6px;
    }

    &::-webkit-scrollbar-thumb {
      background: #dcdfe6;
      border-radius: 3px;
    }

    .thumbnail {
      width: 80px;
      height: 80px;
      border: 2px solid transparent;
      border-radius: 4px;
      overflow: hidden;
      cursor: pointer;
      flex-shrink: 0;
      transition: all 0.3s;

      &:hover {
        border-color: #ff4d4f;
      }

      &.active {
        border-color: #ff4d4f;
      }

      .el-image {
        width: 100%;
        height: 100%;
      }
    }
  }
}

.product-info {
  flex: 1;
  background: #fff;
  padding: 25px;
  border-radius: 8px;

  .product-title {
    font-size: 24px;
    color: #333;
    margin-bottom: 15px;
    line-height: 1.4;
    font-weight: 600;
  }

  .product-promo {
    margin-bottom: 20px;
  }

  .product-price-section {
    background: linear-gradient(135deg, #fff5f5 0%, #ffe8e8 100%);
    padding: 20px;
    border-radius: 8px;
    margin-bottom: 20px;

    .price-row {
      display: flex;
      align-items: center;
      margin-bottom: 10px;

      &:last-child {
        margin-bottom: 0;
      }

      .price-label {
        font-size: 14px;
        color: #666;
        width: 60px;
        flex-shrink: 0;
      }

      .price-value {
        .price-symbol {
          font-size: 20px;
          color: #ff4d4f;
          font-weight: bold;
        }

        .price-number {
          font-size: 36px;
          color: #ff4d4f;
          font-weight: bold;
        }

        .price-unit {
          font-size: 14px;
          color: #666;
          margin-left: 5px;
        }
      }

      &.original {
        .original-price {
          font-size: 14px;
          color: #999;
          text-decoration: line-through;
        }
      }
    }
  }

  .product-meta-list {
    .meta-item {
      display: flex;
      align-items: center;
      padding: 10px 0;
      border-bottom: 1px solid #f0f0f0;

      &:last-child {
        border-bottom: none;
      }

      .meta-label {
        width: 80px;
        color: #999;
        font-size: 14px;
        flex-shrink: 0;
      }

      .meta-value {
        color: #333;
        font-size: 14px;
      }
    }
  }

  .product-actions {
    display: flex;
    gap: 15px;
    margin-top: 25px;
    margin-bottom: 20px;

    .el-button {
      flex: 1;
      height: 48px;
      font-size: 16px;
      font-weight: 600;
    }
  }

  .product-services {
    display: flex;
    gap: 20px;
    padding-top: 15px;
    border-top: 1px solid #f0f0f0;

    .service-item {
      display: flex;
      align-items: center;
      gap: 5px;
      color: #666;
      font-size: 13px;

      i {
        color: #52c41a;
        font-size: 16px;
      }
    }
  }
}

.recommend-section {
  background: #fff;
  padding: 25px;
  border-radius: 8px;
  margin-top: 20px;

  .recommend-header {
    display: flex;
    align-items: baseline;
    margin-bottom: 20px;
    padding-bottom: 15px;
    border-bottom: 2px solid #f0f0f0;

    .recommend-title {
      font-size: 20px;
      color: #333;
      margin: 0;
      font-weight: 600;

      i {
        color: #ff4d4f;
        margin-right: 8px;
      }
    }

    .recommend-subtitle {
      margin-left: 15px;
      color: #999;
      font-size: 14px;
    }
  }

  .recommend-grid {
    display: grid;
    grid-template-columns: repeat(auto-fill, minmax(200px, 1fr));
    gap: 15px;
  }

  .recommend-card {
    background: #fff;
    border: 1px solid #f0f0f0;
    border-radius: 8px;
    overflow: hidden;
    cursor: pointer;
    transition: all 0.3s;

    &:hover {
      box-shadow: 0 4px 16px rgba(0, 0, 0, 0.12);
      border-color: #ff4d4f;

      .recommend-image img {
        transform: scale(1.05);
      }
    }

    .recommend-image {
      width: 100%;
      height: 200px;
      background: #f5f5f5;
      overflow: hidden;

      img {
        width: 100%;
        height: 100%;
        object-fit: cover;
        transition: transform 0.3s;
      }
    }

    .recommend-content {
      padding: 12px;

      .recommend-name {
        font-size: 14px;
        color: #333;
        margin-bottom: 8px;
        overflow: hidden;
        text-overflow: ellipsis;
        white-space: nowrap;
        font-weight: 500;
      }

      .recommend-meta {
        margin-bottom: 10px;

        .el-tag {
          margin-right: 5px;
        }
      }

      .recommend-footer {
        display: flex;
        justify-content: space-between;
        align-items: center;

        .recommend-price {
          .price-symbol {
            font-size: 12px;
            color: #ff4d4f;
          }

          .price-value {
            font-size: 18px;
            color: #ff4d4f;
            font-weight: bold;
          }
        }

        .recommend-sales {
          font-size: 12px;
          color: #999;
        }
      }
    }
  }
}

.detail-tabs {
  background: #fff;
  border-radius: 8px;
  margin-top: 20px;

  ::v-deep .el-tabs__header {
    margin-bottom: 0;
  }

  .detail-content {
    padding: 20px;
    line-height: 1.8;
    color: #666;
  }

  .service-content {
    padding: 20px;

    h3 {
      color: #333;
      margin-bottom: 15px;
    }

    ul {
      list-style: none;
      padding: 0;

      li {
        padding: 8px 0;
        color: #666;
        font-size: 14px;
      }
    }
  }
}
</style>
