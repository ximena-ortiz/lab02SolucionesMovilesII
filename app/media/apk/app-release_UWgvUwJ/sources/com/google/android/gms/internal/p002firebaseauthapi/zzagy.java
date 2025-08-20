package com.google.android.gms.internal.p002firebaseauthapi;

import android.util.Base64;
import com.google.android.gms.common.internal.F;
import java.io.UnsupportedEncodingException;
import java.util.List;
import y.V;
/* renamed from: com.google.android.gms.internal.firebase-auth-api.zzagy  reason: invalid package */
/* loaded from: classes.dex */
public final class zzagy {
    public static long zza(String str) {
        zzagx zzb = zzb(str);
        return zzb.zza().longValue() - zzb.zzb().longValue();
    }

    private static zzagx zzb(String str) {
        byte[] decode;
        F.e(str);
        List<String> zza = zzv.zza('.').zza((CharSequence) str);
        if (zza.size() >= 2) {
            String str2 = zza.get(1);
            try {
                if (str2 == null) {
                    decode = null;
                } else {
                    decode = Base64.decode(str2, 11);
                }
                return zzagx.zza(new String(decode, "UTF-8"));
            } catch (UnsupportedEncodingException e3) {
                throw new RuntimeException("Unable to decode token", e3);
            }
        }
        throw new RuntimeException(V.e("Invalid idToken ", str));
    }
}
