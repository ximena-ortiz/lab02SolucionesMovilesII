package y;

import android.app.Application;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.util.Log;
import android.util.SparseArray;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.EnumC0336l;
import androidx.lifecycle.InterfaceC0332h;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
/* renamed from: y.t  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractComponentCallbacksC0856t implements ComponentCallbacks, View.OnCreateContextMenuListener, androidx.lifecycle.r, androidx.lifecycle.N, InterfaceC0332h, F.g {

    /* renamed from: R  reason: collision with root package name */
    public static final Object f6134R = new Object();

    /* renamed from: A  reason: collision with root package name */
    public boolean f6135A;

    /* renamed from: B  reason: collision with root package name */
    public boolean f6136B;

    /* renamed from: D  reason: collision with root package name */
    public boolean f6138D;

    /* renamed from: E  reason: collision with root package name */
    public ViewGroup f6139E;

    /* renamed from: F  reason: collision with root package name */
    public boolean f6140F;

    /* renamed from: H  reason: collision with root package name */
    public C0855s f6142H;

    /* renamed from: I  reason: collision with root package name */
    public boolean f6143I;

    /* renamed from: J  reason: collision with root package name */
    public boolean f6144J;

    /* renamed from: K  reason: collision with root package name */
    public String f6145K;

    /* renamed from: L  reason: collision with root package name */
    public EnumC0336l f6146L;
    public androidx.lifecycle.t M;

    /* renamed from: N  reason: collision with root package name */
    public final androidx.lifecycle.y f6147N;

    /* renamed from: O  reason: collision with root package name */
    public F.f f6148O;

    /* renamed from: P  reason: collision with root package name */
    public final ArrayList f6149P;

    /* renamed from: Q  reason: collision with root package name */
    public final C0854q f6150Q;

    /* renamed from: b  reason: collision with root package name */
    public Bundle f6152b;

    /* renamed from: c  reason: collision with root package name */
    public SparseArray f6153c;
    public Bundle d;

    /* renamed from: f  reason: collision with root package name */
    public Bundle f6155f;

    /* renamed from: g  reason: collision with root package name */
    public AbstractComponentCallbacksC0856t f6156g;

    /* renamed from: i  reason: collision with root package name */
    public int f6158i;

    /* renamed from: k  reason: collision with root package name */
    public boolean f6160k;

    /* renamed from: l  reason: collision with root package name */
    public boolean f6161l;

    /* renamed from: m  reason: collision with root package name */
    public boolean f6162m;

    /* renamed from: n  reason: collision with root package name */
    public boolean f6163n;

    /* renamed from: o  reason: collision with root package name */
    public boolean f6164o;

    /* renamed from: p  reason: collision with root package name */
    public boolean f6165p;

    /* renamed from: q  reason: collision with root package name */
    public boolean f6166q;

    /* renamed from: r  reason: collision with root package name */
    public int f6167r;

    /* renamed from: s  reason: collision with root package name */
    public J f6168s;

    /* renamed from: t  reason: collision with root package name */
    public C0858v f6169t;

    /* renamed from: v  reason: collision with root package name */
    public AbstractComponentCallbacksC0856t f6170v;

    /* renamed from: w  reason: collision with root package name */
    public int f6171w;

    /* renamed from: x  reason: collision with root package name */
    public int f6172x;

    /* renamed from: y  reason: collision with root package name */
    public String f6173y;

    /* renamed from: z  reason: collision with root package name */
    public boolean f6174z;

    /* renamed from: a  reason: collision with root package name */
    public int f6151a = -1;

    /* renamed from: e  reason: collision with root package name */
    public String f6154e = UUID.randomUUID().toString();

    /* renamed from: h  reason: collision with root package name */
    public String f6157h = null;

    /* renamed from: j  reason: collision with root package name */
    public Boolean f6159j = null;
    public J u = new J();

    /* renamed from: C  reason: collision with root package name */
    public final boolean f6137C = true;

    /* renamed from: G  reason: collision with root package name */
    public boolean f6141G = true;

    public AbstractComponentCallbacksC0856t() {
        new a2.K(this, 22);
        this.f6146L = EnumC0336l.f3401e;
        this.f6147N = new androidx.lifecycle.y();
        new AtomicInteger();
        this.f6149P = new ArrayList();
        this.f6150Q = new C0854q(this);
        p();
    }

    public void A() {
        this.f6138D = true;
    }

    public LayoutInflater B(Bundle bundle) {
        C0858v c0858v = this.f6169t;
        if (c0858v != null) {
            AbstractActivityC0859w abstractActivityC0859w = c0858v.f6181k;
            LayoutInflater cloneInContext = abstractActivityC0859w.getLayoutInflater().cloneInContext(abstractActivityC0859w);
            cloneInContext.setFactory2(this.u.f5993f);
            return cloneInContext;
        }
        throw new IllegalStateException("onGetLayoutInflater() cannot be executed until the Fragment is attached to the FragmentManager.");
    }

    public void C() {
        this.f6138D = true;
    }

    public abstract void D(Bundle bundle);

    public abstract void E();

    public abstract void F();

    public void G(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.u.P();
        this.f6166q = true;
        g();
    }

    public final Context H() {
        AbstractActivityC0859w abstractActivityC0859w;
        C0858v c0858v = this.f6169t;
        if (c0858v == null) {
            abstractActivityC0859w = null;
        } else {
            abstractActivityC0859w = c0858v.f6178h;
        }
        if (abstractActivityC0859w != null) {
            return abstractActivityC0859w;
        }
        throw new IllegalStateException("Fragment " + this + " not attached to a context.");
    }

    public final void I(int i3, int i4, int i5, int i6) {
        if (this.f6142H == null && i3 == 0 && i4 == 0 && i5 == 0 && i6 == 0) {
            return;
        }
        l().f6126b = i3;
        l().f6127c = i4;
        l().d = i5;
        l().f6128e = i6;
    }

    @Override // androidx.lifecycle.InterfaceC0332h
    public final A.c a() {
        Application application;
        Context applicationContext = H().getApplicationContext();
        while (true) {
            if (applicationContext instanceof ContextWrapper) {
                if (applicationContext instanceof Application) {
                    application = (Application) applicationContext;
                    break;
                }
                applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
            } else {
                application = null;
                break;
            }
        }
        if (application == null && Log.isLoggable("FragmentManager", 3)) {
            Log.d("FragmentManager", "Could not find Application instance from Context " + H().getApplicationContext() + ", you will not be able to use AndroidViewModel with the default ViewModelProvider.Factory");
        }
        A.c cVar = new A.c();
        LinkedHashMap linkedHashMap = (LinkedHashMap) cVar.f1a;
        if (application != null) {
            linkedHashMap.put(androidx.lifecycle.L.f3383a, application);
        }
        linkedHashMap.put(androidx.lifecycle.H.f3374a, this);
        linkedHashMap.put(androidx.lifecycle.H.f3375b, this);
        Bundle bundle = this.f6155f;
        if (bundle != null) {
            linkedHashMap.put(androidx.lifecycle.H.f3376c, bundle);
        }
        return cVar;
    }

    @Override // F.g
    public final F.e c() {
        return (F.e) this.f6148O.f558c;
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [y.F, java.lang.Object] */
    public final void f(int i3, Intent intent) {
        if (this.f6169t != null) {
            J o3 = o();
            if (o3.f5976B != null) {
                String str = this.f6154e;
                ?? obj = new Object();
                obj.f5970a = str;
                obj.f5971b = i3;
                o3.f5979E.addLast(obj);
                A1.b bVar = o3.f5976B;
                c.h hVar = (c.h) bVar.f7c;
                HashMap hashMap = hVar.f3613b;
                String str2 = (String) bVar.f5a;
                Integer num = (Integer) hashMap.get(str2);
                n1.C c3 = (n1.C) bVar.f6b;
                if (num != null) {
                    hVar.d.add(str2);
                    try {
                        hVar.b(num.intValue(), c3, intent);
                        return;
                    } catch (Exception e3) {
                        hVar.d.remove(str2);
                        throw e3;
                    }
                }
                throw new IllegalStateException("Attempting to launch an unregistered ActivityResultLauncher with contract " + c3 + " and input " + intent + ". You must ensure the ActivityResultLauncher is registered before calling launch().");
            }
            C0858v c0858v = o3.f6008v;
            c0858v.getClass();
            kotlin.jvm.internal.i.e(intent, "intent");
            if (i3 == -1) {
                m.h.startActivity(c0858v.f6178h, intent, null);
                return;
            }
            throw new IllegalStateException("Starting activity with a requestCode requires a FragmentActivity host");
        }
        throw new IllegalStateException("Fragment " + this + " not attached to Activity");
    }

    @Override // androidx.lifecycle.N
    public final androidx.lifecycle.M g() {
        if (this.f6168s != null) {
            if (n() != 1) {
                HashMap hashMap = this.f6168s.f5987N.f6021e;
                androidx.lifecycle.M m3 = (androidx.lifecycle.M) hashMap.get(this.f6154e);
                if (m3 == null) {
                    androidx.lifecycle.M m4 = new androidx.lifecycle.M();
                    hashMap.put(this.f6154e, m4);
                    return m4;
                }
                return m3;
            }
            throw new IllegalStateException("Calling getViewModelStore() before a Fragment reaches onCreate() when using setMaxLifecycle(INITIALIZED) is not supported");
        }
        throw new IllegalStateException("Can't access ViewModels from detached fragment");
    }

    @Override // androidx.lifecycle.r
    public final androidx.lifecycle.t i() {
        return this.M;
    }

    public n1.C j() {
        return new r(this);
    }

    public void k(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        boolean z3;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        String str2;
        printWriter.print(str);
        printWriter.print("mFragmentId=#");
        printWriter.print(Integer.toHexString(this.f6171w));
        printWriter.print(" mContainerId=#");
        printWriter.print(Integer.toHexString(this.f6172x));
        printWriter.print(" mTag=");
        printWriter.println(this.f6173y);
        printWriter.print(str);
        printWriter.print("mState=");
        printWriter.print(this.f6151a);
        printWriter.print(" mWho=");
        printWriter.print(this.f6154e);
        printWriter.print(" mBackStackNesting=");
        printWriter.println(this.f6167r);
        printWriter.print(str);
        printWriter.print("mAdded=");
        printWriter.print(this.f6160k);
        printWriter.print(" mRemoving=");
        printWriter.print(this.f6161l);
        printWriter.print(" mFromLayout=");
        printWriter.print(this.f6163n);
        printWriter.print(" mInLayout=");
        printWriter.println(this.f6164o);
        printWriter.print(str);
        printWriter.print("mHidden=");
        printWriter.print(this.f6174z);
        printWriter.print(" mDetached=");
        printWriter.print(this.f6135A);
        printWriter.print(" mMenuVisible=");
        printWriter.print(this.f6137C);
        printWriter.print(" mHasMenu=");
        int i10 = 0;
        printWriter.println(false);
        printWriter.print(str);
        printWriter.print("mRetainInstance=");
        printWriter.print(this.f6136B);
        printWriter.print(" mUserVisibleHint=");
        printWriter.println(this.f6141G);
        if (this.f6168s != null) {
            printWriter.print(str);
            printWriter.print("mFragmentManager=");
            printWriter.println(this.f6168s);
        }
        if (this.f6169t != null) {
            printWriter.print(str);
            printWriter.print("mHost=");
            printWriter.println(this.f6169t);
        }
        if (this.f6170v != null) {
            printWriter.print(str);
            printWriter.print("mParentFragment=");
            printWriter.println(this.f6170v);
        }
        if (this.f6155f != null) {
            printWriter.print(str);
            printWriter.print("mArguments=");
            printWriter.println(this.f6155f);
        }
        if (this.f6152b != null) {
            printWriter.print(str);
            printWriter.print("mSavedFragmentState=");
            printWriter.println(this.f6152b);
        }
        if (this.f6153c != null) {
            printWriter.print(str);
            printWriter.print("mSavedViewState=");
            printWriter.println(this.f6153c);
        }
        if (this.d != null) {
            printWriter.print(str);
            printWriter.print("mSavedViewRegistryState=");
            printWriter.println(this.d);
        }
        AbstractComponentCallbacksC0856t abstractComponentCallbacksC0856t = this.f6156g;
        AbstractActivityC0859w abstractActivityC0859w = null;
        if (abstractComponentCallbacksC0856t == null) {
            J j3 = this.f6168s;
            if (j3 != null && (str2 = this.f6157h) != null) {
                abstractComponentCallbacksC0856t = j3.f5991c.f(str2);
            } else {
                abstractComponentCallbacksC0856t = null;
            }
        }
        if (abstractComponentCallbacksC0856t != null) {
            printWriter.print(str);
            printWriter.print("mTarget=");
            printWriter.print(abstractComponentCallbacksC0856t);
            printWriter.print(" mTargetRequestCode=");
            printWriter.println(this.f6158i);
        }
        printWriter.print(str);
        printWriter.print("mPopDirection=");
        C0855s c0855s = this.f6142H;
        if (c0855s == null) {
            z3 = false;
        } else {
            z3 = c0855s.f6125a;
        }
        printWriter.println(z3);
        C0855s c0855s2 = this.f6142H;
        if (c0855s2 == null) {
            i3 = 0;
        } else {
            i3 = c0855s2.f6126b;
        }
        if (i3 != 0) {
            printWriter.print(str);
            printWriter.print("getEnterAnim=");
            C0855s c0855s3 = this.f6142H;
            if (c0855s3 == null) {
                i9 = 0;
            } else {
                i9 = c0855s3.f6126b;
            }
            printWriter.println(i9);
        }
        C0855s c0855s4 = this.f6142H;
        if (c0855s4 == null) {
            i4 = 0;
        } else {
            i4 = c0855s4.f6127c;
        }
        if (i4 != 0) {
            printWriter.print(str);
            printWriter.print("getExitAnim=");
            C0855s c0855s5 = this.f6142H;
            if (c0855s5 == null) {
                i8 = 0;
            } else {
                i8 = c0855s5.f6127c;
            }
            printWriter.println(i8);
        }
        C0855s c0855s6 = this.f6142H;
        if (c0855s6 == null) {
            i5 = 0;
        } else {
            i5 = c0855s6.d;
        }
        if (i5 != 0) {
            printWriter.print(str);
            printWriter.print("getPopEnterAnim=");
            C0855s c0855s7 = this.f6142H;
            if (c0855s7 == null) {
                i7 = 0;
            } else {
                i7 = c0855s7.d;
            }
            printWriter.println(i7);
        }
        C0855s c0855s8 = this.f6142H;
        if (c0855s8 == null) {
            i6 = 0;
        } else {
            i6 = c0855s8.f6128e;
        }
        if (i6 != 0) {
            printWriter.print(str);
            printWriter.print("getPopExitAnim=");
            C0855s c0855s9 = this.f6142H;
            if (c0855s9 != null) {
                i10 = c0855s9.f6128e;
            }
            printWriter.println(i10);
        }
        if (this.f6139E != null) {
            printWriter.print(str);
            printWriter.print("mContainer=");
            printWriter.println(this.f6139E);
        }
        C0858v c0858v = this.f6169t;
        if (c0858v != null) {
            abstractActivityC0859w = c0858v.f6178h;
        }
        if (abstractActivityC0859w != null) {
            new B.d(this, g()).s(str, printWriter);
        }
        printWriter.print(str);
        printWriter.println("Child " + this.u + ":");
        this.u.w(W0.z.f(str, "  "), fileDescriptor, printWriter, strArr);
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, y.s] */
    public final C0855s l() {
        if (this.f6142H == null) {
            ?? obj = new Object();
            Object obj2 = f6134R;
            obj.f6130g = obj2;
            obj.f6131h = obj2;
            obj.f6132i = obj2;
            obj.f6133j = null;
            this.f6142H = obj;
        }
        return this.f6142H;
    }

    public final J m() {
        if (this.f6169t != null) {
            return this.u;
        }
        throw new IllegalStateException("Fragment " + this + " has not been attached yet.");
    }

    public final int n() {
        EnumC0336l enumC0336l = this.f6146L;
        if (enumC0336l != EnumC0336l.f3399b && this.f6170v != null) {
            return Math.min(enumC0336l.ordinal(), this.f6170v.n());
        }
        return enumC0336l.ordinal();
    }

    public final J o() {
        J j3 = this.f6168s;
        if (j3 != null) {
            return j3;
        }
        throw new IllegalStateException("Fragment " + this + " not associated with a fragment manager.");
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        this.f6138D = true;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public final void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        AbstractActivityC0859w abstractActivityC0859w;
        C0858v c0858v = this.f6169t;
        if (c0858v == null) {
            abstractActivityC0859w = null;
        } else {
            abstractActivityC0859w = c0858v.f6177g;
        }
        if (abstractActivityC0859w != null) {
            abstractActivityC0859w.onCreateContextMenu(contextMenu, view, contextMenuInfo);
            return;
        }
        throw new IllegalStateException("Fragment " + this + " not attached to an activity.");
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        this.f6138D = true;
    }

    public final void p() {
        Bundle bundle;
        this.M = new androidx.lifecycle.t(this);
        this.f6148O = new F.f((F.g) this);
        ArrayList arrayList = this.f6149P;
        C0854q c0854q = this.f6150Q;
        if (!arrayList.contains(c0854q)) {
            if (this.f6151a >= 0) {
                AbstractComponentCallbacksC0856t abstractComponentCallbacksC0856t = c0854q.f6123a;
                abstractComponentCallbacksC0856t.f6148O.h();
                androidx.lifecycle.H.a(abstractComponentCallbacksC0856t);
                Bundle bundle2 = abstractComponentCallbacksC0856t.f6152b;
                if (bundle2 != null) {
                    bundle = bundle2.getBundle("registryState");
                } else {
                    bundle = null;
                }
                abstractComponentCallbacksC0856t.f6148O.i(bundle);
                return;
            }
            arrayList.add(c0854q);
        }
    }

    public final void q() {
        p();
        this.f6145K = this.f6154e;
        this.f6154e = UUID.randomUUID().toString();
        this.f6160k = false;
        this.f6161l = false;
        this.f6163n = false;
        this.f6164o = false;
        this.f6165p = false;
        this.f6167r = 0;
        this.f6168s = null;
        this.u = new J();
        this.f6169t = null;
        this.f6171w = 0;
        this.f6172x = 0;
        this.f6173y = null;
        this.f6174z = false;
        this.f6135A = false;
    }

    public final boolean r() {
        if (this.f6169t != null && this.f6160k) {
            return true;
        }
        return false;
    }

    public final boolean s() {
        boolean s2;
        if (!this.f6174z) {
            J j3 = this.f6168s;
            if (j3 == null) {
                return false;
            }
            AbstractComponentCallbacksC0856t abstractComponentCallbacksC0856t = this.f6170v;
            j3.getClass();
            if (abstractComponentCallbacksC0856t == null) {
                s2 = false;
            } else {
                s2 = abstractComponentCallbacksC0856t.s();
            }
            if (!s2) {
                return false;
            }
        }
        return true;
    }

    public final boolean t() {
        if (this.f6167r > 0) {
            return true;
        }
        return false;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append(getClass().getSimpleName());
        sb.append("{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} (");
        sb.append(this.f6154e);
        if (this.f6171w != 0) {
            sb.append(" id=0x");
            sb.append(Integer.toHexString(this.f6171w));
        }
        if (this.f6173y != null) {
            sb.append(" tag=");
            sb.append(this.f6173y);
        }
        sb.append(")");
        return sb.toString();
    }

    public void u() {
        this.f6138D = true;
    }

    public void v(int i3, int i4, Intent intent) {
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "Fragment " + this + " received the following in onActivityResult(): requestCode: " + i3 + " resultCode: " + i4 + " data: " + intent);
        }
    }

    public void w(AbstractActivityC0859w abstractActivityC0859w) {
        AbstractActivityC0859w abstractActivityC0859w2;
        this.f6138D = true;
        C0858v c0858v = this.f6169t;
        if (c0858v == null) {
            abstractActivityC0859w2 = null;
        } else {
            abstractActivityC0859w2 = c0858v.f6177g;
        }
        if (abstractActivityC0859w2 != null) {
            this.f6138D = true;
        }
    }

    public void x(Bundle bundle) {
        Bundle bundle2;
        this.f6138D = true;
        Bundle bundle3 = this.f6152b;
        if (bundle3 != null && (bundle2 = bundle3.getBundle("childFragmentManager")) != null) {
            this.u.U(bundle2);
            J j3 = this.u;
            j3.f5981G = false;
            j3.f5982H = false;
            j3.f5987N.f6024h = false;
            j3.u(1);
        }
        J j4 = this.u;
        if (j4.u < 1) {
            j4.f5981G = false;
            j4.f5982H = false;
            j4.f5987N.f6024h = false;
            j4.u(1);
        }
    }

    public void y() {
        this.f6138D = true;
    }

    public void z() {
        this.f6138D = true;
    }
}
