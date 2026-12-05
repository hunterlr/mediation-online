package com.ruoyi.web.controller.biz;

import com.ruoyi.RuoYiApplication;
import com.ruoyi.biz.domain.BizCase;
import com.ruoyi.biz.domain.BizDocInvestrecord;
import com.ruoyi.biz.domain.BizDocVisitrecord;
import com.ruoyi.biz.domain.BizTemplate;
import com.ruoyi.biz.service.IBizCaseService;
import com.ruoyi.biz.service.IBizDocVisitrecordService;
import com.ruoyi.biz.service.IBizTemplateService;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.config.RuoYiConfig;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.utils.poi.FreeMarkerUtil;
import freemarker.template.Configuration;
import freemarker.template.Template;
import freemarker.template.TemplateException;
import org.apache.commons.io.IOUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.io.*;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/biz/visitrecord")
public class BizDocVisitrecordController extends BaseController {

    @Autowired
    private IBizDocVisitrecordService bizDocVisitrecordService;

    @Autowired
    private IBizCaseService bizCaseService;

    @Autowired
    private IBizTemplateService bizTemplateService;

    /**
     * 查询回访记录列表
     */
    @PreAuthorize("@ss.hasPermi('system:visitrecord:list')")
    @GetMapping("/list")
    public TableDataInfo list(BizDocVisitrecord bizDocVisitrecord) {
        startPage();
        List<BizDocVisitrecord> list = bizDocVisitrecordService.selectBizDocVisitrecordList(bizDocVisitrecord);
        return getDataTable(list);
    }

    /**
     * 导出回访记录列表
     */
    @PreAuthorize("@ss.hasPermi('system:visitrecord:export')")
    @Log(title = "回访记录", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BizDocVisitrecord bizDocVisitrecord) {
        List<BizDocVisitrecord> list = bizDocVisitrecordService.selectBizDocVisitrecordList(bizDocVisitrecord);
        ExcelUtil<BizDocVisitrecord> util = new ExcelUtil<BizDocVisitrecord>(BizDocVisitrecord.class);
        util.exportExcel(response, list, "回访记录数据");
    }

    /**
     * 回访记录
     */
    @PreAuthorize("@ss.hasPermi('system:visitrecord:export')")
    @Log(title = "回访记录", businessType = BusinessType.EXPORT)
    @PostMapping("/download/{id}")
    public void download(@PathVariable("id")  String id, HttpServletResponse response) {
        try{
            Configuration cfg = FreeMarkerUtil.initFreemarker();
            BizTemplate biz = new BizTemplate();
            biz.setStatus("1");
            biz.setTemplateType("5");
            List<BizTemplate> list = bizTemplateService.selectBizTemplateList(biz);
            if(list.size() > 0 ) {
                String path = list.get(0).getTemplateFile();
                Template template = FreeMarkerUtil.loadTemplate(cfg, path);

                BizCase bizCase = bizCaseService.selectBizCaseById(id);
                BizDocVisitrecord bizDocVisitrecord = bizDocVisitrecordService.selectBizDocVisitrecordById(id);
                if(bizCase != null && bizDocVisitrecord != null){
                    Map<String, Object> dataMap = new HashMap<String, Object>();
                    dataMap.put("bizCase", bizCase);
                    bizDocVisitrecord.setVisitorsign(StringUtils.substringAfter(bizDocVisitrecord.getVisitorsign(),"base64,"));
                    dataMap.put("bizDocVisitrecord", bizDocVisitrecord);

                    byte[] data = FreeMarkerUtil.WriteData(dataMap, template);
                    FreeMarkerUtil.Export(response, data, "回访记录.doc");
                }
            }
        } catch(IOException | TemplateException e ) {
            ;
        }
    }

    /**
     * 获取回访记录详细信息
     */
    @PreAuthorize("@ss.hasPermi('system:visitrecord:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") String id) {
        return success(bizDocVisitrecordService.selectBizDocVisitrecordById(id));
    }

    /**
     * 新增回访记录
     */
    @PreAuthorize("@ss.hasPermi('system:visitrecord:add')")
    @Log(title = "回访记录", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody BizDocVisitrecord bizDocVisitrecord) {
        return toAjax(bizDocVisitrecordService.insertBizDocVisitrecord(bizDocVisitrecord));
    }

    /**
     * 修改回访记录
     */
    @PreAuthorize("@ss.hasPermi('system:visitrecord:edit')")
    @Log(title = "回访记录", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody BizDocVisitrecord bizDocVisitrecord) {
        BizDocVisitrecord item = bizDocVisitrecordService.selectBizDocVisitrecordById(bizDocVisitrecord.getId());
        if (item != null) {
            return toAjax(bizDocVisitrecordService.updateBizDocVisitrecord(bizDocVisitrecord));
        } else {
            return toAjax(bizDocVisitrecordService.insertBizDocVisitrecord(bizDocVisitrecord));
        }
    }

    /**
     * 删除回访记录
     */
    @PreAuthorize("@ss.hasPermi('system:visitrecord:remove')")
    @Log(title = "回访记录", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable String[] ids) {
        return toAjax(bizDocVisitrecordService.deleteBizDocVisitrecordByIds(ids));
    }
}
