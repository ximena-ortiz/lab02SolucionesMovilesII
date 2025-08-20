package C1;

import android.app.Activity;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Trace;
import android.util.Log;
import android.view.View;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.lifecycle.EnumC0335k;
import e0.C0545i;
import io.flutter.embedding.engine.FlutterJNI;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Objects;
/* renamed from: C1.e  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractActivityC0042e extends Activity implements androidx.lifecycle.r {

    /* renamed from: e  reason: collision with root package name */
    public static final int f267e = View.generateViewId();

    /* renamed from: a  reason: collision with root package name */
    public boolean f268a = false;

    /* renamed from: b  reason: collision with root package name */
    public C0045h f269b;

    /* renamed from: c  reason: collision with root package name */
    public final androidx.lifecycle.t f270c;
    public final OnBackInvokedCallback d;

    public AbstractActivityC0042e() {
        OnBackInvokedCallback c0040c;
        int i3 = Build.VERSION.SDK_INT;
        if (i3 < 33) {
            c0040c = null;
        } else if (i3 >= 34) {
            c0040c = new C0041d(this);
        } else {
            c0040c = new C0040c(this, 0);
        }
        this.d = c0040c;
        this.f270c = new androidx.lifecycle.t(this);
    }

    public final String a() {
        String dataString;
        if ((getApplicationInfo().flags & 2) != 0 && "android.intent.action.RUN".equals(getIntent().getAction()) && (dataString = getIntent().getDataString()) != null) {
            return dataString;
        }
        return null;
    }

    public final int d() {
        if (getIntent().hasExtra("background_mode")) {
            String stringExtra = getIntent().getStringExtra("background_mode");
            if (stringExtra != null) {
                if (stringExtra.equals("opaque")) {
                    return 1;
                }
                if (stringExtra.equals("transparent")) {
                    return 2;
                }
                throw new IllegalArgumentException("No enum constant io.flutter.embedding.android.FlutterActivityLaunchConfigs.BackgroundMode.".concat(stringExtra));
            }
            throw new NullPointerException("Name is null");
        }
        return 1;
    }

    public final String e() {
        return getIntent().getStringExtra("cached_engine_id");
    }

    public final String f() {
        String str;
        if (getIntent().hasExtra("dart_entrypoint")) {
            return getIntent().getStringExtra("dart_entrypoint");
        }
        try {
            Bundle h3 = h();
            if (h3 != null) {
                str = h3.getString("io.flutter.Entrypoint");
            } else {
                str = null;
            }
            if (str == null) {
                return "main";
            }
            return str;
        } catch (PackageManager.NameNotFoundException unused) {
            return "main";
        }
    }

    public final String g() {
        if (getIntent().hasExtra("route")) {
            return getIntent().getStringExtra("route");
        }
        try {
            Bundle h3 = h();
            if (h3 == null) {
                return null;
            }
            return h3.getString("io.flutter.InitialRoute");
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    public final Bundle h() {
        return getPackageManager().getActivityInfo(getComponentName(), 128).metaData;
    }

    @Override // androidx.lifecycle.r
    public final androidx.lifecycle.t i() {
        return this.f270c;
    }

    public final void j(boolean z3) {
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        OnBackInvokedDispatcher onBackInvokedDispatcher2;
        if (z3 && !this.f268a) {
            if (Build.VERSION.SDK_INT >= 33) {
                onBackInvokedDispatcher2 = getOnBackInvokedDispatcher();
                onBackInvokedDispatcher2.registerOnBackInvokedCallback(0, this.d);
                this.f268a = true;
            }
        } else if (!z3 && this.f268a && Build.VERSION.SDK_INT >= 33) {
            onBackInvokedDispatcher = getOnBackInvokedDispatcher();
            onBackInvokedDispatcher.unregisterOnBackInvokedCallback(this.d);
            this.f268a = false;
        }
    }

    public final boolean k() {
        boolean booleanExtra = getIntent().getBooleanExtra("destroy_engine_with_activity", false);
        if (e() == null && !this.f269b.f279f) {
            return getIntent().getBooleanExtra("destroy_engine_with_activity", true);
        }
        return booleanExtra;
    }

    public final boolean l() {
        if (getIntent().hasExtra("enable_state_restoration")) {
            return getIntent().getBooleanExtra("enable_state_restoration", false);
        }
        if (e() != null) {
            return false;
        }
        return true;
    }

    public final boolean m(String str) {
        C0045h c0045h = this.f269b;
        if (c0045h == null) {
            Log.w("FlutterActivity", "FlutterActivity " + hashCode() + " " + str + " called after release.");
            return false;
        } else if (!c0045h.f282i) {
            Log.w("FlutterActivity", "FlutterActivity " + hashCode() + " " + str + " called after detach.");
            return false;
        } else {
            return true;
        }
    }

    @Override // android.app.Activity
    public final void onActivityResult(int i3, int i4, Intent intent) {
        if (m("onActivityResult")) {
            C0045h c0045h = this.f269b;
            c0045h.c();
            if (c0045h.f276b != null) {
                Objects.toString(intent);
                D1.e eVar = c0045h.f276b.d;
                if (eVar.e()) {
                    X1.a.d("FlutterEngineConnectionRegistry#onActivityResult");
                    try {
                        D1.d dVar = (D1.d) eVar.f382i;
                        dVar.getClass();
                        Iterator it = new HashSet((HashSet) dVar.d).iterator();
                        while (true) {
                            boolean z3 = false;
                            while (it.hasNext()) {
                                if (((M1.o) it.next()).a(i3, i4, intent) || z3) {
                                    z3 = true;
                                }
                            }
                            Trace.endSection();
                            return;
                        }
                    } catch (Throwable th) {
                        try {
                            Trace.endSection();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                }
                Log.e("FlutterEngineCxnRegstry", "Attempted to notify ActivityAware plugins of onActivityResult, but no Activity was attached.");
                return;
            }
            Log.w("FlutterActivityAndFragmentDelegate", "onActivityResult() invoked before FlutterFragment was attached to an Activity.");
        }
    }

    @Override // android.app.Activity
    public final void onBackPressed() {
        if (m("onBackPressed")) {
            C0045h c0045h = this.f269b;
            c0045h.c();
            D1.c cVar = c0045h.f276b;
            if (cVar != null) {
                ((A1.b) cVar.f359i.f4759b).W("popRoute", null, null);
            } else {
                Log.w("FlutterActivityAndFragmentDelegate", "Invoked onBackPressed() before FlutterFragment was attached to an Activity.");
            }
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(47:1|2|3|(1:7)|9|(1:11)|12|(2:14|(4:16|(1:18)|19|(2:21|22))(2:24|(4:26|(3:28|8a|35)|41|(1:43)(2:44|45))(41:46|(1:48)|49|(1:51)|52|(1:54)(2:110|(1:112))|55|(1:57)|58|(1:60)|61|(1:63)|64|(1:66)|67|(1:69)|70|(1:72)|73|(1:75)|76|(1:78)|79|(1:81)|82|(1:84)|85|(2:87|(1:89)(1:90))|91|(1:93)|94|(1:96)|97|(1:99)|100|(1:102)|103|(1:105)|106|(1:108)|109)))|113|114|115|(1:117)|118|119|(1:121)|122|(1:124)(1:240)|125|(2:127|(1:129)(2:130|(1:132)(1:133)))|134|(6:136|137|138|(4:141|(3:147|148|149)(3:143|144|145)|146|139)|150|151)(1:239)|152|(1:154)|155|(1:157)(1:230)|(1:159)(1:229)|160|(3:162|(1:164)(1:223)|165)(3:224|(1:226)(1:228)|227)|166|(6:168|(1:170)|171|(2:173|(3:175|(1:177)|178)(2:179|180))|181|182)|183|(1:185)|186|(1:188)|189|190|191|192|(2:(1:219)(1:196)|197)(1:220)|198|(2:199|(1:201)(1:202))|203|(2:204|(1:206)(1:207))|(2:208|(1:210)(1:211))|212|(6:214|(1:216)|171|(0)|181|182)(2:217|218)|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:193:0x046b, code lost:
        android.util.Log.e("FlutterView", "TextServicesManager not supported by device, spell check disabled.");
     */
    /* JADX WARN: Removed duplicated region for block: B:220:0x05ac  */
    /* JADX WARN: Type inference failed for: r5v13, types: [C1.n, android.view.TextureView] */
    /* JADX WARN: Type inference failed for: r5v24, types: [java.lang.Object, A1.b] */
    /* JADX WARN: Type inference failed for: r6v10, types: [android.view.View, io.flutter.embedding.engine.renderer.m] */
    @Override // android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate(android.os.Bundle r14) {
        /*
            Method dump skipped, instructions count: 1551
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: C1.AbstractActivityC0042e.onCreate(android.os.Bundle):void");
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        super.onDestroy();
        if (m("onDestroy")) {
            this.f269b.e();
            this.f269b.f();
        }
        if (Build.VERSION.SDK_INT >= 33) {
            onBackInvokedDispatcher = getOnBackInvokedDispatcher();
            onBackInvokedDispatcher.unregisterOnBackInvokedCallback(this.d);
            this.f268a = false;
        }
        C0045h c0045h = this.f269b;
        if (c0045h != null) {
            c0045h.f275a = null;
            c0045h.f276b = null;
            c0045h.f277c = null;
            c0045h.d = null;
            this.f269b = null;
        }
        this.f270c.e(EnumC0335k.ON_DESTROY);
    }

    @Override // android.app.Activity
    public final void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        if (m("onNewIntent")) {
            C0045h c0045h = this.f269b;
            c0045h.c();
            D1.c cVar = c0045h.f276b;
            if (cVar != null) {
                D1.e eVar = cVar.d;
                if (eVar.e()) {
                    X1.a.d("FlutterEngineConnectionRegistry#onNewIntent");
                    try {
                        Iterator it = ((HashSet) ((D1.d) eVar.f382i).f374e).iterator();
                        if (!it.hasNext()) {
                            Trace.endSection();
                        } else if (it.next() == null) {
                            throw null;
                        } else {
                            throw new ClassCastException();
                        }
                    } catch (Throwable th) {
                        try {
                            Trace.endSection();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                } else {
                    Log.e("FlutterEngineCxnRegstry", "Attempted to notify ActivityAware plugins of onNewIntent, but no Activity was attached.");
                }
                String d = c0045h.d(intent);
                if (d != null && !d.isEmpty()) {
                    C0545i c0545i = c0045h.f276b.f359i;
                    c0545i.getClass();
                    HashMap hashMap = new HashMap();
                    hashMap.put("location", d);
                    ((A1.b) c0545i.f4759b).W("pushRouteInformation", hashMap, null);
                    return;
                }
                return;
            }
            Log.w("FlutterActivityAndFragmentDelegate", "onNewIntent() invoked before FlutterFragment was attached to an Activity.");
        }
    }

    @Override // android.app.Activity
    public final void onPause() {
        super.onPause();
        if (m("onPause")) {
            C0045h c0045h = this.f269b;
            c0045h.c();
            c0045h.f275a.getClass();
            D1.c cVar = c0045h.f276b;
            if (cVar != null) {
                L1.b bVar = cVar.f357g;
                bVar.a(3, bVar.f827a);
            }
        }
        this.f270c.e(EnumC0335k.ON_PAUSE);
    }

    @Override // android.app.Activity
    public final void onPostResume() {
        super.onPostResume();
        if (m("onPostResume")) {
            C0045h c0045h = this.f269b;
            c0045h.c();
            if (c0045h.f276b != null) {
                io.flutter.plugin.platform.f fVar = c0045h.d;
                if (fVar != null) {
                    fVar.b();
                }
                c0045h.f276b.f368r.j();
                return;
            }
            Log.w("FlutterActivityAndFragmentDelegate", "onPostResume() invoked before FlutterFragment was attached to an Activity.");
        }
    }

    @Override // android.app.Activity
    public final void onRequestPermissionsResult(int i3, String[] strArr, int[] iArr) {
        if (m("onRequestPermissionsResult")) {
            C0045h c0045h = this.f269b;
            c0045h.c();
            if (c0045h.f276b != null) {
                Arrays.toString(strArr);
                Arrays.toString(iArr);
                D1.e eVar = c0045h.f276b.d;
                if (eVar.e()) {
                    X1.a.d("FlutterEngineConnectionRegistry#onRequestPermissionsResult");
                    try {
                        Iterator it = ((HashSet) ((D1.d) eVar.f382i).f373c).iterator();
                        while (true) {
                            boolean z3 = false;
                            while (it.hasNext()) {
                                if (((M1.p) it.next()).b(i3, strArr, iArr) || z3) {
                                    z3 = true;
                                }
                            }
                            Trace.endSection();
                            return;
                        }
                    } catch (Throwable th) {
                        try {
                            Trace.endSection();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                }
                Log.e("FlutterEngineCxnRegstry", "Attempted to notify ActivityAware plugins of onRequestPermissionsResult, but no Activity was attached.");
                return;
            }
            Log.w("FlutterActivityAndFragmentDelegate", "onRequestPermissionResult() invoked before FlutterFragment was attached to an Activity.");
        }
    }

    @Override // android.app.Activity
    public final void onResume() {
        super.onResume();
        this.f270c.e(EnumC0335k.ON_RESUME);
        if (m("onResume")) {
            C0045h c0045h = this.f269b;
            c0045h.c();
            c0045h.f275a.getClass();
            D1.c cVar = c0045h.f276b;
            if (cVar != null) {
                L1.b bVar = cVar.f357g;
                bVar.a(2, bVar.f827a);
            }
        }
    }

    @Override // android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        if (m("onSaveInstanceState")) {
            C0045h c0045h = this.f269b;
            c0045h.c();
            if (c0045h.f275a.l()) {
                bundle.putByteArray("framework", c0045h.f276b.f361k.f871b);
            }
            c0045h.f275a.getClass();
            Bundle bundle2 = new Bundle();
            D1.e eVar = c0045h.f276b.d;
            if (eVar.e()) {
                X1.a.d("FlutterEngineConnectionRegistry#onSaveInstanceState");
                try {
                    ((D1.d) eVar.f382i).b(bundle2);
                    Trace.endSection();
                } catch (Throwable th) {
                    try {
                        Trace.endSection();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } else {
                Log.e("FlutterEngineCxnRegstry", "Attempted to notify ActivityAware plugins of onSaveInstanceState, but no Activity was attached.");
            }
            bundle.putBundle("plugins", bundle2);
            if (c0045h.f275a.e() != null && !c0045h.f275a.k()) {
                bundle.putBoolean("enableOnBackInvokedCallbackState", c0045h.f275a.f268a);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0096  */
    @Override // android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onStart() {
        /*
            r6 = this;
            super.onStart()
            androidx.lifecycle.t r0 = r6.f270c
            androidx.lifecycle.k r1 = androidx.lifecycle.EnumC0335k.ON_START
            r0.e(r1)
            java.lang.String r0 = "onStart"
            boolean r0 = r6.m(r0)
            if (r0 == 0) goto Lc4
            C1.h r0 = r6.f269b
            r0.c()
            C1.e r1 = r0.f275a
            java.lang.String r1 = r1.e()
            if (r1 == 0) goto L21
            goto Lb7
        L21:
            D1.c r1 = r0.f276b
            E1.b r1 = r1.f354c
            boolean r1 = r1.f503a
            if (r1 == 0) goto L2b
            goto Lb7
        L2b:
            C1.e r1 = r0.f275a
            java.lang.String r1 = r1.g()
            if (r1 != 0) goto L44
            C1.e r1 = r0.f275a
            r1.getClass()
            android.content.Intent r1 = r1.getIntent()
            java.lang.String r1 = r0.d(r1)
            if (r1 != 0) goto L44
            java.lang.String r1 = "/"
        L44:
            C1.e r2 = r0.f275a
            r2.getClass()
            r3 = 0
            android.os.Bundle r2 = r2.h()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L57
            if (r2 == 0) goto L57
            java.lang.String r4 = "io.flutter.EntrypointUri"
            java.lang.String r2 = r2.getString(r4)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L57
            goto L58
        L57:
            r2 = r3
        L58:
            C1.e r4 = r0.f275a
            r4.f()
            D1.c r4 = r0.f276b
            e0.i r4 = r4.f359i
            java.lang.Object r4 = r4.f4759b
            A1.b r4 = (A1.b) r4
            java.lang.String r5 = "setInitialRoute"
            r4.W(r5, r1, r3)
            C1.e r1 = r0.f275a
            java.lang.String r1 = r1.a()
            if (r1 == 0) goto L78
            boolean r3 = r1.isEmpty()
            if (r3 == 0) goto L88
        L78:
            A1.b r1 = A1.b.U()
            java.lang.Object r1 = r1.f5a
            G1.e r1 = (G1.e) r1
            java.lang.Object r1 = r1.d
            E1.b r1 = (E1.b) r1
            java.lang.Object r1 = r1.f505c
            java.lang.String r1 = (java.lang.String) r1
        L88:
            if (r2 != 0) goto L96
            E1.a r2 = new E1.a
            C1.e r3 = r0.f275a
            java.lang.String r3 = r3.f()
            r2.<init>(r1, r3)
            goto La2
        L96:
            E1.a r3 = new E1.a
            C1.e r4 = r0.f275a
            java.lang.String r4 = r4.f()
            r3.<init>(r1, r2, r4)
            r2 = r3
        La2:
            D1.c r1 = r0.f276b
            E1.b r1 = r1.f354c
            C1.e r3 = r0.f275a
            android.content.Intent r3 = r3.getIntent()
            java.lang.String r4 = "dart_entrypoint_args"
            java.io.Serializable r3 = r3.getSerializableExtra(r4)
            java.util.List r3 = (java.util.List) r3
            r1.j(r2, r3)
        Lb7:
            java.lang.Integer r1 = r0.f283j
            if (r1 == 0) goto Lc4
            C1.u r0 = r0.f277c
            int r1 = r1.intValue()
            r0.setVisibility(r1)
        Lc4:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: C1.AbstractActivityC0042e.onStart():void");
    }

    @Override // android.app.Activity
    public final void onStop() {
        super.onStop();
        if (m("onStop")) {
            C0045h c0045h = this.f269b;
            c0045h.c();
            c0045h.f275a.getClass();
            D1.c cVar = c0045h.f276b;
            if (cVar != null) {
                L1.b bVar = cVar.f357g;
                bVar.a(5, bVar.f827a);
            }
            c0045h.f283j = Integer.valueOf(c0045h.f277c.getVisibility());
            c0045h.f277c.setVisibility(8);
            D1.c cVar2 = c0045h.f276b;
            if (cVar2 != null) {
                cVar2.f353b.e(40);
            }
        }
        this.f270c.e(EnumC0335k.ON_STOP);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks2
    public final void onTrimMemory(int i3) {
        super.onTrimMemory(i3);
        if (m("onTrimMemory")) {
            C0045h c0045h = this.f269b;
            c0045h.c();
            D1.c cVar = c0045h.f276b;
            if (cVar != null) {
                if (c0045h.f281h && i3 >= 10) {
                    FlutterJNI flutterJNI = (FlutterJNI) cVar.f354c.f504b;
                    if (flutterJNI.isAttached()) {
                        flutterJNI.notifyLowMemoryWarning();
                    }
                    j1.c cVar2 = c0045h.f276b.f366p;
                    cVar2.getClass();
                    HashMap hashMap = new HashMap(1);
                    hashMap.put("type", "memoryPressure");
                    ((A1.b) cVar2.f5300b).h0(hashMap, null);
                }
                c0045h.f276b.f353b.e(i3);
                io.flutter.plugin.platform.n nVar = c0045h.f276b.f368r;
                if (i3 < 40) {
                    nVar.getClass();
                    return;
                }
                for (io.flutter.plugin.platform.x xVar : nVar.f5091i.values()) {
                    xVar.f5127h.setSurface(null);
                }
            }
        }
    }

    @Override // android.app.Activity
    public final void onUserLeaveHint() {
        if (m("onUserLeaveHint")) {
            C0045h c0045h = this.f269b;
            c0045h.c();
            D1.c cVar = c0045h.f276b;
            if (cVar != null) {
                D1.e eVar = cVar.d;
                if (eVar.e()) {
                    X1.a.d("FlutterEngineConnectionRegistry#onUserLeaveHint");
                    try {
                        Iterator it = ((HashSet) ((D1.d) eVar.f382i).f375f).iterator();
                        if (!it.hasNext()) {
                            Trace.endSection();
                            return;
                        } else if (it.next() == null) {
                            throw null;
                        } else {
                            throw new ClassCastException();
                        }
                    } catch (Throwable th) {
                        try {
                            Trace.endSection();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                }
                Log.e("FlutterEngineCxnRegstry", "Attempted to notify ActivityAware plugins of onUserLeaveHint, but no Activity was attached.");
                return;
            }
            Log.w("FlutterActivityAndFragmentDelegate", "onUserLeaveHint() invoked before FlutterFragment was attached to an Activity.");
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final void onWindowFocusChanged(boolean z3) {
        super.onWindowFocusChanged(z3);
        if (m("onWindowFocusChanged")) {
            C0045h c0045h = this.f269b;
            c0045h.c();
            c0045h.f275a.getClass();
            D1.c cVar = c0045h.f276b;
            if (cVar != null) {
                L1.b bVar = cVar.f357g;
                if (z3) {
                    bVar.a(bVar.f828b, true);
                } else {
                    bVar.a(bVar.f828b, false);
                }
            }
        }
    }
}
