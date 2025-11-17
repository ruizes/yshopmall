package co.yixiang.modules.order.service;

import co.yixiang.common.service.BaseService;
import co.yixiang.modules.order.domain.YxOrderLogistics;
import co.yixiang.modules.order.service.dto.YxOrderLogisticsDto;
import co.yixiang.modules.order.service.dto.YxOrderLogisticsQueryCriteria;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/**
 * <p>
 * 订单物流信息表 服务类
 * </p>
 *
 * @author hupeng
 * @since 2023-10-01
 */
public interface YxOrderLogisticsService extends BaseService<YxOrderLogistics> {

    /**
     * 查询数据分页
     * @param criteria 条件
     * @param pageable 分页参数
     * @return Map<String,Object>
     */
    Map<String,Object> queryAll(YxOrderLogisticsQueryCriteria criteria, Object pageable);

    /**
     * 查询所有数据不分页
     * @param criteria 条件参数
     * @return List<YxOrderLogistics>
     */
    List<YxOrderLogistics> queryAll(YxOrderLogisticsQueryCriteria criteria);

    /**
     * 导出数据
     * @param all 待导出的数据
     * @param response /
     * @throws IOException /
     */
    void download(List<YxOrderLogistics> all, HttpServletResponse response) throws IOException;

    /**
     * 获取订单物流信息
     * @param orderId 订单ID
     * @return YxOrderLogistics
     */
    YxOrderLogistics getLogisticsByOrderId(Long orderId);

    /**
     * 同步订单物流信息
     * @param orderId 订单ID
     * @return YxOrderLogistics
     */
    YxOrderLogistics syncLogisticsInfo(Long orderId);

    /**
     * 解析物流轨迹信息
     * @param logisticsData 物流数据（JSON格式）
     * @return 解析后的物流轨迹列表
     */
    List<Map<String, Object>> parseLogisticsTrajectory(String logisticsData);

}
