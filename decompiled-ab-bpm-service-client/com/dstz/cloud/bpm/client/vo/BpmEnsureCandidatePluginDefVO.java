/*
 * Decompiled with CFR 0.152.
 */
package com.dstz.cloud.bpm.client.vo;

import java.io.Serializable;
import java.util.List;

public class BpmEnsureCandidatePluginDefVO
implements Serializable {
    private static final long serialVersionUID = 2056876681445994396L;
    private Boolean enable;
    private Boolean emptyNodeSettingUser;
    private Boolean isTimelyCalGateWay;
    private Boolean skiptBeforMyTask;
    private List<String> noSkiptNodes;
    private Boolean canSetUserNodes;

    public Boolean getEnable() {
        return this.enable;
    }

    public void setEnable(Boolean enable) {
        this.enable = enable;
    }

    public Boolean getEmptyNodeSettingUser() {
        return this.emptyNodeSettingUser;
    }

    public void setEmptyNodeSettingUser(Boolean emptyNodeSettingUser) {
        this.emptyNodeSettingUser = emptyNodeSettingUser;
    }

    public Boolean getTimelyCalGateWay() {
        return this.isTimelyCalGateWay;
    }

    public void setTimelyCalGateWay(Boolean timelyCalGateWay) {
        this.isTimelyCalGateWay = timelyCalGateWay;
    }

    public Boolean getSkiptBeforMyTask() {
        return this.skiptBeforMyTask;
    }

    public void setSkiptBeforMyTask(Boolean skiptBeforMyTask) {
        this.skiptBeforMyTask = skiptBeforMyTask;
    }

    public List<String> getNoSkiptNodes() {
        return this.noSkiptNodes;
    }

    public void setNoSkiptNodes(List<String> noSkiptNodes) {
        this.noSkiptNodes = noSkiptNodes;
    }

    public Boolean getCanSetUserNodes() {
        return this.canSetUserNodes;
    }

    public void setCanSetUserNodes(Boolean canSetUserNodes) {
        this.canSetUserNodes = canSetUserNodes;
    }
}

