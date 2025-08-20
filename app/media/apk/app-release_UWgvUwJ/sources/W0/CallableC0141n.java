package W0;

import W1.C0173z;
import Y0.C0186m;
import Y0.InterfaceC0175b;
import a1.C0226d;
import a1.C0228f;
import a1.C0234l;
import java.util.Date;
import java.util.concurrent.Callable;
/* renamed from: W0.n  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class CallableC0141n implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1877a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ s f1878b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Object f1879c;

    public /* synthetic */ CallableC0141n(s sVar, Object obj, int i3) {
        this.f1877a = i3;
        this.f1878b = sVar;
        this.f1879c = obj;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        Z0.k m3;
        switch (this.f1877a) {
            case 0:
                L1.m mVar = this.f1878b.f1894g.f2357f;
                Z0.h hVar = (Z0.h) this.f1879c;
                C0226d v3 = ((InterfaceC0175b) mVar.d).v(hVar);
                if (v3 != null && !(v3.f2691b instanceof C0234l)) {
                    m3 = Z0.k.g(hVar);
                } else {
                    m3 = ((Y0.C) mVar.f881b).m(hVar);
                }
                if (v3 != null) {
                    v3.f2691b.a(m3, C0228f.f2692b, new J0.q(new Date()));
                }
                return m3;
            default:
                C0186m c0186m = this.f1878b.f1894g;
                C c3 = (C) this.f1879c;
                C0173z b3 = c0186m.b(c3, true);
                N n3 = new N(c3, (Q0.e) b3.f2208c);
                return (O) n3.a(n3.c((Q0.c) b3.f2207b, null), null, false).f59b;
        }
    }
}
