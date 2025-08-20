package com.google.android.gms.internal.p002firebaseauthapi;

import M0.x;
import android.app.Activity;
import i.k;
import java.util.Map;
import java.util.concurrent.Executor;
/* renamed from: com.google.android.gms.internal.firebase-auth-api.zzafc  reason: invalid package */
/* loaded from: classes.dex */
public final class zzafc {
    private static final Map<String, zzafe> zza = new k();

    public static x zza(String str, x xVar, zzaeg zzaegVar) {
        zza(str, zzaegVar);
        return new zzafb(xVar, str);
    }

    public static void zza() {
        zza.clear();
    }

    private static void zza(String str, zzaeg zzaegVar) {
        zza.put(str, new zzafe(zzaegVar, System.currentTimeMillis()));
    }

    public static boolean zza(String str, x xVar, Activity activity, Executor executor) {
        Map<String, zzafe> map = zza;
        if (map.containsKey(str)) {
            zzafe zzafeVar = map.get(str);
            if (System.currentTimeMillis() - zzafeVar.zzb < 120000) {
                zzaeg zzaegVar = zzafeVar.zza;
                if (zzaegVar != null) {
                    zzaegVar.zza(xVar, activity, executor, str);
                    return true;
                }
                return true;
            }
            zza(str, null);
            return false;
        }
        zza(str, null);
        return false;
    }
}
