package y0;

import android.os.Parcel;
import android.os.Parcelable;
import f0.AbstractC0557a;
import java.util.Arrays;
import w0.AbstractC0822g;
/* renamed from: y0.p  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0883p extends AbstractC0557a {
    public static final Parcelable.Creator<C0883p> CREATOR = new C0866F(7);

    /* renamed from: a  reason: collision with root package name */
    public final int f6255a;

    /* renamed from: b  reason: collision with root package name */
    public final Float f6256b;

    public C0883p(int i3, Float f3) {
        boolean z3 = true;
        if (i3 != 1 && (f3 == null || f3.floatValue() < 0.0f)) {
            z3 = false;
        }
        com.google.android.gms.common.internal.F.a("Invalid PatternItem: type=" + i3 + " length=" + f3, z3);
        this.f6255a = i3;
        this.f6256b = f3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0883p)) {
            return false;
        }
        C0883p c0883p = (C0883p) obj;
        if (this.f6255a == c0883p.f6255a && com.google.android.gms.common.internal.F.k(this.f6256b, c0883p.f6256b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f6255a), this.f6256b});
    }

    public String toString() {
        return "[PatternItem: type=" + this.f6255a + " length=" + this.f6256b + "]";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int H2 = AbstractC0822g.H(20293, parcel);
        AbstractC0822g.N(parcel, 2, 4);
        parcel.writeInt(this.f6255a);
        AbstractC0822g.v(parcel, 3, this.f6256b);
        AbstractC0822g.L(H2, parcel);
    }
}
