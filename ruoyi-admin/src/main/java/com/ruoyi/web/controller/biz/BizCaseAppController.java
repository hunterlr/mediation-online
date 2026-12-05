package com.ruoyi.web.controller.biz;

import com.alibaba.fastjson2.util.DateUtils;
import com.alibaba.fastjson2.util.UUIDUtils;
import com.mchange.v2.uid.UidUtils;
import com.ruoyi.biz.domain.*;
import com.ruoyi.biz.service.*;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.config.RuoYiConfig;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.utils.file.FileUploadUtils;
import com.ruoyi.common.utils.file.FileUtils;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.utils.uuid.UUID;
import com.ruoyi.framework.config.ServerConfig;
import com.ruoyi.system.domain.Version;
import com.ruoyi.system.service.IVersionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.multipart.MultipartHttpServletRequest;
import org.springframework.web.multipart.MultipartResolver;
import org.springframework.web.multipart.commons.CommonsMultipartResolver;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.*;

@RestController
@RequestMapping("/app")
public class BizCaseAppController extends BaseController {

    @Autowired
    private IBizCaseService bizCaseService;

    @Autowired
    private IBizFilesService bizFilesService;

    @Autowired
    private IBizDocMediatebookService bizDocMediatebookService;

    @Autowired
    private IBizDocRegistformService bizDocRegistformService;

    @Autowired
    private IBizDocInvestrecordService bizDocInvestrecordService;

    @Autowired
    private IBizDocMediaterecordService bizDocMediaterecordService;

    @Autowired
    private IBizDocAgreementService bizDocAgreementService;

    @Autowired
    private IBizDocVisitrecordService bizDocVisitrecordService;

    @Autowired
    private IBizQianmingsService bizQianmingsService;

    @Autowired
    private IVersionService versionService;

    @Autowired
    private ServerConfig serverConfig;


    /**
     * 查询案件信息列表
     */
    @GetMapping("/list")
    public TableDataInfo list(String type,String idcard, String typeperson) {
        startPage();
        List<BizCase> list = new ArrayList<>();
        BizCase bizCase = new BizCase();
        if(StringUtils.isNotEmpty(type) && StringUtils.isNotEmpty(idcard)){
            if("0".equals(type)){//申请人
                if("1".equals(typeperson)){//法人--社会查统一代码
                    bizCase.setParty1Ccode(idcard);
                }else{// 非法人 -- 查身份证号
                    bizCase.setParty1Ctno(idcard);
                }
            }else if("1".equals(type)){//被申请人
                if("1".equals(typeperson)){//法人--社会查统一代码
                    bizCase.setParty2Ccode(idcard);
                }else{// 非法人 -- 查身份证号
                    bizCase.setParty2Ctno(idcard);
                }
            }else if("2".equals(type)){//调解员
                bizCase.setMediator(idcard);
            }else if("3".equals(type)){//记录员
                bizCase.setInputor(idcard);
            }else if("4".equals(type)){//登记员
                bizCase.setCreateBy(idcard);
            }
            list = bizCaseService.selectBizCaseList(bizCase);
        }
        return getDataTable(list);
    }

    /**
     * 获取案件信息详细信息
     */
    @GetMapping(value = "/login")
    public AjaxResult loginapp(String code,String username,String password) {
        if(StringUtils.isNotEmpty(code) && StringUtils.isNotEmpty(username) && StringUtils.isNotEmpty(password)){
            List<BizCase> list = new ArrayList<>();
            if("1".equals(code)){//法人
                list = bizCaseService.queryuserByParty1CcodeAndParty2Ccode(password);
            }else{//非法人
                list = bizCaseService.queryuserByParty1CtnoAndParty2Ctno(password);
            }
            if(list.size() > 0){
                return success("用户信息验证成功");
            }
        }
        return error("用户信息不存在");
    }


    /**
     * 获取案件信息详细信息
     */
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") String id) {

