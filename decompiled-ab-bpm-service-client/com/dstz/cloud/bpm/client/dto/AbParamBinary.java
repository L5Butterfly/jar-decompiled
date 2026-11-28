/*
 * Decompiled with CFR 0.152.
 */
package com.dstz.cloud.bpm.client.dto;

import java.io.Serializable;
import java.text.Format;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.Map;

public class AbParamBinary
implements Serializable {
    private static final long serialVersionUID = -8556654971139001826L;
    private final Map<String, Object> map;
    private final String fieldName;

    public AbParamBinary(String fieldName, Map<String, Object> map) {
        this.fieldName = fieldName;
        this.map = map;
    }

    public void eq(Number value) {
        this.map.put(String.format("%s$NEQ", this.fieldName), value);
    }

    public void eq(String value) {
        this.map.put(String.format("%s$VEQ", this.fieldName), value);
    }

    public void eq(Date value, Format sdf) {
        this.map.put(String.format("%s$DEQ", this.fieldName), sdf.format(value));
    }

    public void notEq(Number value) {
        this.map.put(String.format("%s$NNE", this.fieldName), value);
    }

    public void notEq(String value) {
        this.map.put(String.format("%s$VNE", this.fieldName), value);
    }

    public void notEq(Date value, Format sdf) {
        this.map.put(String.format("%s$DNE", this.fieldName), sdf.format(value));
    }

    public AbParamBinary less(Number value) {
        this.map.put(String.format("%s$NLT", this.fieldName), value);
        return this;
    }

    public AbParamBinary less(Date value, Format sdf) {
        this.map.put(String.format("%s$DLT", this.fieldName), sdf.format(value));
        return this;
    }

    public AbParamBinary lessEq(Number value) {
        this.map.put(String.format("%s$NLE", this.fieldName), value);
        return this;
    }

    public AbParamBinary lessEq(Date value, Format sdf) {
        this.map.put(String.format("%s$DLE", this.fieldName), sdf.format(value));
        return this;
    }

    public void great(Number value) {
        this.map.put(String.format("%s$NGT", this.fieldName), value);
    }

    public void great(Date value, Format sdf) {
        this.map.put(String.format("%s$DGT", this.fieldName), sdf.format(value));
    }

    public void greatEq(Number value) {
        this.map.put(String.format("%s$NGE", this.fieldName), value);
    }

    public void greatEq(Date value, Format sdf) {
        this.map.put(String.format("%s$DGE", this.fieldName), sdf.format(value));
    }

    public void like(String value) {
        this.map.put(String.format("%s$VLK", this.fieldName), value);
    }

    public void isNull() {
        this.map.put(String.format("%s$VINL", this.fieldName), "");
    }

    public void notNull() {
        this.map.put(String.format("%s$VNNL", this.fieldName), "");
    }

    public void between(Number begin, Number end) {
        this.greatEq(begin);
        this.lessEq(end);
    }

    public void between(Date begin, Date end, Format sdf) {
        this.greatEq(begin, sdf);
        this.lessEq(end, sdf);
    }

    public void in(String ... value) {
        this.map.put(String.format("%s$VIN", this.fieldName), Arrays.asList(value));
    }

    public void in(Collection<String> value) {
        this.map.put(String.format("%s$VIN", this.fieldName), value);
    }

    public void notIn(String ... value) {
        this.map.put(String.format("%s$VNI", this.fieldName), Arrays.asList(value));
    }

    public void notIn(Collection<String> value) {
        this.map.put(String.format("%s$VNI", this.fieldName), value);
    }
}

