package com.google.protobuf;

import java.io.Serializable;
/* loaded from: classes.dex */
public enum T {
    VOID(Void.class, null),
    INT(Integer.class, 0),
    LONG(Long.class, 0L),
    FLOAT(Float.class, Float.valueOf(0.0f)),
    DOUBLE(Double.class, Double.valueOf(0.0d)),
    BOOLEAN(Boolean.class, Boolean.FALSE),
    STRING(String.class, ""),
    BYTE_STRING(AbstractC0482m.class, AbstractC0482m.f4525b),
    ENUM(Integer.class, null),
    MESSAGE(Object.class, null);

    T(Class cls, Serializable serializable) {
    }
}
