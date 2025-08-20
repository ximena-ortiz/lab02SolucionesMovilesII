package io.flutter.plugin.platform;

import C1.AbstractActivityC0042e;
import a.AbstractC0221a;
import android.os.Build;
import android.view.Window;
import y.V;
/* loaded from: classes.dex */
public final class f {

    /* renamed from: a  reason: collision with root package name */
    public final AbstractActivityC0042e f5064a;

    /* renamed from: b  reason: collision with root package name */
    public final B.d f5065b;

    /* renamed from: c  reason: collision with root package name */
    public final AbstractActivityC0042e f5066c;
    public L1.d d;

    /* renamed from: e  reason: collision with root package name */
    public int f5067e;

    public f(AbstractActivityC0042e abstractActivityC0042e, B.d dVar, AbstractActivityC0042e abstractActivityC0042e2) {
        m mVar = new m(this);
        this.f5064a = abstractActivityC0042e;
        this.f5065b = dVar;
        dVar.f60c = mVar;
        this.f5066c = abstractActivityC0042e2;
        this.f5067e = 1280;
    }

    public final void a(L1.d dVar) {
        AbstractC0221a tVar;
        Window window = this.f5064a.getWindow();
        window.getDecorView();
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 30) {
            tVar = new t.v(window);
        } else if (i3 >= 26) {
            tVar = new t.t(window);
        } else {
            tVar = new t.t(window);
        }
        int i4 = Build.VERSION.SDK_INT;
        if (i4 < 30) {
            window.addFlags(Integer.MIN_VALUE);
            window.clearFlags(201326592);
        }
        int i5 = dVar.f833b;
        if (i5 != 0) {
            int g3 = V.g(i5);
            if (g3 != 0) {
                if (g3 == 1) {
                    tVar.D(true);
                }
            } else {
                tVar.D(false);
            }
        }
        Integer num = dVar.f832a;
        if (num != null) {
            window.setStatusBarColor(num.intValue());
        }
        Boolean bool = dVar.f834c;
        if (bool != null && i4 >= 29) {
            window.setStatusBarContrastEnforced(bool.booleanValue());
        }
        if (i4 >= 26) {
            int i6 = dVar.f835e;
            if (i6 != 0) {
                int g4 = V.g(i6);
                if (g4 != 0) {
                    if (g4 == 1) {
                        tVar.C(true);
                    }
                } else {
                    tVar.C(false);
                }
            }
            Integer num2 = dVar.d;
            if (num2 != null) {
                window.setNavigationBarColor(num2.intValue());
            }
        }
        Integer num3 = dVar.f836f;
        if (num3 != null && i4 >= 28) {
            window.setNavigationBarDividerColor(num3.intValue());
        }
        Boolean bool2 = dVar.f837g;
        if (bool2 != null && i4 >= 29) {
            window.setNavigationBarContrastEnforced(bool2.booleanValue());
        }
        this.d = dVar;
    }

    public final void b() {
        this.f5064a.getWindow().getDecorView().setSystemUiVisibility(this.f5067e);
        L1.d dVar = this.d;
        if (dVar != null) {
            a(dVar);
        }
    }
}
