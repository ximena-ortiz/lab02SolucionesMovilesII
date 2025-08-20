package t;

import android.graphics.Rect;
import android.util.Log;
import android.view.WindowInsets;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
/* loaded from: classes.dex */
public final class i extends l {

    /* renamed from: b  reason: collision with root package name */
    public static Field f5673b = null;

    /* renamed from: c  reason: collision with root package name */
    public static boolean f5674c = false;
    public static Constructor d = null;

    /* renamed from: e  reason: collision with root package name */
    public static boolean f5675e = false;

    /* renamed from: a  reason: collision with root package name */
    public final WindowInsets f5676a = c();

    private static WindowInsets c() {
        if (!f5674c) {
            try {
                f5673b = WindowInsets.class.getDeclaredField("CONSUMED");
            } catch (ReflectiveOperationException e3) {
                Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets.CONSUMED field", e3);
            }
            f5674c = true;
        }
        Field field = f5673b;
        if (field != null) {
            try {
                WindowInsets windowInsets = (WindowInsets) field.get(null);
                if (windowInsets != null) {
                    return new WindowInsets(windowInsets);
                }
            } catch (ReflectiveOperationException e4) {
                Log.i("WindowInsetsCompat", "Could not get value from WindowInsets.CONSUMED field", e4);
            }
        }
        if (!f5675e) {
            try {
                d = WindowInsets.class.getConstructor(Rect.class);
            } catch (ReflectiveOperationException e5) {
                Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets(Rect) constructor", e5);
            }
            f5675e = true;
        }
        Constructor constructor = d;
        if (constructor != null) {
            try {
                return (WindowInsets) constructor.newInstance(new Rect());
            } catch (ReflectiveOperationException e6) {
                Log.i("WindowInsetsCompat", "Could not invoke WindowInsets(Rect) constructor", e6);
            }
        }
        return null;
    }

    @Override // t.l
    public s b() {
        a();
        s a3 = s.a(null, this.f5676a);
        r rVar = a3.f5689a;
        rVar.j(null);
        rVar.l(null);
        return a3;
    }
}
