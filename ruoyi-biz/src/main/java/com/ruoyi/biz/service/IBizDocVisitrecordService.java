package com.ruoyi.biz.service;

import com.ruoyi.biz.domain.BizDocAgreement;
import com.ruoyi.biz.domain.BizDocVisitrecord;

import java.util.List;

public interface IBizDocVisitrecordService {
    /**
     * 查询回访记录
     *
     * @param id 回访记录主键
     * @return 回访记录
     */
    public BizDocVisitrecord selectBizDocVisitrecordById(String id);

    /**
     * 查询回访记录列表
     *
     * @param bizDocVisitrecord 回访记录
     * @return 回访记录集合
     */
    public List<BizDocVisitrecord> selectBizDocVisitrecordList(BizDocVisitrecord bizDocVisitrecord);

    /**
     * 新增回访记录
     *
     * @param bizDocVisitrecord 回访记录
     * @return 结果
     */
    public int insertBizDocVisitrecord(BizDocVisitrecord bizDocVisitrecord);

    /**
     * 修改回访记录
     *
     * @param bizDocVisitrecord 回访记录
     * @return 结果
     */
    public int updateBizDocVisitrecord(BizDocVisitrecord bizDocVisitrecord);

    /**
     * 批量删除回访记录
     *
     * @param ids 需要删除的回访记录主键集合
     * @return 结果
     */
    public int deleteBizDocVisitrecordByIds(String[] ids);

    /**
     * 删除回访记录信息
     *
     * @param id 回访记录主键
     * @return 结果
     */
    public int deleteBizDocVisitrecordById(String id);

    public BizDocVisitrecord selecttable6CaseId(String caseid);

}
