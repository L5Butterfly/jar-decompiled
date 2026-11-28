/*
 * Decompiled with CFR 0.152.
 */
package com.dstz.cloud.bpm.client.dto;

import java.io.Serializable;

public class BpmDefinitionSaveDTO
implements Serializable {
    private static final long serialVersionUID = 8999567059667963472L;
    private String id;
    private String name;
    private String key;
    private String desc;
    private String iconStyle;
    private Integer hidden;
    private Integer sn;
    private String typeCode;

    public String getId() {
        return this.id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getKey() {
        return this.key;
    }

    public void setKey(String key) {
        this.key = key;
    }

    public String getDesc() {
        return this.desc;
    }

    public void setDesc(String desc) {
        this.desc = desc;
    }

    public String getIconStyle() {
        return this.iconStyle;
    }

    public void setIconStyle(String iconStyle) {
        this.iconStyle = iconStyle;
    }

    public Integer getHidden() {
        return this.hidden;
    }

    public void setHidden(Integer hidden) {
        this.hidden = hidden;
    }

    public Integer getSn() {
        return this.sn;
    }

    public void setSn(Integer sn) {
        this.sn = sn;
    }

    public String getTypeCode() {
        return this.typeCode;
    }

    public void setTypeCode(String typeCode) {
        this.typeCode = typeCode;
    }

    public String toString() {
        return "BpmDefinitionSaveDTO{id='" + this.id + '\'' + ", name='" + this.name + '\'' + ", key='" + this.key + '\'' + ", desc='" + this.desc + '\'' + ", iconStyle='" + this.iconStyle + '\'' + ", hidden=" + this.hidden + ", sn=" + this.sn + ", typeCode='" + this.typeCode + '\'' + '}';
    }
}

