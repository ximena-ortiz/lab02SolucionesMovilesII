package com.google.android.gms.internal.fido;

import java.util.Set;
/* loaded from: classes.dex */
public final class zzbx {
    public static int zza(Set set) {
        int i3;
        int i4 = 0;
        for (Object obj : set) {
            if (obj != null) {
                i3 = obj.hashCode();
            } else {
                i3 = 0;
            }
            i4 += i3;
        }
        return i4;
    }
}
