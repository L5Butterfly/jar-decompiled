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

public class BpmTaskOpinionVO
implements Serializable {
    private static final long serialVersionUID = 4266431641603644405L;
    private String id;
    private String instId;
    private String actExecutionId;
    private String taskId;
    private String taskDefKey;
    private String taskType;
    private String taskName;
    private String assignInfo;
    private String approver;
    private String approverOrgId;
    private String approverName;
    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss")
    private Date approveTime;
    private String opinion;
    private String status;
    private String statusValue;
    private String statusLabelCss;
    private String trace;
    private String parentTaskId;
    private String attachment;
    private Long durationMs;
    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss")
    private Date dueTime;
    private String createBy;
    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss")
    private Date createTime;

    public String getId() {
        return this.id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getInstId() {
        return this.instId;
    }

    public void setInstId(String instId) {
        this.instId = instId;
    }

    public String getActExecutionId() {
        return this.actExecutionId;
    }

    public void setActExecutionId(String actExecutionId) {
        this.actExecutionId = actExecutionId;
    }

    public String getTaskId() {
        return this.taskId;
    }

    public void setTaskId(String taskId) {
        this.taskId = taskId;
    }

    public String getTaskDefKey() {
        return this.taskDefKey;
    }

    public void setTaskDefKey(String taskDefKey) {
        this.taskDefKey = taskDefKey;
    }

    public String getTaskType() {
        return this.taskType;
    }

    public void setTaskType(String taskType) {
        this.taskType = taskType;
    }

    public String getTaskName() {
        return this.taskName;
    }

    public void setTaskName(String taskName) {
        this.taskName = taskName;
    }

    public String getAssignInfo() {
        return this.assignInfo;
    }

    public void setAssignInfo(String assignInfo) {
        this.assignInfo = assignInfo;
    }

    public String getApprover() {
        return this.approver;
    }

    public void setApprover(String approver) {
        this.approver = approver;
    }

    public String getApproverOrgId() {
        return this.approverOrgId;
    }

    public void setApproverOrgId(String approverOrgId) {
        this.approverOrgId = approverOrgId;
    }

    public String getApproverName() {
        return this.approverName;
    }

    public void setApproverName(String approverName) {
        this.approverName = approverName;
    }

    public Date getApproveTime() {
        return this.approveTime;
    }

    public void setApproveTime(Date approveTime) {
        this.approveTime = approveTime;
    }

    public String getOpinion() {
        return this.opinion;
    }

    public void setOpinion(String opinion) {
        this.opinion = opinion;
    }

    public String getStatus() {
        return this.status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getStatusValue() {
        return this.statusValue;
    }

    public void setStatusValue(String statusValue) {
        this.statusValue = statusValue;
    }

    public String getStatusLabelCss() {
        return this.statusLabelCss;
    }

    public void setStatusLabelCss(String statusLabelCss) {
        this.statusLabelCss = statusLabelCss;
    }

    public String getTrace() {
        return this.trace;
    }

    public void setTrace(String trace) {
        this.trace = trace;
    }

    public String getParentTaskId() {
        return this.parentTaskId;
    }

    public void setParentTaskId(String parentTaskId) {
        this.parentTaskId = parentTaskId;
    }

    public String getAttachment() {
        return this.attachment;
    }

    public void setAttachment(String attachment) {
        this.attachment = attachment;
    }

    public Long getDurationMs() {
        return this.durationMs;
    }

    public void setDurationMs(Long durationMs) {
        this.durationMs = durationMs;
    }

    public Date getDueTime() {
        return this.dueTime;
    }

    public void setDueTime(Date dueTime) {
        this.dueTime = dueTime;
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

    public String toString() {
        return "BpmTaskOpinionVO{id='" + this.id + '\'' + ", instId='" + this.instId + '\'' + ", actExecutionId='" + this.actExecutionId + '\'' + ", taskId='" + this.taskId + '\'' + ", taskDefKey='" + this.taskDefKey + '\'' + ", taskType='" + this.taskType + '\'' + ", taskName='" + this.taskName + '\'' + ", assignInfo='" + this.assignInfo + '\'' + ", approver='" + this.approver + '\'' + ", approverOrgId='" + this.approverOrgId + '\'' + ", approverName='" + this.approverName + '\'' + ", approveTime=" + this.approveTime + ", opinion='" + this.opinion + '\'' + ", status='" + this.status + '\'' + ", statusValue='" + this.statusValue + '\'' + ", statusLabelCss='" + this.statusLabelCss + '\'' + ", trace='" + this.trace + '\'' + ", parentTaskId='" + this.parentTaskId + '\'' + ", attachment='" + this.attachment + '\'' + ", durationMs=" + this.durationMs + ", dueTime=" + this.dueTime + ", createBy='" + this.createBy + '\'' + ", createTime=" + this.createTime + '}';
    }
}

