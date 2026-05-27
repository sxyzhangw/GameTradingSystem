<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="商品名称" prop="productName">
        <el-input
          v-model="queryParams.productName"
          placeholder="请输入商品名称"
          clearable
          size="small"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>

      <el-form-item label="游戏" prop="gameId">
        <el-select v-model="queryParams.gameId" placeholder="请选择游戏" clearable size="small">
          <el-option label="三角洲行动" value="1" />
          <el-option label="CSGO" value="2" />
        </el-select>
      </el-form-item>

      <el-form-item label="商品状态" prop="productStatus">
        <el-select v-model="queryParams.productStatus" placeholder="请选择状态" clearable size="small">
          <el-option label="出售中" value="0" />
          <el-option label="已售罄" value="1" />
          <el-option label="已下架" value="2" />
        </el-select>
      </el-form-item>

      <el-form-item>
        <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5">
        <el-button
          type="primary"
          plain
          icon="el-icon-plus"
          size="mini"
          @click="handleAdd"
        >新增</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="danger"
          plain
          icon="el-icon-delete"
          size="mini"
          :disabled="multiple"
          @click="handleDelete"
        >删除</el-button>
      </el-col>
    </el-row>

    <el-table v-loading="loading" :data="productList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="商品图片" align="center" prop="productImages" width="100">
        <template slot-scope="scope">
          <el-image
            v-if="scope.row.productImages"
            :src="parseProductImage(scope.row.productImages)"
            :preview-src-list="[parseProductImage(scope.row.productImages)]"
            style="width: 50px; height: 50px; border-radius: 4px;"
            fit="cover"
          >
            <div slot="error" style="display:flex;justify-content:center;align-items:center;width:100%;height:100%;background:#f5f7fa;color:#909399;font-size:12px;">无图片</div>
          </el-image>
          <span v-else style="color:#909399;font-size:12px;">无图片</span>
        </template>
      </el-table-column>
      <el-table-column label="商品 ID" align="center" prop="productId" width="80" />
      <el-table-column label="商品名称" align="center" prop="productName" :show-overflow-tooltip="true" />
      <el-table-column label="价格 (三角券)" align="center" prop="price" width="100" />
      <el-table-column label="库存" align="center" prop="stockQuantity" width="80" />
      <el-table-column label="销量" align="center" prop="salesCount" width="80" />
      <el-table-column label="状态" align="center" prop="productStatus" width="80">
        <template slot-scope="scope">
          <el-tag v-if="scope.row.productStatus === '0'" type="success">出售中</el-tag>
          <el-tag v-else-if="scope.row.productStatus === '1'" type="warning">已售罄</el-tag>
          <el-tag v-else type="info">已下架</el-tag>
        </template>
      </el-table-column>
      <el-table-column label="审核状态" align="center" prop="auditStatus" width="80">
        <template slot-scope="scope">
          <el-tag v-if="scope.row.auditStatus === '0'" type="warning">待审核</el-tag>
          <el-tag v-else-if="scope.row.auditStatus === '1'" type="success">已通过</el-tag>
          <el-tag v-else type="danger">已拒绝</el-tag>
        </template>
      </el-table-column>
      <el-table-column label="上架时间" align="center" prop="createTime" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.createTime, '{y}-{m}-{d} {h}:{i}:{s}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width" width="200">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
          >修改</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
          >删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <pagination
      v-show="total>0"
      :total="total"
      :page.sync="queryParams.pageNum"
      :limit.sync="queryParams.pageSize"
      @pagination="getList"
    />

    <el-dialog :title="title" :visible.sync="open" width="800px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="120px">
        <el-row>
          <el-col :span="12">
            <el-form-item label="商品名称" prop="productName">
              <el-input v-model="form.productName" placeholder="请输入商品名称" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="所属游戏" prop="gameId">
              <el-select v-model="form.gameId" placeholder="请选择游戏">
                <el-option label="三角洲行动" value="1" />
                <el-option label="CSGO" value="2" />
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>

        <el-row>
          <el-col :span="12">
            <el-form-item label="商品价格" prop="price">
              <el-input-number v-model="form.price" :min="0" :precision="2" placeholder="请输入价格（三角券）" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="库存数量" prop="stockQuantity">
              <el-input-number v-model="form.stockQuantity" :min="0" placeholder="请输入库存数量" />
            </el-form-item>
          </el-col>
        </el-row>

        <!-- 商品图片上传 -->
        <el-form-item label="商品图片" prop="productImages">
          <el-upload
            class="product-image-uploader"
            :action="uploadUrl"
            :headers="uploadHeaders"
            :show-file-list="false"
            :on-success="handleUploadSuccess"
            :on-error="handleUploadError"
            :before-upload="beforeUpload"
            accept="image/*"
          >
            <img v-if="previewImageUrl" :src="previewImageUrl" class="uploaded-image" />
            <i v-else class="el-icon-plus uploader-icon"></i>
            <div slot="tip" class="el-upload__tip" style="margin-top:5px;color:#909399;font-size:12px;">
              支持 jpg/png 格式，不超过 5MB
            </div>
          </el-upload>
        </el-form-item>

        <el-form-item label="商品描述" prop="productDescription">
          <el-input v-model="form.productDescription" type="textarea" :rows="3" placeholder="请输入商品描述" />
        </el-form-item>

        <el-row>
          <el-col :span="12">
            <el-form-item label="发货方式" prop="deliveryType">
              <el-radio-group v-model="form.deliveryType">
                <el-radio label="auto">自动发货</el-radio>
                <el-radio label="manual">手动发货</el-radio>
              </el-radio-group>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="商品状态" prop="productStatus">
              <el-radio-group v-model="form.productStatus">
                <el-radio label="0">出售中</el-radio>
                <el-radio label="1">已售罄</el-radio>
                <el-radio label="2">已下架</el-radio>
              </el-radio-group>
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import { listProduct, getProduct, delProduct, addProduct, updateProduct } from "@/api/game/trade/product";
import Pagination from "@/components/Pagination";
import { getToken } from "@/utils/auth";

