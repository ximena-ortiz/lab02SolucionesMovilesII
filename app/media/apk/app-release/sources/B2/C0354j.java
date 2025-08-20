package b2;

import W0.C0136i;
import Y1.C0197b;
import Y1.C0199d;
import Y1.b0;
import Y1.d0;
import a2.AbstractC0254c;
import a2.f2;
import a2.j2;
/* renamed from: b2.j  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0354j extends AbstractC0254c {

    /* renamed from: r  reason: collision with root package name */
    public static final L2.d f3520r = new Object();

    /* renamed from: j  reason: collision with root package name */
    public final d0 f3521j;

    /* renamed from: k  reason: collision with root package name */
    public final String f3522k;

    /* renamed from: l  reason: collision with root package name */
    public final f2 f3523l;

    /* renamed from: m  reason: collision with root package name */
    public final String f3524m;

    /* renamed from: n  reason: collision with root package name */
    public final C0353i f3525n;

    /* renamed from: o  reason: collision with root package name */
    public final D1.i f3526o;

    /* renamed from: p  reason: collision with root package name */
    public final C0197b f3527p;

    /* renamed from: q  reason: collision with root package name */
    public boolean f3528q;

    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, e1.d] */
    public C0354j(d0 d0Var, b0 b0Var, C0348d c0348d, C0357m c0357m, C0136i c0136i, Object obj, int i3, int i4, String str, String str2, f2 f2Var, j2 j2Var, C0199d c0199d) {
        super(new Object(), f2Var, j2Var, b0Var, c0199d, false);
        this.f3526o = new D1.i(this, 17);
        this.f3528q = false;
        this.f3523l = f2Var;
        this.f3521j = d0Var;
        this.f3524m = str;
        this.f3522k = str2;
        this.f3527p = c0357m.u;
        Object obj2 = d0Var.d;
        this.f3525n = new C0353i(this, i3, f2Var, obj, c0348d, c0136i, c0357m, i4);
    }

    public static void w(C0354j c0354j, int i3) {
        c0354j.getClass();
        C0353i c0353i = c0354j.f3525n;
        synchronized (c0353i.f3072b) {
            c0353i.f3074e += i3;
        }
    }
}
