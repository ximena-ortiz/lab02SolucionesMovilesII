package o;
/* loaded from: classes.dex */
public final class b {

    /* renamed from: e  reason: collision with root package name */
    public static final b f5528e = new b(0, 0, 0, 0);

    /* renamed from: a  reason: collision with root package name */
    public final int f5529a;

    /* renamed from: b  reason: collision with root package name */
    public final int f5530b;

    /* renamed from: c  reason: collision with root package name */
    public final int f5531c;
    public final int d;

    public b(int i3, int i4, int i5, int i6) {
        this.f5529a = i3;
        this.f5530b = i4;
        this.f5531c = i5;
        this.d = i6;
    }

    public static b a(int i3, int i4, int i5, int i6) {
        if (i3 == 0 && i4 == 0 && i5 == 0 && i6 == 0) {
            return f5528e;
        }
        return new b(i3, i4, i5, i6);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || b.class != obj.getClass()) {
            return false;
        }
        b bVar = (b) obj;
        if (this.d == bVar.d && this.f5529a == bVar.f5529a && this.f5531c == bVar.f5531c && this.f5530b == bVar.f5530b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (((((this.f5529a * 31) + this.f5530b) * 31) + this.f5531c) * 31) + this.d;
    }

    public final String toString() {
        return "Insets{left=" + this.f5529a + ", top=" + this.f5530b + ", right=" + this.f5531c + ", bottom=" + this.d + '}';
    }
}
