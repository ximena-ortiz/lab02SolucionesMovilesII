package C1;

import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.Trace;
import android.util.Log;
import android.util.SparseArray;
import io.flutter.embedding.engine.FlutterJNI;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
/* renamed from: C1.h  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0045h {

    /* renamed from: a  reason: collision with root package name */
    public AbstractActivityC0042e f275a;

    /* renamed from: b  reason: collision with root package name */
    public D1.c f276b;

    /* renamed from: c  reason: collision with root package name */
    public u f277c;
    public io.flutter.plugin.platform.f d;

    /* renamed from: e  reason: collision with root package name */
    public ViewTreeObserver$OnPreDrawListenerC0044g f278e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f279f;

    /* renamed from: g  reason: collision with root package name */
    public boolean f280g;

    /* renamed from: i  reason: collision with root package name */
    public boolean f282i;

    /* renamed from: j  reason: collision with root package name */
    public Integer f283j;

    /* renamed from: k  reason: collision with root package name */
    public final C0043f f284k = new C0043f(this, 0);

    /* renamed from: h  reason: collision with root package name */
    public boolean f281h = false;

    public C0045h(AbstractActivityC0042e abstractActivityC0042e) {
        this.f275a = abstractActivityC0042e;
    }

    public final void a(D1.g gVar) {
        String a3 = this.f275a.a();
        if (a3 == null || a3.isEmpty()) {
            a3 = (String) ((E1.b) ((G1.e) A1.b.U().f5a).d).f505c;
        }
        E1.a aVar = new E1.a(a3, this.f275a.f());
        String g3 = this.f275a.g();
        if (g3 == null) {
            AbstractActivityC0042e abstractActivityC0042e = this.f275a;
            abstractActivityC0042e.getClass();
            g3 = d(abstractActivityC0042e.getIntent());
            if (g3 == null) {
                g3 = "/";
            }
        }
        gVar.f386b = aVar;
        gVar.f387c = g3;
        gVar.d = (List) this.f275a.getIntent().getSerializableExtra("dart_entrypoint_args");
    }

    public final void b() {
        if (!this.f275a.k()) {
            AbstractActivityC0042e abstractActivityC0042e = this.f275a;
            abstractActivityC0042e.getClass();
            Log.w("FlutterActivity", "FlutterActivity " + abstractActivityC0042e + " connection to the engine " + abstractActivityC0042e.f269b.f276b + " evicted by another attaching activity");
            C0045h c0045h = abstractActivityC0042e.f269b;
            if (c0045h != null) {
                c0045h.e();
                abstractActivityC0042e.f269b.f();
                return;
            }
            return;
        }
        throw new AssertionError("The internal FlutterEngine created by " + this.f275a + " has been attached to by another activity. To persist a FlutterEngine beyond the ownership of this activity, explicitly create a FlutterEngine");
    }

    public final void c() {
        if (this.f275a != null) {
            return;
        }
        throw new IllegalStateException("Cannot execute method on a destroyed FlutterActivityAndFragmentDelegate.");
    }

    public final String d(Intent intent) {
        boolean z3;
        Uri data;
        AbstractActivityC0042e abstractActivityC0042e = this.f275a;
        abstractActivityC0042e.getClass();
        try {
            Bundle h3 = abstractActivityC0042e.h();
            if (h3 != null && h3.containsKey("flutter_deeplinking_enabled")) {
                z3 = h3.getBoolean("flutter_deeplinking_enabled");
            } else {
                z3 = true;
            }
        } catch (PackageManager.NameNotFoundException unused) {
            z3 = false;
        }
        if (z3 && (data = intent.getData()) != null) {
            return data.toString();
        }
        return null;
    }

    public final void e() {
        c();
        if (this.f278e != null) {
            this.f277c.getViewTreeObserver().removeOnPreDrawListener(this.f278e);
            this.f278e = null;
        }
        u uVar = this.f277c;
        if (uVar != null) {
            uVar.a();
            u uVar2 = this.f277c;
            uVar2.f309f.remove(this.f284k);
        }
    }

    public final void f() {
        if (!this.f282i) {
            return;
        }
        c();
        this.f275a.getClass();
        this.f275a.getClass();
        AbstractActivityC0042e abstractActivityC0042e = this.f275a;
        abstractActivityC0042e.getClass();
        if (abstractActivityC0042e.isChangingConfigurations()) {
            D1.e eVar = this.f276b.d;
            if (eVar.e()) {
                X1.a.d("FlutterEngineConnectionRegistry#detachFromActivityForConfigChanges");
                try {
                    eVar.f377a = true;
                    for (J1.a aVar : ((HashMap) eVar.f379c).values()) {
                        aVar.f();
                    }
                    io.flutter.plugin.platform.n nVar = ((D1.c) eVar.d).f368r;
                    B.d dVar = nVar.f5089g;
                    if (dVar != null) {
                        dVar.f60c = null;
                    }
                    nVar.c();
                    nVar.f5089g = null;
                    nVar.f5086c = null;
                    nVar.f5087e = null;
                    eVar.f381h = null;
                    eVar.f382i = null;
                    Trace.endSection();
                } finally {
                }
            } else {
                Log.e("FlutterEngineCxnRegstry", "Attempted to detach plugins from an Activity when no Activity was attached.");
            }
        } else {
            this.f276b.d.c();
        }
        io.flutter.plugin.platform.f fVar = this.d;
        if (fVar != null) {
            fVar.f5065b.f60c = null;
            this.d = null;
        }
        this.f275a.getClass();
        D1.c cVar = this.f276b;
        if (cVar != null) {
            L1.b bVar = cVar.f357g;
            bVar.a(1, bVar.f827a);
        }
        if (this.f275a.k()) {
            D1.c cVar2 = this.f276b;
            Iterator it = cVar2.f369s.iterator();
            while (it.hasNext()) {
                ((D1.b) it.next()).b();
            }
            D1.e eVar2 = cVar2.d;
            eVar2.d();
            HashMap hashMap = (HashMap) eVar2.f378b;
            Iterator it2 = new HashSet(hashMap.keySet()).iterator();
            while (it2.hasNext()) {
                Class cls = (Class) it2.next();
                I1.a aVar2 = (I1.a) hashMap.get(cls);
                if (aVar2 != null) {
                    X1.a.d("FlutterEngineConnectionRegistry#remove ".concat(cls.getSimpleName()));
                    try {
                        if (aVar2 instanceof J1.a) {
                            if (eVar2.e()) {
                                ((J1.a) aVar2).e();
                            }
                            ((HashMap) eVar2.f379c).remove(cls);
                        }
                        aVar2.b((A1.b) eVar2.f380g);
                        hashMap.remove(cls);
                        Trace.endSection();
                    } finally {
                    }
                }
            }
            hashMap.clear();
            while (true) {
                io.flutter.plugin.platform.n nVar2 = cVar2.f368r;
                SparseArray sparseArray = nVar2.f5093k;
                if (sparseArray.size() <= 0) {
                    break;
                }
                nVar2.f5103v.e(sparseArray.keyAt(0));
            }
            ((FlutterJNI) cVar2.f354c.f504b).setPlatformMessageHandler(null);
            FlutterJNI flutterJNI = cVar2.f352a;
            flutterJNI.removeEngineLifecycleListener(cVar2.f370t);
            flutterJNI.setDeferredComponentManager(null);
            flutterJNI.detachFromNativeAndReleaseResources();
            A1.b.U().getClass();
            if (this.f275a.e() != null) {
                if (j1.c.d == null) {
                    j1.c.d = new j1.c(1);
                }
                j1.c cVar3 = j1.c.d;
                ((HashMap) cVar3.f5300b).remove(this.f275a.e());
            }
            this.f276b = null;
        }
        this.f282i = false;
    }
}
