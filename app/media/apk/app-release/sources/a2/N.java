package a2;

import Y1.AbstractC0203h;
import Y1.C0211p;
import java.util.ArrayList;
/* loaded from: classes.dex */
public final class N extends T {

    /* renamed from: j  reason: collision with root package name */
    public final C0312v1 f2829j;

    /* renamed from: k  reason: collision with root package name */
    public final C0211p f2830k = C0211p.b();

    /* renamed from: l  reason: collision with root package name */
    public final AbstractC0203h[] f2831l;

    /* renamed from: m  reason: collision with root package name */
    public final /* synthetic */ O f2832m;

    public N(O o3, C0312v1 c0312v1, AbstractC0203h[] abstractC0203hArr) {
        this.f2832m = o3;
        this.f2829j = c0312v1;
        this.f2831l = abstractC0203hArr;
    }

    @Override // a2.T, a2.InterfaceC0310v
    public final void e(j1.c cVar) {
        if (Boolean.TRUE.equals(this.f2829j.f3299a.f2462f)) {
            ((ArrayList) cVar.f5300b).add("wait_for_ready");
        }
        super.e(cVar);
    }

    @Override // a2.T, a2.InterfaceC0310v
    public final void g(Y1.m0 m0Var) {
        super.g(m0Var);
        synchronized (this.f2832m.f2839b) {
            try {
                O o3 = this.f2832m;
                if (o3.f2843g != null) {
                    boolean remove = o3.f2845i.remove(this);
                    if (!this.f2832m.h() && remove) {
                        O o4 = this.f2832m;
                        o4.d.b(o4.f2842f);
                        O o5 = this.f2832m;
                        if (o5.f2846j != null) {
                            o5.d.b(o5.f2843g);
                            this.f2832m.f2843g = null;
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f2832m.d.a();
    }

    @Override // a2.T
    public final void q(Y1.m0 m0Var) {
        for (AbstractC0203h abstractC0203h : this.f2831l) {
            abstractC0203h.m(m0Var);
        }
    }
}
