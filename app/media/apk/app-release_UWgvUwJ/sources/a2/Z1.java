package a2;

import java.util.Arrays;
import java.util.Map;
import p0.AbstractC0708h;
import x0.AbstractC0832d;
/* loaded from: classes.dex */
public final class Z1 {

    /* renamed from: a  reason: collision with root package name */
    public final String f3055a;

    /* renamed from: b  reason: collision with root package name */
    public final Map f3056b;

    public Z1(Map map, String str) {
        AbstractC0832d.h(str, "policyName");
        this.f3055a = str;
        AbstractC0832d.h(map, "rawConfigValue");
        this.f3056b = map;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof Z1)) {
            return false;
        }
        Z1 z12 = (Z1) obj;
        if (!this.f3055a.equals(z12.f3055a) || !this.f3056b.equals(z12.f3056b)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f3055a, this.f3056b});
    }

    public final String toString() {
        E0.f X2 = AbstractC0708h.X(this);
        X2.a(this.f3055a, "policyName");
        X2.a(this.f3056b, "rawConfigValue");
        return X2.toString();
    }
}
