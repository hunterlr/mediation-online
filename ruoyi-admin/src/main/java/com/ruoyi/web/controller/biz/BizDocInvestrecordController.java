package com.ruoyi.web.controller.biz;

import com.ruoyi.biz.domain.BizCase;
import com.ruoyi.biz.domain.BizDocInvestrecord;
import com.ruoyi.biz.domain.BizQianmings;
import com.ruoyi.biz.domain.BizTemplate;
import com.ruoyi.biz.service.IBizCaseService;
import com.ruoyi.biz.service.IBizDocInvestrecordService;
import com.ruoyi.biz.service.IBizQianmingsService;
import com.ruoyi.biz.service.IBizTemplateService;
import com.ruoyi.common.annotation.Log;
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
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/biz/investrecord")
public class BizDocInvestrecordController extends BaseController {

    @Autowired
    private IBizDocInvestrecordService bizDocInvestrecordService;

    @Autowired
    private IBizQianmingsService bizQianmingsService;

    @Autowired
    private IBizTemplateService bizTemplateService;

    @Autowired
    private IBizCaseService bizCaseService;

    /**
     * 查询调查笔录列表
     */
    @PreAuthorize("@ss.hasPermi('system:investrecord:list')")
    @GetMapping("/list")
    public TableDataInfo list(BizDocInvestrecord bizDocInvestrecord) {
        startPage();
        List<BizDocInvestrecord> list = bizDocInvestrecordService.selectBizDocInvestrecordList(bizDocInvestrecord);
        return getDataTable(list);
    }

    /**
     * 导出调查笔录列表
     */
    @PreAuthorize("@ss.hasPermi('system:investrecord:export')")
    @Log(title = "调查笔录", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BizDocInvestrecord bizDocInvestrecord) {
        List<BizDocInvestrecord> list = bizDocInvestrecordService.selectBizDocInvestrecordList(bizDocInvestrecord);
        ExcelUtil<BizDocInvestrecord> util = new ExcelUtil<BizDocInvestrecord>(BizDocInvestrecord.class);
        util.exportExcel(response, list, "调查笔录数据");
    }

    /**
     * 调查笔录
     */
    @PreAuthorize("@ss.hasPermi('system:investrecord:export')")
    @Log(title = "调查笔录", businessType = BusinessType.EXPORT)
    @PostMapping("/download/{id}")
    public void download(@PathVariable("id") String id, HttpServletResponse response) {
        try {
            Configuration cfg = FreeMarkerUtil.initFreemarker();
            BizTemplate biz = new BizTemplate();
            biz.setStatus("1");
            biz.setTemplateType("2");
            List<BizTemplate> list = bizTemplateService.selectBizTemplateList(biz);
            if (list.size() > 0) {
                String path = list.get(0).getTemplateFile();
                Template template = FreeMarkerUtil.loadTemplate(cfg, path);

                BizCase bizCase = bizCaseService.selectBizCaseById(id);
                BizDocInvestrecord bizDocInvestrecord = bizDocInvestrecordService.selectBizDocInvestrecordById(id);
                List<BizQianmings> listQianmings = bizQianmingsService.getitem(id, null, "1");
                if (bizCase != null && bizDocInvestrecord != null && listQianmings != null) {
                    Map<String, Object> dataMap = new HashMap<String, Object>();
                    dataMap.put("bizCase", bizCase);
                    listQianmings.forEach(item->{
                        item.setResponsign(StringUtils.substringAfter(item.getResponsign(), "base64,"));
                    });
                    dataMap.put("listQianmings", listQianmings);
                    bizDocInvestrecord.setResponsign(StringUtils.substringAfter(bizDocInvestrecord.getResponsign(), "base64,"));
                    dataMap.put("bizDocInvestrecord", bizDocInvestrecord);

                    byte[] data = FreeMarkerUtil.WriteData(dataMap, template);
                    FreeMarkerUtil.Export(response, data, "调查笔录.doc");
                }
            }
        } catch (IOException | TemplateException e) {
            ;
        }
    }

    /**
     * 获取调查笔录详细信息
     */
    @PreAuthorize("@ss.hasPermi('system:investrecord:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") String id) {
        return success(bizDocInvestrecordService.selectBizDocInvestrecordById(id));
    }

    /**
     * 新增调查笔录
     */
    @PreAuthorize("@ss.hasPermi('system:investrecord:add')")
    @Log(title = "调查笔录", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody BizDocInvestrecord bizDocInvestrecord) {
        return toAjax(bizDocInvestrecordService.insertBizDocInvestrecord(bizDocInvestrecord));
    }

    /**
     * 修改调查笔录
     */
    @PreAuthorize("@ss.hasPermi('system:investrecord:edit')")
    @Log(title = "调查笔录", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody BizDocInvestrecord bizDocInvestrecord) {
        BizDocInvestrecord item = bizDocInvestrecordService.selectBizDocInvestrecordById(bizDocInvestrecord.getId());
        if (item != null) {
            return toAjax(bizDocInvestrecordService.updateBizDocInvestrecord(bizDocInvestrecord));
        } else {
            return toAjax(bizDocInvestrecordService.insertBizDocInvestrecord(bizDocInvestrecord));
        }
    }

    /**
     * 删除调查笔录
     */
    @PreAuthorize("@ss.hasPermi('system:investrecord:remove')")
    @Log(title = "调查笔录", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable String[] ids) {
        return toAjax(bizDocInvestrecordService.deleteBizDocInvestrecordByIds(ids));
    }

    /**
     * 获取调查笔录 被调查人签名集合
     */
    @GetMapping(value = "/sign/list/{id}")
    public AjaxResult getSignList(@PathVariable("id") String id) {
        return success(bizQianmingsService.getitem(id, null, "1"));
    }
}
