package y;

import W1.C0173z;
import android.app.Activity;
import android.content.res.Resources;
import android.os.BadParcelableException;
import android.os.Bundle;
import android.util.AndroidRuntimeException;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.lifecycle.EnumC0335k;
import androidx.lifecycle.EnumC0336l;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import z.AbstractC0898d;
import z.C0895a;
import z.C0897c;
/* loaded from: classes.dex */
public final class O {

    /* renamed from: a  reason: collision with root package name */
    public final C0173z f6038a;

    /* renamed from: b  reason: collision with root package name */
    public final L1.m f6039b;

    /* renamed from: c  reason: collision with root package name */
    public final AbstractComponentCallbacksC0856t f6040c;
    public boolean d = false;

    /* renamed from: e  reason: collision with root package name */
    public int f6041e = -1;

    public O(C0173z c0173z, L1.m mVar, AbstractComponentCallbacksC0856t abstractComponentCallbacksC0856t) {
        this.f6038a = c0173z;
        this.f6039b = mVar;
        this.f6040c = abstractComponentCallbacksC0856t;
    }

    public final void a() {
        boolean isLoggable = Log.isLoggable("FragmentManager", 3);
        AbstractComponentCallbacksC0856t abstractComponentCallbacksC0856t = this.f6040c;
        if (isLoggable) {
            Log.d("FragmentManager", "moveto ACTIVITY_CREATED: " + abstractComponentCallbacksC0856t);
        }
        Bundle bundle = abstractComponentCallbacksC0856t.f6152b;
        if (bundle != null) {
            bundle.getBundle("savedInstanceState");
        }
        abstractComponentCallbacksC0856t.u.P();
        abstractComponentCallbacksC0856t.f6151a = 3;
        abstractComponentCallbacksC0856t.f6138D = false;
        abstractComponentCallbacksC0856t.u();
        if (abstractComponentCallbacksC0856t.f6138D) {
            if (Log.isLoggable("FragmentManager", 3)) {
                Log.d("FragmentManager", "moveto RESTORE_VIEW_STATE: " + abstractComponentCallbacksC0856t);
            }
            abstractComponentCallbacksC0856t.f6152b = null;
            J j3 = abstractComponentCallbacksC0856t.u;
            j3.f5981G = false;
            j3.f5982H = false;
            j3.f5987N.f6024h = false;
            j3.u(4);
            this.f6038a.v(abstractComponentCallbacksC0856t, false);
            return;
        }
        throw new AndroidRuntimeException("Fragment " + abstractComponentCallbacksC0856t + " did not call through to super.onActivityCreated()");
    }

