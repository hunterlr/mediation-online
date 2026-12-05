package com.ruoyi.biz.service;

import com.ruoyi.biz.domain.BizDocSignature;

import java.util.List;

public interface IBizDocSignatureService {
    /**
     * 查询文档签名
     *
     * @param id 文档签名主键
     * @return 文档签名
     */
    public BizDocSignature selectBizDocSignatureById(String id);

    /**
     * 查询文档签名列表
     *
     * @param bizDocSignature 文档签名
     * @return 文档签名集合
     */
    public List<BizDocSignature> selectBizDocSignatureList(BizDocSignature bizDocSignature);

    /**
     * 新增文档签名
     *
     * @param bizDocSignature 文档签名
     * @return 结果
     */
    public int insertBizDocSignature(BizDocSignature bizDocSignature);

    /**
     * 修改文档签名
     *
     * @param bizDocSignature 文档签名
     * @return 结果
     */
    public int updateBizDocSignature(BizDocSignature bizDocSignature);

    /**
     * 批量删除文档签名
     *
     * @param ids 需要删除的文档签名主键集合
     * @return 结果
     */
    public int deleteBizDocSignatureByIds(String[] ids);

    /**
     * 删除文档签名信息
     *
     * @param id 文档签名主键
     * @return 结果
     */
    public int deleteBizDocSignatureById(String id);
}
