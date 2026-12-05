package com.ruoyi.biz.service.impl;

import com.ruoyi.biz.domain.BizDocInvestrecord;
import com.ruoyi.biz.domain.BizDocMediaterecord;
import com.ruoyi.biz.mapper.BizDocMediaterecordMapper;
import com.ruoyi.biz.service.IBizDocMediaterecordService;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BizDocMediaterecordServiceImpl implements IBizDocMediaterecordService {

    @Autowired
    private BizDocMediaterecordMapper bizDocMediaterecordMapper;

    /**
     * 查询调解笔录
     *
     * @param id 调解笔录主键
     * @return 调解笔录
     */
    @Override
    public BizDocMediaterecord selectBizDocMediaterecordById(String id) {
        return bizDocMediaterecordMapper.selectBizDocMediaterecordById(id);
    }

    /**
     * 查询调解笔录列表
     *
     * @param bizDocMediaterecord 调解笔录
     * @return 调解笔录
     */
    @Override
    public List<BizDocMediaterecord> selectBizDocMediaterecordList(BizDocMediaterecord bizDocMediaterecord) {
        return bizDocMediaterecordMapper.selectBizDocMediaterecordList(bizDocMediaterecord);
    }

    /**
     * 新增调解笔录
     *
     * @param bizDocMediaterecord 调解笔录
     * @return 结果
     */
    @Override
    public int insertBizDocMediaterecord(BizDocMediaterecord bizDocMediaterecord) {
        bizDocMediaterecord.setCreateTime(DateUtils.getNowDate());
        return bizDocMediaterecordMapper.insertBizDocMediaterecord(bizDocMediaterecord);
    }

    /**
     * 修改调解笔录
     *
     * @param bizDocMediaterecord 调解笔录
     * @return 结果
     */
    @Override
    public int updateBizDocMediaterecord(BizDocMediaterecord bizDocMediaterecord) {
        bizDocMediaterecord.setUpdateTime(DateUtils.getNowDate());
        return bizDocMediaterecordMapper.updateBizDocMediaterecord(bizDocMediaterecord);
    }

    /**
     * 批量删除调解笔录
     *
     * @param ids 需要删除的调解笔录主键
     * @return 结果
     */
    @Override
    public int deleteBizDocMediaterecordByIds(String[] ids) {
        return bizDocMediaterecordMapper.deleteBizDocMediaterecordByIds(ids);
    }

    /**
     * 删除调解笔录信息
     *
     * @param id 调解笔录主键
     * @return 结果
     */
    @Override
    public int deleteBizDocMediaterecordById(String id) {
        return bizDocMediaterecordMapper.deleteBizDocMediaterecordById(id);
    }

    @Override
    public BizDocMediaterecord selecttable4CaseId(String caseid) {
        return bizDocMediaterecordMapper.selecttable4CaseId(caseid);
    }
}
