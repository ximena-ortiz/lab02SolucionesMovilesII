package com.google.firebase.auth;

import B.d;
import B2.x0;
import F.e;
import J0.h;
import J0.j;
import M0.AbstractC0054d;
import M0.AbstractC0065o;
import M0.C0051a;
import M0.C0052b;
import M0.C0053c;
import M0.C0055e;
import M0.C0057g;
import M0.C0058h;
import M0.G;
import M0.H;
import M0.L;
import M0.N;
import M0.P;
import M0.u;
import M0.v;
import M0.x;
import M0.z;
import N0.B;
import N0.C0073e;
import N0.C0077i;
import N0.C0083o;
import N0.InterfaceC0069a;
import N0.s;
import N0.w;
import N0.y;
import Q1.S;
import android.app.Activity;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.F;
import com.google.android.gms.internal.p002firebaseauthapi.zzabq;
import com.google.android.gms.internal.p002firebaseauthapi.zzadr;
import com.google.android.gms.internal.p002firebaseauthapi.zzadu;
import com.google.android.gms.internal.p002firebaseauthapi.zzafc;
import com.google.android.gms.internal.p002firebaseauthapi.zzagw;
import com.google.android.gms.internal.p002firebaseauthapi.zzan;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.android.recaptcha.RecaptchaAction;
import f1.b;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import y.V;
/* loaded from: classes.dex */
public class FirebaseAuth implements InterfaceC0069a {

    /* renamed from: A  reason: collision with root package name */
    public final Executor f4351A;

    /* renamed from: B  reason: collision with root package name */
    public String f4352B;

    /* renamed from: a  reason: collision with root package name */
    public final h f4353a;

    /* renamed from: b  reason: collision with root package name */
    public final CopyOnWriteArrayList f4354b;

    /* renamed from: c  reason: collision with root package name */
    public final CopyOnWriteArrayList f4355c;
    public final CopyOnWriteArrayList d;

    /* renamed from: e  reason: collision with root package name */
    public final zzabq f4356e;

    /* renamed from: f  reason: collision with root package name */
    public AbstractC0065o f4357f;

    /* renamed from: g  reason: collision with root package name */
    public final e f4358g;

    /* renamed from: h  reason: collision with root package name */
    public final Object f4359h;

    /* renamed from: i  reason: collision with root package name */
    public String f4360i;

    /* renamed from: j  reason: collision with root package name */
    public final Object f4361j;

    /* renamed from: k  reason: collision with root package name */
    public String f4362k;

    /* renamed from: l  reason: collision with root package name */
    public w f4363l;

    /* renamed from: m  reason: collision with root package name */
    public final RecaptchaAction f4364m;

    /* renamed from: n  reason: collision with root package name */
    public final RecaptchaAction f4365n;

    /* renamed from: o  reason: collision with root package name */
    public final RecaptchaAction f4366o;

    /* renamed from: p  reason: collision with root package name */
    public final RecaptchaAction f4367p;

    /* renamed from: q  reason: collision with root package name */
    public final RecaptchaAction f4368q;

    /* renamed from: r  reason: collision with root package name */
    public final RecaptchaAction f4369r;

    /* renamed from: s  reason: collision with root package name */
    public final d f4370s;

    /* renamed from: t  reason: collision with root package name */
    public final B f4371t;
    public final C0083o u;

    /* renamed from: v  reason: collision with root package name */
    public final b f4372v;

    /* renamed from: w  reason: collision with root package name */
    public final b f4373w;

    /* renamed from: x  reason: collision with root package name */
    public y f4374x;

    /* renamed from: y  reason: collision with root package name */
    public final Executor f4375y;

