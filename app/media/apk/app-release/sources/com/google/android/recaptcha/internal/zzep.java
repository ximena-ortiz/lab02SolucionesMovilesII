package com.google.android.recaptcha.internal;

import B2.C;
import B2.E;
import java.util.TimerTask;
/* loaded from: classes.dex */
public final class zzep extends TimerTask {
    final /* synthetic */ zzes zza;

    public zzep(zzes zzesVar) {
        this.zza = zzesVar;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        C c3;
        zzes zzesVar = this.zza;
        c3 = zzesVar.zzd;
        E.p(c3, new zzeq(zzesVar, null));
    }
}
