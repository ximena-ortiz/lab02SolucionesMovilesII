package y;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.example.ubicacion_amigos.R;
/* renamed from: y.p  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class DialogInterface$OnCancelListenerC0853p extends AbstractComponentCallbacksC0856t implements DialogInterface.OnCancelListener, DialogInterface.OnDismissListener {
    public final DialogInterface$OnCancelListenerC0850m S;

    /* renamed from: T  reason: collision with root package name */
    public final DialogInterface$OnDismissListenerC0851n f6110T;

    /* renamed from: U  reason: collision with root package name */
    public int f6111U;

    /* renamed from: V  reason: collision with root package name */
    public int f6112V;

    /* renamed from: W  reason: collision with root package name */
    public boolean f6113W;

    /* renamed from: X  reason: collision with root package name */
    public boolean f6114X;

    /* renamed from: Y  reason: collision with root package name */
    public int f6115Y;

    /* renamed from: Z  reason: collision with root package name */
    public boolean f6116Z;

    /* renamed from: a0  reason: collision with root package name */
    public final d0.j f6117a0;

    /* renamed from: b0  reason: collision with root package name */
    public Dialog f6118b0;

    /* renamed from: c0  reason: collision with root package name */
    public boolean f6119c0;

    /* renamed from: d0  reason: collision with root package name */
    public boolean f6120d0;

    /* renamed from: e0  reason: collision with root package name */
    public boolean f6121e0;

    /* renamed from: f0  reason: collision with root package name */
    public boolean f6122f0;

    public DialogInterface$OnCancelListenerC0853p() {
        new a2.K(this, 21);
        this.S = new DialogInterface$OnCancelListenerC0850m(this);
        this.f6110T = new DialogInterface$OnDismissListenerC0851n(this);
        this.f6111U = 0;
        this.f6112V = 0;
        this.f6113W = true;
        this.f6114X = true;
        this.f6115Y = -1;
        this.f6117a0 = new d0.j(this, 19);
        this.f6122f0 = false;
    }

    @Override // y.AbstractComponentCallbacksC0856t
    public final void A() {
        this.f6138D = true;
        if (!this.f6121e0 && !this.f6120d0) {
            this.f6120d0 = true;
        }
        this.f6147N.g(this.f6117a0);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0044 A[Catch: all -> 0x0050, TryCatch #0 {all -> 0x0050, blocks: (B:12:0x001a, B:14:0x0027, B:24:0x003f, B:28:0x0046, B:30:0x004a, B:33:0x0052, B:27:0x0044, B:20:0x0031, B:22:0x0037, B:23:0x003c, B:34:0x006a), top: B:52:0x001a }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x004a A[Catch: all -> 0x0050, TryCatch #0 {all -> 0x0050, blocks: (B:12:0x001a, B:14:0x0027, B:24:0x003f, B:28:0x0046, B:30:0x004a, B:33:0x0052, B:27:0x0044, B:20:0x0031, B:22:0x0037, B:23:0x003c, B:34:0x006a), top: B:52:0x001a }] */
    @Override // y.AbstractComponentCallbacksC0856t
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.LayoutInflater B(android.os.Bundle r9) {
        /*
            r8 = this;
            android.view.LayoutInflater r9 = super.B(r9)
            boolean r0 = r8.f6114X
            r1 = 2
            java.lang.String r2 = "FragmentManager"
            if (r0 == 0) goto L9b
            boolean r3 = r8.f6116Z
            if (r3 == 0) goto L11
            goto L9b
        L11:
            if (r0 != 0) goto L14
            goto L72
        L14:
            boolean r0 = r8.f6122f0
            if (r0 != 0) goto L72
            r0 = 0
            r3 = 1
            r8.f6116Z = r3     // Catch: java.lang.Throwable -> L50
            android.app.Dialog r4 = r8.J()     // Catch: java.lang.Throwable -> L50
            r8.f6118b0 = r4     // Catch: java.lang.Throwable -> L50
            boolean r5 = r8.f6114X     // Catch: java.lang.Throwable -> L50
            r6 = 0
            if (r5 == 0) goto L6a
            int r5 = r8.f6111U     // Catch: java.lang.Throwable -> L50
            if (r5 == r3) goto L3c
            if (r5 == r1) goto L3c
            r7 = 3
            if (r5 == r7) goto L31
            goto L3f
        L31:
            android.view.Window r5 = r4.getWindow()     // Catch: java.lang.Throwable -> L50
            if (r5 == 0) goto L3c
            r7 = 24
            r5.addFlags(r7)     // Catch: java.lang.Throwable -> L50
        L3c:
            r4.requestWindowFeature(r3)     // Catch: java.lang.Throwable -> L50
        L3f:
            y.v r4 = r8.f6169t     // Catch: java.lang.Throwable -> L50
            if (r4 != 0) goto L44
            goto L46
        L44:
            y.w r6 = r4.f6178h     // Catch: java.lang.Throwable -> L50
        L46:
            boolean r4 = r6 instanceof android.app.Activity     // Catch: java.lang.Throwable -> L50
            if (r4 == 0) goto L52
            android.app.Dialog r4 = r8.f6118b0     // Catch: java.lang.Throwable -> L50
            r4.setOwnerActivity(r6)     // Catch: java.lang.Throwable -> L50
            goto L52
        L50:
            r9 = move-exception
            goto L6f
        L52:
            android.app.Dialog r4 = r8.f6118b0     // Catch: java.lang.Throwable -> L50
            boolean r5 = r8.f6113W     // Catch: java.lang.Throwable -> L50
            r4.setCancelable(r5)     // Catch: java.lang.Throwable -> L50
            android.app.Dialog r4 = r8.f6118b0     // Catch: java.lang.Throwable -> L50
            y.m r5 = r8.S     // Catch: java.lang.Throwable -> L50
            r4.setOnCancelListener(r5)     // Catch: java.lang.Throwable -> L50
            android.app.Dialog r4 = r8.f6118b0     // Catch: java.lang.Throwable -> L50
            y.n r5 = r8.f6110T     // Catch: java.lang.Throwable -> L50
            r4.setOnDismissListener(r5)     // Catch: java.lang.Throwable -> L50
            r8.f6122f0 = r3     // Catch: java.lang.Throwable -> L50
            goto L6c
        L6a:
            r8.f6118b0 = r6     // Catch: java.lang.Throwable -> L50
        L6c:
            r8.f6116Z = r0
            goto L72
        L6f:
            r8.f6116Z = r0
            throw r9
        L72:
            boolean r0 = android.util.Log.isLoggable(r2, r1)
            if (r0 == 0) goto L8e
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "get layout inflater for DialogFragment "
            r0.<init>(r1)
            r0.append(r8)
            java.lang.String r1 = " from dialog context"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            android.util.Log.d(r2, r0)
        L8e:
            android.app.Dialog r0 = r8.f6118b0
            if (r0 == 0) goto L9a
            android.content.Context r0 = r0.getContext()
            android.view.LayoutInflater r9 = r9.cloneInContext(r0)
        L9a:
            return r9
        L9b:
            boolean r0 = android.util.Log.isLoggable(r2, r1)
            if (r0 == 0) goto Ld6
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "getting layout inflater for DialogFragment "
            r0.<init>(r1)
            r0.append(r8)
            java.lang.String r0 = r0.toString()
            boolean r1 = r8.f6114X
            if (r1 != 0) goto Lc5
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "mShowsDialog = false: "
            r1.<init>(r3)
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            android.util.Log.d(r2, r0)
            goto Ld6
        Lc5:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "mCreatingDialog = true: "
            r1.<init>(r3)
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            android.util.Log.d(r2, r0)
        Ld6:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: y.DialogInterface$OnCancelListenerC0853p.B(android.os.Bundle):android.view.LayoutInflater");
    }

    @Override // y.AbstractComponentCallbacksC0856t
    public final void D(Bundle bundle) {
        Dialog dialog = this.f6118b0;
        if (dialog != null) {
            Bundle onSaveInstanceState = dialog.onSaveInstanceState();
            onSaveInstanceState.putBoolean("android:dialogShowing", false);
            bundle.putBundle("android:savedDialogState", onSaveInstanceState);
        }
        int i3 = this.f6111U;
        if (i3 != 0) {
            bundle.putInt("android:style", i3);
        }
        int i4 = this.f6112V;
        if (i4 != 0) {
            bundle.putInt("android:theme", i4);
        }
        boolean z3 = this.f6113W;
        if (!z3) {
            bundle.putBoolean("android:cancelable", z3);
        }
        boolean z4 = this.f6114X;
        if (!z4) {
            bundle.putBoolean("android:showsDialog", z4);
        }
        int i5 = this.f6115Y;
        if (i5 != -1) {
            bundle.putInt("android:backStackId", i5);
        }
    }

    @Override // y.AbstractComponentCallbacksC0856t
    public final void E() {
        this.f6138D = true;
        Dialog dialog = this.f6118b0;
        if (dialog != null) {
            this.f6119c0 = false;
            dialog.show();
            View decorView = this.f6118b0.getWindow().getDecorView();
            kotlin.jvm.internal.i.e(decorView, "<this>");
            decorView.setTag(R.id.view_tree_lifecycle_owner, this);
            decorView.setTag(R.id.view_tree_view_model_store_owner, this);
            decorView.setTag(R.id.view_tree_saved_state_registry_owner, this);
        }
    }

    @Override // y.AbstractComponentCallbacksC0856t
    public final void F() {
        this.f6138D = true;
        Dialog dialog = this.f6118b0;
        if (dialog != null) {
            dialog.hide();
        }
    }

    @Override // y.AbstractComponentCallbacksC0856t
    public final void G(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Bundle bundle2;
        super.G(layoutInflater, viewGroup, bundle);
        if (this.f6118b0 != null && bundle != null && (bundle2 = bundle.getBundle("android:savedDialogState")) != null) {
            this.f6118b0.onRestoreInstanceState(bundle2);
        }
    }

    public Dialog J() {
        if (Log.isLoggable("FragmentManager", 3)) {
            Log.d("FragmentManager", "onCreateDialog called for DialogFragment " + this);
        }
        return new c.o(H(), this.f6112V);
    }

    @Override // y.AbstractComponentCallbacksC0856t
    public final n1.C j() {
        return new C0852o(this, new r(this));
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        if (!this.f6119c0) {
            if (Log.isLoggable("FragmentManager", 3)) {
                Log.d("FragmentManager", "onDismiss called for DialogFragment " + this);
            }
            if (!this.f6120d0) {
                this.f6120d0 = true;
                this.f6121e0 = false;
                Dialog dialog = this.f6118b0;
                if (dialog != null) {
                    dialog.setOnDismissListener(null);
                    this.f6118b0.dismiss();
                }
                this.f6119c0 = true;
                if (this.f6115Y >= 0) {
                    J o3 = o();
                    int i3 = this.f6115Y;
                    if (i3 >= 0) {
                        o3.y(new H(o3, i3), true);
                        this.f6115Y = -1;
                        return;
                    }
                    throw new IllegalArgumentException(V.d(i3, "Bad id: "));
                }
                C0838a c0838a = new C0838a(o());
                c0838a.f6070o = true;
                J j3 = this.f6168s;
                if (j3 != null && j3 != c0838a.f6071p) {
                    throw new IllegalStateException("Cannot remove Fragment attached to a different FragmentManager. Fragment " + toString() + " is already attached to a FragmentManager.");
                }
                c0838a.b(new P(3, this));
                c0838a.d(true);
            }
        }
    }

    @Override // y.AbstractComponentCallbacksC0856t
    public final void u() {
        this.f6138D = true;
    }

    @Override // y.AbstractComponentCallbacksC0856t
    public final void w(AbstractActivityC0859w abstractActivityC0859w) {
        Object obj;
        super.w(abstractActivityC0859w);
        androidx.lifecycle.y yVar = this.f6147N;
        d0.j jVar = this.f6117a0;
        yVar.getClass();
        androidx.lifecycle.y.a("observeForever");
        androidx.lifecycle.x xVar = new androidx.lifecycle.x(yVar, jVar);
        h.f fVar = yVar.f3423b;
        h.c f3 = fVar.f(jVar);
        if (f3 != null) {
            obj = f3.f4812b;
        } else {
            h.c cVar = new h.c(jVar, xVar);
            fVar.d++;
            h.c cVar2 = fVar.f4818b;
            if (cVar2 == null) {
                fVar.f4817a = cVar;
                fVar.f4818b = cVar;
            } else {
                cVar2.f4813c = cVar;
                cVar.d = cVar2;
                fVar.f4818b = cVar;
            }
            obj = null;
        }
        androidx.lifecycle.x xVar2 = (androidx.lifecycle.x) obj;
        if (!(xVar2 instanceof androidx.lifecycle.w)) {
            if (xVar2 == null) {
                xVar.a(true);
            }
            if (!this.f6121e0) {
                this.f6120d0 = false;
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
    }

    @Override // y.AbstractComponentCallbacksC0856t
    public final void x(Bundle bundle) {
        boolean z3;
        super.x(bundle);
        new Handler();
        if (this.f6172x == 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.f6114X = z3;
        if (bundle != null) {
            this.f6111U = bundle.getInt("android:style", 0);
            this.f6112V = bundle.getInt("android:theme", 0);
            this.f6113W = bundle.getBoolean("android:cancelable", true);
            this.f6114X = bundle.getBoolean("android:showsDialog", this.f6114X);
            this.f6115Y = bundle.getInt("android:backStackId", -1);
        }
    }

    @Override // y.AbstractComponentCallbacksC0856t
    public final void z() {
        this.f6138D = true;
        Dialog dialog = this.f6118b0;
        if (dialog != null) {
            this.f6119c0 = true;
            dialog.setOnDismissListener(null);
            this.f6118b0.dismiss();
            if (!this.f6120d0) {
                onDismiss(this.f6118b0);
            }
            this.f6118b0 = null;
            this.f6122f0 = false;
        }
    }

    public void onCancel(DialogInterface dialogInterface) {
    }
}
