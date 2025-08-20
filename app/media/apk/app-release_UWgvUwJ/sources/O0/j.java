package O0;

import W0.z;
import y.V;
/* loaded from: classes.dex */
public final class j {

    /* renamed from: a  reason: collision with root package name */
    public final r f1227a;

    /* renamed from: b  reason: collision with root package name */
    public final int f1228b;

    /* renamed from: c  reason: collision with root package name */
    public final int f1229c;

    public j(Class cls, int i3, int i4) {
        this(r.a(cls), i3, i4);
    }

    public static j a(Class cls) {
        return new j(cls, 1, 0);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        if (!this.f1227a.equals(jVar.f1227a) || this.f1228b != jVar.f1228b || this.f1229c != jVar.f1229c) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return ((((this.f1227a.hashCode() ^ 1000003) * 1000003) ^ this.f1228b) * 1000003) ^ this.f1229c;
    }

    public final String toString() {
        String str;
        String str2;
        StringBuilder sb = new StringBuilder("Dependency{anInterface=");
        sb.append(this.f1227a);
        sb.append(", type=");
        int i3 = this.f1228b;
        if (i3 == 1) {
            str = "required";
        } else if (i3 == 0) {
            str = "optional";
        } else {
            str = "set";
        }
        sb.append(str);
        sb.append(", injection=");
        int i4 = this.f1229c;
        if (i4 != 0) {
            if (i4 != 1) {
                if (i4 == 2) {
                    str2 = "deferred";
                } else {
                    throw new AssertionError(V.d(i4, "Unsupported injection: "));
                }
            } else {
                str2 = "provider";
            }
        } else {
            str2 = "direct";
        }
        return z.h(sb, str2, "}");
    }

    public j(r rVar, int i3, int i4) {
        this.f1227a = rVar;
        this.f1228b = i3;
        this.f1229c = i4;
    }
}
