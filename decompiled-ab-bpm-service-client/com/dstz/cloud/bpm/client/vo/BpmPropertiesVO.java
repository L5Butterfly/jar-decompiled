/*
 * Decompiled with CFR 0.152.
 */
package com.dstz.cloud.bpm.client.vo;

import java.io.Serializable;

public class BpmPropertiesVO
implements Serializable {
    private static final long serialVersionUID = 8583409265558861103L;
    protected String emptyUserStrategy;
    protected Boolean requiredOpinion;
    protected Boolean allowRecall;
    protected Boolean allowRevoke;
    protected Boolean isUrgencyTask;
    protected Boolean custTaskTimeLimit;
    protected Integer taskTimeLimit;
    protected Boolean allowFreeBack;
    protected String backModel;
    protected String backUserModel;

    public String getEmptyUserStrategy() {
        return this.emptyUserStrategy;
    }

    public void setEmptyUserStrategy(String emptyUserStrategy) {
        this.emptyUserStrategy = emptyUserStrategy;
    }

    public Boolean getRequiredOpinion() {
        return this.requiredOpinion;
    }

    public void setRequiredOpinion(Boolean requiredOpinion) {
        this.requiredOpinion = requiredOpinion;
    }

    public Boolean getAllowRecall() {
        return this.allowRecall;
    }

    public void setAllowRecall(Boolean allowRecall) {
        this.allowRecall = allowRecall;
    }

    public Boolean getAllowRevoke() {
        return this.allowRevoke;
    }

    public void setAllowRevoke(Boolean allowRevoke) {
        this.allowRevoke = allowRevoke;
    }

    public Boolean getUrgencyTask() {
        return this.isUrgencyTask;
    }

    public void setUrgencyTask(Boolean urgencyTask) {
        this.isUrgencyTask = urgencyTask;
    }

    public Boolean getCustTaskTimeLimit() {
        return this.custTaskTimeLimit;
    }

    public void setCustTaskTimeLimit(Boolean custTaskTimeLimit) {
        this.custTaskTimeLimit = custTaskTimeLimit;
    }

    public Integer getTaskTimeLimit() {
        return this.taskTimeLimit;
    }

    public void setTaskTimeLimit(Integer taskTimeLimit) {
        this.taskTimeLimit = taskTimeLimit;
    }

    public Boolean getAllowFreeBack() {
        return this.allowFreeBack;
    }

    public void setAllowFreeBack(Boolean allowFreeBack) {
        this.allowFreeBack = allowFreeBack;
    }

    public String getBackModel() {
        return this.backModel;
    }

    public void setBackModel(String backModel) {
        this.backModel = backModel;
    }

    public String getBackUserModel() {
        return this.backUserModel;
    }

    public void setBackUserModel(String backUserModel) {
        this.backUserModel = backUserModel;
    }

    public String toString() {
        return "BpmPropertiesVO{emptyUserStrategy='" + this.emptyUserStrategy + '\'' + ", requiredOpinion=" + this.requiredOpinion + ", allowRecall=" + this.allowRecall + ", allowRevoke=" + this.allowRevoke + ", isUrgencyTask=" + this.isUrgencyTask + ", custTaskTimeLimit=" + this.custTaskTimeLimit + ", taskTimeLimit=" + this.taskTimeLimit + ", allowFreeBack=" + this.allowFreeBack + ", backModel='" + this.backModel + '\'' + ", backUserModel='" + this.backUserModel + '\'' + '}';
    }
}

