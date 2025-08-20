package T0;
/* loaded from: classes.dex */
public final class L implements Comparable {

    /* renamed from: a  reason: collision with root package name */
    public final double f1614a;

    /* renamed from: b  reason: collision with root package name */
    public final double f1615b;

    public L(double d, double d3) {
        if (!Double.isNaN(d) && d >= -90.0d && d <= 90.0d) {
            if (!Double.isNaN(d3) && d3 >= -180.0d && d3 <= 180.0d) {
                this.f1614a = d;
                this.f1615b = d3;
                return;
            }
            throw new IllegalArgumentException("Longitude must be in the range of [-180, 180]");
        }
        throw new IllegalArgumentException("Latitude must be in the range of [-90, 90]");
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        L l3 = (L) obj;
        double d = l3.f1614a;
        X1.b bVar = d1.r.f4677a;
        int q3 = n1.C.q(this.f1614a, d);
        if (q3 == 0) {
            return n1.C.q(this.f1615b, l3.f1615b);
        }
        return q3;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof L)) {
            return false;
        }
        L l3 = (L) obj;
        if (this.f1614a != l3.f1614a || this.f1615b != l3.f1615b) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        long doubleToLongBits = Double.doubleToLongBits(this.f1614a);
        long doubleToLongBits2 = Double.doubleToLongBits(this.f1615b);
        return (((int) (doubleToLongBits ^ (doubleToLongBits >>> 32))) * 31) + ((int) ((doubleToLongBits2 >>> 32) ^ doubleToLongBits2));
    }

    public final String toString() {
        return "GeoPoint { latitude=" + this.f1614a + ", longitude=" + this.f1615b + " }";
    }
}
