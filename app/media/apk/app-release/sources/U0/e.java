package U0;

import W0.z;
/* loaded from: classes.dex */
public final class e {

    /* renamed from: b  reason: collision with root package name */
    public static final e f1730b = new e(null);

    /* renamed from: a  reason: collision with root package name */
    public final String f1731a;

    public e(String str) {
        this.f1731a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || e.class != obj.getClass()) {
            return false;
        }
        String str = ((e) obj).f1731a;
        String str2 = this.f1731a;
        if (str2 != null) {
            return str2.equals(str);
        }
        if (str == null) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f1731a;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    public final String toString() {
        return z.h(new StringBuilder("User(uid:"), this.f1731a, ")");
    }
}