    public final void b() {
        O o3;
        Bundle bundle;
        boolean isLoggable = Log.isLoggable("FragmentManager", 3);
        AbstractComponentCallbacksC0856t abstractComponentCallbacksC0856t = this.f6040c;
        if (isLoggable) {
            Log.d("FragmentManager", "moveto ATTACHED: " + abstractComponentCallbacksC0856t);
        }
        AbstractComponentCallbacksC0856t abstractComponentCallbacksC0856t2 = abstractComponentCallbacksC0856t.f6156g;
        L1.m mVar = this.f6039b;
        if (abstractComponentCallbacksC0856t2 != null) {
            o3 = (O) ((HashMap) mVar.f882c).get(abstractComponentCallbacksC0856t2.f6154e);
            if (o3 != null) {
                abstractComponentCallbacksC0856t.f6157h = abstractComponentCallbacksC0856t.f6156g.f6154e;
                abstractComponentCallbacksC0856t.f6156g = null;
            } else {
                throw new IllegalStateException("Fragment " + abstractComponentCallbacksC0856t + " declared target fragment " + abstractComponentCallbacksC0856t.f6156g + " that does not belong to this FragmentManager!");
            }
        } else {
            String str = abstractComponentCallbacksC0856t.f6157h;
            if (str != null) {
                o3 = (O) ((HashMap) mVar.f882c).get(str);
                if (o3 == null) {
                    StringBuilder sb = new StringBuilder("Fragment ");
                    sb.append(abstractComponentCallbacksC0856t);
                    sb.append(" declared target fragment ");
                    throw new IllegalStateException(W0.z.h(sb, abstractComponentCallbacksC0856t.f6157h, " that does not belong to this FragmentManager!"));
                }
            } else {
                o3 = null;
            }
        }
        if (o3 != null) {
            o3.j();
        }
        J j3 = abstractComponentCallbacksC0856t.f6168s;
        abstractComponentCallbacksC0856t.f6169t = j3.f6008v;
        abstractComponentCallbacksC0856t.f6170v = j3.f6010x;
        C0173z c0173z = this.f6038a;
        c0173z.B(abstractComponentCallbacksC0856t, false);
        ArrayList arrayList = abstractComponentCallbacksC0856t.f6149P;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            AbstractComponentCallbacksC0856t abstractComponentCallbacksC0856t3 = ((C0854q) it.next()).f6123a;
            abstractComponentCallbacksC0856t3.f6148O.h();
            androidx.lifecycle.H.a(abstractComponentCallbacksC0856t3);
            Bundle bundle2 = abstractComponentCallbacksC0856t3.f6152b;
            if (bundle2 != null) {
                bundle = bundle2.getBundle("registryState");
            } else {
                bundle = null;
            }
            abstractComponentCallbacksC0856t3.f6148O.i(bundle);
        }
        arrayList.clear();
        abstractComponentCallbacksC0856t.u.b(abstractComponentCallbacksC0856t.f6169t, abstractComponentCallbacksC0856t.j(), abstractComponentCallbacksC0856t);
        abstractComponentCallbacksC0856t.f6151a = 0;
        abstractComponentCallbacksC0856t.f6138D = false;
        abstractComponentCallbacksC0856t.w(abstractComponentCallbacksC0856t.f6169t.f6178h);
        if (abstractComponentCallbacksC0856t.f6138D) {
            Iterator it2 = abstractComponentCallbacksC0856t.f6168s.f6002o.iterator();
            while (it2.hasNext()) {
                ((M) it2.next()).a();
            }
            J j4 = abstractComponentCallbacksC0856t.u;
            j4.f5981G = false;
            j4.f5982H = false;
            j4.f5987N.f6024h = false;
            j4.u(0);
            c0173z.w(abstractComponentCallbacksC0856t, false);
            return;
        }
        throw new AndroidRuntimeException("Fragment " + abstractComponentCallbacksC0856t + " did not call through to super.onAttach()");
    }

    public final int c() {
        Object obj;
        Object obj2;
        AbstractComponentCallbacksC0856t abstractComponentCallbacksC0856t = this.f6040c;
        if (abstractComponentCallbacksC0856t.f6168s == null) {
            return abstractComponentCallbacksC0856t.f6151a;
        }
        int i3 = this.f6041e;
        int ordinal = abstractComponentCallbacksC0856t.f6146L.ordinal();
        if (ordinal != 1) {
            if (ordinal != 2) {
                if (ordinal != 3) {
                    if (ordinal != 4) {
                        i3 = Math.min(i3, -1);
                    }
                } else {
                    i3 = Math.min(i3, 5);
                }
            } else {
                i3 = Math.min(i3, 1);
            }
        } else {
            i3 = Math.min(i3, 0);
        }
        if (abstractComponentCallbacksC0856t.f6163n) {
            if (abstractComponentCallbacksC0856t.f6164o) {
                i3 = Math.max(this.f6041e, 2);
            } else if (this.f6041e < 4) {
                i3 = Math.min(i3, abstractComponentCallbacksC0856t.f6151a);
            } else {
                i3 = Math.min(i3, 1);
            }
        }
        if (!abstractComponentCallbacksC0856t.f6160k) {
            i3 = Math.min(i3, 1);
        }
        ViewGroup viewGroup = abstractComponentCallbacksC0856t.f6139E;
        if (viewGroup != null) {
            C0849l e3 = C0849l.e(viewGroup, abstractComponentCallbacksC0856t.o());
            e3.getClass();
            Iterator it = e3.f6103b.iterator();
            while (true) {
                obj = null;
                if (it.hasNext()) {
                    obj2 = it.next();
                    ((U) obj2).getClass();
                    if (kotlin.jvm.internal.i.a(null, abstractComponentCallbacksC0856t)) {
                        break;
                    }
                } else {
                    obj2 = null;
                    break;
                }
            }
            U u = (U) obj2;
            Iterator it2 = e3.f6104c.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Object next = it2.next();
                ((U) next).getClass();
                if (kotlin.jvm.internal.i.a(null, abstractComponentCallbacksC0856t)) {
                    obj = next;
                    break;
                }
            }
            U u3 = (U) obj;
        }
        if (abstractComponentCallbacksC0856t.f6161l) {
            if (abstractComponentCallbacksC0856t.t()) {
                i3 = Math.min(i3, 1);
            } else {
                i3 = Math.min(i3, -1);
            }
        }
        if (abstractComponentCallbacksC0856t.f6140F && abstractComponentCallbacksC0856t.f6151a < 5) {
            i3 = Math.min(i3, 4);
        }
        if (abstractComponentCallbacksC0856t.f6162m && abstractComponentCallbacksC0856t.f6139E != null) {
            i3 = Math.max(i3, 3);
        }
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "computeExpectedState() of " + i3 + " for " + abstractComponentCallbacksC0856t);
        }
        return i3;
    }

    public final void d() {
        Bundle bundle;
        Bundle bundle2;
        boolean isLoggable = Log.isLoggable("FragmentManager", 3);
        AbstractComponentCallbacksC0856t abstractComponentCallbacksC0856t = this.f6040c;
        if (isLoggable) {
            Log.d("FragmentManager", "moveto CREATED: " + abstractComponentCallbacksC0856t);
        }
        Bundle bundle3 = abstractComponentCallbacksC0856t.f6152b;
        if (bundle3 != null) {
            bundle = bundle3.getBundle("savedInstanceState");
        } else {
            bundle = null;
        }
        if (!abstractComponentCallbacksC0856t.f6144J) {
            C0173z c0173z = this.f6038a;
            c0173z.C(abstractComponentCallbacksC0856t, false);
            abstractComponentCallbacksC0856t.u.P();
            abstractComponentCallbacksC0856t.f6151a = 1;
            abstractComponentCallbacksC0856t.f6138D = false;
            abstractComponentCallbacksC0856t.M.a(new F.a(abstractComponentCallbacksC0856t, 3));
            abstractComponentCallbacksC0856t.x(bundle);
            abstractComponentCallbacksC0856t.f6144J = true;
            if (abstractComponentCallbacksC0856t.f6138D) {
                abstractComponentCallbacksC0856t.M.e(EnumC0335k.ON_CREATE);
                c0173z.x(abstractComponentCallbacksC0856t, false);
                return;
            }
            throw new AndroidRuntimeException("Fragment " + abstractComponentCallbacksC0856t + " did not call through to super.onCreate()");
        }
        abstractComponentCallbacksC0856t.f6151a = 1;
        Bundle bundle4 = abstractComponentCallbacksC0856t.f6152b;
        if (bundle4 != null && (bundle2 = bundle4.getBundle("childFragmentManager")) != null) {
            abstractComponentCallbacksC0856t.u.U(bundle2);
            J j3 = abstractComponentCallbacksC0856t.u;
            j3.f5981G = false;
            j3.f5982H = false;
            j3.f5987N.f6024h = false;
            j3.u(1);
        }
    }

    public final void e() {
        Bundle bundle;
        String str;
        AbstractComponentCallbacksC0856t abstractComponentCallbacksC0856t = this.f6040c;
        if (abstractComponentCallbacksC0856t.f6163n) {
            return;
        }
        if (Log.isLoggable("FragmentManager", 3)) {
            Log.d("FragmentManager", "moveto CREATE_VIEW: " + abstractComponentCallbacksC0856t);
        }
        Bundle bundle2 = abstractComponentCallbacksC0856t.f6152b;
        ViewGroup viewGroup = null;
        if (bundle2 != null) {
            bundle = bundle2.getBundle("savedInstanceState");
        } else {
            bundle = null;
        }
        LayoutInflater B3 = abstractComponentCallbacksC0856t.B(bundle);
        ViewGroup viewGroup2 = abstractComponentCallbacksC0856t.f6139E;
        if (viewGroup2 != null) {
            viewGroup = viewGroup2;
        } else {
            int i3 = abstractComponentCallbacksC0856t.f6172x;
            if (i3 != 0) {
                if (i3 != -1) {
                    viewGroup = (ViewGroup) abstractComponentCallbacksC0856t.f6168s.f6009w.v(i3);
                    if (viewGroup == null) {
                        if (!abstractComponentCallbacksC0856t.f6165p) {
                            try {
                                str = abstractComponentCallbacksC0856t.H().getResources().getResourceName(abstractComponentCallbacksC0856t.f6172x);
                            } catch (Resources.NotFoundException unused) {
                                str = "unknown";
                            }
                            throw new IllegalArgumentException("No view found for id 0x" + Integer.toHexString(abstractComponentCallbacksC0856t.f6172x) + " (" + str + ") for fragment " + abstractComponentCallbacksC0856t);
                        }
                    } else if (!(viewGroup instanceof y)) {
                        C0897c c0897c = AbstractC0898d.f6302a;
                        AbstractC0898d.b(new C0895a(abstractComponentCallbacksC0856t, "Attempting to add fragment " + abstractComponentCallbacksC0856t + " to container " + viewGroup + " which is not a FragmentContainerView"));
                        AbstractC0898d.a(abstractComponentCallbacksC0856t).getClass();
                    }
                } else {
                    throw new IllegalArgumentException("Cannot create fragment " + abstractComponentCallbacksC0856t + " for a container view with no id");
                }
            }
        }
        abstractComponentCallbacksC0856t.f6139E = viewGroup;
        abstractComponentCallbacksC0856t.G(B3, viewGroup, bundle);
        abstractComponentCallbacksC0856t.f6151a = 2;
    }

    public final void f() {
        boolean z3;
        boolean z4;
        AbstractComponentCallbacksC0856t f3;
        boolean isLoggable = Log.isLoggable("FragmentManager", 3);
        AbstractComponentCallbacksC0856t abstractComponentCallbacksC0856t = this.f6040c;
        if (isLoggable) {
            Log.d("FragmentManager", "movefrom CREATED: " + abstractComponentCallbacksC0856t);
        }
        boolean z5 = true;
        if (abstractComponentCallbacksC0856t.f6161l && !abstractComponentCallbacksC0856t.t()) {
            z3 = true;
        } else {
            z3 = false;
        }
        L1.m mVar = this.f6039b;
        if (z3) {
            mVar.x(abstractComponentCallbacksC0856t.f6154e, null);
        }
        if (!z3) {
            L l3 = (L) mVar.f883g;
            if (!l3.f6020c.containsKey(abstractComponentCallbacksC0856t.f6154e) || !l3.f6022f) {
                z4 = true;
            } else {
                z4 = l3.f6023g;
            }
            if (!z4) {
                String str = abstractComponentCallbacksC0856t.f6157h;
                if (str != null && (f3 = mVar.f(str)) != null && f3.f6136B) {
                    abstractComponentCallbacksC0856t.f6156g = f3;
                }
                abstractComponentCallbacksC0856t.f6151a = 0;
                return;
            }
        }
        C0858v c0858v = abstractComponentCallbacksC0856t.f6169t;
        if (c0858v instanceof androidx.lifecycle.N) {
            z5 = ((L) mVar.f883g).f6023g;
        } else {
            AbstractActivityC0859w abstractActivityC0859w = c0858v.f6178h;
            if (abstractActivityC0859w instanceof Activity) {
                z5 = true ^ abstractActivityC0859w.isChangingConfigurations();
            }
        }
        if (z3 || z5) {
            ((L) mVar.f883g).c(abstractComponentCallbacksC0856t, false);
        }
        abstractComponentCallbacksC0856t.u.l();
        abstractComponentCallbacksC0856t.M.e(EnumC0335k.ON_DESTROY);
        abstractComponentCallbacksC0856t.f6151a = 0;
        abstractComponentCallbacksC0856t.f6138D = false;
        abstractComponentCallbacksC0856t.f6144J = false;
        abstractComponentCallbacksC0856t.y();
        if (abstractComponentCallbacksC0856t.f6138D) {
            this.f6038a.y(abstractComponentCallbacksC0856t, false);
            Iterator it = mVar.h().iterator();
            while (it.hasNext()) {
                O o3 = (O) it.next();
                if (o3 != null) {
                    String str2 = abstractComponentCallbacksC0856t.f6154e;
                    AbstractComponentCallbacksC0856t abstractComponentCallbacksC0856t2 = o3.f6040c;
                    if (str2.equals(abstractComponentCallbacksC0856t2.f6157h)) {
                        abstractComponentCallbacksC0856t2.f6156g = abstractComponentCallbacksC0856t;
                        abstractComponentCallbacksC0856t2.f6157h = null;
                    }
                }
            }
            String str3 = abstractComponentCallbacksC0856t.f6157h;
            if (str3 != null) {
                abstractComponentCallbacksC0856t.f6156g = mVar.f(str3);
            }
            mVar.q(this);
            return;
        }
        throw new AndroidRuntimeException("Fragment " + abstractComponentCallbacksC0856t + " did not call through to super.onDestroy()");
    }

    public final void g() {
        boolean isLoggable = Log.isLoggable("FragmentManager", 3);
        AbstractComponentCallbacksC0856t abstractComponentCallbacksC0856t = this.f6040c;
        if (isLoggable) {
            Log.d("FragmentManager", "movefrom CREATE_VIEW: " + abstractComponentCallbacksC0856t);
        }
        ViewGroup viewGroup = abstractComponentCallbacksC0856t.f6139E;
        abstractComponentCallbacksC0856t.u.u(1);
        abstractComponentCallbacksC0856t.f6151a = 1;
        abstractComponentCallbacksC0856t.f6138D = false;
        abstractComponentCallbacksC0856t.z();
        if (abstractComponentCallbacksC0856t.f6138D) {
            i.l lVar = ((B.c) new B.d(abstractComponentCallbacksC0856t, abstractComponentCallbacksC0856t.g()).f60c).f56c;
            int i3 = lVar.f4937c;
            for (int i4 = 0; i4 < i3; i4++) {
                ((B.a) lVar.f4936b[i4]).i();
            }
            abstractComponentCallbacksC0856t.f6166q = false;
            this.f6038a.I(abstractComponentCallbacksC0856t, false);
            abstractComponentCallbacksC0856t.f6139E = null;
            abstractComponentCallbacksC0856t.f6147N.h(null);
            abstractComponentCallbacksC0856t.f6164o = false;
            return;
        }
        throw new AndroidRuntimeException("Fragment " + abstractComponentCallbacksC0856t + " did not call through to super.onDestroyView()");
    }

    public final void h() {
        boolean isLoggable = Log.isLoggable("FragmentManager", 3);
        AbstractComponentCallbacksC0856t abstractComponentCallbacksC0856t = this.f6040c;
        if (isLoggable) {
            Log.d("FragmentManager", "movefrom ATTACHED: " + abstractComponentCallbacksC0856t);
        }
        abstractComponentCallbacksC0856t.f6151a = -1;
        abstractComponentCallbacksC0856t.f6138D = false;
        abstractComponentCallbacksC0856t.A();
        if (abstractComponentCallbacksC0856t.f6138D) {
            J j3 = abstractComponentCallbacksC0856t.u;
            if (!j3.f5983I) {
                j3.l();
                abstractComponentCallbacksC0856t.u = new J();
            }
            this.f6038a.z(abstractComponentCallbacksC0856t, false);
            abstractComponentCallbacksC0856t.f6151a = -1;
            abstractComponentCallbacksC0856t.f6169t = null;
            abstractComponentCallbacksC0856t.f6170v = null;
            abstractComponentCallbacksC0856t.f6168s = null;
            if (!abstractComponentCallbacksC0856t.f6161l || abstractComponentCallbacksC0856t.t()) {
                L l3 = (L) this.f6039b.f883g;
                boolean z3 = true;
                if (l3.f6020c.containsKey(abstractComponentCallbacksC0856t.f6154e) && l3.f6022f) {
                    z3 = l3.f6023g;
                }
                if (!z3) {
                    return;
                }
            }
            if (Log.isLoggable("FragmentManager", 3)) {
                Log.d("FragmentManager", "initState called for fragment: " + abstractComponentCallbacksC0856t);
            }
            abstractComponentCallbacksC0856t.q();
            return;
        }
        throw new AndroidRuntimeException("Fragment " + abstractComponentCallbacksC0856t + " did not call through to super.onDetach()");
    }

    public final void i() {
        Bundle bundle;
        AbstractComponentCallbacksC0856t abstractComponentCallbacksC0856t = this.f6040c;
        if (abstractComponentCallbacksC0856t.f6163n && abstractComponentCallbacksC0856t.f6164o && !abstractComponentCallbacksC0856t.f6166q) {
            if (Log.isLoggable("FragmentManager", 3)) {
                Log.d("FragmentManager", "moveto CREATE_VIEW: " + abstractComponentCallbacksC0856t);
            }
            Bundle bundle2 = abstractComponentCallbacksC0856t.f6152b;
            if (bundle2 != null) {
                bundle = bundle2.getBundle("savedInstanceState");
            } else {
                bundle = null;
            }
            abstractComponentCallbacksC0856t.G(abstractComponentCallbacksC0856t.B(bundle), null, bundle);
        }
    }

    public final void j() {
        L1.m mVar = this.f6039b;
        boolean z3 = this.d;
        AbstractComponentCallbacksC0856t abstractComponentCallbacksC0856t = this.f6040c;
        if (z3) {
            if (Log.isLoggable("FragmentManager", 2)) {
                Log.v("FragmentManager", "Ignoring re-entrant call to moveToExpectedState() for " + abstractComponentCallbacksC0856t);
                return;
            }
            return;
        }
        try {
            this.d = true;
            boolean z4 = false;
            while (true) {
                int c3 = c();
                int i3 = abstractComponentCallbacksC0856t.f6151a;
                if (c3 != i3) {
                    if (c3 > i3) {
                        switch (i3 + 1) {
                            case 0:
                                b();
                                continue;
                            case 1:
                                d();
                                continue;
                            case 2:
                                i();
                                e();
                                continue;
                            case 3:
                                a();
                                continue;
                            case 4:
                                abstractComponentCallbacksC0856t.f6151a = 4;
                                continue;
                            case 5:
                                n();
                                continue;
                            case 6:
                                abstractComponentCallbacksC0856t.f6151a = 6;
                                continue;
                            case 7:
                                m();
                                continue;
                            default:
                                continue;
                        }
                    } else {
                        switch (i3 - 1) {
                            case -1:
                                h();
                                continue;
                            case 0:
                                f();
                                continue;
                            case 1:
                                g();
                                abstractComponentCallbacksC0856t.f6151a = 1;
                                continue;
                            case 2:
                                abstractComponentCallbacksC0856t.f6164o = false;
                                abstractComponentCallbacksC0856t.f6151a = 2;
                                continue;
                            case 3:
                                if (Log.isLoggable("FragmentManager", 3)) {
                                    Log.d("FragmentManager", "movefrom ACTIVITY_CREATED: " + abstractComponentCallbacksC0856t);
                                }
                                abstractComponentCallbacksC0856t.f6151a = 3;
                                continue;
                            case 4:
                                o();
                                continue;
                            case 5:
                                abstractComponentCallbacksC0856t.f6151a = 5;
                                continue;
                            case 6:
                                k();
                                continue;
                            default:
                                continue;
                        }
                    }
                    z4 = true;
                } else {
                    if (!z4 && i3 == -1 && abstractComponentCallbacksC0856t.f6161l && !abstractComponentCallbacksC0856t.t()) {
                        if (Log.isLoggable("FragmentManager", 3)) {
                            Log.d("FragmentManager", "Cleaning up state of never attached fragment: " + abstractComponentCallbacksC0856t);
                        }
                        ((L) mVar.f883g).c(abstractComponentCallbacksC0856t, true);
                        mVar.q(this);
                        if (Log.isLoggable("FragmentManager", 3)) {
                            Log.d("FragmentManager", "initState called for fragment: " + abstractComponentCallbacksC0856t);
                        }
                        abstractComponentCallbacksC0856t.q();
                    }
                    if (abstractComponentCallbacksC0856t.f6143I) {
                        J j3 = abstractComponentCallbacksC0856t.f6168s;
                        if (j3 != null && abstractComponentCallbacksC0856t.f6160k && J.K(abstractComponentCallbacksC0856t)) {
                            j3.f5980F = true;
                        }
                        abstractComponentCallbacksC0856t.f6143I = false;
                        abstractComponentCallbacksC0856t.u.o();
                    }
                    this.d = false;
                    return;
                }
            }
        } catch (Throwable th) {
            this.d = false;
            throw th;
        }
    }

    public final void k() {
        boolean isLoggable = Log.isLoggable("FragmentManager", 3);
        AbstractComponentCallbacksC0856t abstractComponentCallbacksC0856t = this.f6040c;
        if (isLoggable) {
            Log.d("FragmentManager", "movefrom RESUMED: " + abstractComponentCallbacksC0856t);
        }
        abstractComponentCallbacksC0856t.u.u(5);
        abstractComponentCallbacksC0856t.M.e(EnumC0335k.ON_PAUSE);
        abstractComponentCallbacksC0856t.f6151a = 6;
        abstractComponentCallbacksC0856t.f6138D = true;
        this.f6038a.A(abstractComponentCallbacksC0856t, false);
    }

    public final void l(ClassLoader classLoader) {
        AbstractComponentCallbacksC0856t abstractComponentCallbacksC0856t = this.f6040c;
        Bundle bundle = abstractComponentCallbacksC0856t.f6152b;
        if (bundle == null) {
            return;
        }
        bundle.setClassLoader(classLoader);
        if (abstractComponentCallbacksC0856t.f6152b.getBundle("savedInstanceState") == null) {
            abstractComponentCallbacksC0856t.f6152b.putBundle("savedInstanceState", new Bundle());
        }
        try {
            abstractComponentCallbacksC0856t.f6153c = abstractComponentCallbacksC0856t.f6152b.getSparseParcelableArray("viewState");
            abstractComponentCallbacksC0856t.d = abstractComponentCallbacksC0856t.f6152b.getBundle("viewRegistryState");
            N n3 = (N) abstractComponentCallbacksC0856t.f6152b.getParcelable("state");
            if (n3 != null) {
                abstractComponentCallbacksC0856t.f6157h = n3.f6035n;
                abstractComponentCallbacksC0856t.f6158i = n3.f6036o;
                abstractComponentCallbacksC0856t.f6141G = n3.f6037p;
            }
            if (!abstractComponentCallbacksC0856t.f6141G) {
                abstractComponentCallbacksC0856t.f6140F = true;
            }
        } catch (BadParcelableException e3) {
            throw new IllegalStateException("Failed to restore view hierarchy state for fragment " + abstractComponentCallbacksC0856t, e3);
        }
    }

    public final void m() {
        View view;
        boolean isLoggable = Log.isLoggable("FragmentManager", 3);
        AbstractComponentCallbacksC0856t abstractComponentCallbacksC0856t = this.f6040c;
        if (isLoggable) {
            Log.d("FragmentManager", "moveto RESUMED: " + abstractComponentCallbacksC0856t);
        }
        C0855s c0855s = abstractComponentCallbacksC0856t.f6142H;
        if (c0855s == null) {
            view = null;
        } else {
            view = c0855s.f6133j;
        }
        if (view != null) {
            for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
            }
        }
        abstractComponentCallbacksC0856t.l().f6133j = null;
        abstractComponentCallbacksC0856t.u.P();
        abstractComponentCallbacksC0856t.u.A(true);
        abstractComponentCallbacksC0856t.f6151a = 7;
        abstractComponentCallbacksC0856t.f6138D = false;
        abstractComponentCallbacksC0856t.C();
        if (abstractComponentCallbacksC0856t.f6138D) {
            abstractComponentCallbacksC0856t.M.e(EnumC0335k.ON_RESUME);
            J j3 = abstractComponentCallbacksC0856t.u;
            j3.f5981G = false;
            j3.f5982H = false;
            j3.f5987N.f6024h = false;
            j3.u(7);
            this.f6038a.E(abstractComponentCallbacksC0856t, false);
            this.f6039b.x(abstractComponentCallbacksC0856t.f6154e, null);
            abstractComponentCallbacksC0856t.f6152b = null;
            abstractComponentCallbacksC0856t.f6153c = null;
            abstractComponentCallbacksC0856t.d = null;
            return;
        }
        throw new AndroidRuntimeException("Fragment " + abstractComponentCallbacksC0856t + " did not call through to super.onResume()");
    }

    public final void n() {
        boolean isLoggable = Log.isLoggable("FragmentManager", 3);
        AbstractComponentCallbacksC0856t abstractComponentCallbacksC0856t = this.f6040c;
        if (isLoggable) {
            Log.d("FragmentManager", "moveto STARTED: " + abstractComponentCallbacksC0856t);
        }
        abstractComponentCallbacksC0856t.u.P();
        abstractComponentCallbacksC0856t.u.A(true);
        abstractComponentCallbacksC0856t.f6151a = 5;
        abstractComponentCallbacksC0856t.f6138D = false;
        abstractComponentCallbacksC0856t.E();
        if (abstractComponentCallbacksC0856t.f6138D) {
            abstractComponentCallbacksC0856t.M.e(EnumC0335k.ON_START);
            J j3 = abstractComponentCallbacksC0856t.u;
            j3.f5981G = false;
            j3.f5982H = false;
            j3.f5987N.f6024h = false;
            j3.u(5);
            this.f6038a.G(abstractComponentCallbacksC0856t, false);
            return;
        }
        throw new AndroidRuntimeException("Fragment " + abstractComponentCallbacksC0856t + " did not call through to super.onStart()");
    }

    public final void o() {
        boolean isLoggable = Log.isLoggable("FragmentManager", 3);
        AbstractComponentCallbacksC0856t abstractComponentCallbacksC0856t = this.f6040c;
        if (isLoggable) {
            Log.d("FragmentManager", "movefrom STARTED: " + abstractComponentCallbacksC0856t);
        }
        J j3 = abstractComponentCallbacksC0856t.u;
        j3.f5982H = true;
        j3.f5987N.f6024h = true;
        j3.u(4);
        abstractComponentCallbacksC0856t.M.e(EnumC0335k.ON_STOP);
        abstractComponentCallbacksC0856t.f6151a = 4;
        abstractComponentCallbacksC0856t.f6138D = false;
        abstractComponentCallbacksC0856t.F();
        if (abstractComponentCallbacksC0856t.f6138D) {
            this.f6038a.H(abstractComponentCallbacksC0856t, false);
            return;
        }
        throw new AndroidRuntimeException("Fragment " + abstractComponentCallbacksC0856t + " did not call through to super.onStop()");
    }

    public O(C0173z c0173z, L1.m mVar, ClassLoader classLoader, D d, Bundle bundle) {
        this.f6038a = c0173z;
        this.f6039b = mVar;
        N n3 = (N) bundle.getParcelable("state");
        AbstractComponentCallbacksC0856t a3 = d.a(n3.f6025a);
        a3.f6154e = n3.f6026b;
        a3.f6163n = n3.f6027c;
        a3.f6165p = true;
        a3.f6171w = n3.d;
        a3.f6172x = n3.f6028e;
        a3.f6173y = n3.f6029f;
        a3.f6136B = n3.f6030i;
        a3.f6161l = n3.f6031j;
        a3.f6135A = n3.f6032k;
        a3.f6174z = n3.f6033l;
        a3.f6146L = EnumC0336l.values()[n3.f6034m];
        a3.f6157h = n3.f6035n;
        a3.f6158i = n3.f6036o;
        a3.f6141G = n3.f6037p;
        this.f6040c = a3;
        a3.f6152b = bundle;
        Bundle bundle2 = bundle.getBundle("arguments");
        if (bundle2 != null) {
            bundle2.setClassLoader(classLoader);
        }
        J j3 = a3.f6168s;
        if (j3 != null && (j3.f5981G || j3.f5982H)) {
            throw new IllegalStateException("Fragment already added and state has been saved");
        }
        a3.f6155f = bundle2;
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "Instantiated fragment " + a3);
        }
    }

    public O(C0173z c0173z, L1.m mVar, AbstractComponentCallbacksC0856t abstractComponentCallbacksC0856t, Bundle bundle) {
        this.f6038a = c0173z;
        this.f6039b = mVar;
        this.f6040c = abstractComponentCallbacksC0856t;
        abstractComponentCallbacksC0856t.f6153c = null;
        abstractComponentCallbacksC0856t.d = null;
        abstractComponentCallbacksC0856t.f6167r = 0;
        abstractComponentCallbacksC0856t.f6164o = false;
        abstractComponentCallbacksC0856t.f6160k = false;
        AbstractComponentCallbacksC0856t abstractComponentCallbacksC0856t2 = abstractComponentCallbacksC0856t.f6156g;
        abstractComponentCallbacksC0856t.f6157h = abstractComponentCallbacksC0856t2 != null ? abstractComponentCallbacksC0856t2.f6154e : null;
        abstractComponentCallbacksC0856t.f6156g = null;
        abstractComponentCallbacksC0856t.f6152b = bundle;
        abstractComponentCallbacksC0856t.f6155f = bundle.getBundle("arguments");
    }
}
