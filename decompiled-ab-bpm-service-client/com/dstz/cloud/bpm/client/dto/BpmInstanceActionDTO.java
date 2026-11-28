/*
 * Decompiled with CFR 0.152.
 */
package com.dstz.cloud.bpm.client.dto;

import com.dstz.cloud.bpm.client.common.SysIdentity;
import com.dstz.cloud.bpm.client.dto.BpmBaseActionDTO;
import java.util.List;
import java.util.Map;

public class BpmInstanceActionDTO
extends BpmBaseActionDTO {
    private static final long serialVersionUID = -3033472842737032212L;
    private String defKey;
    private String instanceId;

    public String getDefKey() {
        return this.defKey;
    }

    public void setDefKey(String defKey) {
        this.defKey = defKey;
    }

    public String getInstanceId() {
        return this.instanceId;
    }

    public void setInstanceId(String instanceId) {
        this.instanceId = instanceId;
    }

    public String toString() {
        return "InstanceActionDTO{defKey='" + this.defKey + '\'' + ", instanceId='" + this.instanceId + '\'' + ", defId='" + this.defId + '\'' + ", actionName='" + this.actionName + '\'' + ", bizId='" + this.bizId + '\'' + ", data=" + this.data + ", presetDestination='" + this.presetDestination + '\'' + ", presetVariable=" + this.presetVariable + ", identityMap=" + this.identityMap + ", opinion='" + this.opinion + '\'' + ", extendConf=" + this.extendConf + '}';
    }

    public static Builder newBuilder() {
        return new Builder();
    }

    public static final class Builder {
        private final BpmInstanceActionDTO instanceActionDTO = new BpmInstanceActionDTO();

        private Builder() {
        }

        public Builder withDefId(String defId) {
            this.instanceActionDTO.setDefId(defId);
            return this;
        }

        public Builder withActionName(String actionName) {
            this.instanceActionDTO.setActionName(actionName);
            return this;
        }

        public Builder withBizId(String bizId) {
            this.instanceActionDTO.setBizId(bizId);
            return this;
        }

        public Builder withData(Map<String, Object> data) {
            this.instanceActionDTO.setData(data);
            return this;
        }

        public Builder withPresetDestination(String presetDestination) {
            this.instanceActionDTO.setPresetDestination(presetDestination);
            return this;
        }

        public Builder withPresetVariable(Map<String, Object> presetVariable) {
            this.instanceActionDTO.setPresetVariable(presetVariable);
            return this;
        }

        public Builder withIdentityMap(Map<String, List<SysIdentity>> identityMap) {
            this.instanceActionDTO.setIdentityMap(identityMap);
            return this;
        }

        public Builder withOpinion(String opinion) {
            this.instanceActionDTO.setOpinion(opinion);
            return this;
        }

        public Builder withExtendConf(Map<String, Object> extendConf) {
            this.instanceActionDTO.setExtendConf(extendConf);
            return this;
        }

        public Builder withDefKey(String defKey) {
            this.instanceActionDTO.setDefKey(defKey);
            return this;
        }

        public Builder withInstanceId(String instanceId) {
            this.instanceActionDTO.setInstanceId(instanceId);
            return this;
        }

        public BpmInstanceActionDTO build() {
            return this.instanceActionDTO;
        }
    }
}

