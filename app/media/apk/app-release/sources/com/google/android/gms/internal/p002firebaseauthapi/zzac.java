package com.google.android.gms.internal.p002firebaseauthapi;
/* renamed from: com.google.android.gms.internal.firebase-auth-api.zzac  reason: invalid package */
/* loaded from: classes.dex */
abstract class zzac extends zzd<String> {
    final CharSequence zza;
    private final zzf zzb;
    private final boolean zzc;
    private int zzd = 0;
    private int zze;

    public zzac(zzv zzvVar, CharSequence charSequence) {
        zzf zzfVar;
        int i3;
        zzfVar = zzvVar.zza;
        this.zzb = zzfVar;
        this.zzc = false;
        i3 = zzvVar.zzc;
        this.zze = i3;
        this.zza = charSequence;
    }

    public abstract int zza(int i3);

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzd
    public final /* synthetic */ String zza() {
        int i3 = this.zzd;
        while (true) {
            int i4 = this.zzd;
            if (i4 != -1) {
                int zzb = zzb(i4);
                if (zzb == -1) {
                    zzb = this.zza.length();
                    this.zzd = -1;
                } else {
                    this.zzd = zza(zzb);
                }
                int i5 = this.zzd;
                if (i5 == i3) {
                    int i6 = i5 + 1;
                    this.zzd = i6;
                    if (i6 > this.zza.length()) {
                        this.zzd = -1;
                    }
                } else {
                    while (i3 < zzb && this.zzb.zza(this.zza.charAt(i3))) {
                        i3++;
                    }
                    while (zzb > i3 && this.zzb.zza(this.zza.charAt(zzb - 1))) {
                        zzb--;
                    }
                    int i7 = this.zze;
                    if (i7 == 1) {
                        zzb = this.zza.length();
                        this.zzd = -1;
                        while (zzb > i3 && this.zzb.zza(this.zza.charAt(zzb - 1))) {
                            zzb--;
                        }
                    } else {
                        this.zze = i7 - 1;
                    }
                    return this.zza.subSequence(i3, zzb).toString();
                }
            } else {
                zzb();
                return null;
            }
        }
    }

    public abstract int zzb(int i3);
}
