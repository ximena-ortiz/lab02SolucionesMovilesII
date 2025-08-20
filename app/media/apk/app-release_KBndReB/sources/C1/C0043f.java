package C1;

import android.os.Build;
import java.util.Iterator;
/* renamed from: C1.f  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0043f implements io.flutter.embedding.engine.renderer.l {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f271a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f272b;

    public /* synthetic */ C0043f(Object obj, int i3) {
        this.f271a = i3;
        this.f272b = obj;
    }

    @Override // io.flutter.embedding.engine.renderer.l
    public final void a() {
        switch (this.f271a) {
            case 0:
                C0045h c0045h = (C0045h) this.f272b;
                c0045h.f275a.getClass();
                c0045h.f280g = false;
                return;
            case 1:
                return;
            default:
                u uVar = (u) this.f272b;
                uVar.f310g = false;
                Iterator it = uVar.f309f.iterator();
                while (it.hasNext()) {
                    ((io.flutter.embedding.engine.renderer.l) it.next()).a();
                }
                return;
        }
    }

    @Override // io.flutter.embedding.engine.renderer.l
    public final void b() {
        switch (this.f271a) {
            case 0:
                C0045h c0045h = (C0045h) this.f272b;
                AbstractActivityC0042e abstractActivityC0042e = c0045h.f275a;
                if (Build.VERSION.SDK_INT >= 29) {
                    abstractActivityC0042e.reportFullyDrawn();
                } else {
                    abstractActivityC0042e.getClass();
                }
                c0045h.f280g = true;
                c0045h.f281h = true;
                return;
            case 1:
                C0049l c0049l = (C0049l) this.f272b;
                c0049l.setAlpha(1.0f);
                io.flutter.embedding.engine.renderer.k kVar = c0049l.f293c;
                if (kVar != null) {
                    kVar.f4988a.removeIsDisplayingFlutterUiListener(this);
                    return;
                }
                return;
            default:
                u uVar = (u) this.f272b;
                uVar.f310g = true;
                Iterator it = uVar.f309f.iterator();
                while (it.hasNext()) {
                    ((io.flutter.embedding.engine.renderer.l) it.next()).b();
                }
                return;
        }
    }

    private final void c() {
    }
}
