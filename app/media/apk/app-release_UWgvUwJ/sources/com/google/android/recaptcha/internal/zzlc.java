package com.google.android.recaptcha.internal;

import C1.AbstractC0046i;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class zzlc extends zzlb {
    protected final byte[] zza;

    public zzlc(byte[] bArr) {
        super(null);
        bArr.getClass();
        this.zza = bArr;
    }

    @Override // com.google.android.recaptcha.internal.zzle
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzle) || zzd() != ((zzle) obj).zzd()) {
            return false;
        }
        if (zzd() == 0) {
            return true;
        }
        if (obj instanceof zzlc) {
            zzlc zzlcVar = (zzlc) obj;
            int zzj = zzj();
            int zzj2 = zzlcVar.zzj();
            if (zzj != 0 && zzj2 != 0 && zzj != zzj2) {
                return false;
            }
            int zzd = zzd();
            if (zzd <= zzlcVar.zzd()) {
                if (zzd <= zzlcVar.zzd()) {
                    byte[] bArr = this.zza;
                    byte[] bArr2 = zzlcVar.zza;
                    zzlcVar.zzc();
                    int i3 = 0;
                    int i4 = 0;
                    while (i3 < zzd) {
                        if (bArr[i3] != bArr2[i4]) {
                            return false;
                        }
                        i3++;
                        i4++;
                    }
                    return true;
                }
                throw new IllegalArgumentException(AbstractC0046i.d("Ran off end of other: 0, ", zzd, zzlcVar.zzd(), ", "));
            }
            throw new IllegalArgumentException("Length too large: " + zzd + zzd());
        }
        return obj.equals(this);
    }

    @Override // com.google.android.recaptcha.internal.zzle
    public byte zza(int i3) {
        return this.zza[i3];
    }

    @Override // com.google.android.recaptcha.internal.zzle
    public byte zzb(int i3) {
        return this.zza[i3];
    }

    public int zzc() {
        return 0;
    }

    @Override // com.google.android.recaptcha.internal.zzle
    public int zzd() {
        return this.zza.length;
    }

    @Override // com.google.android.recaptcha.internal.zzle
    public void zze(byte[] bArr, int i3, int i4, int i5) {
        System.arraycopy(this.zza, 0, bArr, 0, i5);
    }

    @Override // com.google.android.recaptcha.internal.zzle
    public final int zzf(int i3, int i4, int i5) {
        return zznl.zzb(i3, this.zza, 0, i5);
    }

    @Override // com.google.android.recaptcha.internal.zzle
    public final zzle zzg(int i3, int i4) {
        int zzi = zzle.zzi(0, i4, zzd());
        if (zzi == 0) {
            return zzle.zzb;
        }
        return new zzkz(this.zza, 0, zzi);
    }

    @Override // com.google.android.recaptcha.internal.zzle
    public final void zzh(zzkw zzkwVar) {
        ((zzlk) zzkwVar).zzc(this.zza, 0, zzd());
    }
}
