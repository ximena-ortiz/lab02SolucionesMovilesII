package com.google.android.gms.internal.p002firebaseauthapi;
/* renamed from: com.google.android.gms.internal.firebase-auth-api.zzafq  reason: invalid package */
/* loaded from: classes.dex */
final class zzafq extends zzahe {
    private final String zza;
    private final String zzb;

    public zzafq(String str, String str2) {
        this.zza = str;
        this.zzb = str2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzahe) {
            zzahe zzaheVar = (zzahe) obj;
            String str = this.zza;
            if (str != null ? str.equals(zzaheVar.zzb()) : zzaheVar.zzb() == null) {
                String str2 = this.zzb;
                if (str2 != null ? str2.equals(zzaheVar.zza()) : zzaheVar.zza() == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        String str = this.zza;
        int i3 = 0;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i4 = (hashCode ^ 1000003) * 1000003;
        String str2 = this.zzb;
        if (str2 != null) {
            i3 = str2.hashCode();
        }
        return i4 ^ i3;
    }

    public final String toString() {
        String str = this.zza;
        String str2 = this.zzb;
        return "RecaptchaEnforcementState{provider=" + str + ", enforcementState=" + str2 + "}";
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzahe
    public final String zza() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzahe
    public final String zzb() {
        return this.zza;
    }
}
