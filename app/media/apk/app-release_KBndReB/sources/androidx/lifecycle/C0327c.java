package androidx.lifecycle;

import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
/* renamed from: androidx.lifecycle.c  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0327c {

    /* renamed from: c  reason: collision with root package name */
    public static final C0327c f3390c = new C0327c();

    /* renamed from: a  reason: collision with root package name */
    public final HashMap f3391a = new HashMap();

    /* renamed from: b  reason: collision with root package name */
    public final HashMap f3392b = new HashMap();

    public static void b(HashMap hashMap, C0326b c0326b, EnumC0335k enumC0335k, Class cls) {
        EnumC0335k enumC0335k2 = (EnumC0335k) hashMap.get(c0326b);
        if (enumC0335k2 != null && enumC0335k != enumC0335k2) {
            Method method = c0326b.f3389b;
            throw new IllegalArgumentException("Method " + method.getName() + " in " + cls.getName() + " already declared with different @OnLifecycleEvent value: previous value " + enumC0335k2 + ", new value " + enumC0335k);
        } else if (enumC0335k2 == null) {
            hashMap.put(c0326b, enumC0335k);
        }
    }

    public final C0325a a(Class cls, Method[] methodArr) {
        Class<?>[] interfaces;
        int i3;
        Class superclass = cls.getSuperclass();
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = this.f3391a;
        if (superclass != null) {
            C0325a c0325a = (C0325a) hashMap2.get(superclass);
            if (c0325a == null) {
                c0325a = a(superclass, null);
            }
            hashMap.putAll(c0325a.f3387b);
        }
        for (Class<?> cls2 : cls.getInterfaces()) {
            C0325a c0325a2 = (C0325a) hashMap2.get(cls2);
            if (c0325a2 == null) {
                c0325a2 = a(cls2, null);
            }
            for (Map.Entry entry : c0325a2.f3387b.entrySet()) {
                b(hashMap, (C0326b) entry.getKey(), (EnumC0335k) entry.getValue(), cls);
            }
        }
        if (methodArr == null) {
            try {
                methodArr = cls.getDeclaredMethods();
            } catch (NoClassDefFoundError e3) {
                throw new IllegalArgumentException("The observer class has some methods that use newer APIs which are not available in the current OS version. Lifecycles cannot access even other methods so you should make sure that your observer classes only access framework classes that are available in your min API level OR use lifecycle:compiler annotation processor.", e3);
            }
        }
        boolean z3 = false;
        for (Method method : methodArr) {
            A a3 = (A) method.getAnnotation(A.class);
            if (a3 != null) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length > 0) {
                    if (r.class.isAssignableFrom(parameterTypes[0])) {
                        i3 = 1;
                    } else {
                        throw new IllegalArgumentException("invalid parameter type. Must be one and instanceof LifecycleOwner");
                    }
                } else {
                    i3 = 0;
                }
                EnumC0335k value = a3.value();
                if (parameterTypes.length > 1) {
                    if (EnumC0335k.class.isAssignableFrom(parameterTypes[1])) {
                        if (value == EnumC0335k.ON_ANY) {
                            i3 = 2;
                        } else {
                            throw new IllegalArgumentException("Second arg is supported only for ON_ANY value");
                        }
                    } else {
                        throw new IllegalArgumentException("invalid parameter type. second arg must be an event");
                    }
                }
                if (parameterTypes.length <= 2) {
                    b(hashMap, new C0326b(i3, method), value, cls);
                    z3 = true;
                } else {
                    throw new IllegalArgumentException("cannot have more than 2 params");
                }
            }
        }
        C0325a c0325a3 = new C0325a(hashMap);
        hashMap2.put(cls, c0325a3);
        this.f3392b.put(cls, Boolean.valueOf(z3));
        return c0325a3;
    }
}
