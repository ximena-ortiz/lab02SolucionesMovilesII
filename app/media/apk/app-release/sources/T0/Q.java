package T0;
/* loaded from: classes.dex */
public final class Q {

    /* renamed from: g  reason: collision with root package name */
    public static final Q f1622g = new Q(0, 0, 0, 0, null, 3);

    /* renamed from: a  reason: collision with root package name */
    public final int f1623a;

    /* renamed from: b  reason: collision with root package name */
    public final int f1624b;

    /* renamed from: c  reason: collision with root package name */
    public final long f1625c;
    public final long d;

    /* renamed from: e  reason: collision with root package name */
    public final int f1626e;

    /* renamed from: f  reason: collision with root package name */
    public final H f1627f;

    public Q(int i3, int i4, long j3, long j4, H h3, int i5) {
        this.f1623a = i3;
        this.f1624b = i4;
        this.f1625c = j3;
        this.d = j4;
        this.f1626e = i5;
        this.f1627f = h3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || Q.class != obj.getClass()) {
            return false;
        }
        Q q3 = (Q) obj;
        if (this.f1623a != q3.f1623a || this.f1624b != q3.f1624b || this.f1625c != q3.f1625c || this.d != q3.d || this.f1626e != q3.f1626e) {
            return false;
        }
        H h3 = q3.f1627f;
        H h4 = this.f1627f;
        if (h4 != null) {
            return h4.equals(h3);
        }
        if (h3 == null) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i3;
        long j3 = this.f1625c;
        long j4 = this.d;
        int g3 = (y.V.g(this.f1626e) + (((((((this.f1623a * 31) + this.f1624b) * 31) + ((int) (j3 ^ (j3 >>> 32)))) * 31) + ((int) (j4 ^ (j4 >>> 32)))) * 31)) * 31;
        H h3 = this.f1627f;
        if (h3 != null) {
            i3 = h3.hashCode();
        } else {
            i3 = 0;
        }
        return g3 + i3;
    }
}
