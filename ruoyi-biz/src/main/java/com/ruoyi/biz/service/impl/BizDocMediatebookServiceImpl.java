package com.ruoyi.biz.service.impl;

import com.ruoyi.biz.domain.BizDocMediatebook;
import com.ruoyi.biz.mapper.BizDocMediatebookMapper;
import com.ruoyi.biz.service.IBizDocMediatebookService;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BizDocMediatebookServiceImpl implements IBizDocMediatebookService {

    @Autowired
    private BizDocMediatebookMapper bizDocMediatebookMapper;

    /**
     * 查询调解申请书
     *
     * @param id 调解申请书主键
     * @return 调解申请书
     */
    @Override
    public BizDocMediatebook selectBizDocMediatebookById(String id) {
        return bizDocMediatebookMapper.selectBizDocMediatebookById(id);
    }

    /**
     * 查询调解申请书列表
     *
     * @param bizDocMediatebook 调解申请书
     * @return 调解申请书
     */
    @Override
    public List<BizDocMediatebook> selectBizDocMediatebookList(BizDocMediatebook bizDocMediatebook) {
        return bizDocMediatebookMapper.selectBizDocMediatebookList(bizDocMediatebook);
    }

    /**
     * 新增调解申请书
     *
     * @param bizDocMediatebook 调解申请书
     * @return 结果
     */
    @Override
    public int insertBizDocMediatebook(BizDocMediatebook bizDocMediatebook) {
        bizDocMediatebook.setCreateTime(DateUtils.getNowDate());
        return bizDocMediatebookMapper.insertBizDocMediatebook(bizDocMediatebook);
    }

    /**
     * 修改调解申请书
     *
     * @param bizDocMediatebook 调解申请书
     * @return 结果
     */
    @Override
    public int updateBizDocMediatebook(BizDocMediatebook bizDocMediatebook) {
        bizDocMediatebook.setUpdateTime(DateUtils.getNowDate());
        return bizDocMediatebookMapper.updateBizDocMediatebook(bizDocMediatebook);
    }

    /**
     * 批量删除调解申请书
     *
     * @param ids 需要删除的调解申请书主键
     * @return 结果
     */
    @Override
    public int deleteBizDocMediatebookByIds(String[] ids) {
        return bizDocMediatebookMapper.deleteBizDocMediatebookByIds(ids);
    }

    /**
     * 删除调解申请书信息
     *
     * @param id 调解申请书主键
     * @return 结果
     */
    @Override
    public int deleteBizDocMediatebookById(String id) {
        return bizDocMediatebookMapper.deleteBizDocMediatebookById(id);
    }


    @Override
    public BizDocMediatebook selectBizDocMediatebookByCaseId(String caseid) {
        return bizDocMediatebookMapper.selectBizDocMediatebookById(caseid);
    }

}
