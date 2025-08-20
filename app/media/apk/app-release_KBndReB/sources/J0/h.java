package J0;

import T0.K;
import W0.z;
import W1.C0173z;
import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.os.Build;
import android.os.Bundle;
import android.os.Trace;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import com.google.android.gms.common.api.internal.ComponentCallbacks2C0417d;
import com.google.android.gms.common.internal.F;
import com.google.firebase.FirebaseCommonRegistrar;
import com.google.firebase.components.ComponentDiscoveryService;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.provider.FirebaseInitProvider;
import e1.C0549c;
import g1.C0568a;
import i.C0576b;
import java.lang.reflect.InvocationTargetException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import l0.AbstractC0614a;
import p0.AbstractC0708h;
import q.AbstractC0720i;
import y.V;
/* loaded from: classes.dex */
public final class h {

    /* renamed from: k  reason: collision with root package name */
    public static final Object f760k = new Object();

    /* renamed from: l  reason: collision with root package name */
    public static final C0576b f761l = new i.k();

    /* renamed from: a  reason: collision with root package name */
    public final Context f762a;

    /* renamed from: b  reason: collision with root package name */
    public final String f763b;

    /* renamed from: c  reason: collision with root package name */
    public final l f764c;
    public final O0.g d;

    /* renamed from: g  reason: collision with root package name */
    public final O0.n f767g;

    /* renamed from: h  reason: collision with root package name */
    public final f1.b f768h;

    /* renamed from: e  reason: collision with root package name */
    public final AtomicBoolean f765e = new AtomicBoolean(false);

    /* renamed from: f  reason: collision with root package name */
    public final AtomicBoolean f766f = new AtomicBoolean();

    /* renamed from: i  reason: collision with root package name */
    public final CopyOnWriteArrayList f769i = new CopyOnWriteArrayList();

