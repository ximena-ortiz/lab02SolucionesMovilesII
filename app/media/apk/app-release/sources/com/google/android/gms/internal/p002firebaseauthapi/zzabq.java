package com.google.android.gms.internal.p002firebaseauthapi;

import J0.h;
import M0.AbstractC0054d;
import M0.AbstractC0065o;
import M0.B;
import M0.C0052b;
import M0.C0055e;
import M0.C0066p;
import M0.u;
import M0.x;
import M0.y;
import N0.C0073e;
import N0.C0074f;
import N0.C0077i;
import N0.C0079k;
import N0.F;
import N0.InterfaceC0080l;
import N0.InterfaceC0081m;
import N0.M;
import N0.O;
import N0.z;
import android.app.Activity;
import android.net.Uri;
import android.text.TextUtils;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import x0.AbstractC0832d;
/* renamed from: com.google.android.gms.internal.firebase-auth-api.zzabq  reason: invalid package */
/* loaded from: classes.dex */
public final class zzabq extends zzaep {
    public zzabq(h hVar, Executor executor, ScheduledExecutorService scheduledExecutorService) {
        this.zza = new zzado(hVar, scheduledExecutorService);
        this.zzb = executor;
    }

    public final Task<Void> zza(h hVar, String str, String str2) {
        return zza((zzabt) new zzabt(str, str2).zza(hVar));
    }

    public final Task<M> zzb(h hVar, String str, String str2) {
        return zza((zzabs) new zzabs(str, str2).zza(hVar));
    }

    public final Task<C0079k> zzc(h hVar, String str, String str2) {
        return zza((zzabw) new zzabw(str, str2).zza(hVar));
    }

    public final Task<Void> zzd(h hVar, AbstractC0065o abstractC0065o, String str, z zVar) {
        return zza((zzadg) new zzadg(str).zza(hVar).zza(abstractC0065o).zza((zzaeg<Void, F>) zVar).zza((InterfaceC0080l) zVar));
    }

    public final Task<Void> zza(h hVar, String str, String str2, String str3) {
        return zza((zzabv) new zzabv(str, str2, str3).zza(hVar));
    }

    public final Task<Void> zzb(h hVar, String str, C0052b c0052b, String str2, String str3) {
        c0052b.f1002k = 6;
        return zza((zzact) new zzact(str, c0052b, str2, str3, "sendSignInLinkToEmail").zza(hVar));
    }

    public final Task<O> zzc(h hVar, AbstractC0065o abstractC0065o, AbstractC0054d abstractC0054d, String str, z zVar) {
        return zza((zzacj) new zzacj(abstractC0054d, str).zza(hVar).zza(abstractC0065o).zza((zzaeg<O, F>) zVar).zza((InterfaceC0080l) zVar));
    }

    public final Task<O> zza(h hVar, String str, String str2, String str3, String str4, F f3) {
        return zza((zzabu) new zzabu(str, str2, str3, str4).zza(hVar).zza((zzaeg<O, F>) f3));
    }

    public final Task<String> zzd(h hVar, String str, String str2) {
        return zza((zzadk) new zzadk(str, str2).zza(hVar));
    }

    public final Task<Void> zzb(h hVar, AbstractC0065o abstractC0065o, AbstractC0054d abstractC0054d, String str, z zVar) {
        return zza((zzacg) new zzacg(abstractC0054d, str).zza(hVar).zza(abstractC0065o).zza((zzaeg<Void, F>) zVar).zza((InterfaceC0080l) zVar));
    }

    public final Task<Void> zzc(h hVar, AbstractC0065o abstractC0065o, String str, z zVar) {
        return zza((zzadh) new zzadh(str).zza(hVar).zza(abstractC0065o).zza((zzaeg<Void, F>) zVar).zza((InterfaceC0080l) zVar));
    }

    public final Task<Void> zza(AbstractC0065o abstractC0065o, InterfaceC0081m interfaceC0081m) {
        return zza((zzabx) new zzabx().zza(abstractC0065o).zza((zzaeg<Void, InterfaceC0081m>) interfaceC0081m).zza((InterfaceC0080l) interfaceC0081m));
    }

    public final Task<O> zzb(h hVar, AbstractC0065o abstractC0065o, C0055e c0055e, String str, z zVar) {
        return zza((zzacl) new zzacl(c0055e, str).zza(hVar).zza(abstractC0065o).zza((zzaeg<O, F>) zVar).zza((InterfaceC0080l) zVar));
    }

