package com.google.android.gms.common.api;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import com.google.android.gms.common.api.internal.AbstractC0418e;
import com.google.android.gms.common.api.internal.AbstractC0431s;
import com.google.android.gms.common.api.internal.AbstractC0437y;
import com.google.android.gms.common.api.internal.AbstractC0438z;
import com.google.android.gms.common.api.internal.AbstractServiceConnectionC0430q;
import com.google.android.gms.common.api.internal.C;
import com.google.android.gms.common.api.internal.C0415b;
import com.google.android.gms.common.api.internal.C0422i;
import com.google.android.gms.common.api.internal.C0427n;
import com.google.android.gms.common.api.internal.C0429p;
import com.google.android.gms.common.api.internal.C0432t;
import com.google.android.gms.common.api.internal.D;
import com.google.android.gms.common.api.internal.G;
import com.google.android.gms.common.api.internal.I;
import com.google.android.gms.common.api.internal.InterfaceC0426m;
import com.google.android.gms.common.api.internal.InterfaceC0435w;
import com.google.android.gms.common.api.internal.LifecycleCallback;
import com.google.android.gms.common.api.internal.N;
import com.google.android.gms.common.api.internal.P;
import com.google.android.gms.common.api.internal.T;
import com.google.android.gms.common.api.internal.Y;
import com.google.android.gms.common.api.internal.Z;
import com.google.android.gms.common.api.internal.a0;
import com.google.android.gms.common.internal.AbstractC0444f;
import com.google.android.gms.common.internal.C0446h;
import com.google.android.gms.common.internal.C0447i;
import com.google.android.gms.common.internal.F;
import com.google.android.gms.internal.base.zau;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import e0.C0540d;
import i.C0577c;
import java.lang.reflect.InvocationTargetException;
import java.util.Collections;
import java.util.Set;
import n0.AbstractC0644a;
/* loaded from: classes.dex */
public abstract class l {
    protected final C0422i zaa;
    private final Context zab;
    private final String zac;
    private final i zad;
    private final e zae;
    private final C0415b zaf;
    private final Looper zag;
    private final int zah;
    private final o zai;
    private final InterfaceC0435w zaj;

    public l(Context context, Activity activity, i iVar, e eVar, k kVar) {
        boolean z3;
        F.i(context, "Null context is not permitted.");
        F.i(iVar, "Api must not be null.");
        F.i(kVar, "Settings must not be null; use Settings.DEFAULT_SETTINGS instead.");
        this.zab = context.getApplicationContext();
        if (Build.VERSION.SDK_INT >= 30) {
            z3 = true;
        } else {
            z3 = false;
        }
        String str = null;
        if (z3) {
            try {
                str = (String) Context.class.getMethod("getAttributionTag", null).invoke(context, null);
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            }
        }
        this.zac = str;
        this.zad = iVar;
        this.zae = eVar;
        this.zag = kVar.f4055b;
        C0415b c0415b = new C0415b(iVar, eVar, str);
        this.zaf = c0415b;
        this.zai = new I(this);
        C0422i h3 = C0422i.h(this.zab);
        this.zaa = h3;
        this.zah = h3.f4030h.getAndIncrement();
        this.zaj = kVar.f4054a;
        if (activity != null && !(activity instanceof GoogleApiActivity) && Looper.myLooper() == Looper.getMainLooper()) {
            InterfaceC0426m fragment = LifecycleCallback.getFragment(activity);
            C c3 = (C) fragment.e(C.class, "ConnectionlessLifecycleHelper");
            if (c3 == null) {
                Object obj = C0540d.f4749c;
                c3 = new C(fragment, h3);
            }
            c3.f3946e.add(c0415b);
            h3.b(c3);
        }
        zau zauVar = h3.f4036n;
        zauVar.sendMessage(zauVar.obtainMessage(7, this));
    }

    public final void a(int i3, AbstractC0418e abstractC0418e) {
        abstractC0418e.zak();
        C0422i c0422i = this.zaa;
        c0422i.getClass();
        Y y3 = new Y(i3, abstractC0418e);
        zau zauVar = c0422i.f4036n;
        zauVar.sendMessage(zauVar.obtainMessage(4, new N(y3, c0422i.f4031i.get(), this)));
    }

    public o asGoogleApiClient() {
        return this.zai;
    }

