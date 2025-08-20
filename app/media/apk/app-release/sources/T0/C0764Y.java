package t0;

import android.os.Parcel;
import android.os.Parcelable;
import f0.AbstractC0557a;
import java.util.Arrays;
import w0.AbstractC0822g;
/* renamed from: t0.Y  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0764Y extends AbstractC0557a {
    public static final Parcelable.Creator<C0764Y> CREATOR = new C0760U(11);

    /* renamed from: a  reason: collision with root package name */
    public final boolean f5734a;

    /* renamed from: b  reason: collision with root package name */
    public final byte[] f5735b;

    public C0764Y(boolean z3, byte[] bArr) {
        this.f5734a = z3;
        this.f5735b = bArr;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0764Y)) {
            return false;
        }
        C0764Y c0764y = (C0764Y) obj;
        if (this.f5734a != c0764y.f5734a || !Arrays.equals(this.f5735b, c0764y.f5735b)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.f5734a), this.f5735b});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int H2 = AbstractC0822g.H(20293, parcel);
        AbstractC0822g.N(parcel, 1, 4);
        parcel.writeInt(this.f5734a ? 1 : 0);
        AbstractC0822g.t(parcel, 2, this.f5735b, false);
        AbstractC0822g.L(H2, parcel);
    }
}
