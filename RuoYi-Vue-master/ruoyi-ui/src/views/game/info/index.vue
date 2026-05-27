<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="游戏名称" prop="gameName">
        <el-input
          v-model="queryParams.gameName"
          placeholder="请输入游戏名称"
          clearable
          size="small"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="状态" prop="status">
        <el-select v-model="queryParams.status" placeholder="请选择状态" clearable size="small">
          <el-option label="正常" value="0"/>
          <el-option label="停用" value="1"/>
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
          v-hasPermi="['game:info:add']"
        >新增</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="success"
          plain
          icon="el-icon-edit"
          size="mini"
          :disabled="single"
          @click="handleUpdate"
          v-hasPermi="['game:info:edit']"
        >修改</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="danger"
          plain
          icon="el-icon-delete"
          size="mini"
          :disabled="multiple"
          @click="handleDelete"
          v-hasPermi="['game:info:remove']"
        >删除</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="gameList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="游戏 ID" align="center" prop="gameId" width="80" />
      <el-table-column label="游戏名称" align="center" prop="gameName" :show-overflow-tooltip="true" />
      <el-table-column label="游戏图标" align="center" prop="gameIcon" width="100">
        <template slot-scope="scope">
          <el-image
            style="width: 50px; height: 50px"
            :src="getFullImageUrl(scope.row.gameIcon)"
            fit="cover"
          >
            <div slot="error" class="image-slot">
              <i class="el-icon-picture-outline" style="font-size: 30px; color: #909399"></i>
            </div>
          </el-image>
        </template>
      </el-table-column>
      <el-table-column label="货币单位" align="center" prop="currencyUnit" width="100">
        <template slot-scope="scope">
          <span>{{ scope.row.currencyUnit || '三角券' }}</span>
        </template>
      </el-table-column>
      <el-table-column label="汇率" align="center" prop="exchangeRate" width="120">
        <template slot-scope="scope">
          <span>1 元 = {{ scope.row.exchangeRate || 10 }} {{ scope.row.currencyUnit || '三角券' }}</span>
        </template>
      </el-table-column>
      <el-table-column label="游戏描述" align="center" prop="gameDescription" :show-overflow-tooltip="true" min-width="200">
        <template slot-scope="scope">
          <span>{{ scope.row.gameDescription || '暂无描述' }}</span>
        </template>
      </el-table-column>
      <el-table-column label="排序" align="center" prop="sortOrder" width="80" />
      <el-table-column label="状态" align="center" prop="status" width="80">
        <template slot-scope="scope">
          <el-switch
            v-model="scope.row.status"
            active-value="0"
            inactive-value="1"
            @change="handleStatusChange(scope.row)"
          ></el-switch>
        </template>
      </el-table-column>
      <el-table-column label="创建时间" align="center" prop="createTime" width="180">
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
            v-hasPermi="['game:info:edit']"
          >修改</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['game:info:remove']"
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

    <!-- 添加或修改游戏信息对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="700px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-form-item label="游戏名称" prop="gameName">
          <el-input v-model="form.gameName" placeholder="请输入游戏名称" />
        </el-form-item>

        <el-form-item label="游戏图标" prop="gameIcon">
          <el-row :gutter="10">
            <el-col :span="12">
              <el-upload
                class="icon-uploader"
                :action="uploadUrl"
                :show-file-list="false"
                :on-success="handleIconSuccess"
                :on-error="handleIconError"
                :before-upload="beforeIconUpload"
                :headers="headers"
              >
                <img v-if="form.gameIcon" :src="getFullImageUrl(form.gameIcon)" class="icon">
                <i v-else class="el-icon-plus icon-uploader-icon"></i>
              </el-upload>
              <div style="margin-top: 10px; font-size: 12px; color: #909399">
                支持 jpg、png 格式，大小不超过 2MB
              </div>
            </el-col>
            <el-col :span="12">
              <el-input
                v-model="form.gameIcon"
                type="textarea"
                :rows="4"
                placeholder="或输入图片 URL 地址"
              />
            </el-col>
          </el-row>
          <el-image
            v-if="form.gameIcon"
            style="width: 100px; height: 100px; margin-top: 10px; border: 1px solid #e4e7ed; border-radius: 4px"
            :src="getFullImageUrl(form.gameIcon)"
            fit="cover"
          >
            <div slot="error" class="image-slot">
              <i class="el-icon-picture-outline" style="font-size: 40px; color: #909399"></i>
            </div>
          </el-image>
        </el-form-item>

        <el-form-item label="货币单位" prop="currencyUnit">
          <el-input v-model="form.currencyUnit" placeholder="如：三角券、点券、金币" />
          <div style="margin-top: 5px; font-size: 12px; color: #909399">
            该游戏使用的货币名称
          </div>
        </el-form-item>

        <el-form-item label="充值汇率" prop="exchangeRate">
          <el-input-number v-model="form.exchangeRate" :min="0" :precision="2" :step="1" placeholder="1 元等于多少游戏货币" />
          <div style="margin-top: 5px; font-size: 12px; color: #909399">
            1 元人民币 = {{ form.exchangeRate || 0 }} {{ form.currencyUnit || '货币' }}
          </div>
        </el-form-item>

        <el-form-item label="商品分类" prop="productCategories">
          <el-tag
            v-for="(tag, index) in categoryTags"
            :key="index"
            closable
            :index="index"
            @close="handleCloseCategory"
            style="margin-right: 5px; margin-bottom: 5px"
          >
            {{ tag }}
          </el-tag>
          <el-input
            v-if="categoryInputVisible"
            ref="categoryInput"
            v-model="categoryInput"
            style="width: 150px;"
            size="mini"
            @keyup.enter.native="handleInputCategory"
            @blur="handleInputCategory"
          />
          <el-button v-else size="mini" @click="showCategoryInput">+ 添加分类</el-button>
          <div style="margin-top: 5px; font-size: 12px; color: #909399">
            按游戏分类，如：步枪、手枪、武器、圣遗物等
          </div>
        </el-form-item>

        <el-form-item label="商品品质" prop="productRarities">
          <el-tag
            v-for="(tag, index) in rarityTags"
            :key="index"
            closable
            :index="index"
            @close="handleCloseRarity"
            style="margin-right: 5px; margin-bottom: 5px"
          >
            {{ tag }}
          </el-tag>
          <el-input
            v-if="rarityInputVisible"
            ref="rarityInput"
            v-model="rarityInput"
            style="width: 150px;"
            size="mini"
            @keyup.enter.native="handleInputRarity"
            @blur="handleInputRarity"
          />
          <el-button v-else size="mini" @click="showRarityInput">+ 添加品质</el-button>
          <div style="margin-top: 5px; font-size: 12px; color: #909399">
            按游戏品质等级，如：消费级、工业级或 3 星、4 星、5 星等
          </div>
        </el-form-item>

        <el-form-item label="游戏描述" prop="gameDescription">
          <el-input v-model="form.gameDescription" type="textarea" placeholder="请输入游戏描述" :rows="3" />
        </el-form-item>
        <el-form-item label="排序" prop="sortOrder">
          <el-input-number v-model="form.sortOrder" :min="0" :max="999" />
        </el-form-item>
        <el-form-item label="状态" prop="status">
          <el-radio-group v-model="form.status">
            <el-radio label="0">正常</el-radio>
            <el-radio label="1">停用</el-radio>
          </el-radio-group>
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import { listGame, getGame, delGame, addGame, updateGame } from "@/api/game/info";

