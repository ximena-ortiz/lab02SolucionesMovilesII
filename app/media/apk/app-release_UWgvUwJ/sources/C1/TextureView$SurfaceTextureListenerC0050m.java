package C1;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.TextureView;
/* renamed from: C1.m  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class TextureView$SurfaceTextureListenerC0050m implements TextureView.SurfaceTextureListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ n f294a;

    public TextureView$SurfaceTextureListenerC0050m(n nVar) {
        this.f294a = nVar;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i3, int i4) {
        n nVar = this.f294a;
        boolean z3 = true;
        nVar.f295a = true;
        if ((nVar.f297c == null || nVar.f296b) ? false : false) {
            nVar.e();
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        n nVar = this.f294a;
        boolean z3 = false;
        nVar.f295a = false;
        io.flutter.embedding.engine.renderer.k kVar = nVar.f297c;
        if (kVar != null && !nVar.f296b) {
            z3 = true;
        }
        if (z3) {
            if (kVar != null) {
                kVar.g();
                Surface surface = nVar.d;
                if (surface != null) {
                    surface.release();
                    nVar.d = null;
                }
            } else {
                throw new IllegalStateException("disconnectSurfaceFromRenderer() should only be called when flutterRenderer is non-null.");
            }
        }
        Surface surface2 = nVar.d;
        if (surface2 != null) {
            surface2.release();
            nVar.d = null;
        }
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i3, int i4) {
        n nVar = this.f294a;
        io.flutter.embedding.engine.renderer.k kVar = nVar.f297c;
        if (kVar != null && !nVar.f296b) {
            if (kVar != null) {
                kVar.f4988a.onSurfaceChanged(i3, i4);
                return;
            }
            throw new IllegalStateException("changeSurfaceSize() should only be called when flutterRenderer is non-null.");
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }
}
