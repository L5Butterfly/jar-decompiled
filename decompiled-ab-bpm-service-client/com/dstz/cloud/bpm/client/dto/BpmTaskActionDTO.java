/*
 * Decompiled with CFR 0.152.
 */
package com.dstz.cloud.bpm.client.dto;

import com.dstz.cloud.bpm.client.dto.BpmBaseActionDTO;

public class BpmTaskActionDTO
extends BpmBaseActionDTO {
    private static final long serialVersionUID = 4306599534179258252L;
    private String taskId;

    public String getTaskId() {
        return this.taskId;
    }

    public void setTaskId(String taskId) {
        this.taskId = taskId;
    }
}

