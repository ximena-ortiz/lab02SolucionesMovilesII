package N;
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    public final K.b f1074a;

    /* renamed from: b  reason: collision with root package name */
    public final b f1075b;

    /* renamed from: c  reason: collision with root package name */
    public final b f1076c;

    public c(K.b bVar, b bVar2, b bVar3) {
        this.f1074a = bVar;
        this.f1075b = bVar2;
        this.f1076c = bVar3;
        if (bVar.b() == 0 && bVar.a() == 0) {
            throw new IllegalArgumentException("Bounds must be non zero");
        }
        if (bVar.f783a != 0 && bVar.f784b != 0) {
            throw new IllegalArgumentException("Bounding rectangle must start at the top or left window edge for folding features");
        }
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!c.class.equals(cls)) {
            return false;
        }
        kotlin.jvm.internal.i.c(obj, "null cannot be cast to non-null type androidx.window.layout.HardwareFoldingFeature");
        c cVar = (c) obj;
        if (kotlin.jvm.internal.i.a(this.f1074a, cVar.f1074a) && kotlin.jvm.internal.i.a(this.f1075b, cVar.f1075b) && kotlin.jvm.internal.i.a(this.f1076c, cVar.f1076c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = this.f1075b.hashCode();
        return this.f1076c.hashCode() + ((hashCode + (this.f1074a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return c.class.getSimpleName() + " { " + this.f1074a + ", type=" + this.f1075b + ", state=" + this.f1076c + " }";
    }
}
