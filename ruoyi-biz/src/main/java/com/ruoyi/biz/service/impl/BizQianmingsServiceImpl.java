package com.ruoyi.biz.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.biz.mapper.BizQianmingsMapper;
import com.ruoyi.biz.domain.BizQianmings;
import com.ruoyi.biz.service.IBizQianmingsService;

/**
 * 调查笔录Service业务层处理
 *
 * @author ruoyi
 * @date 2023-06-13
 */
@Service
public class BizQianmingsServiceImpl implements IBizQianmingsService
{
    @Autowired
    private BizQianmingsMapper bizQianmingsMapper;

    /**
     * 查询调查笔录
     *
     * @param id 调查笔录主键
     * @return 调查笔录
     */
    @Override
    public BizQianmings selectBizQianmingsById(String id)
    {
        return bizQianmingsMapper.selectBizQianmingsById(id);
    }

    /**
     * 查询调查笔录列表
     *
     * @param bizQianmings 调查笔录
     * @return 调查笔录
     */
    @Override
    public List<BizQianmings> selectBizQianmingsList(BizQianmings bizQianmings)
    {
        return bizQianmingsMapper.selectBizQianmingsList(bizQianmings);
    }

    /**
     * 新增调查笔录
     *
     * @param bizQianmings 调查笔录
     * @return 结果
     */
    @Override
    public int insertBizQianmings(BizQianmings bizQianmings)
    {
        bizQianmings.setCreateTime(DateUtils.getNowDate());
        return bizQianmingsMapper.insertBizQianmings(bizQianmings);
    }

    /**
     * 修改调查笔录
     *
     * @param bizQianmings 调查笔录
     * @return 结果
     */
    @Override
    public int updateBizQianmings(BizQianmings bizQianmings)
    {
        bizQianmings.setUpdateTime(DateUtils.getNowDate());
        return bizQianmingsMapper.updateBizQianmings(bizQianmings);
    }

    /**
     * 批量删除调查笔录
     *
     * @param ids 需要删除的调查笔录主键
     * @return 结果
     */
    @Override
    public int deleteBizQianmingsByIds(String[] ids)
    {
        return bizQianmingsMapper.deleteBizQianmingsByIds(ids);
    }

    /**
     * 删除调查笔录信息
     *
     * @param id 调查笔录主键
     * @return 结果
     */
    @Override
    public int deleteBizQianmingsById(String id)
    {
        return bizQianmingsMapper.deleteBizQianmingsById(id);
    }

    @Override
    public List<BizQianmings> getitem(String caseid,String idcard,String tabletype){
        return bizQianmingsMapper.getitem(caseid,idcard,tabletype);
    }
}
