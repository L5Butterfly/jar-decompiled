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

public class BpmInstanceBizVO
implements Serializable {
    private static final long serialVersionUID = -2419652723546965572L;
    protected String id;
    protected String title;
    protected String defId;
    private String defKey;
    private String defName;
    private String bizId;
    private String status;
    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss")
    private Date endTime;
    private Long durationMs;
    private String creator;
    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss")
    private Date createTime;
    private String currentTaskNames;
    private String currentTaskAssignee;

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

    public String getDefKey() {
        return this.defKey;
    }

    public void setDefKey(String defKey) {
        this.defKey = defKey;
    }

    public String getDefName() {
        return this.defName;
    }

    public void setDefName(String defName) {
        this.defName = defName;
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

    public Date getEndTime() {
        return this.endTime;
    }

    public void setEndTime(Date endTime) {
        this.endTime = endTime;
    }

    public Long getDurationMs() {
        return this.durationMs;
    }

    public void setDurationMs(Long durationMs) {
        this.durationMs = durationMs;
    }

    public String getCreator() {
        return this.creator;
    }

    public void setCreator(String creator) {
        this.creator = creator;
    }

    public Date getCreateTime() {
        return this.createTime;
    }

    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }

    public String getCurrentTaskNames() {
        return this.currentTaskNames;
    }

    public void setCurrentTaskNames(String currentTaskNames) {
        this.currentTaskNames = currentTaskNames;
    }

    public String getCurrentTaskAssignee() {
        return this.currentTaskAssignee;
    }

    public void setCurrentTaskAssignee(String currentTaskAssignee) {
        this.currentTaskAssignee = currentTaskAssignee;
    }

    public String toString() {
        return "BpmInstanceBizVO{id='" + this.id + '\'' + ", title='" + this.title + '\'' + ", defId='" + this.defId + '\'' + ", defKey='" + this.defKey + '\'' + ", defName='" + this.defName + '\'' + ", bizId='" + this.bizId + '\'' + ", status='" + this.status + '\'' + ", endTime=" + this.endTime + ", durationMs=" + this.durationMs + ", creator='" + this.creator + '\'' + ", createTime=" + this.createTime + ", currentTaskNames='" + this.currentTaskNames + '\'' + ", currentTaskAssignee='" + this.currentTaskAssignee + '\'' + '}';
    }
}

