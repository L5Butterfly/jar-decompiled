/*
 * Decompiled with CFR 0.152.
 */
package com.ghidri.gheron.bpmorg.util;

public class BpmApiResponse<T> {
    public static final String CODE_SUCCESS = "Success";
    public static final String CODE_SUCCESS_MESSAGE = "操作成功";
    private Boolean isOk;
    private String code;
    private String message;
    private String scriptLog;
    private T data;

    public Boolean getIsOk() {
        return this.isOk;
    }

    public void setIsOk(Boolean ok) {
        this.isOk = ok;
    }

    public String getCode() {
        return this.code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getMsg() {
        return this.message;
    }

    public void setMessage(String msg) {
        this.message = msg;
    }

    public String getMessage() {
        return this.message;
    }

    public T getData() {
        return this.data;
    }

    public void setData(T data) {
        this.data = data;
    }

    public BpmApiResponse<T> withIsOk(Boolean isOk) {
        this.isOk = isOk;
        return this;
    }

    public BpmApiResponse<T> withCode(String code) {
        this.code = code;
        return this;
    }

    public BpmApiResponse<T> withMessage(String msg) {
        this.message = msg;
        return this;
    }

    public BpmApiResponse<T> withData(T data) {
        this.data = data;
        return this;
    }

    public static <T> BpmApiResponse<T> success() {
        return BpmApiResponse.success(null);
    }

    public static <T> BpmApiResponse<T> success(T data) {
        return new BpmApiResponse<T>().withIsOk(Boolean.TRUE).withCode(CODE_SUCCESS).withMessage(CODE_SUCCESS_MESSAGE).withData(data);
    }

    public static <T> BpmApiResponse<T> fail(String code, String message) {
        return BpmApiResponse.fail(code, message, null);
    }

    public static <T> BpmApiResponse<T> fail(String code, String message, T body) {
        return new BpmApiResponse<T>().withIsOk(Boolean.FALSE).withCode(code).withMessage(message).withData(body);
    }

    public String toString() {
        return "BpmApiResponse{isOk=" + this.isOk + ", code='" + this.code + '\'' + ", message='" + this.message + '\'' + ", data=" + this.data + '}';
    }

    public String getScriptLog() {
        return this.scriptLog;
    }

    public void setScriptLog(String scriptLog) {
        this.scriptLog = scriptLog;
    }
}

