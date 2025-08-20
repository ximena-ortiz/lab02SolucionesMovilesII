package B2;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
/* loaded from: classes.dex */
public abstract class U implements Runnable, Comparable, O {
    private volatile Object _heap;

    /* renamed from: a  reason: collision with root package name */
    public long f106a;

    /* renamed from: b  reason: collision with root package name */
    public int f107b = -1;

    public U(long j3) {
        this.f106a = j3;
    }

    @Override // B2.O
    public final void a() {
        V v3;
        synchronized (this) {
            try {
                Object obj = this._heap;
                E0.d dVar = E.f82b;
                if (obj == dVar) {
                    return;
                }
                if (obj instanceof V) {
                    v3 = (V) obj;
                } else {
                    v3 = null;
                }
                if (v3 != null) {
                    v3.c(this);
                }
                this._heap = dVar;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final G2.y c() {
        Object obj = this._heap;
        if (obj instanceof G2.y) {
            return (G2.y) obj;
        }
        return null;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        int i3 = ((this.f106a - ((U) obj).f106a) > 0L ? 1 : ((this.f106a - ((U) obj).f106a) == 0L ? 0 : -1));
        if (i3 > 0) {
            return 1;
        }
        if (i3 < 0) {
            return -1;
        }
        return 0;
    }

    public final int d(long j3, V v3, W w3) {
        U u;
        boolean z3;
        synchronized (this) {
            if (this._heap == E.f82b) {
                return 2;
            }
            synchronized (v3) {
                U[] uArr = v3.f679a;
                if (uArr != null) {
                    u = uArr[0];
                } else {
                    u = null;
                }
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = W.f109f;
                w3.getClass();
                if (W.f111j.get(w3) != 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (z3) {
                    return 1;
                }
                if (u == null) {
                    v3.f108c = j3;
                } else {
                    long j4 = u.f106a;
                    if (j4 - j3 < 0) {
                        j3 = j4;
                    }
                    if (j3 - v3.f108c > 0) {
                        v3.f108c = j3;
                    }
                }
                long j5 = this.f106a;
                long j6 = v3.f108c;
                if (j5 - j6 < 0) {
                    this.f106a = j6;
                }
                v3.a(this);
                return 0;
            }
        }
    }

    public final void e(V v3) {
        if (this._heap != E.f82b) {
            this._heap = v3;
            return;
        }
        throw new IllegalArgumentException("Failed requirement.");
    }

    public String toString() {
        return "Delayed[nanos=" + this.f106a + ']';
    }
}
