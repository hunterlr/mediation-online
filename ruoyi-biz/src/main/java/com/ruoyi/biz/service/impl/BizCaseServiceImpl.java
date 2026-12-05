package com.ruoyi.biz.service.impl;

import com.ruoyi.biz.domain.BizCase;
import com.ruoyi.biz.domain.BizCaseno;
import com.ruoyi.biz.mapper.BizCaseMapper;
import com.ruoyi.biz.mapper.BizCasenoMapper;
import com.ruoyi.biz.service.IBizCaseService;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class BizCaseServiceImpl implements IBizCaseService {

    @Autowired
    private BizCaseMapper bizCaseMapper;

    @Autowired
    private BizCasenoMapper bizCasenoMapper;

    /**
     * 查询案件信息
     *
     * @param id 案件信息主键
     * @return 案件信息
     */
    @Override
    public BizCase selectBizCaseById(String id) {
        return bizCaseMapper.selectBizCaseById(id);
    }

    /**
     * 查询案件信息列表
     *
     * @param bizCase 案件信息
     * @return 案件信息
     */
    @Override
    public List<BizCase> selectBizCaseList(BizCase bizCase) {
        return bizCaseMapper.selectBizCaseList(bizCase);
    }

    @Override
    public List<BizCase> queryuserByParty1CcodeAndParty2Ccode(String password) {
        return bizCaseMapper.queryuserByParty1CcodeAndParty2Ccode(password);
    }

    @Override
    public List<BizCase> queryuserByParty1CtnoAndParty2Ctno(String password) {
        return bizCaseMapper.queryuserByParty1CtnoAndParty2Ctno(password);
    }

    /**
     * 新增案件信息
     *
     * @param bizCase 案件信息
     * @return 结果
     */
    @Override
    public int insertBizCase(BizCase bizCase) {
        bizCase.setCreateTime(DateUtils.getNowDate());
        return bizCaseMapper.insertBizCase(bizCase);
    }

    /**
     * 修改案件信息
     *
     * @param bizCase 案件信息
     * @return 结果
     */
    @Override
    public int updateBizCase(BizCase bizCase) {
        bizCase.setUpdateTime(DateUtils.getNowDate());
        return bizCaseMapper.updateBizCase(bizCase);
    }

    /**
     * 批量删除案件信息
     *
     * @param ids 需要删除的案件信息主键
     * @return 结果
     */
    @Override
    public int deleteBizCaseByIds(String[] ids) {
        return bizCaseMapper.deleteBizCaseByIds(ids);
    }

    /**
     * 删除案件信息信息
     *
     * @param id 案件信息主键
     * @return 结果
     */
    @Override
    public int deleteBizCaseById(String id) {
        return bizCaseMapper.deleteBizCaseById(id);
    }

    /**
     * 计算案件号
     *
     * @return
     */
    @Override
    public String generateCno() {
        String cdate = DateUtils.parseDateToStr("yyyyMMdd", new Date());
        Integer csn = bizCasenoMapper.selectMaxCsnByCdate(cdate);
        if (csn != null) {
            csn = csn + 1;
        } else {
            csn = 1;
        }
        BizCaseno item = new BizCaseno();
        item.setId(cdate.concat(String.format("%03d", csn)));
        item.setCdate(Integer.valueOf(cdate));
        item.setCno(item.getId());
        item.setCsn(csn);
        bizCasenoMapper.insertBizCaseno(item);
        return item.getCno();
    }
}
