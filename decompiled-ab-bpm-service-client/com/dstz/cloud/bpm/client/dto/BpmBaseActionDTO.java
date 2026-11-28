/*
 * Decompiled with CFR 0.152.
 */
package com.dstz.cloud.bpm.client.dto;

import com.dstz.cloud.bpm.client.common.SysIdentity;
import java.io.Serializable;
import java.util.List;
import java.util.Map;

public abstract class BpmBaseActionDTO
implements Serializable {
    private static final long serialVersionUID = 5995113443826118209L;
    protected String defId;
    protected String actionName;
    protected String bizId;
    protected Map<String, Object> data;
    protected String presetDestination;
    protected Map<String, Object> presetVariable;
    protected Map<String, List<SysIdentity>> identityMap;
    protected String opinion;
    protected Map<String, Object> extendConf;

    public String getDefId() {
        return this.defId;
    }

    public void setDefId(String defId) {
        this.defId = defId;
    }

    public String getActionName() {
        return this.actionName;
    }

    public void setActionName(String actionName) {
        this.actionName = actionName;
    }

    public String getBizId() {
        return this.bizId;
    }

    public void setBizId(String bizId) {
        this.bizId = bizId;
    }

    public Map<String, Object> getData() {
        return this.data;
    }

    public void setData(Map<String, Object> data) {
        this.data = data;
    }

    public String getPresetDestination() {
        return this.presetDestination;
    }

    public void setPresetDestination(String presetDestination) {
        this.presetDestination = presetDestination;
    }

    public Map<String, Object> getPresetVariable() {
        return this.presetVariable;
    }

    public void setPresetVariable(Map<String, Object> presetVariable) {
        this.presetVariable = presetVariable;
    }

    public Map<String, List<SysIdentity>> getIdentityMap() {
        return this.identityMap;
    }

    public void setIdentityMap(Map<String, List<SysIdentity>> identityMap) {
        this.identityMap = identityMap;
    }

    public String getOpinion() {
        return this.opinion;
    }

    public void setOpinion(String opinion) {
        this.opinion = opinion;
    }

    public Map<String, Object> getExtendConf() {
        return this.extendConf;
    }

    public void setExtendConf(Map<String, Object> extendConf) {
        this.extendConf = extendConf;
    }
}

