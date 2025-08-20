package Z;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.F;
import f0.AbstractC0557a;
import java.util.Arrays;
import w0.AbstractC0822g;
/* loaded from: classes.dex */
public final class d extends AbstractC0557a {
    public static final Parcelable.Creator<d> CREATOR = new Y.b(11);

    /* renamed from: a  reason: collision with root package name */
    public final boolean f2596a;

    /* renamed from: b  reason: collision with root package name */
    public final byte[] f2597b;

    /* renamed from: c  reason: collision with root package name */
    public final String f2598c;

    public d(boolean z3, byte[] bArr, String str) {
        if (z3) {
            F.h(bArr);
            F.h(str);
        }
        this.f2596a = z3;
        this.f2597b = bArr;
        this.f2598c = str;
    }

    public final boolean equals(Object obj) {
        String str;
        String str2;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        if (this.f2596a == dVar.f2596a && Arrays.equals(this.f2597b, dVar.f2597b) && ((str = this.f2598c) == (str2 = dVar.f2598c) || (str != null && str.equals(str2)))) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f2597b) + (Arrays.hashCode(new Object[]{Boolean.valueOf(this.f2596a), this.f2598c}) * 31);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int H2 = AbstractC0822g.H(20293, parcel);
        AbstractC0822g.N(parcel, 1, 4);
        parcel.writeInt(this.f2596a ? 1 : 0);
        AbstractC0822g.t(parcel, 2, this.f2597b, false);
        AbstractC0822g.C(parcel, 3, this.f2598c, false);
        AbstractC0822g.L(H2, parcel);
    }
}
