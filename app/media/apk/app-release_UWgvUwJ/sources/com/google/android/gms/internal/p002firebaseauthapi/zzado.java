package com.google.android.gms.internal.p002firebaseauthapi;

import J0.h;
import M0.AbstractC0068s;
import M0.B;
import M0.u;
import M0.y;
import N0.A;
import android.content.Context;
import com.google.android.gms.common.internal.F;
import h0.C0573a;
import java.util.concurrent.ScheduledExecutorService;
/* renamed from: com.google.android.gms.internal.firebase-auth-api.zzado  reason: invalid package */
/* loaded from: classes.dex */
public final class zzado {
    private static final C0573a zza = new C0573a("FirebaseAuth", "FirebaseAuthFallback:");
    private final zzzv zzb;
    private final zzafd zzc;

    public zzado(h hVar, ScheduledExecutorService scheduledExecutorService) {
        F.h(hVar);
        hVar.a();
        Context context = hVar.f762a;
        F.h(context);
        this.zzb = new zzzv(new zzaec(hVar, zzaed.zza()));
        this.zzc = new zzafd(context, scheduledExecutorService);
    }

    public final void zza(String str, String str2, zzadm zzadmVar) {
        F.e(str);
        F.h(zzadmVar);
        this.zzb.zza(str, str2, new zzadp(zzadmVar, zza));
    }

    public final void zzb(String str, String str2, zzadm zzadmVar) {
        F.e(str);
        F.e(str2);
        F.h(zzadmVar);
        this.zzb.zzb(str, str2, new zzadp(zzadmVar, zza));
    }

    public final void zzc(String str, String str2, zzadm zzadmVar) {
        F.e(str);
        F.e(str2);
        F.h(zzadmVar);
        this.zzb.zzc(str, str2, new zzadp(zzadmVar, zza));
    }

    public final void zzd(String str, String str2, zzadm zzadmVar) {
        F.e(str);
        F.h(zzadmVar);
        this.zzb.zzd(str, str2, new zzadp(zzadmVar, zza));
    }

    public final void zze(String str, String str2, zzadm zzadmVar) {
        F.e(str);
        this.zzb.zze(str, str2, new zzadp(zzadmVar, zza));
    }

    public final void zzf(String str, String str2, zzadm zzadmVar) {
        F.e(str);
        F.e(str2);
        F.h(zzadmVar);
        this.zzb.zzf(str, str2, new zzadp(zzadmVar, zza));
    }

    public final void zze(String str, zzadm zzadmVar) {
        F.e(str);
        F.h(zzadmVar);
        this.zzb.zzf(str, new zzadp(zzadmVar, zza));
    }

    public final void zza(zzahd zzahdVar, zzadm zzadmVar) {
        F.h(zzahdVar);
        F.e(zzahdVar.zzb());
        F.h(zzadmVar);
        this.zzb.zza(zzahdVar, new zzadp(zzadmVar, zza));
    }

    public final void zzd(String str, zzadm zzadmVar) {
        F.h(zzadmVar);
        this.zzb.zze(str, new zzadp(zzadmVar, zza));
    }

    public final void zzb(String str, zzadm zzadmVar) {
        F.e(str);
        F.h(zzadmVar);
        this.zzb.zzb(str, new zzadp(zzadmVar, zza));
    }

    public final void zzc(String str, zzadm zzadmVar) {
        F.e(str);
        F.h(zzadmVar);
        this.zzb.zzc(str, new zzadp(zzadmVar, zza));
    }

    public final void zza(String str, String str2, String str3, String str4, zzadm zzadmVar) {
        F.e(str);
        F.e(str2);
        F.h(zzadmVar);
        this.zzb.zza(str, str2, str3, str4, new zzadp(zzadmVar, zza));
    }

    public final void zzb(zzagn zzagnVar, zzadm zzadmVar) {
        F.h(zzagnVar);
        F.e(zzagnVar.zzc());
        F.h(zzadmVar);
        this.zzb.zzb(zzagnVar, new zzadp(zzadmVar, zza));
    }

    public final void zzc(zzagn zzagnVar, zzadm zzadmVar) {
        F.h(zzagnVar);
        this.zzb.zzc(zzagnVar, new zzadp(zzadmVar, zza));
    }

    public final void zza(String str, zzadm zzadmVar) {
        F.e(str);
        F.h(zzadmVar);
        this.zzb.zza(str, new zzadp(zzadmVar, zza));
    }

    public final void zzb(String str, String str2, String str3, String str4, zzadm zzadmVar) {
        F.e(str);
        F.e(str2);
        F.h(zzadmVar);
        this.zzb.zzb(str, str2, str3, str4, new zzadp(zzadmVar, zza));
    }

