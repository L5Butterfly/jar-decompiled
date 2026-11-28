/*
 * Decompiled with CFR 0.152.
 */
package com.dstz.cloud.bpm.client.enums;

public enum BizFormType {
    PC("pc", "pc端表单"),
    MOBILE("mobile", "移动端表单");

    private final String key;
    private final String desc;

    private BizFormType(String key, String desc) {
        this.key = key;
        this.desc = desc;
    }

    public String getKey() {
        return this.key;
    }

    public String getDesc() {
        return this.desc;
    }
}

