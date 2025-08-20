package com.google.android.gms.internal.location;

import android.location.Location;
import com.google.android.gms.common.api.internal.C0429p;
import v0.z;
/* loaded from: classes.dex */
final class zzcz extends z {
    private final zzcs zza;

    public zzcz(zzcs zzcsVar) {
        super("com.google.android.gms.location.ILocationListener");
        this.zza = zzcsVar;
    }

    @Override // v0.InterfaceC0804A
    public final void zzd(Location location) {
        this.zza.zza().b(new zzcx(this, location));
    }

    @Override // v0.InterfaceC0804A
    public final void zze() {
        this.zza.zza().b(new zzcy(this));
    }

    public final zzcz zzf(C0429p c0429p) {
        this.zza.zzc(c0429p);
        return this;
    }

    public final void zzg() {
        this.zza.zza().a();
    }
}
