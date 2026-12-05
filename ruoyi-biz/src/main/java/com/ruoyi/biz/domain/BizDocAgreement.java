package com.ruoyi.biz.domain;

import com.ruoyi.common.core.domain.BaseEntity;
import lombok.Data;
import org.springframework.data.annotation.Transient;

import java.util.List;

@Data
public class BizDocAgreement extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private String id;

    /**
     * 案件ID
     */
    private String caseid;

    /**
     * 编号楚楚×人调（2021）01号
     */
    private String sno;

    /**
     * 纠纷简介
     */
    private String introduction;

    /**
     * 协议内容
     */
    private String agreement;

    /**
     * 当事人签名
     */
    private String partersign;

    /**
     * 当事人指纹
     */
    private String parterfinger;

    /**
     * 调解员签名
     */
    private String mediatersign;

    /**
     * 调解员指纹
     */
    private String mediaterfinger;

    /**
     * 记录人签名
     */
    private String inputorsign;

    /**
     * 记录人指纹
     */
    private String inputorfinger;

    /**
     * 协议日期
     */
    private String agreedate;

    @Transient
    private List<BizQianmings> qmlist;

    public String getPartersign() {return partersign;}
    public void setPartersign(String partersign) {this.partersign = partersign;}

    public String getMediatersign() {return mediatersign;}
    public void setMediatersign(String mediatersign) {this.mediatersign = mediatersign;}

    public String getInputorsign() {return inputorsign;}
    public void setInputorsign(String inputorsign) {this.inputorsign = inputorsign;}
}
