# YShop商城系统新功能说明

## 1. 智能推荐系统

### 功能介绍
基于用户历史浏览、购买记录及商品属性，通过协同过滤算法实现个性化商品推荐。在首页、商品详情页、购物车页面展示 "为你推荐""相似商品" 等模块。

### 实现原理
- **用户行为收集**：通过商品浏览记录表(`yx_store_product_browse`)收集用户的浏览行为
- **推荐算法**：实现了基于商品相似度的协同过滤推荐
- **热门商品 fallback**：当没有足够的用户行为数据时，推荐热门商品

### 主要接口
```java
// RecommendationService.java

// 为用户推荐商品
List<YxStoreProduct> recommendProductsForUser(Long uid, int limit);

// 获取相似商品
List<YxStoreProduct> getSimilarProducts(Long productId, int limit);

// 获取热门商品
List<YxStoreProduct> getHotProducts(int limit);
```

### 使用示例
```java
// 在Controller中使用
@Autowired
private RecommendationService recommendationService;

// 为登录用户推荐商品
List<YxStoreProduct> recommendProducts = recommendationService.recommendProductsForUser(uid, 10);

// 获取相似商品（商品详情页）
List<YxStoreProduct> similarProducts = recommendationService.getSimilarProducts(productId, 8);
```

## 2. 订单进度可视化追踪

### 功能介绍
整合物流 API（如菜鸟、顺丰），在订单详情页以时间轴 + 地图结合的方式，实时展示订单从支付到签收的全流程节点及当前物流位置。

### 实现原理
- **物流信息存储**：通过订单物流信息表(`yx_order_logistics`)存储物流信息和轨迹
- **物流API集成**：预留了物流API调用接口（当前使用模拟数据）
- **轨迹解析**：将JSON格式的物流轨迹解析为可视化数据

### 主要接口
```java
// YxOrderLogisticsService.java

// 获取订单物流信息
YxOrderLogistics getLogisticsByOrderId(Long orderId);

// 同步订单物流信息
YxOrderLogistics syncLogisticsInfo(Long orderId);

// 解析物流轨迹信息
List<Map<String, Object>> parseLogisticsTrajectory(String logisticsData);
```

### 使用示例
```java
// 在Controller中使用
@Autowired
private YxOrderLogisticsService logisticsService;

// 获取订单物流信息
YxOrderLogistics logistics = logisticsService.getLogisticsByOrderId(orderId);

// 同步最新物流信息
YxOrderLogistics latestLogistics = logisticsService.syncLogisticsInfo(orderId);

// 解析物流轨迹
List<Map<String, Object>> trajectory = logisticsService.parseLogisticsTrajectory(logistics.getTrajectory());
```

## 3. 会员等级权益体系优化

### 功能介绍
细化会员等级（如普通、白银、黄金、钻石），为不同等级用户提供专属权益。

### 实现原理
- **等级配置表**：通过会员等级配置表(`yx_level_config`)存储不同等级的权益
- **等级自动升级**：根据用户积分自动计算会员等级
- **权益多样化**：支持折扣、免运费、专属客服、生日礼品等多种权益

### 会员等级
| 等级 | 名称   | 所需积分 | 折扣 | 权益说明                     |
|------|--------|----------|------|------------------------------|
| 1    | 普通会员 | 0        | 100% | 基础权益                     |
| 2    | 白银会员 | 1000     | 95%  | 免运费                       |
| 3    | 黄金会员 | 5000     | 90%  | 免运费 + 专属客服 + 生日礼品 |
| 4    | 钻石会员 | 10000    | 85%  | 所有权益 + 专属活动         |

### 主要接口
```java
// YxLevelConfigService.java

// 根据等级获取配置
YxLevelConfig getByGrade(Integer grade);

// 获取默认等级配置
YxLevelConfig getDefaultLevel();

// 根据积分获取用户等级
YxLevelConfig getLevelByIntegral(Integer integral);
```

### 使用示例
```java
// 在Controller中使用
@Autowired
private YxLevelConfigService levelConfigService;

// 根据用户积分获取等级
YxLevelConfig userLevel = levelConfigService.getLevelByIntegral(user.getIntegral());

// 获取用户享受的折扣
int discount = userLevel.getDiscount();

// 检查是否享受免运费
boolean freeShipping = userLevel.getFreeShipping() == 1;
```

## 数据库初始化

执行SQL文件 `yshop-mall-boot/sql/init_new_features.sql` 来创建新表和初始化数据。

## 注意事项

1. **智能推荐系统**：
   - 需要收集一定的用户行为数据才能产生准确的推荐
   - 可以根据实际业务需求调整推荐算法

2. **订单进度可视化追踪**：
   - 当前使用模拟物流数据，需要替换为实际的物流API调用
   - 支持的物流公司代码需要根据实际情况配置

3. **会员等级权益体系**：
   - 可以在后台管理系统中修改会员等级配置
   - 权益字段可以根据实际业务需求扩展

## 技术支持

如有任何问题或建议，请联系技术支持团队。
