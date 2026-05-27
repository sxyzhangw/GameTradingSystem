<template>
  <div class="favorite-container">
    <div class="page-header">
      <h2><i class="el-icon-star-on"></i> 我的收藏</h2>
      <el-button v-if="selectedRows.length > 0" type="danger" size="small" @click="handleBatchRemove">
        <i class="el-icon-delete"></i> 批量取消收藏
      </el-button>
    </div>

    <el-empty v-if="!loading && favoriteList.length === 0" description="暂无收藏商品" />

    <div v-else class="favorite-list">
      <el-card v-for="item in favoriteList" :key="item.favoriteId" class="favorite-card" shadow="hover">
        <el-checkbox v-model="item.checked" class="item-checkbox" @change="updateSelection"></el-checkbox>
        <div class="item-content" @click="viewProduct(item.productId)">
          <div class="item-image">
            <el-image :src="parseProductImage(item.productImage)" fit="cover" style="width: 100%; height: 100%;">
              <div slot="error" class="image-slot"><i class="el-icon-picture-outline"></i></div>
            </el-image>
          </div>
          <div class="item-info">
            <div class="item-title">{{ item.productName }}</div>
            <div class="item-price">
              <span class="price-symbol">¥</span>
              <span class="price-value">{{ item.price }}</span>
            </div>
            <div class="item-time">收藏于 {{ parseTime(item.createTime, '{y}-{m}-{d} {h}:{i}') }}</div>
          </div>
        </div>
        <div class="item-actions">
          <el-button type="danger" size="small" @click.stop="handleRemove(item)">
            <i class="el-icon-delete"></i> 取消收藏
          </el-button>
        </div>
      </el-card>
    </div>

    <pagination v-show="total > 0" :total="total" :page.sync="queryParams.pageNum" :limit.sync="queryParams.pageSize" @pagination="getList" />
  </div>
</template>

<script>
import { listFavorite, removeFavorite, batchRemoveFavorite } from "@/api/game/trade/favorite";

export default {
  name: "UserFavorite",
  data() {
    return {
      loading: true,
      total: 0,
      favoriteList: [],
      selectedRows: [],
      queryParams: { pageNum: 1, pageSize: 12 }
    };
  },
  created() {
    this.getList();
  },
  methods: {
    getList() {
      this.loading = true;
      listFavorite(this.queryParams).then(response => {
        this.favoriteList = response.rows.map(item => ({ ...item, checked: false }));
        this.total = response.total;
        this.loading = false;
      }).catch(() => { this.loading = false; });
    },
    parseProductImage(image) {
      if (!image) return '';
      if (image.startsWith('http://') || image.startsWith('https://')) {
        return image;
      }
      return process.env.VUE_APP_BASE_API + image;
    },
    viewProduct(productId) {
      this.$router.push({ path: '/game-trade/mall/detail', query: { id: productId } });
    },
    handleRemove(item) {
      this.$confirm('确定要取消收藏该商品吗？', '提示', {
        confirmButtonText: '确定', cancelButtonText: '取消', type: 'warning'
      }).then(() => {
        removeFavorite(item.favoriteId).then(() => {
          this.$message.success('已取消收藏');
          const favorites = JSON.parse(localStorage.getItem('userFavorites') || '{}');
          delete favorites[item.productId];
          localStorage.setItem('userFavorites', JSON.stringify(favorites));
          this.getList();
        });
      }).catch(() => {});
    },
    handleBatchRemove() {
      const ids = this.selectedRows.map(row => row.favoriteId);
      if (ids.length === 0) { this.$message.warning('请选择要取消收藏的商品'); return; }
      this.$confirm(`确定要取消收藏这 ${ids.length} 个商品吗？`, '提示', {
        confirmButtonText: '确定', cancelButtonText: '取消', type: 'warning'
      }).then(() => {
        batchRemoveFavorite(ids).then(() => {
          this.$message.success('批量取消收藏成功');
          const favorites = JSON.parse(localStorage.getItem('userFavorites') || '{}');
          ids.forEach(id => {
            const item = this.favoriteList.find(f => f.favoriteId === id);
            if (item) delete favorites[item.productId];
          });
          localStorage.setItem('userFavorites', JSON.stringify(favorites));
          this.getList();
        });
      }).catch(() => {});
    },
    updateSelection() {
      this.selectedRows = this.favoriteList.filter(item => item.checked);
    }
  }
};
</script>

<style scoped lang="scss">
.favorite-container { padding: 20px; max-width: 1200px; margin: 0 auto;
  .page-header { display: flex; justify-content: space-between; align-items: center; margin-bottom: 20px;
    h2 { font-size: 24px; color: #303133; margin: 0; i { color: #E6A23C; margin-right: 10px; } }
  }
  .favorite-list { display: grid; grid-template-columns: repeat(auto-fill, minmax(350px, 1fr)); gap: 20px; }
  .favorite-card { display: flex; align-items: center; padding: 15px; cursor: pointer; transition: all 0.3s;
    &:hover { transform: translateY(-2px); }
    .item-checkbox { margin-right: 15px; }
    .item-content { display: flex; flex: 1; gap: 15px;
      .item-image { width: 100px; height: 100px; flex-shrink: 0; border-radius: 8px; overflow: hidden; background: #f5f7fa;
        .image-slot { display: flex; justify-content: center; align-items: center; width: 100%; height: 100%; color: #909399; font-size: 24px; }
      }
      .item-info { flex: 1; display: flex; flex-direction: column; justify-content: space-between;
        .item-title { font-size: 16px; color: #303133; font-weight: bold; overflow: hidden; text-overflow: ellipsis; white-space: nowrap; }
        .item-price { .price-symbol { font-size: 14px; color: #f56c6c; } .price-value { font-size: 24px; color: #f56c6c; font-weight: bold; } }
        .item-time { font-size: 12px; color: #909399; }
      }
    }
    .item-actions { flex-shrink: 0; margin-left: 10px; }
  }
}
</style>
