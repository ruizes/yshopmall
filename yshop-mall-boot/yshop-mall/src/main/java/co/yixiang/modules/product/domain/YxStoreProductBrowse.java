package co.yixiang.modules.product.domain;

import co.yixiang.domain.BaseDomain;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 商品浏览记录表
 * </p>
 *
 * @author hupeng
 * @since 2023-10-01
 */
@Data
@EqualsAndHashCode(callSuper = true)
@ApiModel(value = "YxStoreProductBrowse对象", description = "商品浏览记录表")
public class YxStoreProductBrowse extends BaseDomain {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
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
