package com.google.android.gms.common.api.internal;

import android.app.Activity;
import android.app.Application;
import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
/* renamed from: com.google.android.gms.common.api.internal.d  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class ComponentCallbacks2C0417d implements Application.ActivityLifecycleCallbacks, ComponentCallbacks2 {

    /* renamed from: e  reason: collision with root package name */
    public static final ComponentCallbacks2C0417d f4006e = new ComponentCallbacks2C0417d();

    /* renamed from: a  reason: collision with root package name */
    public final AtomicBoolean f4007a = new AtomicBoolean();

    /* renamed from: b  reason: collision with root package name */
    public final AtomicBoolean f4008b = new AtomicBoolean();

    /* renamed from: c  reason: collision with root package name */
    public final ArrayList f4009c = new ArrayList();
    public boolean d = false;

    public static void b(Application application) {
        ComponentCallbacks2C0417d componentCallbacks2C0417d = f4006e;
        synchronized (componentCallbacks2C0417d) {
            try {
                if (!componentCallbacks2C0417d.d) {
                    application.registerActivityLifecycleCallbacks(componentCallbacks2C0417d);
                    application.registerComponentCallbacks(componentCallbacks2C0417d);
                    componentCallbacks2C0417d.d = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void a(InterfaceC0416c interfaceC0416c) {
        synchronized (f4006e) {
            this.f4009c.add(interfaceC0416c);
        }
    }

    public final void c(boolean z3) {
        synchronized (f4006e) {
            try {
                Iterator it = this.f4009c.iterator();
                while (it.hasNext()) {
                    ((InterfaceC0416c) it.next()).a(z3);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        AtomicBoolean atomicBoolean = this.f4008b;
        boolean compareAndSet = this.f4007a.compareAndSet(true, false);
        atomicBoolean.set(true);
        if (compareAndSet) {
            c(false);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        AtomicBoolean atomicBoolean = this.f4008b;
        boolean compareAndSet = this.f4007a.compareAndSet(true, false);
        atomicBoolean.set(true);
        if (compareAndSet) {
            c(false);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i3) {
        if (i3 == 20 && this.f4007a.compareAndSet(false, true)) {
            this.f4008b.set(true);
            c(true);
        }
    }
}
