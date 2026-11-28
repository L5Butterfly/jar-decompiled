/*
 * Decompiled with CFR 0.152.
 */
package com.dstz.cloud.bpm.client.dto;

import com.dstz.cloud.bpm.client.dto.AbParamBinary;
import com.dstz.cloud.bpm.client.dto.AbQueryParam;
import com.dstz.cloud.bpm.client.dto.AbQueryParamProxy;

public interface BpmInstanceListJsonQuery
extends AbQueryParam {
    public static BpmInstanceListJsonQuery create() {
        return (BpmInstanceListJsonQuery)AbQueryParamProxy.createProxy(BpmInstanceListJsonQuery.class);
    }

    public AbParamBinary key();

    public AbParamBinary id();

    public AbParamBinary title();

    public AbParamBinary defId();

    public AbParamBinary bizId();

    public AbParamBinary defKey();

    public AbParamBinary status();

    public AbParamBinary typeCode();

    public AbParamBinary createTime();

    public AbParamBinary createBy();

    public AbParamBinary createOrgId();

    public AbParamBinary supportMobile();

    public AbParamBinary suspensionState();

    public AbParamBinary summary();
}

