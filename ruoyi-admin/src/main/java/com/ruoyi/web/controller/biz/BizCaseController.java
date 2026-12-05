package com.ruoyi.web.controller.biz;

import com.ruoyi.biz.domain.BizCase;
import com.ruoyi.biz.domain.BizParter;
import com.ruoyi.biz.service.IBizCaseService;
import com.ruoyi.biz.service.IBizParterService;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.utils.uuid.UUID;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.util.List;

@RestController
@RequestMapping("/biz/case")
public class BizCaseController extends BaseController {

    @Autowired
    private IBizParterService bizParterService;

    @Autowired
    private IBizCaseService bizCaseService;

    /**
     * 查询案件信息列表
     */
    @GetMapping("/list")
    public TableDataInfo list(BizCase bizCase) {
        startPage();
        List<BizCase> list = bizCaseService.selectBizCaseList(bizCase);
        return getDataTable(list);
    }

    /**
     * 导出案件信息列表
     */
    @PostMapping("/export")
    public void export(HttpServletResponse response, BizCase bizCase) {
        List<BizCase> list = bizCaseService.selectBizCaseList(bizCase);
        ExcelUtil<BizCase> util = new ExcelUtil<BizCase>(BizCase.class);
        util.exportExcel(response, list, "案件信息数据");
    }

    /**
     * 获取案件信息详细信息
     */
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") String id) {
        return success(bizCaseService.selectBizCaseById(id));
    }

    /**
     * 新增案件信息
     */
    @PostMapping
    public AjaxResult add(@RequestBody BizCase bizCase) {
        if (StringUtils.isNotBlank(bizCase.getId())) {
            bizCase.setUpdateBy(String.valueOf(getUserId()));
            return toAjax(bizCaseService.updateBizCase(bizCase));
        } else {
            bizCase.setCompleted(1);
            bizCase.setCreateBy(String.valueOf(getUserId()));
            bizCase.setId(UUID.fastUUID().toString());
            bizCase.setCno(bizCaseService.generateCno());

            BizParter parter1 = new BizParter();
            parter1.setId(UUID.fastUUID().toString());
            parter1.setType(bizCase.getParty1Type());
            parter1.setName(bizCase.getParty1Name());
            parter1.setCcode(bizCase.getParty1Ccode());
            parter1.setLegal(bizCase.getParty1Legal());
            parter1.setCttype(bizCase.getParty1Cttype());
            parter1.setCtno(bizCase.getParty1Ctno());
            parter1.setSex(bizCase.getParty1Sex());
            parter1.setNature(bizCase.getParty1Nature());
            parter1.setAge(bizCase.getParty1Age());
            parter1.setJob(bizCase.getParty1Job());
            parter1.setPhone(bizCase.getParty1Phone());

            BizParter parter2 = new BizParter();
            parter2.setId(UUID.fastUUID().toString());
            parter2.setType(bizCase.getParty2Type());
            parter2.setName(bizCase.getParty2Name());
            parter2.setCcode(bizCase.getParty2Ccode());
            parter2.setLegal(bizCase.getParty2Legal());
            parter2.setCttype(bizCase.getParty2Cttype());
            parter2.setCtno(bizCase.getParty2Ctno());
            parter2.setSex(bizCase.getParty2Sex());
            parter2.setNature(bizCase.getParty2Nature());
            parter2.setAge(bizCase.getParty2Age());
            parter2.setJob(bizCase.getParty2Job());
            parter2.setPhone(bizCase.getParty2Phone());

            bizParterService.insertBizParter(parter1);
            bizParterService.insertBizParter(parter2);
            return toAjax(bizCaseService.insertBizCase(bizCase));
        }
    }

    /**
     * 修改案件信息
     */
    @PutMapping
    public AjaxResult edit(@RequestBody BizCase bizCase) {
        return toAjax(bizCaseService.updateBizCase(bizCase));
    }

    /**
     * 删除案件信息
     */
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable String[] ids) {
        return toAjax(bizCaseService.deleteBizCaseByIds(ids));
    }
}
