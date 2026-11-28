/*
 * Decompiled with CFR 0.152.
 */
package com.dstz.cloud.bpm.client.vo;

import java.io.Serializable;

public class UserTaskNodeVO
implements Serializable {
    private static final long serialVersionUID = -3690456405389962337L;
    private String nodeKey;
    private String nodeName;
    private String nodeDesc;

    public String getNodeKey() {
        return this.nodeKey;
    }

    public void setNodeKey(String nodeKey) {
        this.nodeKey = nodeKey;
    }

    public String getNodeName() {
        return this.nodeName;
    }

    public void setNodeName(String nodeName) {
        this.nodeName = nodeName;
    }

    public String getNodeDesc() {
        return this.nodeDesc;
    }

    public void setNodeDesc(String nodeDesc) {
        this.nodeDesc = nodeDesc;
    }
}

