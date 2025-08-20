package K;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import n0.AbstractC0644a;
/* loaded from: classes.dex */
public final class c implements InvocationHandler {

    /* renamed from: a  reason: collision with root package name */
    public final kotlin.jvm.internal.d f786a;

    /* renamed from: b  reason: collision with root package name */
    public final P.b f787b;

    public c(kotlin.jvm.internal.d dVar, P.b bVar) {
        this.f786a = dVar;
        this.f787b = bVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object obj, Method method, Object[] objArr) {
        boolean z3;
        boolean z4;
        Class cls;
        boolean isInstance;
        String str;
        kotlin.jvm.internal.i.e(obj, "obj");
        kotlin.jvm.internal.i.e(method, "method");
        boolean a3 = kotlin.jvm.internal.i.a(method.getName(), "accept");
        P.b bVar = this.f787b;
        String str2 = 0;
        boolean z5 = true;
        if (a3 && objArr != 0 && objArr.length == 1) {
            Object obj2 = objArr[0];
            Class jClass = this.f786a.f5346a;
            kotlin.jvm.internal.i.e(jClass, "jClass");
            Map map = kotlin.jvm.internal.d.f5344b;
            kotlin.jvm.internal.i.c(map, "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.MapsKt__MapsKt.get, V of kotlin.collections.MapsKt__MapsKt.get>");
            Integer num = (Integer) map.get(jClass);
            if (num != null) {
                isInstance = q.b(num.intValue(), obj2);
            } else {
                if (jClass.isPrimitive()) {
                    cls = AbstractC0644a.q(o.a(jClass));
                } else {
                    cls = jClass;
                }
                isInstance = cls.isInstance(obj2);
            }
            if (!isInstance) {
                StringBuilder sb = new StringBuilder("Value cannot be cast to ");
                if (!jClass.isAnonymousClass() && !jClass.isLocalClass()) {
                    boolean isArray = jClass.isArray();
                    HashMap hashMap = kotlin.jvm.internal.d.f5345c;
                    if (isArray) {
                        Class<?> componentType = jClass.getComponentType();
                        if (componentType.isPrimitive() && (str = (String) hashMap.get(componentType.getName())) != null) {
                            str2 = str.concat("Array");
                        }
                        if (str2 == null) {
                            str2 = "kotlin.Array";
                        }
                    } else {
                        str2 = (String) hashMap.get(jClass.getName());
                        if (str2 == null) {
                            str2 = jClass.getCanonicalName();
                        }
                    }
                }
                sb.append(str2);
                throw new ClassCastException(sb.toString());
            }
            kotlin.jvm.internal.i.c(obj2, "null cannot be cast to non-null type T of kotlin.reflect.KClasses.cast");
            bVar.invoke(obj2);
            return j2.i.f5311a;
        }
        if (kotlin.jvm.internal.i.a(method.getName(), "equals") && method.getReturnType().equals(Boolean.TYPE) && objArr != 0 && objArr.length == 1) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z3) {
            if (objArr != null) {
                str2 = objArr[0];
            }
            if (obj != str2) {
                z5 = false;
            }
            return Boolean.valueOf(z5);
        }
        if (kotlin.jvm.internal.i.a(method.getName(), "hashCode") && method.getReturnType().equals(Integer.TYPE) && objArr == null) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (z4) {
            return Integer.valueOf(bVar.hashCode());
        }
        if (!kotlin.jvm.internal.i.a(method.getName(), "toString") || !method.getReturnType().equals(String.class) || objArr != null) {
            z5 = false;
        }
        if (z5) {
            return bVar.toString();
        }
        throw new UnsupportedOperationException("Unexpected method call object:" + obj + ", method: " + method + ", args: " + objArr);
    }
}
