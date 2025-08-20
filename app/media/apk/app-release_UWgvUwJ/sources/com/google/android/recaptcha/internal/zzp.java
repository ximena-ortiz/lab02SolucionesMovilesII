package com.google.android.recaptcha.internal;

import j2.c;
import j2.g;
import j2.i;
import java.util.Collections;
import java.util.Map;
import l2.InterfaceC0625d;
import n0.AbstractC0644a;
import w0.AbstractC0822g;
/* loaded from: classes.dex */
public final class zzp implements zzy {
    private final zzek zza;
    private final c zzb;
    private boolean zzc;

    public zzp(zzek zzekVar) {
        this.zza = zzekVar;
        int i3 = zzav.zza;
        this.zzb = AbstractC0822g.o(zzo.zza);
        this.zzc = true;
    }

    private final zzbf zzg() {
        return (zzbf) ((g) this.zzb).a();
    }

    @Override // com.google.android.recaptcha.internal.zzy
    public final int zza() {
        return 25;
    }

    @Override // com.google.android.recaptcha.internal.zzy
    public final zzek zzb() {
        return this.zza;
    }

    @Override // com.google.android.recaptcha.internal.zzy
    public final Object zzc(String str, InterfaceC0625d interfaceC0625d) {
        zzen zzb = zzz.zzb(this, str);
        String zza = zzg().zza();
        zzb.zza();
        zztf zzf = zzti.zzf();
        zztg zzf2 = zzth.zzf();
        zzf2.zzw(zza);
        zzf.zze(AbstractC0644a.D(zzf2.zzk()));
        return zzz.zza(this, (zzti) zzf.zzk());
    }

    @Override // com.google.android.recaptcha.internal.zzy
    public final Object zzd(zzse zzseVar, InterfaceC0625d interfaceC0625d) {
        zzen zzc = zzz.zzc(this);
        int length = zzseVar.zzl().length();
        i iVar = i.f5311a;
        if (length == 0) {
            this.zzc = false;
            zzc.zzb(new zzbd(zzbb.zzb, zzba.zzab, null));
            return iVar;
        }
        zzbf zzg = zzg();
        Map singletonMap = Collections.singletonMap("_GRECAPTCHA_KC", zzseVar.zzl());
        kotlin.jvm.internal.i.d(singletonMap, "singletonMap(...)");
        zzg.zzb(singletonMap);
        zzc.zza();
        return iVar;
    }

    @Override // com.google.android.recaptcha.internal.zzy
    public final void zze(zzsr zzsrVar) {
    }

    @Override // com.google.android.recaptcha.internal.zzy
    public final boolean zzf() {
        return this.zzc;
    }
}
