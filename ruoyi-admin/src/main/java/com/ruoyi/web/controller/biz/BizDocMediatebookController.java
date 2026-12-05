package com.ruoyi.web.controller.biz;

import com.ruoyi.RuoYiApplication;
import com.ruoyi.biz.domain.BizCase;
import com.ruoyi.biz.domain.BizDocMediatebook;
import com.ruoyi.biz.domain.BizDocMediaterecord;
import com.ruoyi.biz.domain.BizTemplate;
import com.ruoyi.biz.service.IBizCaseService;
import com.ruoyi.biz.service.IBizDocMediatebookService;
import com.ruoyi.biz.service.IBizTemplateService;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.config.RuoYiConfig;
import com.ruoyi.common.constant.Constants;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.utils.poi.FreeMarkerUtil;
import freemarker.template.*;
import org.apache.commons.io.IOUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.ui.freemarker.FreeMarkerTemplateUtils;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.io.*;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/biz/mediatebook")
public class BizDocMediatebookController extends BaseController {

    @Autowired
    private IBizDocMediatebookService bizDocMediatebookService;

    @Autowired
    private IBizCaseService bizCaseService;

    @Autowired
    private IBizTemplateService bizTemplateService;

    /**
     * 查询调解申请书列表
     */
    @PreAuthorize("@ss.hasPermi('system:mediatebook:list')")
    @GetMapping("/list")
    public TableDataInfo list(BizDocMediatebook bizDocMediatebook) {
        startPage();
        List<BizDocMediatebook> list = bizDocMediatebookService.selectBizDocMediatebookList(bizDocMediatebook);
        return getDataTable(list);
    }

    /**
     * 导出调解申请书列表
     */
    @PreAuthorize("@ss.hasPermi('system:mediatebook:export')")
    @Log(title = "调解申请书", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BizDocMediatebook bizDocMediatebook) {
        List<BizDocMediatebook> list = bizDocMediatebookService.selectBizDocMediatebookList(bizDocMediatebook);
        ExcelUtil<BizDocMediatebook> util = new ExcelUtil<BizDocMediatebook>(BizDocMediatebook.class);
        util.exportExcel(response, list, "调解申请书数据");
    }

    /**
     * 生成调解申请书
     */
    @PreAuthorize("@ss.hasPermi('system:mediatebook:export')")
    @Log(title = "调解申请书", businessType = BusinessType.EXPORT)
    @PostMapping("/download/{id}")
    public void download(@PathVariable("id")  String id, HttpServletResponse response) {
        try{
            Configuration cfg = FreeMarkerUtil.initFreemarker();
            BizTemplate biz = new BizTemplate();
            biz.setStatus("1");
            biz.setTemplateType("0");
            List<BizTemplate> list = bizTemplateService.selectBizTemplateList(biz);
            if(list.size() > 0 ) {
                String path = list.get(0).getTemplateFile();
                Template template = FreeMarkerUtil.loadTemplate(cfg, path);

                BizCase bizCase = bizCaseService.selectBizCaseById(id);
                BizDocMediatebook bizDocMediatebook = bizDocMediatebookService.selectBizDocMediatebookById(id);
                if(bizCase != null && bizDocMediatebook != null){
                    Map<String, Object> dataMap = new HashMap<String, Object>();
                    dataMap.put("bizCase", bizCase);
                    bizDocMediatebook.setApplicant(StringUtils.substringAfter(bizDocMediatebook.getApplicant(),"base64,"));
                    dataMap.put("bizDocMediatebook", bizDocMediatebook);

                    byte[] data = FreeMarkerUtil.WriteData(dataMap, template);
                    FreeMarkerUtil.Export(response, data, "调解申请书.doc");
                }
            }
        } catch(IOException | TemplateException e ) {
            ;
        }
    }

    /**
     * 获取调解申请书详细信息
     */
    @PreAuthorize("@ss.hasPermi('system:mediatebook:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") String id) {
        return success(bizDocMediatebookService.selectBizDocMediatebookById(id));
    }

    /**
     * 新增调解申请书
     */
    @PreAuthorize("@ss.hasPermi('system:mediatebook:add')")
    @Log(title = "调解申请书", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody BizDocMediatebook bizDocMediatebook) {
        return toAjax(bizDocMediatebookService.insertBizDocMediatebook(bizDocMediatebook));
    }

    /**
     * 修改调解申请书
     */
    @PreAuthorize("@ss.hasPermi('system:mediatebook:edit')")
    @Log(title = "调解申请书", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody BizDocMediatebook bizDocMediatebook) {
        BizDocMediatebook item = bizDocMediatebookService.selectBizDocMediatebookById(bizDocMediatebook.getId());
        if (item != null) {
            return toAjax(bizDocMediatebookService.updateBizDocMediatebook(bizDocMediatebook));
        } else {
            return toAjax(bizDocMediatebookService.insertBizDocMediatebook(bizDocMediatebook));
        }
    }

    /**
     * 删除调解申请书
     */
    @PreAuthorize("@ss.hasPermi('system:mediatebook:remove')")
    @Log(title = "调解申请书", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable String[] ids) {
        return toAjax(bizDocMediatebookService.deleteBizDocMediatebookByIds(ids));
    }
}
