package co.yixiang.modules.user.service.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * <p>
 * 会员等级配置表
 * </p>
 *
 * @author hupeng
 * @since 2023-10-01
 */
@Data
@ApiModel(value = "YxLevelConfigQueryCriteria对象", description = "会员等级配置表查询条件")
public class YxLevelConfigQueryCriteria {

    @ApiModelProperty(value = "等级名称")
    private String name;

    @ApiModelProperty(value = "等级")
    private Integer grade;

    @ApiModelProperty(value = "状态 0:禁用 1:启用")
    private Integer status;

    @ApiModelProperty(value = "是否默认等级")
    private Integer isDefault;

}
