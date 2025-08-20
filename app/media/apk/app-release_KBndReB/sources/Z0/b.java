package Z0;

import Y0.C0176c;
/* loaded from: classes.dex */
public final class b implements Comparable {
    public static final b d = new b(n.f2661b, h.b(), -1);

    /* renamed from: e  reason: collision with root package name */
    public static final C0176c f2634e = new C0176c(7);

    /* renamed from: a  reason: collision with root package name */
    public final n f2635a;

    /* renamed from: b  reason: collision with root package name */
    public final h f2636b;

    /* renamed from: c  reason: collision with root package name */
    public final int f2637c;

    public b(n nVar, h hVar, int i3) {
        if (nVar != null) {
            this.f2635a = nVar;
            if (hVar != null) {
                this.f2636b = hVar;
                this.f2637c = i3;
                return;
            }
            throw new NullPointerException("Null documentKey");
        }
        throw new NullPointerException("Null readTime");
    }

    public static b b(k kVar) {
        return new b(kVar.d, kVar.f2653a, -1);
    }

    @Override // java.lang.Comparable
    /* renamed from: a */
    public final int compareTo(b bVar) {
        int compareTo = this.f2635a.compareTo(bVar.f2635a);
        if (compareTo != 0) {
            return compareTo;
        }
        int compareTo2 = this.f2636b.compareTo(bVar.f2636b);
        if (compareTo2 != 0) {
            return compareTo2;
        }
        return Integer.compare(this.f2637c, bVar.f2637c);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (this.f2635a.equals(bVar.f2635a) && this.f2636b.equals(bVar.f2636b) && this.f2637c == bVar.f2637c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.f2635a.f2662a.hashCode() ^ 1000003) * 1000003) ^ this.f2636b.f2648a.hashCode()) * 1000003) ^ this.f2637c;
    }

    public final String toString() {
        return "IndexOffset{readTime=" + this.f2635a + ", documentKey=" + this.f2636b + ", largestBatchId=" + this.f2637c + "}";
    }
}
