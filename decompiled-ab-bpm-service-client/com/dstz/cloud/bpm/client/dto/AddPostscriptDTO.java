/*
 * Decompiled with CFR 0.152.
 */
package com.dstz.cloud.bpm.client.dto;

import java.io.Serializable;

public class AddPostscriptDTO
implements Serializable {
    private static final long serialVersionUID = 8292728435497639365L;
    private String instId;
    private String opinion;
    private String taskDefKey;
    private String taskName;
    private String files;

    public String getInstId() {
        return this.instId;
    }

    public void setInstId(String instId) {
        this.instId = instId;
    }

    public String getOpinion() {
        return this.opinion;
    }

    public void setOpinion(String opinion) {
        this.opinion = opinion;
    }

    public String getTaskDefKey() {
        return this.taskDefKey;
    }

    public void setTaskDefKey(String taskDefKey) {
        this.taskDefKey = taskDefKey;
    }

    public String getTaskName() {
        return this.taskName;
    }

    public void setTaskName(String taskName) {
        this.taskName = taskName;
    }

    public String getFiles() {
        return this.files;
    }

    public void setFiles(String files) {
        this.files = files;
    }

    public String toString() {
        return "AddPostscriptDTO{instId='" + this.instId + '\'' + ", opinion='" + this.opinion + '\'' + ", taskDefKey='" + this.taskDefKey + '\'' + ", taskName='" + this.taskName + '\'' + ", files='" + this.files + '\'' + '}';
    }

    public static Builder newBuilder() {
        return new Builder();
    }

    public static final class Builder {
        private final AddPostscriptDTO addPostscriptDTO = new AddPostscriptDTO();

        private Builder() {
        }

        public Builder withInstId(String instId) {
            this.addPostscriptDTO.setInstId(instId);
            return this;
        }

        public Builder withOpinion(String opinion) {
            this.addPostscriptDTO.setOpinion(opinion);
            return this;
        }

        public Builder withTaskDefKey(String taskDefKey) {
            this.addPostscriptDTO.setTaskDefKey(taskDefKey);
            return this;
        }

        public Builder withTaskName(String taskName) {
            this.addPostscriptDTO.setTaskName(taskName);
            return this;
        }

        public Builder withFiles(String files) {
            this.addPostscriptDTO.setFiles(files);
            return this;
        }

        public AddPostscriptDTO build() {
            return this.addPostscriptDTO;
        }
    }
}