    public final Task<Void> zza(h hVar, y yVar, AbstractC0065o abstractC0065o, String str, F f3) {
        zzafc.zza();
        zzabz zzabzVar = new zzabz(yVar, ((C0073e) abstractC0065o).f1142a.zzf(), str, null);
        zzabzVar.zza(hVar).zza((zzaeg<Void, F>) f3);
        return zza(zzabzVar);
    }

    public final Task<O> zzb(h hVar, AbstractC0065o abstractC0065o, String str, String str2, String str3, String str4, z zVar) {
        return zza((zzacn) new zzacn(str, str2, str3, str4).zza(hVar).zza(abstractC0065o).zza((zzaeg<O, F>) zVar).zza((InterfaceC0080l) zVar));
    }

    public final Task<Void> zza(h hVar, B b3, AbstractC0065o abstractC0065o, String str, String str2, F f3) {
        zzabz zzabzVar = new zzabz(b3, ((C0073e) abstractC0065o).f1142a.zzf(), str, str2);
        zzabzVar.zza(hVar).zza((zzaeg<Void, F>) f3);
        return zza(zzabzVar);
    }

    public final Task<O> zzb(h hVar, AbstractC0065o abstractC0065o, u uVar, String str, z zVar) {
        zzafc.zza();
        return zza((zzacp) new zzacp(uVar, str).zza(hVar).zza(abstractC0065o).zza((zzaeg<O, F>) zVar).zza((InterfaceC0080l) zVar));
    }

    public final Task<O> zza(h hVar, AbstractC0065o abstractC0065o, y yVar, String str, F f3) {
        zzafc.zza();
        zzaby zzabyVar = new zzaby(yVar, str, null);
        zzabyVar.zza(hVar).zza((zzaeg<O, F>) f3);
        if (abstractC0065o != null) {
            zzabyVar.zza(abstractC0065o);
        }
        return zza(zzabyVar);
    }

    public final Task<O> zzb(h hVar, String str, String str2, String str3, String str4, F f3) {
        return zza((zzacw) new zzacw(str, str2, str3, str4).zza(hVar).zza((zzaeg<O, F>) f3));
    }

    public final Task<O> zza(h hVar, AbstractC0065o abstractC0065o, B b3, String str, String str2, F f3) {
        zzaby zzabyVar = new zzaby(b3, str, str2);
        zzabyVar.zza(hVar).zza((zzaeg<O, F>) f3);
        if (abstractC0065o != null) {
            zzabyVar.zza(abstractC0065o);
        }
        return zza(zzabyVar);
    }

    public final Task<O> zzb(h hVar, AbstractC0065o abstractC0065o, String str, z zVar) {
        com.google.android.gms.common.internal.F.h(hVar);
        com.google.android.gms.common.internal.F.e(str);
        com.google.android.gms.common.internal.F.h(abstractC0065o);
        com.google.android.gms.common.internal.F.h(zVar);
        ArrayList arrayList = ((C0073e) abstractC0065o).f1146f;
        if ((arrayList != null && !arrayList.contains(str)) || abstractC0065o.i()) {
            return Tasks.forException(zzadr.zza(new Status(17016, str, null, null)));
        }
        str.getClass();
        if (!str.equals("password")) {
            return zza((zzade) new zzade(str).zza(hVar).zza(abstractC0065o).zza((zzaeg<O, F>) zVar).zza((InterfaceC0080l) zVar));
        }
        return zza((zzadf) new zzadf().zza(hVar).zza(abstractC0065o).zza((zzaeg<O, F>) zVar).zza((InterfaceC0080l) zVar));
    }

    public final Task<Void> zza(h hVar, String str, C0052b c0052b, String str2, String str3) {
        c0052b.f1002k = 1;
        return zza((zzact) new zzact(str, c0052b, str2, str3, "sendPasswordResetEmail").zza(hVar));
    }

    public final Task<Void> zza(String str, String str2, C0052b c0052b) {
        c0052b.f1002k = 7;
        return zza(new zzadl(str, str2, c0052b));
    }

    public final Task<C0066p> zza(h hVar, AbstractC0065o abstractC0065o, String str, z zVar) {
        return zza((zzacb) new zzacb(str).zza(hVar).zza(abstractC0065o).zza((zzaeg<C0066p, F>) zVar).zza((InterfaceC0080l) zVar));
    }

    public final Task<zzags> zza() {
        return zza(new zzaca());
    }

    public final Task<zzagt> zza(String str, String str2) {
        return zza(new zzacd(str, str2));
    }

