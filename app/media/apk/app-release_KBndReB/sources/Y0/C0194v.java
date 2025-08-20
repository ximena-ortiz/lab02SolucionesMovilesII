package Y0;

import W1.C0173z;
import com.google.protobuf.AbstractC0482m;
import com.google.protobuf.C0480l;
import e0.C0545i;
import java.util.HashMap;
import p0.AbstractC0708h;
/* renamed from: Y0.v  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0194v extends AbstractC0708h {
    public final HashMap d;

    /* renamed from: e  reason: collision with root package name */
    public final HashMap f2385e;

    /* renamed from: f  reason: collision with root package name */
    public final C0545i f2386f;

    /* renamed from: g  reason: collision with root package name */
    public final C0195w f2387g;

    /* renamed from: h  reason: collision with root package name */
    public final C0191s f2388h;

    /* renamed from: i  reason: collision with root package name */
    public final C0173z f2389i;

    /* renamed from: j  reason: collision with root package name */
    public B f2390j;

    /* renamed from: k  reason: collision with root package name */
    public boolean f2391k;

    public C0194v() {
        C0480l c0480l = AbstractC0482m.f4525b;
        this.d = new HashMap();
        this.f2386f = new C0545i(13);
        this.f2387g = new C0195w(this);
        this.f2388h = new C0191s(0);
        C0173z c0173z = new C0173z(2, false);
        c0173z.f2207b = Z0.g.f2645a;
        this.f2389i = c0173z;
        this.f2385e = new HashMap();
    }

    @Override // p0.AbstractC0708h
    public final V A() {
        return this.f2387g;
    }

    @Override // p0.AbstractC0708h
    public final boolean D() {
        return this.f2391k;
    }

    @Override // p0.AbstractC0708h
    public final Object R(String str, d1.p pVar) {
        this.f2390j.w();
        try {
            return pVar.get();
        } finally {
            this.f2390j.r();
        }
    }

    @Override // p0.AbstractC0708h
    public final void S(String str, Runnable runnable) {
        this.f2390j.w();
        try {
            runnable.run();
        } finally {
            this.f2390j.r();
        }
    }

    @Override // p0.AbstractC0708h
    public final void T() {
        AbstractC0708h.B("MemoryPersistence shutdown without start", this.f2391k, new Object[0]);
        this.f2391k = false;
    }

    @Override // p0.AbstractC0708h
    public final void W() {
        AbstractC0708h.B("MemoryPersistence double-started!", !this.f2391k, new Object[0]);
        this.f2391k = true;
    }

    @Override // p0.AbstractC0708h
    public final InterfaceC0174a t() {
        return this.f2388h;
    }

    @Override // p0.AbstractC0708h
    public final InterfaceC0175b u(U0.e eVar) {
        HashMap hashMap = this.f2385e;
        C0192t c0192t = (C0192t) hashMap.get(eVar);
        if (c0192t == null) {
            C0192t c0192t2 = new C0192t();
            hashMap.put(eVar, c0192t2);
            return c0192t2;
        }
        return c0192t;
    }

    @Override // p0.AbstractC0708h
    public final InterfaceC0179f v(U0.e eVar) {
        return this.f2386f;
    }

    @Override // p0.AbstractC0708h
    public final x w(U0.e eVar, InterfaceC0179f interfaceC0179f) {
        HashMap hashMap = this.d;
        C0193u c0193u = (C0193u) hashMap.get(eVar);
        if (c0193u == null) {
            C0193u c0193u2 = new C0193u(this);
            hashMap.put(eVar, c0193u2);
            return c0193u2;
        }
        return c0193u;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, Y0.y] */
    @Override // p0.AbstractC0708h
    public final y x() {
        return new Object();
    }

    @Override // p0.AbstractC0708h
    public final B y() {
        return this.f2390j;
    }

    @Override // p0.AbstractC0708h
    public final C z() {
        return this.f2389i;
    }
}
