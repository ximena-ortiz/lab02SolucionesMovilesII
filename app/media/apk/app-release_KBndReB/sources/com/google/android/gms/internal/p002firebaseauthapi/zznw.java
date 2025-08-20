package com.google.android.gms.internal.p002firebaseauthapi;

import java.util.Objects;
/* renamed from: com.google.android.gms.internal.firebase-auth-api.zznw  reason: invalid package */
/* loaded from: classes.dex */
public final class zznw {
    private final zzbq zza;
    private final int zzb;
    private final String zzc;
    private final String zzd;

    public final boolean equals(Object obj) {
        if (!(obj instanceof zznw)) {
            return false;
        }
        zznw zznwVar = (zznw) obj;
        if (this.zza != zznwVar.zza || this.zzb != zznwVar.zzb || !this.zzc.equals(zznwVar.zzc) || !this.zzd.equals(zznwVar.zzd)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Objects.hash(this.zza, Integer.valueOf(this.zzb), this.zzc, this.zzd);
    }

    public final String toString() {
        zzbq zzbqVar = this.zza;
        int i3 = this.zzb;
        String str = this.zzc;
        String str2 = this.zzd;
        return "(status=" + zzbqVar + ", keyId=" + i3 + ", keyType='" + str + "', keyPrefix='" + str2 + "')";
    }

    public final int zza() {
        return this.zzb;
    }

    private zznw(zzbq zzbqVar, int i3, String str, String str2) {
        this.zza = zzbqVar;
        this.zzb = i3;
        this.zzc = str;
        this.zzd = str2;
    }
}
