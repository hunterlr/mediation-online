package com.ruoyi.biz.domain;

import com.ruoyi.common.core.domain.BaseEntity;
import lombok.Data;

@Data
public class BizDocRegistform extends BaseEntity {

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
     * 调解日期
     */
    private String agreedate;

    /**
     * 调解协议
     */
    private String agreement;

    /**
     * 告知日期
     */
    private String infordate;

    /**
     * 告知说明
     */
    private String informed;

    /**
     * 登记人签名
     */
    private String inputor;

    /**
     * 登记人指纹
     */
    private String inputorfinger;

    /**
     * 登记日期
     */
    private String inputdate;

    public String getInputor(){return inputor;}
    public void setInputor(String inputor){this.inputor = inputor;}
}
