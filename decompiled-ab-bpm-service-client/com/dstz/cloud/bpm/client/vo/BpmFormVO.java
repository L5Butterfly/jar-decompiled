/*
 * Decompiled with CFR 0.152.
 */
package com.dstz.cloud.bpm.client.vo;

import java.io.Serializable;

public class BpmFormVO
implements Serializable {
    private static final long serialVersionUID = -5605339289693270418L;
    private String type;
    private String pcCode;
    private String pcName;
    private String mbCode;
    private String mbName;
    private String pcUrl;
    private String mbUrl;
    private String urlHandler;
    private String boCode;

    public String getType() {
        return this.type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getPcCode() {
        return this.pcCode;
    }

    public void setPcCode(String pcCode) {
        this.pcCode = pcCode;
    }

    public String getPcName() {
        return this.pcName;
    }

    public void setPcName(String pcName) {
        this.pcName = pcName;
    }

    public String getMbCode() {
        return this.mbCode;
    }

    public void setMbCode(String mbCode) {
        this.mbCode = mbCode;
    }

    public String getMbName() {
        return this.mbName;
    }

    public void setMbName(String mbName) {
        this.mbName = mbName;
    }

    public String getPcUrl() {
        return this.pcUrl;
    }

    public void setPcUrl(String pcUrl) {
        this.pcUrl = pcUrl;
    }

    public String getMbUrl() {
        return this.mbUrl;
    }

    public void setMbUrl(String mbUrl) {
        this.mbUrl = mbUrl;
    }

    public String getUrlHandler() {
        return this.urlHandler;
    }

    public void setUrlHandler(String urlHandler) {
        this.urlHandler = urlHandler;
    }

    public String getBoCode() {
        return this.boCode;
    }

    public void setBoCode(String boCode) {
        this.boCode = boCode;
    }

    public String toString() {
        return "BpmFormVO{type='" + this.type + '\'' + ", pcCode='" + this.pcCode + '\'' + ", pcName='" + this.pcName + '\'' + ", mbCode='" + this.mbCode + '\'' + ", mbName='" + this.mbName + '\'' + ", pcUrl='" + this.pcUrl + '\'' + ", mbUrl='" + this.mbUrl + '\'' + ", urlHandler='" + this.urlHandler + '\'' + ", boCode='" + this.boCode + '\'' + '}';
    }
}

