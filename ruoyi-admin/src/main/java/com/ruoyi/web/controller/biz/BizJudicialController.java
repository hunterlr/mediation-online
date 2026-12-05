package com.ruoyi.controller.biz;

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
import com.ruoyi.biz.domain.BizJudicial;
import com.ruoyi.biz.service.IBizJudicialService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 司法调解Controller
 *
 * @author ruoyi
 * @date 2023-06-01
 */
@RestController
@RequestMapping("/biz/judicial")
public class BizJudicialController extends BaseController
{
    @Autowired
    private IBizJudicialService judicialService;

    /**
     * 查询司法调解列表
     */
    @PreAuthorize("@ss.hasPermi('biz:judicial:list')")
    @GetMapping("/list")
    public TableDataInfo list(BizJudicial judicial)
    {
        startPage();
        List<BizJudicial> list = judicialService.selectJudicialList(judicial);
        return getDataTable(list);
    }

    /**
     * 导出司法调解列表
     */
    @PreAuthorize("@ss.hasPermi('biz:judicial:export')")
    @Log(title = "司法调解", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BizJudicial judicial)
    {
        List<BizJudicial> list = judicialService.selectJudicialList(judicial);
        ExcelUtil<BizJudicial> util = new ExcelUtil<BizJudicial>(BizJudicial.class);
        util.exportExcel(response, list, "司法调解数据");
    }

    /**
     * 获取司法调解详细信息
     */
    @PreAuthorize("@ss.hasPermi('biz:judicial:query')")
    @GetMapping(value = "/{judicialId}")
    public AjaxResult getInfo(@PathVariable("judicialId") Long judicialId)
    {
        return success(judicialService.selectJudicialByJudicialId(judicialId));
    }

    /**
     * 新增司法调解
     */
    @PreAuthorize("@ss.hasPermi('biz:judicial:add')")
    @Log(title = "司法调解", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody BizJudicial judicial)
    {
        judicial.setCreateBy(getUsername());
        return toAjax(judicialService.insertJudicial(judicial));
    }

    /**
     * 修改司法调解
     */
    @PreAuthorize("@ss.hasPermi('biz:judicial:edit')")
    @Log(title = "司法调解", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody BizJudicial judicial)
    {
        judicial.setUpdateBy(getUsername());
        return toAjax(judicialService.updateJudicial(judicial));
    }

    /**
     * 删除司法调解
     */
    @PreAuthorize("@ss.hasPermi('biz:judicial:remove')")
    @Log(title = "司法调解", businessType = BusinessType.DELETE)
    @DeleteMapping("/{judicialIds}")
    public AjaxResult remove(@PathVariable Long[] judicialIds)
    {
        return toAjax(judicialService.deleteJudicialByJudicialIds(judicialIds));
    }
}
