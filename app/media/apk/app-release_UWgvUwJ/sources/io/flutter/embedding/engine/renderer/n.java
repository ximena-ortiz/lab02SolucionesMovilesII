package io.flutter.embedding.engine.renderer;

import a2.RunnableC0304t;
import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.view.Surface;
import io.flutter.embedding.engine.FlutterJNI;
import io.flutter.view.TextureRegistry$GLTextureConsumer;
import io.flutter.view.TextureRegistry$SurfaceProducer;
import io.flutter.view.o;
/* loaded from: classes.dex */
public final class n implements TextureRegistry$SurfaceProducer, TextureRegistry$GLTextureConsumer {

    /* renamed from: a  reason: collision with root package name */
    public final long f4995a;

    /* renamed from: b  reason: collision with root package name */
    public int f4996b;

    /* renamed from: c  reason: collision with root package name */
    public int f4997c;
    public boolean d;

    /* renamed from: e  reason: collision with root package name */
    public Surface f4998e;

    /* renamed from: f  reason: collision with root package name */
    public final i f4999f;

    /* renamed from: g  reason: collision with root package name */
    public final Handler f5000g;

    /* renamed from: h  reason: collision with root package name */
    public final FlutterJNI f5001h;

    public n(long j3, Handler handler, FlutterJNI flutterJNI, i iVar) {
        this.f4995a = j3;
        this.f5000g = handler;
        this.f5001h = flutterJNI;
        this.f4999f = iVar;
    }

    public final void finalize() {
        try {
            if (this.d) {
                return;
            }
            release();
            this.f5000g.post(new RunnableC0304t(this.f4995a, this.f5001h));
        } finally {
            super.finalize();
        }
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceProducer
    public final int getHeight() {
        return this.f4997c;
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceProducer
    public final Surface getSurface() {
        if (this.f4998e == null) {
            this.f4998e = new Surface(this.f4999f.f4968b.surfaceTexture());
        }
        return this.f4998e;
    }

    @Override // io.flutter.view.TextureRegistry$GLTextureConsumer
    public final SurfaceTexture getSurfaceTexture() {
        return this.f4999f.f4968b.surfaceTexture();
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceProducer
    public final int getWidth() {
        return this.f4996b;
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceProducer
    public final boolean handlesCropAndRotation() {
        return true;
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceProducer
    public final long id() {
        return this.f4995a;
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceProducer
    public final void release() {
        this.f4999f.release();
        this.d = true;
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceProducer
    public final void scheduleFrame() {
        this.f5001h.markTextureFrameAvailable(this.f4995a);
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceProducer
    public final void setCallback(o oVar) {
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceProducer
    public final void setSize(int i3, int i4) {
        this.f4996b = i3;
        this.f4997c = i4;
        this.f4999f.f4968b.surfaceTexture().setDefaultBufferSize(i3, i4);
    }
}
