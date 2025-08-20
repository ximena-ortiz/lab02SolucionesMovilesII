package com.google.android.gms.internal.p002firebaseauthapi;

import J0.h;
import M0.AbstractC0054d;
import M0.AbstractC0065o;
import M0.x;
import N0.InterfaceC0080l;
import android.app.Activity;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.InterfaceC0426m;
import com.google.android.gms.common.api.internal.LifecycleCallback;
import com.google.android.gms.common.internal.F;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.gms.internal.firebase-auth-api.zzaeg  reason: invalid package */
/* loaded from: classes.dex */
public abstract class zzaeg<ResultT, CallbackT> implements zzaer<ResultT> {
    protected final int zza;
    protected h zzc;
    protected AbstractC0065o zzd;
    protected CallbackT zze;
    protected InterfaceC0080l zzf;
    protected zzaeh<ResultT> zzg;
    protected Executor zzi;
    protected zzagw zzj;
    protected zzagl zzk;
    protected zzafw zzl;
    protected zzahg zzm;
    protected AbstractC0054d zzn;
    protected String zzo;
    protected String zzp;
    protected zzzs zzq;
    protected zzagt zzr;
    protected zzags zzs;
    protected zzahs zzt;
    private boolean zzu;
    protected final zzaei zzb = new zzaei(this);
    protected final List<x> zzh = new ArrayList();

    /* renamed from: com.google.android.gms.internal.firebase-auth-api.zzaeg$zza */
    /* loaded from: classes.dex */
    public static class zza extends LifecycleCallback {
        private final List<x> zza;

        private zza(InterfaceC0426m interfaceC0426m, List<x> list) {
            super(interfaceC0426m);
            this.mLifecycleFragment.d("PhoneAuthActivityStopCallback", this);
            this.zza = list;
        }

        public static void zza(Activity activity, List<x> list) {
            InterfaceC0426m fragment = LifecycleCallback.getFragment(activity);
            if (((zza) fragment.e(zza.class, "PhoneAuthActivityStopCallback")) == null) {
                new zza(fragment, list);
            }
        }

        @Override // com.google.android.gms.common.api.internal.LifecycleCallback
        public void onStop() {
            synchronized (this.zza) {
                this.zza.clear();
            }
        }
    }

    public zzaeg(int i3) {
        this.zza = i3;
    }

    public abstract void zzb();

    public final void zzb(ResultT resultt) {
        this.zzu = true;
        this.zzg.zza(resultt, null);
    }

    public final zzaeg<ResultT, CallbackT> zza(CallbackT callbackt) {
        F.i(callbackt, "external callback cannot be null");
        this.zze = callbackt;
        return this;
    }

    public final zzaeg<ResultT, CallbackT> zza(InterfaceC0080l interfaceC0080l) {
        F.i(interfaceC0080l, "external failure callback cannot be null");
        this.zzf = interfaceC0080l;
        return this;
    }

    public final zzaeg<ResultT, CallbackT> zza(h hVar) {
        F.i(hVar, "firebaseApp cannot be null");
        this.zzc = hVar;
        return this;
    }

    public final zzaeg<ResultT, CallbackT> zza(AbstractC0065o abstractC0065o) {
        F.i(abstractC0065o, "firebaseUser cannot be null");
        this.zzd = abstractC0065o;
        return this;
    }

    public final zzaeg<ResultT, CallbackT> zza(x xVar, Activity activity, Executor executor, String str) {
        x zza2 = zzafc.zza(str, xVar, this);
        synchronized (this.zzh) {
            List<x> list = this.zzh;
            F.h(zza2);
            list.add(zza2);
        }
        if (activity != null) {
            zza.zza(activity, this.zzh);
        }
        F.h(executor);
        this.zzi = executor;
        return this;
    }

    public static /* synthetic */ void zza(zzaeg zzaegVar) {
        zzaegVar.zzb();
        F.j("no success or failure set on method implementation", zzaegVar.zzu);
    }

    public static /* synthetic */ void zza(zzaeg zzaegVar, Status status) {
        InterfaceC0080l interfaceC0080l = zzaegVar.zzf;
        if (interfaceC0080l != null) {
            interfaceC0080l.zza(status);
        }
    }

    public final void zza(Status status) {
        this.zzu = true;
        this.zzg.zza(null, status);
    }
}
