package com.google.android.gms.internal.location;

import com.google.android.gms.common.api.internal.C0429p;
import com.google.android.gms.location.LocationAvailability;
import com.google.android.gms.location.LocationResult;
import v0.w;
/* loaded from: classes.dex */
final class zzcw extends w {
    private final zzcs zza;

    public zzcw(zzcs zzcsVar) {
        super("com.google.android.gms.location.ILocationCallback");
        this.zza = zzcsVar;
    }

    @Override // v0.x
    public final void zzd(LocationAvailability locationAvailability) {
        this.zza.zza().b(new zzcu(this, locationAvailability));
    }

    @Override // v0.x
    public final void zze(LocationResult locationResult) {
        this.zza.zza().b(new zzct(this, locationResult));
    }

    @Override // v0.x
    public final void zzf() {
        this.zza.zza().b(new zzcv(this));
    }

    public final zzcw zzg(C0429p c0429p) {
        this.zza.zzc(c0429p);
        return this;
    }

    public final void zzh() {
        this.zza.zza().a();
    }
}
