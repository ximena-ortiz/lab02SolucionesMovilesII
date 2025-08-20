package com.google.android.gms.common.internal;

import e0.C0537a;
/* renamed from: com.google.android.gms.common.internal.t  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0457t implements InterfaceC0442d, InterfaceC0440b, InterfaceC0441c {

    /* renamed from: b  reason: collision with root package name */
    public static C0457t f4153b;

    /* renamed from: c  reason: collision with root package name */
    public static final u f4154c = new u(0, false, false, 0, 0);

    /* renamed from: a  reason: collision with root package name */
    public Object f4155a;

    public /* synthetic */ C0457t(Object obj) {
        this.f4155a = obj;
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object, com.google.android.gms.common.internal.t] */
    public static synchronized C0457t b() {
        C0457t c0457t;
        synchronized (C0457t.class) {
            try {
                if (f4153b == null) {
                    f4153b = new Object();
                }
                c0457t = f4153b;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c0457t;
    }

    @Override // com.google.android.gms.common.internal.InterfaceC0442d
    public void a(C0537a c0537a) {
        boolean z3;
        if (c0537a.f4741b == 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        AbstractC0444f abstractC0444f = (AbstractC0444f) this.f4155a;
        if (z3) {
            abstractC0444f.getRemoteService(null, abstractC0444f.getScopes());
        } else if (AbstractC0444f.zzc(abstractC0444f) != null) {
            ((com.google.android.gms.common.api.internal.r) ((C0457t) AbstractC0444f.zzc(abstractC0444f)).f4155a).c(c0537a);
        }
    }
}
