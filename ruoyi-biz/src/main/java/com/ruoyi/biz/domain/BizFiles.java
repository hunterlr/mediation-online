package com.ruoyi.biz.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 案件材料对象 biz_files
 *
 * @author ruoyi
 * @date 2023-06-10
 */
public class BizFiles extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 主键 */
    private Long id;

    /** 文件类型 */
    @Excel(name = "文件类型")
    private String type;

    /** 文件名 */
    @Excel(name = "文件名")
    private String name;

    /** 文件地址 */
    @Excel(name = "文件地址")
    private String fileurl;

    /** 案件号 */
    @Excel(name = "案件号")
    private String caseid;

    public void setId(Long id)
    {
        this.id = id;
    }

    public Long getId()
    {
        return id;
    }
    public void setType(String type)
    {
        this.type = type;
    }

    public String getType()
    {
        return type;
    }
    public void setName(String name)
    {
        this.name = name;
    }

    public String getName()
    {
        return name;
    }
    public void setFileurl(String fileurl)
    {
        this.fileurl = fileurl;
    }

    public String getFileurl()
    {
        return fileurl;
    }
    public void setCaseid(String caseid)
    {
        this.caseid = caseid;
    }

    public String getCaseid()
    {
        return caseid;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
                .append("id", getId())
                .append("type", getType())
                .append("name", getName())
                .append("fileurl", getFileurl())
                .append("caseid", getCaseid())
                .append("remark", getRemark())
                .append("createBy", getCreateBy())
                .append("createTime", getCreateTime())
                .append("updateBy", getUpdateBy())
                .append("updateTime", getUpdateTime())
                .toString();
    }
}
