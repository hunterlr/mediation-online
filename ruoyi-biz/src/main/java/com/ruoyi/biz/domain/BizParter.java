package com.ruoyi.biz.domain;

import com.ruoyi.common.core.domain.BaseEntity;
import lombok.Data;

@Data
public class BizParter extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private String id;

    /**
     * 当事人类型（自然人、法人、非法人组织、其他）
     */
    private String type;

    /**
     * 当事人名称
     */
    private String name;

    /**
     * 当事人社会信用代码
     */
    private String ccode;

    /**
     * 当事人法定代表人
     */
    private String legal;

    /**
     * 当事人证件类型
     */
    private String cttype;

    /**
     * 当事人证件号码
     */
    private String ctno;

    /**
     * 当事人性别
     */
    private String sex;

    /**
     * 当事人民政
     */
    private String nature;

    /**
     * 当事人年龄
     */
    private String age;

    /**
     * 当事人职业
     */
    private String job;

    /**
     * 当事人电话
     */
    private String phone;

    /**
     * 当事人住址
     */
    private String natives;

    /**
     * 当事人地址
     */
    private String address;
}
