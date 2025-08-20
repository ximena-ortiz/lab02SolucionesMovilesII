package C1;

import android.graphics.Region;
import android.util.Log;
import android.view.Surface;
import android.view.SurfaceView;
import io.flutter.embedding.engine.FlutterJNI;
/* renamed from: C1.l  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0049l extends SurfaceView implements io.flutter.embedding.engine.renderer.m {

    /* renamed from: a  reason: collision with root package name */
    public boolean f291a;

    /* renamed from: b  reason: collision with root package name */
    public boolean f292b;

    /* renamed from: c  reason: collision with root package name */
    public io.flutter.embedding.engine.renderer.k f293c;
    public final C0043f d;

    public C0049l(AbstractActivityC0042e abstractActivityC0042e, boolean z3) {
        super(abstractActivityC0042e, null);
        this.f291a = false;
        this.f292b = false;
        SurfaceHolder$CallbackC0048k surfaceHolder$CallbackC0048k = new SurfaceHolder$CallbackC0048k(this);
        this.d = new C0043f(this, 1);
        if (z3) {
            getHolder().setFormat(-2);
            setZOrderOnTop(true);
        }
        getHolder().addCallback(surfaceHolder$CallbackC0048k);
        setAlpha(0.0f);
    }

    @Override // io.flutter.embedding.engine.renderer.m
    public final void a(io.flutter.embedding.engine.renderer.k kVar) {
        io.flutter.embedding.engine.renderer.k kVar2 = this.f293c;
        if (kVar2 != null) {
            kVar2.g();
            this.f293c.f4988a.removeIsDisplayingFlutterUiListener(this.d);
        }
        this.f293c = kVar;
        d();
    }

    @Override // io.flutter.embedding.engine.renderer.m
    public final void b() {
        if (this.f293c == null) {
            Log.w("FlutterSurfaceView", "pause() invoked when no FlutterRenderer was attached.");
        } else {
            this.f292b = true;
        }
    }

    @Override // io.flutter.embedding.engine.renderer.m
    public final void c() {
        if (this.f293c != null) {
            if (getWindowToken() != null) {
                io.flutter.embedding.engine.renderer.k kVar = this.f293c;
                if (kVar != null) {
                    kVar.g();
                } else {
                    throw new IllegalStateException("disconnectSurfaceFromRenderer() should only be called when flutterRenderer is non-null.");
                }
            }
            setAlpha(0.0f);
            this.f293c.f4988a.removeIsDisplayingFlutterUiListener(this.d);
            this.f293c = null;
            return;
        }
        Log.w("FlutterSurfaceView", "detachFromRenderer() invoked when no FlutterRenderer was attached.");
    }

    @Override // io.flutter.embedding.engine.renderer.m
    public final void d() {
        io.flutter.embedding.engine.renderer.k kVar = this.f293c;
        if (kVar == null) {
            Log.w("FlutterSurfaceView", "resume() invoked when no FlutterRenderer was attached.");
            return;
        }
        FlutterJNI flutterJNI = kVar.f4988a;
        C0043f c0043f = this.d;
        flutterJNI.addIsDisplayingFlutterUiListener(c0043f);
        if (kVar.d) {
            c0043f.b();
        }
        if (this.f291a) {
            e();
        }
        this.f292b = false;
    }

    public final void e() {
        if (this.f293c != null && getHolder() != null) {
            io.flutter.embedding.engine.renderer.k kVar = this.f293c;
            Surface surface = getHolder().getSurface();
            boolean z3 = this.f292b;
            if (!z3) {
                kVar.g();
            }
            kVar.f4990c = surface;
            FlutterJNI flutterJNI = kVar.f4988a;
            if (z3) {
                flutterJNI.onSurfaceWindowChanged(surface);
                return;
            } else {
                flutterJNI.onSurfaceCreated(surface);
                return;
            }
        }
        throw new IllegalStateException("connectSurfaceToRenderer() should only be called when flutterRenderer and getHolder() are non-null.");
    }

    @Override // android.view.SurfaceView, android.view.View
    public final boolean gatherTransparentRegion(Region region) {
        if (getAlpha() < 1.0f) {
            return false;
        }
        int[] iArr = new int[2];
        getLocationInWindow(iArr);
        int i3 = iArr[0];
        region.op(i3, iArr[1], (getRight() + i3) - getLeft(), (getBottom() + iArr[1]) - getTop(), Region.Op.DIFFERENCE);
        return true;
    }

    @Override // io.flutter.embedding.engine.renderer.m
    public io.flutter.embedding.engine.renderer.k getAttachedRenderer() {
        return this.f293c;
    }
}
