/*
 * Decompiled with CFR 0.152.
 */
package com.dstz.cloud.bpm.client.dto;

import java.io.Serializable;

public class BpmGetOpinionDTO
implements Serializable {
    private static final long serialVersionUID = -7790609400376770265L;
    private String instanceId;
    private String taskId;
    private Boolean isManager;

    public String getInstanceId() {
        return this.instanceId;
    }

    public void setInstanceId(String instanceId) {
        this.instanceId = instanceId;
    }

    public String getTaskId() {
        return this.taskId;
    }

    public void setTaskId(String taskId) {
        this.taskId = taskId;
    }

    public Boolean getManager() {
        return this.isManager;
    }

    public void setManager(Boolean manager) {
        this.isManager = manager;
    }

    public String toString() {
        return "BpmGetOpinionDTO{instanceId='" + this.instanceId + '\'' + ", taskId='" + this.taskId + '\'' + ", isManager=" + this.isManager + '}';
    }
}

