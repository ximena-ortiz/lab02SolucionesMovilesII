package Y1;

import java.util.List;
/* loaded from: classes.dex */
public abstract class N {

    /* renamed from: b  reason: collision with root package name */
    public static final C0196a f2424b = new C0196a("internal:health-checking-config");

    /* renamed from: c  reason: collision with root package name */
    public static final C0204i f2425c = new C0204i(5);
    public static final C0196a d = new C0196a("internal:has-health-check-producer-listener");

    /* renamed from: e  reason: collision with root package name */
    public static final C0196a f2426e = new C0196a("io.grpc.IS_PETIOLE_POLICY");

    /* renamed from: a  reason: collision with root package name */
    public int f2427a;

    public m0 a(K k3) {
        List list = k3.f2421a;
        if (list.isEmpty() && !b()) {
            m0 m0Var = m0.f2532n;
            m0 g3 = m0Var.g("NameResolver returned no usable address. addrs=" + list + ", attrs=" + k3.f2422b);
            c(g3);
            return g3;
        }
        int i3 = this.f2427a;
        this.f2427a = i3 + 1;
        if (i3 == 0) {
            d(k3);
        }
        this.f2427a = 0;
        return m0.f2523e;
    }

    public boolean b() {
        return false;
    }

    public abstract void c(m0 m0Var);

    public void d(K k3) {
        int i3 = this.f2427a;
        this.f2427a = i3 + 1;
        if (i3 == 0) {
            a(k3);
        }
        this.f2427a = 0;
    }

    public abstract void f();

    public void e() {
    }
}
