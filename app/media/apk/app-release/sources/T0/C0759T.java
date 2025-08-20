package t0;

import android.os.Parcel;
import android.os.Parcelable;
import f0.AbstractC0557a;
import java.util.Arrays;
import w0.AbstractC0822g;
/* renamed from: t0.T  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0759T extends AbstractC0557a {
    public static final Parcelable.Creator<C0759T> CREATOR = new d0.c(20);

    /* renamed from: a  reason: collision with root package name */
    public final byte[][] f5728a;

    public C0759T(byte[][] bArr) {
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        if (bArr != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        com.google.android.gms.common.internal.F.c(z3);
        if (1 != ((bArr.length & 1) ^ 1)) {
            z4 = false;
        } else {
            z4 = true;
        }
        com.google.android.gms.common.internal.F.c(z4);
        for (int i3 = 0; i3 < bArr.length; i3 += 2) {
            if (i3 == 0 || bArr[i3] != null) {
                z5 = true;
            } else {
                z5 = false;
            }
            com.google.android.gms.common.internal.F.c(z5);
            int i4 = i3 + 1;
            if (bArr[i4] != null) {
                z6 = true;
            } else {
                z6 = false;
            }
            com.google.android.gms.common.internal.F.c(z6);
            int length = bArr[i4].length;
            if (length == 32 || length == 64) {
                z7 = true;
            } else {
                z7 = false;
            }
            com.google.android.gms.common.internal.F.c(z7);
        }
        this.f5728a = bArr;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0759T)) {
            return false;
        }
        return Arrays.deepEquals(this.f5728a, ((C0759T) obj).f5728a);
    }

    public final int hashCode() {
        byte[][] bArr = this.f5728a;
        int length = bArr.length;
        int i3 = 0;
        for (int i4 = 0; i4 < length; i4++) {
            i3 ^= Arrays.hashCode(new Object[]{bArr[i4]});
        }
        return i3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int H2 = AbstractC0822g.H(20293, parcel);
        byte[][] bArr = this.f5728a;
        if (bArr != null) {
            int H3 = AbstractC0822g.H(1, parcel);
            parcel.writeInt(bArr.length);
            for (byte[] bArr2 : bArr) {
                parcel.writeByteArray(bArr2);
            }
            AbstractC0822g.L(H3, parcel);
        }
        AbstractC0822g.L(H2, parcel);
    }
}
