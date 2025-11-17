package co.yixiang.modules.order.service.impl;

import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import co.yixiang.common.service.impl.BaseServiceImpl;
import co.yixiang.common.utils.QueryHelpPlus;
import co.yixiang.domain.PageResult;
import co.yixiang.dozer.service.IGenerator;
import co.yixiang.modules.order.domain.YxOrderLogistics;
import co.yixiang.modules.order.service.YxOrderLogisticsService;
import co.yixiang.modules.order.service.dto.YxOrderLogisticsDto;
import co.yixiang.modules.order.service.dto.YxOrderLogisticsQueryCriteria;
import co.yixiang.modules.order.service.mapper.YxOrderLogisticsMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.*;

/**
 * <p>
 * 订单物流信息表 服务实现类
 * </p>
 *
 * @author hupeng
 * @since 2023-10-01
 */
@Slf4j
@Service
@AllArgsConstructor
@Transactional(rollbackFor = Exception.class)
public class YxOrderLogisticsServiceImpl extends BaseServiceImpl<YxOrderLogisticsMapper, YxOrderLogistics> implements YxOrderLogisticsService {

    private final YxOrderLogisticsMapper yxOrderLogisticsMapper;
    private final IGenerator generator;

    @Override
    public Map<String, Object> queryAll(YxOrderLogisticsQueryCriteria criteria, Object pageable) {
        Page<YxOrderLogistics> page = PageResult.getPage(pageable);
        IPage<YxOrderLogistics> pageList = yxOrderLogisticsMapper.selectPage(page, QueryHelpPlus.getPredicate(YxOrderLogistics.class, criteria));
        Map<String, Object> map = new LinkedHashMap<>(2);
        map.put("content", generator.convert(pageList.getRecords(), YxOrderLogisticsDto.class));
        map.put("totalElements", pageList.getTotal());
        return map;
    }

    @Override
    public List<YxOrderLogistics> queryAll(YxOrderLogisticsQueryCriteria criteria) {
        return yxOrderLogisticsMapper.selectList(QueryHelpPlus.getPredicate(YxOrderLogistics.class, criteria));
    }

    @Override
    public void download(List<YxOrderLogistics> all, HttpServletResponse response) throws IOException {
        // 实现导出逻辑
    }

    @Override
    public YxOrderLogistics getLogisticsByOrderId(Long orderId) {
        return this.lambdaQuery()
                .eq(YxOrderLogistics::getOrderId, orderId)
                .orderByDesc(YxOrderLogistics::getUpdateTime)
                .last("limit 1")
                .one();
    }

    @Override
    public YxOrderLogistics syncLogisticsInfo(Long orderId) {
        // 这里需要调用实际的物流API（如菜鸟、顺丰）来获取最新的物流信息
        // 以下是模拟数据
        YxOrderLogistics logistics = new YxOrderLogistics();
        logistics.setOrderId(orderId);
        logistics.setDeliveryId("SF123456789");
        logistics.setDeliveryName("sf");
        logistics.setStatus("运输中");
        logistics.setUpdateTime((int) (System.currentTimeMillis() / 1000));
        logistics.setIsLatest(1);

        // 模拟物流轨迹
        JSONArray trajectory = new JSONArray();
        JSONObject node1 = new JSONObject();
        node1.put("time", "2023-10-01 10:00:00");
        node1.put("location", "北京仓库");
        node1.put("desc", "商家已接单");
        trajectory.add(node1);

        JSONObject node2 = new JSONObject();
        node2.put("time", "2023-10-01 12:00:00");
        node2.put("location", "北京转运中心");
        node2.put("desc", "商品已发出");
        trajectory.add(node2);

        JSONObject node3 = new JSONObject();
        node3.put("time", "2023-10-02 08:00:00");
        node3.put("location", "上海转运中心");
        node3.put("desc", "快递正在运输中");
        trajectory.add(node3);

        JSONObject node4 = new JSONObject();
        node4.put("time", "2023-10-02 14:00:00");
        node4.put("location", "上海派送点");
        node4.put("desc", "快递员正在派送");
        trajectory.add(node4);

        logistics.setTrajectory(trajectory.toString());
        logistics.setCurrentLocation("上海派送点");

        // 保存物流信息
        this.save(logistics);
        return logistics;
    }

    @Override
    public List<Map<String, Object>> parseLogisticsTrajectory(String logisticsData) {
        List<Map<String, Object>> trajectoryList = new ArrayList<>();
        try {
            JSONArray jsonArray = new JSONArray(logisticsData);
            for (Object obj : jsonArray) {
                JSONObject jsonObject = (JSONObject) obj;
                Map<String, Object> node = new HashMap<>();
                node.put("time", jsonObject.getStr("time"));
                node.put("location", jsonObject.getStr("location"));
                node.put("desc", jsonObject.getStr("desc"));
                trajectoryList.add(node);
            }
        } catch (Exception e) {
            log.error("解析物流轨迹失败: {}", e.getMessage());
        }
        return trajectoryList;
    }

}
