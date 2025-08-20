package e1;

import java.util.ArrayList;
/* renamed from: e1.a  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0547a {

    /* renamed from: a  reason: collision with root package name */
    public final String f4773a;

    /* renamed from: b  reason: collision with root package name */
    public final ArrayList f4774b;

    public C0547a(String str, ArrayList arrayList) {
        if (str != null) {
            this.f4773a = str;
            this.f4774b = arrayList;
            return;
        }
        throw new NullPointerException("Null userAgent");
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0547a)) {
            return false;
        }
        C0547a c0547a = (C0547a) obj;
        if (this.f4773a.equals(c0547a.f4773a) && this.f4774b.equals(c0547a.f4774b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f4773a.hashCode() ^ 1000003) * 1000003) ^ this.f4774b.hashCode();
    }

    public final String toString() {
        return "HeartBeatResult{userAgent=" + this.f4773a + ", usedDates=" + this.f4774b + "}";
    }
}
