package com.google.android.gms.internal.common;

import org.jspecify.nullness.NullMarked;
import y.V;
@NullMarked
/* loaded from: classes.dex */
public final class zzah {
    public static Object[] zza(Object[] objArr, int i3) {
        for (int i4 = 0; i4 < i3; i4++) {
            if (objArr[i4] == null) {
                throw new NullPointerException(V.d(i4, "at index "));
            }
        }
        return objArr;
    }
}
