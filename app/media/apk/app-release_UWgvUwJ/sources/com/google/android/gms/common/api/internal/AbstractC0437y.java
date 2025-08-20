package com.google.android.gms.common.api.internal;

import e0.C0539c;
/* renamed from: com.google.android.gms.common.api.internal.y  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0437y {

    /* renamed from: a  reason: collision with root package name */
    public final C0539c[] f4049a;

    /* renamed from: b  reason: collision with root package name */
    public final boolean f4050b;

    /* renamed from: c  reason: collision with root package name */
    public final int f4051c;

    public AbstractC0437y(C0539c[] c0539cArr, boolean z3, int i3) {
        this.f4049a = c0539cArr;
        boolean z4 = false;
        if (c0539cArr != null && z3) {
            z4 = true;
        }
        this.f4050b = z4;
        this.f4051c = i3;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, C1.E] */
    public static C1.E a() {
        ?? obj = new Object();
        obj.f245a = true;
        obj.f246b = 0;
        return obj;
    }
}
