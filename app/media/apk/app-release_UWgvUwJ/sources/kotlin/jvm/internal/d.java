package kotlin.jvm.internal;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import k2.AbstractC0605h;
import k2.AbstractC0606i;
import n0.AbstractC0644a;
import u2.r;
import u2.s;
import u2.t;
import u2.u;
import u2.v;
import u2.w;
/* loaded from: classes.dex */
public final class d implements y2.c, c {

    /* renamed from: b  reason: collision with root package name */
    public static final Map f5344b;

    /* renamed from: c  reason: collision with root package name */
    public static final HashMap f5345c;
    public static final LinkedHashMap d;

    /* renamed from: a  reason: collision with root package name */
    public final Class f5346a;

    static {
        int i3 = 0;
        List R2 = AbstractC0605h.R(u2.a.class, u2.l.class, u2.p.class, u2.q.class, r.class, s.class, t.class, u.class, v.class, w.class, u2.b.class, u2.c.class, u2.d.class, u2.e.class, u2.f.class, u2.g.class, u2.h.class, u2.i.class, u2.j.class, u2.k.class, u2.m.class, u2.n.class, u2.o.class);
        ArrayList arrayList = new ArrayList(AbstractC0606i.S(R2));
        for (Object obj : R2) {
            int i4 = i3 + 1;
            if (i3 >= 0) {
                arrayList.add(new j2.d((Class) obj, Integer.valueOf(i3)));
                i3 = i4;
            } else {
                throw new ArithmeticException("Index overflow has happened.");
            }
        }
        f5344b = k2.r.G(arrayList);
        HashMap hashMap = new HashMap();
        hashMap.put("boolean", "kotlin.Boolean");
        hashMap.put("char", "kotlin.Char");
        hashMap.put("byte", "kotlin.Byte");
        hashMap.put("short", "kotlin.Short");
        hashMap.put("int", "kotlin.Int");
        hashMap.put("float", "kotlin.Float");
        hashMap.put("long", "kotlin.Long");
        hashMap.put("double", "kotlin.Double");
        HashMap hashMap2 = new HashMap();
        hashMap2.put("java.lang.Boolean", "kotlin.Boolean");
        hashMap2.put("java.lang.Character", "kotlin.Char");
        hashMap2.put("java.lang.Byte", "kotlin.Byte");
        hashMap2.put("java.lang.Short", "kotlin.Short");
        hashMap2.put("java.lang.Integer", "kotlin.Int");
        hashMap2.put("java.lang.Float", "kotlin.Float");
        hashMap2.put("java.lang.Long", "kotlin.Long");
        hashMap2.put("java.lang.Double", "kotlin.Double");
        HashMap hashMap3 = new HashMap();
        hashMap3.put("java.lang.Object", "kotlin.Any");
        hashMap3.put("java.lang.String", "kotlin.String");
        hashMap3.put("java.lang.CharSequence", "kotlin.CharSequence");
        hashMap3.put("java.lang.Throwable", "kotlin.Throwable");
        hashMap3.put("java.lang.Cloneable", "kotlin.Cloneable");
        hashMap3.put("java.lang.Number", "kotlin.Number");
        hashMap3.put("java.lang.Comparable", "kotlin.Comparable");
        hashMap3.put("java.lang.Enum", "kotlin.Enum");
        hashMap3.put("java.lang.annotation.Annotation", "kotlin.Annotation");
        hashMap3.put("java.lang.Iterable", "kotlin.collections.Iterable");
        hashMap3.put("java.util.Iterator", "kotlin.collections.Iterator");
        hashMap3.put("java.util.Collection", "kotlin.collections.Collection");
        hashMap3.put("java.util.List", "kotlin.collections.List");
        hashMap3.put("java.util.Set", "kotlin.collections.Set");
        hashMap3.put("java.util.ListIterator", "kotlin.collections.ListIterator");
        hashMap3.put("java.util.Map", "kotlin.collections.Map");
        hashMap3.put("java.util.Map$Entry", "kotlin.collections.Map.Entry");
        hashMap3.put("kotlin.jvm.internal.StringCompanionObject", "kotlin.String.Companion");
        hashMap3.put("kotlin.jvm.internal.EnumCompanionObject", "kotlin.Enum.Companion");
        hashMap3.putAll(hashMap);
        hashMap3.putAll(hashMap2);
        Collection<String> values = hashMap.values();
        i.d(values, "<get-values>(...)");
        for (String str : values) {
            StringBuilder sb = new StringBuilder("kotlin.jvm.internal.");
            i.b(str);
            sb.append(A2.i.U(str));
            sb.append("CompanionObject");
            hashMap3.put(sb.toString(), str.concat(".Companion"));
        }
        for (Map.Entry entry : f5344b.entrySet()) {
            int intValue = ((Number) entry.getValue()).intValue();
            String name = ((Class) entry.getKey()).getName();
            hashMap3.put(name, "kotlin.Function" + intValue);
        }
        f5345c = hashMap3;
        LinkedHashMap linkedHashMap = new LinkedHashMap(k2.r.D(hashMap3.size()));
        for (Map.Entry entry2 : hashMap3.entrySet()) {
            linkedHashMap.put(entry2.getKey(), A2.i.U((String) entry2.getValue()));
        }
        d = linkedHashMap;
    }

    public d(Class jClass) {
        i.e(jClass, "jClass");
        this.f5346a = jClass;
    }

    @Override // kotlin.jvm.internal.c
    public final Class a() {
        return this.f5346a;
    }

    public final String b() {
        String str;
        Class jClass = this.f5346a;
        i.e(jClass, "jClass");
        String str2 = null;
        if (jClass.isAnonymousClass()) {
            return null;
        }
        if (jClass.isLocalClass()) {
            String simpleName = jClass.getSimpleName();
            Method enclosingMethod = jClass.getEnclosingMethod();
            if (enclosingMethod != null) {
                return A2.i.T(simpleName, enclosingMethod.getName() + '$', simpleName);
            }
            Constructor<?> enclosingConstructor = jClass.getEnclosingConstructor();
            if (enclosingConstructor != null) {
                return A2.i.T(simpleName, enclosingConstructor.getName() + '$', simpleName);
            }
            int indexOf = simpleName.indexOf(36, 0);
            if (indexOf == -1) {
                return simpleName;
            }
            String substring = simpleName.substring(indexOf + 1, simpleName.length());
            i.d(substring, "substring(...)");
            return substring;
        }
        boolean isArray = jClass.isArray();
        LinkedHashMap linkedHashMap = d;
        if (isArray) {
            Class<?> componentType = jClass.getComponentType();
            if (componentType.isPrimitive() && (str = (String) linkedHashMap.get(componentType.getName())) != null) {
                str2 = str.concat("Array");
            }
            if (str2 == null) {
                return "Array";
            }
            return str2;
        }
        String str3 = (String) linkedHashMap.get(jClass.getName());
        if (str3 == null) {
            return jClass.getSimpleName();
        }
        return str3;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof d) && AbstractC0644a.q(this).equals(AbstractC0644a.q((y2.c) obj))) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return AbstractC0644a.q(this).hashCode();
    }

    public final String toString() {
        return this.f5346a.toString() + " (Kotlin reflection is not available)";
    }
}
