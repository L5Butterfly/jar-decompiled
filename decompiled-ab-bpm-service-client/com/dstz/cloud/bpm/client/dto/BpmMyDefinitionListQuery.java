/*
 * Decompiled with CFR 0.152.
 */
package com.dstz.cloud.bpm.client.dto;

import com.dstz.cloud.bpm.client.dto.AbParamBinary;
import com.dstz.cloud.bpm.client.dto.AbQueryParam;
import com.dstz.cloud.bpm.client.dto.AbQueryParamProxy;

public interface BpmMyDefinitionListQuery
extends AbQueryParam {
    public static BpmMyDefinitionListQuery create() {
        return (BpmMyDefinitionListQuery)AbQueryParamProxy.createProxy(BpmMyDefinitionListQuery.class);
    }

    public AbParamBinary key();

    public AbParamBinary name();

    public AbParamBinary typeCode();

    public AbParamBinary supportMobile();

    public void setClient(String var1);
}

