package com.ruoyi.biz.service;

import java.util.List;
import com.ruoyi.biz.domain.BizJudicial;

/**
 * 司法调解Service接口
 * 
 * @author ruoyi
 * @date 2023-06-01
 */
public interface IBizJudicialService
{
    /**
     * 查询司法调解
     * 
     * @param judicialId 司法调解主键
     * @return 司法调解
     */
    public BizJudicial selectJudicialByJudicialId(Long judicialId);

    /**
     * 查询司法调解列表
     * 
     * @param judicial 司法调解
     * @return 司法调解集合
     */
    public List<BizJudicial> selectJudicialList(BizJudicial judicial);

    /**
     * 新增司法调解
     * 
     * @param judicial 司法调解
     * @return 结果
     */
    public int insertJudicial(BizJudicial judicial);

    /**
     * 修改司法调解
     * 
     * @param judicial 司法调解
     * @return 结果
     */
    public int updateJudicial(BizJudicial judicial);

    /**
     * 批量删除司法调解
     * 
     * @param judicialIds 需要删除的司法调解主键集合
     * @return 结果
     */
    public int deleteJudicialByJudicialIds(Long[] judicialIds);

    /**
     * 删除司法调解信息
     * 
     * @param judicialId 司法调解主键
     * @return 结果
     */
    public int deleteJudicialByJudicialId(Long judicialId);
}
