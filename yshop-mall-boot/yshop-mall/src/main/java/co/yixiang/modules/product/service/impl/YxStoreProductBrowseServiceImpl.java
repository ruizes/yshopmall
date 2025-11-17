package co.yixiang.modules.product.service.impl;

import cn.hutool.core.collection.ListUtil;
import co.yixiang.common.service.impl.BaseServiceImpl;
import co.yixiang.common.utils.QueryHelpPlus;
import co.yixiang.domain.PageResult;
import co.yixiang.dozer.service.IGenerator;
import co.yixiang.modules.product.domain.YxStoreProductBrowse;
import co.yixiang.modules.product.service.YxStoreProductBrowseService;
import co.yixiang.modules.product.service.dto.YxStoreProductBrowseDto;
import co.yixiang.modules.product.service.dto.YxStoreProductBrowseQueryCriteria;
import co.yixiang.modules.product.service.mapper.YxStoreProductBrowseMapper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * <p>
 * 商品浏览记录表 服务实现类
 * </p>
 *
 * @author hupeng
 * @since 2023-10-01
 */
@Slf4j
@Service
@AllArgsConstructor
@Transactional(rollbackFor = Exception.class)
public class YxStoreProductBrowseServiceImpl extends BaseServiceImpl<YxStoreProductBrowseMapper, YxStoreProductBrowse> implements YxStoreProductBrowseService {

    private final YxStoreProductBrowseMapper yxStoreProductBrowseMapper;
    private final IGenerator generator;

    @Override
    public Map<String, Object> queryAll(YxStoreProductBrowseQueryCriteria criteria, Object pageable) {
        Page<YxStoreProductBrowse> page = PageResult.getPage(pageable);
        IPage<YxStoreProductBrowse> pageList = yxStoreProductBrowseMapper.selectPage(page, QueryHelpPlus.getPredicate(YxStoreProductBrowse.class, criteria));
        Map<String, Object> map = new LinkedHashMap<>(2);
        map.put("content", generator.convert(pageList.getRecords(), YxStoreProductBrowseDto.class));
        map.put("totalElements", pageList.getTotal());
        return map;
    }

    @Override
    public List<YxStoreProductBrowse> queryAll(YxStoreProductBrowseQueryCriteria criteria) {
        return yxStoreProductBrowseMapper.selectList(QueryHelpPlus.getPredicate(YxStoreProductBrowse.class, criteria));
    }

    @Override
    public void download(List<YxStoreProductBrowse> all, HttpServletResponse response) throws IOException {
        // 实现导出逻辑
    }

    @Override
    public void addBrowseRecord(long productId, long uid, String category) {
        // 先检查是否已经存在相同的浏览记录，如果存在则更新浏览时间
        YxStoreProductBrowse browseRecord = this.lambdaQuery()
                .eq(YxStoreProductBrowse::getProductId, productId)
                .eq(YxStoreProductBrowse::getUid, uid)
                .eq(YxStoreProductBrowse::getCategory, category)
                .one();
        
        if (browseRecord != null) {
            // 更新浏览时间为当前时间
            browseRecord.setBrowseTime((int) (System.currentTimeMillis() / 1000));
            this.updateById(browseRecord);
        } else {
            // 创建新的浏览记录
            YxStoreProductBrowse newRecord = YxStoreProductBrowse.builder()
                    .productId(productId)
                    .uid(uid)
                    .category(category)
                    .browseTime((int) (System.currentTimeMillis() / 1000))
                    .build();
            this.save(newRecord);
        }
    }

    @Override
    public List<YxStoreProductBrowse> getUserBrowseHistory(Long uid, int limit) {
        return this.lambdaQuery()
                .eq(YxStoreProductBrowse::getUid, uid)
                .orderByDesc(YxStoreProductBrowse::getBrowseTime)
                .last("limit " + limit)
                .list();
    }

}
