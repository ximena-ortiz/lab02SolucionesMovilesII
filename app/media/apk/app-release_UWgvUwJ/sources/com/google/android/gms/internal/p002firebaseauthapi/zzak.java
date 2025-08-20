package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.common.api.f;
/* renamed from: com.google.android.gms.internal.firebase-auth-api.zzak  reason: invalid package */
/* loaded from: classes.dex */
public class zzak<E> {
    public static int zza(int i3, int i4) {
        if (i4 >= 0) {
            if (i4 <= i3) {
                return i3;
            }
            int i5 = i3 + (i3 >> 1) + 1;
            if (i5 < i4) {
                i5 = Integer.highestOneBit(i4 - 1) << 1;
            }
            if (i5 < 0) {
                return f.API_PRIORITY_OTHER;
            }
            return i5;
        }
        throw new IllegalArgumentException("cannot store more than Integer.MAX_VALUE elements");
    }
}
