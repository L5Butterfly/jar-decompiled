/*
 * Decompiled with CFR 0.152.
 */
package com.dstz.cloud.bpm.client.vo;

import java.io.Serializable;

public class EmptyUserStrategyVO
implements Serializable {
    private static final long serialVersionUID = -4861331376236762415L;
    private String key;
    private String value;

    public String getKey() {
        return this.key;
    }

    public void setKey(String key) {
        this.key = key;
    }

    public String getValue() {
        return this.value;
    }

    public void setValue(String value) {
        this.value = value;
    }
}

