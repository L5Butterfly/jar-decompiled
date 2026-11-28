/*
 * Decompiled with CFR 0.152.
 */
package com.dstz.cloud.bpm.client.enums;

public enum GetInstanceDataType {
    START_FLOW("startFlow"),
    INSTANCE_DETAIL("instanceDetail"),
    OPINION_DETAIL("opinionDetail"),
    BIZ_DETAIL("bizDetail"),
    DRAFT_START("draftStart"),
    APPLY_DETAIL("applyDetail");

    private final String type;

    private GetInstanceDataType(String type) {
        this.type = type;
    }

    public String getType() {
        return this.type;
    }
}

