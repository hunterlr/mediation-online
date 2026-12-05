package com.ruoyi.biz.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 司法调解对象 judicial
 * 
 * @author ruoyi
 * @date 2023-06-01
 */
public class BizJudicial extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 编号 */
    private Long judicialId;

    /** 标题 */
    @Excel(name = "标题")
    private String judicialTitle;

    /** 申请人类型 */
    @Excel(name = "申请人类型")
    private  String applicantType;

    /** 申请人姓名 */
    @Excel(name = "申请人姓名")
    private String applicantName;

    /** 申请人性别 */
    @Excel(name = "申请人性别")
    private String applicantSex;

    /** 申请人民族 */
    @Excel(name = "申请人民族")
    private String applicantNation;

    /**申请人生日 */
    @Excel(name = "申请人生日")
    private String applicantBirthday;

    /** 申请人籍贯 */
    @Excel(name = "申请人籍贯")
    private String applicantNative;

    /** 申请人文化 */
    @Excel(name = "申请人文化")
    private String applicantEdution;

    /** 申请人职业 */
    @Excel(name = "申请人职业")
    private String applicantJob;

    /** 申请人证件类型 */
    @Excel(name = "申请人证件类型")
    private String applicantCardtype;

    /** 申请人身份证号 */
    @Excel(name = "申请人身份证号")
    private String applicantId;

    /** 申请人社会信息代码 */
    @Excel(name = "申请人社会信息代码")
    private String applicantCode;

    /** 申请人当事单位负责人 */
    @Excel(name = "申请人当事单位负责人")
    private String applicantLegal;

    /** 申请人电话 */
    @Excel(name = "申请人电话")
    private String applicantPhone;

    /** 申请人住址 */
    @Excel(name = "申请人住址")
    private String applicantAddress;

    /** 申请人身份证正面 */
    @Excel(name = "申请人身份证正面")
    private String applicantIdcard1;

    /** 申请人身份证反面 */
    @Excel(name = "申请人身份证反面")
    private String applicantIdcard2;

    /** 被申请人类型 */
    @Excel(name = "被申请人类型")
    private  String respondentType;

    /** 被申请人姓名 */
    @Excel(name = "被申请人姓名")
    private String respondentName;

    /** 被申请人性别 */
    @Excel(name = "被申请人性别")
    private String respondentSex;

    /** 被申请人民族 */
    @Excel(name = "被申请人民族")
    private String respondentNation;

    /** 被申请人生日 */
    @Excel(name = "被申请人生日")
    private String respondentBirthday;

    /** 被申请人籍贯 */
    @Excel(name = "被申请人籍贯")
    private String respondentNative;

    /** 被申请人文化 */
    @Excel(name = "被申请人文化")
    private String respondentEdution;

    /** 被申请人职业 */
    @Excel(name = "被申请人职业")
    private String respondentJob;

    /** 被申请人证件类型 */
    @Excel(name = "被申请人证件类型")
    private String respondentCardtype;

    /** 被申请人身份证号 */
    @Excel(name = "被申请人身份证号")
    private String respondentId;

    /** 被申请人社会信息代码 */
    @Excel(name = "被申请人社会信息代码")
    private String respondentCode;

    /** 被申请人当事单位负责人 */
    @Excel(name = "被申请人当事单位负责人")
    private String respondentLegal;

    /** 申请人电话 */
    @Excel(name = "申请人电话")
    private String respondentPhone;

    /** 被申请人住址 */
    @Excel(name = "被申请人住址")
    private String respondentAddress;

    /** 被申请人身份证正面 */
    @Excel(name = "被申请人身份证正面")
    private String respondentIdcard1;

    /** 被申请人身份证反面 */
    @Excel(name = "被申请人身份证反面")
    private String respondentIdcard2;

    /** 状态(0已提交 1法院已受理 2调解成功 3驳回) */
    @Excel(name = "状态(0已提交 1法院已受理 2调解成功 3驳回)")
    private String status;

    /** 调解申请书 */
    @Excel(name = "调解申请书")
    private String mediationFile;

    /** 司法确认申请书 */
    @Excel(name = "司法确认申请书")
    private String judicialFile;

    /** 法院回执 */
    @Excel(name = "法院回执")
    private String courtReceipt;

    /** 姓名 */
    @Excel(name = "姓名")
    private String userName;

    public void setJudicialId(Long judicialId) 
    {
        this.judicialId = judicialId;
    }

    public Long getJudicialId() 
    {
        return judicialId;
    }
    public void setJudicialTitle(String judicialTitle) 
    {
        this.judicialTitle = judicialTitle;
    }

    public String getJudicialTitle() 
    {
        return judicialTitle;
    }
    public void setApplicantType(String applicantType) {this.applicantType = applicantType;}

    public String getApplicantType() {return applicantType;}
    public void setApplicantName(String applicantName) 
    {
        this.applicantName = applicantName;
    }

    public String getApplicantName() 
    {
        return applicantName;
    }
    public void setApplicantSex(String applicantSex) { this.applicantSex = applicantSex; }

    public String getApplicantSex() { return applicantSex; }
    public void setApplicantNation(String applicantNation) {this.applicantNation = applicantNation;}

    public String getApplicantNation() {return applicantNation;}
    public void setApplicantBirthday(String applicantBirthday) {this.applicantBirthday = applicantBirthday;}

    public String getApplicantBirthday() {return applicantBirthday;}
    public void setApplicantNative(String applicantNative) {this.applicantNative = applicantNative;}

    public String getApplicantNative() {return applicantNative;}
    public void setApplicantEdution(String applicantEdution) {this.applicantEdution = applicantEdution;}

    public String getApplicantEdution() {return applicantEdution;}
    public void setApplicantJob(String applicantJob) {this.applicantJob = applicantJob;}

    public String getApplicantJob() {return applicantJob;}
    public void setApplicantCardtype(String applicantCardtype) 
    {
        this.applicantCardtype = applicantCardtype;
    }

    public String getApplicantCardtype() 
    {
        return applicantCardtype;
    }
    public void setApplicantId(String applicantId) 
    {
        this.applicantId = applicantId;
    }

    public String getApplicantId() 
    {
        return applicantId;
    }
    public void setApplicantCode(String applicantCode) {this.applicantCode = applicantCode;}

    public String getApplicantCode() {return applicantCode;}
    public void setApplicantLegal(String applicantLegal) {this.applicantLegal = applicantLegal;}

    public String getApplicantLegal() {return applicantLegal;}
    public void setApplicantPhone(String applicantPhone) { this.applicantPhone = applicantPhone; }

    public String getApplicantPhone() { return applicantPhone; }
    public void setApplicantAddress(String applicantAddress) 
    {
        this.applicantAddress = applicantAddress;
    }

    public String getApplicantAddress() 
    {
        return applicantAddress;
    }
    public void setApplicantIdcard1(String applicantIdcard1) 
    {
        this.applicantIdcard1 = applicantIdcard1;
    }

    public String getApplicantIdcard1() 
    {
        return applicantIdcard1;
    }
    public void setApplicantIdcard2(String applicantIdcard2) 
    {
        this.applicantIdcard2 = applicantIdcard2;
    }

    public String getApplicantIdcard2() 
    {
        return applicantIdcard2;
    }
    public void setRespondentType(String respondentType) {this.respondentType = respondentType;}

    public String getRespondentType(){ return respondentType;}
    public void setRespondentName(String respondentName) 
    {
        this.respondentName = respondentName;
    }

    public String getRespondentName() 
    {
        return respondentName;
    }
    public void setRespondentSex(String respondentSex) { this.respondentSex = respondentSex; }

    public String getRespondentSex() { return respondentSex; }
    public void setRespondentNation(String respondentNation) {this.respondentNation = respondentNation;}

    public String getRespondentNation() {return respondentNation;}
    public void setRespondentBirthday(String respondentBirthday) {this.respondentBirthday = respondentBirthday;}

    public String getRespondentBirthday() {return respondentBirthday;}
    public void setRespondentNative(String respondentNation) {this.respondentNation = respondentNation;}

    public String getRespondentNative() {return respondentNation;}
    public void setRespondentEdution(String respondentEdution) {this.respondentEdution = respondentEdution;}

    public String getRespondentEdution() {return respondentEdution;}
    public void setRespondentJob(String respondentJob) {this.respondentJob = respondentJob;}

    public String getRespondentJob() {return respondentJob;}
    public void setRespondentCode(String respondentCode) {this.respondentCode = respondentCode;}

    public String getRespondentCode() {return respondentCode;}
    public void setRespondentLegal(String respondentLegal) {this.respondentLegal = respondentLegal;}

    public String getRespondentLegal() {return respondentLegal;}
    public void respondentPhone(String respondentPhone) { this.respondentPhone = respondentPhone; }

    public String getRespondentPhone() { return respondentPhone; }
    public void setRespondentCardtype(String respondentCardtype) 
    {
        this.respondentCardtype = respondentCardtype;
    }

    public String getRespondentCardtype() 
    {
        return respondentCardtype;
    }
    public void setRespondentId(String respondentId) 
    {
        this.respondentId = respondentId;
    }

    public String getRespondentId() 
    {
        return respondentId;
    }
    public void setRespondentAddress(String respondentAddress) 
    {
        this.respondentAddress = respondentAddress;
    }

    public String getRespondentAddress() 
    {
        return respondentAddress;
    }
    public void setRespondentIdcard1(String respondentIdcard1) 
    {
        this.respondentIdcard1 = respondentIdcard1;
    }

    public String getRespondentIdcard1() 
    {
        return respondentIdcard1;
    }
    public void setRespondentIdcard2(String respondentIdcard2) 
    {
        this.respondentIdcard2 = respondentIdcard2;
    }

    public String getRespondentIdcard2() 
    {
        return respondentIdcard2;
    }
    public void setStatus(String status) 
    {
        this.status = status;
    }

    public String getStatus() 
    {
        return status;
    }
    public void setMediationFile(String mediationFile) 
    {
        this.mediationFile = mediationFile;
    }

    public String getMediationFile() 
    {
        return mediationFile;
    }
    public void setJudicialFile(String judicialFile) 
    {
        this.judicialFile = judicialFile;
    }

    public String getJudicialFile() 
    {
        return judicialFile;
    }
    public void setCourtReceipt(String courtReceipt) 
    {
        this.courtReceipt = courtReceipt;
    }

    public String getCourtReceipt() 
    {
        return courtReceipt;
    }

    public void setUserName(String userName)
    {
        this.userName = userName;
    }

    public String getUserName()
    {
        return userName;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("judicialId", getJudicialId())
            .append("judicialTitle", getJudicialTitle())
            .append("applicantName", getApplicantName())
            .append( "applicantSex", getApplicantSex())
            .append("applicantCardtype", getApplicantCardtype())
            .append("applicantId", getApplicantId())
            .append( "applicantPhone", getApplicantPhone())
            .append("applicantAddress", getApplicantAddress())
            .append("applicantIdcard1", getApplicantIdcard1())
            .append("applicantIdcard2", getApplicantIdcard2())
            .append("respondentName", getRespondentName())
            .append("respondentSex", getRespondentSex())
            .append("respondentCardtype", getRespondentCardtype())
            .append("respondentId", getRespondentId())
            .append("respondentPhone", getRespondentPhone())
            .append("respondentAddress", getRespondentAddress())
            .append("respondentIdcard1", getRespondentIdcard1())
            .append("respondentIdcard2", getRespondentIdcard2())
            .append("status", getStatus())
            .append("remark", getRemark())
            .append("mediationFile", getMediationFile())
            .append("judicialFile", getJudicialFile())
            .append("courtReceipt", getCourtReceipt())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
