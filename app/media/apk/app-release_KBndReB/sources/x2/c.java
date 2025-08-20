package x2;
/* loaded from: classes.dex */
public final class c extends a {
    static {
        new a((char) 1, (char) 0);
    }

    public final boolean equals(Object obj) {
        c cVar;
        char c3;
        char c4;
        if (obj instanceof c) {
            char c5 = this.f5949a;
            char c6 = this.f5950b;
            if (c5 < c6 || c5 == c6 || (c3 = (cVar = (c) obj).f5949a) < (c4 = cVar.f5950b) || c3 == c4) {
                c cVar2 = (c) obj;
                if (c5 != cVar2.f5949a || c6 != cVar2.f5950b) {
                }
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        char c3 = this.f5949a;
        char c4 = this.f5950b;
        if (c3 < c4 || c3 == c4) {
            return (c3 * 31) + c4;
        }
        return -1;
    }

    public final String toString() {
        return this.f5949a + ".." + this.f5950b;
    }
}
