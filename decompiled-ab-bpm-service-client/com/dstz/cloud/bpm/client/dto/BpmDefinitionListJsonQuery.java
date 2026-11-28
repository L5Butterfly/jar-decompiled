/*
 * Decompiled with CFR 0.152.
 */
package com.dstz.cloud.bpm.client.dto;

import com.dstz.cloud.bpm.client.dto.AbParamBinary;
import com.dstz.cloud.bpm.client.dto.AbQueryParam;
import com.dstz.cloud.bpm.client.dto.AbQueryParamProxy;

public interface BpmDefinitionListJsonQuery
extends AbQueryParam {
    public static BpmDefinitionListJsonQuery create() {
        return (BpmDefinitionListJsonQuery)AbQueryParamProxy.createProxy(BpmDefinitionListJsonQuery.class);
    }

    public AbParamBinary name();

    public AbParamBinary key();

    public AbParamBinary typeCode();

    public AbParamBinary processEditor();

    public void setIsVersions(boolean var1);
}

