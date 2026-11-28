/*
 * Decompiled with CFR 0.152.
 */
package com.dstz.cloud.bpm.client.vo;

import java.io.Serializable;

public class BpmButtonVO
implements Serializable {
    private static final long serialVersionUID = 6146267150487221705L;
    private String name;
    private String actionName;
    private String javaScript;
    private String displayGroovy;

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getActionName() {
        return this.actionName;
    }

    public void setActionName(String actionName) {
        this.actionName = actionName;
    }

    public String getJavaScript() {
        return this.javaScript;
    }

    public void setJavaScript(String javaScript) {
        this.javaScript = javaScript;
    }

    public String getDisplayGroovy() {
        return this.displayGroovy;
    }

    public void setDisplayGroovy(String displayGroovy) {
        this.displayGroovy = displayGroovy;
    }
}

