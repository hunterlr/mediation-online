package com.ruoyi.web.controller.biz;

import com.ruoyi.RuoYiApplication;
import com.ruoyi.biz.domain.*;
import com.ruoyi.biz.service.IBizCaseService;
import com.ruoyi.biz.service.IBizDocMediaterecordService;
import com.ruoyi.biz.service.IBizQianmingsService;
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
@RequestMapping("/biz/mediaterecord")
public class BizDocMediaterecordController extends BaseController {

    @Autowired
    private IBizDocMediaterecordService bizDocMediaterecordService;

    @Autowired
    private IBizQianmingsService bizQianmingsService;

    @Autowired
    private IBizTemplateService bizTemplateService;

    @Autowired
    private IBizCaseService bizCaseService;

    /**
     * 查询调解笔录列表
     */
    @PreAuthorize("@ss.hasPermi('system:mediaterecord:list')")
    @GetMapping("/list")
    public TableDataInfo list(BizDocMediaterecord bizDocMediaterecord) {
        startPage();
        List<BizDocMediaterecord> list = bizDocMediaterecordService.selectBizDocMediaterecordList(bizDocMediaterecord);
        return getDataTable(list);
    }

    /**
     * 导出调解笔录列表
     */
    @PreAuthorize("@ss.hasPermi('system:mediaterecord:export')")
    @Log(title = "调解笔录", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BizDocMediaterecord bizDocMediaterecord) {
        List<BizDocMediaterecord> list = bizDocMediaterecordService.selectBizDocMediaterecordList(bizDocMediaterecord);
        ExcelUtil<BizDocMediaterecord> util = new ExcelUtil<BizDocMediaterecord>(BizDocMediaterecord.class);
        util.exportExcel(response, list, "调解笔录数据");
    }

    /**
     * 调解笔录
     */
    @PreAuthorize("@ss.hasPermi('system:mediaterecord:export')")
    @Log(title = "调解笔录", businessType = BusinessType.EXPORT)
    @PostMapping("/download/{id}")
    public void download(@PathVariable("id")  String id, HttpServletResponse response) {
        try{
            Configuration cfg = FreeMarkerUtil.initFreemarker();
            BizTemplate biz = new BizTemplate();
            biz.setStatus("1");
            biz.setTemplateType("3");
            List<BizTemplate> list = bizTemplateService.selectBizTemplateList(biz);
            if(list.size() > 0 ) {
                String path = list.get(0).getTemplateFile();
                Template template = FreeMarkerUtil.loadTemplate(cfg, path);

                BizCase bizCase = bizCaseService.selectBizCaseById(id);
                BizDocMediaterecord bizDocMediaterecord = bizDocMediaterecordService.selectBizDocMediaterecordById(id);
                List<BizQianmings> listQianmings = bizQianmingsService.getitem(id, null, "2");
                if(bizCase != null && bizDocMediaterecord != null && listQianmings != null){
                    Map<String, Object> dataMap = new HashMap<String, Object>();
                    dataMap.put("bizCase", bizCase);
                    listQianmings.forEach(item->{
                        item.setResponsign(StringUtils.substringAfter(item.getResponsign(), "base64,"));
                    });
                    dataMap.put("listQianmings", listQianmings);
                    bizDocMediaterecord.setPartersign(StringUtils.substringAfter(bizDocMediaterecord.getPartersign(),"base64,"));
                    bizDocMediaterecord.setMediatersign(StringUtils.substringAfter(bizDocMediaterecord.getMediatersign(),"base64,"));
                    bizDocMediaterecord.setInputorsign(StringUtils.substringAfter(bizDocMediaterecord.getInputorsign(),"base64,"));
                    dataMap.put("bizDocMediaterecord", bizDocMediaterecord);

                    byte[] data = FreeMarkerUtil.WriteData(dataMap, template);
                    FreeMarkerUtil.Export(response, data, "调解笔录.doc");
                }
            }
        } catch(IOException | TemplateException e ) {
            ;
        }
    }

    /**
     * 获取调解笔录详细信息
     */
    @PreAuthorize("@ss.hasPermi('system:mediaterecord:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") String id) {
        return success(bizDocMediaterecordService.selectBizDocMediaterecordById(id));
    }

    /**
     * 新增调解笔录
     */
    @PreAuthorize("@ss.hasPermi('system:mediaterecord:add')")
    @Log(title = "调解笔录", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody BizDocMediaterecord bizDocMediaterecord) {
        return toAjax(bizDocMediaterecordService.insertBizDocMediaterecord(bizDocMediaterecord));
    }

    /**
     * 修改调解笔录
     */
    @PreAuthorize("@ss.hasPermi('system:mediaterecord:edit')")
    @Log(title = "调解笔录", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody BizDocMediaterecord bizDocMediaterecord) {
        BizDocMediaterecord item = bizDocMediaterecordService.selectBizDocMediaterecordById(bizDocMediaterecord.getId());
        if (item != null) {
            return toAjax(bizDocMediaterecordService.updateBizDocMediaterecord(bizDocMediaterecord));
        } else {
            return toAjax(bizDocMediaterecordService.insertBizDocMediaterecord(bizDocMediaterecord));
        }
    }

    /**
     * 删除调解笔录
     */
    @PreAuthorize("@ss.hasPermi('system:mediaterecord:remove')")
    @Log(title = "调解笔录", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable String[] ids) {
        return toAjax(bizDocMediaterecordService.deleteBizDocMediaterecordByIds(ids));
    }

    /**
     * 获取调解笔录 当事人签名集合
     */
    @GetMapping(value = "/sign/list/{id}")
    public AjaxResult getSignList(@PathVariable("id") String id) {
        return success(bizQianmingsService.getitem(id, null, "2"));
    }
}
