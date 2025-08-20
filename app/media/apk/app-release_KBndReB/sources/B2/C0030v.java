package B2;
/* renamed from: B2.v  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0030v {

    /* renamed from: a  reason: collision with root package name */
    public final Object f174a;

    /* renamed from: b  reason: collision with root package name */
    public final u2.l f175b;

    public C0030v(Object obj, u2.l lVar) {
        this.f174a = obj;
        this.f175b = lVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0030v)) {
            return false;
        }
        C0030v c0030v = (C0030v) obj;
        if (kotlin.jvm.internal.i.a(this.f174a, c0030v.f174a) && kotlin.jvm.internal.i.a(this.f175b, c0030v.f175b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        Object obj = this.f174a;
        if (obj == null) {
            hashCode = 0;
        } else {
            hashCode = obj.hashCode();
        }
        return this.f175b.hashCode() + (hashCode * 31);
    }

    public final String toString() {
        return "CompletedWithCancellation(result=" + this.f174a + ", onCancellation=" + this.f175b + ')';
    }
}
