package co.yixiang.modules.product.service;

import co.yixiang.common.service.BaseService;
import co.yixiang.modules.product.domain.YxStoreProductBrowse;
import co.yixiang.modules.product.service.dto.YxStoreProductBrowseDto;
import co.yixiang.modules.product.service.dto.YxStoreProductBrowseQueryCriteria;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/**
 * <p>
 * 商品浏览记录表 服务类
 * </p>
 *
 * @author hupeng
 * @since 2023-10-01
 */
public interface YxStoreProductBrowseService extends BaseService<YxStoreProductBrowse> {

    /**
     * 查询数据分页
     * @param criteria 条件
     * @param pageable 分页参数
     * @return Map<String,Object>
     */
    Map<String,Object> queryAll(YxStoreProductBrowseQueryCriteria criteria, Object pageable);

    /**
     * 查询所有数据不分页
     * @param criteria 条件参数
     * @return List<YxStoreProductBrowse>
     */
    List<YxStoreProductBrowse> queryAll(YxStoreProductBrowseQueryCriteria criteria);

    /**
     * 导出数据
     * @param all 待导出的数据
     * @param response /
     * @throws IOException /
     */
    void download(List<YxStoreProductBrowse> all, HttpServletResponse response) throws IOException;

    /**
     * 用户添加浏览记录
     * @param productId 商品id
     * @param uid 用户id
     * @param category 商品类型
     */
    void addBrowseRecord(long productId, long uid, String category);

    /**
     * 获取用户浏览记录
     * @param uid 用户id
     * @param limit 数量限制
     * @return List<YxStoreProductBrowse>
     */
    List<YxStoreProductBrowse> getUserBrowseHistory(Long uid, int limit);

}
