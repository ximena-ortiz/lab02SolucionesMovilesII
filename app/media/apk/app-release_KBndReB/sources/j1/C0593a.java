package j1;

import W0.z;
/* renamed from: j1.a  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0593a {

    /* renamed from: a  reason: collision with root package name */
    public final String f5294a;

    /* renamed from: b  reason: collision with root package name */
    public final String f5295b;

    public C0593a(String str, String str2) {
        this.f5294a = str;
        if (str2 != null) {
            this.f5295b = str2;
            return;
        }
        throw new NullPointerException("Null version");
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0593a)) {
            return false;
        }
        C0593a c0593a = (C0593a) obj;
        if (this.f5294a.equals(c0593a.f5294a) && this.f5295b.equals(c0593a.f5295b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f5294a.hashCode() ^ 1000003) * 1000003) ^ this.f5295b.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LibraryVersion{libraryName=");
        sb.append(this.f5294a);
        sb.append(", version=");
        return z.h(sb, this.f5295b, "}");
    }
}
