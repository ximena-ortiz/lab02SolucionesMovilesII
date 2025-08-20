package W1;

import android.graphics.SurfaceTexture;
import android.view.TextureView;
import w0.C0821f;
/* renamed from: W1.h  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class TextureView$SurfaceTextureListenerC0156h implements TextureView.SurfaceTextureListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TextureView.SurfaceTextureListener f2039a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ C0821f f2040b;

    public TextureView$SurfaceTextureListenerC0156h(TextureView.SurfaceTextureListener surfaceTextureListener, C0821f c0821f) {
        this.f2039a = surfaceTextureListener;
        this.f2040b = c0821f;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i3, int i4) {
        TextureView.SurfaceTextureListener surfaceTextureListener = this.f2039a;
        if (surfaceTextureListener != null) {
            surfaceTextureListener.onSurfaceTextureAvailable(surfaceTexture, i3, i4);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        TextureView.SurfaceTextureListener surfaceTextureListener = this.f2039a;
        if (surfaceTextureListener != null) {
            return surfaceTextureListener.onSurfaceTextureDestroyed(surfaceTexture);
        }
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i3, int i4) {
        TextureView.SurfaceTextureListener surfaceTextureListener = this.f2039a;
        if (surfaceTextureListener != null) {
            surfaceTextureListener.onSurfaceTextureSizeChanged(surfaceTexture, i3, i4);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        TextureView.SurfaceTextureListener surfaceTextureListener = this.f2039a;
        if (surfaceTextureListener != null) {
            surfaceTextureListener.onSurfaceTextureUpdated(surfaceTexture);
        }
        this.f2040b.invalidate();
    }
}
