-- 创建商品浏览记录表
CREATE TABLE `yx_store_product_browse` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'ID',
  `uid` bigint(20) NOT NULL COMMENT '用户uid',
  `product_id` bigint(20) NOT NULL COMMENT '商品id',
  `category` varchar(20) DEFAULT NULL COMMENT '商品类型',
  `browse_time` int(11) NOT NULL COMMENT '浏览时间',
  `mer_id` int(11) DEFAULT '0' COMMENT '商户id',
  `create_time` int(11) NOT NULL DEFAULT '0' COMMENT '创建时间',
  PRIMARY KEY (`id`),
  KEY `uid` (`uid`),
  KEY `product_id` (`product_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='商品浏览记录表';

-- 创建订单物流信息表
CREATE TABLE `yx_order_logistics` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'ID',
  `order_id` bigint(20) NOT NULL COMMENT '订单ID',
  `delivery_id` varchar(50) DEFAULT NULL COMMENT '快递单号',
  `delivery_name` varchar(20) DEFAULT NULL COMMENT '快递公司代码',
  `status` varchar(20) DEFAULT NULL COMMENT '物流状态',
  `trajectory` text COMMENT '物流轨迹信息（JSON格式）',
  `current_location` varchar(100) DEFAULT NULL COMMENT '当前物流位置',
  `update_time` int(11) NOT NULL COMMENT '最新更新时间',
  `is_latest` tinyint(1) NOT NULL DEFAULT '1' COMMENT '是否同步到最新',
  `create_time` int(11) NOT NULL DEFAULT '0' COMMENT '创建时间',
  PRIMARY KEY (`id`),
  KEY `order_id` (`order_id`),
  KEY `delivery_id` (`delivery_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='订单物流信息表';

-- 创建会员等级配置表
CREATE TABLE `yx_level_config` (
  `id` int(11) NOT NULL AUTO_INCREMENT COMMENT 'ID',
  `name` varchar(50) NOT NULL COMMENT '等级名称',
  `grade` int(11) NOT NULL COMMENT '等级',
  `need_integral` int(11) NOT NULL DEFAULT '0' COMMENT '升级所需积分',
  `discount` int(11) NOT NULL DEFAULT '100' COMMENT '享受折扣',
  `is_default` tinyint(1) NOT NULL DEFAULT '0' COMMENT '是否默认等级',
  `description` text COMMENT '权益描述',
  `icon` varchar(100) DEFAULT NULL COMMENT '等级图标',
  `status` tinyint(1) NOT NULL DEFAULT '1' COMMENT '状态 0:禁用 1:启用',
  `sort` int(11) NOT NULL DEFAULT '0' COMMENT '排序',
  `free_shipping` tinyint(1) NOT NULL DEFAULT '0' COMMENT '是否享受免运费',
  `exclusive_service` tinyint(1) NOT NULL DEFAULT '0' COMMENT '是否享受专属客服',
  `birthday_gift` tinyint(1) NOT NULL DEFAULT '0' COMMENT '是否享受生日礼品',
  `exclusive_activity` tinyint(1) NOT NULL DEFAULT '0' COMMENT '是否享受专属活动',
  `integral_multiple` double(10,2) NOT NULL DEFAULT '1.00' COMMENT '积分倍数',
  `monthly_coupon` double(10,2) NOT NULL DEFAULT '0.00' COMMENT '每月优惠券金额',
  `create_time` int(11) NOT NULL DEFAULT '0' COMMENT '创建时间',
  PRIMARY KEY (`id`),
  KEY `grade` (`grade`),
  KEY `status` (`status`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='会员等级配置表';

-- 插入会员等级配置初始化数据
INSERT INTO `yx_level_config` (`name`, `grade`, `need_integral`, `discount`, `is_default`, `description`, `free_shipping`, `exclusive_service`, `birthday_gift`, `exclusive_activity`, `integral_multiple`, `monthly_coupon`, `create_time`) VALUES
('普通会员', 1, 0, 100, 1, '普通会员权益', 0, 0, 0, 0, 1.00, 0.00, UNIX_TIMESTAMP()),
('白银会员', 2, 1000, 95, 0, '白银会员权益', 1, 0, 0, 0, 1.20, 10.00, UNIX_TIMESTAMP()),
('黄金会员', 3, 5000, 90, 0, '黄金会员权益', 1, 1, 1, 0, 1.50, 30.00, UNIX_TIMESTAMP()),
('钻石会员', 4, 10000, 85, 0, '钻石会员权益', 1, 1, 1, 1, 2.00, 50.00, UNIX_TIMESTAMP());
