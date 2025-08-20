package Q1;

import C1.AbstractActivityC0042e;
import C1.AbstractC0046i;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.auth.FirebaseAuth;
import i2.C0583c;
import io.flutter.plugins.firebase.core.FlutterFirebasePlugin;
import io.flutter.plugins.firebase.core.FlutterFirebasePluginRegistry;
import java.util.HashMap;
/* renamed from: Q1.d  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0087d implements FlutterFirebasePlugin, I1.a, J1.a {

    /* renamed from: i  reason: collision with root package name */
    public static final HashMap f1409i = new HashMap();

    /* renamed from: a  reason: collision with root package name */
    public M1.f f1410a;

    /* renamed from: b  reason: collision with root package name */
    public A1.b f1411b;

    /* renamed from: c  reason: collision with root package name */
    public AbstractActivityC0042e f1412c;
    public final HashMap d = new HashMap();

    /* renamed from: e  reason: collision with root package name */
    public final j1.c f1413e = new j1.c(10);

    /* renamed from: f  reason: collision with root package name */
    public final C0094k f1414f = new Object();

    /* renamed from: g  reason: collision with root package name */
    public final C0095l f1415g = new Object();

    /* renamed from: h  reason: collision with root package name */
    public final C0583c f1416h = new Object();

    public static FirebaseAuth a(C0096m c0096m) {
        FirebaseAuth firebaseAuth = FirebaseAuth.getInstance(J0.h.e(c0096m.f1437a));
        String str = c0096m.f1438b;
        if (str != null) {
            firebaseAuth.f(str);
        }
        String str2 = (String) R1.e.f1478c.get(c0096m.f1437a);
        if (str2 != null) {
            firebaseAuth.d(str2);
        }
        String str3 = c0096m.f1439c;
        if (str3 != null) {
            firebaseAuth.d(str3);
        }
        return firebaseAuth;
    }

    @Override // I1.a
    public final void b(A1.b bVar) {
        this.f1411b.j0(null);
        AbstractC0046i.e(this.f1410a, null);
        AbstractC0046i.j(this.f1410a, null);
        AbstractC0046i.h(this.f1410a, null);
        AbstractC0046i.f(this.f1410a, null);
        AbstractC0046i.g(this.f1410a, null);
        AbstractC0046i.i(this.f1410a, null);
        this.f1411b = null;
        this.f1410a = null;
        h();
    }

    @Override // J1.a
    public final void c(D1.d dVar) {
        AbstractActivityC0042e abstractActivityC0042e = (AbstractActivityC0042e) dVar.f371a;
        this.f1412c = abstractActivityC0042e;
        this.f1413e.f5300b = abstractActivityC0042e;
    }

    @Override // J1.a
    public final void d(D1.d dVar) {
        AbstractActivityC0042e abstractActivityC0042e = (AbstractActivityC0042e) dVar.f371a;
        this.f1412c = abstractActivityC0042e;
        this.f1413e.f5300b = abstractActivityC0042e;
    }

    @Override // io.flutter.plugins.firebase.core.FlutterFirebasePlugin
    public final Task didReinitializeFirebaseCore() {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        FlutterFirebasePlugin.cachedThreadPool.execute(new E.g(5, this, taskCompletionSource));
        return taskCompletionSource.getTask();
    }

    @Override // J1.a
    public final void e() {
        this.f1412c = null;
        this.f1413e.f5300b = null;
    }

    @Override // J1.a
    public final void f() {
        this.f1412c = null;
        this.f1413e.f5300b = null;
    }

    @Override // I1.a
    public final void g(A1.b bVar) {
        M1.f fVar = (M1.f) bVar.f6b;
        FlutterFirebasePluginRegistry.registerPlugin("plugins.flutter.io/firebase_auth", this);
        this.f1411b = new A1.b(fVar, "plugins.flutter.io/firebase_auth");
        AbstractC0046i.e(fVar, this);
        AbstractC0046i.j(fVar, this.f1413e);
        C0094k c0094k = this.f1414f;
        AbstractC0046i.h(fVar, c0094k);
        AbstractC0046i.f(fVar, c0094k);
        AbstractC0046i.g(fVar, this.f1415g);
        AbstractC0046i.i(fVar, this.f1416h);
        this.f1410a = fVar;
    }

    @Override // io.flutter.plugins.firebase.core.FlutterFirebasePlugin
    public final Task getPluginConstantsForFirebaseApp(J0.h hVar) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        FlutterFirebasePlugin.cachedThreadPool.execute(new RunnableC0086c(hVar, taskCompletionSource, 0));
        return taskCompletionSource.getTask();
    }

    public final void h() {
        HashMap hashMap = this.d;
        for (M1.i iVar : hashMap.keySet()) {
            M1.h hVar = (M1.h) hashMap.get(iVar);
            if (hVar != null) {
                hVar.b();
            }
            iVar.a(null);
        }
        hashMap.clear();
    }
}
