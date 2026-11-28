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

public class BpmTaskVO
implements Serializable {
    private static final long serialVersionUID = -8562861689215641156L;
    private String id;
    private String name;
    private String nodeKey;
    private String title;
    private String instId;
    private String actTaskId;
    private String actExecutionId;
    private String defId;
    private String statusArr;
    private Integer suspensionState;
    private String assigneeNames;
    private Integer priority;
    private Integer supportMobile;
    private String backNode;
    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss")
    private Date dueTime;
    private String taskType;
    private String taskTypeValue;
    private String parentId;
    private String typeCode;
    private String createBy;
    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss")
    private Date createTime;
    private String createOrgId;
    private String updater;
    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss")
    private Date updateTime;
    private String updateBy;
    private Long durMs;
    private Boolean isDue;
    private String status;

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

    public String getNodeKey() {
        return this.nodeKey;
    }

    public void setNodeKey(String nodeKey) {
        this.nodeKey = nodeKey;
    }

    public String getTitle() {
        return this.title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getInstId() {
        return this.instId;
    }

    public void setInstId(String instId) {
        this.instId = instId;
    }

    public String getActTaskId() {
        return this.actTaskId;
    }

    public void setActTaskId(String actTaskId) {
        this.actTaskId = actTaskId;
    }

    public String getActExecutionId() {
        return this.actExecutionId;
    }

    public void setActExecutionId(String actExecutionId) {
        this.actExecutionId = actExecutionId;
    }

    public String getDefId() {
        return this.defId;
    }

    public void setDefId(String defId) {
        this.defId = defId;
    }

    public String getStatusArr() {
        return this.statusArr;
    }

    public void setStatusArr(String statusArr) {
        this.statusArr = statusArr;
    }

    public Integer getSuspensionState() {
        return this.suspensionState;
    }

    public void setSuspensionState(Integer suspensionState) {
        this.suspensionState = suspensionState;
    }

    public String getAssigneeNames() {
        return this.assigneeNames;
    }

    public void setAssigneeNames(String assigneeNames) {
        this.assigneeNames = assigneeNames;
    }

    public Integer getPriority() {
        return this.priority;
    }

    public void setPriority(Integer priority) {
        this.priority = priority;
    }

    public Integer getSupportMobile() {
        return this.supportMobile;
    }

    public void setSupportMobile(Integer supportMobile) {
        this.supportMobile = supportMobile;
    }

    public String getBackNode() {
        return this.backNode;
    }

    public void setBackNode(String backNode) {
        this.backNode = backNode;
    }

    public Date getDueTime() {
        return this.dueTime;
    }

    public void setDueTime(Date dueTime) {
        this.dueTime = dueTime;
    }

    public String getTaskType() {
        return this.taskType;
    }

    public void setTaskType(String taskType) {
        this.taskType = taskType;
    }

    public String getTaskTypeValue() {
        return this.taskTypeValue;
    }

    public void setTaskTypeValue(String taskTypeValue) {
        this.taskTypeValue = taskTypeValue;
    }

    public String getParentId() {
        return this.parentId;
    }

    public void setParentId(String parentId) {
        this.parentId = parentId;
    }

    public String getTypeCode() {
        return this.typeCode;
    }

    public void setTypeCode(String typeCode) {
        this.typeCode = typeCode;
    }

    public String getCreateBy() {
        return this.createBy;
    }

    public void setCreateBy(String createBy) {
        this.createBy = createBy;
    }

    public Date getCreateTime() {
        return this.createTime;
    }

    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }

    public String getCreateOrgId() {
        return this.createOrgId;
    }

    public void setCreateOrgId(String createOrgId) {
        this.createOrgId = createOrgId;
    }

    public String getUpdater() {
        return this.updater;
    }

    public void setUpdater(String updater) {
        this.updater = updater;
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

    public Long getDurMs() {
        return this.durMs;
    }

    public void setDurMs(Long durMs) {
        this.durMs = durMs;
    }

    public Boolean getIsDue() {
        return this.isDue;
    }

    public void setIsDue(Boolean isDue) {
        this.isDue = isDue;
    }

    public String getStatus() {
        return this.status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String toString() {
        return "BpmTaskVO{id='" + this.id + '\'' + ", name='" + this.name + '\'' + ", nodeKey='" + this.nodeKey + '\'' + ", title='" + this.title + '\'' + ", instId='" + this.instId + '\'' + ", actTaskId='" + this.actTaskId + '\'' + ", actExecutionId='" + this.actExecutionId + '\'' + ", defId='" + this.defId + '\'' + ", statusArr='" + this.statusArr + '\'' + ", suspensionState=" + this.suspensionState + ", assigneeNames='" + this.assigneeNames + '\'' + ", priority=" + this.priority + ", supportMobile=" + this.supportMobile + ", backNode='" + this.backNode + '\'' + ", dueTime=" + this.dueTime + ", taskType='" + this.taskType + '\'' + ", taskTypeValue='" + this.taskTypeValue + '\'' + ", parentId='" + this.parentId + '\'' + ", typeCode='" + this.typeCode + '\'' + ", createBy='" + this.createBy + '\'' + ", createTime=" + this.createTime + ", createOrgId='" + this.createOrgId + '\'' + ", updater='" + this.updater + '\'' + ", updateTime=" + this.updateTime + ", updateBy='" + this.updateBy + '\'' + ", durMs=" + this.durMs + ", isDue=" + this.isDue + ", status='" + this.status + '\'' + '}';
    }
}

