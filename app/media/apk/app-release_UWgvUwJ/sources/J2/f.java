package j2;

import java.io.Serializable;
/* loaded from: classes.dex */
public final class f implements Serializable {

    /* renamed from: a  reason: collision with root package name */
    public final Object f5306a;

    public static final Throwable a(Object obj) {
        if (obj instanceof e) {
            return ((e) obj).f5305a;
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof f)) {
            return false;
        }
        if (!kotlin.jvm.internal.i.a(this.f5306a, ((f) obj).f5306a)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        Object obj = this.f5306a;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public final String toString() {
        Object obj = this.f5306a;
        if (obj instanceof e) {
            return ((e) obj).toString();
        }
        return "Success(" + obj + ')';
    }
}
