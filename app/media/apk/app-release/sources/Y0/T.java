package Y0;

import W1.C0173z;
import android.database.Cursor;
import android.database.sqlite.SQLiteStatement;
import com.google.protobuf.AbstractC0482m;
import com.google.protobuf.F0;
import java.util.Iterator;
import n1.w0;
import n1.x0;
import n1.z0;
import p0.AbstractC0708h;
/* loaded from: classes.dex */
public final class T implements V {

    /* renamed from: a  reason: collision with root package name */
    public final O f2314a;

    /* renamed from: b  reason: collision with root package name */
    public final D1.i f2315b;

    /* renamed from: c  reason: collision with root package name */
    public int f2316c;
    public long d;

    /* renamed from: e  reason: collision with root package name */
    public Z0.n f2317e = Z0.n.f2661b;

    /* renamed from: f  reason: collision with root package name */
    public long f2318f;

    public T(O o3, D1.i iVar) {
        this.f2314a = o3;
        this.f2315b = iVar;
    }

    @Override // Y0.V
    public final Q0.e a(int i3) {
        Q0.e eVar = Z0.h.f2647c;
        A1.b p02 = this.f2314a.p0("SELECT path FROM target_documents WHERE target_id = ?");
        p02.F(Integer.valueOf(i3));
        Cursor k02 = p02.k0();
        while (k02.moveToNext()) {
            try {
                eVar = eVar.f(new Z0.h(n1.C.m(k02.getString(0))));
            } catch (Throwable th) {
                if (k02 != null) {
                    try {
                        k02.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        }
        k02.close();
        return eVar;
    }

    @Override // Y0.V
    public final void b(Q0.e eVar, int i3) {
        O o3 = this.f2314a;
        SQLiteStatement compileStatement = o3.f2303k.compileStatement("INSERT OR IGNORE INTO target_documents (target_id, path) VALUES (?, ?)");
        Iterator it = eVar.iterator();
        while (true) {
            Q0.d dVar = (Q0.d) it;
            if (((Iterator) dVar.f1312b).hasNext()) {
                Z0.h hVar = (Z0.h) dVar.next();
                Object[] objArr = {Integer.valueOf(i3), n1.C.p(hVar.f2648a)};
                compileStatement.clearBindings();
                O.l0(compileStatement, objArr);
                compileStatement.executeUpdateDelete();
                o3.f2301i.a(hVar);
            } else {
                return;
            }
        }
    }

    @Override // Y0.V
    public final Z0.n c() {
        return this.f2317e;
    }

    @Override // Y0.V
    public final void d(W w3) {
        l(w3);
        int i3 = this.f2316c;
        int i4 = w3.f2320b;
        if (i4 > i3) {
            this.f2316c = i4;
        }
        long j3 = this.d;
        long j4 = w3.f2321c;
        if (j4 > j3) {
            this.d = j4;
        }
        this.f2318f++;
        m();
    }

    @Override // Y0.V
    public final void e(Q0.e eVar, int i3) {
        O o3 = this.f2314a;
        SQLiteStatement compileStatement = o3.f2303k.compileStatement("DELETE FROM target_documents WHERE target_id = ? AND path = ?");
        Iterator it = eVar.iterator();
        while (true) {
            Q0.d dVar = (Q0.d) it;
            if (((Iterator) dVar.f1312b).hasNext()) {
                Z0.h hVar = (Z0.h) dVar.next();
                Object[] objArr = {Integer.valueOf(i3), n1.C.p(hVar.f2648a)};
                compileStatement.clearBindings();
                O.l0(compileStatement, objArr);
                compileStatement.executeUpdateDelete();
                o3.f2301i.a(hVar);
            } else {
                return;
            }
        }
    }

    @Override // Y0.V
    public final void f(W w3) {
        boolean z3;
        l(w3);
        int i3 = this.f2316c;
        int i4 = w3.f2320b;
        boolean z4 = true;
        if (i4 > i3) {
            this.f2316c = i4;
            z3 = true;
        } else {
            z3 = false;
        }
        long j3 = this.d;
        long j4 = w3.f2321c;
        if (j4 > j3) {
            this.d = j4;
        } else {
            z4 = z3;
        }
        if (z4) {
            m();
        }
    }

    @Override // Y0.V
    public final void g(Z0.n nVar) {
        this.f2317e = nVar;
        m();
    }

    @Override // Y0.V
    public final void h(int i3) {
        this.f2314a.o0("DELETE FROM target_documents WHERE target_id = ?", Integer.valueOf(i3));
    }

    @Override // Y0.V
    public final int i() {
        return this.f2316c;
    }

    @Override // Y0.V
    public final W j(W0.I i3) {
        String b3 = i3.b();
        A1.b p02 = this.f2314a.p0("SELECT target_proto FROM targets WHERE canonical_id = ?");
        p02.F(b3);
        Cursor k02 = p02.k0();
        W w3 = null;
        while (k02.moveToNext()) {
            try {
                W k3 = k(k02.getBlob(0));
                if (i3.equals(k3.f2319a)) {
                    w3 = k3;
                }
            } catch (Throwable th) {
                if (k02 != null) {
                    try {
                        k02.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        }
        k02.close();
        return w3;
    }

    public final W k(byte[] bArr) {
        try {
            return this.f2315b.l(b1.g.M(bArr));
        } catch (com.google.protobuf.Q e3) {
            AbstractC0708h.r("TargetData failed to parse: %s", e3);
            throw null;
        }
    }

    public final void l(W w3) {
        W0.I i3 = w3.f2319a;
        String b3 = i3.b();
        Z0.n nVar = w3.f2322e;
        J0.q qVar = nVar.f2662a;
        D1.i iVar = this.f2315b;
        iVar.getClass();
        A a3 = A.f2256a;
        A a4 = w3.d;
        AbstractC0708h.B("Only queries with purpose %s may be stored, got %s", a3.equals(a4), a3, a4);
        b1.e L3 = b1.g.L();
        L3.d();
        int i4 = w3.f2320b;
        b1.g.z((b1.g) L3.f4420b, i4);
        L3.d();
        long j3 = w3.f2321c;
        b1.g.C((b1.g) L3.f4420b, j3);
        C0173z c0173z = (C0173z) iVar.f393b;
        F0 P2 = C0173z.P(w3.f2323f.f2662a);
        L3.d();
        b1.g.x((b1.g) L3.f4420b, P2);
        F0 P3 = C0173z.P(nVar.f2662a);
        L3.d();
        b1.g.A((b1.g) L3.f4420b, P3);
        L3.d();
        AbstractC0482m abstractC0482m = w3.f2324g;
        b1.g.B((b1.g) L3.f4420b, abstractC0482m);
        if (i3.f()) {
            w0 z3 = x0.z();
            String O2 = C0173z.O((Z0.f) c0173z.f2207b, i3.d);
            z3.d();
            x0.v((x0) z3.f4420b, O2);
            L3.d();
            b1.g.w((b1.g) L3.f4420b, (x0) z3.b());
        } else {
            z0 N2 = c0173z.N(i3);
            L3.d();
            b1.g.v((b1.g) L3.f4420b, N2);
        }
        this.f2314a.o0("INSERT OR REPLACE INTO targets (target_id, canonical_id, snapshot_version_seconds, snapshot_version_nanos, resume_token, last_listen_sequence_number, target_proto) VALUES (?, ?, ?, ?, ?, ?, ?)", Integer.valueOf(i4), b3, Long.valueOf(qVar.f780a), Integer.valueOf(qVar.f781b), abstractC0482m.u(), Long.valueOf(j3), ((b1.g) L3.b()).d());
    }

    public final void m() {
        this.f2314a.o0("UPDATE target_globals SET highest_target_id = ?, highest_listen_sequence_number = ?, last_remote_snapshot_version_seconds = ?, last_remote_snapshot_version_nanos = ?, target_count = ?", Integer.valueOf(this.f2316c), Long.valueOf(this.d), Long.valueOf(this.f2317e.f2662a.f780a), Integer.valueOf(this.f2317e.f2662a.f781b), Long.valueOf(this.f2318f));
    }
}