        return success(bizCaseService.selectBizCaseById(id));
    }

    /**
     * 获取app的版本号
     */
    @GetMapping(value = "/getversion")
    public AjaxResult getversion() {
        Version it = versionService.getVers("zxtj");
        return success(it);
    }


    /**
     * 修改案件信息
     */
    @PutMapping("/edit")
    public AjaxResult edit(@RequestBody BizCase bizCase) {

        return toAjax(bizCaseService.updateBizCase(bizCase));
    }

    @GetMapping("/file/list")
    public AjaxResult filelist(BizFiles bizFiles){
        List<BizFiles> list = bizFilesService.selectBizFilesList(bizFiles);
        return success(list);
    }

    /**
     * 获取调解申请书
     */
    @GetMapping(value = "/table1/{id}")
    public AjaxResult getInfotable(@PathVariable("id") String id) {
        BizDocMediatebook it = bizDocMediatebookService.selectBizDocMediatebookByCaseId(id);
        return success(it);
    }

    /**
     * 修改调解申请书
     */
    @PutMapping("/table1/edit")
    public AjaxResult updateTable(@RequestBody BizDocMediatebook bizDocMediatebook) {
        BizDocMediatebook it = new BizDocMediatebook();
        if(StringUtils.isNotEmpty(bizDocMediatebook.getCaseid())){
            it = bizDocMediatebookService.selectBizDocMediatebookByCaseId(bizDocMediatebook.getCaseid());
            if(it != null){
                it.setApplicant(bizDocMediatebook.getApplicant());
                SimpleDateFormat sd = new SimpleDateFormat ("yyyy月MM月dd日");
                it.setAppdate(sd.format(new Date()));
                return toAjax(bizDocMediatebookService.updateBizDocMediatebook(it));
            }
        }
        return warn("未查到表信息，请退出重新操作");
    }

    /**
     * 获取民间纠纷受理登记表
     */
    @GetMapping(value = "/table2/{id}")
    public AjaxResult getInfotable2(@PathVariable("id") String id) {
        return success( bizDocRegistformService.selecttable2CaseId(id));
    }

    /**
     * 修改民间纠纷受理登记表
     */
    @PutMapping("/table2/edit")
    public AjaxResult updateTable2(@RequestBody BizDocRegistform bizDocRegistform) {
        BizDocRegistform it = new BizDocRegistform();
        if(StringUtils.isNotEmpty(bizDocRegistform.getCaseid())){
            it = bizDocRegistformService.selecttable2CaseId(bizDocRegistform.getCaseid());
            if(it != null){
                it.setInputor(bizDocRegistform.getInputor());
                SimpleDateFormat sd = new SimpleDateFormat ("yyyy月MM月dd日");
                it.setInputdate(sd.format(new Date()));
                return toAjax(bizDocRegistformService.updateBizDocRegistform(it));
            }
        }
        return warn("未查到表信息，请退出重新操作");
    }

    /**
     * 获取调查笔录
     */
    @GetMapping(value = "/table3")
    public AjaxResult getInfotable3(String id,String idcard) {
        BizDocInvestrecord it = bizDocInvestrecordService.selecttable3CaseId(id);
        if(it != null){
            List<BizQianmings> list = bizQianmingsService.getitem(id,idcard,"1");
            it.setQmlist(list);
        }
        return success(it);
    }

    /**
     * 修改调查笔录
     */
    @PutMapping("/table3/edit")
    public AjaxResult updateTable3(@RequestBody BizQianmings qianmings) {
        if(qianmings != null){
            BizDocInvestrecord it = bizDocInvestrecordService.selecttable3CaseId(qianmings.getCaseid());
            if(it != null){
                SimpleDateFormat sd = new SimpleDateFormat ("yyyy月MM月dd日");
                it.setRespondate(sd.format(new Date()));
                bizDocInvestrecordService.updateBizDocInvestrecord(it);
                qianmings.setId(UUID.fastUUID().toString());
                qianmings.setTabletype("1");
                return toAjax(bizQianmingsService.insertBizQianmings(qianmings));
            }
        }
        return warn("未查到表信息，请退出重新操作");
    }

    /**
     * 获取调解笔录
     */
    @GetMapping(value = "/table4")
    public AjaxResult getInfotable4(String id,String idcard) {
        BizDocMediaterecord it = bizDocMediaterecordService.selecttable4CaseId(id);
        if(it != null){
            List<BizQianmings> list = bizQianmingsService.getitem(id,idcard,"2");
            it.setQmlist(list);
        }
        return success(it);
    }

    /**
     * 修改调解笔录
     */
    @PutMapping("/table4/edit")
    public AjaxResult updateTable4(@RequestBody BizQianmings qianmings) {
        if(qianmings != null){
            BizDocMediaterecord it = bizDocMediaterecordService.selecttable4CaseId(qianmings.getCaseid());
            if(it != null){
                if("4.1".equals(qianmings.getTabletype())){
                    qianmings.setId(UUID.fastUUID().toString());
                    qianmings.setTabletype("2");
                    SimpleDateFormat sd = new SimpleDateFormat ("yyyy月MM月dd日");
                    it.setMediatedate(sd.format(new Date()));
                }else if("4.2".equals(qianmings.getTabletype())){
                    it.setMediatersign(qianmings.getResponsign());
                }else if("4.3".equals(qianmings.getTabletype())){
                    it.setInputorsign(qianmings.getResponsign());
                }
                bizDocMediaterecordService.updateBizDocMediaterecord(it);
            }
        }

        return toAjax(bizQianmingsService.insertBizQianmings(qianmings));
    }

    /**
     * 获取人民协议调解书
     */
    @GetMapping(value = "/table5")
    public AjaxResult getInfotable5(String id,String idcard) {
        BizDocAgreement it = bizDocAgreementService.selecttable5CaseId(id);
        if(it != null){
            List<BizQianmings> list = bizQianmingsService.getitem(id,idcard,"3");
            it.setQmlist(list);
        }
        return success(it);
    }

    /**
     * 修改人民协议调解书
     */
    @PutMapping("/table5/edit")
    public AjaxResult updateTable5(@RequestBody BizQianmings qianmings) {
        if(qianmings != null){
            BizDocAgreement it = bizDocAgreementService.selecttable5CaseId(qianmings.getCaseid());
            if(it != null){
                if("5.1".equals(qianmings.getTabletype())){
                    qianmings.setId(UUID.fastUUID().toString());
                    qianmings.setTabletype("3");
                    SimpleDateFormat sd = new SimpleDateFormat ("yyyy月MM月dd日");
                    it.setAgreedate(sd.format(new Date()));
                }else if("5.2".equals(qianmings.getTabletype())){
                    it.setMediatersign(qianmings.getResponsign());
                }else if("5.3".equals(qianmings.getTabletype())){
                    it.setInputorsign(qianmings.getResponsign());
                }
                bizDocAgreementService.updateBizDocAgreement(it);
            }
        }
        return toAjax(bizQianmingsService.insertBizQianmings(qianmings));
    }

    /**
     * 获取回访记录信息
     */
    @GetMapping(value = "/table6/{id}")
    public AjaxResult getInfotable6(@PathVariable("id") String id) {
        return success( bizDocVisitrecordService.selecttable6CaseId(id));
    }

    /**
     * 修改回访记录信息
     */
    @PutMapping("/table6/edit")
    public AjaxResult updateTable6(@RequestBody BizDocVisitrecord bizDocVisitrecord) {
        BizDocVisitrecord it = null;
        if(StringUtils.isNotEmpty(bizDocVisitrecord.getCaseid())){
            SimpleDateFormat sd = new SimpleDateFormat ("yyyy月MM月dd日");
            it = bizDocVisitrecordService.selecttable6CaseId(bizDocVisitrecord.getCaseid());
            if(it != null){
                it.setVisitorsign(bizDocVisitrecord.getVisitorsign());
                it.setVisitdate(sd.format(new Date()));
                return toAjax(bizDocVisitrecordService.updateBizDocVisitrecord(it));
            }
            return warn("未查到回访记录表信息，请等待此表录入信息之后再签字");
            /*else{
                it = new BizDocVisitrecord();
                it.setId(UUID.fastUUID().toString());
                it.setCaseid(bizDocVisitrecord.getCaseid());
                it.setVisitdate(sd.format(new Date()));
                it.setVisitorsign(bizDocVisitrecord.getVisitorsign());
                return toAjax(bizDocVisitrecordService.insertBizDocVisitrecord(it));
            }*/
        }
        return warn("未查到回访记录表信息，请等待此表录入信息之后再签字");
    }

    /**
     * 通用上传请求（单个）
     */
    @RequestMapping(value = "/upload", method = RequestMethod.POST)
    public AjaxResult uploadFile(MultipartFile file,String formData) throws Exception {
        try {
            // 上传文件路径
            String filePath = RuoYiConfig.getUploadPath();
            // 上传并返回新文件名称
            String fileName = FileUploadUtils.upload(filePath, file);
            String url = serverConfig.getUrl() + fileName;
            AjaxResult ajax = AjaxResult.success();
            ajax.put("url", url);
            ajax.put("fileName", fileName);
            ajax.put("newFileName", FileUtils.getName(fileName));
            ajax.put("originalFilename", file.getOriginalFilename());
            return ajax;
        } catch (Exception e) {
            return AjaxResult.error(e.getMessage());
        }
    }

    /**
     * 新增案件材料
     */
    @PutMapping(value = "/savefile")
    public AjaxResult add(@RequestBody BizFiles bizFiles){
        if(bizFiles != null){
            bizFiles.setRemark("appuser");
            if(StringUtils.isNotEmpty(bizFiles.getName())){
                if(bizFiles.getName().length() > 30){
                    bizFiles.setName(bizFiles.getName().substring(0,30));
                }
            }
        }
        return toAjax(bizFilesService.insertBizFiles(bizFiles));
    }

    /**
     * 用户确认新增案件材料
     */
    @PutMapping(value = "/saveFileuser")
    public AjaxResult saveFileuser(@RequestBody BizFiles bizFiles){
        bizFiles.setRemark(null);
        return toAjax(bizFilesService.updateBizFiles(bizFiles));
    }

    @GetMapping("/deletefile/{id}")
    public AjaxResult deletefile(@PathVariable("id") String id) {
        String[] ids = new String[1];
        ids[0] = id;
        return toAjax(bizFilesService.deleteBizFilesByIds(ids));
    }

}
