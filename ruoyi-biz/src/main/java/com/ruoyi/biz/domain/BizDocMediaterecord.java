package com.ruoyi.biz.domain;

import com.ruoyi.common.core.domain.BaseEntity;
import lombok.Data;
import org.springframework.data.annotation.Transient;

import java.util.List;

@Data
public class BizDocMediaterecord extends BaseEntity {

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
     * 时间
     */
    private String dtime;

    /**
     * 地点
     */
    private String address;

    /**
     * 当事人基本信息
     */
    private String parter;

    /**
     * 调解员姓名
     */
    private String mediater;

    /**
     * 记录人姓名
     */
    private String inputor;

    /**
     * 参加人
     */
    private String partors;

    /**
     * 调解记录
     */
    private String contents;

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
     * 调解日期
     */
    private String mediatedate;

    @Transient
    private List<BizQianmings> qmlist;

    public String getPartersign() {return this.partersign;}
    public void setPartersign(String partersign) {this.partersign = partersign;}

    public String getMediatersign() {return mediatersign;}
    public void setMediatersign(String mediatersign) {this.mediatersign = mediatersign;}

    public String getInputorsign() {return inputorsign;}
    public void setInputorsign(String inputorsign) {this.inputorsign = inputorsign;}
}
