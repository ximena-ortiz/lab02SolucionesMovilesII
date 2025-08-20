package com.google.protobuf;

import java.util.Map;
/* renamed from: com.google.protobuf.f0  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0469f0 {
    public static C0463c0 a(Object obj) {
        return ((C0465d0) obj).f4492a;
    }

    public static C0467e0 b(Object obj) {
        return (C0467e0) obj;
    }

    public static int c(int i3, Object obj, Object obj2) {
        C0467e0 c0467e0 = (C0467e0) obj;
        C0465d0 c0465d0 = (C0465d0) obj2;
        int i4 = 0;
        if (!c0467e0.isEmpty()) {
            for (Map.Entry entry : c0467e0.entrySet()) {
                Object key = entry.getKey();
                Object value = entry.getValue();
                c0465d0.getClass();
                int p02 = AbstractC0497u.p0(i3);
                int a3 = C0465d0.a(c0465d0.f4492a, key, value);
                i4 += AbstractC0497u.r0(a3) + a3 + p02;
            }
        }
        return i4;
    }

    public static boolean d(Object obj) {
        return !((C0467e0) obj).f4495a;
    }

    public static C0467e0 e(Object obj, Object obj2) {
        C0467e0 c0467e0 = (C0467e0) obj;
        C0467e0 c0467e02 = (C0467e0) obj2;
        if (!c0467e02.isEmpty()) {
            if (!c0467e0.f4495a) {
                c0467e0 = c0467e0.c();
            }
            c0467e0.b();
            if (!c0467e02.isEmpty()) {
                c0467e0.putAll(c0467e02);
            }
        }
        return c0467e0;
    }

    public static C0467e0 f() {
        return C0467e0.f4494b.c();
    }

    public static void g(Object obj) {
        ((C0467e0) obj).f4495a = false;
    }
}
