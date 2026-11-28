/*
 * Decompiled with CFR 0.152.
 */
package com.dstz.cloud.bpm.client.vo;

import com.dstz.cloud.bpm.client.common.SysIdentity;
import java.io.Serializable;
import java.util.List;

public class BpmFreeNodeVO
implements Serializable {
    private static final long serialVersionUID = 7214773361809219881L;
    private String name;
    private String nodeKey;
    private List<SysIdentity> identityList;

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

    public List<SysIdentity> getIdentityList() {
        return this.identityList;
    }

    public void setIdentityList(List<SysIdentity> identityList) {
        this.identityList = identityList;
    }
}

