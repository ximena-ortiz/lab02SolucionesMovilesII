package D2;

import B2.C0021l;
import B2.E;
import B2.H0;
import G2.u;
import G2.v;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import l2.InterfaceC0630i;
import m2.EnumC0635a;
import x0.AbstractC0832d;
/* loaded from: classes.dex */
public final class a implements H0 {

    /* renamed from: a  reason: collision with root package name */
    public Object f395a = d.f423p;

    /* renamed from: b  reason: collision with root package name */
    public C0021l f396b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ b f397c;

    public a(b bVar) {
        this.f397c = bVar;
    }

    public final Object a(E2.e eVar) {
        C0021l c0021l;
        Boolean bool;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = b.f402j;
        b bVar = this.f397c;
        j jVar = (j) atomicReferenceFieldUpdater.get(bVar);
        while (true) {
            bVar.getClass();
            if (bVar.n(b.f398c.get(bVar), true)) {
                this.f395a = d.f419l;
                Throwable j3 = bVar.j();
                if (j3 == null) {
                    return Boolean.FALSE;
                }
                int i3 = v.f673a;
                throw j3;
            }
            long andIncrement = b.d.getAndIncrement(bVar);
            long j4 = d.f410b;
            long j5 = andIncrement / j4;
            int i4 = (int) (andIncrement % j4);
            if (jVar.f672c != j5) {
                j i5 = bVar.i(j5, jVar);
                if (i5 == null) {
                    continue;
                } else {
                    jVar = i5;
                }
            }
            Object v3 = bVar.v(jVar, i4, andIncrement, null);
            E0.d dVar = d.f420m;
            if (v3 != dVar) {
                E0.d dVar2 = d.f422o;
                if (v3 == dVar2) {
                    if (andIncrement < bVar.l()) {
                        jVar.a();
                    }
                } else if (v3 == d.f421n) {
                    b bVar2 = this.f397c;
                    C0021l j6 = E.j(AbstractC0832d.t(eVar));
                    try {
                        this.f396b = j6;
                        c0021l = j6;
                        try {
                            Object v4 = bVar2.v(jVar, i4, andIncrement, this);
                            if (v4 == dVar) {
                                c(jVar, i4);
                            } else {
                                G2.p pVar = null;
                                InterfaceC0630i interfaceC0630i = c0021l.f148e;
                                u2.l lVar = bVar2.f407b;
                                if (v4 == dVar2) {
                                    if (andIncrement < bVar2.l()) {
                                        jVar.a();
                                    }
                                    j jVar2 = (j) b.f402j.get(bVar2);
                                    while (true) {
                                        if (bVar2.n(b.f398c.get(bVar2), true)) {
                                            C0021l c0021l2 = this.f396b;
                                            kotlin.jvm.internal.i.b(c0021l2);
                                            this.f396b = null;
                                            this.f395a = d.f419l;
                                            Throwable j7 = bVar.j();
                                            if (j7 == null) {
                                                c0021l2.resumeWith(Boolean.FALSE);
                                            } else {
                                                c0021l2.resumeWith(AbstractC0832d.n(j7));
                                            }
                                        } else {
                                            long andIncrement2 = b.d.getAndIncrement(bVar2);
                                            long j8 = d.f410b;
                                            long j9 = andIncrement2 / j8;
                                            int i6 = (int) (andIncrement2 % j8);
                                            if (jVar2.f672c != j9) {
                                                j i7 = bVar2.i(j9, jVar2);
                                                if (i7 != null) {
                                                    jVar2 = i7;
                                                }
                                            }
                                            u2.l lVar2 = lVar;
                                            Object v5 = bVar2.v(jVar2, i6, andIncrement2, this);
                                            if (v5 == d.f420m) {
                                                c(jVar2, i6);
                                                break;
                                            } else if (v5 == d.f422o) {
                                                if (andIncrement2 < bVar2.l()) {
                                                    jVar2.a();
                                                }
                                                lVar = lVar2;
                                            } else if (v5 != d.f421n) {
                                                jVar2.a();
                                                this.f395a = v5;
                                                this.f396b = null;
                                                bool = Boolean.TRUE;
                                                if (lVar2 != null) {
                                                    pVar = new G2.p(lVar2, v5, interfaceC0630i);
                                                }
                                            } else {
                                                throw new IllegalStateException("unexpected");
                                            }
                                        }
                                    }
                                } else {
                                    jVar.a();
                                    this.f395a = v4;
                                    this.f396b = null;
                                    bool = Boolean.TRUE;
                                    if (lVar != null) {
                                        pVar = new G2.p(lVar, v4, interfaceC0630i);
                                    }
                                }
                                c0021l.a(bool, pVar);
                            }
                            Object r3 = c0021l.r();
                            EnumC0635a enumC0635a = EnumC0635a.f5431a;
                            return r3;
                        } catch (Throwable th) {
                            th = th;
                            c0021l.z();
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        c0021l = j6;
                    }
                } else {
                    jVar.a();
                    this.f395a = v3;
                    return Boolean.TRUE;
                }
            } else {
                throw new IllegalStateException("unreachable");
            }
        }
    }

    @Override // B2.H0
    public final void c(u uVar, int i3) {
        C0021l c0021l = this.f396b;
        if (c0021l != null) {
            c0021l.c(uVar, i3);
        }
    }
}
