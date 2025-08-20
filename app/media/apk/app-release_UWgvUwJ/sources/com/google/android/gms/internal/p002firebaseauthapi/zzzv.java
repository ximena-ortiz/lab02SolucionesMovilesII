package com.google.android.gms.internal.p002firebaseauthapi;

import M0.C0055e;
import M0.K;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.F;
import w0.AbstractC0822g;
/* renamed from: com.google.android.gms.internal.firebase-auth-api.zzzv  reason: invalid package */
/* loaded from: classes.dex */
public final class zzzv {
    private final zzaeu zza;

    public zzzv(zzaeu zzaeuVar) {
        F.h(zzaeuVar);
        this.zza = zzaeuVar;
    }

    public final void zzb(String str, String str2, zzadp zzadpVar) {
        F.e(str);
        F.e(str2);
        F.h(zzadpVar);
        zza(str, new zzabn(this, str2, zzadpVar));
    }

    public final void zzc(String str, String str2, zzadp zzadpVar) {
        F.e(str);
        F.e(str2);
        F.h(zzadpVar);
        zza(str, new zzabm(this, str2, zzadpVar));
    }

    public final void zzd(String str, String str2, zzadp zzadpVar) {
        F.e(str);
        F.h(zzadpVar);
        this.zza.zza(new zzahd(str, null, str2), new zzaae(this, zzadpVar));
    }

    public final void zze(String str, String str2, zzadp zzadpVar) {
        F.e(str);
        F.h(zzadpVar);
        this.zza.zza(new zzaft(str, str2), new zzaac(this, zzadpVar));
    }

    public final void zzf(String str, zzadp zzadpVar) {
        F.e(str);
        F.h(zzadpVar);
        zza(str, new zzaar(this, zzadpVar));
    }

    public static void zza(zzzv zzzvVar, zzaie zzaieVar, zzadp zzadpVar, zzaet zzaetVar) {
        Status I3;
        if (zzaieVar.zzo()) {
            K zzb = zzaieVar.zzb();
            String zzc = zzaieVar.zzc();
            String zzj = zzaieVar.zzj();
            if (zzaieVar.zzm()) {
                I3 = new Status(17012, null, null, null);
            } else {
                I3 = AbstractC0822g.I(zzaieVar.zzd());
            }
            zzadpVar.zza(new zzzt(I3, zzb, zzc, zzj));
            return;
        }
        zzzvVar.zza(new zzagw(zzaieVar.zzi(), zzaieVar.zze(), Long.valueOf(zzaieVar.zza()), "Bearer"), zzaieVar.zzh(), zzaieVar.zzg(), Boolean.valueOf(zzaieVar.zzn()), zzaieVar.zzb(), zzadpVar, zzaetVar);
    }

    public final void zzf(String str, String str2, zzadp zzadpVar) {
        F.e(str);
        F.e(str2);
        F.h(zzadpVar);
        zza(str2, new zzaaq(this, str, zzadpVar));
    }

    private final void zzd(zzagn zzagnVar, zzadp zzadpVar) {
        F.h(zzagnVar);
        F.h(zzadpVar);
        this.zza.zza(zzagnVar, new zzabj(this, zzadpVar));
    }

    public final void zzb(String str, zzadp zzadpVar) {
        F.e(str);
        F.h(zzadpVar);
        this.zza.zza(new zzagk(str), new zzzu(this, zzadpVar));
    }

    public final void zzc(String str, zzadp zzadpVar) {
        F.e(str);
        F.h(zzadpVar);
        zza(str, new zzabc(this, zzadpVar));
    }

    public final void zze(String str, zzadp zzadpVar) {
        F.h(zzadpVar);
        this.zza.zza(new zzahn(str), new zzabi(this, zzadpVar));
    }

    public final void zzc(zzagn zzagnVar, zzadp zzadpVar) {
        zzd(zzagnVar, zzadpVar);
    }

    public final void zzd(String str, zzadp zzadpVar) {
        F.h(zzadpVar);
        this.zza.zza(str, new zzabg(this, zzadpVar));
    }

