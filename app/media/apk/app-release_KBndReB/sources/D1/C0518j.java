package d1;

import T0.C0116n;
import T0.InterfaceC0112j;
import T0.W;
import T0.c0;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import y.V;
/* renamed from: d1.j  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0518j {

    /* renamed from: a  reason: collision with root package name */
    public final Class f4655a;

    /* renamed from: b  reason: collision with root package name */
    public final HashMap f4656b;

    /* renamed from: c  reason: collision with root package name */
    public final HashMap f4657c;
    public final HashMap d;

    /* renamed from: e  reason: collision with root package name */
    public final HashMap f4658e;

    /* renamed from: f  reason: collision with root package name */
    public final HashSet f4659f;

    /* renamed from: g  reason: collision with root package name */
    public final HashSet f4660g;

    /* JADX WARN: Code restructure failed: missing block: B:118:0x028f, code lost:
        if (r4 != r19) goto L125;
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x02b4, code lost:
        throw new java.lang.RuntimeException("Class " + r19.getName() + " has multiple setter overloads with name " + r15.getName());
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x02ed, code lost:
        throw new java.lang.RuntimeException("Found conflicting setters with name: " + r15.getName() + " (conflicts with " + r5.getName() + " defined on " + r5.getDeclaringClass().getName() + ")");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C0518j(java.lang.Class r19) {
        /*
            Method dump skipped, instructions count: 974
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: d1.C0518j.<init>(java.lang.Class):void");
    }

    public static String b(AccessibleObject accessibleObject) {
        if (accessibleObject.isAnnotationPresent(W.class)) {
            return ((W) accessibleObject.getAnnotation(W.class)).value();
        }
        return null;
    }

    public static void d(String str, String str2, Class cls) {
        if (cls != String.class && cls != C0116n.class) {
            throw new IllegalArgumentException(str + " is annotated with @DocumentId but " + str2 + " " + cls + " instead of String or DocumentReference.");
        }
    }

    public static boolean e(Method method, Method method2) {
        boolean z3;
        boolean z4;
        AbstractC0520l.a("Expected override from a base class", method.getDeclaringClass().isAssignableFrom(method2.getDeclaringClass()));
        Class<?> returnType = method.getReturnType();
        Class cls = Void.TYPE;
        AbstractC0520l.a("Expected void return type", returnType.equals(cls));
        AbstractC0520l.a("Expected void return type", method2.getReturnType().equals(cls));
        Class<?>[] parameterTypes = method.getParameterTypes();
        Class<?>[] parameterTypes2 = method2.getParameterTypes();
        if (parameterTypes.length == 1) {
            z3 = true;
        } else {
            z3 = false;
        }
        AbstractC0520l.a("Expected exactly one parameter", z3);
        if (parameterTypes2.length == 1) {
            z4 = true;
        } else {
            z4 = false;
        }
        AbstractC0520l.a("Expected exactly one parameter", z4);
        if (!method.getName().equals(method2.getName()) || !parameterTypes[0].equals(parameterTypes2[0])) {
            return false;
        }
        return true;
    }

    public static String f(Method method) {
        String b3 = b(method);
        if (b3 == null) {
            String name = method.getName();
            String[] strArr = {"get", "set", "is"};
            String str = null;
            for (int i3 = 0; i3 < 3; i3++) {
                String str2 = strArr[i3];
                if (name.startsWith(str2)) {
                    str = str2;
                }
            }
            if (str != null) {
                char[] charArray = name.substring(str.length()).toCharArray();
                for (int i4 = 0; i4 < charArray.length && Character.isUpperCase(charArray[i4]); i4++) {
                    charArray[i4] = Character.toLowerCase(charArray[i4]);
                }
                return new String(charArray);
            }
            throw new IllegalArgumentException(V.e("Unknown Bean prefix for method: ", name));
        }
        return b3;
    }

    public final void a(String str) {
        Locale locale = Locale.US;
        String str2 = (String) this.f4656b.put(str.toLowerCase(locale), str);
        if (str2 != null && !str.equals(str2)) {
            throw new RuntimeException("Found two getters or fields with conflicting case sensitivity for property: " + str.toLowerCase(locale));
        }
    }

    public final void c(Field field) {
        if (field.isAnnotationPresent(c0.class)) {
            Class<?> type = field.getType();
            if (type != Date.class && type != J0.q.class) {
                throw new IllegalArgumentException("Field " + field.getName() + " is annotated with @ServerTimestamp but is " + type + " instead of Date or Timestamp.");
            }
            String b3 = b(field);
            if (b3 == null) {
                b3 = field.getName();
            }
            this.f4659f.add(b3);
        }
        if (field.isAnnotationPresent(InterfaceC0112j.class)) {
            d("Field", "is", field.getType());
            String b4 = b(field);
            if (b4 == null) {
                b4 = field.getName();
            }
            this.f4660g.add(b4);
        }
    }
}
