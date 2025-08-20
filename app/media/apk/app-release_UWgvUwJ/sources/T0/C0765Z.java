package t0;

import android.os.Parcel;
import android.os.Parcelable;
import f0.AbstractC0557a;
import java.util.Arrays;
import w0.AbstractC0822g;
/* renamed from: t0.Z  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0765Z extends AbstractC0557a {
    public static final Parcelable.Creator<C0765Z> CREATOR = new C0760U(19);

    /* renamed from: a  reason: collision with root package name */
    public final long f5736a;

    /* renamed from: b  reason: collision with root package name */
    public final byte[] f5737b;

    /* renamed from: c  reason: collision with root package name */
    public final byte[] f5738c;
    public final byte[] d;

    public C0765Z(long j3, byte[] bArr, byte[] bArr2, byte[] bArr3) {
        this.f5736a = j3;
        com.google.android.gms.common.internal.F.h(bArr);
        this.f5737b = bArr;
        com.google.android.gms.common.internal.F.h(bArr2);
        this.f5738c = bArr2;
        com.google.android.gms.common.internal.F.h(bArr3);
        this.d = bArr3;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0765Z)) {
            return false;
        }
        C0765Z c0765z = (C0765Z) obj;
        if (this.f5736a != c0765z.f5736a || !Arrays.equals(this.f5737b, c0765z.f5737b) || !Arrays.equals(this.f5738c, c0765z.f5738c) || !Arrays.equals(this.d, c0765z.d)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.f5736a), this.f5737b, this.f5738c, this.d});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int H2 = AbstractC0822g.H(20293, parcel);
        AbstractC0822g.N(parcel, 1, 8);
        parcel.writeLong(this.f5736a);
        AbstractC0822g.t(parcel, 2, this.f5737b, false);
        AbstractC0822g.t(parcel, 3, this.f5738c, false);
        AbstractC0822g.t(parcel, 4, this.d, false);
        AbstractC0822g.L(H2, parcel);
    }
}
