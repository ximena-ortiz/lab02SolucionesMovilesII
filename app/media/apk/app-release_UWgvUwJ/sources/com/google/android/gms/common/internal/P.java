package com.google.android.gms.common.internal;

import android.content.Context;
import android.os.Looper;
import com.google.android.gms.internal.common.zzi;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import k0.C0597a;
/* loaded from: classes.dex */
public final class P extends AbstractC0451m {
    public final HashMap d = new HashMap();

    /* renamed from: e  reason: collision with root package name */
    public final Context f4098e;

    /* renamed from: f  reason: collision with root package name */
    public volatile zzi f4099f;

    /* renamed from: g  reason: collision with root package name */
    public final C0597a f4100g;

    /* renamed from: h  reason: collision with root package name */
    public final long f4101h;

    /* renamed from: i  reason: collision with root package name */
    public final long f4102i;

    /* JADX WARN: Type inference failed for: r3v3, types: [k0.a, java.lang.Object] */
    public P(Context context, Looper looper) {
        O o3 = new O(this);
        this.f4098e = context.getApplicationContext();
        this.f4099f = new zzi(looper, o3);
        if (C0597a.f5314b == null) {
            synchronized (C0597a.f5313a) {
                try {
                    if (C0597a.f5314b == null) {
                        ?? obj = new Object();
                        new ConcurrentHashMap();
                        C0597a.f5314b = obj;
                    }
                } finally {
                }
            }
        }
        C0597a c0597a = C0597a.f5314b;
        F.h(c0597a);
        this.f4100g = c0597a;
        this.f4101h = 5000L;
        this.f4102i = 300000L;
    }

    @Override // com.google.android.gms.common.internal.AbstractC0451m
    public final boolean c(M m3, I i3, String str, Executor executor) {
        boolean z3;
        synchronized (this.d) {
            try {
                N n3 = (N) this.d.get(m3);
                if (executor == null) {
                    executor = null;
                }
                if (n3 == null) {
                    n3 = new N(this, m3);
                    n3.f4091a.put(i3, i3);
                    n3.a(str, executor);
                    this.d.put(m3, n3);
                } else {
                    this.f4099f.removeMessages(0, m3);
                    if (!n3.f4091a.containsKey(i3)) {
                        n3.f4091a.put(i3, i3);
                        int i4 = n3.f4092b;
                        if (i4 != 1) {
                            if (i4 == 2) {
                                n3.a(str, executor);
                            }
                        } else {
                            i3.onServiceConnected(n3.f4095f, n3.d);
                        }
                    } else {
                        throw new IllegalStateException("Trying to bind a GmsServiceConnection that was already connected before.  config=".concat(m3.toString()));
                    }
                }
                z3 = n3.f4093c;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z3;
    }
}
