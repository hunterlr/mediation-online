package com.ruoyi.web.controller.biz;

import com.ruoyi.RuoYiApplication;
import com.ruoyi.biz.domain.BizCase;
import com.ruoyi.biz.domain.BizDocMediaterecord;
import com.ruoyi.biz.domain.BizDocRegistform;
import com.ruoyi.biz.domain.BizTemplate;
import com.ruoyi.biz.service.IBizCaseService;
import com.ruoyi.biz.service.IBizDocRegistformService;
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
@RequestMapping("/biz/registform")
public class BizDocRegistformController extends BaseController {

    @Autowired
    private IBizDocRegistformService bizDocRegistformService;

    @Autowired
    private IBizCaseService bizCaseService;

    @Autowired
    private IBizTemplateService bizTemplateService;

    /**
     * 查询民间纠纷受理登记列表
     */
    @PreAuthorize("@ss.hasPermi('system:registform:list')")
    @GetMapping("/list")
    public TableDataInfo list(BizDocRegistform bizDocRegistform) {
        startPage();
        List<BizDocRegistform> list = bizDocRegistformService.selectBizDocRegistformList(bizDocRegistform);
        return getDataTable(list);
    }

    /**
     * 导出民间纠纷受理登记列表
     */
    @PreAuthorize("@ss.hasPermi('system:registform:export')")
    @Log(title = "民间纠纷受理登记", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BizDocRegistform bizDocRegistform) {
        List<BizDocRegistform> list = bizDocRegistformService.selectBizDocRegistformList(bizDocRegistform);
        ExcelUtil<BizDocRegistform> util = new ExcelUtil<BizDocRegistform>(BizDocRegistform.class);
        util.exportExcel(response, list, "民间纠纷受理登记数据");
    }

    /**
     * 生成民间纠纷受理登记
     */
    @PreAuthorize("@ss.hasPermi('system:registform:export')")
    @Log(title = "民间纠纷受理登记", businessType = BusinessType.EXPORT)
    @PostMapping("/download/{id}")
    public void download(@PathVariable("id")  String id, HttpServletResponse response) {
        try{
            Configuration cfg = FreeMarkerUtil.initFreemarker();
            BizTemplate biz = new BizTemplate();
            biz.setStatus("1");
            biz.setTemplateType("1");
            List<BizTemplate> list = bizTemplateService.selectBizTemplateList(biz);
            if(list.size() > 0 ) {
                String path = list.get(0).getTemplateFile();
                Template template = FreeMarkerUtil.loadTemplate(cfg, path);

                BizCase bizCase = bizCaseService.selectBizCaseById(id);
                BizDocRegistform bizDocRegistform = bizDocRegistformService.selectBizDocRegistformById(id);
                if(bizCase != null && bizDocRegistform != null){
                    Map<String, Object> dataMap = new HashMap<String, Object>();
                    dataMap.put("bizCase", bizCase);
                    bizDocRegistform.setInputor(StringUtils.substringAfter(bizDocRegistform.getInputor(),"base64,"));
                    dataMap.put("bizDocRegistform", bizDocRegistform);

                    byte[] data = FreeMarkerUtil.WriteData(dataMap, template);
                    FreeMarkerUtil.Export(response, data, "民间纠纷受理登记.doc");
                }
            }
        } catch(IOException | TemplateException e ) {
            ;
        }
    }

    /**
     * 获取民间纠纷受理登记详细信息
     */
    @PreAuthorize("@ss.hasPermi('system:registform:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") String id) {
        return success(bizDocRegistformService.selectBizDocRegistformById(id));
    }

    /**
     * 新增民间纠纷受理登记
     */
    @PreAuthorize("@ss.hasPermi('system:registform:add')")
    @Log(title = "民间纠纷受理登记", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody BizDocRegistform bizDocRegistform) {
        return toAjax(bizDocRegistformService.insertBizDocRegistform(bizDocRegistform));
    }

    /**
     * 修改民间纠纷受理登记
     */
    @PreAuthorize("@ss.hasPermi('system:registform:edit')")
    @Log(title = "民间纠纷受理登记", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody BizDocRegistform bizDocRegistform) {
        BizDocRegistform item = bizDocRegistformService.selectBizDocRegistformById(bizDocRegistform.getId());
        if (item != null) {
            return toAjax(bizDocRegistformService.updateBizDocRegistform(bizDocRegistform));
        } else {
            return toAjax(bizDocRegistformService.insertBizDocRegistform(bizDocRegistform));
        }
    }

    /**
     * 删除民间纠纷受理登记
     */
    @PreAuthorize("@ss.hasPermi('system:registform:remove')")
    @Log(title = "民间纠纷受理登记", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable String[] ids) {
        return toAjax(bizDocRegistformService.deleteBizDocRegistformByIds(ids));
    }
}
