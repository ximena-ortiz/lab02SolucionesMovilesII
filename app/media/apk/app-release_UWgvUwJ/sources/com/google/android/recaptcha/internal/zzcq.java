package com.google.android.recaptcha.internal;

import B2.E;
import android.app.Application;
import com.google.android.gms.tasks.Task;
import l2.InterfaceC0625d;
/* loaded from: classes.dex */
public final class zzcq {
    private static zzcv zza;

    public static final zzcv zza(Application application) {
        zzcv zzcvVar = zza;
        if (zzcvVar == null) {
            zzcvVar = new zzcv(application);
        }
        if (zza == null) {
            zza = zzcvVar;
        }
        return zzcvVar;
    }

    public static final Object zzb(Application application, String str, long j3, InterfaceC0625d interfaceC0625d) {
        return zzcv.zzh(zza(application), str, j3, null, null, null, interfaceC0625d, 28, null);
    }

    public static final Task zzc(Application application, String str, long j3) {
        return zzas.zza(E.c(zza(application).zzd().zza(), new zzco(application, str, j3, null)));
    }

    public static final Object zzd(Application application, String str, InterfaceC0625d interfaceC0625d) {
        return zzcv.zzf(zza(application), str, null, null, interfaceC0625d, 6, null);
    }

    public static final Task zze(Application application, String str) {
        return zzas.zza(E.c(zza(application).zzd().zza(), new zzcp(application, str, null)));
    }
}
