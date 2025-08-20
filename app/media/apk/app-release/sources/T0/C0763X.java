package t0;

import android.os.Parcel;
import android.os.Parcelable;
import f0.AbstractC0557a;
import java.util.Arrays;
import w0.AbstractC0822g;
/* renamed from: t0.X  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0763X extends AbstractC0557a {
    public static final Parcelable.Creator<C0763X> CREATOR = new C0760U(10);

    /* renamed from: a  reason: collision with root package name */
    public final byte[] f5732a;

    /* renamed from: b  reason: collision with root package name */
    public final byte[] f5733b;

    public C0763X(byte[] bArr, byte[] bArr2) {
        this.f5732a = bArr;
        this.f5733b = bArr2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0763X)) {
            return false;
        }
        C0763X c0763x = (C0763X) obj;
        if (!Arrays.equals(this.f5732a, c0763x.f5732a) || !Arrays.equals(this.f5733b, c0763x.f5733b)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f5732a, this.f5733b});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int H2 = AbstractC0822g.H(20293, parcel);
        AbstractC0822g.t(parcel, 1, this.f5732a, false);
        AbstractC0822g.t(parcel, 2, this.f5733b, false);
        AbstractC0822g.L(H2, parcel);
    }
}
