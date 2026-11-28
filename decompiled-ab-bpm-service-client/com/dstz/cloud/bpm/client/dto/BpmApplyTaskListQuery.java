/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.annotation.JsonAlias
 */
package com.dstz.cloud.bpm.client.dto;

import com.dstz.cloud.bpm.client.dto.AbParamBinary;
import com.dstz.cloud.bpm.client.dto.AbQueryParam;
import com.dstz.cloud.bpm.client.dto.AbQueryParamProxy;
import com.fasterxml.jackson.annotation.JsonAlias;

public interface BpmApplyTaskListQuery
extends AbQueryParam {
    public static BpmApplyTaskListQuery create() {
        return (BpmApplyTaskListQuery)AbQueryParamProxy.createProxy(BpmApplyTaskListQuery.class);
    }

    @JsonAlias(value={"def.id"})
    public AbParamBinary defId();

    @JsonAlias(value={"def.key"})
    public AbParamBinary defKey();

    @JsonAlias(value={"def.name"})
    public AbParamBinary defName();

    @JsonAlias(value={"def.typeCode"})
    public AbParamBinary typeCode();

    @JsonAlias(value={"inst.id"})
    public AbParamBinary id();

    @JsonAlias(value={"inst.title"})
    public AbParamBinary title();

    @JsonAlias(value={"inst.bizId"})
    public AbParamBinary bizId();

    @JsonAlias(value={"inst.createTime"})
    public AbParamBinary createTime();

    @JsonAlias(value={"inst.endTime"})
    public AbParamBinary endTime();

    @JsonAlias(value={"inst.summary"})
    public AbParamBinary summary();
}

