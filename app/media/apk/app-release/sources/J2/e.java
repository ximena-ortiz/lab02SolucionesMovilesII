package j2;

import java.io.Serializable;
/* loaded from: classes.dex */
public final class e implements Serializable {

    /* renamed from: a  reason: collision with root package name */
    public final Throwable f5305a;

    public e(Throwable exception) {
        kotlin.jvm.internal.i.e(exception, "exception");
        this.f5305a = exception;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof e) {
            if (kotlin.jvm.internal.i.a(this.f5305a, ((e) obj).f5305a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f5305a.hashCode();
    }

    public final String toString() {
        return "Failure(" + this.f5305a + ')';
    }
}
