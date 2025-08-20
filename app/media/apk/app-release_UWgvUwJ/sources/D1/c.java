package D1;

import C1.AbstractActivityC0042e;
import M1.r;
import M1.s;
import android.content.pm.PackageManager;
import android.content.res.AssetManager;
import e0.C0545i;
import io.flutter.embedding.engine.FlutterJNI;
import io.flutter.plugin.platform.n;
import java.util.HashMap;
import java.util.HashSet;
import n0.AbstractC0644a;
import n1.C;
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    public final FlutterJNI f352a;

    /* renamed from: b  reason: collision with root package name */
    public final io.flutter.embedding.engine.renderer.k f353b;

    /* renamed from: c  reason: collision with root package name */
    public final E1.b f354c;
    public final e d;

    /* renamed from: e  reason: collision with root package name */
    public final N1.a f355e;

    /* renamed from: f  reason: collision with root package name */
    public final A1.b f356f;

    /* renamed from: g  reason: collision with root package name */
    public final L1.b f357g;

    /* renamed from: h  reason: collision with root package name */
    public final d0.j f358h;

    /* renamed from: i  reason: collision with root package name */
    public final C0545i f359i;

    /* renamed from: j  reason: collision with root package name */
    public final j1.c f360j;

    /* renamed from: k  reason: collision with root package name */
    public final L1.j f361k;

    /* renamed from: l  reason: collision with root package name */
    public final B.d f362l;

    /* renamed from: m  reason: collision with root package name */
    public final i f363m;

    /* renamed from: n  reason: collision with root package name */
    public final L1.l f364n;

    /* renamed from: o  reason: collision with root package name */
    public final C0545i f365o;

    /* renamed from: p  reason: collision with root package name */
    public final j1.c f366p;

    /* renamed from: q  reason: collision with root package name */
    public final B.d f367q;

    /* renamed from: r  reason: collision with root package name */
    public final n f368r;

    /* renamed from: s  reason: collision with root package name */
    public final HashSet f369s = new HashSet();

    /* renamed from: t  reason: collision with root package name */
    public final a f370t = new a(this);

    /* JADX WARN: Type inference failed for: r0v9, types: [java.lang.Object, A1.b] */
    /* JADX WARN: Type inference failed for: r2v0, types: [E1.b, java.lang.Object] */
    public c(AbstractActivityC0042e abstractActivityC0042e, FlutterJNI flutterJNI, n nVar, boolean z3, boolean z4) {
        AssetManager assets;
        try {
            assets = abstractActivityC0042e.createPackageContext(abstractActivityC0042e.getPackageName(), 0).getAssets();
        } catch (PackageManager.NameNotFoundException unused) {
            assets = abstractActivityC0042e.getAssets();
        }
        A1.b U2 = A1.b.U();
        if (flutterJNI == null) {
            Object obj = U2.f6b;
            flutterJNI = new FlutterJNI();
        }
        this.f352a = flutterJNI;
        ?? obj2 = new Object();
        obj2.f503a = false;
        C0545i c0545i = new C0545i((Object) obj2, 2);
        obj2.f504b = flutterJNI;
        obj2.f505c = assets;
        E1.g gVar = new E1.g(flutterJNI);
        obj2.d = gVar;
        gVar.b("flutter/isolate", c0545i);
        obj2.f506g = new j1.c(gVar, 2);
        if (flutterJNI.isAttached()) {
            obj2.f503a = true;
        }
        this.f354c = obj2;
        flutterJNI.setPlatformMessageHandler((E1.g) obj2.d);
        A1.b.U().getClass();
        ?? obj3 = new Object();
        C0545i c0545i2 = new C0545i((Object) obj3, 4);
        A1.b bVar = new A1.b((Object) obj2, (Object) "flutter/accessibility", (Object) r.f1056a);
        obj3.f5a = bVar;
        bVar.i0(c0545i2);
        obj3.f6b = flutterJNI;
        this.f356f = obj3;
        new A1.b((Object) obj2, (Object) "flutter/deferredcomponent", (Object) s.f1059b).j0(new i(new Object(), 5));
        A1.b.U().getClass();
        new HashMap();
        this.f357g = new L1.b(obj2);
        B.d dVar = new B.d((E1.b) obj2, 7);
        this.f358h = new d0.j((E1.b) obj2);
        this.f359i = new C0545i((E1.b) obj2, 6);
        this.f360j = new j1.c((E1.b) obj2, 4);
        this.f362l = new B.d((E1.b) obj2, 8);
        B.d dVar2 = new B.d((E1.b) obj2, abstractActivityC0042e.getPackageManager());
        this.f361k = new L1.j(obj2, z4);
        this.f363m = new i((E1.b) obj2);
        this.f364n = new L1.l(obj2);
        this.f365o = new C0545i((E1.b) obj2, 8);
        this.f366p = new j1.c((E1.b) obj2, 8);
        this.f367q = new B.d((E1.b) obj2, 12);
        N1.a aVar = new N1.a(abstractActivityC0042e, dVar);
        this.f355e = aVar;
        G1.e eVar = (G1.e) U2.f5a;
        if (!flutterJNI.isAttached()) {
            eVar.c(abstractActivityC0042e.getApplicationContext());
            eVar.a(abstractActivityC0042e, null);
        }
        flutterJNI.addEngineLifecycleListener(this.f370t);
        flutterJNI.setPlatformViewsController(nVar);
        flutterJNI.setLocalizationPlugin(aVar);
        U2.getClass();
        flutterJNI.setDeferredComponentManager(null);
        if (!flutterJNI.isAttached()) {
            flutterJNI.attachToNative();
            if (!flutterJNI.isAttached()) {
                throw new RuntimeException("FlutterEngine failed to attach to its native Object reference.");
            }
        }
        this.f353b = new io.flutter.embedding.engine.renderer.k(flutterJNI);
        this.f368r = nVar;
        e eVar2 = new e(abstractActivityC0042e.getApplicationContext(), this);
        this.d = eVar2;
        aVar.b(abstractActivityC0042e.getResources().getConfiguration());
        if (z3 && ((E1.b) eVar.d).f503a) {
            C.y(this);
        }
        AbstractC0644a.b(abstractActivityC0042e, this);
        eVar2.a(new P1.a(dVar2));
    }
}