    public final Task<O> zza(h hVar, AbstractC0065o abstractC0065o, AbstractC0054d abstractC0054d, String str, z zVar) {
        com.google.android.gms.common.internal.F.h(hVar);
        com.google.android.gms.common.internal.F.h(abstractC0054d);
        com.google.android.gms.common.internal.F.h(abstractC0065o);
        com.google.android.gms.common.internal.F.h(zVar);
        ArrayList arrayList = ((C0073e) abstractC0065o).f1146f;
        if (arrayList != null && arrayList.contains(abstractC0054d.h())) {
            return Tasks.forException(zzadr.zza(new Status(17015, null, null, null)));
        }
        if (abstractC0054d instanceof C0055e) {
            C0055e c0055e = (C0055e) abstractC0054d;
            if (TextUtils.isEmpty(c0055e.f1010c)) {
                return zza((zzacc) new zzacc(c0055e, str).zza(hVar).zza(abstractC0065o).zza((zzaeg<O, F>) zVar).zza((InterfaceC0080l) zVar));
            }
            return zza((zzach) new zzach(c0055e).zza(hVar).zza(abstractC0065o).zza((zzaeg<O, F>) zVar).zza((InterfaceC0080l) zVar));
        } else if (abstractC0054d instanceof u) {
            zzafc.zza();
            return zza((zzace) new zzace((u) abstractC0054d).zza(hVar).zza(abstractC0065o).zza((zzaeg<O, F>) zVar).zza((InterfaceC0080l) zVar));
        } else {
            return zza((zzacf) new zzacf(abstractC0054d).zza(hVar).zza(abstractC0065o).zza((zzaeg<O, F>) zVar).zza((InterfaceC0080l) zVar));
        }
    }

    public final Task<Void> zza(h hVar, AbstractC0065o abstractC0065o, C0055e c0055e, String str, z zVar) {
        return zza((zzaci) new zzaci(c0055e, str).zza(hVar).zza(abstractC0065o).zza((zzaeg<Void, F>) zVar).zza((InterfaceC0080l) zVar));
    }

    public final Task<Void> zza(h hVar, AbstractC0065o abstractC0065o, String str, String str2, String str3, String str4, z zVar) {
        return zza((zzack) new zzack(str, str2, str3, str4).zza(hVar).zza(abstractC0065o).zza((zzaeg<Void, F>) zVar).zza((InterfaceC0080l) zVar));
    }

    public final Task<Void> zza(h hVar, AbstractC0065o abstractC0065o, u uVar, String str, z zVar) {
        zzafc.zza();
        return zza((zzacm) new zzacm(uVar, str).zza(hVar).zza(abstractC0065o).zza((zzaeg<Void, F>) zVar).zza((InterfaceC0080l) zVar));
    }

    public final Task<Void> zza(h hVar, AbstractC0065o abstractC0065o, z zVar) {
        return zza((zzaco) new zzaco().zza(hVar).zza(abstractC0065o).zza((zzaeg<Void, F>) zVar).zza((InterfaceC0080l) zVar));
    }

    public final Task<Void> zza(String str, String str2, String str3, String str4) {
        return zza(new zzacr(str, str2, str3, str4));
    }

    public final Task<Void> zza(h hVar, C0052b c0052b, String str) {
        return zza((zzacq) new zzacq(str, c0052b).zza(hVar));
    }

    public final Task<Void> zza(String str) {
        return zza(new zzacs(str));
    }

    public final Task<O> zza(h hVar, F f3, String str) {
        return zza((zzacv) new zzacv(str).zza(hVar).zza((zzaeg<O, F>) f3));
    }

    public final Task<O> zza(h hVar, AbstractC0054d abstractC0054d, String str, F f3) {
        return zza((zzacu) new zzacu(abstractC0054d, str).zza(hVar).zza((zzaeg<O, F>) f3));
    }

    public final Task<O> zza(h hVar, String str, String str2, F f3) {
        return zza((zzacx) new zzacx(str, str2).zza(hVar).zza((zzaeg<O, F>) f3));
    }

    public final Task<O> zza(h hVar, C0055e c0055e, String str, F f3) {
        return zza((zzacz) new zzacz(c0055e, str).zza(hVar).zza((zzaeg<O, F>) f3));
    }

    public final Task<O> zza(h hVar, u uVar, String str, F f3) {
        zzafc.zza();
        return zza((zzacy) new zzacy(uVar, str).zza(hVar).zza((zzaeg<O, F>) f3));
    }

    public final Task<Void> zza(C0077i c0077i, String str, String str2, long j3, boolean z3, boolean z4, String str3, String str4, String str5, boolean z5, x xVar, Executor executor, Activity activity) {
        zzadb zzadbVar = new zzadb(c0077i, str, str2, j3, z3, z4, str3, str4, str5, z5);
        zzadbVar.zza(xVar, activity, executor, str);
        return zza(zzadbVar);
    }

