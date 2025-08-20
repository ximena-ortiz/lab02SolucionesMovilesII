package D2;

import B2.H0;
import W0.z;
/* loaded from: classes.dex */
public final class m extends b {

    /* renamed from: n  reason: collision with root package name */
    public final int f434n;

    public m(int i3, int i4, u2.l lVar) {
        super(i3, lVar);
        this.f434n = i4;
        if (i4 != 1) {
            if (i3 >= 1) {
                return;
            }
            throw new IllegalArgumentException(z.e("Buffered channel capacity must be at least 1, but ", i3, " was specified").toString());
        }
        throw new IllegalArgumentException(("This implementation does not support suspension for senders, use " + kotlin.jvm.internal.o.a(b.class).b() + " instead").toString());
    }

    @Override // D2.b, D2.s
    public final Object c(Object obj) {
        j jVar;
        H0 h02;
        j2.i iVar = j2.i.f5311a;
        if (this.f434n == 3) {
            Object c3 = super.c(obj);
            if (!(c3 instanceof h) || (c3 instanceof g)) {
                return c3;
            }
            return iVar;
        }
        E0.d dVar = d.d;
        j jVar2 = (j) b.f401i.get(this);
        while (true) {
            long andIncrement = b.f398c.getAndIncrement(this);
            long j3 = andIncrement & 1152921504606846975L;
            boolean n3 = n(andIncrement, false);
            int i3 = d.f410b;
            long j4 = i3;
            long j5 = j3 / j4;
            int i4 = (int) (j3 % j4);
            if (jVar2.f672c != j5) {
                j a3 = b.a(this, j5, jVar2);
                if (a3 == null) {
                    if (n3) {
                        return new g(k());
                    }
                } else {
                    jVar = a3;
                }
            } else {
                jVar = jVar2;
            }
            int b3 = b.b(this, jVar, i4, obj, j3, dVar, n3);
            if (b3 != 0) {
                if (b3 != 1) {
                    if (b3 != 2) {
                        if (b3 != 3) {
                            if (b3 != 4) {
                                if (b3 == 5) {
                                    jVar.a();
                                }
                                jVar2 = jVar;
                            } else {
                                if (j3 < b.d.get(this)) {
                                    jVar.a();
                                }
                                return new g(k());
                            }
                        } else {
                            throw new IllegalStateException("unexpected");
                        }
                    } else if (n3) {
                        jVar.h();
                        return new g(k());
                    } else {
                        if (dVar instanceof H0) {
                            h02 = (H0) dVar;
                        } else {
                            h02 = null;
                        }
                        if (h02 != null) {
                            h02.c(jVar, i4 + i3);
                        }
                        g((jVar.f672c * j4) + i4);
                        return iVar;
                    }
                } else {
                    return iVar;
                }
            } else {
                jVar.a();
                return iVar;
            }
        }
    }

    @Override // D2.b
    public final boolean p() {
        if (this.f434n == 2) {
            return true;
        }
        return false;
    }
}
