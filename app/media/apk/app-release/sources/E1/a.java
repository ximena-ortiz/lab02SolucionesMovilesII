package E1;

import W0.z;
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    public final String f500a;

    /* renamed from: b  reason: collision with root package name */
    public final String f501b;

    /* renamed from: c  reason: collision with root package name */
    public final String f502c;

    public a(String str, String str2) {
        this.f500a = str;
        this.f501b = null;
        this.f502c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || a.class != obj.getClass()) {
            return false;
        }
        a aVar = (a) obj;
        if (!this.f500a.equals(aVar.f500a)) {
            return false;
        }
        return this.f502c.equals(aVar.f502c);
    }

    public final int hashCode() {
        return this.f502c.hashCode() + (this.f500a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DartEntrypoint( bundle path: ");
        sb.append(this.f500a);
        sb.append(", function: ");
        return z.h(sb, this.f502c, " )");
    }

    public a(String str, String str2, String str3) {
        this.f500a = str;
        this.f501b = str2;
        this.f502c = str3;
    }
}
