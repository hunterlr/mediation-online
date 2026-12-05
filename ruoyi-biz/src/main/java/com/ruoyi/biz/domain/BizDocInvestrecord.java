package com.ruoyi.biz.domain;

import com.ruoyi.common.core.domain.BaseEntity;
import lombok.Data;
import org.springframework.data.annotation.Transient;

import java.util.List;

@Data
public class BizDocInvestrecord extends BaseEntity {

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
     * 调查人
     */
    private String investigator;

    /**
     * 记录人
     */
    private String inputor;

    /**
     * 参加人
     */
    private String partors;

    /**
     * 被调查人
     */
    private String respondentor;

    /**
     * 调查记录
     */
    private String contents;

    /**
     * 被调查人签名
     */
    private String responsign;

    /**
     * 被调查人指纹
     */
    private String responfinger;

    /**
     * 被调查人签字日期
     */
    private String respondate;


    @Transient
    private List<BizQianmings> qmlist;

    public String getResponsign() {return responsign;}
    public void setResponsign(String responsign) {this.responsign = responsign;}

}
