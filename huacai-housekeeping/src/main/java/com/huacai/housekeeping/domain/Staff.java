package com.huacai.housekeeping.domain;

import com.huacai.common.annotation.Excel;
import lombok.*;
import com.huacai.common.core.domain.BaseEntity;

/**
 * 服务人员对象 staff
 *
 * @author wcy
 * @date 2025-07-17
 */
@EqualsAndHashCode(callSuper = true)
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Staff extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 服务人员ID */
    private String staffId;

    /** 姓名 */
    @Excel(name = "姓名")
    private String name;

    /** 性别 */
    @Excel(name = "性别")
    private String gender;

    /** 联系电话 */
    @Excel(name = "联系电话")
    private String phone;

    /** 照片 */
    @Excel(name = "照片")
    private String photo;

    /** 人员类型 */
    @Excel(name = "人员类型")
    private String staffType;

    /** 状态 */
    @Excel(name = "状态")
    private String status;


}
