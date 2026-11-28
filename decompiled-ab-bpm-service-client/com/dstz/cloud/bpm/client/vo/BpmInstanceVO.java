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

public class BpmInstanceVO
implements Serializable {
    private static final long serialVersionUID = -1428594085351468164L;
    private String id;
    private String title;
    private String defId;
    private String actInstId;
    private String parentId;
    private String defKey;
    private String bizId;
    private String status;
    private String statusDesc;
    private Long durationMs;
    private Integer supportMobile;
    private Integer suspensionState;
    private String superTaskDefKey;
    private String callingConvention;
    private String typeCode;
    private String summary;
    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss")
    private Date createTime;
    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss")
    private Date endTime;
    private String creator;
    private String createBy;
    private String createOrgId;
    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss")
    private Date updateTime;
    private String updater;
    private String updateBy;

    public String getId() {
        return this.id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getTitle() {
        return this.title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDefId() {
        return this.defId;
    }

    public void setDefId(String defId) {
        this.defId = defId;
    }

    public String getActInstId() {
        return this.actInstId;
    }

    public void setActInstId(String actInstId) {
        this.actInstId = actInstId;
    }

    public String getParentId() {
        return this.parentId;
    }

    public void setParentId(String parentId) {
        this.parentId = parentId;
    }

    public String getDefKey() {
        return this.defKey;
    }

    public void setDefKey(String defKey) {
        this.defKey = defKey;
    }

    public String getBizId() {
        return this.bizId;
    }

    public void setBizId(String bizId) {
        this.bizId = bizId;
    }

    public String getStatus() {
        return this.status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getStatusDesc() {
        return this.statusDesc;
    }

    public void setStatusDesc(String statusDesc) {
        this.statusDesc = statusDesc;
    }

    public Long getDurationMs() {
        return this.durationMs;
    }

    public void setDurationMs(Long durationMs) {
        this.durationMs = durationMs;
    }

    public Integer getSupportMobile() {
        return this.supportMobile;
    }

    public void setSupportMobile(Integer supportMobile) {
        this.supportMobile = supportMobile;
    }

    public Integer getSuspensionState() {
        return this.suspensionState;
    }

    public void setSuspensionState(Integer suspensionState) {
        this.suspensionState = suspensionState;
    }

    public String getSuperTaskDefKey() {
        return this.superTaskDefKey;
    }

    public void setSuperTaskDefKey(String superTaskDefKey) {
        this.superTaskDefKey = superTaskDefKey;
    }

    public String getCallingConvention() {
        return this.callingConvention;
    }

    public void setCallingConvention(String callingConvention) {
        this.callingConvention = callingConvention;
    }

    public String getTypeCode() {
        return this.typeCode;
    }

    public void setTypeCode(String typeCode) {
        this.typeCode = typeCode;
    }

    public String getSummary() {
        return this.summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public Date getCreateTime() {
        return this.createTime;
    }

    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }

    public Date getEndTime() {
        return this.endTime;
    }

    public void setEndTime(Date endTime) {
        this.endTime = endTime;
    }

    public String getCreator() {
        return this.creator;
    }

    public void setCreator(String creator) {
        this.creator = creator;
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

    public String toString() {
        return "BpmInstanceVO{id='" + this.id + '\'' + ", title='" + this.title + '\'' + ", defId='" + this.defId + '\'' + ", actInstId='" + this.actInstId + '\'' + ", parentId='" + this.parentId + '\'' + ", defKey='" + this.defKey + '\'' + ", bizId='" + this.bizId + '\'' + ", status='" + this.status + '\'' + ", statusDesc='" + this.statusDesc + '\'' + ", durationMs=" + this.durationMs + ", supportMobile=" + this.supportMobile + ", suspensionState=" + this.suspensionState + ", superTaskDefKey='" + this.superTaskDefKey + '\'' + ", callingConvention='" + this.callingConvention + '\'' + ", typeCode='" + this.typeCode + '\'' + ", summary='" + this.summary + '\'' + ", createTime=" + this.createTime + ", endTime=" + this.endTime + ", creator='" + this.creator + '\'' + ", createBy='" + this.createBy + '\'' + ", createOrgId='" + this.createOrgId + '\'' + ", updateTime=" + this.updateTime + ", updater='" + this.updater + '\'' + ", updateBy='" + this.updateBy + '\'' + '}';
    }
}