    /* renamed from: j  reason: collision with root package name */
    public final CopyOnWriteArrayList f770j = new CopyOnWriteArrayList();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v2, types: [java.lang.Object, e1.d] */
    /* JADX WARN: Type inference failed for: r1v12, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.util.List] */
    public h(l lVar, Context context, String str) {
        ?? arrayList;
        this.f762a = context;
        F.e(str);
        this.f763b = str;
        this.f764c = lVar;
        a aVar = FirebaseInitProvider.f4398a;
        Trace.beginSection("Firebase");
        Trace.beginSection("ComponentDiscovery");
        ArrayList arrayList2 = new ArrayList();
        Bundle bundle = null;
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                Log.w("ComponentDiscovery", "Context has no PackageManager.");
            } else {
                ServiceInfo serviceInfo = packageManager.getServiceInfo(new ComponentName(context, ComponentDiscoveryService.class), 128);
                if (serviceInfo == null) {
                    Log.w("ComponentDiscovery", ComponentDiscoveryService.class + " has no service info.");
                } else {
                    bundle = serviceInfo.metaData;
                }
            }
        } catch (PackageManager.NameNotFoundException unused) {
            Log.w("ComponentDiscovery", "Application info not found.");
        }
        if (bundle == null) {
            Log.w("ComponentDiscovery", "Could not retrieve metadata, returning empty list of registrars.");
            arrayList = Collections.emptyList();
        } else {
            arrayList = new ArrayList();
            for (String str2 : bundle.keySet()) {
                if ("com.google.firebase.components.ComponentRegistrar".equals(bundle.get(str2)) && str2.startsWith("com.google.firebase.components:")) {
                    arrayList.add(str2.substring(31));
                }
            }
        }
        for (final String str3 : arrayList) {
            arrayList2.add(new f1.b() { // from class: O0.d
                @Override // f1.b
                public final Object get() {
                    switch (r2) {
                        case 0:
                            String str4 = (String) str3;
                            try {
                                Class<?> cls = Class.forName(str4);
                                if (ComponentRegistrar.class.isAssignableFrom(cls)) {
                                    return (ComponentRegistrar) cls.getDeclaredConstructor(null).newInstance(null);
                                }
                                throw new RuntimeException("Class " + str4 + " is not an instance of com.google.firebase.components.ComponentRegistrar");
                            } catch (ClassNotFoundException unused2) {
                                Log.w("ComponentDiscovery", "Class " + str4 + " is not an found.");
                                return null;
                            } catch (IllegalAccessException e3) {
                                throw new RuntimeException(z.l("Could not instantiate ", str4, "."), e3);
                            } catch (InstantiationException e4) {
                                throw new RuntimeException(z.l("Could not instantiate ", str4, "."), e4);
                            } catch (NoSuchMethodException e5) {
                                throw new RuntimeException(V.e("Could not instantiate ", str4), e5);
                            } catch (InvocationTargetException e6) {
                                throw new RuntimeException(V.e("Could not instantiate ", str4), e6);
                            }
                        default:
                            return (ComponentRegistrar) str3;
                    }
                }
            });
        }
        Trace.endSection();
        Trace.beginSection("Runtime");
        P0.j jVar = P0.j.f1279a;
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        arrayList3.addAll(arrayList2);
        final FirebaseCommonRegistrar firebaseCommonRegistrar = new FirebaseCommonRegistrar();
        arrayList3.add(new f1.b() { // from class: O0.d
            @Override // f1.b
            public final Object get() {
                switch (r2) {
                    case 0:
                        String str4 = (String) firebaseCommonRegistrar;
                        try {
                            Class<?> cls = Class.forName(str4);
                            if (ComponentRegistrar.class.isAssignableFrom(cls)) {
                                return (ComponentRegistrar) cls.getDeclaredConstructor(null).newInstance(null);
                            }
                            throw new RuntimeException("Class " + str4 + " is not an instance of com.google.firebase.components.ComponentRegistrar");
                        } catch (ClassNotFoundException unused2) {
                            Log.w("ComponentDiscovery", "Class " + str4 + " is not an found.");
                            return null;
                        } catch (IllegalAccessException e3) {
                            throw new RuntimeException(z.l("Could not instantiate ", str4, "."), e3);
                        } catch (InstantiationException e4) {
                            throw new RuntimeException(z.l("Could not instantiate ", str4, "."), e4);
                        } catch (NoSuchMethodException e5) {
                            throw new RuntimeException(V.e("Could not instantiate ", str4), e5);
                        } catch (InvocationTargetException e6) {
                            throw new RuntimeException(V.e("Could not instantiate ", str4), e6);
                        }
                    default:
                        return (ComponentRegistrar) firebaseCommonRegistrar;
                }
            }
        });
        final ExecutorsRegistrar executorsRegistrar = new ExecutorsRegistrar();
        arrayList3.add(new f1.b() { // from class: O0.d
            @Override // f1.b
            public final Object get() {
                switch (r2) {
                    case 0:
                        String str4 = (String) executorsRegistrar;
                        try {
                            Class<?> cls = Class.forName(str4);
                            if (ComponentRegistrar.class.isAssignableFrom(cls)) {
                                return (ComponentRegistrar) cls.getDeclaredConstructor(null).newInstance(null);
                            }
                            throw new RuntimeException("Class " + str4 + " is not an instance of com.google.firebase.components.ComponentRegistrar");
                        } catch (ClassNotFoundException unused2) {
                            Log.w("ComponentDiscovery", "Class " + str4 + " is not an found.");
                            return null;
                        } catch (IllegalAccessException e3) {
                            throw new RuntimeException(z.l("Could not instantiate ", str4, "."), e3);
                        } catch (InstantiationException e4) {
                            throw new RuntimeException(z.l("Could not instantiate ", str4, "."), e4);
                        } catch (NoSuchMethodException e5) {
                            throw new RuntimeException(V.e("Could not instantiate ", str4), e5);
                        } catch (InvocationTargetException e6) {
                            throw new RuntimeException(V.e("Could not instantiate ", str4), e6);
                        }
                    default:
                        return (ComponentRegistrar) executorsRegistrar;
                }
            }
        });
        arrayList4.add(O0.b.b(context, Context.class, new Class[0]));
        arrayList4.add(O0.b.b(this, h.class, new Class[0]));
        arrayList4.add(O0.b.b(lVar, l.class, new Class[0]));
        ?? obj = new Object();
        if ((Build.VERSION.SDK_INT >= 24 ? AbstractC0720i.a(context) : true) && FirebaseInitProvider.f4399b.get()) {
            arrayList4.add(O0.b.b(aVar, a.class, new Class[0]));
        }
        O0.g gVar = new O0.g(arrayList3, arrayList4, obj);
        this.d = gVar;
        Trace.endSection();
        this.f767g = new O0.n(new d(0, this, context));
        this.f768h = gVar.c(C0549c.class);
        e eVar = new e(this);
        a();
        if (this.f765e.get()) {
            ComponentCallbacks2C0417d.f4006e.f4007a.get();
        }
        this.f769i.add(eVar);
        Trace.endSection();
    }

    public static ArrayList c() {
        ArrayList arrayList = new ArrayList();
        synchronized (f760k) {
            try {
                Iterator it = ((i.j) f761l.values()).iterator();
                while (it.hasNext()) {
                    h hVar = (h) it.next();
                    hVar.a();
                    arrayList.add(hVar.f763b);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    public static h d() {
        h hVar;
        synchronized (f760k) {
            try {
                hVar = (h) f761l.getOrDefault("[DEFAULT]", null);
                if (hVar != null) {
                    ((C0549c) hVar.f768h.get()).b();
                } else {
                    throw new IllegalStateException("Default FirebaseApp is not initialized in this process " + AbstractC0614a.b() + ". Make sure to call FirebaseApp.initializeApp(Context) first.");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return hVar;
    }

    public static h e(String str) {
        h hVar;
        ArrayList c3;
        String str2;
        synchronized (f760k) {
            try {
                hVar = (h) f761l.getOrDefault(str.trim(), null);
                if (hVar != null) {
                    ((C0549c) hVar.f768h.get()).b();
                } else {
                    if (c().isEmpty()) {
                        str2 = "";
                    } else {
                        str2 = "Available app names: " + TextUtils.join(", ", c3);
                    }
                    throw new IllegalStateException("FirebaseApp with name " + str + " doesn't exist. " + str2);
                }
            } finally {
            }
        }
        return hVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v5, types: [com.google.android.gms.common.api.internal.c, java.lang.Object] */
    public static h h(l lVar, Context context, String str) {
        h hVar;
        AtomicReference atomicReference = f.f757a;
        if (context.getApplicationContext() instanceof Application) {
            Application application = (Application) context.getApplicationContext();
            AtomicReference atomicReference2 = f.f757a;
            if (atomicReference2.get() == null) {
                ?? obj = new Object();
                while (true) {
                    if (atomicReference2.compareAndSet(null, obj)) {
                        ComponentCallbacks2C0417d.b(application);
                        ComponentCallbacks2C0417d.f4006e.a(obj);
                        break;
                    } else if (atomicReference2.get() != null) {
                        break;
                    }
                }
            }
        }
        String trim = str.trim();
        if (context.getApplicationContext() != null) {
            context = context.getApplicationContext();
        }
        synchronized (f760k) {
            C0576b c0576b = f761l;
            F.j("FirebaseApp name " + trim + " already exists!", !c0576b.containsKey(trim));
            F.i(context, "Application context cannot be null.");
            hVar = new h(lVar, context, trim);
            c0576b.put(trim, hVar);
        }
        hVar.g();
        return hVar;
    }

    public static h i(Context context) {
        synchronized (f760k) {
            try {
                if (f761l.containsKey("[DEFAULT]")) {
                    return d();
                }
                l a3 = l.a(context);
                if (a3 == null) {
                    Log.w("FirebaseApp", "Default FirebaseApp failed to initialize because no default options were found. This usually means that com.google.gms:google-services was not applied to your gradle project.");
                    return null;
                }
                return h(a3, context, "[DEFAULT]");
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void a() {
        F.j("FirebaseApp was deleted", !this.f766f.get());
    }

    public final void b() {
        if (!this.f766f.compareAndSet(false, true)) {
            return;
        }
        synchronized (f760k) {
            f761l.remove(this.f763b);
        }
        k();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        hVar.a();
        return this.f763b.equals(hVar.f763b);
    }

    public final String f() {
        String encodeToString;
        StringBuilder sb = new StringBuilder();
        a();
        byte[] bytes = this.f763b.getBytes(Charset.defaultCharset());
        String str = null;
        if (bytes == null) {
            encodeToString = null;
        } else {
            encodeToString = Base64.encodeToString(bytes, 11);
        }
        sb.append(encodeToString);
        sb.append("+");
        a();
        byte[] bytes2 = this.f764c.f773b.getBytes(Charset.defaultCharset());
        if (bytes2 != null) {
            str = Base64.encodeToString(bytes2, 11);
        }
        sb.append(str);
        return sb.toString();
    }

    public final void g() {
        boolean z3;
        HashMap hashMap;
        Context context = this.f762a;
        if (Build.VERSION.SDK_INT >= 24) {
            z3 = AbstractC0720i.a(context);
        } else {
            z3 = true;
        }
        if (!z3) {
            StringBuilder sb = new StringBuilder("Device in Direct Boot Mode: postponing initialization of Firebase APIs for app ");
            a();
            sb.append(this.f763b);
            Log.i("FirebaseApp", sb.toString());
            Context context2 = this.f762a;
            AtomicReference atomicReference = g.f758b;
            if (atomicReference.get() == null) {
                g gVar = new g(context2);
                while (!atomicReference.compareAndSet(null, gVar)) {
                    if (atomicReference.get() != null) {
                        return;
                    }
                }
                context2.registerReceiver(gVar, new IntentFilter("android.intent.action.USER_UNLOCKED"));
                return;
            }
            return;
        }
        StringBuilder sb2 = new StringBuilder("Device unlocked: initializing all Firebase APIs for app ");
        a();
        sb2.append(this.f763b);
        Log.i("FirebaseApp", sb2.toString());
        O0.g gVar2 = this.d;
        a();
        boolean equals = "[DEFAULT]".equals(this.f763b);
        AtomicReference atomicReference2 = gVar2.f1220f;
        Boolean valueOf = Boolean.valueOf(equals);
        while (true) {
            if (atomicReference2.compareAndSet(null, valueOf)) {
                synchronized (gVar2) {
                    hashMap = new HashMap(gVar2.f1216a);
                }
                gVar2.h(hashMap, equals);
                break;
            } else if (atomicReference2.get() != null) {
                break;
            }
        }
        ((C0549c) this.f768h.get()).b();
    }

    public final int hashCode() {
        return this.f763b.hashCode();
    }

    public final void j(boolean z3) {
        Log.d("FirebaseApp", "Notifying background state change listeners.");
        Iterator it = this.f769i.iterator();
        while (it.hasNext()) {
            h hVar = ((e) it.next()).f756a;
            if (!z3) {
                ((C0549c) hVar.f768h.get()).b();
            } else {
                hVar.getClass();
            }
        }
    }

    public final void k() {
        Iterator it = this.f770j.iterator();
        while (it.hasNext()) {
            K k3 = (K) it.next();
            synchronized (k3) {
                Iterator it2 = new ArrayList(k3.f1609a.entrySet()).iterator();
                while (it2.hasNext()) {
                    Map.Entry entry = (Map.Entry) it2.next();
                    ((FirebaseFirestore) entry.getValue()).j();
                    AbstractC0708h.B("terminate() should have removed its entry from `instances` for key: %s", !k3.f1609a.containsKey(entry.getKey()), entry.getKey());
                }
            }
        }
    }

    public final void l(Boolean bool) {
        a();
        C0568a c0568a = (C0568a) this.f767g.get();
        synchronized (c0568a) {
            try {
                if (bool == null) {
                    c0568a.f4801b.edit().remove("firebase_data_collection_default_enabled").apply();
                    c0568a.b(c0568a.a());
                } else {
                    boolean equals = Boolean.TRUE.equals(bool);
                    c0568a.f4801b.edit().putBoolean("firebase_data_collection_default_enabled", equals).apply();
                    c0568a.b(equals);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final String toString() {
        C0173z c0173z = new C0173z(this);
        c0173z.g(this.f763b, "name");
        c0173z.g(this.f764c, "options");
        return c0173z.toString();
    }
}
