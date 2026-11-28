/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.annotation.JsonFormat
 */
package com.dstz.cloud.bpm.client.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.io.Serializable;
import java.util.Date;

public class BizFormVO
implements Serializable {
    private static final long serialVersionUID = -1157898192785886967L;
    private String id;
    private String type;
    private String code;
    private String name;
    private String typeCode;
    private String designCode;
    private String templateCode;
    private String boCode;
    private String boName;
    private String html;
    private String js;
    private String status;
    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss")
    private Date createTime;
    private String createBy;
    private String createOrgId;
    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss")
    private Date updateTime;
    private String updateBy;
    private Integer rev;

    public String getId() {
        return this.id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getType() {
        return this.type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getCode() {
        return this.code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getTypeCode() {
        return this.typeCode;
    }

    public void setTypeCode(String typeCode) {
        this.typeCode = typeCode;
    }

    public String getDesignCode() {
        return this.designCode;
    }

    public void setDesignCode(String designCode) {
        this.designCode = designCode;
    }

    public String getTemplateCode() {
        return this.templateCode;
    }

    public void setTemplateCode(String templateCode) {
        this.templateCode = templateCode;
    }

    public String getBoCode() {
        return this.boCode;
    }

    public void setBoCode(String boCode) {
        this.boCode = boCode;
    }

    public String getBoName() {
        return this.boName;
    }

    public void setBoName(String boName) {
        this.boName = boName;
    }

    public String getHtml() {
        return this.html;
    }

    public void setHtml(String html) {
        this.html = html;
    }

    public String getJs() {
        return this.js;
    }

    public void setJs(String js) {
        this.js = js;
    }

    public String getStatus() {
        return this.status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Date getCreateTime() {
        return this.createTime;
    }

    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }

    public String getCreateBy() {
        return this.createBy;
    }

    public void setCreateBy(String createBy) {
        this.createBy = createBy;
    }

    public String getCreateOrgId() {
        return this.createOrgId;
    }

    public void setCreateOrgId(String createOrgId) {
        this.createOrgId = createOrgId;
    }

    public Date getUpdateTime() {
        return this.updateTime;
    }

    public void setUpdateTime(Date updateTime) {
        this.updateTime = updateTime;
    }

    public String getUpdateBy() {
        return this.updateBy;
    }

    public void setUpdateBy(String updateBy) {
        this.updateBy = updateBy;
    }

    public Integer getRev() {
        return this.rev;
    }

    public void setRev(Integer rev) {
        this.rev = rev;
    }

    public String toString() {
        return "BizFormVO{id='" + this.id + '\'' + ", type='" + this.type + '\'' + ", code='" + this.code + '\'' + ", name='" + this.name + '\'' + ", typeCode='" + this.typeCode + '\'' + ", designCode='" + this.designCode + '\'' + ", templateCode='" + this.templateCode + '\'' + ", boCode='" + this.boCode + '\'' + ", boName='" + this.boName + '\'' + ", html='" + this.html + '\'' + ", js='" + this.js + '\'' + ", status='" + this.status + '\'' + ", createTime=" + this.createTime + ", createBy='" + this.createBy + '\'' + ", createOrgId='" + this.createOrgId + '\'' + ", updateTime=" + this.updateTime + ", updateBy='" + this.updateBy + '\'' + ", rev=" + this.rev + '}';
    }
}

