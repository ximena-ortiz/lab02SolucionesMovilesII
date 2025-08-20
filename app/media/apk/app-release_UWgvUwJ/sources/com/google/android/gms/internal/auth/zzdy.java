package com.google.android.gms.internal.auth;

import C1.AbstractC0046i;
import y.V;
/* loaded from: classes.dex */
final class zzdy extends zzeb {
    private final int zzc;

    public zzdy(byte[] bArr, int i3, int i4) {
        super(bArr);
        zzee.zzi(0, i4, bArr.length);
        this.zzc = i4;
    }

    @Override // com.google.android.gms.internal.auth.zzeb, com.google.android.gms.internal.auth.zzee
    public final byte zza(int i3) {
        int i4 = this.zzc;
        if (((i4 - (i3 + 1)) | i3) < 0) {
            if (i3 < 0) {
                throw new ArrayIndexOutOfBoundsException(V.d(i3, "Index < 0: "));
            }
            throw new ArrayIndexOutOfBoundsException(AbstractC0046i.d("Index > length: ", i3, i4, ", "));
        }
        return this.zza[i3];
    }

    @Override // com.google.android.gms.internal.auth.zzeb, com.google.android.gms.internal.auth.zzee
    public final byte zzb(int i3) {
        return this.zza[i3];
    }

    @Override // com.google.android.gms.internal.auth.zzeb
    public final int zzc() {
        return 0;
    }

    @Override // com.google.android.gms.internal.auth.zzeb, com.google.android.gms.internal.auth.zzee
    public final int zzd() {
        return this.zzc;
    }
}
