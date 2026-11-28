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

public class BpmDefinitionVO
implements Serializable {
    private static final long serialVersionUID = 4807857791512832521L;
    private String id;
    private String name;
    private String key;
    private String desc;
    private String actDefId;
    private String actModelId;
    private String actDeployId;
    private String status;
    private Integer version;
    private Integer supportMobile;
    private Integer isMain;
    private String iconStyle;
    private Integer hidden;
    private Integer sn;
    private String typeCode;
    private String typeName;
    private String processEditor;
    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss")
    private Date createTime;
    private String createBy;
    private String createOrgId;
    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss")
    private Date updateTime;
    private String updater;
    private String updateBy;
    private Integer rev;

    public String getId() {
        return this.id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getKey() {
        return this.key;
    }

    public void setKey(String key) {
        this.key = key;
    }

    public String getDesc() {
        return this.desc;
    }

    public void setDesc(String desc) {
        this.desc = desc;
    }

    public String getActDefId() {
        return this.actDefId;
    }

    public void setActDefId(String actDefId) {
        this.actDefId = actDefId;
    }

    public String getActModelId() {
        return this.actModelId;
    }

    public void setActModelId(String actModelId) {
        this.actModelId = actModelId;
    }

    public String getActDeployId() {
        return this.actDeployId;
    }

    public void setActDeployId(String actDeployId) {
        this.actDeployId = actDeployId;
    }

    public String getStatus() {
        return this.status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Integer getVersion() {
        return this.version;
    }

    public void setVersion(Integer version) {
        this.version = version;
    }

    public Integer getSupportMobile() {
        return this.supportMobile;
    }

    public void setSupportMobile(Integer supportMobile) {
        this.supportMobile = supportMobile;
    }

    public Integer getIsMain() {
        return this.isMain;
    }

    public void setIsMain(Integer isMain) {
        this.isMain = isMain;
    }

    public String getIconStyle() {
        return this.iconStyle;
    }

    public void setIconStyle(String iconStyle) {
        this.iconStyle = iconStyle;
    }

    public Integer getHidden() {
        return this.hidden;
    }

    public void setHidden(Integer hidden) {
        this.hidden = hidden;
    }

    public Integer getSn() {
        return this.sn;
    }

    public void setSn(Integer sn) {
        this.sn = sn;
    }

    public String getTypeCode() {
        return this.typeCode;
    }

    public void setTypeCode(String typeCode) {
        this.typeCode = typeCode;
    }

    public String getTypeName() {
        return this.typeName;
    }

    public void setTypeName(String typeName) {
        this.typeName = typeName;
    }

    public String getProcessEditor() {
        return this.processEditor;
    }

    public void setProcessEditor(String processEditor) {
        this.processEditor = processEditor;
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

    public String getUpdater() {
        return this.updater;
    }

    public void setUpdater(String updater) {
        this.updater = updater;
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
        return "BpmDefinitionVO{id='" + this.id + '\'' + ", name='" + this.name + '\'' + ", key='" + this.key + '\'' + ", desc='" + this.desc + '\'' + ", actDefId='" + this.actDefId + '\'' + ", actModelId='" + this.actModelId + '\'' + ", actDeployId='" + this.actDeployId + '\'' + ", status='" + this.status + '\'' + ", version=" + this.version + ", supportMobile=" + this.supportMobile + ", isMain=" + this.isMain + ", iconStyle='" + this.iconStyle + '\'' + ", hidden=" + this.hidden + ", sn=" + this.sn + ", typeCode='" + this.typeCode + '\'' + ", typeName='" + this.typeName + '\'' + ", processEditor='" + this.processEditor + '\'' + ", createTime=" + this.createTime + ", createBy='" + this.createBy + '\'' + ", createOrgId='" + this.createOrgId + '\'' + ", updateTime=" + this.updateTime + ", updater='" + this.updater + '\'' + ", updateBy='" + this.updateBy + '\'' + ", rev=" + this.rev + '}';
    }
}

