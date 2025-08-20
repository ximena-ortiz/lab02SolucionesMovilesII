package t0;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.fido.zzam;
import com.google.android.gms.internal.fido.zzan;
import com.google.android.gms.internal.fido.zzch;
import java.util.Arrays;
import w0.AbstractC0822g;
/* renamed from: t0.j  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0778j extends AbstractC0780l {
    public static final Parcelable.Creator<C0778j> CREATOR = new C0760U(13);

    /* renamed from: a  reason: collision with root package name */
    public final byte[] f5763a;

    /* renamed from: b  reason: collision with root package name */
    public final byte[] f5764b;

    /* renamed from: c  reason: collision with root package name */
    public final byte[] f5765c;
    public final String[] d;

    public C0778j(byte[] bArr, byte[] bArr2, byte[] bArr3, String[] strArr) {
        com.google.android.gms.common.internal.F.h(bArr);
        this.f5763a = bArr;
        com.google.android.gms.common.internal.F.h(bArr2);
        this.f5764b = bArr2;
        com.google.android.gms.common.internal.F.h(bArr3);
        this.f5765c = bArr3;
        com.google.android.gms.common.internal.F.h(strArr);
        this.d = strArr;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0778j)) {
            return false;
        }
        C0778j c0778j = (C0778j) obj;
        if (!Arrays.equals(this.f5763a, c0778j.f5763a) || !Arrays.equals(this.f5764b, c0778j.f5764b) || !Arrays.equals(this.f5765c, c0778j.f5765c)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(Arrays.hashCode(this.f5763a)), Integer.valueOf(Arrays.hashCode(this.f5764b)), Integer.valueOf(Arrays.hashCode(this.f5765c))});
    }

    public final String toString() {
        zzam zza = zzan.zza(this);
        zzch zzf = zzch.zzf();
        byte[] bArr = this.f5763a;
        zza.zzb("keyHandle", zzf.zzg(bArr, 0, bArr.length));
        zzch zzf2 = zzch.zzf();
        byte[] bArr2 = this.f5764b;
        zza.zzb("clientDataJSON", zzf2.zzg(bArr2, 0, bArr2.length));
        zzch zzf3 = zzch.zzf();
        byte[] bArr3 = this.f5765c;
        zza.zzb("attestationObject", zzf3.zzg(bArr3, 0, bArr3.length));
        zza.zzb("transports", Arrays.toString(this.d));
        return zza.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int H2 = AbstractC0822g.H(20293, parcel);
        AbstractC0822g.t(parcel, 2, this.f5763a, false);
        AbstractC0822g.t(parcel, 3, this.f5764b, false);
        AbstractC0822g.t(parcel, 4, this.f5765c, false);
        AbstractC0822g.D(parcel, 5, this.d, false);
        AbstractC0822g.L(H2, parcel);
    }
}
