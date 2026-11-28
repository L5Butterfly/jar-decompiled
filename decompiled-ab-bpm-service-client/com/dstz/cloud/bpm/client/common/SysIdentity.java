/*
 * Decompiled with CFR 0.152.
 */
package com.dstz.cloud.bpm.client.common;

import com.dstz.cloud.bpm.client.enums.SysIdentityType;
import java.io.Serializable;

public class SysIdentity
implements Serializable {
    private static final long serialVersionUID = -2063518805882154768L;
    private String id;
    private String name;
    private String type;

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

    public String getType() {
        return this.type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String toString() {
        return "SysIdentityDTO{id='" + this.id + '\'' + ", name='" + this.name + '\'' + ", type='" + this.type + '\'' + '}';
    }

    public static SysIdentity of(String id, String name, SysIdentityType type) {
        SysIdentity sysIdentity = new SysIdentity();
        sysIdentity.setId(id);
        sysIdentity.setName(name);
        sysIdentity.setType(type.getKey());
        return sysIdentity;
    }
}

