package com.huacai.housekeeping.domain;

import com.huacai.common.annotation.Excel;
import lombok.*;
import com.huacai.common.core.domain.BaseEntity;

/**
 * 评价对象 assess
 *
 * @author wcy
 * @date 2025-09-05
 */
@EqualsAndHashCode(callSuper = true)
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Assess extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 评价ID */
    private String assessId;

    /** 订单编号 */
    @Excel(name = "订单编号")
    private String reservationId;

    /** 服务评分 */
    @Excel(name = "服务评分")
    private Double score;

    /** 评价内容 */
    @Excel(name = "评价内容")
    private String content;

    /** 是否推送到主页 */
    @Excel(name = "是否推送到主页")
    private String goIndex;

    //评价人用户名
    private String userName;

    //评价人头像
    private String avatar;


}
