package com.ruoyi.biz.service;

import java.util.List;
import com.ruoyi.biz.domain.BizFiles;

/**
 * 案件材料Service接口
 * 
 * @author ruoyi
 * @date 2023-06-10
 */
public interface IBizFilesService 
{
    /**
     * 查询案件材料
     * 
     * @param id 案件材料主键
     * @return 案件材料
     */
    public BizFiles selectBizFilesById(String id);

    /**
     * 查询案件材料列表
     * 
     * @param bizFiles 案件材料
     * @return 案件材料集合
     */
    public List<BizFiles> selectBizFilesList(BizFiles bizFiles);

    /**
     * 新增案件材料
     * 
     * @param bizFiles 案件材料
     * @return 结果
     */
    public int insertBizFiles(BizFiles bizFiles);

    /**
     * 修改案件材料
     * 
     * @param bizFiles 案件材料
     * @return 结果
     */
    public int updateBizFiles(BizFiles bizFiles);

    /**
     * 批量删除案件材料
     * 
     * @param ids 需要删除的案件材料主键集合
     * @return 结果
     */
    public int deleteBizFilesByIds(String[] ids);

    /**
     * 删除案件材料信息
     * 
     * @param id 案件材料主键
     * @return 结果
     */
    public int deleteBizFilesById(String id);
}
