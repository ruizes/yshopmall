package co.yixiang.modules.order.domain;

import co.yixiang.domain.BaseDomain;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 订单物流信息表
 * </p>
 *
 * @author hupeng
 * @since 2023-10-01
 */
@Data
@EqualsAndHashCode(callSuper = true)
@ApiModel(value = "YxOrderLogistics对象", description = "订单物流信息表")
public class YxOrderLogistics extends BaseDomain {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    @ApiModelProperty(value = "订单ID")
    private Long orderId;

    @ApiModelProperty(value = "快递单号")
    private String deliveryId;

    @ApiModelProperty(value = "快递公司代码")
    private String deliveryName;

    @ApiModelProperty(value = "物流状态")
    private String status;

    @ApiModelProperty(value = "物流轨迹信息（JSON格式）")
    private String trajectory;

    @ApiModelProperty(value = "当前物流位置")
    private String currentLocation;

    @ApiModelProperty(value = "最新更新时间")
    private Integer updateTime;

    @ApiModelProperty(value = "是否同步到最新")
    private Integer isLatest;

}
