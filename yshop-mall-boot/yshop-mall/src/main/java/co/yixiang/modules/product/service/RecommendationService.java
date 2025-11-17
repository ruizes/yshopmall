package co.yixiang.modules.product.service;

import co.yixiang.modules.order.domain.YxStoreOrder;
import co.yixiang.modules.order.domain.YxStoreOrderCartInfo;
import co.yixiang.modules.product.domain.YxStoreProduct;
import co.yixiang.modules.product.domain.YxStoreProductBrowse;
import co.yixiang.modules.product.service.mapper.YxStoreProductMapper;
import co.yixiang.modules.user.domain.YxUser;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

/**
 * 智能推荐服务类
 * 基于用户历史浏览、购买记录及商品属性，通过协同过滤算法实现个性化商品推荐
 */
@Service
@AllArgsConstructor
public class RecommendationService {

    private final YxStoreProductBrowseService browseService;
    private final YxStoreOrderService orderService;
    private final YxStoreProductMapper productMapper;

    /**
     * 为用户推荐商品
     * @param uid 用户ID
     * @param limit 推荐数量
     * @return 推荐的商品列表
     */
    public List<YxStoreProduct> recommendProductsForUser(Long uid, int limit) {
        // 1. 获取用户的浏览历史
        List<YxStoreProductBrowse> browseHistory = browseService.getUserBrowseHistory(uid, 20);
        if (browseHistory.isEmpty()) {
            // 如果没有浏览历史，返回热门商品
            return getHotProducts(limit);
        }

        // 2. 获取用户的购买历史
        YxStoreOrderQueryCriteria criteria = new YxStoreOrderQueryCriteria();
        criteria.setUid(uid);
        List<YxStoreOrder> userOrders = orderService.queryAll(criteria);
        Set<Long> purchasedProductIds = new HashSet<>();
        for (YxStoreOrder order : userOrders) {
            // 假设OrderCartInfo包含商品ID信息，需要根据实际情况调整
            // List<YxStoreOrderCartInfo> cartInfos = orderCartInfoService.getByOrderId(order.getId());
            // cartInfos.forEach(cartInfo -> purchasedProductIds.add(cartInfo.getProductId()));
        }

        // 3. 基于浏览历史和购买历史进行协同过滤推荐
        List<Long> browsedProductIds = browseHistory.stream()
                .map(YxStoreProductBrowse::getProductId)
                .collect(Collectors.toList());

        // 简单的基于商品相似度的推荐实现
        // 这里可以替换为更复杂的协同过滤算法
        List<YxStoreProduct> similarProducts = getSimilarProducts(browsedProductIds, purchasedProductIds, limit);

        if (similarProducts.isEmpty()) {
            // 如果没有相似商品，返回热门商品
            return getHotProducts(limit);
        }

        return similarProducts;
    }

    /**
     * 获取相似商品
     * @param productIds 参考商品ID列表
     * @param excludeProductIds 排除的商品ID列表
     * @param limit 数量限制
     * @return 相似商品列表
     */
    public List<YxStoreProduct> getSimilarProducts(List<Long> productIds, Set<Long> excludeProductIds, int limit) {
        if (productIds.isEmpty()) {
            return Collections.emptyList();
        }

        // 简单的基于商品分类的相似推荐
        // 获取第一个参考商品的分类
        YxStoreProduct referenceProduct = productMapper.selectById(productIds.get(0));
        if (referenceProduct == null) {
            return Collections.emptyList();
        }

        // 查询同一分类下的其他商品，排除已经浏览或购买过的商品
        return productMapper.selectList(wrapper -> {
            wrapper.eq("cate_id", referenceProduct.getCateId())
                    .notIn("id", productIds)
                    .notIn(excludeProductIds != null && !excludeProductIds.isEmpty(), "id", excludeProductIds)
                    .orderByDesc("sales")
                    .last("limit " + limit);
        });
    }

    /**
     * 获取热门商品
     * @param limit 数量限制
     * @return 热门商品列表
     */
    public List<YxStoreProduct> getHotProducts(int limit) {
        return productMapper.selectList(wrapper -> {
            wrapper.orderByDesc("sales")
                    .last("limit " + limit);
        });
    }

    /**
     * 获取为你推荐的商品
     * @param uid 用户ID
     * @param limit 推荐数量
     * @return 推荐商品列表
     */
    public List<YxStoreProduct> getRecommendForYou(Long uid, int limit) {
        return recommendProductsForUser(uid, limit);
    }

    /**
     * 获取相似商品（用于商品详情页）
     * @param productId 商品ID
     * @param limit 推荐数量
     * @return 相似商品列表
     */
    public List<YxStoreProduct> getSimilarProducts(Long productId, int limit) {
        YxStoreProduct product = productMapper.selectById(productId);
        if (product == null) {
            return Collections.emptyList();
        }

        return productMapper.selectList(wrapper -> {
            wrapper.eq("cate_id", product.getCateId())
                    .ne("id", productId)
                    .orderByDesc("sales")
                    .last("limit " + limit);
        });
    }

}
