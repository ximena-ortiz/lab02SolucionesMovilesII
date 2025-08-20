package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Shader;
import android.net.Uri;
import android.os.Build;
import android.os.Parcelable;
import android.util.Log;
import androidx.versionedparcelable.CustomVersionedParcelable;
import java.lang.reflect.InvocationTargetException;
import p.AbstractC0697a;
import p.AbstractC0699c;
/* loaded from: classes.dex */
public class IconCompat extends CustomVersionedParcelable {

    /* renamed from: k  reason: collision with root package name */
    public static final PorterDuff.Mode f3350k = PorterDuff.Mode.SRC_IN;

    /* renamed from: b  reason: collision with root package name */
    public Object f3352b;

    /* renamed from: j  reason: collision with root package name */
    public String f3359j;

    /* renamed from: a  reason: collision with root package name */
    public int f3351a = -1;

    /* renamed from: c  reason: collision with root package name */
    public byte[] f3353c = null;
    public Parcelable d = null;

    /* renamed from: e  reason: collision with root package name */
    public int f3354e = 0;

    /* renamed from: f  reason: collision with root package name */
    public int f3355f = 0;

    /* renamed from: g  reason: collision with root package name */
    public ColorStateList f3356g = null;

    /* renamed from: h  reason: collision with root package name */
    public PorterDuff.Mode f3357h = f3350k;

    /* renamed from: i  reason: collision with root package name */
    public String f3358i = null;

    public static Bitmap a(Bitmap bitmap, boolean z3) {
        int min = (int) (Math.min(bitmap.getWidth(), bitmap.getHeight()) * 0.6666667f);
        Bitmap createBitmap = Bitmap.createBitmap(min, min, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        Paint paint = new Paint(3);
        float f3 = min;
        float f4 = 0.5f * f3;
        float f5 = 0.9166667f * f4;
        if (z3) {
            float f6 = 0.010416667f * f3;
            paint.setColor(0);
            paint.setShadowLayer(f6, 0.0f, f3 * 0.020833334f, 1023410176);
            canvas.drawCircle(f4, f4, f5, paint);
            paint.setShadowLayer(f6, 0.0f, 0.0f, 503316480);
            canvas.drawCircle(f4, f4, f5, paint);
            paint.clearShadowLayer();
        }
        paint.setColor(-16777216);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
        Matrix matrix = new Matrix();
        matrix.setTranslate((-(bitmap.getWidth() - min)) / 2.0f, (-(bitmap.getHeight() - min)) / 2.0f);
        bitmapShader.setLocalMatrix(matrix);
        paint.setShader(bitmapShader);
        canvas.drawCircle(f4, f4, f5, paint);
        canvas.setBitmap(null);
        return createBitmap;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [androidx.core.graphics.drawable.IconCompat, androidx.versionedparcelable.CustomVersionedParcelable] */
    public static IconCompat b(int i3) {
        if (i3 != 0) {
            ?? customVersionedParcelable = new CustomVersionedParcelable();
            customVersionedParcelable.f3353c = null;
            customVersionedParcelable.d = null;
            customVersionedParcelable.f3355f = 0;
            customVersionedParcelable.f3356g = null;
            customVersionedParcelable.f3357h = f3350k;
            customVersionedParcelable.f3358i = null;
            customVersionedParcelable.f3351a = 2;
            customVersionedParcelable.f3354e = i3;
            customVersionedParcelable.f3352b = "";
            customVersionedParcelable.f3359j = "";
            return customVersionedParcelable;
        }
        throw new IllegalArgumentException("Drawable resource ID must not be 0");
    }

    public final int c() {
        int i3 = this.f3351a;
        if (i3 == -1) {
            int i4 = Build.VERSION.SDK_INT;
            Object obj = this.f3352b;
            if (i4 >= 28) {
                return AbstractC0699c.a(obj);
            }
            try {
                return ((Integer) obj.getClass().getMethod("getResId", null).invoke(obj, null)).intValue();
            } catch (IllegalAccessException e3) {
                Log.e("IconCompat", "Unable to get icon resource", e3);
                return 0;
            } catch (NoSuchMethodException e4) {
                Log.e("IconCompat", "Unable to get icon resource", e4);
                return 0;
            } catch (InvocationTargetException e5) {
                Log.e("IconCompat", "Unable to get icon resource", e5);
                return 0;
            }
        } else if (i3 == 2) {
            return this.f3354e;
        } else {
            throw new IllegalStateException("called getResId() on " + this);
        }
    }

    public final Uri d() {
        int i3 = this.f3351a;
        if (i3 == -1) {
            return AbstractC0697a.a(this.f3352b);
        }
        if (i3 != 4 && i3 != 6) {
            throw new IllegalStateException("called getUri() on " + this);
        }
        return Uri.parse((String) this.f3352b);
    }

    public final String toString() {
        String str;
        if (this.f3351a == -1) {
            return String.valueOf(this.f3352b);
        }
        StringBuilder sb = new StringBuilder("Icon(typ=");
        switch (this.f3351a) {
            case 1:
                str = "BITMAP";
                break;
            case 2:
                str = "RESOURCE";
                break;
            case 3:
                str = "DATA";
                break;
            case 4:
                str = "URI";
                break;
            case 5:
                str = "BITMAP_MASKABLE";
                break;
            case 6:
                str = "URI_MASKABLE";
                break;
            default:
                str = "UNKNOWN";
                break;
        }
        sb.append(str);
        switch (this.f3351a) {
            case 1:
            case 5:
                sb.append(" size=");
                sb.append(((Bitmap) this.f3352b).getWidth());
                sb.append("x");
                sb.append(((Bitmap) this.f3352b).getHeight());
                break;
            case 2:
                sb.append(" pkg=");
                sb.append(this.f3359j);
                sb.append(" id=");
                sb.append(String.format("0x%08x", Integer.valueOf(c())));
                break;
            case 3:
                sb.append(" len=");
                sb.append(this.f3354e);
                if (this.f3355f != 0) {
                    sb.append(" off=");
                    sb.append(this.f3355f);
                    break;
                }
                break;
            case 4:
            case 6:
                sb.append(" uri=");
                sb.append(this.f3352b);
                break;
        }
        if (this.f3356g != null) {
            sb.append(" tint=");
            sb.append(this.f3356g);
        }
        if (this.f3357h != f3350k) {
            sb.append(" mode=");
            sb.append(this.f3357h);
        }
        sb.append(")");
        return sb.toString();
    }
}
