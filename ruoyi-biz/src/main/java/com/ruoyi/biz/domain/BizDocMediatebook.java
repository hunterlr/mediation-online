package com.ruoyi.biz.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.core.domain.BaseEntity;
import lombok.Data;

@Data
public class BizDocMediatebook extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private String id;

    /**
     * 案件ID
     */
    private String caseid;

    /**
     * 纠纷简介
     */
    private String introduction;

    /**
     * 申请事项
     */
    private String appitem;

    /**
     * 申请人签名
     */
    private String applicant;

    /**
     * 申请人指纹、手印
     */
    private String applicantfinger;

    /**
     * 申请日期
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private String appdate;

    public String getApplicant() { return this.applicant; }
    public void setApplicant(String applicant) { this.applicant = applicant;}
}
