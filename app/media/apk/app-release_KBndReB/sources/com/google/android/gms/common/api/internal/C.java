package com.google.android.gms.common.api.internal;

import android.app.PendingIntent;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import com.google.android.gms.internal.base.zau;
import e0.C0537a;
import e0.C0540d;
import e0.C0541e;
import i.C0577c;
import java.util.concurrent.atomic.AtomicReference;
/* loaded from: classes.dex */
public final class C extends LifecycleCallback implements DialogInterface.OnCancelListener {

    /* renamed from: a  reason: collision with root package name */
    public volatile boolean f3943a;

    /* renamed from: b  reason: collision with root package name */
    public final AtomicReference f3944b;

    /* renamed from: c  reason: collision with root package name */
    public final zau f3945c;
    public final C0540d d;

    /* renamed from: e  reason: collision with root package name */
    public final C0577c f3946e;

    /* renamed from: f  reason: collision with root package name */
    public final C0422i f3947f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C(InterfaceC0426m interfaceC0426m, C0422i c0422i) {
        super(interfaceC0426m);
        C0540d c0540d = C0540d.d;
        this.f3944b = new AtomicReference(null);
        this.f3945c = new zau(Looper.getMainLooper());
        this.d = c0540d;
        this.f3946e = new C0577c(0);
        this.f3947f = c0422i;
        this.mLifecycleFragment.d("ConnectionlessLifecycleHelper", this);
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public final void onActivityResult(int i3, int i4, Intent intent) {
        AtomicReference atomicReference = this.f3944b;
        c0 c0Var = (c0) atomicReference.get();
        C0422i c0422i = this.f3947f;
        if (i3 != 1) {
            if (i3 == 2) {
                int c3 = this.d.c(getActivity(), C0541e.f4750a);
                if (c3 == 0) {
                    atomicReference.set(null);
                    zau zauVar = c0422i.f4036n;
                    zauVar.sendMessage(zauVar.obtainMessage(3));
                    return;
                } else if (c0Var == null) {
                    return;
                } else {
                    if (c0Var.f4005b.f4741b == 18 && c3 == 18) {
                        return;
                    }
                }
            }
        } else if (i4 == -1) {
            atomicReference.set(null);
            zau zauVar2 = c0422i.f4036n;
            zauVar2.sendMessage(zauVar2.obtainMessage(3));
            return;
        } else if (i4 == 0) {
            if (c0Var == null) {
                return;
            }
            int i5 = 13;
            if (intent != null) {
                i5 = intent.getIntExtra("<<ResolutionFailureErrorDetail>>", 13);
            }
            C0537a c0537a = new C0537a(1, i5, null, c0Var.f4005b.toString());
            atomicReference.set(null);
            c0422i.j(c0537a, c0Var.f4004a);
            return;
        }
        if (c0Var != null) {
            atomicReference.set(null);
            c0422i.j(c0Var.f4005b, c0Var.f4004a);
        }
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        int i3;
        C0537a c0537a = new C0537a(13, null);
        AtomicReference atomicReference = this.f3944b;
        c0 c0Var = (c0) atomicReference.get();
        if (c0Var == null) {
            i3 = -1;
        } else {
            i3 = c0Var.f4004a;
        }
        atomicReference.set(null);
        this.f3947f.j(c0537a, i3);
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public final void onCreate(Bundle bundle) {
        c0 c0Var;
        super.onCreate(bundle);
        if (bundle != null) {
            AtomicReference atomicReference = this.f3944b;
            if (bundle.getBoolean("resolving_error", false)) {
                c0Var = new c0(new C0537a(bundle.getInt("failed_status"), (PendingIntent) bundle.getParcelable("failed_resolution")), bundle.getInt("failed_client_id", -1));
            } else {
                c0Var = null;
            }
            atomicReference.set(c0Var);
        }
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public final void onResume() {
        super.onResume();
        if (!this.f3946e.isEmpty()) {
            this.f3947f.b(this);
        }
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        c0 c0Var = (c0) this.f3944b.get();
        if (c0Var == null) {
            return;
        }
        bundle.putBoolean("resolving_error", true);
        bundle.putInt("failed_client_id", c0Var.f4004a);
        C0537a c0537a = c0Var.f4005b;
        bundle.putInt("failed_status", c0537a.f4741b);
        bundle.putParcelable("failed_resolution", c0537a.f4742c);
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public final void onStart() {
        super.onStart();
        this.f3943a = true;
        if (!this.f3946e.isEmpty()) {
            this.f3947f.b(this);
        }
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public final void onStop() {
        this.f3943a = false;
        C0422i c0422i = this.f3947f;
        c0422i.getClass();
        synchronized (C0422i.f4022r) {
            try {
                if (c0422i.f4033k == this) {
                    c0422i.f4033k = null;
                    c0422i.f4034l.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
