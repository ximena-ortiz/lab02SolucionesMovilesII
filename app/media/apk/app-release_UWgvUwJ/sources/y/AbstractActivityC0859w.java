package y;

import a2.C0243E;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.MenuItem;
import android.view.View;
import androidx.lifecycle.EnumC0335k;
import androidx.lifecycle.EnumC0336l;
import c.C0372e;
import c.C0373f;
import e0.C0545i;
import java.util.concurrent.CopyOnWriteArraySet;
import l.InterfaceC0612d;
/* renamed from: y.w  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractActivityC0859w extends c.n implements InterfaceC0612d {

    /* renamed from: t  reason: collision with root package name */
    public boolean f6184t;
    public boolean u;

    /* renamed from: r  reason: collision with root package name */
    public final C0545i f6182r = new C0545i(new C0858v(this), 21);

    /* renamed from: s  reason: collision with root package name */
    public final androidx.lifecycle.t f6183s = new androidx.lifecycle.t(this);

    /* renamed from: v  reason: collision with root package name */
    public boolean f6185v = true;

    public AbstractActivityC0859w() {
        ((F.e) this.f3632e.f558c).g("android:support:lifecycle", new C0372e(this, 1));
        d(new s.a(this) { // from class: y.u

            /* renamed from: b  reason: collision with root package name */
            public final /* synthetic */ AbstractActivityC0859w f6176b;

            {
                this.f6176b = this;
            }

            @Override // s.a
            public final void accept(Object obj) {
                switch (r2) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        this.f6176b.f6182r.z();
                        return;
                    default:
                        Intent intent = (Intent) obj;
                        this.f6176b.f6182r.z();
                        return;
                }
            }
        });
        this.f3640m.add(new s.a(this) { // from class: y.u

            /* renamed from: b  reason: collision with root package name */
            public final /* synthetic */ AbstractActivityC0859w f6176b;

            {
                this.f6176b = this;
            }

            @Override // s.a
            public final void accept(Object obj) {
                switch (r2) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        this.f6176b.f6182r.z();
                        return;
                    default:
                        Intent intent = (Intent) obj;
                        this.f6176b.f6182r.z();
                        return;
                }
            }
        });
        C0373f c0373f = new C0373f(this, 1);
        C0243E c0243e = this.f3630b;
        c0243e.getClass();
        if (((c.n) c0243e.f2746a) != null) {
            c0373f.a();
        }
        ((CopyOnWriteArraySet) c0243e.f2747b).add(c0373f);
    }

    public static boolean k(J j3) {
        AbstractActivityC0859w abstractActivityC0859w;
        boolean z3 = false;
        for (AbstractComponentCallbacksC0856t abstractComponentCallbacksC0856t : j3.f5991c.m()) {
            if (abstractComponentCallbacksC0856t != null) {
                C0858v c0858v = abstractComponentCallbacksC0856t.f6169t;
                if (c0858v == null) {
                    abstractActivityC0859w = null;
                } else {
                    abstractActivityC0859w = c0858v.f6181k;
                }
                if (abstractActivityC0859w != null) {
                    z3 |= k(abstractComponentCallbacksC0856t.m());
                }
                if (abstractComponentCallbacksC0856t.M.f3408c.compareTo(EnumC0336l.d) >= 0) {
                    abstractComponentCallbacksC0856t.M.g();
                    z3 = true;
                }
            }
        }
        return z3;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x003a, code lost:
        if (r0.equals("--list-dumpables") == false) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0043, code lost:
        if (r0.equals("--dump-dumpable") == false) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x004a, code lost:
        if (android.os.Build.VERSION.SDK_INT < 33) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:?, code lost:
        return;
     */
    @Override // android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void dump(java.lang.String r4, java.io.FileDescriptor r5, java.io.PrintWriter r6, java.lang.String[] r7) {
        /*
            r3 = this;
            super.dump(r4, r5, r6, r7)
            if (r7 == 0) goto L5d
            int r0 = r7.length
            if (r0 != 0) goto L9
            goto L5d
        L9:
            r0 = 0
            r0 = r7[r0]
            int r1 = r0.hashCode()
            switch(r1) {
                case -645125871: goto L4d;
                case 100470631: goto L3d;
                case 472614934: goto L34;
                case 1159329357: goto L24;
                case 1455016274: goto L14;
                default: goto L13;
            }
        L13:
            goto L5d
        L14:
            java.lang.String r1 = "--autofill"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L1d
            goto L5d
        L1d:
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 26
            if (r0 < r1) goto L5d
            goto L5c
        L24:
            java.lang.String r1 = "--contentcapture"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L2d
            goto L5d
        L2d:
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 29
            if (r0 < r1) goto L5d
            goto L5c
        L34:
            java.lang.String r1 = "--list-dumpables"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L46
            goto L5d
        L3d:
            java.lang.String r1 = "--dump-dumpable"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L46
            goto L5d
        L46:
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 33
            if (r0 < r1) goto L5d
            goto L5c
        L4d:
            java.lang.String r1 = "--translation"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L56
            goto L5d
        L56:
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 31
            if (r0 < r1) goto L5d
        L5c:
            return
        L5d:
            r6.print(r4)
            java.lang.String r0 = "Local FragmentActivity "
            r6.print(r0)
            int r0 = java.lang.System.identityHashCode(r3)
            java.lang.String r0 = java.lang.Integer.toHexString(r0)
            r6.print(r0)
            java.lang.String r0 = " State:"
            r6.println(r0)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r4)
            java.lang.String r1 = "  "
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r6.print(r0)
            java.lang.String r1 = "mCreated="
            r6.print(r1)
            boolean r1 = r3.f6184t
            r6.print(r1)
            java.lang.String r1 = " mResumed="
            r6.print(r1)
            boolean r1 = r3.u
            r6.print(r1)
            java.lang.String r1 = " mStopped="
            r6.print(r1)
            boolean r1 = r3.f6185v
            r6.print(r1)
            android.app.Application r1 = r3.getApplication()
            if (r1 == 0) goto Lb9
            B.d r1 = new B.d
            androidx.lifecycle.M r2 = r3.g()
            r1.<init>(r3, r2)
            r1.s(r0, r6)
        Lb9:
            e0.i r0 = r3.f6182r
            java.lang.Object r0 = r0.f4759b
            y.v r0 = (y.C0858v) r0
            y.J r0 = r0.f6180j
            r0.w(r4, r5, r6, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: y.AbstractActivityC0859w.dump(java.lang.String, java.io.FileDescriptor, java.io.PrintWriter, java.lang.String[]):void");
    }

    public final J j() {
        return ((C0858v) this.f6182r.f4759b).f6180j;
    }

    @Override // c.n, android.app.Activity
    public void onActivityResult(int i3, int i4, Intent intent) {
        this.f6182r.z();
        super.onActivityResult(i3, i4, intent);
    }

    @Override // c.n, l.i, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f6183s.e(EnumC0335k.ON_CREATE);
        J j3 = ((C0858v) this.f6182r.f4759b).f6180j;
        j3.f5981G = false;
        j3.f5982H = false;
        j3.f5987N.f6024h = false;
        j3.u(1);
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        y yVar = (y) ((C0858v) this.f6182r.f4759b).f6180j.f5993f.onCreateView(view, str, context, attributeSet);
        return yVar == null ? super.onCreateView(view, str, context, attributeSet) : yVar;
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        ((C0858v) this.f6182r.f4759b).f6180j.l();
        this.f6183s.e(EnumC0335k.ON_DESTROY);
    }

    @Override // c.n, android.app.Activity, android.view.Window.Callback
    public final boolean onMenuItemSelected(int i3, MenuItem menuItem) {
        if (super.onMenuItemSelected(i3, menuItem)) {
            return true;
        }
        if (i3 == 6) {
            return ((C0858v) this.f6182r.f4759b).f6180j.j();
        }
        return false;
    }

    @Override // android.app.Activity
    public final void onPause() {
        super.onPause();
        this.u = false;
        ((C0858v) this.f6182r.f4759b).f6180j.u(5);
        this.f6183s.e(EnumC0335k.ON_PAUSE);
    }

    @Override // android.app.Activity
    public final void onPostResume() {
        super.onPostResume();
        this.f6183s.e(EnumC0335k.ON_RESUME);
        J j3 = ((C0858v) this.f6182r.f4759b).f6180j;
        j3.f5981G = false;
        j3.f5982H = false;
        j3.f5987N.f6024h = false;
        j3.u(7);
    }

    @Override // c.n, android.app.Activity
    public final void onRequestPermissionsResult(int i3, String[] strArr, int[] iArr) {
        this.f6182r.z();
        super.onRequestPermissionsResult(i3, strArr, iArr);
    }

    @Override // android.app.Activity
    public void onResume() {
        C0545i c0545i = this.f6182r;
        c0545i.z();
        super.onResume();
        this.u = true;
        ((C0858v) c0545i.f4759b).f6180j.A(true);
    }

    @Override // android.app.Activity
    public final void onStart() {
        C0545i c0545i = this.f6182r;
        c0545i.z();
        super.onStart();
        this.f6185v = false;
        boolean z3 = this.f6184t;
        C0858v c0858v = (C0858v) c0545i.f4759b;
        if (!z3) {
            this.f6184t = true;
            J j3 = c0858v.f6180j;
            j3.f5981G = false;
            j3.f5982H = false;
            j3.f5987N.f6024h = false;
            j3.u(4);
        }
        c0858v.f6180j.A(true);
        this.f6183s.e(EnumC0335k.ON_START);
        J j4 = c0858v.f6180j;
        j4.f5981G = false;
        j4.f5982H = false;
        j4.f5987N.f6024h = false;
        j4.u(5);
    }

    @Override // android.app.Activity
    public final void onStateNotSaved() {
        this.f6182r.z();
    }

    @Override // android.app.Activity
    public final void onStop() {
        super.onStop();
        this.f6185v = true;
        do {
        } while (k(j()));
        J j3 = ((C0858v) this.f6182r.f4759b).f6180j;
        j3.f5982H = true;
        j3.f5987N.f6024h = true;
        j3.u(4);
        this.f6183s.e(EnumC0335k.ON_STOP);
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        y yVar = (y) ((C0858v) this.f6182r.f4759b).f6180j.f5993f.onCreateView(null, str, context, attributeSet);
        return yVar == null ? super.onCreateView(str, context, attributeSet) : yVar;
    }
}
