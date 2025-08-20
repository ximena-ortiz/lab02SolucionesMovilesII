package c;

import a2.C0243E;
import a2.K;
import android.app.Application;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.Trace;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.E;
import androidx.lifecycle.G;
import androidx.lifecycle.H;
import androidx.lifecycle.InterfaceC0332h;
import androidx.lifecycle.L;
import androidx.lifecycle.M;
import androidx.lifecycle.N;
import com.example.ubicacion_amigos.R;
import e.InterfaceC0535d;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicInteger;
import l.C;
import l.D;
import w0.AbstractC0822g;
import y.AbstractActivityC0859w;
/* loaded from: classes.dex */
public abstract class n extends l.i implements N, InterfaceC0332h, F.g, y, InterfaceC0535d, m.i, m.j, C, D, t.b {

    /* renamed from: b */
    public final C0243E f3630b;

    /* renamed from: c */
    public final t.c f3631c;
    public final androidx.lifecycle.t d;

    /* renamed from: e */
    public final F.f f3632e;

    /* renamed from: f */
    public M f3633f;

    /* renamed from: g */
    public x f3634g;

    /* renamed from: h */
    public final m f3635h;

    /* renamed from: i */
    public final F.f f3636i;

    /* renamed from: j */
    public final h f3637j;

    /* renamed from: k */
    public final CopyOnWriteArrayList f3638k;

    /* renamed from: l */
    public final CopyOnWriteArrayList f3639l;

    /* renamed from: m */
    public final CopyOnWriteArrayList f3640m;

    /* renamed from: n */
    public final CopyOnWriteArrayList f3641n;

    /* renamed from: o */
    public final CopyOnWriteArrayList f3642o;

    /* renamed from: p */
    public boolean f3643p;

    /* renamed from: q */
    public boolean f3644q;

    /* JADX WARN: Type inference failed for: r0v0, types: [a2.E, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v0, types: [c.d] */
    public n() {
        ?? obj = new Object();
        obj.f2747b = new CopyOnWriteArraySet();
        this.f3630b = obj;
        final AbstractActivityC0859w abstractActivityC0859w = (AbstractActivityC0859w) this;
        this.f3631c = new t.c(new G1.b(abstractActivityC0859w, 11));
        androidx.lifecycle.t tVar = new androidx.lifecycle.t(this);
        this.d = tVar;
        F.f fVar = new F.f((F.g) this);
        this.f3632e = fVar;
        this.f3634g = null;
        m mVar = new m(abstractActivityC0859w);
        this.f3635h = mVar;
        this.f3636i = new F.f(mVar, (C0371d) new u2.a() { // from class: c.d
            @Override // u2.a
            public final Object invoke() {
                AbstractActivityC0859w.this.reportFullyDrawn();
                return null;
            }
        });
        new AtomicInteger();
        this.f3637j = new h(abstractActivityC0859w);
        this.f3638k = new CopyOnWriteArrayList();
        this.f3639l = new CopyOnWriteArrayList();
        this.f3640m = new CopyOnWriteArrayList();
        this.f3641n = new CopyOnWriteArrayList();
        this.f3642o = new CopyOnWriteArrayList();
        this.f3643p = false;
        this.f3644q = false;
        int i3 = Build.VERSION.SDK_INT;
        tVar.a(new i(abstractActivityC0859w, 0));
        tVar.a(new i(abstractActivityC0859w, 1));
        tVar.a(new i(abstractActivityC0859w, 2));
        fVar.h();
        H.a(this);
        if (i3 <= 23) {
            j jVar = new j();
            jVar.f3625b = this;
            tVar.a(jVar);
        }
        ((F.e) fVar.f558c).g("android:support:activity-result", new C0372e(abstractActivityC0859w, 0));
        C0373f c0373f = new C0373f(abstractActivityC0859w, 0);
        if (((n) obj.f2746a) != null) {
            c0373f.a();
        }
        ((CopyOnWriteArraySet) obj.f2747b).add(c0373f);
    }

    @Override // androidx.lifecycle.InterfaceC0332h
    public final A.c a() {
        A.c cVar = new A.c();
        Application application = getApplication();
        LinkedHashMap linkedHashMap = (LinkedHashMap) cVar.f1a;
        if (application != null) {
            linkedHashMap.put(L.f3383a, getApplication());
        }
        linkedHashMap.put(H.f3374a, this);
        linkedHashMap.put(H.f3375b, this);
        if (getIntent() != null && getIntent().getExtras() != null) {
            linkedHashMap.put(H.f3376c, getIntent().getExtras());
        }
        return cVar;
    }

