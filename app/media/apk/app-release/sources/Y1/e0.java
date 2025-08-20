package Y1;

import a2.C0287n;
import a2.C0315w1;
import a2.L0;
import a2.S0;
import p0.AbstractC0708h;
import x0.AbstractC0832d;
/* loaded from: classes.dex */
public final class e0 {

    /* renamed from: a  reason: collision with root package name */
    public final int f2474a;

    /* renamed from: b  reason: collision with root package name */
    public final C0315w1 f2475b;

    /* renamed from: c  reason: collision with root package name */
    public final s0 f2476c;
    public final L1.b d;

    /* renamed from: e  reason: collision with root package name */
    public final S0 f2477e;

    /* renamed from: f  reason: collision with root package name */
    public final C0287n f2478f;

    /* renamed from: g  reason: collision with root package name */
    public final L0 f2479g;

    public e0(Integer num, C0315w1 c0315w1, s0 s0Var, L1.b bVar, S0 s02, C0287n c0287n, L0 l02) {
        this.f2474a = num.intValue();
        AbstractC0832d.h(c0315w1, "proxyDetector not set");
        this.f2475b = c0315w1;
        this.f2476c = s0Var;
        this.d = bVar;
        this.f2477e = s02;
        this.f2478f = c0287n;
        this.f2479g = l02;
    }

    public final String toString() {
        E0.f X2 = AbstractC0708h.X(this);
        X2.d("defaultPort", String.valueOf(this.f2474a));
        X2.a(this.f2475b, "proxyDetector");
        X2.a(this.f2476c, "syncContext");
        X2.a(this.d, "serviceConfigParser");
        X2.a(this.f2477e, "scheduledExecutorService");
        X2.a(this.f2478f, "channelLogger");
        X2.a(this.f2479g, "executor");
        X2.a(null, "overrideAuthority");
        return X2.toString();
    }
}
