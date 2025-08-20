package T0;

import com.google.protobuf.AbstractC0482m;
/* renamed from: T0.g  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0109g implements Comparable {

    /* renamed from: a  reason: collision with root package name */
    public final AbstractC0482m f1653a;

    public C0109g(AbstractC0482m abstractC0482m) {
        this.f1653a = abstractC0482m;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return d1.r.c(this.f1653a, ((C0109g) obj).f1653a);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C0109g) {
            if (this.f1653a.equals(((C0109g) obj).f1653a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f1653a.hashCode();
    }

    public final String toString() {
        return "Blob { bytes=" + d1.r.j(this.f1653a) + " }";
    }
}