    public final void zza(AbstractC0068s abstractC0068s, String str, String str2, String str3, zzadm zzadmVar) {
        zzaga zza2;
        F.h(abstractC0068s);
        F.f(str, "cachedTokenState should not be empty.");
        F.h(zzadmVar);
        if (abstractC0068s instanceof y) {
            u uVar = ((y) abstractC0068s).f1040a;
            String str4 = uVar.f1026a;
            F.h(str4);
            String str5 = uVar.f1027b;
            F.h(str5);
            zza2 = zzage.zza(str, str4, str5, str2, str3);
        } else if (abstractC0068s instanceof B) {
            B b3 = (B) abstractC0068s;
            A a3 = b3.f937b;
            F.h(a3);
            F.e(str2);
            String str6 = a3.f1102f;
            F.e(str6);
            String str7 = b3.f936a;
            F.e(str7);
            zza2 = zzagg.zza(str, str2, str6, str7, str3);
        } else {
            throw new IllegalArgumentException("multiFactorAssertion must be either PhoneMultiFactorAssertion or TotpMultiFactorAssertion.");
        }
        this.zzb.zza(zza2, str, new zzadp(zzadmVar, zza));
    }

    public final void zza(String str, AbstractC0068s abstractC0068s, String str2, zzadm zzadmVar) {
        F.e(str);
        F.h(abstractC0068s);
        F.h(zzadmVar);
        if (abstractC0068s instanceof y) {
            zzzv zzzvVar = this.zzb;
            u uVar = ((y) abstractC0068s).f1040a;
            String str3 = uVar.f1026a;
            F.h(str3);
            String str4 = uVar.f1027b;
            F.h(str4);
            zzzvVar.zza(zzagd.zza(str, str3, str4, str2), new zzadp(zzadmVar, zza));
        } else if (abstractC0068s instanceof B) {
            B b3 = (B) abstractC0068s;
            zzzv zzzvVar2 = this.zzb;
            String str5 = b3.f936a;
            F.e(str5);
            String str6 = b3.f938c;
            F.e(str6);
            zzzvVar2.zza(zzagf.zza(str, str5, str2, str6), new zzadp(zzadmVar, zza));
        } else {
            throw new IllegalArgumentException("multiFactorAssertion must be either PhoneMultiFactorAssertion or TotpMultiFactorAssertion.");
        }
    }

    public final void zza(zzagp zzagpVar, zzadm zzadmVar) {
        F.h(zzagpVar);
        this.zzb.zza(zzagpVar, new zzadp(zzadmVar, zza));
    }

    public final void zza(zzagu zzaguVar, zzadm zzadmVar) {
        F.h(zzaguVar);
        this.zzb.zza(zzaguVar, new zzadp(zzadmVar, zza));
    }

    public final void zza(String str, String str2, String str3, String str4, String str5, zzadm zzadmVar) {
        F.e(str);
        F.e(str2);
        F.e(str3);
        F.h(zzadmVar);
        this.zzb.zza(str, str2, str3, str4, str5, new zzadp(zzadmVar, zza));
    }

    public final void zza(String str, zzaic zzaicVar, zzadm zzadmVar) {
        F.e(str);
        F.h(zzaicVar);
        F.h(zzadmVar);
        this.zzb.zza(str, zzaicVar, new zzadp(zzadmVar, zza));
    }

    public final void zza(zzaha zzahaVar, zzadm zzadmVar) {
        F.h(zzadmVar);
        F.h(zzahaVar);
        String zzb = zzahaVar.zzb();
        F.e(zzb);
        this.zzb.zza(zzb, zzahaVar.zza(), new zzadp(zzadmVar, zza));
    }

    public final void zza(zzahf zzahfVar, zzadm zzadmVar) {
        F.h(zzahfVar);
        this.zzb.zza(zzahfVar, new zzadp(zzadmVar, zza));
    }

    public final void zza(zzagn zzagnVar, zzadm zzadmVar) {
        F.h(zzagnVar);
        F.e(zzagnVar.zzd());
        F.h(zzadmVar);
        this.zzb.zza(zzagnVar, new zzadp(zzadmVar, zza));
    }

    public final void zza(zzahk zzahkVar, zzadm zzadmVar) {
        F.h(zzadmVar);
        F.h(zzahkVar);
        String zzd = zzahkVar.zzd();
        zzadp zzadpVar = new zzadp(zzadmVar, zza);
        if (this.zzc.zzc(zzd)) {
            if (zzahkVar.zze()) {
                this.zzc.zzb(zzd);
            } else {
                this.zzc.zzb(zzadpVar, zzd);
                return;
            }
        }
        long zzb = zzahkVar.zzb();
        boolean zzf = zzahkVar.zzf();
        if (zza(zzb, zzf)) {
            zzahkVar.zza(new zzafn(this.zzc.zzb()));
        }
        this.zzc.zza(zzd, zzadpVar, zzb, zzf);
        this.zzb.zza(zzahkVar, this.zzc.zza(zzadpVar, zzd));
    }

