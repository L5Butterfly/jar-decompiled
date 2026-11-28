/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.swagger.annotations.ApiModel
 *  io.swagger.annotations.ApiModelProperty
 */
package com.ghidri.gheron.bpmorg.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import java.io.Serializable;

@ApiModel(description="组定义，含org,role,post 组类型详见 GroupTypeConstant.java")
public interface IBpmGroup
extends Serializable {
    @ApiModelProperty(value="组ID")
    public String getGroupId();

    @ApiModelProperty(value="组名字")
    public String getGroupName();

    @ApiModelProperty(value="组CODE")
    public String getGroupCode();

    @ApiModelProperty(value="组类型：org,role,post")
    public String getGroupType();

    @ApiModelProperty(value="组级别")
    public Integer getGroupLevel();

    @ApiModelProperty(value="树形组 parentId")
    public String getParentId();
}

