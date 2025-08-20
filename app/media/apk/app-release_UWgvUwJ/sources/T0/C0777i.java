package t0;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.fido.zzam;
import com.google.android.gms.internal.fido.zzan;
import com.google.android.gms.internal.fido.zzch;
import java.util.Arrays;
import w0.AbstractC0822g;
/* renamed from: t0.i  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0777i extends AbstractC0780l {
    public static final Parcelable.Creator<C0777i> CREATOR = new C0760U(12);

    /* renamed from: a  reason: collision with root package name */
    public final byte[] f5759a;

    /* renamed from: b  reason: collision with root package name */
    public final byte[] f5760b;

    /* renamed from: c  reason: collision with root package name */
    public final byte[] f5761c;
    public final byte[] d;

    /* renamed from: e  reason: collision with root package name */
    public final byte[] f5762e;

    public C0777i(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5) {
        com.google.android.gms.common.internal.F.h(bArr);
        this.f5759a = bArr;
        com.google.android.gms.common.internal.F.h(bArr2);
        this.f5760b = bArr2;
        com.google.android.gms.common.internal.F.h(bArr3);
        this.f5761c = bArr3;
        com.google.android.gms.common.internal.F.h(bArr4);
        this.d = bArr4;
        this.f5762e = bArr5;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0777i)) {
            return false;
        }
        C0777i c0777i = (C0777i) obj;
        if (!Arrays.equals(this.f5759a, c0777i.f5759a) || !Arrays.equals(this.f5760b, c0777i.f5760b) || !Arrays.equals(this.f5761c, c0777i.f5761c) || !Arrays.equals(this.d, c0777i.d) || !Arrays.equals(this.f5762e, c0777i.f5762e)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(Arrays.hashCode(this.f5759a)), Integer.valueOf(Arrays.hashCode(this.f5760b)), Integer.valueOf(Arrays.hashCode(this.f5761c)), Integer.valueOf(Arrays.hashCode(this.d)), Integer.valueOf(Arrays.hashCode(this.f5762e))});
    }

    public final String toString() {
        zzam zza = zzan.zza(this);
        zzch zzf = zzch.zzf();
        byte[] bArr = this.f5759a;
        zza.zzb("keyHandle", zzf.zzg(bArr, 0, bArr.length));
        zzch zzf2 = zzch.zzf();
        byte[] bArr2 = this.f5760b;
        zza.zzb("clientDataJSON", zzf2.zzg(bArr2, 0, bArr2.length));
        zzch zzf3 = zzch.zzf();
        byte[] bArr3 = this.f5761c;
        zza.zzb("authenticatorData", zzf3.zzg(bArr3, 0, bArr3.length));
        zzch zzf4 = zzch.zzf();
        byte[] bArr4 = this.d;
        zza.zzb("signature", zzf4.zzg(bArr4, 0, bArr4.length));
        byte[] bArr5 = this.f5762e;
        if (bArr5 != null) {
            zza.zzb("userHandle", zzch.zzf().zzg(bArr5, 0, bArr5.length));
        }
        return zza.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int H2 = AbstractC0822g.H(20293, parcel);
        AbstractC0822g.t(parcel, 2, this.f5759a, false);
        AbstractC0822g.t(parcel, 3, this.f5760b, false);
        AbstractC0822g.t(parcel, 4, this.f5761c, false);
        AbstractC0822g.t(parcel, 5, this.d, false);
        AbstractC0822g.t(parcel, 6, this.f5762e, false);
        AbstractC0822g.L(H2, parcel);
    }
}