    /* renamed from: z  reason: collision with root package name */
    public final Executor f4376z;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x01a5, code lost:
        if (r11.equals("com.google.firebase.auth.internal.NONGMSCORE_REAUTHENTICATE") == false) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:71:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.Object, F.e] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public FirebaseAuth(J0.h r7, f1.b r8, f1.b r9, java.util.concurrent.Executor r10, java.util.concurrent.Executor r11, java.util.concurrent.ScheduledExecutorService r12, java.util.concurrent.Executor r13) {
        /*
            Method dump skipped, instructions count: 600
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.auth.FirebaseAuth.<init>(J0.h, f1.b, f1.b, java.util.concurrent.Executor, java.util.concurrent.Executor, java.util.concurrent.ScheduledExecutorService, java.util.concurrent.Executor):void");
    }

    public static FirebaseAuth getInstance() {
        h d = h.d();
        d.a();
        return (FirebaseAuth) d.d.a(FirebaseAuth.class);
    }

    public static void j(j jVar, v vVar, String str) {
        Log.e("FirebaseAuth", "Invoking verification failure callback for phone number/uid - " + str);
        x zza = zzafc.zza(str, vVar.f1032c, null);
        x0 x0Var = new x0();
        x0Var.f181c = zza;
        x0Var.f180b = jVar;
        vVar.d.execute(x0Var);
    }

    public static void k(v vVar) {
        String str;
        String str2;
        RecaptchaAction recaptchaAction;
        C0077i c0077i = vVar.f1036h;
        Executor executor = vVar.d;
        Activity activity = vVar.f1034f;
        S s2 = vVar.f1032c;
        M0.w wVar = vVar.f1035g;
        FirebaseAuth firebaseAuth = vVar.f1030a;
        if (c0077i != null) {
            if (c0077i.f1162a != null) {
                String str3 = vVar.f1033e;
                F.e(str3);
                str = str3;
                str2 = str;
            } else {
                z zVar = vVar.f1037i;
                F.h(zVar);
                String str4 = zVar.f1041a;
                F.e(str4);
                str = zVar.d;
                str2 = str4;
            }
            if (wVar == null || !zzafc.zza(str2, s2, activity, executor)) {
                if (c0077i.f1162a != null) {
                    recaptchaAction = firebaseAuth.f4368q;
                } else {
                    recaptchaAction = firebaseAuth.f4369r;
                }
                RecaptchaAction recaptchaAction2 = recaptchaAction;
                firebaseAuth.u.a(firebaseAuth, str, vVar.f1034f, firebaseAuth.r(), vVar.f1038j, vVar.f1039k, recaptchaAction2).addOnCompleteListener(new L(firebaseAuth, vVar, str2, 1));
                return;
            }
            return;
        }
        String str5 = vVar.f1033e;
        F.e(str5);
        if (wVar != null || !zzafc.zza(str5, s2, activity, executor)) {
            firebaseAuth.u.a(firebaseAuth, str5, vVar.f1034f, firebaseAuth.r(), vVar.f1038j, vVar.f1039k, firebaseAuth.f4367p).addOnCompleteListener(new L(firebaseAuth, vVar, str5, 0));
        }
    }

    public static void l(FirebaseAuth firebaseAuth, AbstractC0065o abstractC0065o) {
        if (abstractC0065o != null) {
            String str = ((C0073e) abstractC0065o).f1143b.f1134a;
            Log.d("FirebaseAuth", "Notifying auth state listeners about user ( " + str + " ).");
        } else {
            Log.d("FirebaseAuth", "Notifying auth state listeners about a sign-out event.");
        }
        firebaseAuth.f4351A.execute(new M0.S(firebaseAuth));
    }

    /* JADX WARN: Removed duplicated region for block: B:138:0x031e  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0322  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0334  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0338  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x033f  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0369  */
    /* JADX WARN: Removed duplicated region for block: B:193:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00d7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void m(com.google.firebase.auth.FirebaseAuth r18, M0.AbstractC0065o r19, com.google.android.gms.internal.p002firebaseauthapi.zzagw r20, boolean r21, boolean r22) {
        /*
            Method dump skipped, instructions count: 947
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.auth.FirebaseAuth.m(com.google.firebase.auth.FirebaseAuth, M0.o, com.google.android.gms.internal.firebase-auth-api.zzagw, boolean, boolean):void");
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [g1.b, java.lang.Object] */
    public static void o(FirebaseAuth firebaseAuth, AbstractC0065o abstractC0065o) {
        String str;
        if (abstractC0065o != null) {
            String str2 = ((C0073e) abstractC0065o).f1143b.f1134a;
            Log.d("FirebaseAuth", "Notifying id token listeners about user ( " + str2 + " ).");
        } else {
            Log.d("FirebaseAuth", "Notifying id token listeners about a sign-out event.");
        }
        if (abstractC0065o != null) {
            str = ((C0073e) abstractC0065o).f1142a.zzc();
        } else {
            str = null;
        }
        ?? obj = new Object();
        obj.f4803a = str;
        firebaseAuth.f4351A.execute(new M0.S(firebaseAuth, obj));
    }

    public final String a() {
        String str;
        synchronized (this.f4359h) {
            str = this.f4360i;
        }
        return str;
    }

    public final String b() {
        String str;
        synchronized (this.f4361j) {
            str = this.f4362k;
        }
        return str;
    }

    public final Task c(String str, C0052b c0052b) {
        F.e(str);
        if (c0052b == null) {
            c0052b = new C0052b(new C0051a());
        }
        String str2 = this.f4360i;
        if (str2 != null) {
            c0052b.f1001j = str2;
        }
        c0052b.f1002k = 1;
        return new P(this, str, c0052b, 0).K(this, this.f4362k, this.f4364m);
    }

    public final void d(String str) {
        String concat;
        F.e(str);
        if (str.startsWith("chrome-extension://")) {
            this.f4352B = str;
            return;
        }
        if (str.contains("://")) {
            concat = str;
        } else {
            concat = "http://".concat(str);
        }
        try {
            String host = new URI(concat).getHost();
            F.h(host);
            this.f4352B = host;
        } catch (URISyntaxException e3) {
            if (Log.isLoggable("FirebaseAuth", 4)) {
                String message = e3.getMessage();
                Log.i("FirebaseAuth", "Error parsing URL: '" + str + "', " + message);
            }
            this.f4352B = str;
        }
    }

    public final void e(String str) {
        F.e(str);
        synchronized (this.f4359h) {
            this.f4360i = str;
        }
    }

    public final void f(String str) {
        F.e(str);
        synchronized (this.f4361j) {
            this.f4362k = str;
        }
    }

    public final Task g(AbstractC0054d abstractC0054d) {
        C0053c c0053c;
        boolean z3;
        AbstractC0054d j3 = abstractC0054d.j();
        if (j3 instanceof C0055e) {
            C0055e c0055e = (C0055e) j3;
            String str = c0055e.f1010c;
            if (TextUtils.isEmpty(str)) {
                String str2 = c0055e.f1009b;
                F.h(str2);
                String str3 = this.f4362k;
                return new H(this, c0055e.f1008a, false, null, str2, str3).K(this, str3, this.f4365n);
            }
            F.e(str);
            zzan zzanVar = C0053c.d;
            F.e(str);
            try {
                c0053c = new C0053c(str);
            } catch (IllegalArgumentException unused) {
                c0053c = null;
            }
            if (c0053c != null && !TextUtils.equals(this.f4362k, c0053c.f1007c)) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z3) {
                return Tasks.forException(zzadr.zza(new Status(17072, null, null, null)));
            }
            return new G(this, false, null, c0055e).K(this, this.f4362k, this.f4364m);
        }
        boolean z4 = j3 instanceof u;
        h hVar = this.f4353a;
        zzabq zzabqVar = this.f4356e;
        if (z4) {
            return zzabqVar.zza(hVar, (u) j3, this.f4362k, (N0.F) new C0058h(this));
        }
        return zzabqVar.zza(hVar, j3, this.f4362k, new C0058h(this));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [N0.z, M0.g] */
    public final Task h(AbstractC0065o abstractC0065o, AbstractC0054d abstractC0054d) {
        F.h(abstractC0065o);
        if (abstractC0054d instanceof C0055e) {
            return new N(this, abstractC0065o, (C0055e) abstractC0054d.j(), 0).K(this, abstractC0065o.h(), this.f4366o);
        }
        AbstractC0054d j3 = abstractC0054d.j();
        ?? c0057g = new C0057g(this, 0);
        return this.f4356e.zza(this.f4353a, abstractC0065o, j3, (String) null, (N0.z) c0057g);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [N0.z, M0.g] */
    public final Task i(AbstractC0065o abstractC0065o, boolean z3) {
        if (abstractC0065o == null) {
            return Tasks.forException(zzadr.zza(new Status(17495, null, null, null)));
        }
        zzagw zzagwVar = ((C0073e) abstractC0065o).f1142a;
        if (zzagwVar.zzg() && !z3) {
            return Tasks.forResult(s.a(zzagwVar.zzc()));
        }
        return this.f4356e.zza(this.f4353a, abstractC0065o, zzagwVar.zzd(), (N0.z) new C0057g(this, 1));
    }

    public final synchronized w n() {
        return this.f4363l;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [N0.z, M0.g] */
    /* JADX WARN: Type inference failed for: r6v0, types: [N0.z, M0.g] */
    public final Task p(AbstractC0065o abstractC0065o, AbstractC0054d abstractC0054d) {
        C0053c c0053c;
        F.h(abstractC0065o);
        AbstractC0054d j3 = abstractC0054d.j();
        if (j3 instanceof C0055e) {
            C0055e c0055e = (C0055e) j3;
            if ("password".equals(c0055e.i())) {
                String str = c0055e.f1009b;
                F.e(str);
                String h3 = abstractC0065o.h();
                return new H(this, c0055e.f1008a, true, abstractC0065o, str, h3).K(this, h3, this.f4365n);
            }
            String str2 = c0055e.f1010c;
            F.e(str2);
            zzan zzanVar = C0053c.d;
            F.e(str2);
            try {
                c0053c = new C0053c(str2);
            } catch (IllegalArgumentException unused) {
                c0053c = null;
            }
            if (c0053c != null && !TextUtils.equals(this.f4362k, c0053c.f1007c)) {
                return Tasks.forException(zzadr.zza(new Status(17072, null, null, null)));
            }
            return new G(this, true, abstractC0065o, c0055e).K(this, this.f4362k, this.f4364m);
        } else if (j3 instanceof u) {
            return this.f4356e.zzb(this.f4353a, abstractC0065o, (u) j3, this.f4362k, (N0.z) new C0057g(this, 0));
        } else {
            return this.f4356e.zzc(this.f4353a, abstractC0065o, j3, abstractC0065o.h(), new C0057g(this, 0));
        }
    }

    public final void q() {
        d dVar = this.f4370s;
        F.h(dVar);
        AbstractC0065o abstractC0065o = this.f4357f;
        if (abstractC0065o != null) {
            ((SharedPreferences) dVar.f59b).edit().remove(V.e("com.google.firebase.auth.GET_TOKEN_RESPONSE.", ((C0073e) abstractC0065o).f1143b.f1134a)).apply();
            this.f4357f = null;
        }
        ((SharedPreferences) dVar.f59b).edit().remove("com.google.firebase.auth.FIREBASE_USER").apply();
        o(this, null);
        l(this, null);
    }

    public final boolean r() {
        h hVar = this.f4353a;
        hVar.a();
        return zzadu.zza(hVar.f762a);
    }

    public final synchronized y s() {
        if (this.f4374x == null) {
            h hVar = this.f4353a;
            F.h(hVar);
            this.f4374x = new y(hVar);
        }
        return this.f4374x;
    }

    public static FirebaseAuth getInstance(h hVar) {
        hVar.a();
        return (FirebaseAuth) hVar.d.a(FirebaseAuth.class);
    }
}
