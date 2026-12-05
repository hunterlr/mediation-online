package com.ruoyi.biz.domain;

import com.ruoyi.common.core.domain.BaseEntity;
import lombok.Data;

@Data
public class BizCase extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private String id;

    /**
     * 案件号（自动生成，支持修改）
     */
    private String cno;

    /**
     * 当事人1类型（自然人、法人、非法人组织、其他）
     */
    private String party1Type;

    /**
     * 当事人1姓名
     */
    private String party1Name;

    /**
     * 当事人1法定代表人
     */
    private String party1Legal;

    /**
     * 当事人1社会信用代码
     */
    private String party1Ccode;

    /**
     * 当事人1证件类型
     */
    private String party1Cttype;

    /**
     * 当事人1证件号码
     */
    private String party1Ctno;

    /**
     * 当事人1委托代理人姓名
     */
    private String party1ProxyName;

    /**
     * 当事人1委托代理人性别
     */
    private String party1ProxySex;

    /**
     * 当事人1委托代理人单位名称
     */
    private String party1ProxyUnit;

    /**
     * 当事人1委托代理人电话
     */
    private String party1ProxyPhone;

    /**
     * 当事人1性别
     */
    private String party1Sex;

    /**
     * 当事人1民族
     */
    private String party1Nature;

    /**
     * 当事人1年龄
     */
    private String party1Age;

    /**
     * 当事人1出生日期
     */
    private String party1Birthday;

    /**
     * 当事人1职业
     */
    private String party1Job;

    /**
     * 当事人1电话
     */
    private String party1Phone;

    /**
     * 当事人1籍贯
     */
    private String party1Native;

    /**
     * 当事人1文化程度
     */
    private String party1Edution;

    /**
     * 当事人1住址
     */
    private String party1Address;

    /**
     * 当事人2类型（自然人、法人、非法人组织、其他）
     */
    private String party2Type;

    /**
     * 当事人2姓名
     */
    private String party2Name;

    /**
     * 当事人2法定代表人
     */
    private String party2Legal;

    /**
     * 当事人2社会信用代码
     */
    private String party2Ccode;

    /**
     * 当事人2证件类型
     */
    private String party2Cttype;

    /**
     * 当事人2证件号码
     */
    private String party2Ctno;

    /**
     * 当事人2委托代理人姓名
     */
    private String party2ProxyName;

    /**
     * 当事人2委托代理人性别
     */
    private String party2ProxySex;

    /**
     * 当事人2委托代理人单位名称
     */
    private String party2ProxyUnit;

    /**
     * 当事人2委托代理人电话
     */
    private String party2ProxyPhone;

    /**
     * 当事人2性别
     */
    private String party2Sex;

    /**
     * 当事人2民族
     */
    private String party2Nature;

    /**
     * 当事人2年龄
     */
    private String party2Age;

    /**
     * 当事人2出生日期
     */
    private String party2Birthday;

    /**
     * 当事人2职业
     */
    private String party2Job;

    /**
     * 当事人2电话
     */
    private String party2Phone;

    /**
     * 当事人2籍贯
     */
    private String party2Native;

    /**
     * 当事人2文化程度
     */
    private String party2Edution;

    /**
     * 当事人2住址
     */
    private String party2Address;

    /**
     * 所属调委会
     */
    private String committee;

    /**
     * 纠纷类别（选择）
     */
    private String disputeType;

    /**
     * 案件来源（选择）
     */
    private String caseSource;

    /**
     * 案件难度级别（选择）
     */
    private String caseLevel;

    /**
     * 记录人
     */
    private String inputor;

    /**
     * 记录人姓名
     */
    private String inputorName;

    /**
     * 调解员
     */
    private String mediator;

    /**
     * 调解员姓名
     */
    private String mediatorName;

    /**
     * 纠纷简介
     */
    private String introduction;

    /**
     * 受理日期
     */
    private String acceptDate;

    /**
     * 是否完成调解（1=待调解，9=调解结束）
     */
    private Integer completed;

    /**
     * 扩展字段1
     */
    private String ext1;
}
