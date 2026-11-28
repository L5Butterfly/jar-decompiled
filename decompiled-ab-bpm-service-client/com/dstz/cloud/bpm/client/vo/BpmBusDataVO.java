/*
 * Decompiled with CFR 0.152.
 */
package com.dstz.cloud.bpm.client.vo;

import com.dstz.cloud.bpm.client.vo.BpmButtonVO;
import com.dstz.cloud.bpm.client.vo.BpmFormVO;
import com.dstz.cloud.bpm.client.vo.BpmInstanceVO;
import com.dstz.cloud.bpm.client.vo.BpmNodePropertiesVO;
import java.io.Serializable;
import java.util.List;
import java.util.Map;

public class BpmBusDataVO
implements Serializable {
    private static final long serialVersionUID = -2679505227808284197L;
    private String defId;
    private String defName;
    private BpmInstanceVO bpmInstance;
    private BpmFormVO bpmForm;
    private Map<String, Object> busData;
    private Map<String, Object> permission;
    private Map<String, Object> tablePermission;
    private Map<String, Object> initBusData;
    private List<BpmButtonVO> buttonList;
    private BpmNodePropertiesVO bpmNodeConfig;
    private String nodeKey;
    private Boolean ensureCandidate;

    public String getDefId() {
        return this.defId;
    }

    public void setDefId(String defId) {
        this.defId = defId;
    }

    public String getDefName() {
        return this.defName;
    }

    public void setDefName(String defName) {
        this.defName = defName;
    }

    public BpmInstanceVO getBpmInstance() {
        return this.bpmInstance;
    }

    public void setBpmInstance(BpmInstanceVO bpmInstance) {
        this.bpmInstance = bpmInstance;
    }

    public BpmFormVO getBpmForm() {
        return this.bpmForm;
    }

    public void setBpmForm(BpmFormVO bpmForm) {
        this.bpmForm = bpmForm;
    }

    public Map<String, Object> getBusData() {
        return this.busData;
    }

    public void setBusData(Map<String, Object> busData) {
        this.busData = busData;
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

    public Map<String, Object> getInitBusData() {
        return this.initBusData;
    }

    public void setInitBusData(Map<String, Object> initBusData) {
        this.initBusData = initBusData;
    }

    public List<BpmButtonVO> getButtonList() {
        return this.buttonList;
    }

    public void setButtonList(List<BpmButtonVO> buttonList) {
        this.buttonList = buttonList;
    }

    public BpmNodePropertiesVO getBpmNodeConfig() {
        return this.bpmNodeConfig;
    }

    public void setBpmNodeConfig(BpmNodePropertiesVO bpmNodeConfig) {
        this.bpmNodeConfig = bpmNodeConfig;
    }

    public String getNodeKey() {
        return this.nodeKey;
    }

    public void setNodeKey(String nodeKey) {
        this.nodeKey = nodeKey;
    }

    public Boolean getEnsureCandidate() {
        return this.ensureCandidate;
    }

    public void setEnsureCandidate(Boolean ensureCandidate) {
        this.ensureCandidate = ensureCandidate;
    }

    public String toString() {
        return "BpmBusDataVO{defId='" + this.defId + '\'' + ", defName='" + this.defName + '\'' + ", bpmInstance=" + this.bpmInstance + ", bpmForm=" + this.bpmForm + ", busData=" + this.busData + ", permission=" + this.permission + ", tablePermission=" + this.tablePermission + ", initBusData=" + this.initBusData + ", buttonList=" + this.buttonList + ", bpmNodeConfig=" + this.bpmNodeConfig + ", nodeKey='" + this.nodeKey + '\'' + ", ensureCandidate=" + this.ensureCandidate + '}';
    }
}

