package com.ruoyi.biz.service.impl;

import com.ruoyi.biz.domain.BizDocInvestrecord;
import com.ruoyi.biz.domain.BizDocRegistform;
import com.ruoyi.biz.mapper.BizDocInvestrecordMapper;
import com.ruoyi.biz.service.IBizDocInvestrecordService;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BizDocInvestrecordServiceImpl implements IBizDocInvestrecordService {

    @Autowired
    private BizDocInvestrecordMapper bizDocInvestrecordMapper;

    /**
     * 查询调查笔录
     *
     * @param id 调查笔录主键
     * @return 调查笔录
     */
    @Override
    public BizDocInvestrecord selectBizDocInvestrecordById(String id) {
        return bizDocInvestrecordMapper.selectBizDocInvestrecordById(id);
    }

    /**
     * 查询调查笔录列表
     *
     * @param bizDocInvestrecord 调查笔录
     * @return 调查笔录
     */
    @Override
    public List<BizDocInvestrecord> selectBizDocInvestrecordList(BizDocInvestrecord bizDocInvestrecord) {
        return bizDocInvestrecordMapper.selectBizDocInvestrecordList(bizDocInvestrecord);
    }

    /**
     * 新增调查笔录
     *
     * @param bizDocInvestrecord 调查笔录
     * @return 结果
     */
    @Override
    public int insertBizDocInvestrecord(BizDocInvestrecord bizDocInvestrecord) {
        bizDocInvestrecord.setCreateTime(DateUtils.getNowDate());
        return bizDocInvestrecordMapper.insertBizDocInvestrecord(bizDocInvestrecord);
    }

    /**
     * 修改调查笔录
     *
     * @param bizDocInvestrecord 调查笔录
     * @return 结果
     */
    @Override
    public int updateBizDocInvestrecord(BizDocInvestrecord bizDocInvestrecord) {
        bizDocInvestrecord.setUpdateTime(DateUtils.getNowDate());
        return bizDocInvestrecordMapper.updateBizDocInvestrecord(bizDocInvestrecord);
    }

    /**
     * 批量删除调查笔录
     *
     * @param ids 需要删除的调查笔录主键
     * @return 结果
     */
    @Override
    public int deleteBizDocInvestrecordByIds(String[] ids) {
        return bizDocInvestrecordMapper.deleteBizDocInvestrecordByIds(ids);
    }

    /**
     * 删除调查笔录信息
     *
     * @param id 调查笔录主键
     * @return 结果
     */
    @Override
    public int deleteBizDocInvestrecordById(String id) {
        return bizDocInvestrecordMapper.deleteBizDocInvestrecordById(id);
    }

    @Override
    public BizDocInvestrecord selecttable3CaseId(String caseid) {
        return bizDocInvestrecordMapper.selecttable3CaseId(caseid);
    }
}
