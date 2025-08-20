package r;

import android.os.Build;
import android.util.Log;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Locale;
/* loaded from: classes.dex */
public abstract class c {

    /* renamed from: a  reason: collision with root package name */
    public static final Method f5606a;

    static {
        if (Build.VERSION.SDK_INT < 24) {
            try {
                f5606a = Class.forName("libcore.icu.ICU").getMethod("addLikelySubtags", Locale.class);
            } catch (Exception e3) {
                throw new IllegalStateException(e3);
            }
        }
    }

    public static String a(Locale locale) {
        if (Build.VERSION.SDK_INT >= 24) {
            return b.c(b.a(b.b(locale)));
        }
        try {
            return AbstractC0728a.a((Locale) f5606a.invoke(null, locale));
        } catch (IllegalAccessException e3) {
            Log.w("ICUCompat", e3);
            return AbstractC0728a.a(locale);
        } catch (InvocationTargetException e4) {
            Log.w("ICUCompat", e4);
            return AbstractC0728a.a(locale);
        }
    }
}
