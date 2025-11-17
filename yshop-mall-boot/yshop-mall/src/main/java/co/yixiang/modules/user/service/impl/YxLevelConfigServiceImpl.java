package co.yixiang.modules.user.service.impl;

import co.yixiang.common.service.impl.BaseServiceImpl;
import co.yixiang.common.utils.QueryHelpPlus;
import co.yixiang.domain.PageResult;
import co.yixiang.dozer.service.IGenerator;
import co.yixiang.modules.user.domain.YxLevelConfig;
import co.yixiang.modules.user.service.YxLevelConfigService;
import co.yixiang.modules.user.service.dto.YxLevelConfigDto;
import co.yixiang.modules.user.service.dto.YxLevelConfigQueryCriteria;
import co.yixiang.modules.user.service.mapper.YxLevelConfigMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.*;
import java.util.stream.Collectors;

/**
 * <p>
 * 会员等级配置表 服务实现类
 * </p>
 *
 * @author hupeng
 * @since 2023-10-01
 */
@Slf4j
@Service
@AllArgsConstructor
@Transactional(rollbackFor = Exception.class)
public class YxLevelConfigServiceImpl extends BaseServiceImpl<YxLevelConfigMapper, YxLevelConfig> implements YxLevelConfigService {

    private final YxLevelConfigMapper yxLevelConfigMapper;
    private final IGenerator generator;

    @Override
    public Map<String, Object> queryAll(YxLevelConfigQueryCriteria criteria, Object pageable) {
        Page<YxLevelConfig> page = PageResult.getPage(pageable);
        IPage<YxLevelConfig> pageList = yxLevelConfigMapper.selectPage(page, QueryHelpPlus.getPredicate(YxLevelConfig.class, criteria));
        Map<String, Object> map = new LinkedHashMap<>(2);
        map.put("content", generator.convert(pageList.getRecords(), YxLevelConfigDto.class));
        map.put("totalElements", pageList.getTotal());
        return map;
    }

    @Override
    public List<YxLevelConfig> queryAll(YxLevelConfigQueryCriteria criteria) {
        return yxLevelConfigMapper.selectList(QueryHelpPlus.getPredicate(YxLevelConfig.class, criteria));
    }

    @Override
    public void download(List<YxLevelConfig> all, HttpServletResponse response) throws IOException {
        // 实现导出逻辑
    }

    @Override
    public YxLevelConfig getByGrade(Integer grade) {
        return this.lambdaQuery()
                .eq(YxLevelConfig::getGrade, grade)
                .eq(YxLevelConfig::getStatus, 1)
                .one();
    }

    @Override
    public YxLevelConfig getDefaultLevel() {
        return this.lambdaQuery()
                .eq(YxLevelConfig::getIsDefault, 1)
                .eq(YxLevelConfig::getStatus, 1)
                .one();
    }

    @Override
    public List<YxLevelConfig> getEnabledLevels() {
        return this.lambdaQuery()
                .eq(YxLevelConfig::getStatus, 1)
                .orderByAsc(YxLevelConfig::getGrade)
                .list();
    }

    @Override
    public YxLevelConfig getLevelByIntegral(Integer integral) {
        // 获取所有启用的等级并按等级降序排序
        List<YxLevelConfig> enabledLevels = this.lambdaQuery()
                .eq(YxLevelConfig::getStatus, 1)
                .orderByDesc(YxLevelConfig::getGrade)
                .list();

        // 找到第一个积分要求小于等于用户积分的等级
        for (YxLevelConfig level : enabledLevels) {
            if (level.getNeedIntegral() <= integral) {
                return level;
            }
        }

        // 如果没有找到，返回默认等级
        return getDefaultLevel();
    }

}
