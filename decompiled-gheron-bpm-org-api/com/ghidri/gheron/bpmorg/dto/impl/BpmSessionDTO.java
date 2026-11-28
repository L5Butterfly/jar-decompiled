/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.swagger.annotations.ApiModel
 *  io.swagger.annotations.ApiModelProperty
 */
package com.ghidri.gheron.bpmorg.dto.impl;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import java.io.Serializable;
import java.util.Collection;

@ApiModel(description="用户会话信息")
public class BpmSessionDTO
implements Serializable {
    private static final long serialVersionUID = -8253547436834485412L;
    @ApiModelProperty(value="用户ID")
    private String userId;
    @ApiModelProperty(value="用户名")
    private String username;
    @ApiModelProperty(value="姓名")
    private String fullName;
    @ApiModelProperty(value="组织ID")
    private String orgId;
    @ApiModelProperty(value="组织编码")
    private String orgCode;
    @ApiModelProperty(value="组织名称")
    private String orgName;
    @ApiModelProperty(value="是否超级管理员")
    private Boolean superAdmin;
    @ApiModelProperty(value="角色列表集")
    private Collection<String> authorities;

    public String getUserId() {
        return this.userId;
    }

    public String getUsername() {
        return this.username;
    }

    public String getFullName() {
        return this.fullName;
    }

    public String getOrgId() {
        return this.orgId;
    }

    public String getOrgCode() {
        return this.orgCode;
    }

    public String getOrgName() {
        return this.orgName;
    }

    public Boolean getSuperAdmin() {
        return this.superAdmin;
    }

    public Collection<String> getAuthorities() {
        return this.authorities;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public void setOrgId(String orgId) {
        this.orgId = orgId;
    }

    public void setOrgCode(String orgCode) {
        this.orgCode = orgCode;
    }

    public void setOrgName(String orgName) {
        this.orgName = orgName;
    }

    public void setSuperAdmin(Boolean superAdmin) {
        this.superAdmin = superAdmin;
    }

    public void setAuthorities(Collection<String> authorities) {
        this.authorities = authorities;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof BpmSessionDTO)) {
            return false;
        }
        BpmSessionDTO other = (BpmSessionDTO)o;
        if (!other.canEqual(this)) {
            return false;
        }
        Boolean this$superAdmin = this.getSuperAdmin();
        Boolean other$superAdmin = other.getSuperAdmin();
        if (this$superAdmin == null ? other$superAdmin != null : !((Object)this$superAdmin).equals(other$superAdmin)) {
            return false;
        }
        String this$userId = this.getUserId();
        String other$userId = other.getUserId();
        if (this$userId == null ? other$userId != null : !this$userId.equals(other$userId)) {
            return false;
        }
        String this$username = this.getUsername();
        String other$username = other.getUsername();
        if (this$username == null ? other$username != null : !this$username.equals(other$username)) {
            return false;
        }
        String this$fullName = this.getFullName();
        String other$fullName = other.getFullName();
        if (this$fullName == null ? other$fullName != null : !this$fullName.equals(other$fullName)) {
            return false;
        }
        String this$orgId = this.getOrgId();
        String other$orgId = other.getOrgId();
        if (this$orgId == null ? other$orgId != null : !this$orgId.equals(other$orgId)) {
            return false;
        }
        String this$orgCode = this.getOrgCode();
        String other$orgCode = other.getOrgCode();
        if (this$orgCode == null ? other$orgCode != null : !this$orgCode.equals(other$orgCode)) {
            return false;
        }
        String this$orgName = this.getOrgName();
        String other$orgName = other.getOrgName();
        if (this$orgName == null ? other$orgName != null : !this$orgName.equals(other$orgName)) {
            return false;
        }
        Collection<String> this$authorities = this.getAuthorities();
        Collection<String> other$authorities = other.getAuthorities();
        return !(this$authorities == null ? other$authorities != null : !((Object)this$authorities).equals(other$authorities));
    }

    protected boolean canEqual(Object other) {
        return other instanceof BpmSessionDTO;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        Boolean $superAdmin = this.getSuperAdmin();
        result = result * 59 + ($superAdmin == null ? 43 : ((Object)$superAdmin).hashCode());
        String $userId = this.getUserId();
        result = result * 59 + ($userId == null ? 43 : $userId.hashCode());
        String $username = this.getUsername();
        result = result * 59 + ($username == null ? 43 : $username.hashCode());
        String $fullName = this.getFullName();
        result = result * 59 + ($fullName == null ? 43 : $fullName.hashCode());
        String $orgId = this.getOrgId();
        result = result * 59 + ($orgId == null ? 43 : $orgId.hashCode());
        String $orgCode = this.getOrgCode();
        result = result * 59 + ($orgCode == null ? 43 : $orgCode.hashCode());
        String $orgName = this.getOrgName();
        result = result * 59 + ($orgName == null ? 43 : $orgName.hashCode());
        Collection<String> $authorities = this.getAuthorities();
        result = result * 59 + ($authorities == null ? 43 : ((Object)$authorities).hashCode());
        return result;
    }

    public String toString() {
        return "BpmSessionDTO(userId=" + this.getUserId() + ", username=" + this.getUsername() + ", fullName=" + this.getFullName() + ", orgId=" + this.getOrgId() + ", orgCode=" + this.getOrgCode() + ", orgName=" + this.getOrgName() + ", superAdmin=" + this.getSuperAdmin() + ", authorities=" + this.getAuthorities() + ")";
    }
}

