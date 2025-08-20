package C1;

import android.util.Log;
import android.view.Surface;
import android.view.TextureView;
import io.flutter.embedding.engine.FlutterJNI;
/* loaded from: classes.dex */
public final class n extends TextureView implements io.flutter.embedding.engine.renderer.m {

    /* renamed from: a  reason: collision with root package name */
    public boolean f295a;

    /* renamed from: b  reason: collision with root package name */
    public boolean f296b;

    /* renamed from: c  reason: collision with root package name */
    public io.flutter.embedding.engine.renderer.k f297c;
    public Surface d;

    @Override // io.flutter.embedding.engine.renderer.m
    public final void a(io.flutter.embedding.engine.renderer.k kVar) {
        io.flutter.embedding.engine.renderer.k kVar2 = this.f297c;
        if (kVar2 != null) {
            kVar2.g();
        }
        this.f297c = kVar;
        d();
    }

    @Override // io.flutter.embedding.engine.renderer.m
    public final void b() {
        if (this.f297c == null) {
            Log.w("FlutterTextureView", "pause() invoked when no FlutterRenderer was attached.");
        } else {
            this.f296b = true;
        }
    }

    @Override // io.flutter.embedding.engine.renderer.m
    public final void c() {
        if (this.f297c != null) {
            if (getWindowToken() != null) {
                io.flutter.embedding.engine.renderer.k kVar = this.f297c;
                if (kVar != null) {
                    kVar.g();
                    Surface surface = this.d;
                    if (surface != null) {
                        surface.release();
                        this.d = null;
                    }
                } else {
                    throw new IllegalStateException("disconnectSurfaceFromRenderer() should only be called when flutterRenderer is non-null.");
                }
            }
            this.f297c = null;
            return;
        }
        Log.w("FlutterTextureView", "detachFromRenderer() invoked when no FlutterRenderer was attached.");
    }

    @Override // io.flutter.embedding.engine.renderer.m
    public final void d() {
        if (this.f297c == null) {
            Log.w("FlutterTextureView", "resume() invoked when no FlutterRenderer was attached.");
            return;
        }
        if (this.f295a) {
            e();
        }
        this.f296b = false;
    }

    public final void e() {
        if (this.f297c != null && getSurfaceTexture() != null) {
            Surface surface = this.d;
            if (surface != null) {
                surface.release();
                this.d = null;
            }
            Surface surface2 = new Surface(getSurfaceTexture());
            this.d = surface2;
            io.flutter.embedding.engine.renderer.k kVar = this.f297c;
            boolean z3 = this.f296b;
            if (!z3) {
                kVar.g();
            }
            kVar.f4990c = surface2;
            FlutterJNI flutterJNI = kVar.f4988a;
            if (z3) {
                flutterJNI.onSurfaceWindowChanged(surface2);
                return;
            } else {
                flutterJNI.onSurfaceCreated(surface2);
                return;
            }
        }
        throw new IllegalStateException("connectSurfaceToRenderer() should only be called when flutterRenderer and getSurfaceTexture() are non-null.");
    }

    @Override // io.flutter.embedding.engine.renderer.m
    public io.flutter.embedding.engine.renderer.k getAttachedRenderer() {
        return this.f297c;
    }

    public void setRenderSurface(Surface surface) {
        this.d = surface;
    }
}