    public final void zzb(zzagn zzagnVar, zzadp zzadpVar) {
        F.e(zzagnVar.zzc());
        F.h(zzadpVar);
        this.zza.zza(zzagnVar, new zzaaf(this, zzadpVar));
    }

    public final void zzb(String str, String str2, String str3, String str4, zzadp zzadpVar) {
        F.e(str);
        F.e(str2);
        F.h(zzadpVar);
        this.zza.zza(new zzaif(str, str2, str3, str4), new zzzw(this, zzadpVar));
    }

    public static /* synthetic */ void zza(zzzv zzzvVar, zzadp zzadpVar, zzahn zzahnVar, zzaet zzaetVar) {
        F.h(zzadpVar);
        F.h(zzahnVar);
        F.h(zzaetVar);
        zzzvVar.zza.zza(zzahnVar, new zzaak(zzzvVar, zzadpVar, zzaetVar));
    }

    public static /* synthetic */ void zza(zzzv zzzvVar, zzadp zzadpVar, zzagw zzagwVar, zzahm zzahmVar, zzaet zzaetVar) {
        F.h(zzadpVar);
        F.h(zzagwVar);
        F.h(zzahmVar);
        F.h(zzaetVar);
        zzzvVar.zza.zza(new zzagj(zzagwVar.zzc()), new zzaab(zzzvVar, zzaetVar, zzadpVar, zzagwVar, zzahmVar));
    }

    public static /* synthetic */ void zza(zzzv zzzvVar, zzadp zzadpVar, zzagw zzagwVar, zzagl zzaglVar, zzahm zzahmVar, zzaet zzaetVar) {
        F.h(zzadpVar);
        F.h(zzagwVar);
        F.h(zzaglVar);
        F.h(zzahmVar);
        F.h(zzaetVar);
        zzzvVar.zza.zza(zzahmVar, new zzaaa(zzzvVar, zzahmVar, zzaglVar, zzadpVar, zzagwVar, zzaetVar));
    }

    public final void zza(String str, String str2, zzadp zzadpVar) {
        F.e(str);
        F.h(zzadpVar);
        zzahm zzahmVar = new zzahm();
        zzahmVar.zze(str);
        zzahmVar.zzh(str2);
        this.zza.zza(zzahmVar, new zzabp(this, zzadpVar));
    }

    public final void zza(zzahd zzahdVar, zzadp zzadpVar) {
        F.e(zzahdVar.zzb());
        F.h(zzadpVar);
        this.zza.zza(zzahdVar, new zzaag(this, zzadpVar));
    }

    public final void zza(String str, String str2, String str3, String str4, zzadp zzadpVar) {
        F.e(str);
        F.e(str2);
        F.h(zzadpVar);
        this.zza.zza(new zzahn(str, str2, null, str3, str4, null), new zzzx(this, zzadpVar));
    }

    public final void zza(String str, zzadp zzadpVar) {
        F.e(str);
        F.h(zzadpVar);
        zza(str, new zzabe(this, zzadpVar));
    }

    private final void zza(String str, zzaew<zzagw> zzaewVar) {
        F.h(zzaewVar);
        F.e(str);
        zzagw zzb = zzagw.zzb(str);
        if (zzb.zzg()) {
            zzaewVar.zza((zzaew<zzagw>) zzb);
            return;
        }
        this.zza.zza(new zzagk(zzb.zzd()), new zzabo(this, zzaewVar));
    }

    public final void zza(zzaga zzagaVar, String str, zzadp zzadpVar) {
        F.h(zzagaVar);
        F.h(zzadpVar);
        zza(str, new zzaaw(this, zzagaVar, zzadpVar));
    }

