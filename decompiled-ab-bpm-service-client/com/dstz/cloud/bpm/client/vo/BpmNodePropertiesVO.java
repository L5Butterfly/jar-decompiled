/*
 * Decompiled with CFR 0.152.
 */
package com.dstz.cloud.bpm.client.vo;

import com.dstz.cloud.bpm.client.vo.BpmPropertiesVO;
import java.io.Serializable;
import java.util.Arrays;

public class BpmNodePropertiesVO
extends BpmPropertiesVO
implements Serializable {
    private static final long serialVersionUID = 1439361347536065649L;
    private String[] backNodeArr;
    private Boolean custGatewayRouter;
    private String custNodeUser;
    private String allowRecallPreNodeId;
    private String allowRevokePreNodeId;

    public String[] getBackNodeArr() {
        return this.backNodeArr;
    }

    public void setBackNodeArr(String[] backNodeArr) {
        this.backNodeArr = backNodeArr;
    }

    public Boolean getCustGatewayRouter() {
        return this.custGatewayRouter;
    }

    public void setCustGatewayRouter(Boolean custGatewayRouter) {
        this.custGatewayRouter = custGatewayRouter;
    }

    public String getCustNodeUser() {
        return this.custNodeUser;
    }

    public void setCustNodeUser(String custNodeUser) {
        this.custNodeUser = custNodeUser;
    }

    public String getAllowRecallPreNodeId() {
        return this.allowRecallPreNodeId;
    }

    public void setAllowRecallPreNodeId(String allowRecallPreNodeId) {
        this.allowRecallPreNodeId = allowRecallPreNodeId;
    }

    public String getAllowRevokePreNodeId() {
        return this.allowRevokePreNodeId;
    }

    public void setAllowRevokePreNodeId(String allowRevokePreNodeId) {
        this.allowRevokePreNodeId = allowRevokePreNodeId;
    }

    @Override
    public String toString() {
        return "BpmNodePropertiesVO{backNodeArr=" + Arrays.toString(this.backNodeArr) + ", custGatewayRouter=" + this.custGatewayRouter + ", custNodeUser='" + this.custNodeUser + '\'' + ", allowRecallPreNodeId='" + this.allowRecallPreNodeId + '\'' + ", allowRevokePreNodeId='" + this.allowRevokePreNodeId + '\'' + ", emptyUserStrategy='" + this.emptyUserStrategy + '\'' + ", requiredOpinion=" + this.requiredOpinion + ", allowRecall=" + this.allowRecall + ", allowRevoke=" + this.allowRevoke + ", isUrgencyTask=" + this.isUrgencyTask + ", custTaskTimeLimit=" + this.custTaskTimeLimit + ", taskTimeLimit=" + this.taskTimeLimit + ", allowFreeBack=" + this.allowFreeBack + ", backModel='" + this.backModel + '\'' + ", backUserModel='" + this.backUserModel + '\'' + '}';
    }
}