export default {
  name: "GameInfo",
  data() {
    return {
      // 遮罩层
      loading: true,
      // 选中数组
      ids: [],
      // 非单个禁用
      single: true,
      // 非多个禁用
      multiple: true,
      // 显示搜索条件
      showSearch: true,
      // 总条数
      total: 0,
      // 游戏表格数据
      gameList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 上传接口地址
      uploadUrl: process.env.VUE_APP_BASE_API + "/common/upload",
      // 上传请求头
      headers: {
        "Authorization": "Bearer " + this.$store.getters.token
      },
      // 分类标签
      categoryTags: [],
      categoryInput: '',
      categoryInputVisible: false,
      // 品质标签
      rarityTags: [],
      rarityInput: '',
      rarityInputVisible: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        gameName: undefined,
        status: undefined
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        gameName: [
          { required: true, message: "游戏名称不能为空", trigger: "blur" }
        ],
        currencyUnit: [
          { required: true, message: "货币单位不能为空", trigger: "blur" }
        ],
        exchangeRate: [
          { required: true, message: "汇率不能为空", trigger: "blur" }
        ],
        sortOrder: [
          { required: true, message: "排序不能为空", trigger: "blur" }
        ]
      }
    };
  },
  watch: {
    // 监听分类变化，同步到 form
    categoryTags: {
      handler(newVal) {
        this.form.productCategories = JSON.stringify(newVal);
      },
      deep: true
    },
    // 监听品质变化，同步到 form
    rarityTags: {
      handler(newVal) {
        this.form.productRarities = JSON.stringify(newVal);
      },
      deep: true
    }
  },
  created() {
    this.getList();
  },
  methods: {
    /** 查询游戏列表 */
    getList() {
      this.loading = true;
      listGame(this.queryParams).then(response => {
        this.gameList = response.rows;
        this.total = response.total;
        this.loading = false;
      });
    },
    // 取消按钮
    cancel() {
      this.open = false;
      this.reset();
    },
    // 表单重置
    reset() {
      this.form = {
        gameId: undefined,
        gameName: undefined,
        gameIcon: undefined,
        gameDescription: undefined,
        currencyUnit: '三角券',
        exchangeRate: 10,
        productCategories: '[]',
        productRarities: '[]',
        sortOrder: 0,
        status: "0"
      };
      this.categoryTags = [];
      this.rarityTags = [];
      this.categoryInput = '';
      this.categoryInputVisible = false;
      this.rarityInput = '';
      this.rarityInputVisible = false;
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
    // 多选框选中数据
    handleSelectionChange(selection) {
      this.ids = selection.map(item => item.gameId);
      this.single = selection.length !== 1;
      this.multiple = !selection.length;
    },
    /** 新增按钮操作 */
    handleAdd() {
      this.reset();
      this.open = true;
      this.title = "添加游戏";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const gameId = row.gameId || this.ids[0];
      getGame(gameId).then(response => {
        this.form = response.data;
        // 解析分类标签
        if (this.form.productCategories) {
          try {
            this.categoryTags = JSON.parse(this.form.productCategories);
          } catch (e) {
            this.categoryTags = [];
          }
        }
        // 解析品质标签
        if (this.form.productRarities) {
          try {
            this.rarityTags = JSON.parse(this.form.productRarities);
          } catch (e) {
            this.rarityTags = [];
          }
        }
        this.open = true;
        this.title = "修改游戏";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.gameId != undefined) {
            updateGame(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addGame(this.form).then(response => {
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
      const gameIds = row.gameId || this.ids;
      this.$modal.confirm('是否确认删除游戏编号为"' + gameIds + '"的数据项？').then(function() {
        return delGame(gameIds);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {});
    },
    /** 状态修改 */
    handleStatusChange(row) {
      let text = row.status === "0" ? "启用" : "停用";
      this.$modal.confirm('确认要"' + text + '""' + row.gameName + '"游戏吗？').then(() => {
        return updateGame(row);
      }).then(() => {
        this.$modal.msgSuccess(text + "成功");
      }).catch(function() {
        row.status = row.status === "0" ? "0" : "1";
      });
    },
    /** 图片上传成功 */
    handleIconSuccess(res, file) {
      console.log('上传响应:', res);
      if (res.code === 200 || res.code === 0) {
        // 若依返回格式可能是 fileName 或 url 或 imgUrl
        this.form.gameIcon = res.fileName || res.url || res.imgUrl;
        this.$message.success("上传成功");
      } else {
        this.$message.error(res.msg || "上传失败");
      }
    },
    /** 图片上传失败 */
    handleIconError(err) {
      console.error('上传错误:', err);
      this.$message.error("上传失败，请重试");
    },
    /** 图片上传前验证 */
    beforeIconUpload(file) {
      const isImage = file.type === 'image/jpeg' || file.type === 'image/png' || file.type === 'image/jpg';
      const isLt2M = file.size / 1024 / 1024 < 2;

      if (!isImage) {
        this.$message.error('只能上传 JPG/PNG 格式的图片!');
      }
      if (!isLt2M) {
        this.$message.error('图片大小不能超过 2MB!');
      }
      return isImage && isLt2M;
    },
    /** 获取完整图片 URL */
    getFullImageUrl(url) {
      if (!url) return '';
      // 如果已经是完整 URL（http 开头），直接返回
      if (url.startsWith('http://') || url.startsWith('https://')) {
        return url;
      }
      // 否则拼接基础 URL
      return process.env.VUE_APP_BASE_API + url;
    },
    // 显示分类输入框
    showCategoryInput() {
      this.categoryInputVisible = true;
      this.$nextTick(() => {
        this.$refs.categoryInput.$refs.input.focus();
      });
    },
    // 添加分类
    handleInputCategory() {
      if (this.categoryInput && !this.categoryTags.includes(this.categoryInput)) {
        this.categoryTags.push(this.categoryInput);
      }
      this.categoryInputVisible = false;
      this.categoryInput = '';
    },
    // 删除分类
    handleCloseCategory(tag) {
      const index = this.categoryTags.indexOf(tag);
      if (index > -1) {
        this.categoryTags.splice(index, 1);
      }
    },
    // 显示品质输入框
    showRarityInput() {
      this.rarityInputVisible = true;
      this.$nextTick(() => {
        this.$refs.rarityInput.$refs.input.focus();
      });
    },
    // 添加品质
    handleInputRarity() {
      if (this.rarityInput && !this.rarityTags.includes(this.rarityInput)) {
        this.rarityTags.push(this.rarityInput);
      }
      this.rarityInputVisible = false;
      this.rarityInput = '';
    },
    // 删除品质
    handleCloseRarity(tag) {
      const index = this.rarityTags.indexOf(tag);
      if (index > -1) {
        this.rarityTags.splice(index, 1);
      }
    }
  }
};
</script>

<style scoped>
.icon-uploader {
  border: 1px dashed #d9d9d9;
  border-radius: 6px;
  cursor: pointer;
  position: relative;
  overflow: hidden;
  width: 148px;
  height: 148px;
}

.icon-uploader:hover {
  border-color: #409EFF;
}

.icon-uploader-icon {
  font-size: 28px;
  color: #8c939d;
  width: 148px;
  height: 148px;
  line-height: 148px;
  text-align: center;
}

.icon {
  width: 148px;
  height: 148px;
  display: block;
  object-fit: cover;
}

.image-slot {
  display: flex;
  justify-content: center;
  align-items: center;
  width: 100%;
  height: 100%;
  background: #f5f7fa;
  color: #909399;
}
</style>
