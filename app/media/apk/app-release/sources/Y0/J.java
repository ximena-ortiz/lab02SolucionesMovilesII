package Y0;

import W1.C0173z;
import p0.AbstractC0708h;
/* loaded from: classes.dex */
public final class J implements B {

    /* renamed from: a  reason: collision with root package name */
    public final O f2286a;

    /* renamed from: b  reason: collision with root package name */
    public W0.x f2287b;

    /* renamed from: c  reason: collision with root package name */
    public long f2288c = -1;
    public final r d;

    /* renamed from: g  reason: collision with root package name */
    public C0173z f2289g;

    public J(O o3, W0.x xVar) {
        this.f2286a = o3;
        this.d = new r(this, xVar);
    }

    @Override // Y0.B
    public final void A(Z0.h hVar) {
        a(hVar);
    }

    public final void a(Z0.h hVar) {
        this.f2286a.o0("INSERT OR REPLACE INTO target_documents (target_id, path, sequence_number) VALUES (0, ?, ?)", n1.C.p(hVar.f2648a), Long.valueOf(o()));
    }

    @Override // Y0.B
    public final void d(W w3) {
        this.f2286a.f2298f.f(w3.b(o()));
    }

    @Override // Y0.B
    public final void k(Z0.h hVar) {
        a(hVar);
    }

    @Override // Y0.B
    public final long o() {
        boolean z3;
        if (this.f2288c != -1) {
            z3 = true;
        } else {
            z3 = false;
        }
        AbstractC0708h.B("Attempting to get a sequence number outside of a transaction", z3, new Object[0]);
        return this.f2288c;
    }

    @Override // Y0.B
    public final void r() {
        boolean z3;
        if (this.f2288c != -1) {
            z3 = true;
        } else {
            z3 = false;
        }
        AbstractC0708h.B("Committing a transaction without having started one", z3, new Object[0]);
        this.f2288c = -1L;
    }

    @Override // Y0.B
    public final void t(C0173z c0173z) {
        this.f2289g = c0173z;
    }

    @Override // Y0.B
    public final void u(Z0.h hVar) {
        a(hVar);
    }

    @Override // Y0.B
    public final void w() {
        boolean z3;
        if (this.f2288c == -1) {
            z3 = true;
        } else {
            z3 = false;
        }
        AbstractC0708h.B("Starting a transaction without committing the previous one", z3, new Object[0]);
        W0.x xVar = this.f2287b;
        long j3 = xVar.f1906a + 1;
        xVar.f1906a = j3;
        this.f2288c = j3;
    }

    @Override // Y0.B
    public final void z(Z0.h hVar) {
        a(hVar);
    }
}
