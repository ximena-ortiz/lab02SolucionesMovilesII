package com.google.android.gms.common.api.internal;

import android.app.Activity;
import android.content.ContextWrapper;
import android.content.Intent;
import android.os.Bundle;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import y.AbstractActivityC0859w;
import y.C0838a;
/* loaded from: classes.dex */
public class LifecycleCallback {
    protected final InterfaceC0426m mLifecycleFragment;

    public LifecycleCallback(InterfaceC0426m interfaceC0426m) {
        this.mLifecycleFragment = interfaceC0426m;
    }

    private static InterfaceC0426m getChimeraLifecycleFragmentImpl(C0425l c0425l) {
        throw new IllegalStateException("Method not available in SDK.");
    }

    public static InterfaceC0426m getFragment(Activity activity) {
        return getFragment(new C0425l(activity));
    }

    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
    }

    public Activity getActivity() {
        Activity h3 = this.mLifecycleFragment.h();
        com.google.android.gms.common.internal.F.h(h3);
        return h3;
    }

    public void onActivityResult(int i3, int i4, Intent intent) {
    }

    public void onCreate(Bundle bundle) {
    }

    public void onDestroy() {
    }

    public void onResume() {
    }

    public void onSaveInstanceState(Bundle bundle) {
    }

    public void onStart() {
    }

    public void onStop() {
    }

    public static InterfaceC0426m getFragment(C0425l c0425l) {
        g0 g0Var;
        h0 h0Var;
        Activity activity = c0425l.f4038a;
        if (activity instanceof AbstractActivityC0859w) {
            AbstractActivityC0859w abstractActivityC0859w = (AbstractActivityC0859w) activity;
            WeakHashMap weakHashMap = h0.f4017V;
            WeakReference weakReference = (WeakReference) weakHashMap.get(abstractActivityC0859w);
            if (weakReference == null || (h0Var = (h0) weakReference.get()) == null) {
                try {
                    h0Var = (h0) abstractActivityC0859w.j().D("SupportLifecycleFragmentImpl");
                    if (h0Var == null || h0Var.f6161l) {
                        h0Var = new h0();
                        y.J j3 = abstractActivityC0859w.j();
                        j3.getClass();
                        C0838a c0838a = new C0838a(j3);
                        c0838a.e(0, h0Var, "SupportLifecycleFragmentImpl");
                        c0838a.d(true);
                    }
                    weakHashMap.put(abstractActivityC0859w, new WeakReference(h0Var));
                } catch (ClassCastException e3) {
                    throw new IllegalStateException("Fragment with tag SupportLifecycleFragmentImpl is not a SupportLifecycleFragmentImpl", e3);
                }
            }
            return h0Var;
        } else if (activity instanceof Activity) {
            WeakHashMap weakHashMap2 = g0.d;
            WeakReference weakReference2 = (WeakReference) weakHashMap2.get(activity);
            if (weakReference2 == null || (g0Var = (g0) weakReference2.get()) == null) {
                try {
                    g0Var = (g0) activity.getFragmentManager().findFragmentByTag("LifecycleFragmentImpl");
                    if (g0Var == null || g0Var.isRemoving()) {
                        g0Var = new g0();
                        activity.getFragmentManager().beginTransaction().add(g0Var, "LifecycleFragmentImpl").commitAllowingStateLoss();
                    }
                    weakHashMap2.put(activity, new WeakReference(g0Var));
                } catch (ClassCastException e4) {
                    throw new IllegalStateException("Fragment with tag LifecycleFragmentImpl is not a LifecycleFragmentImpl", e4);
                }
            }
            return g0Var;
        } else {
            throw new IllegalArgumentException("Can't get fragment for unexpected activity.");
        }
    }

    public static InterfaceC0426m getFragment(ContextWrapper contextWrapper) {
        throw new UnsupportedOperationException();
    }
}
