/*
 * Decompiled with CFR 0.152.
 */
package com.dstz.cloud.bpm.client.vo;

import com.dstz.cloud.bpm.client.vo.BizFormVO;
import java.io.Serializable;
import java.util.Map;

public class BizFormDataVO
implements Serializable {
    private static final long serialVersionUID = 6429390564348013812L;
    private Map<String, Object> data;
    private Map<String, Object> initData;
    private Map<String, Object> permission;
    private Map<String, Object> tablePermission;
    private BizFormVO bizForm;
    private String permissionType;
    private String permissionValue;

    public Map<String, Object> getData() {
        return this.data;
    }

    public void setData(Map<String, Object> data) {
        this.data = data;
    }

    public Map<String, Object> getInitData() {
        return this.initData;
    }

    public void setInitData(Map<String, Object> initData) {
        this.initData = initData;
    }

    public Map<String, Object> getPermission() {
        return this.permission;
    }

    public void setPermission(Map<String, Object> permission) {
        this.permission = permission;
    }

    public Map<String, Object> getTablePermission() {
        return this.tablePermission;
    }

    public void setTablePermission(Map<String, Object> tablePermission) {
        this.tablePermission = tablePermission;
    }

    public BizFormVO getBizForm() {
        return this.bizForm;
    }

    public void setBizForm(BizFormVO bizForm) {
        this.bizForm = bizForm;
    }

    public String getPermissionType() {
        return this.permissionType;
    }

    public void setPermissionType(String permissionType) {
        this.permissionType = permissionType;
    }

    public String getPermissionValue() {
        return this.permissionValue;
    }

    public void setPermissionValue(String permissionValue) {
        this.permissionValue = permissionValue;
    }

    public String toString() {
        return "BizFormDataVO{data=" + this.data + ", initData=" + this.initData + ", permission=" + this.permission + ", tablePermission=" + this.tablePermission + ", bizForm=" + this.bizForm + ", permissionType='" + this.permissionType + '\'' + ", permissionValue='" + this.permissionValue + '\'' + '}';
    }
}

