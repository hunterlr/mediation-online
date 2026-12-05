package com.ruoyi.biz.service.impl;

import com.ruoyi.biz.domain.BizParter;
import com.ruoyi.biz.mapper.BizParterMapper;
import com.ruoyi.biz.service.IBizParterService;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BizParterServiceImpl implements IBizParterService {

    @Autowired
    private BizParterMapper bizParterMapper;

    /**
     * 查询当事人信息
     *
     * @param id 当事人信息主键
     * @return 当事人信息
     */
    @Override
    public BizParter selectBizParterById(String id) {
        return bizParterMapper.selectBizParterById(id);
    }

    /**
     * 查询当事人信息列表
     *
     * @param bizParter 当事人信息
     * @return 当事人信息
     */
    @Override
    public List<BizParter> selectBizParterList(BizParter bizParter) {
        return bizParterMapper.selectBizParterList(bizParter);
    }

    /**
     * 新增当事人信息
     *
     * @param bizParter 当事人信息
     * @return 结果
     */
    @Override
    public int insertBizParter(BizParter bizParter) {
        bizParter.setCreateTime(DateUtils.getNowDate());
        return bizParterMapper.insertBizParter(bizParter);
    }

    /**
     * 修改当事人信息
     *
     * @param bizParter 当事人信息
     * @return 结果
     */
    @Override
    public int updateBizParter(BizParter bizParter) {
        bizParter.setUpdateTime(DateUtils.getNowDate());
        return bizParterMapper.updateBizParter(bizParter);
    }

    /**
     * 批量删除当事人信息
     *
     * @param ids 需要删除的当事人信息主键
     * @return 结果
     */
    @Override
    public int deleteBizParterByIds(String[] ids) {
        return bizParterMapper.deleteBizParterByIds(ids);
    }

    /**
     * 删除当事人信息信息
     *
     * @param id 当事人信息主键
     * @return 结果
     */
    @Override
    public int deleteBizParterById(String id) {
        return bizParterMapper.deleteBizParterById(id);
    }
}
