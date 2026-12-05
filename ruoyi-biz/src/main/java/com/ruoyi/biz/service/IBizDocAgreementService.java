package com.ruoyi.biz.service;

import com.ruoyi.biz.domain.BizDocAgreement;
import com.ruoyi.biz.domain.BizDocInvestrecord;

import java.util.List;

public interface IBizDocAgreementService {
    /**
     * 查询人民调解协议书
     *
     * @param id 人民调解协议书主键
     * @return 人民调解协议书
     */
    public BizDocAgreement selectBizDocAgreementById(String id);

    /**
     * 查询人民调解协议书列表
     *
     * @param bizDocAgreement 人民调解协议书
     * @return 人民调解协议书集合
     */
    public List<BizDocAgreement> selectBizDocAgreementList(BizDocAgreement bizDocAgreement);

    /**
     * 新增人民调解协议书
     *
     * @param bizDocAgreement 人民调解协议书
     * @return 结果
     */
    public int insertBizDocAgreement(BizDocAgreement bizDocAgreement);

    /**
     * 修改人民调解协议书
     *
     * @param bizDocAgreement 人民调解协议书
     * @return 结果
     */
    public int updateBizDocAgreement(BizDocAgreement bizDocAgreement);

    /**
     * 批量删除人民调解协议书
     *
     * @param ids 需要删除的人民调解协议书主键集合
     * @return 结果
     */
    public int deleteBizDocAgreementByIds(String[] ids);

    /**
     * 删除人民调解协议书信息
     *
     * @param id 人民调解协议书主键
     * @return 结果
     */
    public int deleteBizDocAgreementById(String id);

    public BizDocAgreement selecttable5CaseId(String caseid);

}
