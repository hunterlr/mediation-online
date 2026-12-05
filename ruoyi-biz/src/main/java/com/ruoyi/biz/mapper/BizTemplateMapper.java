package com.ruoyi.biz.mapper;

import java.util.List;
import com.ruoyi.biz.domain.BizTemplate;

/**
 * 模板管理Mapper接口
 * 
 * @author ruoyi
 * @date 2023-06-03
 */
public interface BizTemplateMapper 
{
    /**
     * 查询模板管理
     * 
     * @param templateId 模板管理主键
     * @return 模板管理
     */
    public BizTemplate selectBizTemplateByTemplateId(Long templateId);

    /**
     * 查询模板管理列表
     * 
     * @param bizTemplate 模板管理
     * @return 模板管理集合
     */
    public List<BizTemplate> selectBizTemplateList(BizTemplate bizTemplate);

    /**
     * 新增模板管理
     * 
     * @param bizTemplate 模板管理
     * @return 结果
     */
    public int insertBizTemplate(BizTemplate bizTemplate);

    /**
     * 修改模板管理
     * 
     * @param bizTemplate 模板管理
     * @return 结果
     */
    public int updateBizTemplate(BizTemplate bizTemplate);

    /**
     * 删除模板管理
     * 
     * @param templateId 模板管理主键
     * @return 结果
     */
    public int deleteBizTemplateByTemplateId(Long templateId);

    /**
     * 批量删除模板管理
     * 
     * @param templateIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteBizTemplateByTemplateIds(Long[] templateIds);
}
