package com.google.android.gms.internal.location;

import com.google.android.gms.common.api.internal.C0427n;
import com.google.android.gms.common.api.internal.C0429p;
import com.google.android.gms.common.api.internal.InterfaceC0433u;
import com.google.android.gms.tasks.TaskCompletionSource;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class zzbo implements InterfaceC0433u, zzcs {
    final /* synthetic */ zzbp zza;
    private final zzbn zzb;
    private C0429p zzc;
    private boolean zzd = true;

    public zzbo(zzbp zzbpVar, C0429p c0429p, zzbn zzbnVar) {
        this.zza = zzbpVar;
        this.zzc = c0429p;
        this.zzb = zzbnVar;
    }

    @Override // com.google.android.gms.common.api.internal.InterfaceC0433u
    public final void accept(Object obj, Object obj2) {
        C0427n c0427n;
        boolean z3;
        zzda zzdaVar = (zzda) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        synchronized (this) {
            c0427n = this.zzc.f4043c;
            z3 = this.zzd;
            this.zzc.a();
        }
        if (c0427n == null) {
            taskCompletionSource.setResult(Boolean.FALSE);
        } else {
            this.zzb.zza(zzdaVar, c0427n, z3, taskCompletionSource);
        }
    }

    @Override // com.google.android.gms.internal.location.zzcs
    public final synchronized C0429p zza() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.location.zzcs
    public final void zzb() {
        C0427n c0427n;
        synchronized (this) {
            this.zzd = false;
            c0427n = this.zzc.f4043c;
        }
        if (c0427n != null) {
            this.zza.doUnregisterEventListener(c0427n, 2441);
        }
    }

    @Override // com.google.android.gms.internal.location.zzcs
    public final synchronized void zzc(C0429p c0429p) {
        C0429p c0429p2 = this.zzc;
        if (c0429p2 != c0429p) {
            c0429p2.a();
            this.zzc = c0429p;
        }
    }
}
