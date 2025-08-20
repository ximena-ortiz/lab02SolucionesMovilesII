package com.google.android.gms.common.api.internal;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.PendingIntent;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.IBinder;
import android.os.IInterface;
import android.util.Log;
import android.widget.ProgressBar;
import com.google.android.gms.common.api.GoogleApiActivity;
import com.google.android.gms.common.internal.AbstractBinderC0439a;
import com.google.android.gms.common.internal.InterfaceC0452n;
import com.google.android.gms.internal.base.zao;
import com.google.android.gms.internal.base.zau;
import com.google.android.gms.internal.common.zza;
import e0.AbstractC0544h;
import e0.C0537a;
import e0.C0540d;
import java.util.Set;
/* loaded from: classes.dex */
public final class d0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4010a;

    /* renamed from: b  reason: collision with root package name */
    public final Object f4011b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Object f4012c;

    public /* synthetic */ d0(int i3, Object obj, Object obj2) {
        this.f4010a = i3;
        this.f4012c = obj;
        this.f4011b = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v28, types: [com.google.android.gms.internal.common.zza] */
    @Override // java.lang.Runnable
    public final void run() {
        boolean z3;
        InterfaceC0452n interfaceC0452n;
        Set set;
        InterfaceC0452n interfaceC0452n2;
        InterfaceC0452n interfaceC0452n3 = null;
        boolean z4 = false;
        switch (this.f4010a) {
            case 0:
                if (((C) this.f4012c).f3943a) {
                    C0537a c0537a = ((c0) this.f4011b).f4005b;
                    if (c0537a.f4741b != 0 && c0537a.f4742c != null) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (z3) {
                        C c3 = (C) this.f4012c;
                        InterfaceC0426m interfaceC0426m = c3.mLifecycleFragment;
                        Activity activity = c3.getActivity();
                        PendingIntent pendingIntent = c0537a.f4742c;
                        com.google.android.gms.common.internal.F.h(pendingIntent);
                        int i3 = ((c0) this.f4011b).f4004a;
                        int i4 = GoogleApiActivity.f3923b;
                        Intent intent = new Intent(activity, GoogleApiActivity.class);
                        intent.putExtra("pending_intent", pendingIntent);
                        intent.putExtra("failing_client_id", i3);
                        intent.putExtra("notify_manager", false);
                        interfaceC0426m.f(1, intent);
                        return;
                    }
                    C c4 = (C) this.f4012c;
                    if (c4.d.a(c4.getActivity(), c0537a.f4741b, null) != null) {
                        C c5 = (C) this.f4012c;
                        C0540d c0540d = c5.d;
                        Activity activity2 = c5.getActivity();
                        C c6 = (C) this.f4012c;
                        c0540d.h(activity2, c6.mLifecycleFragment, c0537a.f4741b, c6);
                        return;
                    } else if (c0537a.f4741b == 18) {
                        C c7 = (C) this.f4012c;
                        C0540d c0540d2 = c7.d;
                        Activity activity3 = c7.getActivity();
                        c0540d2.getClass();
                        ProgressBar progressBar = new ProgressBar(activity3, null, 16842874);
                        progressBar.setIndeterminate(true);
                        progressBar.setVisibility(0);
                        AlertDialog.Builder builder = new AlertDialog.Builder(activity3);
                        builder.setView(progressBar);
                        builder.setMessage(com.google.android.gms.common.internal.x.c(activity3, 18));
                        builder.setPositiveButton("", (DialogInterface.OnClickListener) null);
                        AlertDialog create = builder.create();
                        C0540d.f(activity3, create, "GooglePlayServicesUpdatingDialog", (C) this.f4012c);
                        C c8 = (C) this.f4012c;
                        C0540d c0540d3 = c8.d;
                        Context applicationContext = c8.getActivity().getApplicationContext();
                        B b3 = new B(this, create);
                        c0540d3.getClass();
                        IntentFilter intentFilter = new IntentFilter("android.intent.action.PACKAGE_ADDED");
                        intentFilter.addDataScheme("package");
                        N0.q qVar = new N0.q(b3);
                        zao.zaa(applicationContext, qVar, intentFilter);
                        qVar.f1182b = applicationContext;
                        if (!AbstractC0544h.b(applicationContext)) {
                            C c9 = (C) this.f4012c;
                            c9.f3944b.set(null);
                            zau zauVar = c9.f3947f.f4036n;
                            zauVar.sendMessage(zauVar.obtainMessage(3));
                            if (create.isShowing()) {
                                create.dismiss();
                            }
                            synchronized (qVar) {
                                try {
                                    Context context = (Context) qVar.f1182b;
                                    if (context != null) {
                                        context.unregisterReceiver(qVar);
                                    }
                                    qVar.f1182b = null;
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                            return;
                        }
                        return;
                    } else {
                        C c10 = (C) this.f4012c;
                        int i5 = ((c0) this.f4011b).f4004a;
                        c10.f3944b.set(null);
                        c10.f3947f.j(c0537a, i5);
                        return;
                    }
                }
                return;
            case 1:
                Y1.d0 d0Var = (Y1.d0) this.f4012c;
                G g3 = (G) ((C0422i) d0Var.f2470g).f4032j.get((C0415b) d0Var.d);
                if (g3 != null) {
                    C0537a c0537a2 = (C0537a) this.f4011b;
                    if (c0537a2.f4741b == 0) {
                        z4 = true;
                    }
                    if (z4) {
                        d0Var.f2466b = true;
                        com.google.android.gms.common.api.g gVar = (com.google.android.gms.common.api.g) d0Var.f2467c;
                        if (gVar.requiresSignIn()) {
                            if (d0Var.f2466b && (interfaceC0452n = (InterfaceC0452n) d0Var.f2468e) != null) {
                                gVar.getRemoteService(interfaceC0452n, (Set) d0Var.f2469f);
                                return;
                            }
                            return;
                        }
                        try {
                            gVar.getRemoteService(null, gVar.getScopesForConnectionlessNonSignIn());
                            return;
                        } catch (SecurityException e3) {
                            Log.e("GoogleApiManager", "Failed to get service from broker. ", e3);
                            gVar.disconnect("Failed to get service from broker.");
                            g3.p(new C0537a(10), null);
                            return;
                        }
                    }
                    g3.p(c0537a2, null);
                    return;
                }
                return;
            case 2:
                InterfaceC0428o interfaceC0428o = (InterfaceC0428o) this.f4012c;
                Object obj = ((C0429p) this.f4011b).f4042b;
                if (obj == null) {
                    interfaceC0428o.onNotifyListenerFailed();
                    return;
                }
                try {
                    interfaceC0428o.notifyListener(obj);
                    return;
                } catch (RuntimeException e4) {
                    interfaceC0428o.onNotifyListenerFailed();
                    throw e4;
                }
            default:
                B0.g gVar2 = (B0.g) this.f4011b;
                C0537a c0537a3 = gVar2.f72b;
                if (c0537a3.f4741b == 0) {
                    z4 = true;
                }
                T t2 = (T) this.f4012c;
                if (z4) {
                    com.google.android.gms.common.internal.B b4 = gVar2.f73c;
                    com.google.android.gms.common.internal.F.h(b4);
                    C0537a c0537a4 = b4.f4066c;
                    if (c0537a4.f4741b == 0) {
                        Y1.d0 d0Var2 = t2.f3990h;
                        IBinder iBinder = b4.f4065b;
                        if (iBinder != null) {
                            int i6 = AbstractBinderC0439a.f4106a;
                            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                            if (queryLocalInterface instanceof InterfaceC0452n) {
                                interfaceC0452n2 = (InterfaceC0452n) queryLocalInterface;
                            } else {
                                interfaceC0452n2 = new zza(iBinder, "com.google.android.gms.common.internal.IAccountAccessor");
                            }
                            interfaceC0452n3 = interfaceC0452n2;
                        }
                        d0Var2.getClass();
                        if (interfaceC0452n3 != null && (set = t2.d) != null) {
                            d0Var2.f2468e = interfaceC0452n3;
                            d0Var2.f2469f = set;
                            if (d0Var2.f2466b) {
                                ((com.google.android.gms.common.api.g) d0Var2.f2467c).getRemoteService(interfaceC0452n3, set);
                            }
                        } else {
                            Log.wtf("GoogleApiManager", "Received null response from onSignInSuccess", new Exception());
                            d0Var2.f(new C0537a(4));
                        }
                    } else {
                        Log.wtf("SignInCoordinator", "Sign-in succeeded with resolve account failure: ".concat(String.valueOf(c0537a4)), new Exception());
                        t2.f3990h.f(c0537a4);
                        t2.f3989f.disconnect();
                        return;
                    }
                } else {
                    t2.f3990h.f(c0537a3);
                }
                t2.f3989f.disconnect();
                return;
        }
    }

    public /* synthetic */ d0(C0429p c0429p, InterfaceC0428o interfaceC0428o) {
        this.f4010a = 2;
        this.f4011b = c0429p;
        this.f4012c = interfaceC0428o;
    }
}
