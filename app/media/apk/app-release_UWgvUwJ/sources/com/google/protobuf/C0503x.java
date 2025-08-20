package com.google.protobuf;

import java.util.Collections;
/* renamed from: com.google.protobuf.x  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0503x {

    /* renamed from: a  reason: collision with root package name */
    public static volatile C0503x f4586a;

    /* renamed from: b  reason: collision with root package name */
    public static final C0503x f4587b;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, com.google.protobuf.x] */
    static {
        ?? obj = new Object();
        Collections.emptyMap();
        f4587b = obj;
    }

    public static C0503x a() {
        C0503x c0503x = f4586a;
        if (c0503x == null) {
            synchronized (C0503x.class) {
                try {
                    c0503x = f4586a;
                    if (c0503x == null) {
                        Class cls = AbstractC0501w.f4582a;
                        C0503x c0503x2 = null;
                        if (cls != null) {
                            try {
                                c0503x2 = (C0503x) cls.getDeclaredMethod("getEmptyRegistry", null).invoke(null, null);
                            } catch (Exception unused) {
                            }
                        }
                        if (c0503x2 == null) {
                            c0503x2 = f4587b;
                        }
                        f4586a = c0503x2;
                        c0503x = c0503x2;
                    }
                } finally {
                }
            }
        }
        return c0503x;
    }
}