    @Override // android.app.Activity
    public final void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        h();
        this.f3635h.a(getWindow().getDecorView());
        super.addContentView(view, layoutParams);
    }

    @Override // c.y
    public final x b() {
        if (this.f3634g == null) {
            this.f3634g = new x(new K(this, 15));
            this.d.a(new j(this));
        }
        return this.f3634g;
    }

    @Override // F.g
    public final F.e c() {
        return (F.e) this.f3632e.f558c;
    }

    @Override // m.i
    public final void d(s.a aVar) {
        this.f3638k.add(aVar);
    }

    @Override // m.i
    public final void e(s.a aVar) {
        this.f3638k.remove(aVar);
    }

    @Override // androidx.lifecycle.N
    public final M g() {
        if (getApplication() != null) {
            if (this.f3633f == null) {
                l lVar = (l) getLastNonConfigurationInstance();
                if (lVar != null) {
                    this.f3633f = lVar.f3626a;
                }
                if (this.f3633f == null) {
                    this.f3633f = new M();
                }
            }
            return this.f3633f;
        }
        throw new IllegalStateException("Your activity is not yet attached to the Application instance. You can't request ViewModel before onCreate call.");
    }

    public final void h() {
        View decorView = getWindow().getDecorView();
        kotlin.jvm.internal.i.e(decorView, "<this>");
        decorView.setTag(R.id.view_tree_lifecycle_owner, this);
        View decorView2 = getWindow().getDecorView();
        kotlin.jvm.internal.i.e(decorView2, "<this>");
        decorView2.setTag(R.id.view_tree_view_model_store_owner, this);
        View decorView3 = getWindow().getDecorView();
        kotlin.jvm.internal.i.e(decorView3, "<this>");
        decorView3.setTag(R.id.view_tree_saved_state_registry_owner, this);
        View decorView4 = getWindow().getDecorView();
        kotlin.jvm.internal.i.e(decorView4, "<this>");
        decorView4.setTag(R.id.view_tree_on_back_pressed_dispatcher_owner, this);
        View decorView5 = getWindow().getDecorView();
        kotlin.jvm.internal.i.e(decorView5, "<this>");
        decorView5.setTag(R.id.report_drawn, this);
    }

    @Override // androidx.lifecycle.r
    public final androidx.lifecycle.t i() {
        return this.d;
    }

    @Override // android.app.Activity
    public void onActivityResult(int i3, int i4, Intent intent) {
        if (!this.f3637j.a(i3, i4, intent)) {
            super.onActivityResult(i3, i4, intent);
        }
    }

    @Override // android.app.Activity
    public final void onBackPressed() {
        b().a();
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        Iterator it = this.f3638k.iterator();
        while (it.hasNext()) {
            ((s.a) it.next()).accept(configuration);
        }
    }

    @Override // l.i, android.app.Activity
    public void onCreate(Bundle bundle) {
        this.f3632e.i(bundle);
        C0243E c0243e = this.f3630b;
        c0243e.getClass();
        c0243e.f2746a = this;
        Iterator it = ((CopyOnWriteArraySet) c0243e.f2747b).iterator();
        while (it.hasNext()) {
            ((C0373f) it.next()).a();
        }
        super.onCreate(bundle);
        int i3 = G.f3372b;
        E.b(this);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean onCreatePanelMenu(int i3, Menu menu) {
        if (i3 == 0) {
            super.onCreatePanelMenu(i3, menu);
            getMenuInflater();
            Iterator it = ((CopyOnWriteArrayList) this.f3631c.f5664b).iterator();
            while (it.hasNext()) {
                ((y.C) it.next()).f5966a.k();
            }
            return true;
        }
        return true;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int i3, MenuItem menuItem) {
        if (super.onMenuItemSelected(i3, menuItem)) {
            return true;
        }
        if (i3 != 0) {
            return false;
        }
        Iterator it = ((CopyOnWriteArrayList) this.f3631c.f5664b).iterator();
        while (it.hasNext()) {
            if (((y.C) it.next()).f5966a.p()) {
                return true;
            }
        }
        return false;
    }

    @Override // android.app.Activity
    public final void onMultiWindowModeChanged(boolean z3) {
        if (this.f3643p) {
            return;
        }
        Iterator it = this.f3641n.iterator();
        while (it.hasNext()) {
            ((s.a) it.next()).accept(new l.k(z3));
        }
    }

    @Override // android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        Iterator it = this.f3640m.iterator();
        while (it.hasNext()) {
            ((s.a) it.next()).accept(intent);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final void onPanelClosed(int i3, Menu menu) {
        Iterator it = ((CopyOnWriteArrayList) this.f3631c.f5664b).iterator();
        while (it.hasNext()) {
            ((y.C) it.next()).f5966a.q();
        }
        super.onPanelClosed(i3, menu);
    }

    @Override // android.app.Activity
    public final void onPictureInPictureModeChanged(boolean z3) {
        if (this.f3644q) {
            return;
        }
        Iterator it = this.f3642o.iterator();
        while (it.hasNext()) {
            ((s.a) it.next()).accept(new l.E(z3));
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean onPreparePanel(int i3, View view, Menu menu) {
        if (i3 == 0) {
            super.onPreparePanel(i3, view, menu);
            Iterator it = ((CopyOnWriteArrayList) this.f3631c.f5664b).iterator();
            while (it.hasNext()) {
                ((y.C) it.next()).f5966a.t();
            }
            return true;
        }
        return true;
    }

    @Override // android.app.Activity
    public void onRequestPermissionsResult(int i3, String[] strArr, int[] iArr) {
        if (!this.f3637j.a(i3, -1, new Intent().putExtra("androidx.activity.result.contract.extra.PERMISSIONS", strArr).putExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS", iArr))) {
            super.onRequestPermissionsResult(i3, strArr, iArr);
        }
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [c.l, java.lang.Object] */
    @Override // android.app.Activity
    public final Object onRetainNonConfigurationInstance() {
        l lVar;
        M m3 = this.f3633f;
        if (m3 == null && (lVar = (l) getLastNonConfigurationInstance()) != null) {
            m3 = lVar.f3626a;
        }
        if (m3 == null) {
            return null;
        }
        ?? obj = new Object();
        obj.f3626a = m3;
        return obj;
    }

    @Override // l.i, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        androidx.lifecycle.t tVar = this.d;
        if (tVar instanceof androidx.lifecycle.t) {
            tVar.g();
        }
        super.onSaveInstanceState(bundle);
        this.f3632e.j(bundle);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks2
    public final void onTrimMemory(int i3) {
        super.onTrimMemory(i3);
        Iterator it = this.f3639l.iterator();
        while (it.hasNext()) {
            ((s.a) it.next()).accept(Integer.valueOf(i3));
        }
    }

    @Override // android.app.Activity
    public final void reportFullyDrawn() {
        try {
            if (AbstractC0822g.m()) {
                Trace.beginSection(AbstractC0822g.r("reportFullyDrawn() for ComponentActivity"));
            }
            super.reportFullyDrawn();
            F.f fVar = this.f3636i;
            synchronized (fVar.f557b) {
                fVar.f556a = true;
                Iterator it = ((ArrayList) fVar.f558c).iterator();
                while (it.hasNext()) {
                    ((u2.a) it.next()).invoke();
                }
                ((ArrayList) fVar.f558c).clear();
            }
            Trace.endSection();
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    @Override // android.app.Activity
    public final void setContentView(int i3) {
        h();
        this.f3635h.a(getWindow().getDecorView());
        super.setContentView(i3);
    }

    @Override // android.app.Activity
    public final void onMultiWindowModeChanged(boolean z3, Configuration newConfig) {
        this.f3643p = true;
        try {
            super.onMultiWindowModeChanged(z3, newConfig);
            this.f3643p = false;
            Iterator it = this.f3641n.iterator();
            while (it.hasNext()) {
                kotlin.jvm.internal.i.e(newConfig, "newConfig");
                ((s.a) it.next()).accept(new l.k(z3));
            }
        } catch (Throwable th) {
            this.f3643p = false;
            throw th;
        }
    }

    @Override // android.app.Activity
    public final void onPictureInPictureModeChanged(boolean z3, Configuration newConfig) {
        this.f3644q = true;
        try {
            super.onPictureInPictureModeChanged(z3, newConfig);
            this.f3644q = false;
            Iterator it = this.f3642o.iterator();
            while (it.hasNext()) {
                kotlin.jvm.internal.i.e(newConfig, "newConfig");
                ((s.a) it.next()).accept(new l.E(z3));
            }
        } catch (Throwable th) {
            this.f3644q = false;
            throw th;
        }
    }

    @Override // android.app.Activity
    public void setContentView(View view) {
        h();
        this.f3635h.a(getWindow().getDecorView());
        super.setContentView(view);
    }

    @Override // android.app.Activity
    public final void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        h();
        this.f3635h.a(getWindow().getDecorView());
        super.setContentView(view, layoutParams);
    }
}
