package com.ruoyi.web.controller.biz;

import com.ruoyi.RuoYiApplication;
import com.ruoyi.biz.domain.*;
import com.ruoyi.biz.service.IBizCaseService;
import com.ruoyi.biz.service.IBizDocAgreementService;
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
@RequestMapping("/biz/agreement")
public class BizDocAgreementController extends BaseController {

    @Autowired
    private IBizDocAgreementService bizDocAgreementService;

    @Autowired
    private IBizQianmingsService bizQianmingsService;

    @Autowired
    private IBizTemplateService bizTemplateService;

    @Autowired
    private IBizCaseService bizCaseService;

    /**
     * 查询人民调解协议书列表
     */
    @PreAuthorize("@ss.hasPermi('system:agreement:list')")
    @GetMapping("/list")
    public TableDataInfo list(BizDocAgreement bizDocAgreement) {
        startPage();
        List<BizDocAgreement> list = bizDocAgreementService.selectBizDocAgreementList(bizDocAgreement);
        return getDataTable(list);
    }

    /**
     * 导出人民调解协议书列表
     */
    @PreAuthorize("@ss.hasPermi('system:agreement:export')")
    @Log(title = "人民调解协议书", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BizDocAgreement bizDocAgreement) {
        List<BizDocAgreement> list = bizDocAgreementService.selectBizDocAgreementList(bizDocAgreement);
        ExcelUtil<BizDocAgreement> util = new ExcelUtil<BizDocAgreement>(BizDocAgreement.class);
        util.exportExcel(response, list, "人民调解协议书数据");
    }

    /**
     * 人民调解协议书
     */
    @PreAuthorize("@ss.hasPermi('system:agreement:export')")
    @Log(title = "人民调解协议书", businessType = BusinessType.EXPORT)
    @PostMapping("/download/{id}")
    public void download(@PathVariable("id")  String id, HttpServletResponse response) {
        try{
            Configuration cfg = FreeMarkerUtil.initFreemarker();
            BizTemplate biz = new BizTemplate();
            biz.setStatus("1");
            biz.setTemplateType("4");
            List<BizTemplate> list = bizTemplateService.selectBizTemplateList(biz);
            if(list.size() > 0 ) {
                String path = list.get(0).getTemplateFile();
                Template template = FreeMarkerUtil.loadTemplate(cfg, path);

                BizCase bizCase = bizCaseService.selectBizCaseById(id);
                BizDocAgreement bizDocAgreement = bizDocAgreementService.selectBizDocAgreementById(id);
                List<BizQianmings> listQianmings = bizQianmingsService.getitem(id, null, "3");
                if(bizCase != null && bizDocAgreement != null && listQianmings != null){
                    Map<String, Object> dataMap = new HashMap<String, Object>();
                    dataMap.put("bizCase", bizCase);
                    listQianmings.forEach(item->{
                        item.setResponsign(StringUtils.substringAfter(item.getResponsign(), "base64,"));
                    });
                    dataMap.put("listQianmings", listQianmings);
                    bizDocAgreement.setPartersign(StringUtils.substringAfter(bizDocAgreement.getPartersign(),"base64,"));
                    bizDocAgreement.setMediatersign(StringUtils.substringAfter(bizDocAgreement.getMediatersign(),"base64,"));
                    bizDocAgreement.setInputorsign(StringUtils.substringAfter(bizDocAgreement.getInputorsign(),"base64,"));
                    dataMap.put("bizDocAgreement", bizDocAgreement);

                    byte[] data = FreeMarkerUtil.WriteData(dataMap, template);
                    FreeMarkerUtil.Export(response, data, "人民调解协议书.doc");
                }
            }
        } catch(IOException | TemplateException e ) {
            ;
        }
    }

    /**
     * 获取人民调解协议书详细信息
     */
    @PreAuthorize("@ss.hasPermi('system:agreement:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") String id) {
        return success(bizDocAgreementService.selectBizDocAgreementById(id));
    }

    /**
     * 新增人民调解协议书
     */
    @PreAuthorize("@ss.hasPermi('system:agreement:add')")
    @Log(title = "人民调解协议书", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody BizDocAgreement bizDocAgreement) {
        return toAjax(bizDocAgreementService.insertBizDocAgreement(bizDocAgreement));
    }

    /**
     * 修改人民调解协议书
     */
    @PreAuthorize("@ss.hasPermi('system:agreement:edit')")
    @Log(title = "人民调解协议书", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody BizDocAgreement bizDocAgreement) {
        BizDocAgreement item = bizDocAgreementService.selectBizDocAgreementById(bizDocAgreement.getId());
        if (item != null) {
            return toAjax(bizDocAgreementService.updateBizDocAgreement(bizDocAgreement));
        } else {
            return toAjax(bizDocAgreementService.insertBizDocAgreement(bizDocAgreement));
        }
    }

    /**
     * 删除人民调解协议书
     */
    @PreAuthorize("@ss.hasPermi('system:agreement:remove')")
    @Log(title = "人民调解协议书", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable String[] ids) {
        return toAjax(bizDocAgreementService.deleteBizDocAgreementByIds(ids));
    }

    /**
     * 获取人民调解协议书 当事人签名集合
     */
    @GetMapping(value = "/sign/list/{id}")
    public AjaxResult getSignList(@PathVariable("id") String id) {
        return success(bizQianmingsService.getitem(id, null, "3"));
    }
}
