package com.ruoyi.system.domain;

import jdk.nashorn.internal.objects.annotations.Getter;
import jdk.nashorn.internal.objects.annotations.Setter;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.util.Date;

/**
 * APP版本管理
 * 
 * @author ruoyi
 */

public class Version {

    private String name;
    private String version;
    private String downloadurl;

    private Date createTime;

    public void setDownloadurl(String downloadurl) {
        this.downloadurl = downloadurl;
    }

    public Date getCreateTime() {
        return createTime;
    }

    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getVersion() {
        return version;
    }

    public void setVersion(String version) {
        this.version = version;
    }

    public String getDownloadurl() {
        return downloadurl;
    }

    public void setDownload(String downloadurl) {
        this.downloadurl = downloadurl;
    }
}
