package com.google.android.gms.common.api.internal;

import android.os.Looper;
import java.util.concurrent.Executor;
/* renamed from: com.google.android.gms.common.api.internal.p  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0429p {

    /* renamed from: a  reason: collision with root package name */
    public final Executor f4041a;

    /* renamed from: b  reason: collision with root package name */
    public volatile Object f4042b;

    /* renamed from: c  reason: collision with root package name */
    public volatile C0427n f4043c;

    public C0429p(Looper looper, Object obj, String str) {
        this.f4041a = new E(looper);
        com.google.android.gms.common.internal.F.i(obj, "Listener must not be null");
        this.f4042b = obj;
        com.google.android.gms.common.internal.F.e(str);
        this.f4043c = new C0427n(obj, str);
    }

    public final void a() {
        this.f4042b = null;
        this.f4043c = null;
    }

    public final void b(InterfaceC0428o interfaceC0428o) {
        this.f4041a.execute(new d0(this, interfaceC0428o));
    }

    public C0429p(Object obj, String str, Executor executor) {
        com.google.android.gms.common.internal.F.i(executor, "Executor must not be null");
        this.f4041a = executor;
        com.google.android.gms.common.internal.F.i(obj, "Listener must not be null");
        this.f4042b = obj;
        com.google.android.gms.common.internal.F.e(str);
        this.f4043c = new C0427n(obj, str);
    }
}
