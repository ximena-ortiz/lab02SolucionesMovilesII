package p;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import androidx.core.graphics.drawable.IconCompat;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
/* renamed from: p.a  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0697a {
    public static Uri a(Object obj) {
        if (Build.VERSION.SDK_INT >= 28) {
            return AbstractC0699c.d(obj);
        }
        try {
            return (Uri) obj.getClass().getMethod("getUri", null).invoke(obj, null);
        } catch (IllegalAccessException e3) {
            Log.e("IconCompat", "Unable to get icon uri", e3);
            return null;
        } catch (NoSuchMethodException e4) {
            Log.e("IconCompat", "Unable to get icon uri", e4);
            return null;
        } catch (InvocationTargetException e5) {
            Log.e("IconCompat", "Unable to get icon uri", e5);
            return null;
        }
    }

    public static Drawable b(Icon icon, Context context) {
        return icon.loadDrawable(context);
    }

    public static Icon c(IconCompat iconCompat, Context context) {
        Icon createWithBitmap;
        int i3 = iconCompat.f3351a;
        String str = null;
        r2 = null;
        InputStream openInputStream = null;
        str = null;
        str = null;
        switch (i3) {
            case -1:
                return (Icon) iconCompat.f3352b;
            case 0:
            default:
                throw new IllegalArgumentException("Unknown type");
            case 1:
                createWithBitmap = Icon.createWithBitmap((Bitmap) iconCompat.f3352b);
                break;
            case 2:
                if (i3 == -1) {
                    int i4 = Build.VERSION.SDK_INT;
                    Object obj = iconCompat.f3352b;
                    if (i4 >= 28) {
                        str = AbstractC0699c.b(obj);
                    } else {
                        try {
                            str = (String) obj.getClass().getMethod("getResPackage", null).invoke(obj, null);
                        } catch (IllegalAccessException e3) {
                            Log.e("IconCompat", "Unable to get icon package", e3);
                        } catch (NoSuchMethodException e4) {
                            Log.e("IconCompat", "Unable to get icon package", e4);
                        } catch (InvocationTargetException e5) {
                            Log.e("IconCompat", "Unable to get icon package", e5);
                        }
                    }
                } else if (i3 == 2) {
                    String str2 = iconCompat.f3359j;
                    str = (str2 == null || TextUtils.isEmpty(str2)) ? ((String) iconCompat.f3352b).split(":", -1)[0] : iconCompat.f3359j;
                } else {
                    throw new IllegalStateException("called getResPackage() on " + iconCompat);
                }
                createWithBitmap = Icon.createWithResource(str, iconCompat.f3354e);
                break;
            case 3:
                createWithBitmap = Icon.createWithData((byte[]) iconCompat.f3352b, iconCompat.f3354e, iconCompat.f3355f);
                break;
            case 4:
                createWithBitmap = Icon.createWithContentUri((String) iconCompat.f3352b);
                break;
            case 5:
                if (Build.VERSION.SDK_INT >= 26) {
                    createWithBitmap = AbstractC0698b.b((Bitmap) iconCompat.f3352b);
                    break;
                } else {
                    createWithBitmap = Icon.createWithBitmap(IconCompat.a((Bitmap) iconCompat.f3352b, false));
                    break;
                }
            case 6:
                if (Build.VERSION.SDK_INT >= 30) {
                    createWithBitmap = AbstractC0700d.a(iconCompat.d());
                    break;
                } else if (context != null) {
                    Uri d = iconCompat.d();
                    String scheme = d.getScheme();
                    if (!"content".equals(scheme) && !"file".equals(scheme)) {
                        try {
                            openInputStream = new FileInputStream(new File((String) iconCompat.f3352b));
                        } catch (FileNotFoundException e6) {
                            Log.w("IconCompat", "Unable to load image from path: " + d, e6);
                        }
                    } else {
                        try {
                            openInputStream = context.getContentResolver().openInputStream(d);
                        } catch (Exception e7) {
                            Log.w("IconCompat", "Unable to load image from URI: " + d, e7);
                        }
                    }
                    if (openInputStream != null) {
                        if (Build.VERSION.SDK_INT >= 26) {
                            createWithBitmap = AbstractC0698b.b(BitmapFactory.decodeStream(openInputStream));
                            break;
                        } else {
                            createWithBitmap = Icon.createWithBitmap(IconCompat.a(BitmapFactory.decodeStream(openInputStream), false));
                            break;
                        }
                    } else {
                        throw new IllegalStateException("Cannot load adaptive icon from uri: " + iconCompat.d());
                    }
                } else {
                    throw new IllegalArgumentException("Context is required to resolve the file uri of the icon: " + iconCompat.d());
                }
        }
        ColorStateList colorStateList = iconCompat.f3356g;
        if (colorStateList != null) {
            createWithBitmap.setTintList(colorStateList);
        }
        PorterDuff.Mode mode = iconCompat.f3357h;
        if (mode != IconCompat.f3350k) {
            createWithBitmap.setTintMode(mode);
        }
        return createWithBitmap;
    }
}
