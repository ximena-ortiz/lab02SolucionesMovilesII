package com.google.android.gms.internal.p002firebaseauthapi;

import C1.AbstractC0046i;
/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.gms.internal.firebase-auth-api.zzajh  reason: invalid package */
/* loaded from: classes.dex */
public class zzajh extends zzaje {
    protected final byte[] zzb;

    public zzajh(byte[] bArr) {
        super();
        bArr.getClass();
        this.zzb = bArr;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaiw
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzaiw) || zzb() != ((zzaiw) obj).zzb()) {
            return false;
        }
        if (zzb() == 0) {
            return true;
        }
        if (obj instanceof zzajh) {
            zzajh zzajhVar = (zzajh) obj;
            int zza = zza();
            int zza2 = zzajhVar.zza();
            if (zza != 0 && zza2 != 0 && zza != zza2) {
                return false;
            }
            return zza(zzajhVar, 0, zzb());
        }
        return obj.equals(this);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaiw
    public byte zza(int i3) {
        return this.zzb[i3];
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaiw
    public byte zzb(int i3) {
        return this.zzb[i3];
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaiw
    public final zzaji zzc() {
        return zzaji.zza(this.zzb, zze(), zzb(), true);
    }

    public int zze() {
        return 0;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaiw
    public final zzaiw zza(int i3, int i4) {
        int zza = zzaiw.zza(0, i4, zzb());
        if (zza == 0) {
            return zzaiw.zza;
        }
        return new zzaja(this.zzb, zze(), zza);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaiw
    public final int zzb(int i3, int i4, int i5) {
        return zzaki.zza(i3, this.zzb, zze(), i5);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaiw
    public int zzb() {
        return this.zzb.length;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaiw
    public void zza(byte[] bArr, int i3, int i4, int i5) {
        System.arraycopy(this.zzb, 0, bArr, 0, i5);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaiw
    public final void zza(zzaix zzaixVar) {
        zzaixVar.zza(this.zzb, zze(), zzb());
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaje
    public final boolean zza(zzaiw zzaiwVar, int i3, int i4) {
        if (i4 <= zzaiwVar.zzb()) {
            if (i4 <= zzaiwVar.zzb()) {
                if (zzaiwVar instanceof zzajh) {
                    zzajh zzajhVar = (zzajh) zzaiwVar;
                    byte[] bArr = this.zzb;
                    byte[] bArr2 = zzajhVar.zzb;
                    int zze = zze() + i4;
                    int zze2 = zze();
                    int zze3 = zzajhVar.zze();
                    while (zze2 < zze) {
                        if (bArr[zze2] != bArr2[zze3]) {
                            return false;
                        }
                        zze2++;
                        zze3++;
                    }
                    return true;
                }
                return zzaiwVar.zza(0, i4).equals(zza(0, i4));
            }
            throw new IllegalArgumentException(AbstractC0046i.d("Ran off end of other: 0, ", i4, zzaiwVar.zzb(), ", "));
        }
        int zzb = zzb();
        throw new IllegalArgumentException("Length too large: " + i4 + zzb);
    }
}
