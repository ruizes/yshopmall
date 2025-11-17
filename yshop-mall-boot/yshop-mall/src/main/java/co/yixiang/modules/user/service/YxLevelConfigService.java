package co.yixiang.modules.user.service;

import co.yixiang.common.service.BaseService;
import co.yixiang.modules.user.domain.YxLevelConfig;
import co.yixiang.modules.user.service.dto.YxLevelConfigDto;
import co.yixiang.modules.user.service.dto.YxLevelConfigQueryCriteria;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/**
 * <p>
 * 会员等级配置表 服务类
 * </p>
 *
 * @author hupeng
 * @since 2023-10-01
 */
public interface YxLevelConfigService extends BaseService<YxLevelConfig> {

    /**
     * 查询数据分页
     * @param criteria 条件
     * @param pageable 分页参数
     * @return Map<String,Object>
     */
    Map<String,Object> queryAll(YxLevelConfigQueryCriteria criteria, Object pageable);

    /**
     * 查询所有数据不分页
     * @param criteria 条件参数
     * @return List<YxLevelConfig>
     */
    List<YxLevelConfig> queryAll(YxLevelConfigQueryCriteria criteria);

    /**
     * 导出数据
     * @param all 待导出的数据
     * @param response /
     * @throws IOException /
     */
    void download(List<YxLevelConfig> all, HttpServletResponse response) throws IOException;

    /**
     * 根据等级获取配置
     * @param grade 等级
     * @return YxLevelConfig
     */
    YxLevelConfig getByGrade(Integer grade);

    /**
     * 获取默认等级配置
     * @return YxLevelConfig
     */
    YxLevelConfig getDefaultLevel();

    /**
     * 获取所有启用的等级配置
     * @return List<YxLevelConfig>
     */
    List<YxLevelConfig> getEnabledLevels();

    /**
     * 根据积分获取用户等级
     * @param integral 用户积分
     * @return YxLevelConfig
     */
    YxLevelConfig getLevelByIntegral(Integer integral);

}
