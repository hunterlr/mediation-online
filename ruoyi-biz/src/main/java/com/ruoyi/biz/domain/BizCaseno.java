package com.ruoyi.biz.domain;

import com.ruoyi.common.core.domain.BaseEntity;
import lombok.Data;

@Data
public class BizCaseno extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private String id;

    /**
     * 案件号（YYYYMMDD001）
     */
    private String cno;

    /**
     * 日期
     */
    private Integer cdate;

    /**
     * 流水号
     */
    private Integer csn;
}
