/*
 * Decompiled with CFR 0.152.
 */
package com.dstz.cloud.bpm.client.dto;

import java.io.Serializable;

public class GetBpmInstanceDataDTO
implements Serializable {
    private static final long serialVersionUID = -6968764463158522546L;
    private String id;
    private String type;
    private Boolean readonly;
    private String formClient;
    private String defId;
    private String nodeKey;
    private String defKey;
    private String carbonId;

    public String getId() {
        return this.id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getType() {
        return this.type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public Boolean getReadonly() {
        return this.readonly;
    }

    public void setReadonly(Boolean readonly) {
        this.readonly = readonly;
    }

    public String getFormClient() {
        return this.formClient;
    }

    public void setFormClient(String formClient) {
        this.formClient = formClient;
    }

    public String getDefId() {
        return this.defId;
    }

    public void setDefId(String defId) {
        this.defId = defId;
    }

    public String getNodeKey() {
        return this.nodeKey;
    }

    public void setNodeKey(String nodeKey) {
        this.nodeKey = nodeKey;
    }

    public String getDefKey() {
        return this.defKey;
    }

    public void setDefKey(String defKey) {
        this.defKey = defKey;
    }

    public String getCarbonId() {
        return this.carbonId;
    }

    public void setCarbonId(String carbonId) {
        this.carbonId = carbonId;
    }

    public String toString() {
        return "GetBpmInstanceDataDTO{id='" + this.id + '\'' + ", type='" + this.type + '\'' + ", readonly=" + this.readonly + ", formClient='" + this.formClient + '\'' + ", defId='" + this.defId + '\'' + ", nodeKey='" + this.nodeKey + '\'' + ", defKey='" + this.defKey + '\'' + ", carbonId='" + this.carbonId + '\'' + '}';
    }
}

