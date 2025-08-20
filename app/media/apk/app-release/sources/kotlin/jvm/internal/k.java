package kotlin.jvm.internal;
/* loaded from: classes.dex */
public final class k implements c {

    /* renamed from: a  reason: collision with root package name */
    public final Class f5348a;

    public k(Class jClass) {
        i.e(jClass, "jClass");
        this.f5348a = jClass;
    }

    @Override // kotlin.jvm.internal.c
    public final Class a() {
        return this.f5348a;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof k) {
            if (i.a(this.f5348a, ((k) obj).f5348a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f5348a.hashCode();
    }

    public final String toString() {
        return this.f5348a.toString() + " (Kotlin reflection is not available)";
    }
}
