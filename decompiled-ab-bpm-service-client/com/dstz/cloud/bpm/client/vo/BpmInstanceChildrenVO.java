/*
 * Decompiled with CFR 0.152.
 */
package com.dstz.cloud.bpm.client.vo;

import com.dstz.cloud.bpm.client.vo.BpmInstanceVO;
import java.io.Serializable;
import java.util.List;

public class BpmInstanceChildrenVO
implements Serializable {
    private static final long serialVersionUID = 2594122347454805580L;
    private BpmInstanceVO bpmInstance;
    private List<BpmInstanceVO> children;

    public BpmInstanceVO getBpmInstance() {
        return this.bpmInstance;
    }

    public void setBpmInstance(BpmInstanceVO bpmInstance) {
        this.bpmInstance = bpmInstance;
    }

    public List<BpmInstanceVO> getChildren() {
        return this.children;
    }

    public void setChildren(List<BpmInstanceVO> children) {
        this.children = children;
    }

    public String toString() {
        return "BpmInstanceChildrenVO{bpmInstance=" + this.bpmInstance + ", children=" + this.children + '}';
    }
}

