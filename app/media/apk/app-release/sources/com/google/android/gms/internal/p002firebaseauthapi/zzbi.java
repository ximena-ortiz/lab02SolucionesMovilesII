package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.internal.p002firebaseauthapi.zzwl;
import java.security.GeneralSecurityException;
/* renamed from: com.google.android.gms.internal.firebase-auth-api.zzbi  reason: invalid package */
/* loaded from: classes.dex */
public final class zzbi {
    public static final byte[] zza = new byte[0];

    public static byte[] zza(zzwl.zza zzaVar) {
        int i3 = zzbh.zza[zzaVar.zzf().ordinal()];
        if (i3 != 1 && i3 != 2) {
            if (i3 != 3) {
                if (i3 == 4) {
                    return zza;
                }
                throw new GeneralSecurityException("unknown output prefix type");
            }
            return zzor.zzb(zzaVar.zza()).zzb();
        }
        return zzor.zza(zzaVar.zza()).zzb();
    }
}
