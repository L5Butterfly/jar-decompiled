/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.annotation.JsonAlias
 */
package com.dstz.cloud.bpm.client.dto;

import com.dstz.cloud.bpm.client.dto.AbParamBinary;
import com.dstz.cloud.bpm.client.dto.AbQueryParam;
import com.fasterxml.jackson.annotation.JsonAlias;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.LinkedHashMap;
import java.util.Map;

class AbQueryParamProxy
implements InvocationHandler {
    private final Map<String, Object> rawMap = new LinkedHashMap<String, Object>();

    AbQueryParamProxy() {
    }

    @Override
    public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
        if (method.getDeclaringClass().equals(Object.class)) {
            return method.invoke(this, args);
        }
        if (Map.class.isAssignableFrom(method.getDeclaringClass())) {
            return method.invoke(this.rawMap, args);
        }
        if (AbParamBinary.class.isAssignableFrom(method.getReturnType())) {
            JsonAlias alias = method.getAnnotation(JsonAlias.class);
            String fieldName = alias == null ? method.getName() : alias.value()[0];
            return new AbParamBinary(fieldName, this.rawMap);
        }
        if (method.getName().startsWith("set") && Void.TYPE.isAssignableFrom(method.getReturnType()) && method.getParameterTypes().length == 1) {
            char[] fieldName = method.getName().substring(3).toCharArray();
            fieldName[0] = Character.toLowerCase(fieldName[0]);
            this.rawMap.put(new String(fieldName), args[0]);
            return null;
        }
        throw new UnsupportedOperationException(method.toString());
    }

    public static <T extends AbQueryParam> T createProxy(Class<? extends AbQueryParam> clazz) {
        return (T)((AbQueryParam)Proxy.newProxyInstance(Thread.currentThread().getContextClassLoader(), new Class[]{Map.class, clazz}, (InvocationHandler)new AbQueryParamProxy()));
    }
}