    public final void zza(zzaho zzahoVar, zzadm zzadmVar) {
        F.h(zzahoVar);
        F.h(zzadmVar);
        this.zzb.zzd(zzahoVar.zza(), new zzadp(zzadmVar, zza));
    }

    public final void zza(zzaic zzaicVar, zzadm zzadmVar) {
        F.h(zzaicVar);
        F.h(zzadmVar);
        this.zzb.zza(zzaicVar, new zzadp(zzadmVar, zza));
    }

    public final void zza(zzaid zzaidVar, zzadm zzadmVar) {
        F.h(zzaidVar);
        F.h(zzadmVar);
        this.zzb.zza(zzaidVar, new zzadp(zzadmVar, zza));
    }

    public final void zza(zzafy zzafyVar, zzadm zzadmVar) {
        F.h(zzadmVar);
        F.h(zzafyVar.zzb());
        this.zzb.zza(zzafyVar.zzb(), zzafyVar.zzc(), new zzadp(zzadmVar, zza));
    }

    public final void zza(zzzr zzzrVar, zzadm zzadmVar) {
        F.h(zzadmVar);
        F.h(zzzrVar);
        u zza2 = zzzrVar.zza();
        F.h(zza2);
        this.zzb.zza(zzaex.zza(zza2), new zzadp(zzadmVar, zza));
    }

    public final void zza(String str, String str2, String str3, long j3, boolean z3, boolean z4, String str4, String str5, String str6, boolean z5, zzadm zzadmVar) {
        F.f(str, "idToken should not be empty.");
        F.h(zzadmVar);
        zzadp zzadpVar = new zzadp(zzadmVar, zza);
        if (this.zzc.zzc(str2)) {
            if (z3) {
                this.zzc.zzb(str2);
            } else {
                this.zzc.zzb(zzadpVar, str2);
                return;
            }
        }
        zzaht zza2 = zzaht.zza(str, str2, str3, str4, str5, str6, null);
        if (zza(j3, z5)) {
            zza2.zza(new zzafn(this.zzc.zzb()));
        }
        this.zzc.zza(str2, zzadpVar, j3, z5);
        this.zzb.zza(zza2, this.zzc.zza(zzadpVar, str2));
    }

    public final void zza(zzzq zzzqVar, zzadm zzadmVar) {
        F.h(zzzqVar);
        F.h(zzadmVar);
        String str = zzzqVar.zzb().d;
        zzadp zzadpVar = new zzadp(zzadmVar, zza);
        if (this.zzc.zzc(str)) {
            if (zzzqVar.zzh()) {
                this.zzc.zzb(str);
            } else {
                this.zzc.zzb(zzadpVar, str);
                return;
            }
        }
        long zza2 = zzzqVar.zza();
        boolean zzi = zzzqVar.zzi();
        zzahr zza3 = zzahr.zza(zzzqVar.zze(), zzzqVar.zzb().f1041a, zzzqVar.zzb().d, zzzqVar.zzd(), zzzqVar.zzg(), zzzqVar.zzf(), zzzqVar.zzc());
        if (zza(zza2, zzi)) {
            zza3.zza(new zzafn(this.zzc.zzb()));
        }
        this.zzc.zza(str, zzadpVar, zza2, zzi);
        this.zzb.zza(zza3, this.zzc.zza(zzadpVar, str));
    }

    public final void zza(zzahv zzahvVar, zzadm zzadmVar) {
        F.h(zzadmVar);
        this.zzb.zza(zzahvVar, new zzadp(zzadmVar, zza));
    }

    public final void zza(String str, String str2, String str3, zzadm zzadmVar) {
        F.f(str, "cachedTokenState should not be empty.");
        F.f(str2, "uid should not be empty.");
        F.h(zzadmVar);
        this.zzb.zza(str, str2, str3, new zzadp(zzadmVar, zza));
    }

    public final void zza(String str, M0.F f3, zzadm zzadmVar) {
        F.e(str);
        F.h(f3);
        F.h(zzadmVar);
        this.zzb.zza(str, f3, new zzadp(zzadmVar, zza));
    }

    private static boolean zza(long j3, boolean z3) {
        if (j3 <= 0 || !z3) {
            zza.f("App hash will not be appended to the request.", new Object[0]);
            return false;
        }
        return true;
    }
}
