/*
 * Decompiled with CFR 0.152.
 */
package com.dstz.cloud.bpm.client.vo;

import java.io.Serializable;
import java.util.List;

public class SysDataDictVO
implements Serializable {
    private static final long serialVersionUID = 8381016302532465933L;
    private String id;
    private String parentId;
    private String code;
    private String name;
    private String dictKey;
    private String typeCode;
    private Integer sn;
    private String dictType;
    private String extend1;
    private String extend2;
    private Integer isSystem;
    private List<SysDataDictVO> children;

    public String getId() {
        return this.id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getParentId() {
        return this.parentId;
    }

    public void setParentId(String parentId) {
        this.parentId = parentId;
    }

    public String getCode() {
        return this.code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDictKey() {
        return this.dictKey;
    }

    public void setDictKey(String dictKey) {
        this.dictKey = dictKey;
    }

    public String getTypeCode() {
        return this.typeCode;
    }

    public void setTypeCode(String typeCode) {
        this.typeCode = typeCode;
    }

    public Integer getSn() {
        return this.sn;
    }

    public void setSn(Integer sn) {
        this.sn = sn;
    }

    public String getDictType() {
        return this.dictType;
    }

    public void setDictType(String dictType) {
        this.dictType = dictType;
    }

    public String getExtend1() {
        return this.extend1;
    }

    public void setExtend1(String extend1) {
        this.extend1 = extend1;
    }

    public String getExtend2() {
        return this.extend2;
    }

    public void setExtend2(String extend2) {
        this.extend2 = extend2;
    }

    public Integer getIsSystem() {
        return this.isSystem;
    }

    public void setIsSystem(Integer isSystem) {
        this.isSystem = isSystem;
    }

    public List<SysDataDictVO> getChildren() {
        return this.children;
    }

    public void setChildren(List<SysDataDictVO> children) {
        this.children = children;
    }

    public String toString() {
        return "SysDataDictVO{id='" + this.id + '\'' + ", parentId='" + this.parentId + '\'' + ", code='" + this.code + '\'' + ", name='" + this.name + '\'' + ", dictKey='" + this.dictKey + '\'' + ", typeCode='" + this.typeCode + '\'' + ", sn=" + this.sn + ", dictType='" + this.dictType + '\'' + ", extend1='" + this.extend1 + '\'' + ", extend2='" + this.extend2 + '\'' + ", isSystem=" + this.isSystem + ", children=" + this.children + '}';
    }
}

