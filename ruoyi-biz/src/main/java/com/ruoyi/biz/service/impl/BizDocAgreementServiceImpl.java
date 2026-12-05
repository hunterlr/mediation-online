package com.ruoyi.biz.service.impl;

import com.ruoyi.biz.domain.BizDocAgreement;
import com.ruoyi.biz.domain.BizDocInvestrecord;
import com.ruoyi.biz.mapper.BizDocAgreementMapper;
import com.ruoyi.biz.service.IBizDocAgreementService;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BizDocAgreementServiceImpl implements IBizDocAgreementService {

    @Autowired
    private BizDocAgreementMapper bizDocAgreementMapper;

    /**
     * 查询人民调解协议书
     *
     * @param id 人民调解协议书主键
     * @return 人民调解协议书
     */
    @Override
    public BizDocAgreement selectBizDocAgreementById(String id) {
        return bizDocAgreementMapper.selectBizDocAgreementById(id);
    }

    /**
     * 查询人民调解协议书列表
     *
     * @param bizDocAgreement 人民调解协议书
     * @return 人民调解协议书
     */
    @Override
    public List<BizDocAgreement> selectBizDocAgreementList(BizDocAgreement bizDocAgreement) {
        return bizDocAgreementMapper.selectBizDocAgreementList(bizDocAgreement);
    }

    /**
     * 新增人民调解协议书
     *
     * @param bizDocAgreement 人民调解协议书
     * @return 结果
     */
    @Override
    public int insertBizDocAgreement(BizDocAgreement bizDocAgreement) {
        bizDocAgreement.setCreateTime(DateUtils.getNowDate());
        return bizDocAgreementMapper.insertBizDocAgreement(bizDocAgreement);
    }

    /**
     * 修改人民调解协议书
     *
     * @param bizDocAgreement 人民调解协议书
     * @return 结果
     */
    @Override
    public int updateBizDocAgreement(BizDocAgreement bizDocAgreement) {
        bizDocAgreement.setUpdateTime(DateUtils.getNowDate());
        return bizDocAgreementMapper.updateBizDocAgreement(bizDocAgreement);
    }

    /**
     * 批量删除人民调解协议书
     *
     * @param ids 需要删除的人民调解协议书主键
     * @return 结果
     */
    @Override
    public int deleteBizDocAgreementByIds(String[] ids) {
        return bizDocAgreementMapper.deleteBizDocAgreementByIds(ids);
    }

    /**
     * 删除人民调解协议书信息
     *
     * @param id 人民调解协议书主键
     * @return 结果
     */
    @Override
    public int deleteBizDocAgreementById(String id) {
        return bizDocAgreementMapper.deleteBizDocAgreementById(id);
    }

    @Override
    public BizDocAgreement selecttable5CaseId(String caseid) {
        return bizDocAgreementMapper.selecttable5CaseId(caseid);
    }
}
