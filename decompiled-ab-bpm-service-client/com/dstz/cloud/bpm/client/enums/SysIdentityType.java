/*
 * Decompiled with CFR 0.152.
 */
package com.dstz.cloud.bpm.client.enums;

import java.util.Arrays;

public enum SysIdentityType {
    USER("user", "用户"),
    ROLE("role", "角色"),
    ORG("org", "组织"),
    GROUP("group", "小组"),
    POST("post", "岗位");

    private final String key;
    private final String value;

    private SysIdentityType(String key, String value) {
        this.key = key;
        this.value = value;
    }

    public String getKey() {
        return this.key;
    }

    public String getValue() {
        return this.value;
    }

    public static SysIdentityType matchByKey(String key) {
        return Arrays.stream(SysIdentityType.values()).filter(item -> item.getKey().equals(key)).findFirst().orElse(null);
    }
}

