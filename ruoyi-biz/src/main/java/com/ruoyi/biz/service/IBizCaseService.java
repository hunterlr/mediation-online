package com.ruoyi.biz.service;

import com.ruoyi.biz.domain.BizCase;

import java.util.List;

public interface IBizCaseService {
    /**
     * 查询案件信息
     *
     * @param id 案件信息主键
     * @return 案件信息
     */
    public BizCase selectBizCaseById(String id);

    /**
     * 查询案件信息列表
     *
     * @param bizCase 案件信息
     * @return 案件信息集合
     */
    public List<BizCase> selectBizCaseList(BizCase bizCase);

    public List<BizCase> queryuserByParty1CcodeAndParty2Ccode(String password);

    public List<BizCase> queryuserByParty1CtnoAndParty2Ctno(String password);

    /**
     * 新增案件信息
     *
     * @param bizCase 案件信息
     * @return 结果
     */
    public int insertBizCase(BizCase bizCase);

    /**
     * 修改案件信息
     *
     * @param bizCase 案件信息
     * @return 结果
     */
    public int updateBizCase(BizCase bizCase);

    /**
     * 批量删除案件信息
     *
     * @param ids 需要删除的案件信息主键集合
     * @return 结果
     */
    public int deleteBizCaseByIds(String[] ids);

    /**
     * 删除案件信息信息
     *
     * @param id 案件信息主键
     * @return 结果
     */
    public int deleteBizCaseById(String id);

    /**
     * 计算案件号
     * @return
     */
    public String generateCno();

}