export default {
  name: "Product",
  components: {
    Pagination
  },
  data() {
    return {
      loading: true,
      showSearch: true,
      ids: [],
      multiple: true,
      total: 0,
      productList: [],
      open: false,
      title: "",
      form: {},
      uploadUrl: process.env.VUE_APP_BASE_API + "/common/upload",
      uploadHeaders: { Authorization: "Bearer " + getToken() },
      previewImageUrl: '',
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        productName: undefined,
        gameId: undefined,
        productStatus: undefined
      },
      rules: {
        productName: [{ required: true, message: "商品名称不能为空", trigger: "blur" }],
        gameId: [{ required: true, message: "所属游戏不能为空", trigger: "change" }],
        price: [{ required: true, message: "价格不能为空", trigger: "blur" }],
        stockQuantity: [{ required: true, message: "库存不能为空", trigger: "blur" }]
      }
    };
  },
  created() {
    this.getList();
  },
  methods: {
    /** 查询商品列表 */
    getList() {
      this.loading = true;
      listProduct(this.queryParams).then(response => {
        this.productList = response.rows;
        this.total = response.total;
        this.loading = false;
      });
    },

    /** 解析商品图片 */
    parseProductImage(images) {
      if (!images) return '';
      try {
        const arr = JSON.parse(images);
        return Array.isArray(arr) ? arr[0] : images;
      } catch (e) {
        return images;
      }
    },

    /** 取消按钮 */
    cancel() {
      this.open = false;
      this.reset();
    },

    /** 表单重置 */
    reset() {
      this.form = {
        productId: null,
        productName: null,
        gameId: null,
        price: null,
        stockQuantity: null,
        productDescription: null,
        productImages: null,
        deliveryType: 'auto',
        productStatus: '0'
      };
      this.previewImageUrl = '';
      this.resetForm("form");
    },

    /** 搜索按钮操作 */
    handleQuery() {
      this.queryParams.pageNum = 1;
      this.getList();
    },

    /** 重置按钮操作 */
    resetQuery() {
      this.resetForm("queryForm");
      this.handleQuery();
    },

    /** 多选框选中数据 */
    handleSelectionChange(selection) {
      this.ids = selection.map(item => item.productId);
      this.multiple = !selection.length;
    },

    /** 新增按钮操作 */
    handleAdd() {
      this.reset();
      this.open = true;
      this.title = "添加商品";
    },

    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const productId = row.productId || this.ids[0];
      getProduct(productId).then(response => {
        this.form = response.data;
        this.previewImageUrl = this.parseProductImage(this.form.productImages);
        this.open = true;
        this.title = "修改商品";
      });
    },

    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.productId != null) {
            updateProduct(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addProduct(this.form).then(response => {
              this.$modal.msgSuccess("新增成功");
              this.open = false;
              this.getList();
            });
          }
        }
      });
    },

    /** 删除按钮操作 */
    handleDelete(row) {
      const productIds = row.productId || this.ids;
      this.$modal.confirm('是否确认删除商品编号为"' + productIds + '"的数据项？').then(() => {
        return delProduct(productIds);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {});
    },

    /** 导出按钮操作 */
    handleExport() {
      this.download('game/trade/product/export', {
        ...this.queryParams
      }, `product_${new Date().getTime()}.xlsx`);
    },

    /** 上传前校验 */
    beforeUpload(file) {
      const isImage = file.type.startsWith('image/');
      const isLt5M = file.size / 1024 / 1024 < 5;

      if (!isImage) {
        this.$message.error('只能上传图片文件！');
        return false;
      }
      if (!isLt5M) {
        this.$message.error('图片大小不能超过 5MB！');
        return false;
      }
      return true;
    },

    /** 上传成功回调 */
    handleUploadSuccess(response) {
      if (response.code === 200) {
        // 若依返回的图片 URL
        const imageUrl = response.url || response.fileName;
        // 保存为 JSON 数组格式（支持多图扩展）
        this.form.productImages = JSON.stringify([imageUrl]);
        this.previewImageUrl = imageUrl;
        this.$message.success('图片上传成功');
      } else {
        this.$message.error(response.msg || '图片上传失败');
      }
    },

    /** 上传失败回调 */
    handleUploadError() {
      this.$message.error('图片上传失败，请重试');
    }
  }
};
</script>

<style scoped lang="scss">
.product-image-uploader {
  .el-upload {
    border: 1px dashed #d9d9d9;
    border-radius: 6px;
    cursor: pointer;
    position: relative;
    overflow: hidden;
    transition: all 0.3s;

    &:hover {
      border-color: #409EFF;
    }
  }

  .uploader-icon {
    font-size: 28px;
    color: #8c939d;
    width: 120px;
    height: 120px;
    line-height: 120px;
    text-align: center;
  }

  .uploaded-image {
    width: 120px;
    height: 120px;
    display: block;
    object-fit: cover;
    border-radius: 4px;
  }
}
</style>
