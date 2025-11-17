package co.yixiang.modules.order.service.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * <p>
 * 订单物流信息表
 * </p>
 *
 * @author hupeng
 * @since 2023-10-01
 */
@Data
@ApiModel(value = "YxOrderLogisticsQueryCriteria对象", description = "订单物流信息表查询条件")
public class YxOrderLogisticsQueryCriteria {

    @ApiModelProperty(value = "订单ID")
    private Long orderId;

    @ApiModelProperty(value = "快递单号")
    private String deliveryId;

    @ApiModelProperty(value = "快递公司代码")
    private String deliveryName;

    @ApiModelProperty(value = "物流状态")
    private String status;

}
