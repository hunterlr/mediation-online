package com.ruoyi.biz.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.biz.mapper.BizJudicialMapper;
import com.ruoyi.biz.domain.BizJudicial;
import com.ruoyi.biz.service.IBizJudicialService;

/**
 * 司法调解Service业务层处理
 * 
 * @author ruoyi
 * @date 2023-06-01
 */
@Service
public class BizJudicialServiceImpl implements IBizJudicialService
{
    @Autowired
    private BizJudicialMapper judicialMapper;

    /**
     * 查询司法调解
     * 
     * @param judicialId 司法调解主键
     * @return 司法调解
     */
    @Override
    public BizJudicial selectJudicialByJudicialId(Long judicialId)
    {
        return judicialMapper.selectJudicialByJudicialId(judicialId);
    }

    /**
     * 查询司法调解列表
     * 
     * @param judicial 司法调解
     * @return 司法调解
     */
    @Override
    public List<BizJudicial> selectJudicialList(BizJudicial judicial)
    {
        return judicialMapper.selectJudicialList(judicial);
    }

    /**
     * 新增司法调解
     * 
     * @param judicial 司法调解
     * @return 结果
     */
    @Override
    public int insertJudicial(BizJudicial judicial)
    {
        judicial.setCreateTime(DateUtils.getNowDate());
        return judicialMapper.insertJudicial(judicial);
    }

    /**
     * 修改司法调解
     * 
     * @param judicial 司法调解
     * @return 结果
     */
    @Override
    public int updateJudicial(BizJudicial judicial)
    {
        judicial.setUpdateTime(DateUtils.getNowDate());
        return judicialMapper.updateJudicial(judicial);
    }

    /**
     * 批量删除司法调解
     * 
     * @param judicialIds 需要删除的司法调解主键
     * @return 结果
     */
    @Override
    public int deleteJudicialByJudicialIds(Long[] judicialIds)
    {
        return judicialMapper.deleteJudicialByJudicialIds(judicialIds);
    }

    /**
     * 删除司法调解信息
     * 
     * @param judicialId 司法调解主键
     * @return 结果
     */
    @Override
    public int deleteJudicialByJudicialId(Long judicialId)
    {
        return judicialMapper.deleteJudicialByJudicialId(judicialId);
    }
}
