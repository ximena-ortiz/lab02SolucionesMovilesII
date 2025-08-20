package V0;

import Z0.n;
/* loaded from: classes.dex */
public final class e implements c {

    /* renamed from: a  reason: collision with root package name */
    public final String f1741a;

    /* renamed from: b  reason: collision with root package name */
    public final int f1742b;

    /* renamed from: c  reason: collision with root package name */
    public final n f1743c;
    public final int d;

    /* renamed from: e  reason: collision with root package name */
    public final long f1744e;

    public e(String str, int i3, n nVar, int i4, long j3) {
        this.f1741a = str;
        this.f1742b = i3;
        this.f1743c = nVar;
        this.d = i4;
        this.f1744e = j3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || e.class != obj.getClass()) {
            return false;
        }
        e eVar = (e) obj;
        if (this.f1742b != eVar.f1742b || this.d != eVar.d || this.f1744e != eVar.f1744e || !this.f1741a.equals(eVar.f1741a)) {
            return false;
        }
        return this.f1743c.equals(eVar.f1743c);
    }

    public final int hashCode() {
        long j3 = this.f1744e;
        return this.f1743c.f2662a.hashCode() + (((((((this.f1741a.hashCode() * 31) + this.f1742b) * 31) + this.d) * 31) + ((int) (j3 ^ (j3 >>> 32)))) * 31);
    }
}
