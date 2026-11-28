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

public interface BpmApproveListQuery
extends AbQueryParam {
    public static BpmApproveListQuery create() {
        return (BpmApproveListQuery)AbQueryParamProxy.createProxy(BpmApproveListQuery.class);
    }

    @JsonAlias(value={"def.key"})
    public AbParamBinary defKey();

    @JsonAlias(value={"def.typeCode"})
    public AbParamBinary typeCode();

    @JsonAlias(value={"inst.id"})
    public AbParamBinary instId();

    @JsonAlias(value={"inst.title"})
    public AbParamBinary instTitle();

    @JsonAlias(value={"o.taskDefKey"})
    public AbParamBinary taskDefKey();

    @JsonAlias(value={"o.taskName"})
    public AbParamBinary taskName();

    @JsonAlias(value={"o.taskType"})
    public AbParamBinary taskType();

    @JsonAlias(value={"o.approveTime"})
    public AbParamBinary approveTime();

    public void setIsMobile(boolean var1);
}

