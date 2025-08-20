package y;

import java.lang.reflect.InvocationTargetException;
/* loaded from: classes.dex */
public final class D {

    /* renamed from: b  reason: collision with root package name */
    public static final i.k f5967b = new i.k();

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ J f5968a;

    public D(J j3) {
        this.f5968a = j3;
    }

    public static Class b(ClassLoader classLoader, String str) {
        i.k kVar = f5967b;
        i.k kVar2 = (i.k) kVar.getOrDefault(classLoader, null);
        if (kVar2 == null) {
            kVar2 = new i.k();
            kVar.put(classLoader, kVar2);
        }
        Class cls = (Class) kVar2.getOrDefault(str, null);
        if (cls == null) {
            Class<?> cls2 = Class.forName(str, false, classLoader);
            kVar2.put(str, cls2);
            return cls2;
        }
        return cls;
    }

    public static Class c(ClassLoader classLoader, String str) {
        try {
            return b(classLoader, str);
        } catch (ClassCastException e3) {
            throw new RuntimeException(W0.z.l("Unable to instantiate fragment ", str, ": make sure class is a valid subclass of Fragment"), e3);
        } catch (ClassNotFoundException e4) {
            throw new RuntimeException(W0.z.l("Unable to instantiate fragment ", str, ": make sure class name exists"), e4);
        }
    }

    public final AbstractComponentCallbacksC0856t a(String str) {
        try {
            return (AbstractComponentCallbacksC0856t) c(this.f5968a.f6008v.f6178h.getClassLoader(), str).getConstructor(null).newInstance(null);
        } catch (IllegalAccessException e3) {
            throw new RuntimeException(W0.z.l("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e3);
        } catch (InstantiationException e4) {
            throw new RuntimeException(W0.z.l("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e4);
        } catch (NoSuchMethodException e5) {
            throw new RuntimeException(W0.z.l("Unable to instantiate fragment ", str, ": could not find Fragment constructor"), e5);
        } catch (InvocationTargetException e6) {
            throw new RuntimeException(W0.z.l("Unable to instantiate fragment ", str, ": calling Fragment constructor caused an exception"), e6);
        }
    }
}
