package com.google.android.gms.internal.p002firebaseauthapi;
/* renamed from: com.google.android.gms.internal.firebase-auth-api.zzbc  reason: invalid package */
/* loaded from: classes.dex */
public final class zzbc {
    public static long zza(long j3, long j4) {
        boolean z3;
        long j5 = j3 + j4;
        boolean z4 = false;
        if ((j3 ^ j4) < 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if ((j3 ^ j5) >= 0) {
            z4 = true;
        }
        zzbb.zza(z3 | z4, "checkedAdd", j3, j4);
        return j5;
    }

    public static long zzb(long j3, long j4) {
        boolean z3;
        long j5 = j3 - 1;
        boolean z4 = false;
        if ((1 ^ j3) >= 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if ((j3 ^ j5) >= 0) {
            z4 = true;
        }
        zzbb.zza(z3 | z4, "checkedSubtract", j3, 1L);
        return j5;
    }
}
