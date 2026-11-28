/*
 * Decompiled with CFR 0.152.
 */
package com.dstz.cloud.bpm.client.dto;

import com.dstz.cloud.bpm.client.dto.AbParamBinary;
import com.dstz.cloud.bpm.client.dto.AbQueryParam;
import com.dstz.cloud.bpm.client.dto.AbQueryParamProxy;

public interface BpmTaskListJsonQuery
extends AbQueryParam {
    public static BpmTaskListJsonQuery create() {
        return (BpmTaskListJsonQuery)AbQueryParamProxy.createProxy(BpmTaskListJsonQuery.class);
    }

    public AbParamBinary name();

    public AbParamBinary key();

    public AbParamBinary typeCode();

    public AbParamBinary title();

    public AbParamBinary defId();
}

