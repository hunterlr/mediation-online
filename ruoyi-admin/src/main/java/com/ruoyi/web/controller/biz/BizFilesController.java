package com.ruoyi.web.controller.biz;

import java.util.List;
import javax.servlet.http.HttpServletResponse;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.biz.domain.BizFiles;
import com.ruoyi.biz.service.IBizFilesService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 案件材料Controller
 * 
 * @author ruoyi
 * @date 2023-06-10
 */
@RestController
@RequestMapping("/biz/files")
public class BizFilesController extends BaseController
{
    @Autowired
    private IBizFilesService bizFilesService;

    /**
     * 查询案件材料列表
     */
    @PreAuthorize("@ss.hasPermi('biz:files:list')")
    @GetMapping("/list")
    public TableDataInfo list(BizFiles bizFiles)
    {
        startPage();
        List<BizFiles> list = bizFilesService.selectBizFilesList(bizFiles);
        return getDataTable(list);
    }

    /**
     * 导出案件材料列表
     */
    @PreAuthorize("@ss.hasPermi('biz:files:export')")
    @Log(title = "案件材料", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BizFiles bizFiles)
    {
        List<BizFiles> list = bizFilesService.selectBizFilesList(bizFiles);
        ExcelUtil<BizFiles> util = new ExcelUtil<BizFiles>(BizFiles.class);
        util.exportExcel(response, list, "案件材料数据");
    }

    /**
     * 获取案件材料详细信息
     */
    @PreAuthorize("@ss.hasPermi('biz:files:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") String id)
    {

        return success(bizFilesService.selectBizFilesById(id));
    }

    /**
     * 新增案件材料
     */
    @PreAuthorize("@ss.hasPermi('biz:files:add')")
    @Log(title = "案件材料", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody BizFiles bizFiles)
    {

        return toAjax(bizFilesService.insertBizFiles(bizFiles));
    }

    /**
     * 修改案件材料
     */
    @PreAuthorize("@ss.hasPermi('biz:files:edit')")
    @Log(title = "案件材料", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody BizFiles bizFiles)
    {

        return toAjax(bizFilesService.updateBizFiles(bizFiles));
    }

    /**
     * 删除案件材料
     */
    @PreAuthorize("@ss.hasPermi('biz:files:remove')")
    @Log(title = "案件材料", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable String[] ids)
    {

        return toAjax(bizFilesService.deleteBizFilesByIds(ids));
    }
}
