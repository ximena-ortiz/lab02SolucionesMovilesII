package C1;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorSpace;
import android.graphics.Paint;
import android.hardware.HardwareBuffer;
import android.media.Image;
import android.media.ImageReader;
import android.os.Build;
import android.util.Log;
import android.view.Surface;
import android.view.View;
import java.nio.ByteBuffer;
import java.util.Locale;
import y.V;
/* renamed from: C1.j  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0047j extends View implements io.flutter.embedding.engine.renderer.m {

    /* renamed from: a  reason: collision with root package name */
    public ImageReader f285a;

    /* renamed from: b  reason: collision with root package name */
    public Image f286b;

    /* renamed from: c  reason: collision with root package name */
    public Bitmap f287c;
    public io.flutter.embedding.engine.renderer.k d;

    /* renamed from: e  reason: collision with root package name */
    public final int f288e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f289f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0047j(Context context, int i3, int i4, int i5) {
        super(context, null);
        ImageReader f3 = f(i3, i4);
        this.f289f = false;
        this.f285a = f3;
        this.f288e = i5;
        setAlpha(0.0f);
    }

    public static ImageReader f(int i3, int i4) {
        if (i3 <= 0) {
            Locale locale = Locale.US;
            Log.w("FlutterImageView", "ImageReader width must be greater than 0, but given width=" + i3 + ", set width=1");
            i3 = 1;
        }
        if (i4 <= 0) {
            Locale locale2 = Locale.US;
            Log.w("FlutterImageView", "ImageReader height must be greater than 0, but given height=" + i4 + ", set height=1");
            i4 = 1;
        }
        if (Build.VERSION.SDK_INT >= 29) {
            return A1.i.f(i3, i4);
        }
        return ImageReader.newInstance(i3, i4, 1, 3);
    }

    @Override // io.flutter.embedding.engine.renderer.m
    public final void a(io.flutter.embedding.engine.renderer.k kVar) {
        if (V.g(this.f288e) == 0) {
            Surface surface = this.f285a.getSurface();
            kVar.f4990c = surface;
            kVar.f4988a.onSurfaceWindowChanged(surface);
        }
        setAlpha(1.0f);
        this.d = kVar;
        this.f289f = true;
    }

    @Override // io.flutter.embedding.engine.renderer.m
    public final void c() {
        if (!this.f289f) {
            return;
        }
        setAlpha(0.0f);
        e();
        this.f287c = null;
        Image image = this.f286b;
        if (image != null) {
            image.close();
            this.f286b = null;
        }
        invalidate();
        this.f289f = false;
    }

    public final boolean e() {
        if (!this.f289f) {
            return false;
        }
        Image acquireLatestImage = this.f285a.acquireLatestImage();
        if (acquireLatestImage != null) {
            Image image = this.f286b;
            if (image != null) {
                image.close();
                this.f286b = null;
            }
            this.f286b = acquireLatestImage;
            invalidate();
        }
        if (acquireLatestImage == null) {
            return false;
        }
        return true;
    }

    public final void g(int i3, int i4) {
        if (this.d == null) {
            return;
        }
        if (i3 == this.f285a.getWidth() && i4 == this.f285a.getHeight()) {
            return;
        }
        Image image = this.f286b;
        if (image != null) {
            image.close();
            this.f286b = null;
        }
        this.f285a.close();
        this.f285a = f(i3, i4);
    }

    @Override // io.flutter.embedding.engine.renderer.m
    public io.flutter.embedding.engine.renderer.k getAttachedRenderer() {
        return this.d;
    }

    public ImageReader getImageReader() {
        return this.f285a;
    }

    public Surface getSurface() {
        return this.f285a.getSurface();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        HardwareBuffer hardwareBuffer;
        ColorSpace.Named named;
        ColorSpace colorSpace;
        super.onDraw(canvas);
        Image image = this.f286b;
        if (image != null) {
            if (Build.VERSION.SDK_INT >= 29) {
                hardwareBuffer = image.getHardwareBuffer();
                named = ColorSpace.Named.SRGB;
                colorSpace = ColorSpace.get(named);
                this.f287c = A1.i.c(hardwareBuffer, colorSpace);
                hardwareBuffer.close();
            } else {
                Image.Plane[] planes = image.getPlanes();
                if (planes.length == 1) {
                    Image.Plane plane = planes[0];
                    int rowStride = plane.getRowStride() / plane.getPixelStride();
                    int height = this.f286b.getHeight();
                    Bitmap bitmap = this.f287c;
                    if (bitmap == null || bitmap.getWidth() != rowStride || this.f287c.getHeight() != height) {
                        this.f287c = Bitmap.createBitmap(rowStride, height, Bitmap.Config.ARGB_8888);
                    }
                    ByteBuffer buffer = plane.getBuffer();
                    buffer.rewind();
                    this.f287c.copyPixelsFromBuffer(buffer);
                }
            }
        }
        Bitmap bitmap2 = this.f287c;
        if (bitmap2 != null) {
            canvas.drawBitmap(bitmap2, 0.0f, 0.0f, (Paint) null);
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i3, int i4, int i5, int i6) {
        if ((i3 != this.f285a.getWidth() || i4 != this.f285a.getHeight()) && this.f288e == 1 && this.f289f) {
            g(i3, i4);
            io.flutter.embedding.engine.renderer.k kVar = this.d;
            Surface surface = this.f285a.getSurface();
            kVar.f4990c = surface;
            kVar.f4988a.onSurfaceWindowChanged(surface);
        }
    }

    @Override // io.flutter.embedding.engine.renderer.m
    public final void b() {
    }

    @Override // io.flutter.embedding.engine.renderer.m
    public final void d() {
    }
}
