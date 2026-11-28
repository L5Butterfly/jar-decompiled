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

public interface BpmTodoTaskListQuery
extends AbQueryParam {
    public static BpmTodoTaskListQuery create() {
        return (BpmTodoTaskListQuery)AbQueryParamProxy.createProxy(BpmTodoTaskListQuery.class);
    }

    @JsonAlias(value={"def.key"})
    public AbParamBinary defKey();

    @JsonAlias(value={"def.id"})
    public AbParamBinary defId();

    @JsonAlias(value={"def.name"})
    public AbParamBinary defName();

    @JsonAlias(value={"def.typeCode"})
    public AbParamBinary typeCode();
}

