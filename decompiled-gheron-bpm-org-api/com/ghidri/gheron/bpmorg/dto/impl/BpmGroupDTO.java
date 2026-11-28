/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.ghidri.gheron.common.core.util.StringUtil
 *  io.swagger.annotations.ApiModelProperty
 */
package com.ghidri.gheron.bpmorg.dto.impl;

import com.ghidri.gheron.bpmorg.dto.IBpmGroup;
import com.ghidri.gheron.common.core.util.StringUtil;
import io.swagger.annotations.ApiModelProperty;

public class BpmGroupDTO
implements IBpmGroup {
    private static final long serialVersionUID = -1074606548511744598L;
    @ApiModelProperty(value="组织ID")
    protected String groupId;
    @ApiModelProperty(value="组织名称")
    protected String groupName;
    @ApiModelProperty(value="组织类型")
    protected String groupType;
    @ApiModelProperty(value="组织Code")
    protected String groupCode;
    @ApiModelProperty(value="父组织ID")
    protected String parentId;
    @ApiModelProperty(value="类型：0集团，1公司，3部门")
    protected String type;
    @ApiModelProperty(value="排序")
    protected Long sn;
    @ApiModelProperty(value="组织路径ID")
    protected String path;
    @ApiModelProperty(value="组织路径名称")
    protected String pathName;
    @ApiModelProperty(value="组织级别")
    protected Integer groupLevel;

    public BpmGroupDTO() {
    }

    public BpmGroupDTO(IBpmGroup group) {
        this.groupCode = group.getGroupCode();
        this.groupId = group.getGroupId();
        this.groupType = group.getGroupType();
        this.parentId = group.getParentId();
        this.groupName = group.getGroupName();
        this.groupLevel = group.getGroupLevel();
    }

    public BpmGroupDTO(String groupId, String groupName, String groupType) {
        this.groupId = groupId;
        this.groupName = groupName;
        this.groupType = groupType;
    }

    @Override
    public String getGroupId() {
        return this.groupId;
    }

    public void setGroupId(String groupId) {
        this.groupId = groupId;
    }

    @Override
    public String getGroupName() {
        return this.groupName;
    }

    public void setGroupName(String groupName) {
        this.groupName = groupName;
    }

    @Override
    public String getGroupType() {
        return this.groupType;
    }

    public void setGroupType(String groupType) {
        this.groupType = groupType;
    }

    @Override
    public String getGroupCode() {
        return this.groupCode;
    }

    public void setGroupCode(String groupCode) {
        this.groupCode = groupCode;
    }

    @Override
    public String getParentId() {
        return this.parentId;
    }

    public void setParentId(String parentId) {
        this.parentId = parentId;
    }

    public String getType() {
        return this.type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public Long getSn() {
        return this.sn;
    }

    public void setSn(Long sn) {
        this.sn = sn;
    }

    public String getPath() {
        return this.path;
    }

    public void setPath(String path) {
        this.path = path;
    }

    public String getPathName() {
        return this.pathName;
    }

    public void setPathName(String pathName) {
        this.pathName = pathName;
    }

    @Override
    public Integer getGroupLevel() {
        if (StringUtil.isEmpty((String)this.getType())) {
            return 0;
        }
        return Integer.valueOf(this.getType());
    }

    public void setGroupLevel(Integer groupLevel) {
        this.groupLevel = groupLevel;
    }

    public int hashCode() {
        int prime = 31;
        int result = 1;
        result = 31 * result + (this.groupId == null ? 0 : this.groupId.hashCode());
        result = 31 * result + (this.groupType == null ? 0 : this.groupType.hashCode());
        return result;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (this.getClass() != obj.getClass()) {
            return false;
        }
        BpmGroupDTO other = (BpmGroupDTO)obj;
        if (this.groupId == null ? other.groupId != null : !this.groupId.equals(other.groupId)) {
            return false;
        }
        return !(this.groupType == null ? other.groupType != null : !this.groupType.equals(other.groupType));
    }
}