    public final void zza(zzagc zzagcVar, zzadp zzadpVar) {
        F.h(zzagcVar);
        F.h(zzadpVar);
        this.zza.zza(zzagcVar, new zzaay(this, zzadpVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zza(zzafy zzafyVar, zzadp zzadpVar) {
        F.h(zzafyVar);
        F.h(zzadpVar);
        this.zza.zza(zzafyVar, new zzzy(this, zzadpVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zza(zzagw zzagwVar, String str, String str2, Boolean bool, K k3, zzadp zzadpVar, zzaet zzaetVar) {
        F.h(zzagwVar);
        F.h(zzaetVar);
        F.h(zzadpVar);
        this.zza.zza(new zzagj(zzagwVar.zzc()), new zzaad(this, zzaetVar, str2, str, bool, k3, zzadpVar, zzagwVar));
    }

    public final void zza(zzagp zzagpVar, zzadp zzadpVar) {
        F.h(zzagpVar);
        F.h(zzadpVar);
        this.zza.zza(zzagpVar, new zzabd(this, zzadpVar));
    }

    public final void zza(zzagu zzaguVar, zzadp zzadpVar) {
        F.h(zzaguVar);
        F.h(zzadpVar);
        this.zza.zza(zzaguVar, new zzaba(this, zzadpVar));
    }

    public final void zza(String str, String str2, String str3, String str4, String str5, zzadp zzadpVar) {
        F.e(str);
        F.e(str2);
        F.e(str3);
        F.h(zzadpVar);
        zza(str3, new zzaal(this, str, str2, str4, str5, zzadpVar));
    }

    public final void zza(String str, zzaic zzaicVar, zzadp zzadpVar) {
        F.e(str);
        F.h(zzaicVar);
        F.h(zzadpVar);
        zza(str, new zzaap(this, zzaicVar, zzadpVar));
    }

    public final void zza(String str, zzaih zzaihVar, zzadp zzadpVar) {
        F.e(str);
        F.h(zzaihVar);
        F.h(zzadpVar);
        zza(str, new zzaan(this, zzaihVar, zzadpVar));
    }

    public final void zza(zzahf zzahfVar, zzadp zzadpVar) {
        this.zza.zza(zzahfVar, new zzabl(this, zzadpVar));
    }

    public final void zza(zzagn zzagnVar, zzadp zzadpVar) {
        F.e(zzagnVar.zzd());
        F.h(zzadpVar);
        zzd(zzagnVar, zzadpVar);
    }

    public final void zza(zzahk zzahkVar, zzadp zzadpVar) {
        F.e(zzahkVar.zzd());
        F.h(zzadpVar);
        this.zza.zza(zzahkVar, new zzaaj(this, zzadpVar));
    }

    public final void zza(zzaic zzaicVar, zzadp zzadpVar) {
        F.h(zzaicVar);
        F.h(zzadpVar);
        zzaicVar.zzb(true);
        this.zza.zza(zzaicVar, new zzaau(this, zzadpVar));
    }

    public final void zza(zzaid zzaidVar, zzadp zzadpVar) {
        F.h(zzaidVar);
        F.h(zzadpVar);
        this.zza.zza(zzaidVar, new zzaah(this, zzadpVar));
    }

    public final void zza(C0055e c0055e, String str, zzadp zzadpVar) {
        F.h(c0055e);
        F.h(zzadpVar);
        if (c0055e.f1011e) {
            zza(c0055e.d, new zzzz(this, c0055e, str, zzadpVar));
        } else {
            zza(new zzafy(c0055e, null, str), zzadpVar);
        }
    }

    public final void zza(zzaih zzaihVar, zzadp zzadpVar) {
        F.h(zzaihVar);
        F.h(zzadpVar);
        this.zza.zza(zzaihVar, new zzaai(this, zzadpVar));
    }

    public final void zza(zzahp zzahpVar, zzadp zzadpVar) {
        F.h(zzahpVar);
        F.h(zzadpVar);
        this.zza.zza(zzahpVar, new zzaax(this, zzahpVar, zzadpVar));
    }

    public final void zza(zzahr zzahrVar, zzadp zzadpVar) {
        F.h(zzahrVar);
        F.h(zzadpVar);
        this.zza.zza(zzahrVar, new zzabb(this, zzadpVar));
    }

    public final void zza(String str, String str2, String str3, zzadp zzadpVar) {
        F.e(str);
        F.e(str2);
        F.h(zzadpVar);
        zza(str, new zzaas(this, str2, str3, zzadpVar));
    }

    public final void zza(String str, M0.F f3, zzadp zzadpVar) {
        F.e(str);
        F.h(f3);
        F.h(zzadpVar);
        zza(str, new zzabk(this, f3, zzadpVar));
    }
}
