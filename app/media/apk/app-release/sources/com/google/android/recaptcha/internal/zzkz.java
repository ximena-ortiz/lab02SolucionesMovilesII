package com.google.android.recaptcha.internal;

import C1.AbstractC0046i;
import y.V;
/* loaded from: classes.dex */
final class zzkz extends zzlc {
    private final int zzc;

    public zzkz(byte[] bArr, int i3, int i4) {
        super(bArr);
        zzle.zzi(0, i4, bArr.length);
        this.zzc = i4;
    }

    @Override // com.google.android.recaptcha.internal.zzlc, com.google.android.recaptcha.internal.zzle
    public final byte zza(int i3) {
        int i4 = this.zzc;
        if (((i4 - (i3 + 1)) | i3) < 0) {
            if (i3 < 0) {
                throw new ArrayIndexOutOfBoundsException(V.d(i3, "Index < 0: "));
            }
            throw new ArrayIndexOutOfBoundsException(AbstractC0046i.d("Index > length: ", i3, i4, ", "));
        }
        return ((zzlc) this).zza[i3];
    }

    @Override // com.google.android.recaptcha.internal.zzlc, com.google.android.recaptcha.internal.zzle
    public final byte zzb(int i3) {
        return ((zzlc) this).zza[i3];
    }

    @Override // com.google.android.recaptcha.internal.zzlc
    public final int zzc() {
        return 0;
    }

    @Override // com.google.android.recaptcha.internal.zzlc, com.google.android.recaptcha.internal.zzle
    public final int zzd() {
        return this.zzc;
    }

    @Override // com.google.android.recaptcha.internal.zzlc, com.google.android.recaptcha.internal.zzle
    public final void zze(byte[] bArr, int i3, int i4, int i5) {
        System.arraycopy(((zzlc) this).zza, 0, bArr, 0, i5);
    }
}
