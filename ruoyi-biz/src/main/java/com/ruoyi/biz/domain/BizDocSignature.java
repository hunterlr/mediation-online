package com.ruoyi.biz.domain;

import com.ruoyi.common.core.domain.BaseEntity;
import lombok.Data;

@Data
public class BizDocSignature extends BaseEntity {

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
     * 文档标识
     */
    private String docid;

    /**
     * 用户标识
     */
    private String userid;

    /**
     * 签名
     */
    private String sign;

}
