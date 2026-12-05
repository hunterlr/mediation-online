package com.ruoyi.biz.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 调查笔录对象 biz_qianmings
 *
 * @author ruoyi
 * @date 2023-06-13
 */
public class BizQianmings extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 主键 */
    private String id;

    /** 案件ID */
    @Excel(name = "案件ID")
    private String caseid;

    /** 唯一身份认证（身份证号、社会信用代码、账号） */
    @Excel(name = "唯一身份认证", readConverterExp = "身=份证号、社会信用代码、账号")
    private String idcard;

    /** 表标记（1调查表，2调解表、3协议书） */
    @Excel(name = "表标记", readConverterExp = "1=调查表，2调解表、3协议书")
    private String tabletype;

    /** 被调查人签名 */
    @Excel(name = "被调查人签名")
    private String responsign;

    /** 被调查人指纹 */
    @Excel(name = "被调查人指纹")
    private String responfinger;

    /** 被调查人签字日期 */
    @Excel(name = "被调查人签字日期")
    private String respondate;

    public void setId(String id)
    {
        this.id = id;
    }

    public String getId()
    {
        return id;
    }
    public void setCaseid(String caseid)
    {
        this.caseid = caseid;
    }

    public String getCaseid()
    {
        return caseid;
    }
    public void setIdcard(String idcard)
    {
        this.idcard = idcard;
    }

    public String getIdcard()
    {
        return idcard;
    }
    public void setTabletype(String tabletype)
    {
        this.tabletype = tabletype;
    }

    public String getTabletype()
    {
        return tabletype;
    }
    public void setResponsign(String responsign)
    {
        this.responsign = responsign;
    }

    public String getResponsign()
    {
        return responsign;
    }
    public void setResponfinger(String responfinger)
    {
        this.responfinger = responfinger;
    }

    public String getResponfinger()
    {
        return responfinger;
    }
    public void setRespondate(String respondate)
    {
        this.respondate = respondate;
    }

    public String getRespondate()
    {
        return respondate;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
                .append("id", getId())
                .append("caseid", getCaseid())
                .append("idcard", getIdcard())
                .append("tabletype", getTabletype())
                .append("responsign", getResponsign())
                .append("responfinger", getResponfinger())
                .append("respondate", getRespondate())
                .append("createBy", getCreateBy())
                .append("createTime", getCreateTime())
                .append("updateBy", getUpdateBy())
                .append("updateTime", getUpdateTime())
                .toString();
    }
}
