package com.ruoyi.biz.mapper;

import com.ruoyi.biz.domain.BizDocMediatebook;

import java.util.List;

public interface BizDocMediatebookMapper {
    /**
     * 查询调解申请书
     *
     * @param id 调解申请书主键
     * @return 调解申请书
     */
    public BizDocMediatebook selectBizDocMediatebookById(String id);

    /**
     * 查询调解申请书列表
     *
     * @param bizDocMediatebook 调解申请书
     * @return 调解申请书集合
     */
    public List<BizDocMediatebook> selectBizDocMediatebookList(BizDocMediatebook bizDocMediatebook);

    /**
     * 新增调解申请书
     *
     * @param bizDocMediatebook 调解申请书
     * @return 结果
     */
    public int insertBizDocMediatebook(BizDocMediatebook bizDocMediatebook);

    /**
     * 修改调解申请书
     *
     * @param bizDocMediatebook 调解申请书
     * @return 结果
     */
    public int updateBizDocMediatebook(BizDocMediatebook bizDocMediatebook);

    /**
     * 删除调解申请书
     *
     * @param id 调解申请书主键
     * @return 结果
     */
    public int deleteBizDocMediatebookById(String id);

    /**
     * 批量删除调解申请书
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteBizDocMediatebookByIds(String[] ids);

    public BizDocMediatebook selectBizDocMediatebookByCaseId(String caseid);

}
