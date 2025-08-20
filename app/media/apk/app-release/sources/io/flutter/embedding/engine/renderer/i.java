package io.flutter.embedding.engine.renderer;

import a2.RunnableC0304t;
import android.graphics.SurfaceTexture;
import android.os.Handler;
import io.flutter.view.TextureRegistry$SurfaceTextureEntry;
/* loaded from: classes.dex */
public final class i implements TextureRegistry$SurfaceTextureEntry, io.flutter.view.n {

    /* renamed from: a  reason: collision with root package name */
    public final long f4967a;

    /* renamed from: b  reason: collision with root package name */
    public final SurfaceTextureWrapper f4968b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f4969c;
    public io.flutter.view.n d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ k f4970e;

    public i(k kVar, long j3, SurfaceTexture surfaceTexture) {
        this.f4970e = kVar;
        this.f4967a = j3;
        SurfaceTextureWrapper surfaceTextureWrapper = new SurfaceTextureWrapper(surfaceTexture, new d(this, 1));
        this.f4968b = surfaceTextureWrapper;
        surfaceTextureWrapper.surfaceTexture().setOnFrameAvailableListener(new SurfaceTexture.OnFrameAvailableListener() { // from class: io.flutter.embedding.engine.renderer.h
            @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
            public final void onFrameAvailable(SurfaceTexture surfaceTexture2) {
                i iVar = i.this;
                if (!iVar.f4969c) {
                    k kVar2 = iVar.f4970e;
                    if (kVar2.f4988a.isAttached()) {
                        iVar.f4968b.markDirty();
                        kVar2.f4988a.scheduleFrame();
                    }
                }
            }
        }, new Handler());
    }

    public final void finalize() {
        try {
            if (this.f4969c) {
                return;
            }
            k kVar = this.f4970e;
            kVar.f4991e.post(new RunnableC0304t(this.f4967a, kVar.f4988a));
        } finally {
            super.finalize();
        }
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceTextureEntry
    public final long id() {
        return this.f4967a;
    }

    @Override // io.flutter.view.n
    public final void onTrimMemory(int i3) {
        io.flutter.view.n nVar = this.d;
        if (nVar != null) {
            nVar.onTrimMemory(i3);
        }
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceTextureEntry
    public final void release() {
        if (this.f4969c) {
            return;
        }
        this.f4968b.release();
        k kVar = this.f4970e;
        kVar.f4988a.unregisterTexture(this.f4967a);
        kVar.f(this);
        this.f4969c = true;
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceTextureEntry
    public final void setOnFrameConsumedListener(io.flutter.view.m mVar) {
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceTextureEntry
    public final void setOnTrimMemoryListener(io.flutter.view.n nVar) {
        this.d = nVar;
    }

    @Override // io.flutter.view.TextureRegistry$SurfaceTextureEntry
    public final SurfaceTexture surfaceTexture() {
        return this.f4968b.surfaceTexture();
    }
}
