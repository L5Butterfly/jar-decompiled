/*
 * Decompiled with CFR 0.152.
 */
package com.dstz.cloud.bpm.client.enums;

import java.util.Arrays;

public enum ActionType {
    START("start", "启动"),
    AGREE("agree", "同意"),
    OPPOSE("oppose", "反对"),
    DRAFT("draft", "保存草稿"),
    SAVE("save", "保存"),
    CARBONCOPY("carbonCopy", "传阅"),
    SIGNSTART("signStart", "发起会签"),
    SIGNAGREE("signAgree", "会签同意"),
    SIGNOPPOSE("signOppose", "会签反对"),
    SIGNWAIVE("signWaive", "会签弃权"),
    SIGNMANAGE("signManage", "会签管理"),
    REJECT("reject", "驳回"),
    REVOKE("revoke", "撤销"),
    TURN("turn", "转办"),
    REMINDER("reminder", "催办"),
    MANUALEND("manualEnd", "人工终止"),
    INSTANCE_END("instanceEnd", "超管终止"),
    TASK_FREE_JUMP("taskFreeJump", "超管跳转"),
    INSTANCE_RESTART("instanceRestart", "重启实例"),
    RECALL("recall", "撤回"),
    END("end", "流程结束"),
    TASKCANCELLED("taskCancelled", "任务取消"),
    CARBONCOPYREVIEW("carbonCopyReview", "审阅"),
    RECYCLE("recycle", "任务回收");

    private final String key;
    private final String name;

    private ActionType(String key, String name) {
        this.key = key;
        this.name = name;
    }

    public String getKey() {
        return this.key;
    }

    public String getName() {
        return this.name;
    }

    public static ActionType matchByKey(String key) {
        return Arrays.stream(ActionType.values()).filter(item -> item.getKey().equals(key)).findFirst().orElse(null);
    }
}

