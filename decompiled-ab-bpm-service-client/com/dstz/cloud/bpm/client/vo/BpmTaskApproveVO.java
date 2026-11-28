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

public class BpmTaskApproveVO
implements Serializable {
    private static final long serialVersionUID = -2253386230416396487L;
    private String id;
    private String instId;
    private String nodeName;
    private String nodeKey;
    private Date approveTime;
    private String approveStatus;
    private String approveStatusValue;
    private String approveStatusLabelCss;
    private String title;
    private String defName;
    private String status;
    private String statusDesc;
    private String statusCss;
    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss")
    private Date endTime;
    private Long durationMs;
    private String typeCode;
    private String actInstId;
    private String createBy;
    private String creator;
    private String updator;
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

    public String getNodeName() {
        return this.nodeName;
    }

    public void setNodeName(String nodeName) {
        this.nodeName = nodeName;
    }

    public String getNodeKey() {
        return this.nodeKey;
    }

    public void setNodeKey(String nodeKey) {
        this.nodeKey = nodeKey;
    }

    public Date getApproveTime() {
        return this.approveTime;
    }

    public void setApproveTime(Date approveTime) {
        this.approveTime = approveTime;
    }

    public String getApproveStatus() {
        return this.approveStatus;
    }

    public void setApproveStatus(String approveStatus) {
        this.approveStatus = approveStatus;
    }

    public String getApproveStatusValue() {
        return this.approveStatusValue;
    }

    public void setApproveStatusValue(String approveStatusValue) {
        this.approveStatusValue = approveStatusValue;
    }

    public String getApproveStatusLabelCss() {
        return this.approveStatusLabelCss;
    }

    public void setApproveStatusLabelCss(String approveStatusLabelCss) {
        this.approveStatusLabelCss = approveStatusLabelCss;
    }

    public String getTitle() {
        return this.title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDefName() {
        return this.defName;
    }

    public void setDefName(String defName) {
        this.defName = defName;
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

    public String getStatusCss() {
        return this.statusCss;
    }

    public void setStatusCss(String statusCss) {
        this.statusCss = statusCss;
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

    public String getTypeCode() {
        return this.typeCode;
    }

    public void setTypeCode(String typeCode) {
        this.typeCode = typeCode;
    }

    public String getActInstId() {
        return this.actInstId;
    }

    public void setActInstId(String actInstId) {
        this.actInstId = actInstId;
    }

    public String getCreateBy() {
        return this.createBy;
    }

    public void setCreateBy(String createBy) {
        this.createBy = createBy;
    }

    public String getCreator() {
        return this.creator;
    }

    public void setCreator(String creator) {
        this.creator = creator;
    }

    public String getUpdator() {
        return this.updator;
    }

    public void setUpdator(String updator) {
        this.updator = updator;
    }

    public Date getCreateTime() {
        return this.createTime;
    }

    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }

    public String toString() {
        return "BpmTaskApproveVO{id='" + this.id + '\'' + ", instId='" + this.instId + '\'' + ", nodeName='" + this.nodeName + '\'' + ", nodeKey='" + this.nodeKey + '\'' + ", approveTime=" + this.approveTime + ", approveStatus='" + this.approveStatus + '\'' + ", approveStatusValue='" + this.approveStatusValue + '\'' + ", approveStatusLabelCss='" + this.approveStatusLabelCss + '\'' + ", title='" + this.title + '\'' + ", defName='" + this.defName + '\'' + ", status='" + this.status + '\'' + ", statusDesc='" + this.statusDesc + '\'' + ", statusCss='" + this.statusCss + '\'' + ", endTime=" + this.endTime + ", durationMs=" + this.durationMs + ", typeCode='" + this.typeCode + '\'' + ", actInstId='" + this.actInstId + '\'' + ", createBy='" + this.createBy + '\'' + ", creator='" + this.creator + '\'' + ", updator='" + this.updator + '\'' + ", createTime=" + this.createTime + '}';
    }
}

