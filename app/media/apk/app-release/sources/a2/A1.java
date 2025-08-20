package a2;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.logging.Level;
import java.util.logging.Logger;
/* loaded from: classes.dex */
public final class A1 implements E0 {

    /* renamed from: b  reason: collision with root package name */
    public static final Logger f2712b = Logger.getLogger(A1.class.getName());

    /* renamed from: c  reason: collision with root package name */
    public static final Constructor f2713c;
    public static final Method d;

    /* renamed from: g  reason: collision with root package name */
    public static final RuntimeException f2714g;

    /* renamed from: h  reason: collision with root package name */
    public static final Object[] f2715h;

    /* renamed from: a  reason: collision with root package name */
    public final Object f2716a;

    static {
        Method method;
        Constructor<?> constructor;
        try {
            Class<?> cls = Class.forName("java.util.concurrent.atomic.LongAdder");
            method = cls.getMethod("add", Long.TYPE);
            try {
                cls.getMethod("sum", null);
                Constructor<?>[] constructors = cls.getConstructors();
                int length = constructors.length;
                int i3 = 0;
                while (true) {
                    if (i3 < length) {
                        constructor = constructors[i3];
                        if (constructor.getParameterTypes().length == 0) {
                            break;
                        }
                        i3++;
                    } else {
                        constructor = null;
                        break;
                    }
                }
                th = null;
            } catch (Throwable th) {
                th = th;
                f2712b.log(Level.FINE, "LongAdder can not be found via reflection, this is normal for JDK7 and below", th);
                constructor = null;
                if (th != null) {
                }
                f2713c = null;
                d = null;
                f2714g = new RuntimeException(th);
                f2715h = new Object[]{1L};
            }
        } catch (Throwable th2) {
            th = th2;
            method = null;
        }
        if (th != null && constructor != null) {
            f2713c = constructor;
            d = method;
            f2714g = null;
        } else {
            f2713c = null;
            d = null;
            f2714g = new RuntimeException(th);
        }
        f2715h = new Object[]{1L};
    }

    public A1() {
        RuntimeException runtimeException = f2714g;
        if (runtimeException == null) {
            try {
                this.f2716a = f2713c.newInstance(null);
                return;
            } catch (IllegalAccessException e3) {
                throw new RuntimeException(e3);
            } catch (InstantiationException e4) {
                throw new RuntimeException(e4);
            } catch (InvocationTargetException e5) {
                throw new RuntimeException(e5);
            }
        }
        throw runtimeException;
    }

    @Override // a2.E0
    public final void e() {
        try {
            d.invoke(this.f2716a, f2715h);
        } catch (IllegalAccessException e3) {
            throw new RuntimeException(e3);
        } catch (InvocationTargetException e4) {
            throw new RuntimeException(e4);
        }
    }
}
