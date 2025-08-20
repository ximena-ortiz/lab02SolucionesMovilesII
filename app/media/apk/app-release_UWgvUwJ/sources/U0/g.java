package u0;

import android.os.Parcel;
import android.os.Parcelable;
import f0.AbstractC0557a;
import java.util.Arrays;
import t0.C0760U;
import w0.AbstractC0822g;
/* loaded from: classes.dex */
public final class g extends AbstractC0557a {
    public static final Parcelable.Creator<g> CREATOR = new C0760U(28);

    /* renamed from: a  reason: collision with root package name */
    public final int f5822a;

    /* renamed from: b  reason: collision with root package name */
    public final f f5823b;

    /* renamed from: c  reason: collision with root package name */
    public final byte[] f5824c;
    public final String d;

    public g(int i3, String str, byte[] bArr, String str2) {
        this.f5822a = i3;
        try {
            this.f5823b = f.a(str);
            this.f5824c = bArr;
            this.d = str2;
        } catch (C0800e e3) {
            throw new IllegalArgumentException(e3);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        if (!Arrays.equals(this.f5824c, gVar.f5824c) || this.f5823b != gVar.f5823b) {
            return false;
        }
        String str = gVar.d;
        String str2 = this.d;
        if (str2 == null) {
            if (str != null) {
                return false;
            }
        } else if (!str2.equals(str)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2 = ((Arrays.hashCode(this.f5824c) + 31) * 31) + this.f5823b.hashCode();
        String str = this.d;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        return (hashCode2 * 31) + hashCode;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int H2 = AbstractC0822g.H(20293, parcel);
        AbstractC0822g.N(parcel, 1, 4);
        parcel.writeInt(this.f5822a);
        AbstractC0822g.C(parcel, 2, this.f5823b.f5821a, false);
        AbstractC0822g.t(parcel, 3, this.f5824c, false);
        AbstractC0822g.C(parcel, 4, this.d, false);
        AbstractC0822g.L(H2, parcel);
    }
}
