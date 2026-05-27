-- ----------------------------
-- 若依游戏交易系统 - 完整数据库表结构
-- Database: gamesystem
-- Author: RuoYi-Vue Game Trading System
-- Date: 2025-05-22
-- Version: 1.0.0
-- ----------------------------

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- 1. 游戏信息表
-- ----------------------------
DROP TABLE IF EXISTS `game_info`;
CREATE TABLE `game_info` (
                             `game_id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '游戏 ID',
                             `game_name` varchar(100) NOT NULL COMMENT '游戏名称',
                             `game_icon` varchar(500) DEFAULT NULL COMMENT '游戏图标 URL',
                             `game_description` varchar(1000) DEFAULT NULL COMMENT '游戏描述',
                             `sort_order` int(4) DEFAULT '0' COMMENT '排序顺序',
                             `status` char(1) DEFAULT '0' COMMENT '状态（0 正常 1 停用）',
                             `del_flag` char(1) DEFAULT '0' COMMENT '删除标志（0 代表存在 2 代表删除）',
                             `create_by` varchar(64) DEFAULT '' COMMENT '创建者',
                             `create_time` datetime DEFAULT NULL COMMENT '创建时间',
                             `update_by` varchar(64) DEFAULT '' COMMENT '更新者',
                             `update_time` datetime DEFAULT NULL COMMENT '更新时间',
                             PRIMARY KEY (`game_id`),
                             KEY `idx_game_name` (`game_name`),
                             KEY `idx_status` (`status`),
                             KEY `idx_del_flag` (`del_flag`)
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8mb4 COMMENT='游戏信息表';

-- ----------------------------
-- 2. 皮肤分类表（树形结构）
-- ----------------------------
DROP TABLE IF EXISTS `skin_category`;
CREATE TABLE `skin_category` (
                                 `category_id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '分类 ID',
                                 `game_id` bigint(20) NOT NULL COMMENT '游戏 ID',
                                 `parent_id` bigint(20) DEFAULT '0' COMMENT '父分类 ID',
                                 `category_name` varchar(100) NOT NULL COMMENT '分类名称',
                                 `category_icon` varchar(500) DEFAULT NULL COMMENT '分类图标 URL',
                                 `sort_order` int(4) DEFAULT '0' COMMENT '排序顺序',
                                 `status` char(1) DEFAULT '0' COMMENT '状态（0 正常 1 停用）',
                                 `del_flag` char(1) DEFAULT '0' COMMENT '删除标志（0 代表存在 2 代表删除）',
                                 `create_by` varchar(64) DEFAULT '' COMMENT '创建者',
                                 `create_time` datetime DEFAULT NULL COMMENT '创建时间',
                                 `update_by` varchar(64) DEFAULT '' COMMENT '更新者',
                                 `update_time` datetime DEFAULT NULL COMMENT '更新时间',
                                 PRIMARY KEY (`category_id`),
                                 KEY `idx_game_id` (`game_id`),
                                 KEY `idx_parent_id` (`parent_id`),
                                 KEY `idx_status` (`status`),
                                 KEY `idx_del_flag` (`del_flag`)
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8mb4 COMMENT='皮肤分类表';

-- ----------------------------
-- 3. 皮肤品质表（稀有度）
-- ----------------------------
DROP TABLE IF EXISTS `skin_rarity`;
CREATE TABLE `skin_rarity` (
                               `rarity_id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '品质 ID',
                               `rarity_name` varchar(50) NOT NULL COMMENT '品质名称',
                               `rarity_color` varchar(20) DEFAULT NULL COMMENT '品质颜色（十六进制）',
                               `sort_order` int(4) DEFAULT '0' COMMENT '排序顺序',
                               `status` char(1) DEFAULT '0' COMMENT '状态（0 正常 1 停用）',
                               `create_time` datetime DEFAULT NULL COMMENT '创建时间',
                               PRIMARY KEY (`rarity_id`),
                               KEY `idx_status` (`status`)
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8mb4 COMMENT='皮肤品质表';

-- ----------------------------
-- 4. 交易商品表
-- ----------------------------
DROP TABLE IF EXISTS `trade_product`;
CREATE TABLE `trade_product` (
                                 `product_id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '商品 ID',
                                 `seller_id` bigint(20) NOT NULL COMMENT '卖家 ID',
                                 `game_id` bigint(20) NOT NULL COMMENT '游戏 ID',
                                 `category_id` bigint(20) NOT NULL COMMENT '分类 ID',
                                 `rarity_id` bigint(20) DEFAULT NULL COMMENT '品质 ID',
                                 `product_name` varchar(200) NOT NULL COMMENT '商品名称',
                                 `product_description` varchar(1000) DEFAULT NULL COMMENT '商品描述',
                                 `product_images` varchar(2000) DEFAULT NULL COMMENT '商品图片（JSON 数组）',
                                 `price` decimal(10,2) NOT NULL COMMENT '价格（三角券）',
                                 `market_price` decimal(10,2) DEFAULT NULL COMMENT '市场价',
                                 `stock_quantity` int(11) DEFAULT '1' COMMENT '库存数量',
                                 `sales_count` int(11) DEFAULT '0' COMMENT '销量',
                                 `view_count` int(11) DEFAULT '0' COMMENT '浏览次数',
                                 `favorite_count` int(11) DEFAULT '0' COMMENT '收藏次数',
                                 `delivery_type` char(1) DEFAULT '2' COMMENT '发货方式（1 自动发货 2 手动发货）',
                                 `auto_delivery_data` text COMMENT '自动发货数据（加密）',
                                 `product_status` char(1) DEFAULT '0' COMMENT '商品状态（0 出售中 1 已售罄 2 已下架）',
                                 `audit_status` char(1) DEFAULT '0' COMMENT '审核状态（0 待审核 1 已通过 2 已拒绝）',
                                 `is_recommend` char(1) DEFAULT '0' COMMENT '是否推荐（0 否 1 是）',
                                 `is_hot` char(1) DEFAULT '0' COMMENT '是否热门（0 否 1 是）',
                                 `remark` varchar(500) DEFAULT NULL COMMENT '备注',
                                 `del_flag` char(1) DEFAULT '0' COMMENT '删除标志（0 代表存在 2 代表删除）',
                                 `create_by` varchar(64) DEFAULT '' COMMENT '创建者',
                                 `create_time` datetime DEFAULT NULL COMMENT '创建时间',
                                 `update_by` varchar(64) DEFAULT '' COMMENT '更新者',
                                 `update_time` datetime DEFAULT NULL COMMENT '更新时间',
                                 PRIMARY KEY (`product_id`),
                                 KEY `idx_seller_id` (`seller_id`),
                                 KEY `idx_game_id` (`game_id`),
                                 KEY `idx_category_id` (`category_id`),
                                 KEY `idx_product_status` (`product_status`),
                                 KEY `idx_audit_status` (`audit_status`),
                                 KEY `idx_create_time` (`create_time`),
                                 KEY `idx_del_flag` (`del_flag`)
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8mb4 COMMENT='交易商品表';

-- ----------------------------
-- 5. 交易订单表
-- ----------------------------
DROP TABLE IF EXISTS `trade_order`;
CREATE TABLE `trade_order` (
                               `order_id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '订单 ID',
                               `order_no` varchar(64) NOT NULL COMMENT '订单编号',
                               `buyer_id` bigint(20) NOT NULL COMMENT '买家 ID',
                               `seller_id` bigint(20) NOT NULL COMMENT '卖家 ID',
                               `game_id` bigint(20) NOT NULL COMMENT '游戏 ID',
                               `total_amount` decimal(10,2) NOT NULL COMMENT '订单总额（三角券）',
                               `service_fee` decimal(10,2) DEFAULT '0.00' COMMENT '平台服务费',
                               `actual_amount` decimal(10,2) NOT NULL COMMENT '实付金额',
                               `order_status` char(2) NOT NULL DEFAULT '00' COMMENT '订单状态（00 待付款 01 待发货 02 待收货 03 已完成 10 已取消 11 退款中 12 已退款）',
                               `payment_method` varchar(20) DEFAULT NULL COMMENT '支付方式（wallet 钱包/alipay 支付宝/wechat 微信）',
                               `payment_time` datetime DEFAULT NULL COMMENT '支付时间',
                               `delivery_time` datetime DEFAULT NULL COMMENT '发货时间',
                               `receive_time` datetime DEFAULT NULL COMMENT '确认收货时间',
                               `complete_time` datetime DEFAULT NULL COMMENT '完成时间',
                               `cancel_time` datetime DEFAULT NULL COMMENT '取消时间',
                               `close_reason` varchar(500) DEFAULT NULL COMMENT '关闭原因',
                               `buyer_message` varchar(500) DEFAULT NULL COMMENT '买家留言',
                               `seller_message` varchar(500) DEFAULT NULL COMMENT '卖家回复',
                               `del_flag` char(1) DEFAULT '0' COMMENT '删除标志（0 代表存在 2 代表删除）',
                               `create_by` varchar(64) DEFAULT '' COMMENT '创建者',
                               `create_time` datetime DEFAULT NULL COMMENT '创建时间',
                               `update_by` varchar(64) DEFAULT '' COMMENT '更新者',
                               `update_time` datetime DEFAULT NULL COMMENT '更新时间',
                               PRIMARY KEY (`order_id`),
                               UNIQUE KEY `uk_order_no` (`order_no`),
                               KEY `idx_buyer_id` (`buyer_id`),
                               KEY `idx_seller_id` (`seller_id`),
                               KEY `idx_game_id` (`game_id`),
                               KEY `idx_order_status` (`order_status`),
                               KEY `idx_create_time` (`create_time`),
                               KEY `idx_del_flag` (`del_flag`)
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8mb4 COMMENT='交易订单表';

-- ----------------------------
-- 6. 订单商品关联表
-- ----------------------------
DROP TABLE IF EXISTS `order_product`;
CREATE TABLE `order_product` (
                                 `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键 ID',
                                 `order_id` bigint(20) NOT NULL COMMENT '订单 ID',
                                 `product_id` bigint(20) NOT NULL COMMENT '商品 ID',
                                 `product_name` varchar(200) NOT NULL COMMENT '商品名称（快照）',
                                 `product_image` varchar(500) DEFAULT NULL COMMENT '商品图片（快照）',
                                 `price` decimal(10,2) NOT NULL COMMENT '购买价格',
                                 `quantity` int(11) DEFAULT '1' COMMENT '购买数量',
                                 `subtotal` decimal(10,2) NOT NULL COMMENT '小计金额',
                                 `create_time` datetime DEFAULT NULL COMMENT '创建时间',
                                 PRIMARY KEY (`id`),
                                 KEY `idx_order_id` (`order_id`),
                                 KEY `idx_product_id` (`product_id`)
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8mb4 COMMENT='订单商品关联表';

-- ----------------------------
-- 7. 商品收藏表
-- ----------------------------
DROP TABLE IF EXISTS `product_favorite`;
CREATE TABLE `product_favorite` (
                                    `favorite_id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '收藏 ID',
                                    `user_id` bigint(20) NOT NULL COMMENT '用户 ID',
                                    `product_id` bigint(20) NOT NULL COMMENT '商品 ID',
                                    `user_name` varchar(30) DEFAULT NULL COMMENT '用户昵称（冗余）',
                                    `product_name` varchar(200) DEFAULT NULL COMMENT '商品名称（冗余）',
                                    `product_image` varchar(500) DEFAULT NULL COMMENT '商品图片（冗余）',
                                    `price` decimal(10,2) DEFAULT NULL COMMENT '商品价格（冗余）',
                                    `del_flag` char(1) DEFAULT '0' COMMENT '删除标志（0 代表存在 2 代表删除）',
                                    `create_by` varchar(64) DEFAULT '' COMMENT '创建者',
                                    `create_time` datetime DEFAULT NULL COMMENT '创建时间',
                                    `update_by` varchar(64) DEFAULT '' COMMENT '更新者',
                                    `update_time` datetime DEFAULT NULL COMMENT '更新时间',
                                    PRIMARY KEY (`favorite_id`),
                                    UNIQUE KEY `uk_user_product` (`user_id`, `product_id`),
                                    KEY `idx_user_id` (`user_id`),
                                    KEY `idx_product_id` (`product_id`),
                                    KEY `idx_del_flag` (`del_flag`)
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8mb4 COMMENT='商品收藏表';

-- ----------------------------
-- 8. 用户钱包表
-- ----------------------------
DROP TABLE IF EXISTS `user_wallet`;
CREATE TABLE `user_wallet` (
                               `wallet_id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '钱包 ID',
                               `user_id` bigint(20) NOT NULL COMMENT '用户 ID',
                               `balance` decimal(10,2) DEFAULT '0.00' COMMENT '可用余额（三角券）',
                               `frozen_balance` decimal(10,2) DEFAULT '0.00' COMMENT '冻结余额（三角券）',
                               `total_recharge` decimal(10,2) DEFAULT '0.00' COMMENT '累计充值金额',
                               `total_consumption` decimal(10,2) DEFAULT '0.00' COMMENT '累计消费金额',
                               `total_income` decimal(10,2) DEFAULT '0.00' COMMENT '累计收入金额',
                               `pay_password` varchar(255) DEFAULT NULL COMMENT '支付密码（加密）',
                               `status` char(1) DEFAULT '0' COMMENT '状态（0 正常 1 冻结）',
                               `del_flag` char(1) DEFAULT '0' COMMENT '删除标志（0 代表存在 2 代表删除）',
                               `create_by` varchar(64) DEFAULT '' COMMENT '创建者',
                               `create_time` datetime DEFAULT NULL COMMENT '创建时间',
                               `update_by` varchar(64) DEFAULT '' COMMENT '更新者',
                               `update_time` datetime DEFAULT NULL COMMENT '更新时间',
                               PRIMARY KEY (`wallet_id`),
                               UNIQUE KEY `uk_user_id` (`user_id`),
                               KEY `idx_status` (`status`),
                               KEY `idx_del_flag` (`del_flag`)
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8mb4 COMMENT='用户钱包表';

-- ----------------------------
-- 9. 钱包流水表
-- ----------------------------
DROP TABLE IF EXISTS `wallet_flow`;
CREATE TABLE `wallet_flow` (
                               `flow_id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '流水 ID',
                               `wallet_id` bigint(20) NOT NULL COMMENT '钱包 ID',
                               `user_id` bigint(20) NOT NULL COMMENT '用户 ID',
                               `flow_type` char(2) NOT NULL COMMENT '流水类型（01 充值 02 消费 03 提现 04 转账 05 收款 06 退款 07 平台补贴）',
                               `amount` decimal(10,2) NOT NULL COMMENT '金额',
                               `balance_before` decimal(10,2) DEFAULT NULL COMMENT '变动前余额',
                               `balance_after` decimal(10,2) DEFAULT NULL COMMENT '变动后余额',
                               `related_order` varchar(64) DEFAULT NULL COMMENT '关联订单号',
                               `flow_description` varchar(500) DEFAULT NULL COMMENT '流水描述',
                               `del_flag` char(1) DEFAULT '0' COMMENT '删除标志（0 代表存在 2 代表删除）',
                               `create_by` varchar(64) DEFAULT '' COMMENT '创建者',
                               `create_time` datetime DEFAULT NULL COMMENT '创建时间',
                               `update_by` varchar(64) DEFAULT '' COMMENT '更新者',
                               `update_time` datetime DEFAULT NULL COMMENT '更新时间',
                               PRIMARY KEY (`flow_id`),
                               KEY `idx_wallet_id` (`wallet_id`),
                               KEY `idx_user_id` (`user_id`),
                               KEY `idx_flow_type` (`flow_type`),
                               KEY `idx_related_order` (`related_order`),
                               KEY `idx_create_time` (`create_time`),
                               KEY `idx_del_flag` (`del_flag`)
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8mb4 COMMENT='钱包流水表';

-- ----------------------------
-- 10. 充值记录表
-- ----------------------------
DROP TABLE IF EXISTS `recharge_record`;
CREATE TABLE `recharge_record` (
                                   `recharge_id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '充值 ID',
                                   `user_id` bigint(20) NOT NULL COMMENT '用户 ID',
                                   `order_no` varchar(64) NOT NULL COMMENT '充值订单号',
                                   `amount` decimal(10,2) NOT NULL COMMENT '充值金额（人民币）',
                                   `triangle_coins` decimal(10,2) NOT NULL COMMENT '获得的三角券',
                                   `exchange_rate` decimal(10,4) DEFAULT NULL COMMENT '汇率（人民币：三角券）',
                                   `payment_method` varchar(20) DEFAULT NULL COMMENT '支付方式（alipay/wechat/bank）',
                                   `payment_status` char(1) DEFAULT '0' COMMENT '支付状态（0 待支付 1 已支付 2 已关闭）',
                                   `payment_time` datetime DEFAULT NULL COMMENT '支付成功时间',
                                   `callback_data` text COMMENT '支付回调数据',
                                   `del_flag` char(1) DEFAULT '0' COMMENT '删除标志（0 代表存在 2 代表删除）',
                                   `create_by` varchar(64) DEFAULT '' COMMENT '创建者',
                                   `create_time` datetime DEFAULT NULL COMMENT '创建时间',
                                   `update_by` varchar(64) DEFAULT '' COMMENT '更新者',
                                   `update_time` datetime DEFAULT NULL COMMENT '更新时间',
                                   PRIMARY KEY (`recharge_id`),
                                   UNIQUE KEY `uk_order_no` (`order_no`),
                                   KEY `idx_user_id` (`user_id`),
                                   KEY `idx_payment_status` (`payment_status`),
                                   KEY `idx_create_time` (`create_time`),
                                   KEY `idx_del_flag` (`del_flag`)
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8mb4 COMMENT='充值记录表';

-- ----------------------------
-- 11. 购物车表
-- ----------------------------
DROP TABLE IF EXISTS `cart`;
CREATE TABLE `cart` (
                        `cart_id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '购物车 ID',
                        `user_id` bigint(20) NOT NULL COMMENT '用户 ID',
                        `product_id` bigint(20) NOT NULL COMMENT '商品 ID',
                        `quantity` int(11) NOT NULL DEFAULT '1' COMMENT '数量',
                        `checked` char(1) NOT NULL DEFAULT '1' COMMENT '是否选中（0 否 1 是）',
                        `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
                        `update_time` datetime DEFAULT NULL COMMENT '更新时间',
                        `remark` varchar(500) DEFAULT NULL COMMENT '备注',
                        PRIMARY KEY (`cart_id`),
                        KEY `idx_user_id` (`user_id`),
                        KEY `idx_product_id` (`product_id`),
                        UNIQUE KEY `uk_user_product` (`user_id`,`product_id`)
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8mb4 COMMENT='购物车表';

-- ----------------------------
-- 初始化数据 - 游戏信息
-- ----------------------------
INSERT INTO `game_info` VALUES
                            (1, 'CSGO', '/images/games/csgo.png', '反恐精英：全球攻势', 1, '0', '0', 'admin', sysdate(), '', NULL),
                            (2, '三角洲行动', '/images/games/delta.png', '三角洲行动', 2, '0', '0', 'admin', sysdate(), '', NULL);

-- ----------------------------
-- 初始化数据 - 皮肤分类（CSGO）
-- ----------------------------
INSERT INTO `skin_category` VALUES
                                (1, 1, 0, '步枪', '/images/categories/rifle.png', 1, '0', '0', 'admin', sysdate(), '', NULL),
                                (2, 1, 0, '手枪', '/images/categories/pistol.png', 2, '0', '0', 'admin', sysdate(), '', NULL),
                                (3, 1, 0, '狙击枪', '/images/categories/sniper.png', 3, '0', '0', 'admin', sysdate(), '', NULL),
                                (4, 1, 0, '刀', '/images/categories/knife.png', 4, '0', '0', 'admin', sysdate(), '', NULL),
                                (5, 1, 0, '手套', '/images/categories/gloves.png', 5, '0', '0', 'admin', sysdate(), '', NULL);

-- ----------------------------
-- 初始化数据 - 皮肤分类（三角洲行动）
-- ----------------------------
INSERT INTO `skin_category` VALUES
                                (6, 2, 0, '主武器', '/images/categories/primary.png', 1, '0', '0', 'admin', sysdate(), '', NULL),
                                (7, 2, 0, '副武器', '/images/categories/secondary.png', 2, '0', '0', 'admin', sysdate(), '', NULL),
                                (8, 2, 0, '近战武器', '/images/categories/melee.png', 3, '0', '0', 'admin', sysdate(), '', NULL);

-- ----------------------------
-- 初始化数据 - 皮肤品质
-- ----------------------------
INSERT INTO `skin_rarity` VALUES
                              (1, '消费级', '#B0C3D9', 1, '0', sysdate()),
                              (2, '工业级', '#5E98D9', 2, '0', sysdate()),
                              (3, '军规级', '#4B69FF', 3, '0', sysdate()),
                              (4, '受限', '#8847FF', 4, '0', sysdate()),
                              (5, '保密', '#D32CE6', 5, '0', sysdate()),
                              (6, '隐秘', '#EB4B4B', 6, '0', sysdate()),
                              (7, '罕见特殊', '#FFE64B', 7, '0', sysdate()),
                              (8, '非凡', '#FF69B4', 8, '0', sysdate());

SET FOREIGN_KEY_CHECKS = 1;
