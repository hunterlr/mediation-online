package com.ruoyi.biz.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 模板管理对象 biz_template
 * 
 * @author ruoyi
 * @date 2023-06-03
 */
public class BizTemplate extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 编号 */
    private Long templateId;

    /** 模板类型 */
    @Excel(name = "模板类型")
    private String templateType;

    /** 模板状态(0未启用 1启用) */
    @Excel(name = "模板状态(0未启用 1启用)")
    private String status;

    /** 模板文件 */
    @Excel(name = "模板文件")
    private String templateFile;

    /** 模板原始文件 */
    @Excel(name = "原始文件")
    private String originalFilename;

    public void setTemplateId(Long templateId) 
    {
        this.templateId = templateId;
    }

    public Long getTemplateId() 
    {
        return templateId;
    }
    public void setTemplateType(String templateType) 
    {
        this.templateType = templateType;
    }

    public String getTemplateType() 
    {
        return templateType;
    }
    public void setStatus(String status) 
    {
        this.status = status;
    }

    public String getStatus() 
    {
        return status;
    }
    public void setTemplateFile(String templateFile) 
    {
        this.templateFile = templateFile;
    }

    public String getTemplateFile() 
    {
        return templateFile;
    }

    public void setOriginalFilename(String originalFilename)
    {
        this.originalFilename = originalFilename;
    }

    public String getOriginalFilename()
    {
        return originalFilename;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("templateId", getTemplateId())
            .append("templateType", getTemplateType())
            .append("status", getStatus())
            .append("templateFile", getTemplateFile())
            .append("originalFilename", getOriginalFilename())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("remark", getRemark())
            .toString();
    }
}
