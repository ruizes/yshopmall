package co.yixiang.modules.product.service.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * <p>
 * 商品浏览记录表
 * </p>
 *
 * @author hupeng
 * @since 2023-10-01
 */
@Data
@ApiModel(value = "YxStoreProductBrowseQueryCriteria对象", description = "商品浏览记录表查询条件")
public class YxStoreProductBrowseQueryCriteria {

    @ApiModelProperty(value = "用户uid")
    private Long uid;

    @ApiModelProperty(value = "商品id")
    private Long productId;

    @ApiModelProperty(value = "商品类型")
    private String category;

    @ApiModelProperty(value = "商户id")
    private Integer merId;

}
