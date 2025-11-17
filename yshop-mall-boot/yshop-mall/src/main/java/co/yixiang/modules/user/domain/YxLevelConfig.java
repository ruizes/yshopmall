package co.yixiang.modules.user.domain;

import co.yixiang.domain.BaseDomain;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 会员等级配置表
 * </p>
 *
 * @author hupeng
 * @since 2023-10-01
 */
@Data
@EqualsAndHashCode(callSuper = true)
@ApiModel(value = "YxLevelConfig对象", description = "会员等级配置表")
public class YxLevelConfig extends BaseDomain {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    @ApiModelProperty(value = "等级名称")
    private String name;

    @ApiModelProperty(value = "等级")
    private Integer grade;

    @ApiModelProperty(value = "升级所需积分")
    private Integer needIntegral;

    @ApiModelProperty(value = "享受折扣")
    private Integer discount;

    @ApiModelProperty(value = "是否默认等级")
    private Integer isDefault;

    @ApiModelProperty(value = "权益描述")
    private String description;

    @ApiModelProperty(value = "等级图标")
    private String icon;

    @ApiModelProperty(value = "状态 0:禁用 1:启用")
    private Integer status;

    @ApiModelProperty(value = "排序")
    private Integer sort;

    // 以下是新增的权益字段
    @ApiModelProperty(value = "是否享受免运费")
    private Integer freeShipping;

    @ApiModelProperty(value = "是否享受专属客服")
    private Integer exclusiveService;

    @ApiModelProperty(value = "是否享受生日礼品")
    private Integer birthdayGift;

    @ApiModelProperty(value = "是否享受专属活动")
    private Integer exclusiveActivity;

    @ApiModelProperty(value = "积分倍数")
    private Double integralMultiple;

    @ApiModelProperty(value = "每月优惠券金额")
    private Double monthlyCoupon;

}
