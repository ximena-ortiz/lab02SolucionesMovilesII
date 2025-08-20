package io.flutter.plugin.platform;

import C1.AbstractC0039b;
import android.media.ImageReader;
import android.os.Build;
import android.os.Handler;
import android.view.Surface;
import io.flutter.view.TextureRegistry$ImageTextureEntry;
/* loaded from: classes.dex */
public final class c implements h {

    /* renamed from: a  reason: collision with root package name */
    public TextureRegistry$ImageTextureEntry f5056a;

    /* renamed from: b  reason: collision with root package name */
    public ImageReader f5057b;

    /* renamed from: c  reason: collision with root package name */
    public int f5058c = 0;
    public int d = 0;

    /* renamed from: e  reason: collision with root package name */
    public final Handler f5059e = new Handler();

    /* renamed from: f  reason: collision with root package name */
    public final b f5060f = new b(this);

    public c(TextureRegistry$ImageTextureEntry textureRegistry$ImageTextureEntry) {
        if (Build.VERSION.SDK_INT >= 29) {
            this.f5056a = textureRegistry$ImageTextureEntry;
            return;
        }
        throw new UnsupportedOperationException("ImageReaderPlatformViewRenderTarget requires API version 29+");
    }

    @Override // io.flutter.plugin.platform.h
    public final long a() {
        return this.f5056a.id();
    }

    @Override // io.flutter.plugin.platform.h
    public final void b(int i3, int i4) {
        ImageReader newInstance;
        ImageReader imageReader = this.f5057b;
        if (imageReader != null && this.f5058c == i3 && this.d == i4) {
            return;
        }
        if (imageReader != null) {
            this.f5056a.pushImage(null);
            this.f5057b.close();
            this.f5057b = null;
        }
        this.f5058c = i3;
        this.d = i4;
        int i5 = Build.VERSION.SDK_INT;
        Handler handler = this.f5059e;
        b bVar = this.f5060f;
        if (i5 >= 33) {
            AbstractC0039b.l();
            ImageReader.Builder g3 = AbstractC0039b.g(this.f5058c, this.d);
            g3.setMaxImages(4);
            g3.setImageFormat(34);
            g3.setUsage(256L);
            newInstance = g3.build();
            newInstance.setOnImageAvailableListener(bVar, handler);
        } else if (i5 >= 29) {
            newInstance = ImageReader.newInstance(i3, i4, 34, 4, 256L);
            newInstance.setOnImageAvailableListener(bVar, handler);
        } else {
            throw new UnsupportedOperationException("ImageReaderPlatformViewRenderTarget requires API version 29+");
        }
        this.f5057b = newInstance;
    }

    @Override // io.flutter.plugin.platform.h
    public final int getHeight() {
        return this.d;
    }

    @Override // io.flutter.plugin.platform.h
    public final Surface getSurface() {
        return this.f5057b.getSurface();
    }

    @Override // io.flutter.plugin.platform.h
    public final int getWidth() {
        return this.f5058c;
    }

    @Override // io.flutter.plugin.platform.h
    public final void release() {
        if (this.f5057b != null) {
            this.f5056a.pushImage(null);
            this.f5057b.close();
            this.f5057b = null;
        }
        this.f5056a = null;
    }

    @Override // io.flutter.plugin.platform.h
    public final /* synthetic */ void scheduleFrame() {
    }
}
