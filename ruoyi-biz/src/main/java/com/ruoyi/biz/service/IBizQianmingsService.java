package com.ruoyi.biz.service;

import java.util.List;
import com.ruoyi.biz.domain.BizQianmings;

/**
 * 调查笔录Service接口
 *
 * @author ruoyi
 * @date 2023-06-13
 */
public interface IBizQianmingsService
{
    /**
     * 查询调查笔录
     *
     * @param id 调查笔录主键
     * @return 调查笔录
     */
    public BizQianmings selectBizQianmingsById(String id);

    /**
     * 查询调查笔录列表
     *
     * @param bizQianmings 调查笔录
     * @return 调查笔录集合
     */
    public List<BizQianmings> selectBizQianmingsList(BizQianmings bizQianmings);

    /**
     * 新增调查笔录
     *
     * @param bizQianmings 调查笔录
     * @return 结果
     */
    public int insertBizQianmings(BizQianmings bizQianmings);

    /**
     * 修改调查笔录
     *
     * @param bizQianmings 调查笔录
     * @return 结果
     */
    public int updateBizQianmings(BizQianmings bizQianmings);

    /**
     * 批量删除调查笔录
     *
     * @param ids 需要删除的调查笔录主键集合
     * @return 结果
     */
    public int deleteBizQianmingsByIds(String[] ids);

    /**
     * 删除调查笔录信息
     *
     * @param id 调查笔录主键
     * @return 结果
     */
    public int deleteBizQianmingsById(String id);

    public List<BizQianmings> getitem(String caseid,String idcard,String tabletype);

}
