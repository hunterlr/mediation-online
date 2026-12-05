package com.ruoyi.biz.domain;

import com.ruoyi.common.core.domain.BaseEntity;
import lombok.Data;

@Data
public class BizDocVisitrecord extends BaseEntity {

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
     * 编号（示例×人调（2021）01号）
     */
    private String sno;

    /**
     * 当事人基本信息
     */
    private String parter;

    /**
     * 回访事由
     */
    private String reason;

    /**
     * 回访时间
     */
    private String dtime;

    /**
     * 回访情况
     */
    private String contents;

    /**
     * 回访人签名
     */
    private String visitorsign;

    /**
     * 回访人指纹
     */
    private String visitorfinger;

    /**
     * 回访日期
     */
    private String visitdate;

    public String getVisitorsign() {return visitorsign;}
    public void setVisitorsign(String visitorsign) {this.visitorsign = visitorsign;}
}
