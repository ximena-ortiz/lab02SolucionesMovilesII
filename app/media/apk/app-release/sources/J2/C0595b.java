package j2;
/* renamed from: j2.b  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0595b implements Comparable {

    /* renamed from: b  reason: collision with root package name */
    public static final C0595b f5301b = new C0595b();

    /* renamed from: a  reason: collision with root package name */
    public final int f5302a;

    /* JADX WARN: Type inference failed for: r0v0, types: [x2.f, x2.d] */
    /* JADX WARN: Type inference failed for: r0v3, types: [x2.f, x2.d] */
    /* JADX WARN: Type inference failed for: r0v5, types: [x2.f, x2.d] */
    public C0595b() {
        if (new x2.d(0, 255, 1).f(1) && new x2.d(0, 255, 1).f(9) && new x2.d(0, 255, 1).f(24)) {
            this.f5302a = 67864;
            return;
        }
        throw new IllegalArgumentException("Version components are out of range: 1.9.24".toString());
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        C0595b other = (C0595b) obj;
        kotlin.jvm.internal.i.e(other, "other");
        return this.f5302a - other.f5302a;
    }

    public final boolean equals(Object obj) {
        C0595b c0595b;
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0595b) {
            c0595b = (C0595b) obj;
        } else {
            c0595b = null;
        }
        if (c0595b != null && this.f5302a == c0595b.f5302a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f5302a;
    }

    public final String toString() {
        return "1.9.24";
    }
}
