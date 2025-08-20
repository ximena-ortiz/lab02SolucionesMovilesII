package c1;

import Y0.W;
import Y1.m0;
import java.util.Locale;
import p0.AbstractC0708h;
/* renamed from: c1.r  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0400r implements InterfaceC0404v {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ C0402t f3762a;

    public C0400r(C0402t c0402t) {
        this.f3762a = c0402t;
    }

    @Override // c1.InterfaceC0404v
    public final void a() {
        C0402t c0402t = this.f3762a;
        for (W w3 : c0402t.f3768f.values()) {
            c0402t.f(w3);
        }
    }

    @Override // c1.InterfaceC0404v
    public final void b(m0 m0Var) {
        boolean z3;
        C0402t c0402t = this.f3762a;
        c0402t.getClass();
        boolean z4 = true;
        if (m0Var.e()) {
            AbstractC0708h.B("Watch stream was stopped gracefully while still needed.", !c0402t.g(), new Object[0]);
        }
        c0402t.f3773k = null;
        boolean g3 = c0402t.g();
        C0399q c0399q = c0402t.f3769g;
        if (g3) {
            if (c0399q.f3757a == 2) {
                c0399q.d(1);
                if (c0399q.f3758b == 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                AbstractC0708h.B("watchStreamFailures must be 0", z3, new Object[0]);
                if (((A1.b) c0399q.d) != null) {
                    z4 = false;
                }
                AbstractC0708h.B("onlineStateTimer must be null", z4, new Object[0]);
            } else {
                int i3 = c0399q.f3758b + 1;
                c0399q.f3758b = i3;
                if (i3 >= 1) {
                    A1.b bVar = (A1.b) c0399q.d;
                    if (bVar != null) {
                        bVar.G();
                        c0399q.d = null;
                    }
                    Locale locale = Locale.ENGLISH;
                    c0399q.c("Connection failed 1 times. Most recent error: " + m0Var);
                    c0399q.d(3);
                }
            }
            c0402t.i();
            return;
        }
        c0399q.e(1);
    }
}
