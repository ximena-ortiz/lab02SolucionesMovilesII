package g;

import a.AbstractC0221a;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
/* loaded from: classes.dex */
public final class c extends AbstractC0221a {

    /* renamed from: a  reason: collision with root package name */
    public final Object f4795a = new Object();

    /* renamed from: b  reason: collision with root package name */
    public final ExecutorService f4796b = Executors.newFixedThreadPool(4, new C.b(1));

    /* renamed from: c  reason: collision with root package name */
    public volatile Handler f4797c;

    public static Handler M(Looper looper) {
        if (Build.VERSION.SDK_INT >= 28) {
            return AbstractC0564b.a(looper);
        }
        try {
            return (Handler) Handler.class.getDeclaredConstructor(Looper.class, Handler.Callback.class, Boolean.TYPE).newInstance(looper, null, Boolean.TRUE);
        } catch (IllegalAccessException | InstantiationException | NoSuchMethodException unused) {
            return new Handler(looper);
        } catch (InvocationTargetException unused2) {
            return new Handler(looper);
        }
    }
}
