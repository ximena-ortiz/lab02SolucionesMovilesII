package X0;

import Z0.h;
import d1.r;
import java.util.Arrays;
/* loaded from: classes.dex */
public final class a implements Comparable {

    /* renamed from: a  reason: collision with root package name */
    public final int f2236a;

    /* renamed from: b  reason: collision with root package name */
    public final h f2237b;

    /* renamed from: c  reason: collision with root package name */
    public final byte[] f2238c;
    public final byte[] d;

    public a(int i3, h hVar, byte[] bArr, byte[] bArr2) {
        this.f2236a = i3;
        if (hVar != null) {
            this.f2237b = hVar;
            if (bArr != null) {
                this.f2238c = bArr;
                if (bArr2 != null) {
                    this.d = bArr2;
                    return;
                }
                throw new NullPointerException("Null directionalValue");
            }
            throw new NullPointerException("Null arrayValue");
        }
        throw new NullPointerException("Null documentKey");
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        a aVar = (a) obj;
        int compare = Integer.compare(this.f2236a, aVar.f2236a);
        if (compare == 0) {
            int compareTo = this.f2237b.compareTo(aVar.f2237b);
            if (compareTo == 0) {
                int b3 = r.b(this.f2238c, aVar.f2238c);
                if (b3 == 0) {
                    return r.b(this.d, aVar.d);
                }
                return b3;
            }
            return compareTo;
        }
        return compare;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        if (this.f2236a == aVar.f2236a && this.f2237b.equals(aVar.f2237b) && Arrays.equals(this.f2238c, aVar.f2238c) && Arrays.equals(this.d, aVar.d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return ((((((this.f2236a ^ 1000003) * 1000003) ^ this.f2237b.f2648a.hashCode()) * 1000003) ^ Arrays.hashCode(this.f2238c)) * 1000003) ^ Arrays.hashCode(this.d);
    }

    public final String toString() {
        return "IndexEntry{indexId=" + this.f2236a + ", documentKey=" + this.f2237b + ", arrayValue=" + Arrays.toString(this.f2238c) + ", directionalValue=" + Arrays.toString(this.d) + "}";
    }
}
