package com.ruoyi.biz.service;

import com.ruoyi.biz.domain.BizDocInvestrecord;
import com.ruoyi.biz.domain.BizDocRegistform;

import java.util.List;

public interface IBizDocInvestrecordService {
    /**
     * 查询调查笔录
     *
     * @param id 调查笔录主键
     * @return 调查笔录
     */
    public BizDocInvestrecord selectBizDocInvestrecordById(String id);

    /**
     * 查询调查笔录列表
     *
     * @param bizDocInvestrecord 调查笔录
     * @return 调查笔录集合
     */
    public List<BizDocInvestrecord> selectBizDocInvestrecordList(BizDocInvestrecord bizDocInvestrecord);

    /**
     * 新增调查笔录
     *
     * @param bizDocInvestrecord 调查笔录
     * @return 结果
     */
    public int insertBizDocInvestrecord(BizDocInvestrecord bizDocInvestrecord);

    /**
     * 修改调查笔录
     *
     * @param bizDocInvestrecord 调查笔录
     * @return 结果
     */
    public int updateBizDocInvestrecord(BizDocInvestrecord bizDocInvestrecord);

    /**
     * 批量删除调查笔录
     *
     * @param ids 需要删除的调查笔录主键集合
     * @return 结果
     */
    public int deleteBizDocInvestrecordByIds(String[] ids);

    /**
     * 删除调查笔录信息
     *
     * @param id 调查笔录主键
     * @return 结果
     */
    public int deleteBizDocInvestrecordById(String id);

    public BizDocInvestrecord selecttable3CaseId(String caseid);
}
