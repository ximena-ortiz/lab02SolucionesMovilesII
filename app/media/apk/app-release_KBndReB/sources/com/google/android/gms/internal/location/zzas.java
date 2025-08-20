package com.google.android.gms.internal.location;

import com.google.android.gms.common.api.internal.C0429p;
/* loaded from: classes.dex */
final class zzas implements zzcs {
    private C0429p zza;

    public zzas(C0429p c0429p) {
        this.zza = c0429p;
    }

    @Override // com.google.android.gms.internal.location.zzcs
    public final synchronized C0429p zza() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.location.zzcs
    public final void zzb() {
    }

    @Override // com.google.android.gms.internal.location.zzcs
    public final synchronized void zzc(C0429p c0429p) {
        C0429p c0429p2 = this.zza;
        if (c0429p2 != c0429p) {
            c0429p2.a();
            this.zza = c0429p;
        }
    }
}
