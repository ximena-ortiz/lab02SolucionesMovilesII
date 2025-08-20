package com.google.android.recaptcha.internal;

import java.util.List;
/* loaded from: classes.dex */
final class zznv {
    public static final List zza(Object obj, long j3) {
        int i3;
        zznk zznkVar = (zznk) zzps.zzf(obj, j3);
        if (!zznkVar.zzc()) {
            int size = zznkVar.size();
            if (size == 0) {
                i3 = 10;
            } else {
                i3 = size + size;
            }
            zznk zzd = zznkVar.zzd(i3);
            zzps.zzs(obj, j3, zzd);
            return zzd;
        }
        return zznkVar;
    }
}
