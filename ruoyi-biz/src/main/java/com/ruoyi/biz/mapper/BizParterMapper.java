package com.ruoyi.biz.mapper;

import com.ruoyi.biz.domain.BizParter;

import java.util.List;

public interface BizParterMapper
{
    /**
     * 查询当事人信息
     *
     * @param id 当事人信息主键
     * @return 当事人信息
     */
    public BizParter selectBizParterById(String id);

    /**
     * 查询当事人信息列表
     *
     * @param bizParter 当事人信息
     * @return 当事人信息集合
     */
    public List<BizParter> selectBizParterList(BizParter bizParter);

    /**
     * 新增当事人信息
     *
     * @param bizParter 当事人信息
     * @return 结果
     */
    public int insertBizParter(BizParter bizParter);

    /**
     * 修改当事人信息
     *
     * @param bizParter 当事人信息
     * @return 结果
     */
    public int updateBizParter(BizParter bizParter);

    /**
     * 删除当事人信息
     *
     * @param id 当事人信息主键
     * @return 结果
     */
    public int deleteBizParterById(String id);

    /**
     * 批量删除当事人信息
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteBizParterByIds(String[] ids);
}
