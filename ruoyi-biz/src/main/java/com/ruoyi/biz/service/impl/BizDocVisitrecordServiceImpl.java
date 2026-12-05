package com.ruoyi.biz.service.impl;

import com.ruoyi.biz.domain.BizDocAgreement;
import com.ruoyi.biz.domain.BizDocVisitrecord;
import com.ruoyi.biz.mapper.BizDocVisitrecordMapper;
import com.ruoyi.biz.service.IBizDocVisitrecordService;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BizDocVisitrecordServiceImpl implements IBizDocVisitrecordService {

    @Autowired
    private BizDocVisitrecordMapper bizDocVisitrecordMapper;

    /**
     * 查询回访记录
     *
     * @param id 回访记录主键
     * @return 回访记录
     */
    @Override
    public BizDocVisitrecord selectBizDocVisitrecordById(String id) {
        return bizDocVisitrecordMapper.selectBizDocVisitrecordById(id);
    }

    /**
     * 查询回访记录列表
     *
     * @param bizDocVisitrecord 回访记录
     * @return 回访记录
     */
    @Override
    public List<BizDocVisitrecord> selectBizDocVisitrecordList(BizDocVisitrecord bizDocVisitrecord) {
        return bizDocVisitrecordMapper.selectBizDocVisitrecordList(bizDocVisitrecord);
    }

    /**
     * 新增回访记录
     *
     * @param bizDocVisitrecord 回访记录
     * @return 结果
     */
    @Override
    public int insertBizDocVisitrecord(BizDocVisitrecord bizDocVisitrecord) {
        bizDocVisitrecord.setCreateTime(DateUtils.getNowDate());
        return bizDocVisitrecordMapper.insertBizDocVisitrecord(bizDocVisitrecord);
    }

    /**
     * 修改回访记录
     *
     * @param bizDocVisitrecord 回访记录
     * @return 结果
     */
    @Override
    public int updateBizDocVisitrecord(BizDocVisitrecord bizDocVisitrecord) {
        bizDocVisitrecord.setUpdateTime(DateUtils.getNowDate());
        return bizDocVisitrecordMapper.updateBizDocVisitrecord(bizDocVisitrecord);
    }

    /**
     * 批量删除回访记录
     *
     * @param ids 需要删除的回访记录主键
     * @return 结果
     */
    @Override
    public int deleteBizDocVisitrecordByIds(String[] ids) {
        return bizDocVisitrecordMapper.deleteBizDocVisitrecordByIds(ids);
    }

    /**
     * 删除回访记录信息
     *
     * @param id 回访记录主键
     * @return 结果
     */
    @Override
    public int deleteBizDocVisitrecordById(String id) {
        return bizDocVisitrecordMapper.deleteBizDocVisitrecordById(id);
    }

    @Override
    public BizDocVisitrecord selecttable6CaseId(String caseid) {
        return bizDocVisitrecordMapper.selecttable6CaseId(caseid);
    }
}
