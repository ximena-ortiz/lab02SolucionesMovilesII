package Z0;

import y.V;
/* loaded from: classes.dex */
public final class d implements Comparable {

    /* renamed from: a  reason: collision with root package name */
    public final j f2640a;

    /* renamed from: b  reason: collision with root package name */
    public final int f2641b;

    public d(int i3, j jVar) {
        if (jVar != null) {
            this.f2640a = jVar;
            if (i3 != 0) {
                this.f2641b = i3;
                return;
            }
            throw new NullPointerException("Null kind");
        }
        throw new NullPointerException("Null fieldPath");
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        d dVar = (d) obj;
        int compareTo = this.f2640a.compareTo(dVar.f2640a);
        if (compareTo == 0) {
            return V.b(this.f2641b, dVar.f2641b);
        }
        return compareTo;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        if (this.f2640a.equals(dVar.f2640a) && V.c(this.f2641b, dVar.f2641b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f2640a.hashCode() ^ 1000003) * 1000003) ^ V.g(this.f2641b);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Segment{fieldPath=");
        sb.append(this.f2640a);
        sb.append(", kind=");
        int i3 = this.f2641b;
        if (i3 != 1) {
            if (i3 != 2) {
                if (i3 != 3) {
                    str = "null";
                } else {
                    str = "CONTAINS";
                }
            } else {
                str = "DESCENDING";
            }
        } else {
            str = "ASCENDING";
        }
        sb.append(str);
        sb.append("}");
        return sb.toString();
    }
}
