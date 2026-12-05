package com.ruoyi.biz.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.biz.mapper.BizTemplateMapper;
import com.ruoyi.biz.domain.BizTemplate;
import com.ruoyi.biz.service.IBizTemplateService;

/**
 * 模板管理Service业务层处理
 * 
 * @author ruoyi
 * @date 2023-06-03
 */
@Service
public class BizTemplateServiceImpl implements IBizTemplateService 
{
    @Autowired
    private BizTemplateMapper bizTemplateMapper;

    /**
     * 查询模板管理
     * 
     * @param templateId 模板管理主键
     * @return 模板管理
     */
    @Override
    public BizTemplate selectBizTemplateByTemplateId(Long templateId)
    {
        return bizTemplateMapper.selectBizTemplateByTemplateId(templateId);
    }

    /**
     * 查询模板管理列表
     * 
     * @param bizTemplate 模板管理
     * @return 模板管理
     */
    @Override
    public List<BizTemplate> selectBizTemplateList(BizTemplate bizTemplate)
    {
        return bizTemplateMapper.selectBizTemplateList(bizTemplate);
    }

    /**
     * 新增模板管理
     * 
     * @param bizTemplate 模板管理
     * @return 结果
     */
    @Override
    public int insertBizTemplate(BizTemplate bizTemplate)
    {
        bizTemplate.setCreateTime(DateUtils.getNowDate());
        return bizTemplateMapper.insertBizTemplate(bizTemplate);
    }

    /**
     * 修改模板管理
     * 
     * @param bizTemplate 模板管理
     * @return 结果
     */
    @Override
    public int updateBizTemplate(BizTemplate bizTemplate)
    {
        bizTemplate.setUpdateTime(DateUtils.getNowDate());
        return bizTemplateMapper.updateBizTemplate(bizTemplate);
    }

    /**
     * 批量删除模板管理
     * 
     * @param templateIds 需要删除的模板管理主键
     * @return 结果
     */
    @Override
    public int deleteBizTemplateByTemplateIds(Long[] templateIds)
    {
        return bizTemplateMapper.deleteBizTemplateByTemplateIds(templateIds);
    }

    /**
     * 删除模板管理信息
     * 
     * @param templateId 模板管理主键
     * @return 结果
     */
    @Override
    public int deleteBizTemplateByTemplateId(Long templateId)
    {
        return bizTemplateMapper.deleteBizTemplateByTemplateId(templateId);
    }
}
