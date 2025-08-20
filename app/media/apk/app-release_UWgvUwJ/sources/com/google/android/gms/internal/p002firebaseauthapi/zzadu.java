package com.google.android.gms.internal.p002firebaseauthapi;

import android.content.Context;
import e0.C0541e;
/* renamed from: com.google.android.gms.internal.firebase-auth-api.zzadu  reason: invalid package */
/* loaded from: classes.dex */
public final class zzadu {
    private static Boolean zza;

    public static boolean zza(Context context) {
        boolean z3;
        if (zza == null) {
            int c3 = C0541e.f4751b.c(context, 12451000);
            if (c3 != 0 && c3 != 2) {
                z3 = false;
            } else {
                z3 = true;
            }
            zza = Boolean.valueOf(z3);
        }
        return zza.booleanValue();
    }
}
