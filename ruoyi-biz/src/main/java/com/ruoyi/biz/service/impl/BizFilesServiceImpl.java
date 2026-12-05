package com.ruoyi.biz.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.biz.mapper.BizFilesMapper;
import com.ruoyi.biz.domain.BizFiles;
import com.ruoyi.biz.service.IBizFilesService;

/**
 * 案件材料Service业务层处理
 * 
 * @author ruoyi
 * @date 2023-06-10
 */
@Service
public class BizFilesServiceImpl implements IBizFilesService 
{
    @Autowired
    private BizFilesMapper bizFilesMapper;

    /**
     * 查询案件材料
     * 
     * @param id 案件材料主键
     * @return 案件材料
     */
    @Override
    public BizFiles selectBizFilesById(String id)
    {
        return bizFilesMapper.selectBizFilesById(id);
    }

    /**
     * 查询案件材料列表
     * 
     * @param bizFiles 案件材料
     * @return 案件材料
     */
    @Override
    public List<BizFiles> selectBizFilesList(BizFiles bizFiles)
    {
        return bizFilesMapper.selectBizFilesList(bizFiles);
    }

    /**
     * 新增案件材料
     * 
     * @param bizFiles 案件材料
     * @return 结果
     */
    @Override
    public int insertBizFiles(BizFiles bizFiles)
    {
        bizFiles.setCreateTime(DateUtils.getNowDate());
        return bizFilesMapper.insertBizFiles(bizFiles);
    }

    /**
     * 修改案件材料
     * 
     * @param bizFiles 案件材料
     * @return 结果
     */
    @Override
    public int updateBizFiles(BizFiles bizFiles)
    {
        bizFiles.setUpdateTime(DateUtils.getNowDate());
        return bizFilesMapper.updateBizFiles(bizFiles);
    }

    /**
     * 批量删除案件材料
     * 
     * @param ids 需要删除的案件材料主键
     * @return 结果
     */
    @Override
    public int deleteBizFilesByIds(String[] ids)
    {
        return bizFilesMapper.deleteBizFilesByIds(ids);
    }

    /**
     * 删除案件材料信息
     * 
     * @param id 案件材料主键
     * @return 结果
     */
    @Override
    public int deleteBizFilesById(String id)
    {
        return bizFilesMapper.deleteBizFilesById(id);
    }
}
