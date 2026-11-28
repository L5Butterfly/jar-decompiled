/*
 * Decompiled with CFR 0.152.
 */
package com.dstz.cloud.bpm.client.vo;

import com.dstz.cloud.bpm.client.vo.BpmEnsureCandidatePluginDefVO;
import com.dstz.cloud.bpm.client.vo.BpmEnsureNodeInfoVO;
import com.dstz.cloud.bpm.client.vo.BpmFreeNodeVO;
import java.io.Serializable;
import java.util.List;

public class BpmFreeSelectNodeVO
implements Serializable {
    private String nodeUserType;
    private Boolean multiple;
    private List<BpmFreeNodeVO> freeNodeList;
    private BpmEnsureCandidatePluginDefVO ensureCandidate;
    private List<BpmEnsureNodeInfoVO> nodeInfoList;
    private Boolean custGatewayRouter;

    public String getNodeUserType() {
        return this.nodeUserType;
    }

    public void setNodeUserType(String nodeUserType) {
        this.nodeUserType = nodeUserType;
    }

    public Boolean getMultiple() {
        return this.multiple;
    }

    public void setMultiple(Boolean multiple) {
        this.multiple = multiple;
    }

    public List<BpmFreeNodeVO> getFreeNodeList() {
        return this.freeNodeList;
    }

    public void setFreeNodeList(List<BpmFreeNodeVO> freeNodeList) {
        this.freeNodeList = freeNodeList;
    }

    public BpmEnsureCandidatePluginDefVO getEnsureCandidate() {
        return this.ensureCandidate;
    }

    public void setEnsureCandidate(BpmEnsureCandidatePluginDefVO ensureCandidate) {
        this.ensureCandidate = ensureCandidate;
    }

    public List<BpmEnsureNodeInfoVO> getNodeInfoList() {
        return this.nodeInfoList;
    }

    public void setNodeInfoList(List<BpmEnsureNodeInfoVO> nodeInfoList) {
        this.nodeInfoList = nodeInfoList;
    }

    public Boolean getCustGatewayRouter() {
        return this.custGatewayRouter;
    }

    public void setCustGatewayRouter(Boolean custGatewayRouter) {
        this.custGatewayRouter = custGatewayRouter;
    }
}

