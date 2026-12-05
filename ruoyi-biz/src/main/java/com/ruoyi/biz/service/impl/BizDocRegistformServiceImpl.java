package com.ruoyi.biz.service.impl;

import com.ruoyi.biz.domain.BizDocMediatebook;
import com.ruoyi.biz.domain.BizDocRegistform;
import com.ruoyi.biz.mapper.BizDocRegistformMapper;
import com.ruoyi.biz.service.IBizDocRegistformService;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BizDocRegistformServiceImpl implements IBizDocRegistformService {

    @Autowired
    private BizDocRegistformMapper bizDocRegistformMapper;

    /**
     * 查询民间纠纷受理登记
     *
     * @param id 民间纠纷受理登记主键
     * @return 民间纠纷受理登记
     */
    @Override
    public BizDocRegistform selectBizDocRegistformById(String id) {
        return bizDocRegistformMapper.selectBizDocRegistformById(id);
    }

    /**
     * 查询民间纠纷受理登记列表
     *
     * @param bizDocRegistform 民间纠纷受理登记
     * @return 民间纠纷受理登记
     */
    @Override
    public List<BizDocRegistform> selectBizDocRegistformList(BizDocRegistform bizDocRegistform) {
        return bizDocRegistformMapper.selectBizDocRegistformList(bizDocRegistform);
    }

    /**
     * 新增民间纠纷受理登记
     *
     * @param bizDocRegistform 民间纠纷受理登记
     * @return 结果
     */
    @Override
    public int insertBizDocRegistform(BizDocRegistform bizDocRegistform) {
        bizDocRegistform.setCreateTime(DateUtils.getNowDate());
        return bizDocRegistformMapper.insertBizDocRegistform(bizDocRegistform);
    }

    /**
     * 修改民间纠纷受理登记
     *
     * @param bizDocRegistform 民间纠纷受理登记
     * @return 结果
     */
    @Override
    public int updateBizDocRegistform(BizDocRegistform bizDocRegistform) {
        bizDocRegistform.setUpdateTime(DateUtils.getNowDate());
        return bizDocRegistformMapper.updateBizDocRegistform(bizDocRegistform);
    }

    /**
     * 批量删除民间纠纷受理登记
     *
     * @param ids 需要删除的民间纠纷受理登记主键
     * @return 结果
     */
    @Override
    public int deleteBizDocRegistformByIds(String[] ids) {
        return bizDocRegistformMapper.deleteBizDocRegistformByIds(ids);
    }

    /**
     * 删除民间纠纷受理登记信息
     *
     * @param id 民间纠纷受理登记主键
     * @return 结果
     */
    @Override
    public int deleteBizDocRegistformById(String id) {
        return bizDocRegistformMapper.deleteBizDocRegistformById(id);
    }

    @Override
    public BizDocRegistform selecttable2CaseId(String caseid) {
        return bizDocRegistformMapper.selecttable2CaseId(caseid);
    }

}
