package O0;
/* loaded from: classes.dex */
public final class r {

    /* renamed from: a  reason: collision with root package name */
    public final Class f1241a;

    /* renamed from: b  reason: collision with root package name */
    public final Class f1242b;

    public r(Class cls, Class cls2) {
        this.f1241a = cls;
        this.f1242b = cls2;
    }

    public static r a(Class cls) {
        return new r(q.class, cls);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || r.class != obj.getClass()) {
            return false;
        }
        r rVar = (r) obj;
        if (!this.f1242b.equals(rVar.f1242b)) {
            return false;
        }
        return this.f1241a.equals(rVar.f1241a);
    }

    public final int hashCode() {
        return this.f1241a.hashCode() + (this.f1242b.hashCode() * 31);
    }

    public final String toString() {
        Class cls = this.f1242b;
        Class cls2 = this.f1241a;
        if (cls2 == q.class) {
            return cls.getName();
        }
        return "@" + cls2.getName() + " " + cls.getName();
    }
}
