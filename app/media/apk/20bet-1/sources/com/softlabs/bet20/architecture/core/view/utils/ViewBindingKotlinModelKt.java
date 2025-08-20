package com.softlabs.bet20.architecture.core.view.utils;

import android.view.View;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: ViewBindingKotlinModel.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0014\u0010\u0004\u001a\u00020\u00032\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0002\u001a\u0014\u0010\u0006\u001a\u00020\u00072\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0002\"\u001e\u0010\u0000\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0002\u0012\u0004\u0012\u00020\u00030\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"sBindingMethodByClass", "Ljava/util/concurrent/ConcurrentHashMap;", "Ljava/lang/Class;", "Ljava/lang/reflect/Method;", "getBindMethodFrom", "javaClass", "getSuperclassParameterizedType", "Ljava/lang/reflect/ParameterizedType;", "klass", "app_bet20com_productionRelease"}, k = 2, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class ViewBindingKotlinModelKt {
    private static final ConcurrentHashMap<Class<?>, Method> sBindingMethodByClass = new ConcurrentHashMap<>();

    /* JADX INFO: Access modifiers changed from: private */
    public static final synchronized Method getBindMethodFrom(Class<?> cls) {
        Method method;
        synchronized (ViewBindingKotlinModelKt.class) {
            ConcurrentHashMap<Class<?>, Method> concurrentHashMap = sBindingMethodByClass;
            Method method2 = concurrentHashMap.get(cls);
            if (method2 == null) {
                Type type = getSuperclassParameterizedType(cls).getActualTypeArguments()[0];
                Intrinsics.checkNotNull(type, "null cannot be cast to non-null type java.lang.Class<androidx.viewbinding.ViewBinding>");
                method2 = ((Class) type).getDeclaredMethod("bind", View.class);
                if (method2 == null) {
                    String canonicalName = cls.getCanonicalName();
                    throw new IllegalStateException(("The binder class " + canonicalName + " should have a method bind(View)").toString());
                }
                Method putIfAbsent = concurrentHashMap.putIfAbsent(cls, method2);
                if (putIfAbsent != null) {
                    method2 = putIfAbsent;
                }
            }
            Intrinsics.checkNotNullExpressionValue(method2, "getOrPut(...)");
            method = method2;
        }
        return method;
    }

    private static final ParameterizedType getSuperclassParameterizedType(Class<?> cls) {
        Type genericSuperclass = cls.getGenericSuperclass();
        ParameterizedType parameterizedType = genericSuperclass instanceof ParameterizedType ? (ParameterizedType) genericSuperclass : null;
        if (parameterizedType == null) {
            Intrinsics.checkNotNull(genericSuperclass, "null cannot be cast to non-null type java.lang.Class<*>");
            return getSuperclassParameterizedType((Class) genericSuperclass);
        }
        return parameterizedType;
    }
}
