package B2;

import k2.C0602e;
/* loaded from: classes.dex */
public abstract class X extends A {

    /* renamed from: c  reason: collision with root package name */
    public long f112c;
    public boolean d;

    /* renamed from: e  reason: collision with root package name */
    public C0602e f113e;

    public final void g() {
        long j3 = this.f112c - 4294967296L;
        this.f112c = j3;
        if (j3 <= 0 && this.d) {
            shutdown();
        }
    }

    public abstract Thread h();

    public final void i(boolean z3) {
        long j3;
        long j4 = this.f112c;
        if (z3) {
            j3 = 4294967296L;
        } else {
            j3 = 1;
        }
        this.f112c = j3 + j4;
        if (!z3) {
            this.d = true;
        }
    }

    public final boolean j() {
        Object removeFirst;
        C0602e c0602e = this.f113e;
        if (c0602e == null) {
            return false;
        }
        if (c0602e.isEmpty()) {
            removeFirst = null;
        } else {
            removeFirst = c0602e.removeFirst();
        }
        L l3 = (L) removeFirst;
        if (l3 == null) {
            return false;
        }
        l3.run();
        return true;
    }

    public void k(long j3, U u) {
        F.f91k.p(j3, u);
    }

    public abstract void shutdown();
}