    public final Task b(int i3, AbstractC0437y abstractC0437y) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        C0422i c0422i = this.zaa;
        InterfaceC0435w interfaceC0435w = this.zaj;
        c0422i.getClass();
        c0422i.g(taskCompletionSource, abstractC0437y.f4051c, this);
        a0 a0Var = new a0(i3, abstractC0437y, taskCompletionSource, interfaceC0435w);
        zau zauVar = c0422i.f4036n;
        zauVar.sendMessage(zauVar.obtainMessage(4, new N(a0Var, c0422i.f4031i.get(), this)));
        return taskCompletionSource.getTask();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.google.android.gms.common.internal.h, java.lang.Object] */
    public C0446h createClientSettingsBuilder() {
        ?? obj = new Object();
        Set emptySet = Collections.emptySet();
        if (obj.f4109a == null) {
            obj.f4109a = new C0577c(0);
        }
        obj.f4109a.addAll(emptySet);
        obj.f4111c = this.zab.getClass().getName();
        obj.f4110b = this.zab.getPackageName();
        return obj;
    }

    public Task<Boolean> disconnectService() {
        C0422i c0422i = this.zaa;
        c0422i.getClass();
        D d = new D(getApiKey());
        zau zauVar = c0422i.f4036n;
        zauVar.sendMessage(zauVar.obtainMessage(14, d));
        return d.f3949b.getTask();
    }

    public <A extends b, T extends AbstractC0418e> T doBestEffortWrite(T t2) {
        a(2, t2);
        return t2;
    }

    public <A extends b, T extends AbstractC0418e> T doRead(T t2) {
        a(0, t2);
        return t2;
    }

    @Deprecated
    public <A extends b, T extends AbstractC0431s, U extends AbstractC0438z> Task<Void> doRegisterEventListener(T t2, U u) {
        F.h(t2);
        F.h(u);
        F.i(t2.f4044a.f4043c, "Listener has already been released.");
        F.i(u.f4052a, "Listener has already been released.");
        F.a("Listener registration and unregistration methods must be constructed with the same ListenerHolder.", F.k(t2.f4044a.f4043c, u.f4052a));
        return this.zaa.i(this, t2, u, x.f4058a);
    }

    public Task<Boolean> doUnregisterEventListener(C0427n c0427n) {
        return doUnregisterEventListener(c0427n, 0);
    }

    public <A extends b, T extends AbstractC0418e> T doWrite(T t2) {
        a(1, t2);
        return t2;
    }

    public final C0415b getApiKey() {
        return this.zaf;
    }

    public e getApiOptions() {
        return this.zae;
    }

    public Context getApplicationContext() {
        return this.zab;
    }

    public String getContextAttributionTag() {
        return this.zac;
    }

    @Deprecated
    public String getContextFeatureId() {
        return this.zac;
    }

    public Looper getLooper() {
        return this.zag;
    }

    public <L> C0429p registerListener(L l3, String str) {
        return AbstractC0644a.l(this.zag, l3, str);
    }

    public final int zaa() {
        return this.zah;
    }

    public final g zab(Looper looper, G g3) {
        C0446h createClientSettingsBuilder = createClientSettingsBuilder();
        C0447i c0447i = new C0447i(createClientSettingsBuilder.f4109a, createClientSettingsBuilder.f4110b, createClientSettingsBuilder.f4111c);
        a aVar = this.zad.f3936a;
        F.h(aVar);
        g buildClient = aVar.buildClient(this.zab, looper, c0447i, (Object) this.zae, (m) g3, (n) g3);
        String contextAttributionTag = getContextAttributionTag();
        if (contextAttributionTag != null && (buildClient instanceof AbstractC0444f)) {
            ((AbstractC0444f) buildClient).setAttributionTag(contextAttributionTag);
        }
        if (contextAttributionTag != null && (buildClient instanceof AbstractServiceConnectionC0430q)) {
            W0.z.k(buildClient);
            throw null;
        }
        return buildClient;
    }

    public final T zac(Context context, Handler handler) {
        C0446h createClientSettingsBuilder = createClientSettingsBuilder();
        return new T(context, handler, new C0447i(createClientSettingsBuilder.f4109a, createClientSettingsBuilder.f4110b, createClientSettingsBuilder.f4111c));
    }

    public <TResult, A extends b> Task<TResult> doBestEffortWrite(AbstractC0437y abstractC0437y) {
        return b(2, abstractC0437y);
    }

    public <TResult, A extends b> Task<TResult> doRead(AbstractC0437y abstractC0437y) {
        return b(0, abstractC0437y);
    }

    public Task<Boolean> doUnregisterEventListener(C0427n c0427n, int i3) {
        F.i(c0427n, "Listener key cannot be null.");
        C0422i c0422i = this.zaa;
        c0422i.getClass();
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        c0422i.g(taskCompletionSource, i3, this);
        Z z3 = new Z(c0427n, taskCompletionSource);
        zau zauVar = c0422i.f4036n;
        zauVar.sendMessage(zauVar.obtainMessage(13, new N(z3, c0422i.f4031i.get(), this)));
        return taskCompletionSource.getTask();
    }

    public <TResult, A extends b> Task<TResult> doWrite(AbstractC0437y abstractC0437y) {
        return b(1, abstractC0437y);
    }

    public <A extends b> Task<Void> doRegisterEventListener(C0432t c0432t) {
        F.h(c0432t);
        F.i(c0432t.f4046a.f4044a.f4043c, "Listener has already been released.");
        F.i(c0432t.f4047b.f4052a, "Listener has already been released.");
        return this.zaa.i(this, c0432t.f4046a, c0432t.f4047b, P.f3981a);
    }
}
