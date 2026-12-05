package com.ruoyi.web.controller.biz;

import com.ruoyi.biz.domain.BizParter;
import com.ruoyi.biz.service.IBizParterService;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.poi.ExcelUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.util.List;

@RestController
@RequestMapping("/biz/parter")
public class BizParterController extends BaseController {

    @Autowired
    private IBizParterService bizParterService;

    /**
     * 查询当事人信息列表
     */
    @PreAuthorize("@ss.hasPermi('system:parter:list')")
    @GetMapping("/list")
    public TableDataInfo list(BizParter bizParter) {
        startPage();
        List<BizParter> list = bizParterService.selectBizParterList(bizParter);
        return getDataTable(list);
    }

    /**
     * 导出当事人信息列表
     */
    @PreAuthorize("@ss.hasPermi('system:parter:export')")
    @Log(title = "当事人信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BizParter bizParter) {
        List<BizParter> list = bizParterService.selectBizParterList(bizParter);
        ExcelUtil<BizParter> util = new ExcelUtil<BizParter>(BizParter.class);
        util.exportExcel(response, list, "当事人信息数据");
    }

    /**
     * 获取当事人信息详细信息
     */
    @PreAuthorize("@ss.hasPermi('system:parter:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") String id) {
        return success(bizParterService.selectBizParterById(id));
    }

    /**
     * 新增当事人信息
     */
    @PreAuthorize("@ss.hasPermi('system:parter:add')")
    @Log(title = "当事人信息", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody BizParter bizParter) {
        return toAjax(bizParterService.insertBizParter(bizParter));
    }

    /**
     * 修改当事人信息
     */
    @PreAuthorize("@ss.hasPermi('system:parter:edit')")
    @Log(title = "当事人信息", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody BizParter bizParter) {
        return toAjax(bizParterService.updateBizParter(bizParter));
    }

    /**
     * 删除当事人信息
     */
    @PreAuthorize("@ss.hasPermi('system:parter:remove')")
    @Log(title = "当事人信息", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable String[] ids) {
        return toAjax(bizParterService.deleteBizParterByIds(ids));
    }
}
