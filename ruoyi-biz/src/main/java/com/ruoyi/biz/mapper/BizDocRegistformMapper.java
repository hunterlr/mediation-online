package com.ruoyi.biz.mapper;

import com.ruoyi.biz.domain.BizDocMediatebook;
import com.ruoyi.biz.domain.BizDocRegistform;

import java.util.List;

public interface BizDocRegistformMapper {
    /**
     * 查询民间纠纷受理登记
     *
     * @param id 民间纠纷受理登记主键
     * @return 民间纠纷受理登记
     */
    public BizDocRegistform selectBizDocRegistformById(String id);

    /**
     * 查询民间纠纷受理登记列表
     *
     * @param bizDocRegistform 民间纠纷受理登记
     * @return 民间纠纷受理登记集合
     */
    public List<BizDocRegistform> selectBizDocRegistformList(BizDocRegistform bizDocRegistform);

    /**
     * 新增民间纠纷受理登记
     *
     * @param bizDocRegistform 民间纠纷受理登记
     * @return 结果
     */
    public int insertBizDocRegistform(BizDocRegistform bizDocRegistform);

    /**
     * 修改民间纠纷受理登记
     *
     * @param bizDocRegistform 民间纠纷受理登记
     * @return 结果
     */
    public int updateBizDocRegistform(BizDocRegistform bizDocRegistform);

    /**
     * 删除民间纠纷受理登记
     *
     * @param id 民间纠纷受理登记主键
     * @return 结果
     */
    public int deleteBizDocRegistformById(String id);

    /**
     * 批量删除民间纠纷受理登记
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteBizDocRegistformByIds(String[] ids);

    public BizDocRegistform selecttable2CaseId(String caseid);
}
