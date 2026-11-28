/*
 * Decompiled with CFR 0.152.
 */
package com.dstz.cloud.bpm.client.vo;

import com.dstz.cloud.bpm.client.common.SysIdentity;
import com.dstz.cloud.bpm.client.vo.EmptyUserStrategyVO;
import com.dstz.cloud.bpm.client.vo.UserTaskNodeVO;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class BpmEnsureNodeInfoVO
implements Serializable {
    private static final long serialVersionUID = -5409128325216800771L;
    private String nodeKey;
    private String nodeName;
    private String nodeType;
    private Boolean isHide;
    private Boolean isSignSerial;
    private String identitiesMsg;
    private List<SysIdentity> identities;
    private List<UserTaskNodeVO> outGoingNodes = new ArrayList<UserTaskNodeVO>();
    private String distnation;
    private EmptyUserStrategyVO emptyUserStrategy;

    public String getNodeKey() {
        return this.nodeKey;
    }

    public void setNodeKey(String nodeKey) {
        this.nodeKey = nodeKey;
    }

    public String getNodeName() {
        return this.nodeName;
    }

    public void setNodeName(String nodeName) {
        this.nodeName = nodeName;
    }

    public String getNodeType() {
        return this.nodeType;
    }

    public void setNodeType(String nodeType) {
        this.nodeType = nodeType;
    }

    public Boolean getHide() {
        return this.isHide;
    }

    public void setHide(Boolean hide) {
        this.isHide = hide;
    }

    public Boolean getSignSerial() {
        return this.isSignSerial;
    }

    public void setSignSerial(Boolean signSerial) {
        this.isSignSerial = signSerial;
    }

    public String getIdentitiesMsg() {
        return this.identitiesMsg;
    }

    public void setIdentitiesMsg(String identitiesMsg) {
        this.identitiesMsg = identitiesMsg;
    }

    public List<SysIdentity> getIdentities() {
        return this.identities;
    }

    public void setIdentities(List<SysIdentity> identities) {
        this.identities = identities;
    }

    public List<UserTaskNodeVO> getOutGoingNodes() {
        return this.outGoingNodes;
    }

    public void setOutGoingNodes(List<UserTaskNodeVO> outGoingNodes) {
        this.outGoingNodes = outGoingNodes;
    }

    public String getDistnation() {
        return this.distnation;
    }

    public void setDistnation(String distnation) {
        this.distnation = distnation;
    }

    public EmptyUserStrategyVO getEmptyUserStrategy() {
        return this.emptyUserStrategy;
    }

    public void setEmptyUserStrategy(EmptyUserStrategyVO emptyUserStrategy) {
        this.emptyUserStrategy = emptyUserStrategy;
    }
}

