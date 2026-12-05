package com.ruoyi.web.controller.biz;

import com.ruoyi.biz.domain.BizDocSignature;
import com.ruoyi.biz.service.IBizDocSignatureService;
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
@RequestMapping("/biz/signature")
public class BizDocSignatureController extends BaseController {

    @Autowired
    private IBizDocSignatureService bizDocSignatureService;

    /**
     * 查询文档签名列表
     */
    @PreAuthorize("@ss.hasPermi('system:signature:list')")
    @GetMapping("/list")
    public TableDataInfo list(BizDocSignature bizDocSignature) {
        startPage();
        List<BizDocSignature> list = bizDocSignatureService.selectBizDocSignatureList(bizDocSignature);
        return getDataTable(list);
    }

    /**
     * 导出文档签名列表
     */
    @PreAuthorize("@ss.hasPermi('system:signature:export')")
    @Log(title = "文档签名", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BizDocSignature bizDocSignature) {
        List<BizDocSignature> list = bizDocSignatureService.selectBizDocSignatureList(bizDocSignature);
        ExcelUtil<BizDocSignature> util = new ExcelUtil<BizDocSignature>(BizDocSignature.class);
        util.exportExcel(response, list, "文档签名数据");
    }

    /**
     * 获取文档签名详细信息
     */
    @PreAuthorize("@ss.hasPermi('system:signature:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") String id) {
        return success(bizDocSignatureService.selectBizDocSignatureById(id));
    }

    /**
     * 新增文档签名
     */
    @PreAuthorize("@ss.hasPermi('system:signature:add')")
    @Log(title = "文档签名", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody BizDocSignature bizDocSignature) {
        return toAjax(bizDocSignatureService.insertBizDocSignature(bizDocSignature));
    }

    /**
     * 修改文档签名
     */
    @PreAuthorize("@ss.hasPermi('system:signature:edit')")
    @Log(title = "文档签名", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody BizDocSignature bizDocSignature) {
        return toAjax(bizDocSignatureService.updateBizDocSignature(bizDocSignature));
    }

    /**
     * 删除文档签名
     */
    @PreAuthorize("@ss.hasPermi('system:signature:remove')")
    @Log(title = "文档签名", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable String[] ids) {
        return toAjax(bizDocSignatureService.deleteBizDocSignatureByIds(ids));
    }
}
