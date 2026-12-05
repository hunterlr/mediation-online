package com.ruoyi.biz.service.impl;

import com.ruoyi.biz.domain.BizDocSignature;
import com.ruoyi.biz.mapper.BizDocSignatureMapper;
import com.ruoyi.biz.service.IBizDocSignatureService;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BizDocSignatureServiceImpl implements IBizDocSignatureService {

    @Autowired
    private BizDocSignatureMapper bizDocSignatureMapper;

    /**
     * 查询文档签名
     *
     * @param id 文档签名主键
     * @return 文档签名
     */
    @Override
    public BizDocSignature selectBizDocSignatureById(String id) {
        return bizDocSignatureMapper.selectBizDocSignatureById(id);
    }

    /**
     * 查询文档签名列表
     *
     * @param bizDocSignature 文档签名
     * @return 文档签名
     */
    @Override
    public List<BizDocSignature> selectBizDocSignatureList(BizDocSignature bizDocSignature) {
        return bizDocSignatureMapper.selectBizDocSignatureList(bizDocSignature);
    }

    /**
     * 新增文档签名
     *
     * @param bizDocSignature 文档签名
     * @return 结果
     */
    @Override
    public int insertBizDocSignature(BizDocSignature bizDocSignature) {
        bizDocSignature.setCreateTime(DateUtils.getNowDate());
        return bizDocSignatureMapper.insertBizDocSignature(bizDocSignature);
    }

    /**
     * 修改文档签名
     *
     * @param bizDocSignature 文档签名
     * @return 结果
     */
    @Override
    public int updateBizDocSignature(BizDocSignature bizDocSignature) {
        bizDocSignature.setUpdateTime(DateUtils.getNowDate());
        return bizDocSignatureMapper.updateBizDocSignature(bizDocSignature);
    }

    /**
     * 批量删除文档签名
     *
     * @param ids 需要删除的文档签名主键
     * @return 结果
     */
    @Override
    public int deleteBizDocSignatureByIds(String[] ids) {
        return bizDocSignatureMapper.deleteBizDocSignatureByIds(ids);
    }

    /**
     * 删除文档签名信息
     *
     * @param id 文档签名主键
     * @return 结果
     */
    @Override
    public int deleteBizDocSignatureById(String id) {
        return bizDocSignatureMapper.deleteBizDocSignatureById(id);
    }
}
