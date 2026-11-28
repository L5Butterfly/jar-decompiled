/*
 * Decompiled with CFR 0.152.
 */
package com.dstz.cloud.bpm.client.vo;

import com.dstz.cloud.bpm.client.vo.BizFormDataVO;
import com.dstz.cloud.bpm.client.vo.BpmButtonVO;
import com.dstz.cloud.bpm.client.vo.BpmFormVO;
import com.dstz.cloud.bpm.client.vo.BpmInstanceVO;
import com.dstz.cloud.bpm.client.vo.BpmNodePropertiesVO;
import com.dstz.cloud.bpm.client.vo.BpmTaskVO;
import java.io.Serializable;
import java.util.List;

public class BpmFormDataVO
implements Serializable {
    private static final long serialVersionUID = -5857033704797671911L;
    private String defName;
    private String defId;
    private String defKey;
    private BpmFormVO bpmForm;
    private BizFormDataVO innerFormData;
    private List<BpmButtonVO> buttonList;
    private Boolean ensureCandidate;
    private BpmNodePropertiesVO bpmNodeConfig;
    private BpmInstanceVO bpmInstance;
    private BpmTaskVO bpmTask;

    public String getDefName() {
        return this.defName;
    }

    public void setDefName(String defName) {
        this.defName = defName;
    }

    public String getDefId() {
        return this.defId;
    }

    public void setDefId(String defId) {
        this.defId = defId;
    }

    public String getDefKey() {
        return this.defKey;
    }

    public void setDefKey(String defKey) {
        this.defKey = defKey;
    }

    public BpmFormVO getBpmForm() {
        return this.bpmForm;
    }

    public void setBpmForm(BpmFormVO bpmForm) {
        this.bpmForm = bpmForm;
    }

    public BizFormDataVO getInnerFormData() {
        return this.innerFormData;
    }

    public void setInnerFormData(BizFormDataVO innerFormData) {
        this.innerFormData = innerFormData;
    }

    public List<BpmButtonVO> getButtonList() {
        return this.buttonList;
    }

    public void setButtonList(List<BpmButtonVO> buttonList) {
        this.buttonList = buttonList;
    }

    public Boolean getEnsureCandidate() {
        return this.ensureCandidate;
    }

    public void setEnsureCandidate(Boolean ensureCandidate) {
        this.ensureCandidate = ensureCandidate;
    }

    public BpmNodePropertiesVO getBpmNodeConfig() {
        return this.bpmNodeConfig;
    }

    public void setBpmNodeConfig(BpmNodePropertiesVO bpmNodeConfig) {
        this.bpmNodeConfig = bpmNodeConfig;
    }

    public BpmInstanceVO getBpmInstance() {
        return this.bpmInstance;
    }

    public void setBpmInstance(BpmInstanceVO bpmInstance) {
        this.bpmInstance = bpmInstance;
    }

    public BpmTaskVO getBpmTask() {
        return this.bpmTask;
    }

    public void setBpmTask(BpmTaskVO bpmTask) {
        this.bpmTask = bpmTask;
    }

    public String toString() {
        return "BpmFormDataVO{defName='" + this.defName + '\'' + ", defId='" + this.defId + '\'' + ", defKey='" + this.defKey + '\'' + ", bpmForm=" + this.bpmForm + ", innerFormData=" + this.innerFormData + ", buttonList=" + this.buttonList + ", ensureCandidate=" + this.ensureCandidate + ", bpmNodeConfig=" + this.bpmNodeConfig + ", bpmInstance=" + this.bpmInstance + ", bpmTask=" + this.bpmTask + '}';
    }
}

