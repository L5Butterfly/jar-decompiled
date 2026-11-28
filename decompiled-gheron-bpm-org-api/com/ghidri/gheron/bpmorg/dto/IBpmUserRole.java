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

@ApiModel(description="角色用户")
public interface IBpmUserRole {
    @ApiModelProperty(value="角色标识")
    public String getAlias();

    @ApiModelProperty(value="用户名")
    public String getFullname();

    @ApiModelProperty(value="角色名")
    public String getRoleName();

    @ApiModelProperty(value="角色ID")
    public String getRoleId();

    @ApiModelProperty(value="用户ID")
    public String getUserId();

    @ApiModelProperty(value="用户账户")
    public String getAccount();
}

