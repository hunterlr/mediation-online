package com.ruoyi.biz.controller;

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
import com.ruoyi.biz.domain.BizTemplate;
import com.ruoyi.biz.service.IBizTemplateService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 模板管理Controller
 * 
 * @author ruoyi
 * @date 2023-06-03
 */
@RestController
@RequestMapping("/biz/template")
public class BizTemplateController extends BaseController
{
    @Autowired
    private IBizTemplateService bizTemplateService;

    /**
     * 查询模板管理列表
     */
    @PreAuthorize("@ss.hasPermi('biz:template:list')")
    @GetMapping("/list")
    public TableDataInfo list(BizTemplate bizTemplate)
    {
        startPage();
        List<BizTemplate> list = bizTemplateService.selectBizTemplateList(bizTemplate);
        return getDataTable(list);
    }

    /**
     * 导出模板管理列表
     */
    @PreAuthorize("@ss.hasPermi('biz:template:export')")
    @Log(title = "模板管理", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BizTemplate bizTemplate)
    {
        List<BizTemplate> list = bizTemplateService.selectBizTemplateList(bizTemplate);
        ExcelUtil<BizTemplate> util = new ExcelUtil<BizTemplate>(BizTemplate.class);
        util.exportExcel(response, list, "模板管理数据");
    }

    /**
     * 获取模板管理详细信息
     */
    @PreAuthorize("@ss.hasPermi('biz:template:query')")
    @GetMapping(value = "/{templateId}")
    public AjaxResult getInfo(@PathVariable("templateId") Long templateId)
    {
        return success(bizTemplateService.selectBizTemplateByTemplateId(templateId));
    }

    /**
     * 新增模板管理
     */
    @PreAuthorize("@ss.hasPermi('biz:template:add')")
    @Log(title = "模板管理", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody BizTemplate bizTemplate)
    {
        String fname = bizTemplate.getTemplateFile();
        bizTemplate.setTemplateFile("");
        List<BizTemplate> list = bizTemplateService.selectBizTemplateList(bizTemplate);
        if(list.size() > 0){
            return error("该模板已存在！");
        }

        bizTemplate.setTemplateFile(fname);
        bizTemplate.setCreateBy(getUsername());
        return toAjax(bizTemplateService.insertBizTemplate(bizTemplate));
    }

    /**
     * 状态修改
     */
    @PreAuthorize("@ss.hasPermi('biz:template:edit')")
    @Log(title = "模板管理", businessType = BusinessType.UPDATE)
    @PutMapping("/changeStatus")
    public AjaxResult changeStatus(Long templateId, String templateType, String status)
    {
        BizTemplate bizTemplate = new BizTemplate();
        bizTemplate.setTemplateType(templateType);
        bizTemplate.setStatus(status);

        if("1".equals(status) ){
            List<BizTemplate> list = bizTemplateService.selectBizTemplateList(bizTemplate);
            if(list.size() > 0){
                return error("存在已启用的模板");
            }
        }

        bizTemplate.setTemplateId(templateId);
        bizTemplate.setUpdateBy(getUsername());
        return toAjax(bizTemplateService.updateBizTemplate(bizTemplate));
    }

    /**
     * 修改模板管理
     */
    @PreAuthorize("@ss.hasPermi('biz:template:edit')")
    @Log(title = "模板管理", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody BizTemplate bizTemplate)
    {
        if(bizTemplate.getStatus() == "1"){
            return error("模板已经启用，请先停用该模板");
        }
        bizTemplate.setUpdateBy(getUsername());
        return toAjax(bizTemplateService.updateBizTemplate(bizTemplate));
    }

    /**
     * 删除模板管理
     */
    @PreAuthorize("@ss.hasPermi('biz:template:remove')")
    @Log(title = "模板管理", businessType = BusinessType.DELETE)
	@DeleteMapping("/{templateIds}")
    public AjaxResult remove(@PathVariable Long[] templateIds)
    {
        return toAjax(bizTemplateService.deleteBizTemplateByTemplateIds(templateIds));
    }
}
