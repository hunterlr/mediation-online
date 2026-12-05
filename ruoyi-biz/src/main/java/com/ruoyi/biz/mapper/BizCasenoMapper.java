package com.ruoyi.biz.mapper;

import com.ruoyi.biz.domain.BizCaseno;

import java.util.List;

public interface BizCasenoMapper {
    /**
     * 查询案件号记录
     *
     * @param id 案件号记录主键
     * @return 案件号记录
     */
    public BizCaseno selectBizCasenoById(String id);

    /**
     * 查询案件号记录列表
     *
     * @param bizCaseno 案件号记录
     * @return 案件号记录集合
     */
    public List<BizCaseno> selectBizCasenoList(BizCaseno bizCaseno);

    /**
     * 获取最大流水号
     * @param cdate
     * @return
     */
    public Integer selectMaxCsnByCdate(String cdate);

    /**
     * 新增案件号记录
     *
     * @param bizCaseno 案件号记录
     * @return 结果
     */
    public int insertBizCaseno(BizCaseno bizCaseno);

    /**
     * 修改案件号记录
     *
     * @param bizCaseno 案件号记录
     * @return 结果
     */
    public int updateBizCaseno(BizCaseno bizCaseno);

    /**
     * 删除案件号记录
     *
     * @param id 案件号记录主键
     * @return 结果
     */
    public int deleteBizCasenoById(String id);

    /**
     * 批量删除案件号记录
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteBizCasenoByIds(String[] ids);
}
