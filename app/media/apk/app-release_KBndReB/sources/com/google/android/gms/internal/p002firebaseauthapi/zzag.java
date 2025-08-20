package com.google.android.gms.internal.p002firebaseauthapi;

import W0.z;
/* renamed from: com.google.android.gms.internal.firebase-auth-api.zzag  reason: invalid package */
/* loaded from: classes.dex */
final class zzag {
    public static int zza(int i3, String str) {
        if (i3 >= 0) {
            return i3;
        }
        throw new IllegalArgumentException(str + " cannot be negative but was: " + i3);
    }

    public static void zza(Object obj, Object obj2) {
        if (obj == null) {
            throw new NullPointerException("null key in entry: null=".concat(String.valueOf(obj2)));
        }
        if (obj2 == null) {
            throw new NullPointerException(z.l("null value in entry: ", String.valueOf(obj), "=null"));
        }
    }
}
