package C1;

import android.view.SurfaceHolder;
/* renamed from: C1.k  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class SurfaceHolder$CallbackC0048k implements SurfaceHolder.Callback {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ C0049l f290a;

    public SurfaceHolder$CallbackC0048k(C0049l c0049l) {
        this.f290a = c0049l;
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceChanged(SurfaceHolder surfaceHolder, int i3, int i4, int i5) {
        C0049l c0049l = this.f290a;
        io.flutter.embedding.engine.renderer.k kVar = c0049l.f293c;
        if (kVar != null && !c0049l.f292b) {
            if (kVar != null) {
                kVar.f4988a.onSurfaceChanged(i4, i5);
                return;
            }
            throw new IllegalStateException("changeSurfaceSize() should only be called when flutterRenderer is non-null.");
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceCreated(SurfaceHolder surfaceHolder) {
        C0049l c0049l = this.f290a;
        boolean z3 = true;
        c0049l.f291a = true;
        if ((c0049l.f293c == null || c0049l.f292b) ? false : false) {
            c0049l.e();
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        C0049l c0049l = this.f290a;
        boolean z3 = false;
        c0049l.f291a = false;
        io.flutter.embedding.engine.renderer.k kVar = c0049l.f293c;
        if (kVar != null && !c0049l.f292b) {
            z3 = true;
        }
        if (z3) {
            if (kVar != null) {
                kVar.g();
                return;
            }
            throw new IllegalStateException("disconnectSurfaceFromRenderer() should only be called when flutterRenderer is non-null.");
        }
    }
}
