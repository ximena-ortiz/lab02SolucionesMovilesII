package com.google.android.recaptcha.internal;

import A2.i;
/* loaded from: classes.dex */
public final class zzbj implements Comparable {
    private int zza;
    private long zzb;
    private long zzc;

    public final String toString() {
        String Q2 = i.Q(10, String.valueOf(this.zzb / this.zza));
        String Q3 = i.Q(10, String.valueOf(this.zzc));
        String Q4 = i.Q(10, String.valueOf(this.zzb));
        String Q5 = i.Q(5, String.valueOf(this.zza));
        return "avgExecutionTime: " + Q2 + " us| maxExecutionTime: " + Q3 + " us| totalTime: " + Q4 + " us| #Usages: " + Q5;
    }

    @Override // java.lang.Comparable
    /* renamed from: zza */
    public final int compareTo(zzbj zzbjVar) {
        Long valueOf = Long.valueOf(this.zzb);
        Long valueOf2 = Long.valueOf(zzbjVar.zzb);
        if (valueOf == valueOf2) {
            return 0;
        }
        return valueOf.compareTo(valueOf2);
    }

    public final int zzb() {
        return this.zza;
    }

    public final long zzc() {
        return this.zzc;
    }

    public final long zzd() {
        return this.zzb;
    }

    public final void zze(long j3) {
        this.zzc = j3;
    }

    public final void zzf(long j3) {
        this.zzb = j3;
    }

    public final void zzg(int i3) {
        this.zza = i3;
    }
}
