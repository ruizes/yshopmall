package co.yixiang.modules.product.service.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;

/**
 * <p>
 * 商品浏览记录表
 * </p>
 *
 * @author hupeng
 * @since 2023-10-01
 */
@Data
@ApiModel(value = "YxStoreProductBrowseDto对象", description = "商品浏览记录表")
public class YxStoreProductBrowseDto implements Serializable {

    private Long id;

    @ApiModelProperty(value = "用户uid")
    private Long uid;

    @ApiModelProperty(value = "商品id")
    private Long productId;

    @ApiModelProperty(value = "商品类型")
    private String category;

    @ApiModelProperty(value = "浏览时间")
    private Integer browseTime;

    @ApiModelProperty(value = "商户id")
    private Integer merId;

}
