package com.ruoyi.biz.service;

import com.ruoyi.biz.domain.BizDocInvestrecord;
import com.ruoyi.biz.domain.BizDocMediaterecord;

import java.util.List;

public interface IBizDocMediaterecordService {
    /**
     * 查询调解笔录
     *
     * @param id 调解笔录主键
     * @return 调解笔录
     */
    public BizDocMediaterecord selectBizDocMediaterecordById(String id);

    /**
     * 查询调解笔录列表
     *
     * @param bizDocMediaterecord 调解笔录
     * @return 调解笔录集合
     */
    public List<BizDocMediaterecord> selectBizDocMediaterecordList(BizDocMediaterecord bizDocMediaterecord);

    /**
     * 新增调解笔录
     *
     * @param bizDocMediaterecord 调解笔录
     * @return 结果
     */
    public int insertBizDocMediaterecord(BizDocMediaterecord bizDocMediaterecord);

    /**
     * 修改调解笔录
     *
     * @param bizDocMediaterecord 调解笔录
     * @return 结果
     */
    public int updateBizDocMediaterecord(BizDocMediaterecord bizDocMediaterecord);

    /**
     * 批量删除调解笔录
     *
     * @param ids 需要删除的调解笔录主键集合
     * @return 结果
     */
    public int deleteBizDocMediaterecordByIds(String[] ids);

    /**
     * 删除调解笔录信息
     *
     * @param id 调解笔录主键
     * @return 结果
     */
    public int deleteBizDocMediaterecordById(String id);

    public BizDocMediaterecord selecttable4CaseId(String caseid);

}