    public final Task<zzahs> zza(C0077i c0077i, String str) {
        return zza(new zzada(c0077i, str));
    }

    public final Task<Void> zza(C0077i c0077i, M0.z zVar, String str, long j3, boolean z3, boolean z4, String str2, String str3, String str4, boolean z5, x xVar, Executor executor, Activity activity) {
        String str5 = c0077i.f1163b;
        com.google.android.gms.common.internal.F.e(str5);
        zzadd zzaddVar = new zzadd(zVar, str5, str, j3, z3, z4, str2, str3, str4, z5);
        zzaddVar.zza(xVar, activity, executor, zVar.f1041a);
        return zza(zzaddVar);
    }

    public final Task<Void> zza(h hVar, AbstractC0065o abstractC0065o, String str, String str2, z zVar) {
        return zza((zzadc) new zzadc(((C0073e) abstractC0065o).f1142a.zzf(), str, str2).zza(hVar).zza(abstractC0065o).zza((zzaeg<Void, F>) zVar).zza((InterfaceC0080l) zVar));
    }

    public final Task<Void> zza(h hVar, AbstractC0065o abstractC0065o, u uVar, z zVar) {
        zzafc.zza();
        return zza((zzadj) new zzadj(uVar).zza(hVar).zza(abstractC0065o).zza((zzaeg<Void, F>) zVar).zza((InterfaceC0080l) zVar));
    }

    public final Task<Void> zza(h hVar, AbstractC0065o abstractC0065o, M0.F f3, z zVar) {
        return zza((zzadi) new zzadi(f3).zza(hVar).zza(abstractC0065o).zza((zzaeg<Void, F>) zVar).zza((InterfaceC0080l) zVar));
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [N0.c, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v2, types: [N0.c, java.lang.Object] */
    public static C0073e zza(h hVar, zzagl zzaglVar) {
        com.google.android.gms.common.internal.F.h(hVar);
        com.google.android.gms.common.internal.F.h(zzaglVar);
        ArrayList arrayList = new ArrayList();
        ?? obj = new Object();
        com.google.android.gms.common.internal.F.e("firebase");
        String zzi = zzaglVar.zzi();
        com.google.android.gms.common.internal.F.e(zzi);
        obj.f1134a = zzi;
        obj.f1135b = "firebase";
        obj.f1138f = zzaglVar.zzh();
        obj.f1136c = zzaglVar.zzg();
        Uri zzc = zzaglVar.zzc();
        if (zzc != null) {
            obj.d = zzc.toString();
            obj.f1137e = zzc;
        }
        obj.f1140j = zzaglVar.zzm();
        obj.f1141k = null;
        obj.f1139i = zzaglVar.zzj();
        arrayList.add(obj);
        List<zzahc> zzl = zzaglVar.zzl();
        if (zzl != null && !zzl.isEmpty()) {
            for (int i3 = 0; i3 < zzl.size(); i3++) {
                zzahc zzahcVar = zzl.get(i3);
                ?? obj2 = new Object();
                com.google.android.gms.common.internal.F.h(zzahcVar);
                obj2.f1134a = zzahcVar.zzd();
                String zzf = zzahcVar.zzf();
                com.google.android.gms.common.internal.F.e(zzf);
                obj2.f1135b = zzf;
                obj2.f1136c = zzahcVar.zzb();
                Uri zza = zzahcVar.zza();
                if (zza != null) {
                    obj2.d = zza.toString();
                    obj2.f1137e = zza;
                }
                obj2.f1138f = zzahcVar.zzc();
                obj2.f1139i = zzahcVar.zze();
                obj2.f1140j = false;
                obj2.f1141k = zzahcVar.zzg();
                arrayList.add(obj2);
            }
        }
        C0073e c0073e = new C0073e(hVar, arrayList);
        c0073e.f1149k = new C0074f(zzaglVar.zzb(), zzaglVar.zza());
        c0073e.f1150l = zzaglVar.zzn();
        c0073e.f1151m = zzaglVar.zze();
        c0073e.l(AbstractC0832d.G(zzaglVar.zzk()));
        List zzd = zzaglVar.zzd();
        if (zzd == null) {
            zzd = new ArrayList();
        }
        c0073e.f1153o = zzd;
        return c0073e;
    }

    public final void zza(h hVar, zzahk zzahkVar, x xVar, Activity activity, Executor executor) {
        zza((zzadn) new zzadn(zzahkVar).zza(hVar).zza(xVar, activity, executor, zzahkVar.zzd()));
    }
}
